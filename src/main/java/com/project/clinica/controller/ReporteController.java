package com.project.clinica.controller;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.clinica.entity.Medicamento;
import com.project.clinica.services.MedicamentoServices;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Controller
@RequestMapping("/reporte")
public class ReporteController {
	
	//cambio 3
	
	@Autowired
	private MedicamentoServices medicamentoService;
	//@Autowired
	//private BoletaService boletaService;
	@Autowired
	private DataSource dataSource;
	
		
	@RequestMapping("/medicamentos")
	public void medicamentos(HttpServletResponse response) {
		try {
			//invocar al método listarTodos
			List<Medicamento> lista=medicamentoService.listar();
			//acceder al reporte "reporteMedicamento.jrxml"
			/*File file=ResourceUtils.getFile("classpath:reporteMedicamento.jrxml");
			//crear objeto de la clase JasperReport para compilar el reporte
			JasperReport jasper=JasperCompileManager.compileReport(file.getAbsolutePath());
			
			//origen de datos "manipular lista"
			JRBeanCollectionDataSource origen=new JRBeanCollectionDataSource(lista);
			
			//Llenar el reporte con los datos
			JasperPrint jasperPrint=JasperFillManager.fillReport(jasper,null,origen);*/

			
			
			InputStream jasperStream = getClass().getResourceAsStream("/reporteMedicamento.jrxml");
	        JasperReport jasperReport = JasperCompileManager.compileReport(jasperStream);
	     // Crear fuente de datos
	        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(lista);

	        // Llenar reporte
	        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, dataSource);
			
			
			
			
			
			//salida del reporte en formato PDF
			//Configurar respuesta HTTP
			response.setContentType("application/pdf");
			
			//Enviar PDF al navegador
			OutputStream salida=response.getOutputStream();
			//exportar a pdf
			JasperExportManager.exportReportToPdfStream(jasperPrint,salida);		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@RequestMapping("/grafico")
	public void grafico(HttpServletResponse response) {
		try {
			//invocar al método listarTodos
			List<Medicamento> lista=medicamentoService.listar();
			//acceder al reporte "reporteMedicamento.jrxml"
			File file=ResourceUtils.getFile("classpath:reporteGrafico.jrxml");
			
			//crear objeto de la clase JasperReport para compilar el reporte
			JasperReport jasper=JasperCompileManager.compileReport(file.getAbsolutePath());
			
			//origen de datos "manipular lista"
			//JRBeanCollectionDataSource origen=new JRBeanCollectionDataSource(lista);
			
			//Llenar el reporte con los datos
			JasperPrint jasperPrint=JasperFillManager.fillReport(jasper,null,dataSource.getConnection());
			
			//salida del reporte en formato PDF
			//Configurar respuesta HTTP
			response.setContentType("application/pdf");//permite mostrar PDF en el navegador
			response.setHeader("Content-Disposition", "attachment; filename=reporteMedicamentos.pdf");//permite descarga
			
			
			
			//Enviar PDF al navegador
			OutputStream salida=response.getOutputStream();
			//exportar a pdf
			JasperExportManager.exportReportToPdfStream(jasperPrint,salida);		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	/*@RequestMapping("/buscarBoletaPorNumero")
	@ResponseBody
	public Boleta buscarBoletaPorNumero(@RequestParam("numero") int num) {
		return boletaService.findBoletaPorNumero(num);
	}
	@RequestMapping("/buscarDetallePorNumero")
	@ResponseBody
	public List<MedicamentoHasBoleta> buscarDetallePorNumero(@RequestParam("numero") int num) {
		return boletaService.findDetalleBoletaPorNumero(num);
	}
	@RequestMapping("/reporteBoletaPorNumero")
	public void reporteBoletaPorNumero(HttpServletResponse response,@RequestParam("numero") int num) {
		try {
			//invocar al método listarTodos
			List<MedicamentoHasBoleta> lista=boletaService.findDetalleBoletaPorNumero(num);
			//acceder al reporte "reporteMedicamento.jrxml"
			File file=ResourceUtils.getFile("classpath:reporte_boleta_por_numero.jrxml");
			//crear objeto de la clase JasperReport y manipular el objeto file
			JasperReport jasper=JasperCompileManager.compileReport(file.getAbsolutePath());
			//origen de datos "manipular lista"
			JRBeanCollectionDataSource origen=new JRBeanCollectionDataSource(lista);
			//crear reporte
			JasperPrint jasperPrint=JasperFillManager.fillReport(jasper,null,origen);
			//salida del reporte en formato PDF
			response.setContentType("application/pdf");
			//
			OutputStream salida=response.getOutputStream();
			//exportar a pdf
			JasperExportManager.exportReportToPdfStream(jasperPrint,salida);		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}*/
}
