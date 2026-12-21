package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.ui.ConflictingPresentation;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationError;
import com.adobe.marketing.mobile.services.ui.SuppressedByAppDeveloper;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener;
import com.adobe.marketing.mobile.services.uri.UriOpening;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MessagingFullscreenEventListener implements InAppMessageEventListener {
    static final String INTERACTION_BACK_PRESS = "backPress";
    private static final String SELF_TAG = "MessagingFullscreenMessageDelegate";

    MessagingFullscreenEventListener() {
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onShow(Presentable<InAppMessage> presentable) {
        PresentableMessageMapper.InternalMessage internalMessage = (PresentableMessageMapper.InternalMessage) PresentableMessageMapper.getInstance().getMessageFromPresentableId(((InAppMessage) presentable.getInAppMessage()).getId());
        if (internalMessage != null) {
            if (internalMessage.getAutoTrack()) {
                internalMessage.track(null, MessagingEdgeEventType.DISPLAY);
            }
            internalMessage.recordEventHistory(null, MessagingEdgeEventType.DISPLAY);
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Fullscreen message shown.", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onDismiss(Presentable<InAppMessage> presentable) {
        PresentableMessageMapper.InternalMessage internalMessage = (PresentableMessageMapper.InternalMessage) PresentableMessageMapper.getInstance().getMessageFromPresentableId(((InAppMessage) presentable.getInAppMessage()).getId());
        if (internalMessage != null) {
            if (internalMessage.getAutoTrack()) {
                internalMessage.track(null, MessagingEdgeEventType.DISMISS);
            }
            internalMessage.recordEventHistory(null, MessagingEdgeEventType.DISMISS);
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Fullscreen message dismissed.", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onError(Presentable<InAppMessage> presentable, PresentationError presentationError) {
        PresentableMessageMapper.InternalMessage internalMessage = (PresentableMessageMapper.InternalMessage) PresentableMessageMapper.getInstance().getMessageFromPresentableId(((InAppMessage) presentable.getInAppMessage()).getId());
        if (internalMessage != null) {
            String errorReason = getErrorReason(presentationError);
            if (!StringUtils.isNullOrEmpty(errorReason) && internalMessage.getAutoTrack()) {
                internalMessage.track(errorReason, MessagingEdgeEventType.SUPPRESS_DISPLAY);
            }
            internalMessage.recordEventHistory(errorReason, MessagingEdgeEventType.SUPPRESS_DISPLAY);
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Fullscreen message failed to show.", new Object[0]);
    }

    private static String getErrorReason(PresentationError presentationError) {
        if (presentationError instanceof SuppressedByAppDeveloper) {
            return ((SuppressedByAppDeveloper) presentationError).getReason();
        }
        if (presentationError instanceof ConflictingPresentation) {
            return ((ConflictingPresentation) presentationError).getReason();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener
    public boolean onUrlLoading(Presentable<InAppMessage> presentable, String str) {
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Fullscreen overrideUrlLoad callback received with url (%s)", str);
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot process provided URL string, it is null or empty.", new Object[0]);
            return true;
        }
        try {
            URI uri = new URI(str);
            if (!"adbinapp".equals(uri.getScheme())) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Invalid message scheme found in URI. (%s)", str);
                return false;
            }
            try {
                Map<String, String> mapExtractQueryParameters = extractQueryParameters(URLDecoder.decode(uri.getQuery(), StandardCharsets.UTF_8.toString()));
                PresentableMessageMapper.InternalMessage internalMessage = (PresentableMessageMapper.InternalMessage) PresentableMessageMapper.getInstance().getMessageFromPresentableId(((InAppMessage) presentable.getInAppMessage()).getId());
                if (!MapUtils.isNullOrEmpty(mapExtractQueryParameters)) {
                    String strRemove = mapExtractQueryParameters.remove(TextModalViewModel.CODE_POINT_INTERACTION);
                    if (internalMessage != null && !StringUtils.isNullOrEmpty(strRemove)) {
                        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Tracking message interaction (%s)", strRemove);
                        MessagingEdgeEventType messagingEdgeEventType = MessagingEdgeEventType.INTERACT;
                        internalMessage.track(strRemove, messagingEdgeEventType);
                        internalMessage.recordEventHistory(strRemove, messagingEdgeEventType);
                    }
                    String strRemove2 = mapExtractQueryParameters.remove("link");
                    if (!StringUtils.isNullOrEmpty(strRemove2)) {
                        if (strRemove2.startsWith("js")) {
                            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Evaluating javascript (%s)", strRemove2);
                            ((InAppMessage) presentable.getInAppMessage()).getEventHandler().evaluateJavascript(strRemove2, new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.MessagingFullscreenEventListener$$ExternalSyntheticLambda0
                                @Override // com.adobe.marketing.mobile.AdobeCallback
                                public final void call(Object obj) {
                                    Log.debug(MessagingConstants.LOG_TAG, MessagingFullscreenEventListener.SELF_TAG, "Javascript evaluation completed with result: %s", (String) obj);
                                }
                            });
                        } else {
                            if (!mapExtractQueryParameters.isEmpty()) {
                                for (Map.Entry<String, String> entry : mapExtractQueryParameters.entrySet()) {
                                    strRemove2 = strRemove2.concat("&").concat(entry.getKey()).concat("=").concat(entry.getValue());
                                }
                            }
                            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Loading deeplink (%s)", strRemove2);
                            openUrl(strRemove2);
                        }
                    }
                }
                String host = uri.getHost();
                if ((host.equals("dismiss") || host.equals("cancel")) && internalMessage != null) {
                    internalMessage.dismiss();
                }
                return true;
            } catch (UnsupportedEncodingException | NullPointerException unused) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UnsupportedEncodingException occurred when decoding query parameters %s.", uri.getQuery());
                return false;
            }
        } catch (URISyntaxException e) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Invalid message URI found (%s), exception is: %s.", str, e.getMessage());
            return true;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onHide(Presentable<InAppMessage> presentable) {
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Fullscreen message hidden.", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener
    public void onBackPressed(Presentable<InAppMessage> presentable) {
        PresentableMessageMapper.InternalMessage internalMessage = (PresentableMessageMapper.InternalMessage) MessagingUtils.getMessageForPresentable(presentable);
        if (internalMessage != null) {
            if (internalMessage.getAutoTrack()) {
                internalMessage.track(INTERACTION_BACK_PRESS, MessagingEdgeEventType.INTERACT);
            }
            internalMessage.recordEventHistory(INTERACTION_BACK_PRESS, MessagingEdgeEventType.INTERACT);
        }
    }

    void openUrl(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Will not openURL, url is null or empty.", new Object[0]);
            return;
        }
        UriOpening uriService = ServiceProvider.getInstance().getUriService();
        if (uriService == null || !uriService.openUri(str)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Could not open URL (%s)", str);
        }
    }

    private Map<String, String> extractQueryParameters(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            if (!StringUtils.isNullOrEmpty(str2)) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length == 2 && !strArrSplit[0].isEmpty() && !strArrSplit[1].isEmpty()) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }
}
