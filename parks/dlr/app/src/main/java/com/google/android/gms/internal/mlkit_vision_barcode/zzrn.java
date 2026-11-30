package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.vision.barcode.Barcode;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public enum zzrn implements zzfc {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(Barcode.ITF),
    FORMAT_QR_CODE(Barcode.QR_CODE),
    FORMAT_UPC_A(Barcode.UPC_A),
    FORMAT_UPC_E(Barcode.UPC_E),
    FORMAT_PDF417(Barcode.PDF417),
    FORMAT_AZTEC(Barcode.AZTEC);

    private final int zzp;

    zzrn(int i) {
        this.zzp = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfc
    public final int zza() {
        return this.zzp;
    }
}
