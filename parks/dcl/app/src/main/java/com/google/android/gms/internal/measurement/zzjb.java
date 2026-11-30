package com.google.android.gms.internal.measurement;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
public enum zzjb {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(FolioConstants.AMOUNT_ZERO)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(zzeg.zza),
    ENUM(null),
    MESSAGE(null);

    private final Object zzj;

    zzjb(Object obj) {
        this.zzj = obj;
    }
}
