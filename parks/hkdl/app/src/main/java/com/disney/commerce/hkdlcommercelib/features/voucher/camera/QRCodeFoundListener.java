package com.disney.commerce.hkdlcommercelib.features.voucher.camera;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/camera/QRCodeFoundListener;", C4Constants.LogDomain.DEFAULT, "onQRCodeFound", C4Constants.LogDomain.DEFAULT, "qrCode", C4Constants.LogDomain.DEFAULT, "qrCodeNotFound", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface QRCodeFoundListener {
    void onQRCodeFound(String qrCode);

    void qrCodeNotFound();
}
