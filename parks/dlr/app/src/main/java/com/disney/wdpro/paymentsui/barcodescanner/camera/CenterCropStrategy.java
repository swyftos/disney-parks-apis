package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class CenterCropStrategy extends PreviewScalingStrategy {
    private static final String TAG = "CenterCropStrategy";

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    protected float getScore(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        if (dpayBarcodeSize.width <= 0 || dpayBarcodeSize.height <= 0) {
            return ActionSheetAnimator.FINAL_POSITION_ZERO;
        }
        DpayBarcodeSize dpayBarcodeSizeScaleCrop = dpayBarcodeSize.scaleCrop(dpayBarcodeSize2);
        float fPow = (dpayBarcodeSizeScaleCrop.width * 1.0f) / dpayBarcodeSize.width;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((dpayBarcodeSizeScaleCrop.width * 1.0f) / dpayBarcodeSize2.width) + ((dpayBarcodeSizeScaleCrop.height * 1.0f) / dpayBarcodeSize2.height);
        return fPow * ((1.0f / f) / f);
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    public Rect scalePreview(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        DpayBarcodeSize dpayBarcodeSizeScaleCrop = dpayBarcodeSize.scaleCrop(dpayBarcodeSize2);
        LogInstrumentation.i(TAG, "Preview: " + dpayBarcodeSize + "; Scaled: " + dpayBarcodeSizeScaleCrop + "; Want: " + dpayBarcodeSize2);
        int i = (dpayBarcodeSizeScaleCrop.width - dpayBarcodeSize2.width) / 2;
        int i2 = (dpayBarcodeSizeScaleCrop.height - dpayBarcodeSize2.height) / 2;
        return new Rect(-i, -i2, dpayBarcodeSizeScaleCrop.width - i, dpayBarcodeSizeScaleCrop.height - i2);
    }
}
