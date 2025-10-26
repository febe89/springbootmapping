package com.social.media.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "groups")
    @JsonIgnore
    private Set<SocialUser> socialUsers = new HashSet<>();

    @Override
    public boolean equals(Object o) {

        if (o == null || getClass() != o.getClass()) return false;
        SocialGroup group = (SocialGroup) o;
        return Objects.equals(id, group.id) && Objects.equals(socialUsers, group.socialUsers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, socialUsers);
    }
}
