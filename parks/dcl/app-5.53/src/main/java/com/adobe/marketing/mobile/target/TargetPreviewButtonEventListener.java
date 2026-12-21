package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ui.FloatingButton;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationError;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class TargetPreviewButtonEventListener implements FloatingButtonEventListener {
    private static final String CLASS_NAME = "TargetPreviewButtonEventListener";
    private final TargetPreviewManager previewManager;

    public void onHide(Presentable<FloatingButton> presentable) {
    }

    public void onPanDetected(Presentable<FloatingButton> presentable) {
    }

    TargetPreviewButtonEventListener(TargetPreviewManager targetPreviewManager) {
        this.previewManager = targetPreviewManager;
    }

    public void onTapDetected(Presentable<FloatingButton> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview button was clicked", new Object[0]);
        this.previewManager.fetchWebView();
    }

    public void onDismiss(Presentable<FloatingButton> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview button was dismissed", new Object[0]);
    }

    public void onError(Presentable<FloatingButton> presentable, PresentationError presentationError) {
        Log.debug("Target", CLASS_NAME, "onError - Failed to display Target preview button", new Object[0]);
    }

    public void onShow(Presentable<FloatingButton> presentable) {
        Log.debug("Target", CLASS_NAME, "Target preview button was shown", new Object[0]);
    }
}
