package data;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import model.Cliente;
import model.Direccion;
import model.GuiaTuristico;
import model.PaqueteTuristico;
import model.Persona;
import model.Proveedor;
import model.Registrable;
import model.Reserva;
import model.Rut;
import model.RutInvalidoException;
import model.Vehiculo;
import utils.ValidadorUtils;

/**
 * Centraliza colecciones polimorficas, sobrecarga, filtrado con instanceof y persistencia .txt.
 */
public class GestorEntidades {
    private final List<Registrable> registros = new ArrayList<>();
    private final Map<String, Registrable> indiceClaves = new HashMap<>();
    private final Stack<String> historial = new Stack<>();

    public void agregar(Registrable entidad) {
        if (entidad == null) {
            return;
        }
        entidad.registrar();
        registros.add(entidad);
        indexar(entidad, null);
        historial.push("REGISTRO: " + entidad.mostrarDatos());
    }

    public void agregar(String claveExtra, Registrable entidad) {
        if (entidad == null) {
            return;
        }
        entidad.registrar();
        registros.add(entidad);
        indexar(entidad, claveExtra);
        historial.push("REGISTRO[" + claveExtra + "]: " + entidad.mostrarDatos());
    }

    private void indexar(Registrable entidad, String claveExtra) {
        if (entidad instanceof Persona p && p.getRut() != null && !p.getRut().getValor().isBlank()) {
            indiceClaves.put(p.getRut().getValor().toUpperCase(), entidad);
        } else if (entidad instanceof Vehiculo v && !v.getPatente().isBlank()) {
            indiceClaves.put(v.getPatente().toUpperCase(), entidad);
        } else if (entidad instanceof PaqueteTuristico pt && !pt.getCodigo().isBlank()) {
            indiceClaves.put(pt.getCodigo().toUpperCase(), entidad);
        } else if (entidad instanceof Reserva r && !r.getFolio().isBlank()) {
            indiceClaves.put(r.getFolio().toUpperCase(), entidad);
        }
        if (claveExtra != null && !claveExtra.isBlank()) {
            indiceClaves.put(claveExtra.trim().toUpperCase(), entidad);
        }
    }

    public Registrable buscar(String clave) {
        if (clave == null || clave.isBlank()) {
            return null;
        }
        String k = clave.trim().toUpperCase();
        Registrable r = indiceClaves.get(k);
        historial.push("BUSCAR[" + k + "] -> " + (r != null ? "OK" : "NO_ENCONTRADO"));
        return r;
    }

    public Registrable buscar(String clave, Class<?> tipo) {
        Registrable r = buscar(clave);
        if (r != null && tipo != null && tipo.isInstance(r)) {
            return r;
        }
        return null;
    }

    public List<Registrable> filtrarPorTipo(Class<?> tipo) {
        List<Registrable> salida = new ArrayList<>();
        for (Registrable r : registros) {
            if (tipo.isInstance(r)) {
                salida.add(r);
            }
        }
        return salida;
    }

    public List<Registrable> getRegistros() {
        return registros;
    }

    public Stack<String> getHistorial() {
        return historial;
    }

    public void cargarDesdeTxt(String ruta) throws IOException {
        for (String linea : ValidadorUtils.leerLineas(ruta)) {
            String[] p = linea.split(";");
            if (p.length < 2) {
                continue;
            }
            String tipo = p[0].trim().toUpperCase();
            try {
                switch (tipo) {
                    case "CLIENTE" -> {
                        if (p.length >= 7) {
                            Cliente c = new Cliente(new Rut(p[1]), p[2], new Direccion(p[3], p[4]), p[5], p[6]);
                            agregar(c);
                        }
                    }
                    case "GUIA" -> {
                        if (p.length >= 7) {
                            GuiaTuristico g = new GuiaTuristico(new Rut(p[1]), p[2], new Direccion(p[3], p[4]), p[5], Integer.parseInt(p[6].trim()));
                            agregar(g);
                        }
                    }
                    case "PROVEEDOR" -> {
                        if (p.length >= 7) {
                            Proveedor pr = new Proveedor(new Rut(p[1]), p[2], new Direccion(p[3], p[4]), p[5], Double.parseDouble(p[6].trim()));
                            agregar(pr);
                        }
                    }
                    case "VEHICULO" -> {
                        if (p.length >= 5) {
                            Vehiculo v = new Vehiculo(p[1], p[2], Integer.parseInt(p[3].trim()), new Rut(p[4]));
                            agregar(v);
                        }
                    }
                    case "PAQUETE" -> {
                        if (p.length >= 6) {
                            PaqueteTuristico pt = new PaqueteTuristico(p[1], p[2], p[3], Double.parseDouble(p[4].trim()), new Rut(p[5]));
                            agregar(pt);
                        }
                    }
                    case "RESERVA" -> {
                        if (p.length >= 6) {
                            Reserva res = new Reserva(p[1], new Rut(p[2]), p[3], Integer.parseInt(p[4].trim()), Double.parseDouble(p[5].trim()));
                            agregar(res);
                        }
                    }
                    default -> {
                    }
                }
            } catch (RutInvalidoException | NumberFormatException ignored) {
            }
        }
    }

    public void guardarEnTxt(String ruta) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Registrable r : registros) {
            if (r instanceof Cliente c) {
                lineas.add("CLIENTE;" + c.getRut() + ";" + c.getNombre() + ";" + c.getDireccion().getCalle()
                        + ";" + c.getDireccion().getComuna() + ";" + c.getCorreo() + ";" + c.getTelefono());
            } else if (r instanceof GuiaTuristico g) {
                lineas.add("GUIA;" + g.getRut() + ";" + g.getNombre() + ";" + g.getDireccion().getCalle()
                        + ";" + g.getDireccion().getComuna() + ";" + g.getIdioma() + ";" + g.getAniosExperiencia());
            } else if (r instanceof Proveedor pr) {
                lineas.add("PROVEEDOR;" + pr.getRut() + ";" + pr.getNombre() + ";" + pr.getDireccion().getCalle()
                        + ";" + pr.getDireccion().getComuna() + ";" + pr.getRubro() + ";" + pr.getTarifaBase());
            } else if (r instanceof Vehiculo v) {
                lineas.add("VEHICULO;" + v.getPatente() + ";" + v.getModelo() + ";" + v.getCapacidadPasajeros() + ";" + v.getRutResponsable());
            } else if (r instanceof PaqueteTuristico pt) {
                lineas.add("PAQUETE;" + pt.getCodigo() + ";" + pt.getTitulo() + ";" + pt.getHorario() + ";" + pt.getPrecio() + ";" + pt.getRutGuiaAsignado());
            } else if (r instanceof Reserva res) {
                double unitario = res.getCupos() > 0 ? res.getTotalEstimado() / res.getCupos() : 0.0;
                lineas.add("RESERVA;" + res.getFolio() + ";" + res.getRutCliente() + ";" + res.getCodigoPaquete() + ";" + res.getCupos() + ";" + unitario);
            }
        }
        ValidadorUtils.escribirLineas(ruta, lineas);
        historial.push("GUARDAR: " + ruta + " (" + lineas.size() + " registros)");
    }

    public String generarReporte() {
        return generarReporte(false);
    }

    public String generarReporte(boolean incluirHistorial) {
        if (registros.isEmpty() && !incluirHistorial) {
            return "No hay registros cargados.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== LLANQUIHUE TOUR - REPORTE GENERAL ===\n");
        sb.append("Clientes: ").append(filtrarPorTipo(Cliente.class).size())
                .append(" | Guias: ").append(filtrarPorTipo(GuiaTuristico.class).size())
                .append(" | Proveedores: ").append(filtrarPorTipo(Proveedor.class).size())
                .append(" | Vehiculos: ").append(filtrarPorTipo(Vehiculo.class).size())
                .append(" | Paquetes: ").append(filtrarPorTipo(PaqueteTuristico.class).size())
                .append(" | Reservas: ").append(filtrarPorTipo(Reserva.class).size())
                .append("\n\n");

        int i = 1;
        for (Registrable r : registros) {
            sb.append(i++).append(". ").append(r.mostrarDatos()).append("\n");
        }

        if (incluirHistorial) {
            sb.append("\n=== HISTORIAL ===\n");
            for (int idx = historial.size() - 1; idx >= 0; idx--) {
                sb.append("- ").append(historial.get(idx)).append("\n");
            }
        }
        return sb.toString();
    }
}