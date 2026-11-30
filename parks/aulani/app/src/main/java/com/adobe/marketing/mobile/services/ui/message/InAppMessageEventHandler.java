package com.adobe.marketing.mobile.services.ui.message;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessageEventHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventHandler;", "", "evaluateJavascript", "", "jsContent", "", "callback", "Lcom/adobe/marketing/mobile/AdobeCallback;", "handleJavascriptMessage", "handlerName", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface InAppMessageEventHandler {
    void evaluateJavascript(String jsContent, AdobeCallback<String> callback);

    void handleJavascriptMessage(String handlerName, AdobeCallback<String> callback);
}
