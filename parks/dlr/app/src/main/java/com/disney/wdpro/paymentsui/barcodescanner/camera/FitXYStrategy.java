package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class FitXYStrategy extends PreviewScalingStrategy {
    private static final String TAG = "FitXYStrategy";

    private static float absRatio(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    protected float getScore(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        int i = dpayBarcodeSize.width;
        if (i <= 0 || dpayBarcodeSize.height <= 0) {
            return ActionSheetAnimator.FINAL_POSITION_ZERO;
        }
        float fAbsRatio = (1.0f / absRatio((i * 1.0f) / dpayBarcodeSize2.width)) / absRatio((dpayBarcodeSize.height * 1.0f) / dpayBarcodeSize2.height);
        float fAbsRatio2 = absRatio(((dpayBarcodeSize.width * 1.0f) / dpayBarcodeSize.height) / ((dpayBarcodeSize2.width * 1.0f) / dpayBarcodeSize2.height));
        return fAbsRatio * (((1.0f / fAbsRatio2) / fAbsRatio2) / fAbsRatio2);
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    public Rect scalePreview(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        return new Rect(0, 0, dpayBarcodeSize2.width, dpayBarcodeSize2.height);
    }
}
