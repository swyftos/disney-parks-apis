package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssurancePluginScreenshot implements AssurancePlugin {
    private static final String LOG_TAG = "AssurancePluginScreenshot";
    private static final String PAYLOAD_BLOBID = "blobId";
    private static final String PAYLOAD_ERROR = "error";
    private static final String PAYLOAD_MIMETYPE = "mimeType";
    private CaptureScreenShotListener listener;
    private AssuranceSession parentSession = null;

    interface CaptureScreenShotListener {
        void onCaptureScreenshot(Bitmap bitmap);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionConnected() {
    }

    AssurancePluginScreenshot() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public String getVendor() {
        return AssuranceConstants.VENDOR_ASSURANCE_MOBILE;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public String getControlType() {
        return AssuranceConstants.ControlType.SCREENSHOT;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onEventReceived(AssuranceEvent assuranceEvent) {
        CaptureScreenShotListener captureScreenShotListener = new CaptureScreenShotListener() { // from class: com.adobe.marketing.mobile.assurance.internal.AssurancePluginScreenshot.1
            @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePluginScreenshot.CaptureScreenShotListener
            public void onCaptureScreenshot(Bitmap bitmap) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                AssurancePluginScreenshot.this.sendScreenshot(byteArrayOutputStream);
            }
        };
        this.listener = captureScreenShotListener;
        getCurrentScreenShot(captureScreenShotListener);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onRegistered(AssuranceSession assuranceSession) {
        this.parentSession = assuranceSession;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionDisconnected(int i) {
        this.listener = null;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssurancePlugin
    public void onSessionTerminated() {
        this.parentSession = null;
    }

    private void getCurrentScreenShot(final CaptureScreenShotListener captureScreenShotListener) {
        if (this.parentSession == null) {
            Log.error("Assurance", LOG_TAG, "Unable to take screenshot, Assurance session instance unavailable.", new Object[0]);
            return;
        }
        final Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.AssurancePluginScreenshot.2
                @Override // java.lang.Runnable
                public void run() {
                    View rootView = currentActivity.getWindow().getDecorView().getRootView();
                    rootView.setDrawingCacheEnabled(true);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rootView.getDrawingCache());
                    rootView.setDrawingCacheEnabled(false);
                    CaptureScreenShotListener captureScreenShotListener2 = captureScreenShotListener;
                    if (captureScreenShotListener2 != null) {
                        captureScreenShotListener2.onCaptureScreenshot(bitmapCreateBitmap);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendScreenshot(ByteArrayOutputStream byteArrayOutputStream) {
        if (this.parentSession == null) {
            Log.error("Assurance", LOG_TAG, "Unable to send screenshot, Assurance session instance unavailable", new Object[0]);
        } else {
            AssuranceBlob.upload(byteArrayOutputStream.toByteArray(), "image/jpeg", this.parentSession, new AssuranceBlob.BlobUploadCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.AssurancePluginScreenshot.3
                @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceBlob.BlobUploadCallback
                public void onSuccess(String str) {
                    HashMap map = new HashMap();
                    map.put(AssurancePluginScreenshot.PAYLOAD_BLOBID, str);
                    map.put(AssurancePluginScreenshot.PAYLOAD_MIMETYPE, "image/png");
                    AssuranceEvent assuranceEvent = new AssuranceEvent("blob", map);
                    if (AssurancePluginScreenshot.this.parentSession != null) {
                        AssurancePluginScreenshot.this.parentSession.logLocalUI(AssuranceConstants.UILogColorVisibility.LOW, "Screenshot taken");
                        AssurancePluginScreenshot.this.parentSession.queueOutboundEvent(assuranceEvent);
                    } else {
                        Log.warning("Assurance", AssurancePluginScreenshot.LOG_TAG, "Assurance Session instance is null for AssurancePluginScreenshot, Cannot send the screenshot event.", new Object[0]);
                    }
                }

                @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceBlob.BlobUploadCallback
                public void onFailure(String str) {
                    HashMap map = new HashMap();
                    map.put(AssurancePluginScreenshot.PAYLOAD_BLOBID, "");
                    map.put("error", str);
                    AssuranceEvent assuranceEvent = new AssuranceEvent("blob", map);
                    String str2 = String.format("Error while taking screenshot - Description: %s", str);
                    Log.error("Assurance", AssurancePluginScreenshot.LOG_TAG, str2, new Object[0]);
                    if (AssurancePluginScreenshot.this.parentSession != null) {
                        AssurancePluginScreenshot.this.parentSession.logLocalUI(AssuranceConstants.UILogColorVisibility.LOW, str2);
                        AssurancePluginScreenshot.this.parentSession.queueOutboundEvent(assuranceEvent);
                    }
                }
            });
        }
    }

    AssuranceSession getParentSession() {
        return this.parentSession;
    }

    CaptureScreenShotListener getCaptureScreenShotListener() {
        return this.listener;
    }
}
