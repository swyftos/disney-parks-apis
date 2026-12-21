package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class FitXYStrategy extends PreviewScalingStrategy {
    private static float absRatio(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    protected float getScore(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        int i = dpayBarcodeSize.width;
        if (i <= 0 || dpayBarcodeSize.height <= 0) {
            return 0.0f;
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
