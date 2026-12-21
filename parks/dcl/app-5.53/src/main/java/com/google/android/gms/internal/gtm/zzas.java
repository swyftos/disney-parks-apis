package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzas {
    private final Map<String, String> zztc;
    private final String zzut;
    private final long zzww;
    private final String zzwx;
    private final boolean zzwy;
    private long zzwz;

    public zzas(long j, String str, String str2, boolean z, long j2, Map<String, String> map) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        this.zzww = 0L;
        this.zzut = str;
        this.zzwx = str2;
        this.zzwy = z;
        this.zzwz = j2;
        if (map != null) {
            this.zztc = new HashMap(map);
        } else {
            this.zztc = Collections.EMPTY_MAP;
        }
    }

    public final long zzdi() {
        return this.zzww;
    }

    public final String zzbt() {
        return this.zzut;
    }

    public final String zzdj() {
        return this.zzwx;
    }

    public final boolean zzdk() {
        return this.zzwy;
    }

    public final long zzdl() {
        return this.zzwz;
    }

    public final void zzb(long j) {
        this.zzwz = j;
    }

    public final Map<String, String> zzdm() {
        return this.zztc;
    }
}
