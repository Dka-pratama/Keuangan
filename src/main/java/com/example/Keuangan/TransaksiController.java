package com.example.Keuangan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/")
public class TransaksiController {
    @Autowired
    private TransaksiRepository transaksiRepository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("daftarTransaksi", transaksiRepository.findAll());
        return "list";
    }

    @GetMapping("/tambah")
    public String formTambah(Model model){
        model.addAttribute("transaksi", new Transaksi());
        return "form";
    }
    
    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model) {
        Transaksi transaksi = transaksiRepository.findById(id).get();
        model.addAttribute("transaksi", transaksi);
        return "form";
    }

    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Transaksi transaksi){
        transaksiRepository.save(transaksi);
        return "redirect:/";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id) {
        transaksiRepository.deleteById(id);
        return "redirect:/";
    }
}
