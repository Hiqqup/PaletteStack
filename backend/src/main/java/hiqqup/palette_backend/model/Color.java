package hiqqup.palette_backend.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Color {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 7)
    private String hexCode; // e.g., "#FF5733"

    private String name; // Optional: "Sunset Orange"

    @OneToMany(mappedBy = "color")
    private List<PaletteColor> paletteAssociations;
}