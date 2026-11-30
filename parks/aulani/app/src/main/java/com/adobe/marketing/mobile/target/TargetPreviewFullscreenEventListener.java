package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationError;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class TargetPreviewFullscreenEventListener implements InAppMessageEventListener {
    private static final String CLASS_NAME = "TargetPreviewFullscreenDelegate";
    private final TargetPreviewManager targetPreviewManager;

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener
    public void onBackPressed(Presentable<InAppMessage> presentable) {
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onHide(Presentable<InAppMessage> presentable) {
    }

    TargetPreviewFullscreenEventListener(TargetPreviewManager targetPreviewManager) {
        this.targetPreviewManager = targetPreviewManager;
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onDismiss(Presentable<InAppMessage> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview selection screen was dismissed", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onError(Presentable<InAppMessage> presentable, PresentationError presentationError) {
        Log.debug("Target", CLASS_NAME, "onError - Failed to display Target preview selection screen.", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
    public void onShow(Presentable<InAppMessage> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview selection screen was displayed", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventListener
    public boolean onUrlLoading(Presentable<InAppMessage> presentable, String str) {
        Log.debug("Target", CLASS_NAME, String.format("Target preview override url received: %s", str), new Object[0]);
        this.targetPreviewManager.previewConfirmedWithUrl(presentable, str);
        return true;
    }
}
