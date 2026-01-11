package me.abdulhamid.user_auth.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import me.abdulhamid.user_auth.entity.UserEntity;

public class User {

    public long id;
    public String provider;
    public String providerAccountId;
    public String name;
    public String email;
    public String image;

    public User(long id, String provider, String providerAccountId, String name, String email, String image) {
        this.id = id;
        this.provider = provider;
        this.name = name;
        this.email = email;
        this.image = image;
    }

    public User(UserEntity userEntity) {
        if (userEntity != null) {
            this.id = userEntity.id;
            this.provider = userEntity.provider;
            this.name = userEntity.name;
            this.email = userEntity.email;
            this.image = userEntity.image;
        }
    }

    public User() {}
}
