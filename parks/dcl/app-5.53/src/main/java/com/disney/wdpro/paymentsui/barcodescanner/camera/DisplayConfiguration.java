package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.graphics.Rect;
import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSize;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class DisplayConfiguration {
    private boolean center = false;
    private PreviewScalingStrategy previewScalingStrategy = new FitCenterStrategy();
    private int rotation;
    private DpayBarcodeSize viewfinderSize;

    public DisplayConfiguration(int i, DpayBarcodeSize dpayBarcodeSize) {
        this.rotation = i;
        this.viewfinderSize = dpayBarcodeSize;
    }

    public int getRotation() {
        return this.rotation;
    }

    public void setPreviewScalingStrategy(PreviewScalingStrategy previewScalingStrategy) {
        this.previewScalingStrategy = previewScalingStrategy;
    }

    public DpayBarcodeSize getDesiredPreviewSize(boolean z) {
        DpayBarcodeSize dpayBarcodeSize = this.viewfinderSize;
        if (dpayBarcodeSize == null) {
            return null;
        }
        return z ? dpayBarcodeSize.rotate() : dpayBarcodeSize;
    }

    public DpayBarcodeSize getBestPreviewSize(List<DpayBarcodeSize> list, boolean z) {
        return this.previewScalingStrategy.getBestPreviewSize(list, getDesiredPreviewSize(z));
    }

    public Rect scalePreview(DpayBarcodeSize dpayBarcodeSize) {
        return this.previewScalingStrategy.scalePreview(dpayBarcodeSize, this.viewfinderSize);
    }
}
