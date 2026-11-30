package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.exoplayer2.Player;

/* JADX INFO: loaded from: classes30.dex */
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
            case Player.COMMAND_SET_DEVICE_VOLUME /* 25 */:
            case 26:
            case 27:
            case Player.COMMAND_GET_TEXT /* 28 */:
                return true;
            case 19:
            case 20:
            default:
                return false;
        }
    }
}
