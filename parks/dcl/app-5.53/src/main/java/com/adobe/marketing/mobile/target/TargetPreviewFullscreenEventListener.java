package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationError;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class TargetPreviewFullscreenEventListener implements InAppMessageEventListener {
    private static final String CLASS_NAME = "TargetPreviewFullscreenDelegate";
    private final TargetPreviewManager targetPreviewManager;

    public void onBackPressed(Presentable<InAppMessage> presentable) {
    }

    public void onHide(Presentable<InAppMessage> presentable) {
    }

    TargetPreviewFullscreenEventListener(TargetPreviewManager targetPreviewManager) {
        this.targetPreviewManager = targetPreviewManager;
    }

    public void onDismiss(Presentable<InAppMessage> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview selection screen was dismissed", new Object[0]);
    }

    public void onError(Presentable<InAppMessage> presentable, PresentationError presentationError) {
        Log.debug("Target", CLASS_NAME, "onError - Failed to display Target preview selection screen.", new Object[0]);
    }

    public void onShow(Presentable<InAppMessage> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview selection screen was displayed", new Object[0]);
    }

    public boolean onUrlLoading(Presentable<InAppMessage> presentable, String str) {
        Log.debug("Target", CLASS_NAME, String.format("Target preview override url received: %s", str), new Object[0]);
        this.targetPreviewManager.previewConfirmedWithUrl(presentable, str);
        return true;
    }
}
