package se.iths.martin.komplexjavautvecklinglabb1.repository;

import se.iths.martin.komplexjavautvecklinglabb1.model.AppUser;

import java.util.List;

public interface AppUserRepository {
    AppUser save(AppUser user);

    List<AppUser> findAll();

    AppUser findByUsernameAndPassword(String username, String password);
}
