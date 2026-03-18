package se.iths.martin.komplexjavautvecklinglabb1.web;


import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.martin.komplexjavautvecklinglabb1.model.AppUser;
import se.iths.martin.komplexjavautvecklinglabb1.service.AppUserService;

@Named
@RequestScoped
public class LoginBean {
    private String username;
    private String password;
    private String errorMessage;
    @Inject
    private AppUserService appUserService;
    @Inject
    private SessionBean sessionBean;

    public String login() {
        AppUser user = appUserService.login(username, password);
        if (user != null) {
            sessionBean.setAppUser(user);
            return "appuser.xhtml?faces-redirect=true";
        } else {
            errorMessage = "Could not find user.";
            return null;
        }
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public AppUserService getAppUserService() {
        return appUserService;
    }

    public void setAppUserService(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
