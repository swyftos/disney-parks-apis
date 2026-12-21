package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Instrumented
public class FitCenterStrategy extends PreviewScalingStrategy {
    private static final String TAG = "FitCenterStrategy";

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    protected float getScore(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        if (dpayBarcodeSize.width <= 0 || dpayBarcodeSize.height <= 0) {
            return 0.0f;
        }
        DpayBarcodeSize dpayBarcodeSizeScaleFit = dpayBarcodeSize.scaleFit(dpayBarcodeSize2);
        float fPow = (dpayBarcodeSizeScaleFit.width * 1.0f) / dpayBarcodeSize.width;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((dpayBarcodeSize2.width * 1.0f) / dpayBarcodeSizeScaleFit.width) * ((dpayBarcodeSize2.height * 1.0f) / dpayBarcodeSizeScaleFit.height);
        return fPow * (((1.0f / f) / f) / f);
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    public Rect scalePreview(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        DpayBarcodeSize dpayBarcodeSizeScaleFit = dpayBarcodeSize.scaleFit(dpayBarcodeSize2);
        LogInstrumentation.i(TAG, "Preview: " + dpayBarcodeSize + "; Scaled: " + dpayBarcodeSizeScaleFit + "; Want: " + dpayBarcodeSize2);
        int i = (dpayBarcodeSizeScaleFit.width - dpayBarcodeSize2.width) / 2;
        int i2 = (dpayBarcodeSizeScaleFit.height - dpayBarcodeSize2.height) / 2;
        return new Rect(-i, -i2, dpayBarcodeSizeScaleFit.width - i, dpayBarcodeSizeScaleFit.height - i2);
    }
}
