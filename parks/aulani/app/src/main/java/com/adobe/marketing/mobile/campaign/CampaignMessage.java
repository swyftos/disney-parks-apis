package com.adobe.marketing.mobile.campaign;

import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.uri.UriOpening;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class CampaignMessage {
    private static final String SELF_TAG = "CampaignMessage";
    private static final Map<String, Class> messageTypeDictionary;
    protected final String messageId;
    final CampaignExtension parentModule;

    abstract boolean shouldDownloadAssets();

    abstract void showMessage();

    static {
        HashMap map = new HashMap();
        messageTypeDictionary = map;
        map.put("fullscreen", FullScreenMessage.class);
        map.put("alert", AlertMessage.class);
        map.put("local", LocalNotificationMessage.class);
    }

    protected CampaignMessage(CampaignExtension campaignExtension, RuleConsequence ruleConsequence) throws CampaignMessageRequiredFieldMissingException {
        this.parentModule = campaignExtension;
        if (ruleConsequence == null) {
            throw new CampaignMessageRequiredFieldMissingException("Consequence cannot be null!");
        }
        String id = ruleConsequence.getId();
        this.messageId = id;
        if (StringUtils.isNullOrEmpty(id)) {
            Log.debug("Campaign", SELF_TAG, "Invalid consequence. Required field \"id\" is null or empty.", new Object[0]);
            throw new CampaignMessageRequiredFieldMissingException("Required field: Message \"id\" is null or empty.");
        }
        String type = ruleConsequence.getType();
        if (!"iam".equals(type)) {
            Log.debug("Campaign", SELF_TAG, "Invalid consequence. Required field \"type\" is (%s) should be of type (iam).", type);
            throw new CampaignMessageRequiredFieldMissingException("Required field: \"type\" is not equal to \"iam\".");
        }
        Map<String, Object> detail = ruleConsequence.getDetail();
        if (detail == null || detail.isEmpty()) {
            Log.debug("Campaign", SELF_TAG, "Invalid consequence. Required field \"detail\" is null or empty.", new Object[0]);
            throw new CampaignMessageRequiredFieldMissingException("Required field: \"detail\" is null or empty.");
        }
    }

    static CampaignMessage createMessageObject(CampaignExtension campaignExtension, RuleConsequence ruleConsequence) throws CampaignMessageRequiredFieldMissingException {
        if (ruleConsequence == null) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  No message consequence found. Unable to proceed.", new Object[0]);
            throw new CampaignMessageRequiredFieldMissingException("Message consequence is null.");
        }
        String strOptString = DataReader.optString(ruleConsequence.getDetail(), MessagingConstants.ContentCard.UIKeys.TEMPLATE, "");
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  No message template found. Unable to proceed.", new Object[0]);
            throw new CampaignMessageRequiredFieldMissingException("Required message field: Message template is null or empty.");
        }
        Class cls = messageTypeDictionary.get(strOptString);
        if (cls == null) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  Provided message type is not supported. Unable to proceed.", new Object[0]);
            return null;
        }
        try {
            return (CampaignMessage) cls.getDeclaredConstructor(CampaignExtension.class, RuleConsequence.class).newInstance(campaignExtension, ruleConsequence);
        } catch (IllegalAccessException e) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  Caught IllegalAccessException exception while trying to instantiate Message object. \n (%s)", e);
            return null;
        } catch (InstantiationException e2) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  Caught InstantiationException exception while trying to instantiate Message object.\n (%s)", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  Caught NoSuchMethodException exception while trying to instantiate Message object. \n (%s)", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.debug("Campaign", SELF_TAG, "createMessageObject -  Caught InvocationTargetException exception while trying to instantiate Message object. \n (%s)", e4);
            return null;
        }
    }

    protected void triggered() {
        HashMap map = new HashMap();
        map.put("a.message.id", this.messageId);
        map.put("a.message.triggered", String.valueOf(1));
        callDispatchMessageInteraction(map);
    }

    protected void viewed() {
        HashMap map = new HashMap();
        map.put("a.message.id", this.messageId);
        map.put("a.message.viewed", String.valueOf(1));
        callDispatchMessageInteraction(map);
    }

    protected void clickedThrough() {
        HashMap map = new HashMap();
        map.put("a.message.id", this.messageId);
        map.put("a.message.clicked", String.valueOf(1));
        callDispatchMessageInteraction(map);
    }

    protected void clickedWithData(Map<String, String> map) {
        String strDecode;
        Map<String, Object> map2 = new HashMap<>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key.equals("url")) {
                try {
                    strDecode = URLDecoder.decode(value, Key.STRING_CHARSET_NAME);
                } catch (UnsupportedEncodingException e) {
                    Log.warning("Campaign", SELF_TAG, "Failed to decode message interaction url (%s)", e.getMessage());
                    strDecode = null;
                }
                Map<String, String> map3 = new HashMap<>();
                map3.put(MessagingConstants.Push.TrackingKeys.MESSAGE_ID, this.messageId);
                String strExpandTokens = expandTokens(strDecode, map3);
                openUrl(strExpandTokens);
                map2.put(key, strExpandTokens);
            } else {
                map2.put(key, value);
            }
        }
        map2.put("a.message.id", this.messageId);
        map2.put("a.message.clicked", String.valueOf(1));
        callDispatchMessageInteraction(map2);
    }

    protected void openUrl(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("Campaign", SELF_TAG, "Cannot open a null or empty URL.", new Object[0]);
            return;
        }
        UriOpening uriService = ServiceProvider.getInstance().getUriService();
        if (uriService == null || !uriService.openUri(str)) {
            Log.debug("Campaign", "Could not open URL (%s)", str, new Object[0]);
        }
    }

    String expandTokens(String str, Map<String, String> map) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("Campaign", SELF_TAG, "expandTokens -  Unable to expand tokens, input string is null or empty", new Object[0]);
            return str;
        }
        if (map == null || map.isEmpty()) {
            Log.debug("Campaign", SELF_TAG, "expandTokens -  Unable to expand tokens, provided tokens Map is null or empty", new Object[0]);
            return str;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                str = str.replace(entry.getKey(), entry.getValue());
            }
        }
        return str;
    }

    protected void callDispatchMessageInteraction(Map<String, Object> map) {
        this.parentModule.dispatchMessageInteraction(map);
    }

    protected void callDispatchMessageInfo(String str, String str2, String str3) {
        this.parentModule.dispatchMessageInfo(str, str2, str3);
    }
}
