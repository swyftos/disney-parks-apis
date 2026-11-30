package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessages {
    protected static final String MESSAGE_ACTION_NAME = "In-App Message";
    protected static final String MESSAGE_BUTTON_ID = "a.message.button.id";
    protected static final String MESSAGE_CANCEL_ID = "ADBMessageCancelButton";
    protected static final String MESSAGE_CLICKED = "a.message.clicked";
    protected static final String MESSAGE_CLICK_THROUGH_ID = "ADBMessageClickThroughButton";
    protected static final String MESSAGE_ID = "a.message.id";
    protected static final String MESSAGE_JSON_USER_INFO_KEY = "userData";
    protected static final String MESSAGE_LOCAL_ADB_CODE = "adbMessageCode";
    protected static final String MESSAGE_LOCAL_PAYLOAD = "alarm_message";
    protected static final String MESSAGE_LOCAL_REQUEST_CODE = "requestCode";
    protected static final String MESSAGE_TOKEN_LIFETIME_VALUE = "{lifetimeValue}";
    protected static final String MESSAGE_TOKEN_MESSAGE_ID = "{messageId}";
    protected static final String MESSAGE_TOKEN_TRACKING_ID = "{trackingId}";
    protected static final String MESSAGE_TOKEN_USER_ID = "{userId}";
    protected static final String MESSAGE_TRIGGERED = "a.message.triggered";
    protected static final String MESSAGE_VIEWED = "a.message.viewed";
    protected static final Integer MESSAGE_LOCAL_IDENTIFIER = 750183;
    private static LegacyMessageFullScreen _messageFullScreen = null;
    private static final Object _messageFullScreenMutex = new Object();
    private static LegacyMessage _currentMessage = null;
    private static final Object _currentMessageMutex = new Object();

    LegacyMessages() {
    }

    protected enum MessageShowRule {
        MESSAGE_SHOW_RULE_UNKNOWN(0),
        MESSAGE_SHOW_RULE_ALWAYS(1),
        MESSAGE_SHOW_RULE_ONCE(2),
        MESSAGE_SHOW_RULE_UNTIL_CLICK(3);

        private final int value;

        MessageShowRule(int i) {
            this.value = i;
        }

        protected int getValue() {
            return this.value;
        }
    }

    protected static HashMap<String, Object> lowercaseKeysForMap(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        HashMap<String, Object> map2 = new HashMap<>(map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            map2.put(entry.getKey().toLowerCase(), entry.getValue());
        }
        return map2;
    }

    protected static void block3rdPartyCallbacksQueueForReferrer() {
        LegacyStaticMethods.getThirdPartyCallbacksExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMessages.1
            @Override // java.lang.Runnable
            public void run() {
                while (!LegacyReferrerHandler.getReferrerProcessed()) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception e) {
                        LegacyStaticMethods.logWarningFormat("Data Callback - Data Callback Queue Is Interrupted(%s)", e.getMessage());
                    }
                }
            }
        });
    }

    protected static void checkFor3rdPartyCallbacks(final Map<String, Object> map, final Map<String, Object> map2, final Map<String, Object> map3) {
        LegacyStaticMethods.getThirdPartyCallbacksExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMessages.2
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<LegacyMessage> callbackTemplates = LegacyMobileConfig.getInstance().getCallbackTemplates();
                if (callbackTemplates == null || callbackTemplates.size() <= 0) {
                    return;
                }
                HashMap<String, Object> mapLowercaseKeysForMap = LegacyMessages.lowercaseKeysForMap(map2);
                HashMap<String, Object> mapLowercaseKeysForMap2 = LegacyMessages.lowercaseKeysForMap(map);
                for (LegacyMessage legacyMessage : callbackTemplates) {
                    if (legacyMessage.shouldShowForVariables(mapLowercaseKeysForMap2, mapLowercaseKeysForMap, map3)) {
                        legacyMessage.show();
                    }
                }
            }
        });
    }

    protected static void checkForPIIRequests(Map<String, Object> map) {
        LegacyStaticMethods.getPIIExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMessages.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<LegacyMessage> piiRequests = LegacyMobileConfig.getInstance().getPiiRequests();
                if (piiRequests != null) {
                    piiRequests.size();
                }
            }
        });
    }

    protected static void checkForInAppMessage(final Map<String, Object> map, final Map<String, Object> map2, final Map<String, Object> map3) {
        LegacyStaticMethods.getMessagesExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMessages.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<LegacyMessage> inAppMessages = !LegacyStaticMethods.isWearableApp() ? LegacyMobileConfig.getInstance().getInAppMessages() : null;
                if (inAppMessages == null || inAppMessages.size() <= 0) {
                    return;
                }
                Map map4 = map;
                if (map4 != null && map4.containsKey(AnalyticsConstants.ANALYTICS_REQUEST_ACTION_NAME_KEY) && map.get(AnalyticsConstants.ANALYTICS_REQUEST_ACTION_NAME_KEY).toString().equals("ADBINTERNAL:In-App Message")) {
                    return;
                }
                HashMap<String, Object> mapLowercaseKeysForMap = LegacyMessages.lowercaseKeysForMap(map2);
                HashMap<String, Object> mapLowercaseKeysForMap2 = LegacyMessages.lowercaseKeysForMap(map);
                for (LegacyMessage legacyMessage : inAppMessages) {
                    if (legacyMessage.shouldShowForVariables(mapLowercaseKeysForMap2, mapLowercaseKeysForMap, map3)) {
                        legacyMessage.show();
                        return;
                    }
                }
            }
        });
    }

    protected static LegacyMessageFullScreen getFullScreenMessageById(String str) {
        ArrayList<LegacyMessage> inAppMessages = !LegacyStaticMethods.isWearableApp() ? LegacyMobileConfig.getInstance().getInAppMessages() : null;
        if (inAppMessages != null && inAppMessages.size() > 0) {
            for (LegacyMessage legacyMessage : inAppMessages) {
                if (legacyMessage.messageId != null && legacyMessage.messageId.equals(str) && (legacyMessage instanceof LegacyMessageFullScreen)) {
                    return (LegacyMessageFullScreen) legacyMessage;
                }
            }
        }
        return null;
    }

    protected static void setCurrentMessageFullscreen(LegacyMessageFullScreen legacyMessageFullScreen) {
        synchronized (_messageFullScreenMutex) {
            _messageFullScreen = legacyMessageFullScreen;
        }
    }

    protected static LegacyMessageFullScreen getCurrentFullscreenMessage() {
        LegacyMessageFullScreen legacyMessageFullScreen;
        synchronized (_messageFullScreenMutex) {
            legacyMessageFullScreen = _messageFullScreen;
        }
        return legacyMessageFullScreen;
    }

    protected static void resetAllInAppMessages() {
        LegacyStaticMethods.getMessagesExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMessages.5
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<LegacyMessage> inAppMessages = LegacyMobileConfig.getInstance().getInAppMessages();
                if (inAppMessages == null || inAppMessages.size() <= 0) {
                    return;
                }
                Iterator<LegacyMessage> it = inAppMessages.iterator();
                while (it.hasNext()) {
                    it.next().isVisible = false;
                }
            }
        });
    }

    protected static LegacyMessage getCurrentMessage() {
        LegacyMessage legacyMessage;
        synchronized (_currentMessageMutex) {
            legacyMessage = _currentMessage;
        }
        return legacyMessage;
    }

    protected static void setCurrentMessage(LegacyMessage legacyMessage) {
        synchronized (_currentMessageMutex) {
            _currentMessage = legacyMessage;
        }
    }
}
