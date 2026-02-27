package hiqqup.palette_backend.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

@Entity
public class Palette {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String slug;
    private String description;

    @OneToMany(mappedBy = "palette", cascade = CascadeType.ALL)
    @OrderBy("position ASC")
    private List<PaletteColor> paletteColors;

    @OneToMany(mappedBy = "palette")
    private List<PreviewImage> images;

    @OneToMany(mappedBy = "palette")
    private List<Comment> comments;

    @ManyToMany
    @JoinTable(
            name = "palette_tags",
            joinColumns = @JoinColumn(name = "palette_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<Tag> tags;

    @OneToMany(mappedBy = "palette")
    private Set<Like> likes;
}
