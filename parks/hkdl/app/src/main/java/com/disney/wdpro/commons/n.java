package com.disney.wdpro.commons;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class n {
    private c appBuildConfig;
    private String appBuildInfo;
    private String appId;
    private p appIdentifier;
    private int appNameResource;
    private int appVersionCode;
    private String appVersionName;
    private b databaseNameProvider;
    private String destinationCode;
    private String destinationId;
    private String dpepDatabaseName;
    private boolean release;

    public static class a {
        private c appBuildConfig;
        private String appBuildInfo;
        private String appId;
        private p appIdentifier;
        private int appNameResource;
        private int appVersionCode;
        private String appVersionName;
        private b databaseNameProvider;
        private String destinationCode;
        private String destinationId;
        private String dpepDatabaseName;
        private Boolean release;

        public n m() {
            com.google.common.base.p.t(this.appId, "An appId for the app should be provided");
            com.google.common.base.p.t(this.appVersionName, "An appVersionName for the app should be provided");
            com.google.common.base.p.t(this.destinationCode, "A destination code for the app should be provided");
            com.google.common.base.p.t(this.appBuildInfo, "An appBuildInfo for the app should be provided");
            com.google.common.base.p.t(this.release, "An isRelease value for the app should be provided");
            com.google.common.base.p.e(this.appVersionCode > 0, "An appVersionCode for the app should be provided");
            com.google.common.base.p.e(this.appNameResource > 0, "An appNameResource for the app should be provided");
            com.google.common.base.p.t(this.appBuildConfig, "An App build config for the app should be provided");
            com.google.common.base.p.t(this.appIdentifier, "An App identifier to know which park app is should be provided");
            return new n(this);
        }

        public a n(c cVar) {
            this.appBuildConfig = cVar;
            return this;
        }

        public a o(String str) {
            this.appBuildInfo = str;
            return this;
        }

        public a p(String str) {
            this.appId = str;
            return this;
        }

        public a q(p pVar) {
            this.appIdentifier = pVar;
            return this;
        }

        public a r(int i) {
            this.appNameResource = i;
            return this;
        }

        public a s(int i) {
            this.appVersionCode = i;
            return this;
        }

        public a t(String str) {
            this.appVersionName = str;
            return this;
        }

        public a u(b bVar) {
            this.databaseNameProvider = bVar;
            return this;
        }

        public a v(String str) {
            this.destinationCode = str;
            return this;
        }

        public a w(String str) {
            this.destinationId = str;
            return this;
        }

        public a x(Boolean bool) {
            this.release = bool;
            return this;
        }
    }

    public interface b {
        String a();

        String b();
    }

    public c a() {
        return this.appBuildConfig;
    }

    public String b() {
        return this.appBuildInfo;
    }

    public p c() {
        return this.appIdentifier;
    }

    public int d() {
        return this.appNameResource;
    }

    public int e() {
        return this.appVersionCode;
    }

    public String f() {
        return this.appVersionName;
    }

    public b g() {
        return this.databaseNameProvider;
    }

    public String h() {
        return this.destinationCode;
    }

    public String i() {
        return this.destinationId;
    }

    public boolean j() {
        return this.release;
    }

    private n(a aVar) {
        this.appVersionCode = aVar.appVersionCode;
        this.appNameResource = aVar.appNameResource;
        this.release = aVar.release.booleanValue();
        this.appId = aVar.appId;
        this.appVersionName = aVar.appVersionName;
        this.appBuildInfo = aVar.appBuildInfo;
        this.destinationCode = aVar.destinationCode;
        this.destinationId = aVar.destinationId;
        this.appBuildConfig = aVar.appBuildConfig;
        this.appIdentifier = aVar.appIdentifier;
        this.dpepDatabaseName = aVar.dpepDatabaseName;
        this.databaseNameProvider = aVar.databaseNameProvider;
    }
}
