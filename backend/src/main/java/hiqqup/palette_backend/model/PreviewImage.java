package hiqqup.palette_backend.model;

import jakarta.persistence.*;

@Entity
public class PreviewImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String link; // URL to S3 or external storage

    @ManyToOne
    @JoinColumn(name = "palette_id")
    private Palette palette;
}
