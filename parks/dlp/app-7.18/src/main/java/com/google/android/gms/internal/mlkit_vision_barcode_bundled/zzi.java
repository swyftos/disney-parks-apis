package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class zzi implements zzel {
    static final zzel zza = new zzi();

    private zzi() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzel
    public final boolean zza(int i) {
        switch (i) {
            case 17:
            case 18:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case CBORConstants.SUFFIX_UINT32_ELEMENTS /* 26 */:
            case CBORConstants.SUFFIX_UINT64_ELEMENTS /* 27 */:
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                return true;
            case 19:
            case 20:
            default:
                return false;
        }
    }
}
