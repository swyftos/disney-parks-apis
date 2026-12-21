package com.go.disney.disneycruise.athome.vendomatic;

import com.go.disney.disneycruise.athome.profile.settings.Settings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VendomaticErrorConfigEnvironment extends VendomaticConfigEnvironment {
    public VendomaticErrorConfigEnvironment(Settings settings) {
        super(settings);
    }

    @Override // com.go.disney.disneycruise.athome.vendomatic.VendomaticConfigEnvironment, com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getTemplateId() {
        return ConfigValueConstants.VENDOMATIC_ERROR_TEMPLATE_ID;
    }

    @Override // com.go.disney.disneycruise.athome.vendomatic.VendomaticConfigEnvironment, com.go.disney.disneycruise.vendomatic.VendomaticEnvironment
    public String getConfigId() {
        return ConfigValueConstants.VENDOMATIC_ERROR_CONFIG_ID;
    }
}
