package com.disney.wdpro.paymentsui.barcodescanner.camera;

import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSourceData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public interface PreviewCallback {
    void onPreview(DpayBarcodeSourceData dpayBarcodeSourceData);

    void onPreviewError(Exception exc);
}
