package com.disney.wdpro.commons;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ParkAppConfiguration {
    private AppBuildConfig appBuildConfig;
    private String appBuildInfo;
    private String appId;
    private ParkAppIdentifier appIdentifier;
    private int appNameResource;
    private int appVersionCode;
    private String appVersionName;
    private String destinationCode;
    private String destinationId;
    private String dpepDatabaseName;
    private boolean release;

    public interface DatabaseNameProvider {
    }

    private ParkAppConfiguration(Builder builder) {
        this.appVersionCode = builder.appVersionCode;
        this.appNameResource = builder.appNameResource;
        this.release = builder.release.booleanValue();
        this.appId = builder.appId;
        this.appVersionName = builder.appVersionName;
        this.appBuildInfo = builder.appBuildInfo;
        this.destinationCode = builder.destinationCode;
        this.destinationId = builder.destinationId;
        this.appBuildConfig = builder.appBuildConfig;
        this.appIdentifier = builder.appIdentifier;
        this.dpepDatabaseName = builder.dpepDatabaseName;
        Builder.access$1100(builder);
    }

    public int getAppNameResource() {
        return this.appNameResource;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppVersionName() {
        return this.appVersionName;
    }

    public String getAppBuildInfo() {
        return this.appBuildInfo;
    }

    public String getDestinationId() {
        return this.destinationId;
    }

    public ParkAppIdentifier getAppIdentifier() {
        return this.appIdentifier;
    }

    public boolean isRelease() {
        return this.release;
    }

    public static class Builder {
        private AppBuildConfig appBuildConfig;
        private String appBuildInfo;
        private String appId;
        private ParkAppIdentifier appIdentifier;
        private int appNameResource;
        private int appVersionCode;
        private String appVersionName;
        private String destinationCode;
        private String destinationId;
        private String dpepDatabaseName;
        private Boolean release;

        static /* synthetic */ DatabaseNameProvider access$1100(Builder builder) {
            builder.getClass();
            return null;
        }

        public Builder withAppVersionCode(int i) {
            this.appVersionCode = i;
            return this;
        }

        public Builder withAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder withAppVersionName(String str) {
            this.appVersionName = str;
            return this;
        }

        public Builder withAppNameResource(int i) {
            this.appNameResource = i;
            return this;
        }

        public Builder withAppBuildInfo(String str) {
            this.appBuildInfo = str;
            return this;
        }

        public Builder withDestinationCode(String str) {
            this.destinationCode = str;
            return this;
        }

        public Builder withIsRelease(Boolean bool) {
            this.release = bool;
            return this;
        }

        public Builder withAppBuildConfig(AppBuildConfig appBuildConfig) {
            this.appBuildConfig = appBuildConfig;
            return this;
        }

        public Builder withAppIdentifier(ParkAppIdentifier parkAppIdentifier) {
            this.appIdentifier = parkAppIdentifier;
            return this;
        }

        public ParkAppConfiguration build() {
            Preconditions.checkNotNull(this.appId, "An appId for the app should be provided");
            Preconditions.checkNotNull(this.appVersionName, "An appVersionName for the app should be provided");
            Preconditions.checkNotNull(this.destinationCode, "A destination code for the app should be provided");
            Preconditions.checkNotNull(this.appBuildInfo, "An appBuildInfo for the app should be provided");
            Preconditions.checkNotNull(this.release, "An isRelease value for the app should be provided");
            Preconditions.checkArgument(this.appVersionCode > 0, "An appVersionCode for the app should be provided");
            Preconditions.checkArgument(this.appNameResource > 0, "An appNameResource for the app should be provided");
            Preconditions.checkNotNull(this.appBuildConfig, "An App build config for the app should be provided");
            Preconditions.checkNotNull(this.appIdentifier, "An App identifier to know which park app is should be provided");
            return new ParkAppConfiguration(this);
        }
    }
}
