package com.disney.wdpro.commons.environment;

import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.harvest.ConfigurationName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaseEnvironment {
    private String centralDomain;
    private String domain;
    private String serviceBaseUrl;
    private String staticServiceBaseUrl;

    public BaseEnvironment() {
    }

    public BaseEnvironment(BaseEnvironment baseEnvironment) {
        this.serviceBaseUrl = baseEnvironment.getServiceBaseUrl();
        this.staticServiceBaseUrl = baseEnvironment.getStaticServiceBaseUrl();
        this.domain = baseEnvironment.getDomain();
        this.centralDomain = baseEnvironment.getCentralDomain();
    }

    private String getUrlByRegExpression(String str, String str2, String str3) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(str2);
        Preconditions.checkNotNull(str3);
        return str.contains(str2) ? str.replaceFirst(str2, str3) : str;
    }

    public String getCentralDomain() {
        return this.centralDomain;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getServiceBaseUrl() {
        return this.serviceBaseUrl;
    }

    public String getStaticServiceBaseUrl() {
        return this.staticServiceBaseUrl;
    }

    protected String getUrlByFormat(String str) {
        return getUrlByFormat(str, this.serviceBaseUrl);
    }

    protected String getUrlByFormat(String str, String str2) {
        Preconditions.checkNotNull(str2);
        Preconditions.checkNotNull(str);
        return !str.startsWith("http") ? String.format(str, str2) : str;
    }

    protected String getUrlByRegExpression(String str, String str2) {
        return getUrlByRegExpression(str, ConfigurationName.TCP_PING_HOST, str2);
    }

    public void setCentralDomain(String str) {
        this.centralDomain = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setServiceBaseUrl(String str) {
        this.serviceBaseUrl = str;
    }

    public void setStaticServiceBaseUrl(String str) {
        this.staticServiceBaseUrl = str;
    }
}
