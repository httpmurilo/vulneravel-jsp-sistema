package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.dao.LogDao;
import com.insecurelab.legacylab.model.AuditLogEntry;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "logsBean")
@RequestScoped
public class LogsBean {

    private final LogDao logDao = new LogDao();

    private String limitText = "50";
    private List<AuditLogEntry> logs = new ArrayList<AuditLogEntry>();

    @PostConstruct
    public void init() {
        refresh();
    }

    public void refresh() {
        logs = logDao.listRecent(limitText);
    }

    public String getLimitText() {
        return limitText;
    }

    public void setLimitText(String limitText) {
        this.limitText = limitText;
    }

    public List<AuditLogEntry> getLogs() {
        return logs;
    }
}
