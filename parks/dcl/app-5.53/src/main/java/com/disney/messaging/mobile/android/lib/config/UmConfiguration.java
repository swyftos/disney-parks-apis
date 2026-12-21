package com.disney.messaging.mobile.android.lib.config;

import com.disney.messaging.mobile.android.lib.util.ObjectUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UmConfiguration {
    private String appId;
    private String authzClientSecret;
    private String authzClientid;
    private String authzServiceUrl;
    private boolean autoGuestEnabled;
    private String businessUnit;
    private int defaultBuListPageSize;
    private int defaultInboxListPageSize;
    private String inboxId;
    private boolean locationServicesBackgroundUpdatesEnabled;
    private boolean locationServicesEnabled;
    private boolean locationServicesFuzzEnabled;
    private int locationServicesObfuscationMeters;
    private String locationServicesUpdateServerFrequency;
    private String logLevel;
    private String notificationTitle;
    private String umServiceBaseUrl;

    private UmConfiguration(Builder builder) {
        this.authzClientid = builder.authzClientid;
        this.authzClientSecret = builder.authzClientSecret;
        this.umServiceBaseUrl = builder.umServiceBaseUrl;
        this.authzServiceUrl = builder.authzServiceUrl;
        this.businessUnit = builder.businessUnit;
        this.appId = builder.appId;
        this.locationServicesEnabled = builder.locationServicesEnabled;
        this.locationServicesBackgroundUpdatesEnabled = builder.locationServicesBackgroundUpdatesEnabled;
        this.locationServicesFuzzEnabled = builder.locationServicesFuzzEnabled;
        this.locationServicesObfuscationMeters = builder.locationServicesObfuscationMeters;
        this.locationServicesUpdateServerFrequency = builder.locationServicesUpdateServerFrequency;
        this.autoGuestEnabled = builder.autoGuestEnabled;
        this.inboxId = builder.inboxId;
        this.defaultBuListPageSize = builder.defaultBuListPageSize;
        this.defaultInboxListPageSize = builder.defaultInboxListPageSize;
        this.logLevel = builder.logLevel;
        this.notificationTitle = builder.notificationTitle;
    }

    public String getAuthzClientid() {
        return this.authzClientid;
    }

    public String getAuthzClientSecret() {
        return this.authzClientSecret;
    }

    public String getUmServiceBaseUrl() {
        return this.umServiceBaseUrl;
    }

    public String getAuthzServiceUrl() {
        return this.authzServiceUrl;
    }

    public String getAppId() {
        return this.appId;
    }

    public boolean isLocationServicesEnabled() {
        return this.locationServicesEnabled;
    }

    public boolean isLocationServicesBackgroundUpdatesEnabled() {
        return this.locationServicesBackgroundUpdatesEnabled;
    }

    public boolean isLocationServicesFuzzEnabled() {
        return this.locationServicesFuzzEnabled;
    }

    public int getLocationServicesObfuscationMeters() {
        return this.locationServicesObfuscationMeters;
    }

    public String getLocationServicesUpdateServerFrequency() {
        return this.locationServicesUpdateServerFrequency;
    }

    public boolean isAutoGuestEnabled() {
        return this.autoGuestEnabled;
    }

    public String getInboxId() {
        return this.inboxId;
    }

    public int getDefaultInboxListPageSize() {
        return this.defaultInboxListPageSize;
    }

    public String getLogLevel() {
        return this.logLevel;
    }

    public static class Builder {
        private String authzClientSecret;
        private String authzClientid;
        private String authzServiceUrl;
        private boolean autoGuestEnabled;
        private boolean locationServicesBackgroundUpdatesEnabled;
        private boolean locationServicesEnabled;
        private boolean locationServicesFuzzEnabled;
        private String umServiceBaseUrl;
        private String businessUnit = "NEED_TO_BE_DEFINED";
        private String appId = "NEED_TO_BE_DEFINED";
        private int locationServicesObfuscationMeters = 1000;
        private String locationServicesUpdateServerFrequency = "Best";
        private String inboxId = "NO_INBOX_DOMAIN_ID";
        private int defaultBuListPageSize = 20;
        private int defaultInboxListPageSize = 20;
        private String logLevel = "ERROR";
        private String notificationTitle = "Disney Notification";

        public Builder withAuthzClientid(String str) {
            this.authzClientid = str;
            return this;
        }

        public Builder withAuthzClientSecret(String str) {
            this.authzClientSecret = str;
            return this;
        }

        public Builder withUmServiceBaseUrl(String str) {
            this.umServiceBaseUrl = str;
            return this;
        }

        public Builder withAuthzServiceUrl(String str) {
            this.authzServiceUrl = str;
            return this;
        }

        public Builder withBusinessUnit(String str) {
            this.businessUnit = str;
            return this;
        }

        public Builder withAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder withLogLevel(String str) {
            this.logLevel = str;
            return this;
        }

        public UmConfiguration build() {
            ObjectUtils.requireNonNull(this.authzClientid, "An authzClientid code for the app should be provided");
            ObjectUtils.requireNonNull(this.authzClientSecret, "An authzClientSecret for the app should be provided");
            ObjectUtils.requireNonNull(this.umServiceBaseUrl, "An umServiceBaseUrl value for the app should be provided");
            ObjectUtils.requireNonNull(this.authzServiceUrl, "An authzServiceUrl for the app should be provided");
            return new UmConfiguration(this);
        }
    }
}
