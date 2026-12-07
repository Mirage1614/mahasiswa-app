package id.ac.stis.mahasiswa.controller;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.service.MahasiswaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    private final MahasiswaService service;

    public MahasiswaController(MahasiswaService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "nim") String sortBy,
                       @RequestParam(defaultValue = "asc") String dir,
                       Model model) {
        if (!List.of("nim", "nama", "jurusan", "tanggalLahir").contains(sortBy)) {
            sortBy = "nim";
        }
        Sort sort = dir.equals("desc") ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Page<Mahasiswa> hasil = service.findPage(keyword,
                PageRequest.of(Math.max(page, 0), 5, sort));

        model.addAttribute("mahasiswaList", hasil.getContent());
        model.addAttribute("halaman", hasil);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("dir", dir.equals("desc") ? "desc" : "asc");
        return "mahasiswa/list";
    }

    // ---------- CREATE ----------
    @GetMapping("/baru")
    public String createForm(Model model) {
        model.addAttribute("mahasiswa", new Mahasiswa());
        model.addAttribute("formTitle", "Tambah Mahasiswa");
        model.addAttribute("editMode", false);
        return "mahasiswa/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirect) {
        // Cegah data lama tertimpa diam-diam bila NIM sudah ada
        if (!result.hasFieldErrors("nim") && service.existsByNim(mahasiswa.getNim())) {
            result.rejectValue("nim", "nim.duplikat", "NIM sudah digunakan");
        }
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Tambah Mahasiswa");
            model.addAttribute("editMode", false);
            return "mahasiswa/form";
        }
        service.save(mahasiswa);
        redirect.addFlashAttribute("success", "Data mahasiswa berhasil disimpan.");
        return "redirect:/mahasiswa";
    }

    // ---------- READ (detail) ----------
    @GetMapping("/{nim}")
    public String detail(@PathVariable String nim, Model model) {
        model.addAttribute("mahasiswa", service.findByNim(nim));
        return "mahasiswa/detail";
    }

    // ---------- UPDATE ----------
    @GetMapping("/{nim}/edit")
    public String editForm(@PathVariable String nim, Model model) {
        model.addAttribute("mahasiswa", service.findByNim(nim));
        model.addAttribute("formTitle", "Edit Mahasiswa");
        model.addAttribute("editMode", true);
        return "mahasiswa/form";
    }

    @PostMapping("/{nim}")
    public String update(@PathVariable String nim,
                         @Valid @ModelAttribute("mahasiswa") Mahasiswa mahasiswa,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirect) {
        mahasiswa.setNim(nim); // NIM selalu diambil dari URL, tidak dari input form
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Edit Mahasiswa");
            model.addAttribute("editMode", true);
            return "mahasiswa/form";
        }
        service.update(nim, mahasiswa);
        redirect.addFlashAttribute("success", "Data mahasiswa berhasil diperbarui.");
        return "redirect:/mahasiswa";
    }

    // ---------- DELETE ----------
    @PostMapping("/{nim}/hapus")
    public String delete(@PathVariable String nim,
                         RedirectAttributes redirect) {
        service.deleteByNim(nim);
        redirect.addFlashAttribute("success", "Data mahasiswa berhasil dihapus.");
        return "redirect:/mahasiswa";
    }
}