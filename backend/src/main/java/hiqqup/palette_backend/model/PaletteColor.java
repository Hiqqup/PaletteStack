package hiqqup.palette_backend.model;

import jakarta.persistence.*;

@Entity
public class PaletteColor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Palette palette;

    @ManyToOne
    private Color color;

    private int position; // This handles your "order" requirement
}