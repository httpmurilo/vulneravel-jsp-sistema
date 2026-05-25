package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.dao.UserDao;
import com.insecurelab.legacylab.model.User;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "userBean")
@ViewScoped
public class UserBean implements Serializable {

    private final UserDao userDao = new UserDao();

    @ManagedProperty(value = "#{sessionBean}")
    private SessionBean sessionBean;

    private String filter;
    private String selectedUserId;
    private User selectedUser;
    private List<User> users = new ArrayList<User>();

    @PostConstruct
    public void init() {
        loadUsers();
    }

    public void loadUsers() {
        users = userDao.listUsers(filter);
    }

    public void findUser() {
        if (selectedUserId != null && !selectedUserId.trim().isEmpty()) {
            selectedUser = userDao.findById(selectedUserId);
        }
    }

    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter;
    }

    public String getSelectedUserId() {
        return selectedUserId;
    }

    public void setSelectedUserId(String selectedUserId) {
        this.selectedUserId = selectedUserId;
    }

    public User getSelectedUser() {
        return selectedUser;
    }

    public void setSelectedUser(User selectedUser) {
        this.selectedUser = selectedUser;
    }

    public List<User> getUsers() {
        return users;
    }

    public SessionBean getSessionBean() {
        return sessionBean;
    }

    public void setSessionBean(SessionBean sessionBean) {
        this.sessionBean = sessionBean;
    }
}
