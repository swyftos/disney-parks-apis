package com.adobe.marketing.mobile.campaign;

import android.content.Context;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LocalNotificationMessage extends CampaignMessage {
    private static final long DEFAULT_DELAY = -1;
    private final String SELF_TAG;
    String content;
    Context context;
    String deeplink;
    long fireDate;
    int localNotificationDelay;
    String sound;
    String title;
    Map<String, Object> userdata;

    @Override // com.adobe.marketing.mobile.campaign.CampaignMessage
    boolean shouldDownloadAssets() {
        return false;
    }

    LocalNotificationMessage(CampaignExtension campaignExtension, RuleConsequence ruleConsequence) throws CampaignMessageRequiredFieldMissingException {
        super(campaignExtension, ruleConsequence);
        this.SELF_TAG = "LocalNotificationMessage";
        this.context = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        parseLocalNotificationMessagePayload(ruleConsequence);
    }

    private void parseLocalNotificationMessagePayload(RuleConsequence ruleConsequence) throws CampaignMessageRequiredFieldMissingException {
        if (ruleConsequence == null) {
            throw new CampaignMessageRequiredFieldMissingException("Message consequence is null.");
        }
        Map<String, Object> detail = ruleConsequence.getDetail();
        if (detail == null || detail.isEmpty()) {
            throw new CampaignMessageRequiredFieldMissingException("Message \"detail\" is missing.");
        }
        String strOptString = DataReader.optString(detail, "content", "");
        this.content = strOptString;
        if (StringUtils.isNullOrEmpty(strOptString)) {
            throw new CampaignMessageRequiredFieldMissingException("Message \"content\" is empty.");
        }
        long jOptLong = DataReader.optLong(detail, "date", -1L);
        this.fireDate = jOptLong;
        if (jOptLong <= 0) {
            this.localNotificationDelay = DataReader.optInt(detail, "wait", 0);
        }
        String strOptString2 = DataReader.optString(detail, "adb_deeplink", "");
        this.deeplink = strOptString2;
        if (StringUtils.isNullOrEmpty(strOptString2)) {
            Log.trace("Campaign", "LocalNotificationMessage", "parseLocalNotificationMessagePayload -  Tried to read \"adb_deeplink\" for local notification but found none. This is not a required field.", new Object[0]);
        }
        Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, detail, "userData", null);
        this.userdata = mapOptTypedMap;
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            Log.trace("Campaign", "LocalNotificationMessage", "parseLocalNotificationMessagePayload -  Tried to read \"userData\" for local notification but found none. This is not a required field.", new Object[0]);
        }
        String strOptString3 = DataReader.optString(detail, "sound", "");
        this.sound = strOptString3;
        if (StringUtils.isNullOrEmpty(strOptString3)) {
            Log.trace("Campaign", "LocalNotificationMessage", "parseLocalNotificationMessagePayload -  Tried to read \"sound\" for local notification but found none. This is not a required field.", new Object[0]);
        }
        String strOptString4 = DataReader.optString(detail, "title", "");
        this.title = strOptString4;
        if (StringUtils.isNullOrEmpty(strOptString4)) {
            Log.trace("Campaign", "LocalNotificationMessage", "parseLocalNotificationMessagePayload -  Tried to read \"title\" for local notification but found none. This is not a required field.", new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.campaign.CampaignMessage
    void showMessage() {
        triggered();
        Map<String, Object> map = this.userdata;
        if (map != null && !map.isEmpty() && this.userdata.containsKey("broadlogId") && this.userdata.containsKey("deliveryId")) {
            String strOptString = DataReader.optString(this.userdata, "broadlogId", "");
            String strOptString2 = DataReader.optString(this.userdata, "deliveryId", "");
            if (!StringUtils.isNullOrEmpty(strOptString) || !StringUtils.isNullOrEmpty(strOptString2)) {
                Log.trace("Campaign", "LocalNotificationMessage", "showMessage -  Calling dispatch message Info with broadlogId(%s) and deliveryId(%s) for the triggered message.", strOptString, strOptString2);
                callDispatchMessageInfo(strOptString, strOptString2, AdobeNotificationTrackingHelper.ACTION_IMPRESSION);
            } else {
                Log.debug("Campaign", "LocalNotificationMessage", "showMessage -  Cannot dispatch message info because broadlogid and/or deliveryid are empty.", new Object[0]);
            }
        }
        NotificationSetting notificationSettingBuild = NotificationSetting.build(this.messageId, this.content, this.fireDate, this.localNotificationDelay, this.deeplink, this.userdata, this.sound, this.title);
        Log.debug("Campaign", "LocalNotificationMessage", "showMessage -  Scheduling local notification message with ID (%s)", this.messageId);
        LocalNotificationService.showLocalNotification(this.context, notificationSettingBuild);
    }
}
