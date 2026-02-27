package hiqqup.palette_backend.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    @ManyToMany(mappedBy = "tags") // This refers to the 'tags' field in Palette
    private Set<Palette> palettes;
}
