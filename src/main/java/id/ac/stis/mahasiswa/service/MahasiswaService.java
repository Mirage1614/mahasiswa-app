package id.ac.stis.mahasiswa.service;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import id.ac.stis.mahasiswa.repository.MahasiswaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MahasiswaService {

    private final MahasiswaRepository repository;

    public MahasiswaService(MahasiswaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Mahasiswa> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Mahasiswa findByNim(String nim) {
        return repository.findById(nim)
                .orElseThrow(() ->
                        new MahasiswaNotFoundException("Mahasiswa tidak ditemukan: " + nim));
    }

    public Mahasiswa save(Mahasiswa mahasiswa) {
        return repository.save(mahasiswa);
    }

    /** Update berdasarkan NIM: hanya nama, jurusan, dan tanggal lahir yang berubah. */
    public Mahasiswa update(String nim, Mahasiswa data) {
        Mahasiswa existing = findByNim(nim);
        existing.setNama(data.getNama());
        existing.setJurusan(data.getJurusan());
        existing.setTanggalLahir(data.getTanggalLahir());
        return repository.save(existing);
    }

    public void deleteByNim(String nim) {
        Mahasiswa mahasiswa = findByNim(nim);
        repository.delete(mahasiswa);
    }

    @Transactional(readOnly = true)
    public List<Mahasiswa> search(String keyword) {
        return repository.findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
                keyword, keyword
        );
    }

    @Transactional(readOnly = true)
    public boolean existsByNim(String nim) {
        return nim != null && repository.existsById(nim);
    }

    @Transactional(readOnly = true)
    public Page<Mahasiswa> findPage(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll(pageable);
        }
        return repository.findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
                keyword, keyword, pageable);
    }
}