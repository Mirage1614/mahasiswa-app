package id.ac.stis.mahasiswa.controller;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.service.MahasiswaService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final MahasiswaService service;

    public HomeController(MahasiswaService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        Page<Mahasiswa> halaman = service.findPage(null,
                PageRequest.of(0, 5, Sort.by("nim").ascending()));
        model.addAttribute("mahasiswaTerbaru", halaman.getContent());
        model.addAttribute("total", halaman.getTotalElements());
        return "mahasiswa/index";
    }
}