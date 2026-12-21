package com.go.disney.disneycruise.athome.vendomatic;

import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.vendomatic.VendomaticEnvironment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VendomaticConfigEnvironment implements VendomaticEnvironment {
    private final Settings selectedEnv;

    public VendomaticConfigEnvironment(Settings selectedEnv) {
        this.selectedEnv = selectedEnv;
    }

    @Override // com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getAuthTokenUrl() {
        return this.selectedEnv.getEnvironment().getAuthTokenUrl();
    }

    @Override // com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getConfigurationBaseUrl() {
        return this.selectedEnv.getEnvironment().getConfigurationBaseUrl();
    }

    @Override // com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getClientId() {
        if (this.selectedEnv.getEnvironmentName().equalsIgnoreCase(ConfigValueConstants.LATEST_ENV) || this.selectedEnv.getEnvironmentName().equalsIgnoreCase(ConfigValueConstants.STAGE_ENV)) {
            return "TPR-DCL-NAVIGATOR-LBSDK.AND-STAGE";
        }
        return ConfigValueConstants.VENDOMATIC_CONFIG_CLIENT_ID_PROD;
    }

    @Override // com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getTemplateId() {
        return ConfigValueConstants.VENDOMATIC_CONFIG_TEMPLATE_ID;
    }

    @Override // com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getConfigId() {
        return ConfigValueConstants.VENDOMATIC_CONFIG_ID;
    }
}
