package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.ui.Alert;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationError;
import com.adobe.marketing.mobile.services.ui.UIService;
import com.adobe.marketing.mobile.services.ui.alert.AlertEventListener;
import com.adobe.marketing.mobile.services.ui.alert.AlertSettings;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DefaultPresentationUtilityProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AlertMessage extends CampaignMessage {
    private final String SELF_TAG;
    String cancelButtonText;
    String confirmButtonText;
    String content;
    String title;
    private final UIService uiService;
    String url;

    @Override // com.adobe.marketing.mobile.campaign.CampaignMessage
    boolean shouldDownloadAssets() {
        return false;
    }

    class UIAlertMessageUIListener implements AlertEventListener {
        @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
        public void onHide(Presentable<Alert> presentable) {
        }

        UIAlertMessageUIListener() {
        }

        @Override // com.adobe.marketing.mobile.services.ui.alert.AlertEventListener
        public void onPositiveResponse(Presentable<Alert> presentable) {
            AlertMessage.this.viewed();
            if (!StringUtils.isNullOrEmpty(AlertMessage.this.url)) {
                HashMap map = new HashMap();
                map.put("url", AlertMessage.this.url);
                AlertMessage.this.clickedWithData(map);
                return;
            }
            AlertMessage.this.clickedThrough();
        }

        @Override // com.adobe.marketing.mobile.services.ui.alert.AlertEventListener
        public void onNegativeResponse(Presentable<Alert> presentable) {
            AlertMessage.this.viewed();
        }

        @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
        public void onShow(Presentable<Alert> presentable) {
            AlertMessage.this.triggered();
        }

        @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
        public void onDismiss(Presentable<Alert> presentable) {
            AlertMessage.this.viewed();
        }

        @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
        public void onError(Presentable<Alert> presentable, PresentationError presentationError) {
            Log.debug("Campaign", "AlertMessage", "Error occurred when attempting to display the alert message", new Object[0]);
        }
    }

    AlertMessage(CampaignExtension campaignExtension, RuleConsequence ruleConsequence) throws CampaignMessageRequiredFieldMissingException {
        super(campaignExtension, ruleConsequence);
        this.SELF_TAG = "AlertMessage";
        this.uiService = ServiceProvider.getInstance().getUIService();
        parseAlertMessagePayload(ruleConsequence);
    }

    private void parseAlertMessagePayload(RuleConsequence ruleConsequence) throws CampaignMessageRequiredFieldMissingException {
        Log.trace("Campaign", "AlertMessage", "parseAlertMessagePayload - Parsing rule consequence to show alert message with messageid %s", this.messageId);
        Map<String, Object> detail = ruleConsequence.getDetail();
        String strOptString = DataReader.optString(detail, "title", "");
        this.title = strOptString;
        if (StringUtils.isNullOrEmpty(strOptString)) {
            throw new CampaignMessageRequiredFieldMissingException("Alert Message title is empty.");
        }
        String strOptString2 = DataReader.optString(detail, "content", "");
        this.content = strOptString2;
        if (StringUtils.isNullOrEmpty(strOptString2)) {
            throw new CampaignMessageRequiredFieldMissingException("Alert Message content is empty.");
        }
        String strOptString3 = DataReader.optString(detail, "cancel", "");
        this.cancelButtonText = strOptString3;
        if (StringUtils.isNullOrEmpty(strOptString3)) {
            throw new CampaignMessageRequiredFieldMissingException("Alert Message cancel button text is empty.");
        }
        String strOptString4 = DataReader.optString(detail, "confirm", "");
        this.confirmButtonText = strOptString4;
        if (StringUtils.isNullOrEmpty(strOptString4)) {
            Log.trace("Campaign", "AlertMessage", "Tried to read \"confirm\" for Alert message but found none. This is not a required field.", new Object[0]);
        }
        String strOptString5 = DataReader.optString(detail, "url", "");
        this.url = strOptString5;
        if (StringUtils.isNullOrEmpty(strOptString5)) {
            Log.trace("Campaign", "AlertMessage", "Tried to read url for Alert message but found none. This is not a required field.", new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.campaign.CampaignMessage
    void showMessage() {
        Log.debug("Campaign", "AlertMessage", "Attempting to show Alert message with ID %s ", this.messageId);
        UIAlertMessageUIListener uIAlertMessageUIListener = new UIAlertMessageUIListener();
        this.uiService.create(new Alert(new AlertSettings.Builder().title(this.title).message(this.content).positiveButtonText(this.confirmButtonText).negativeButtonText(this.cancelButtonText).build(), uIAlertMessageUIListener), new DefaultPresentationUtilityProvider()).show();
    }

    void showUrl() {
        super.openUrl(this.url);
    }
}
