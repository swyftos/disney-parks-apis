package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class CampaignState {
    private String campaignMcias;
    private String campaignPkey;
    private int campaignRegistrationDelayDays;
    private String campaignServer;
    private String experienceCloudId;
    private MobilePrivacyStatus privacyStatus;
    private String propertyId;
    private int timeout;
    private final String SELF_TAG = "CampaignState";
    private boolean campaignRegistrationPaused = false;

    CampaignState() {
    }

    String getCampaignServer() {
        return this.campaignServer;
    }

    String getCampaignPkey() {
        return this.campaignPkey;
    }

    String getCampaignMcias() {
        return this.campaignMcias;
    }

    int getCampaignTimeout() {
        return this.timeout;
    }

    MobilePrivacyStatus getMobilePrivacyStatus() {
        return this.privacyStatus;
    }

    String getPropertyId() {
        return this.propertyId;
    }

    int getCampaignRegistrationDelay() {
        return this.campaignRegistrationDelayDays;
    }

    boolean getCampaignRegistrationPaused() {
        return this.campaignRegistrationPaused;
    }

    String getExperienceCloudId() {
        return this.experienceCloudId;
    }

    void setState(SharedStateResult sharedStateResult, SharedStateResult sharedStateResult2) {
        if (sharedStateResult != null && sharedStateResult.getValue() != null) {
            setConfiguration(sharedStateResult.getValue());
        }
        if (sharedStateResult2 == null || sharedStateResult2.getValue() == null) {
            return;
        }
        setIdentity(sharedStateResult2.getValue());
    }

    boolean canDownloadRulesWithCurrentState() {
        if (this.privacyStatus == MobilePrivacyStatus.OPT_IN) {
            return (StringUtils.isNullOrEmpty(this.experienceCloudId) || StringUtils.isNullOrEmpty(this.campaignServer) || StringUtils.isNullOrEmpty(this.campaignMcias) || StringUtils.isNullOrEmpty(this.propertyId)) ? false : true;
        }
        Log.trace("Campaign", "CampaignState", "canDownloadRulesWithCurrentState -  Cannot download rules, since privacy status is not opted in.", new Object[0]);
        return false;
    }

    boolean canRegisterWithCurrentState() {
        if (this.privacyStatus == MobilePrivacyStatus.OPT_IN) {
            return (StringUtils.isNullOrEmpty(this.experienceCloudId) || StringUtils.isNullOrEmpty(this.campaignServer) || StringUtils.isNullOrEmpty(this.campaignPkey)) ? false : true;
        }
        Log.trace("Campaign", "CampaignState", "canRegisterWithCurrentState -  Cannot register with Campaign, since privacy status is not opted in.", new Object[0]);
        return false;
    }

    boolean canSendTrackInfoWithCurrentState() {
        if (this.privacyStatus == MobilePrivacyStatus.OPT_IN) {
            return (StringUtils.isNullOrEmpty(this.experienceCloudId) || StringUtils.isNullOrEmpty(this.campaignServer)) ? false : true;
        }
        Log.trace("Campaign", "CampaignState", "canSendTrackInfoWithCurrentState -  Cannot send message track request to Campaign, since privacy status is not opted in.", new Object[0]);
        return false;
    }

    private void setConfiguration(Map<String, Object> map) {
        this.campaignServer = DataReader.optString(map, "campaign.server", "");
        this.campaignPkey = DataReader.optString(map, "campaign.pkey", "");
        this.campaignMcias = DataReader.optString(map, "campaign.mcias", "");
        this.propertyId = DataReader.optString(map, "property.id", "");
        this.privacyStatus = MobilePrivacyStatus.fromString(DataReader.optString(map, "global.privacy", ""));
        this.timeout = DataReader.optInt(map, "campaign.timeout", 5);
        this.campaignRegistrationDelayDays = DataReader.optInt(map, "campaign.registrationDelay", 7);
        this.campaignRegistrationPaused = DataReader.optBoolean(map, "campaign.registrationPaused", false);
    }

    private void setIdentity(Map<String, Object> map) {
        this.experienceCloudId = DataReader.optString(map, "mid", "");
    }
}
