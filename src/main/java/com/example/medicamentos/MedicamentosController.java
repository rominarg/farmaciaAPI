package com.example.medicamentos;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MedicamentosController {

    private final List<Medicamento> medicamentos = List.of(
            new Medicamento(
                    "paracetamol",
                    List.of("Dolex", "Panadol"),
                    List.of("oral", "rectal", "IV"),
                    "500-1000 mg cada 6-8h",
                    List.of("Fiebre", "Dolor leve a moderado"),
                    List.of("Insuficiencia hepática grave"),
                    List.of("Náuseas", "Hepatotoxicidad"),
                    List.of("No administrar con alcohol", "Controlar función hepática")
            ),
            new Medicamento(
                    "ibuprofeno",
                    List.of("Advil", "Motrin"),
                    List.of("oral"),
                    "400-600 mg cada 6-8h",
                    List.of("Fiebre", "Dolor", "Inflamación"),
                    List.of("Úlcera gástrica", "Insuficiencia renal"),
                    List.of("Dolor gástrico", "Náuseas"),
                    List.of("Administrar con alimentos", "Evitar con gastritis")
            ),
            new Medicamento(
                    "metoclopramida",
                    List.of("Primperan", "Plasil"),
                    List.of("oral", "IM", "IV"),
                    "10 mg cada 8h",
                    List.of("Náuseas", "Vómito"),
                    List.of("Hemorragia gastrointestinal", "Epilepsia"),
                    List.of("Somnolencia", "Diarrea"),
                    List.of("Observar signos extrapiramidales")
            ),
            new Medicamento(
                    "omeprazol",
                    List.of("Losec", "Zegerid"),
                    List.of("oral"),
                    "20-40 mg al día",
                    List.of("Acidez", "Gastritis", "Reflujo"),
                    List.of("Hipersensibilidad al fármaco"),
                    List.of("Dolor abdominal", "Flatulencia"),
                    List.of("Administrar en ayunas")
            ),
            new Medicamento(
                    "loratadina",
                    List.of("Claritin", "Alerpriv"),
                    List.of("oral"),
                    "10 mg una vez al día",
                    List.of("Rinitis", "Estornudos", "Picazón", "Alergia"),
                    List.of("Insuficiencia hepática grave"),
                    List.of("Somnolencia", "Sequedad bucal"),
                    List.of("Administrar preferiblemente en la noche")
            ),
            new Medicamento(
                    "amoxicilina",
                    List.of("Amoxil", "Trimox"),
                    List.of("oral"),
                    "500 mg cada 8h",
                    List.of("Infección respiratoria", "Fiebre"),
                    List.of("Alergia a penicilinas"),
                    List.of("Diarrea", "Erupciones cutáneas"),
                    List.of("Verificar antecedentes alérgicos")
            ),
            new Medicamento(
                    "diclofenaco",
                    List.of("Voltaren", "Artren"),
                    List.of("oral", "IM", "tópica"),
                    "50 mg cada 8h",
                    List.of("Dolor", "Inflamación"),
                    List.of("Úlcera gástrica", "Asma"),
                    List.of("Dolor abdominal", "Mareos"),
                    List.of("Usar mínima dosis eficaz")
            ),
            new Medicamento(
                    "salbutamol",
                    List.of("Ventolin", "ProAir"),
                    List.of("inhalación"),
                    "1-2 inhalaciones cada 4-6h",
                    List.of("Dificultad para respirar", "Tos", "Asma"),
                    List.of("Hipertiroidismo", "Arritmias"),
                    List.of("Temblor", "Taquicardia"),
                    List.of("Supervisar frecuencia cardiaca")
            ),
            new Medicamento(
                    "loperamida",
                    List.of("Imodium"),
                    List.of("oral"),
                    "2 mg después de evacuación",
                    List.of("Diarrea", "Cólicos"),
                    List.of("Colitis ulcerosa", "Diarrea infecciosa"),
                    List.of("Estreñimiento", "Dolor abdominal"),
                    List.of("Suspender si no hay mejora en 48h")
            ),
            new Medicamento(
                    "ketorolaco",
                    List.of("Dolac", "Toradol"),
                    List.of("oral", "IM", "IV"),
                    "10 mg cada 6h",
                    List.of("Dolor intenso", "Inflamación"),
                    List.of("Úlcera péptica activa", "Insuficiencia renal"),
                    List.of("Náuseas", "Somnolencia"),
                    List.of("Uso a corto plazo máx 5 días")
            )
    );

    // --- MÉTODOS CONTROLADORES ---

    // 1. Página de Inicio (Muestra todos)
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("medicamentos", medicamentos);
        return "index"; // Carga index.html
    }

    // 2. Buscador (Filtra por síntoma)
    @GetMapping("/buscar")
    public String buscar(@RequestParam String sintoma, Model model) {
        List<Medicamento> resultados = new ArrayList<>();

        // Lógica de búsqueda (Case insensitive: funciona con mayúsculas y minúsculas)
        for (Medicamento med : medicamentos) {
            for (String indicacion : med.getIndicaciones()) {
                if (indicacion.toLowerCase().contains(sintoma.toLowerCase())) {
                    resultados.add(med);
                    break; // Si ya coincide, pasa al siguiente medicamento para no repetirlo
                }
            }
        }

        // Enviamos la lista filtrada a la vista
        model.addAttribute("medicamentos", resultados);
        return "index"; // Vuelve a cargar index.html con los resultados
    }
}