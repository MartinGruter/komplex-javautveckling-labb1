package se.iths.martin.komplexjavautvecklinglabb1.web;


import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import se.iths.martin.komplexjavautvecklinglabb1.model.AppUser;

import java.io.Serializable;

@Named
@SessionScoped
public class SessionBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private AppUser appUser;

    public String logout() {
        appUser = null;
        return "login.xhtml?faces-redirect=true";
    }

    public AppUser getAppUser() {
        return appUser;
    }

    public void setAppUser(AppUser appUser) {
        this.appUser = appUser;
    }
}
