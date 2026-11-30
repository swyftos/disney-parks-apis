package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class LegacyPreviewScalingStrategy extends PreviewScalingStrategy {
    private static final String TAG = "LegacyPreviewScalingStrategy";

    public static DpayBarcodeSize scale(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        DpayBarcodeSize dpayBarcodeSizeScale;
        if (dpayBarcodeSize2.fitsIn(dpayBarcodeSize)) {
            while (true) {
                dpayBarcodeSizeScale = dpayBarcodeSize.scale(2, 3);
                DpayBarcodeSize dpayBarcodeSizeScale2 = dpayBarcodeSize.scale(1, 2);
                if (!dpayBarcodeSize2.fitsIn(dpayBarcodeSizeScale2)) {
                    break;
                }
                dpayBarcodeSize = dpayBarcodeSizeScale2;
            }
            return dpayBarcodeSize2.fitsIn(dpayBarcodeSizeScale) ? dpayBarcodeSizeScale : dpayBarcodeSize;
        }
        do {
            DpayBarcodeSize dpayBarcodeSizeScale3 = dpayBarcodeSize.scale(3, 2);
            dpayBarcodeSize = dpayBarcodeSize.scale(2, 1);
            if (dpayBarcodeSize2.fitsIn(dpayBarcodeSizeScale3)) {
                return dpayBarcodeSizeScale3;
            }
        } while (!dpayBarcodeSize2.fitsIn(dpayBarcodeSize));
        return dpayBarcodeSize;
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    public DpayBarcodeSize getBestPreviewSize(List<DpayBarcodeSize> list, final DpayBarcodeSize dpayBarcodeSize) {
        if (dpayBarcodeSize == null) {
            return list.get(0);
        }
        Collections.sort(list, new Comparator<DpayBarcodeSize>() { // from class: com.disney.wdpro.paymentsui.barcodescanner.camera.LegacyPreviewScalingStrategy.1
            @Override // java.util.Comparator
            public int compare(DpayBarcodeSize dpayBarcodeSize2, DpayBarcodeSize dpayBarcodeSize3) {
                int i = LegacyPreviewScalingStrategy.scale(dpayBarcodeSize2, dpayBarcodeSize).width - dpayBarcodeSize2.width;
                int i2 = LegacyPreviewScalingStrategy.scale(dpayBarcodeSize3, dpayBarcodeSize).width - dpayBarcodeSize3.width;
                if (i == 0 && i2 == 0) {
                    return dpayBarcodeSize2.compareTo(dpayBarcodeSize3);
                }
                if (i == 0) {
                    return -1;
                }
                if (i2 == 0) {
                    return 1;
                }
                if (i < 0 && i2 < 0) {
                    return dpayBarcodeSize2.compareTo(dpayBarcodeSize3);
                }
                if (i <= 0 || i2 <= 0) {
                    return i < 0 ? -1 : 1;
                }
                return -dpayBarcodeSize2.compareTo(dpayBarcodeSize3);
            }
        });
        String str = TAG;
        LogInstrumentation.i(str, "Viewfinder size: " + dpayBarcodeSize);
        LogInstrumentation.i(str, "Preview in order of preference: " + list);
        return list.get(0);
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewScalingStrategy
    public Rect scalePreview(DpayBarcodeSize dpayBarcodeSize, DpayBarcodeSize dpayBarcodeSize2) {
        DpayBarcodeSize dpayBarcodeSizeScale = scale(dpayBarcodeSize, dpayBarcodeSize2);
        LogInstrumentation.i(TAG, "Preview: " + dpayBarcodeSize + "; Scaled: " + dpayBarcodeSizeScale + "; Want: " + dpayBarcodeSize2);
        int i = (dpayBarcodeSizeScale.width - dpayBarcodeSize2.width) / 2;
        int i2 = (dpayBarcodeSizeScale.height - dpayBarcodeSize2.height) / 2;
        return new Rect(-i, -i2, dpayBarcodeSizeScale.width - i, dpayBarcodeSizeScale.height - i2);
    }
}
