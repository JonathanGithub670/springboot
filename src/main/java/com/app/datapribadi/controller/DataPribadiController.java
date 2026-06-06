package com.app.datapribadi.controller;

import com.app.datapribadi.model.DataPribadi;
import com.app.datapribadi.service.DataPribadiService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
public class DataPribadiController {

    private final DataPribadiService service;

    // Constructor injection
    public DataPribadiController(DataPribadiService service) {
        this.service = service;
    }

    // ============================
    // Home - Redirect to list
    // ============================
    @GetMapping("/")
    public String home() {
        return "redirect:/data-pribadi";
    }

    // ============================
    // List all data
    // ============================
    @GetMapping("/data-pribadi")
    public String index(Model model) {
        List<DataPribadi> dataList = service.findAll();
        model.addAttribute("dataList", dataList);
        model.addAttribute("searchNik", "");
        model.addAttribute("searchNama", "");
        return "index";
    }

    // ============================
    // Search data
    // ============================
    @GetMapping("/data-pribadi/search")
    public String search(@RequestParam(value = "nik", required = false) String nik,
                         @RequestParam(value = "nama", required = false) String nama,
                         Model model) {
        List<DataPribadi> dataList = service.search(nik, nama);
        model.addAttribute("dataList", dataList);
        model.addAttribute("searchNik", nik != null ? nik : "");
        model.addAttribute("searchNama", nama != null ? nama : "");
        return "index";
    }

    // ============================
    // Show add form
    // ============================
    @GetMapping("/data-pribadi/add")
    public String showAddForm(Model model) {
        model.addAttribute("dataPribadi", new DataPribadi());
        model.addAttribute("mode", "add");
        model.addAttribute("negaraList", getNegaraList());
        return "form";
    }

    // ============================
    // Save new data
    // ============================
    @PostMapping("/data-pribadi/save")
    public String save(@Valid DataPribadi dataPribadi,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("mode", "add");
            model.addAttribute("negaraList", getNegaraList());
            return "form";
        }

        if (service.existsByNik(dataPribadi.getNik())) {
            bindingResult.rejectValue("nik", "error.dataPribadi", "NIK sudah terdaftar");
            model.addAttribute("mode", "add");
            model.addAttribute("negaraList", getNegaraList());
            return "form";
        }

        service.save(dataPribadi);
        redirectAttributes.addFlashAttribute("successMessage", "Data berhasil ditambahkan!");
        return "redirect:/data-pribadi";
    }

    // ============================
    // Show edit form
    // ============================
    @GetMapping("/data-pribadi/edit/{nik}")
    public String showEditForm(@PathVariable("nik") String nik, Model model,
                               RedirectAttributes redirectAttributes) {
        Optional<DataPribadi> data = service.findByNik(nik);
        if (data.isPresent()) {
            model.addAttribute("dataPribadi", data.get());
            model.addAttribute("mode", "edit");
            model.addAttribute("negaraList", getNegaraList());
            return "form";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Data dengan NIK " + nik + " tidak ditemukan!");
            return "redirect:/data-pribadi";
        }
    }

    // ============================
    // Show detail view
    // ============================
    @GetMapping("/data-pribadi/detail/{nik}")
    public String showDetail(@PathVariable("nik") String nik, Model model,
                             RedirectAttributes redirectAttributes) {
        Optional<DataPribadi> data = service.findByNik(nik);
        if (data.isPresent()) {
            model.addAttribute("dataPribadi", data.get());
            model.addAttribute("mode", "detail");
            model.addAttribute("negaraList", getNegaraList());
            return "form";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Data dengan NIK " + nik + " tidak ditemukan!");
            return "redirect:/data-pribadi";
        }
    }

    // ============================
    // Update existing data
    // ============================
    @PostMapping("/data-pribadi/update")
    public String update(@Valid DataPribadi dataPribadi,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("mode", "edit");
            model.addAttribute("negaraList", getNegaraList());
            return "form";
        }

        service.save(dataPribadi);
        redirectAttributes.addFlashAttribute("successMessage", "Data berhasil diperbarui!");
        return "redirect:/data-pribadi";
    }

    // ============================
    // Delete data
    // ============================
    @GetMapping("/data-pribadi/delete/{nik}")
    public String delete(@PathVariable("nik") String nik, RedirectAttributes redirectAttributes) {
        if (service.existsByNik(nik)) {
            service.deleteByNik(nik);
            redirectAttributes.addFlashAttribute("successMessage", "Data berhasil dihapus!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Data dengan NIK " + nik + " tidak ditemukan!");
        }
        return "redirect:/data-pribadi";
    }

    // ============================
    // Helper: Populate country list
    // ============================
    private List<String> getNegaraList() {
        return Arrays.asList(
                "Indonesia",
                "Malaysia",
                "Singapura",
                "Thailand",
                "Filipina",
                "Vietnam",
                "Brunei",
                "Myanmar",
                "Kamboja",
                "Laos",
                "Jepang",
                "Korea Selatan",
                "Tiongkok",
                "India",
                "Australia",
                "Amerika Serikat",
                "Inggris",
                "Jerman",
                "Perancis",
                "Lainnya"
        );
    }
}
