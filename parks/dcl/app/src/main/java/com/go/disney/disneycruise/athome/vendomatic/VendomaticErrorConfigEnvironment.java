package com.go.disney.disneycruise.athome.vendomatic;

import com.go.disney.disneycruise.athome.profile.settings.Settings;

/* JADX INFO: loaded from: classes5.dex */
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
