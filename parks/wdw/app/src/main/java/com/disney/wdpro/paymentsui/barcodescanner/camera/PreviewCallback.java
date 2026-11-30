package com.disney.wdpro.paymentsui.barcodescanner.camera;

import com.disney.wdpro.paymentsui.barcodescanner.DpayBarcodeSourceData;

/* JADX INFO: loaded from: classes22.dex */
public interface PreviewCallback {
    void onPreview(DpayBarcodeSourceData dpayBarcodeSourceData);

    void onPreviewError(Exception exc);
}
