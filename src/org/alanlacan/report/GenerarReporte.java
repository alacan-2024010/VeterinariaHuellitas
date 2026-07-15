package org.alanlacan.report;

import java.io.File;
import java.io.InputStream;
import java.util.Map;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;
import org.alanlacan.db.Conexion;

public class GenerarReporte {
    
    public static void mostrarReporte(String nombreReporte, String titulo, Map parametros){
        InputStream reporte = GenerarReporte.class.getResourceAsStream(nombreReporte);
        if (!parametros.containsKey("hojaMembretada")) {
            InputStream hojaMembretada = GenerarReporte.class.getResourceAsStream("/org/alanlacan/image/HojaMembretada.jpg");
            if (hojaMembretada == null) {
                System.out.println("No se encontro la imagen de la hoja membretada en /org/alanlacan/image/HojaMembretada.jpg");
            }
            parametros.put("hojaMembretada",hojaMembretada);
        }
        
        try {
            JasperReport reporteMaestro = (JasperReport) JRLoader.loadObject(reporte);
            
            //conexion de la instancia y de conexion del patron singleton
            JasperPrint reporteImpreso = JasperFillManager.fillReport(reporteMaestro, parametros, Conexion.getInstancia().getConexion());
            JasperViewer visor = new JasperViewer(reporteImpreso, false);
            visor.setTitle(titulo);
            visor.setVisible(true);
        } catch (Exception e) {
            System.out.println("Error al generar el reporte");
            e.printStackTrace();
        }
    }
}
