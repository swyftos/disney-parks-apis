package com.disney.hkdlar.di;

import com.disney.hkdlar.di.interfaces.HKDLAREnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class HKDLAREnvironmentModel implements HKDLAREnvironment {
    private String arApiBaseUrl;
    private String arCdnBaseUrl;
    private String envName;

    public HKDLAREnvironmentModel() {
    }

    @Override // com.disney.hkdlar.di.interfaces.HKDLAREnvironment
    public String getARAPIBaseUrl() {
        return this.arApiBaseUrl;
    }

    @Override // com.disney.hkdlar.di.interfaces.HKDLAREnvironment
    public String getARCDNBaseUrl() {
        return this.arCdnBaseUrl;
    }

    @Override // com.disney.hkdlar.di.interfaces.HKDLAREnvironment
    public String getEnvName() {
        return this.envName;
    }

    public HKDLAREnvironmentModel(HKDLAREnvironmentModel hKDLAREnvironmentModel) {
        this.arApiBaseUrl = hKDLAREnvironmentModel.arApiBaseUrl;
        this.arCdnBaseUrl = hKDLAREnvironmentModel.arCdnBaseUrl;
        this.envName = hKDLAREnvironmentModel.envName;
    }
}
