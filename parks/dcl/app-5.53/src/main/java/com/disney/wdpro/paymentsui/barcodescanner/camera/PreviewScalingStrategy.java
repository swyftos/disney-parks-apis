package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Instrumented
public abstract class PreviewScalingStrategy {
    private static final String TAG = "PreviewScalingStrategy";

    protected float getScore(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        return 0.5f;
    }

    public abstract Rect scalePreview(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2);

    public DpayBarcodeSize getBestPreviewSize(List<DpayBarcodeSize> list, DpayBarcodeSize dpayBarcodeSize) {
        List<DpayBarcodeSize> bestPreviewOrder = getBestPreviewOrder(list, dpayBarcodeSize);
        String str = TAG;
        LogInstrumentation.i(str, "Viewfinder size: " + dpayBarcodeSize);
        LogInstrumentation.i(str, "Preview in order of preference: " + bestPreviewOrder);
        return bestPreviewOrder.get(0);
    }

    public List<DpayBarcodeSize> getBestPreviewOrder(List<DpayBarcodeSize> list, final DpayBarcodeSize dpayBarcodeSize) {
        if (dpayBarcodeSize == null) {
            return list;
        }
        Collections.sort(list, new Comparator<DpayBarcodeSize>() { // from class: com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy.1
            @Override // java.util.Comparator
            public int compare(DpayBarcodeSize dpayBarcodeSize2, DpayBarcodeSize dpayBarcodeSize3) {
                return Float.compare(PreviewScalingStrategy.this.getScore(dpayBarcodeSize3, dpayBarcodeSize), PreviewScalingStrategy.this.getScore(dpayBarcodeSize2, dpayBarcodeSize));
            }
        });
        return list;
    }
}
