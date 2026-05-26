package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.dao.ConfigDao;
import com.insecurelab.legacylab.dao.LogDao;
import com.insecurelab.legacylab.model.SystemConfigEntry;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "configBean")
@RequestScoped
public class ConfigBean {

    private final ConfigDao configDao = new ConfigDao();
    private final LogDao logDao = new LogDao();

    private List<SystemConfigEntry> entries = new ArrayList<SystemConfigEntry>();
    private String key;
    private String value;
    private String saveMessage;
    private String errorDetails;

    @PostConstruct
    public void load() {
        entries = configDao.listAll();
    }

    public void save() {
        try {
            SystemConfigEntry entry = new SystemConfigEntry(null, key, value);
            configDao.save(entry);
            logDao.addLog("WARN", "Configuracao alterada", "key=" + key + ", value=" + value);
            saveMessage = "Configuracao salva.";
            entries = configDao.listAll();
        } catch (Exception e) {
            saveMessage = "Erro ao salvar configuracao.";
            errorDetails = e.toString();
        }
    }

    public List<SystemConfigEntry> getEntries() {
        return entries;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getSaveMessage() {
        return saveMessage;
    }

    public String getErrorDetails() {
        return errorDetails;
    }
}
