package id.ac.stis.mahasiswa.repository;

import id.ac.stis.mahasiswa.entity.Mahasiswa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MahasiswaRepository
        extends JpaRepository<Mahasiswa, String> {
    List<Mahasiswa> findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
            String nim, String nama
    );
    Page<Mahasiswa> findByNimContainingIgnoreCaseOrNamaContainingIgnoreCase(
            String nim, String nama, Pageable pageable
    );
}