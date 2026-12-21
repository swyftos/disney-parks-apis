package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class ConfigurationSharedStateIdentity {
    private final String experienceCloudServer;
    private final String orgID;
    private final MobilePrivacyStatus privacyStatus;

    ConfigurationSharedStateIdentity(Map<String, Object> map) {
        this.orgID = DataReader.optString(map, "experienceCloud.org", (String) null);
        String strOptString = DataReader.optString(map, "experienceCloud.server", "dpm.demdex.net");
        this.experienceCloudServer = StringUtils.isNullOrEmpty(strOptString) ? "dpm.demdex.net" : strOptString;
        this.privacyStatus = MobilePrivacyStatus.fromString(DataReader.optString(map, "global.privacy", IdentityConstants.Defaults.DEFAULT_MOBILE_PRIVACY.getValue()));
    }

    String getOrgID() {
        return this.orgID;
    }

    MobilePrivacyStatus getPrivacyStatus() {
        return this.privacyStatus;
    }

    String getExperienceCloudServer() {
        return this.experienceCloudServer;
    }

    boolean canSyncIdentifiersWithCurrentConfiguration() {
        return (StringUtils.isNullOrEmpty(this.orgID) || this.privacyStatus == MobilePrivacyStatus.OPT_OUT) ? false : true;
    }
}
