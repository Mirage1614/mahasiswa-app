package id.ac.stis.mahasiswa.controller;

import id.ac.stis.mahasiswa.service.MahasiswaNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MahasiswaNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(MahasiswaNotFoundException ex, Model model) {
        model.addAttribute("pesan", ex.getMessage());
        return "error/404";
    }

    @ExceptionHandler(DataAccessException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleDatabaseError(DataAccessException ex, Model model) {
        log.error("Kegagalan akses database", ex);
        model.addAttribute("pesan",
                "Operasi database gagal. Periksa koneksi MySQL atau data yang dimasukkan, lalu coba lagi.");
        return "error/500";
    }
}