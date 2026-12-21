package com.go.disney.disneycruise.athome.profile.settings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Config {
    private boolean internationalPhonesEnabled;
    private String localReservationApi;
    private int logLevel;
    private boolean phoneOnPaymentMethods;
    private boolean proxyEnabled;
    private String proxyIp;
    private String proxyPort;
    private boolean screenRecordingEnabled;
    private String selectedEnvironment;
    private int serviceTimeout;

    public Config() {
    }

    public Config(String selectedEnvironment, int logLevel, int serviceTimeout) {
        this.selectedEnvironment = selectedEnvironment;
        this.logLevel = logLevel;
        this.serviceTimeout = serviceTimeout;
    }

    void setSelectedEnvironment(String selectedEnvironment) {
        this.selectedEnvironment = selectedEnvironment;
    }

    String getSelectedEnvironment() {
        return this.selectedEnvironment;
    }

    public int getServiceTimeout() {
        return this.serviceTimeout;
    }

    int getLogLevel() {
        return this.logLevel;
    }

    void setScreenRecordingEnabled(boolean screenRecordingEnabled) {
        this.screenRecordingEnabled = screenRecordingEnabled;
    }

    boolean isScreenRecordingEnabled() {
        return this.screenRecordingEnabled;
    }

    void setPhoneOnPaymentMethodsEnabled(boolean phoneOnPaymentMethodsEnabled) {
        this.phoneOnPaymentMethods = phoneOnPaymentMethodsEnabled;
    }

    boolean isPhoneOnPaymentMethodsEnabled() {
        return this.phoneOnPaymentMethods;
    }

    void setInternationalPhonesEnabled(boolean internationalPhonesEnabled) {
        this.internationalPhonesEnabled = internationalPhonesEnabled;
    }

    boolean isInternationalPhonesEnabled() {
        return this.internationalPhonesEnabled;
    }

    public boolean isProxyEnabled() {
        return this.proxyEnabled;
    }

    void setProxyEnabled(boolean proxyEnabled) {
        this.proxyEnabled = proxyEnabled;
    }

    public String getProxyIp() {
        return this.proxyIp;
    }

    void setProxyIp(String proxyIp) {
        this.proxyIp = proxyIp;
    }

    public String getProxyPort() {
        return this.proxyPort;
    }

    void setProxyPort(String proxyPort) {
        this.proxyPort = proxyPort;
    }

    public String getLocalReservationApi() {
        return this.localReservationApi;
    }

    void setLocalReservationApi(String localReservationApi) {
        this.localReservationApi = localReservationApi;
    }
}
