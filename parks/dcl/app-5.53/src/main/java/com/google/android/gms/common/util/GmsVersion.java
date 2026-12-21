package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@KeepForSdk
public final class GmsVersion {

    @KeepForSdk
    public static final int VERSION_HALLOUMI = 4100000;

    @KeepForSdk
    public static final int VERSION_JARLSBERG = 4300000;

    @KeepForSdk
    public static final int VERSION_KENAFA = 4400000;

    @KeepForSdk
    public static final int VERSION_LONGHORN = 5000000;

    @KeepForSdk
    public static final int VERSION_MANCHEGO = 6000000;

    @KeepForSdk
    public static final int VERSION_ORLA = 7000000;

    @KeepForSdk
    public static final int VERSION_PARMESAN = 7200000;

    @KeepForSdk
    public static final int VERSION_QUESO = 7500000;

    @KeepForSdk
    public static final int VERSION_REBLOCHON = 7800000;

    @KeepForSdk
    public static final int VERSION_SAGA = 8000000;

    private GmsVersion() {
    }

    @KeepForSdk
    public static boolean isAtLeastFenacho(int i) {
        return i >= 3200000;
    }
}
