package com.google.android.gms.internal.clearcut;

import com.google.protobuf.v;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class zzbt {
    private static volatile boolean zzgm = false;
    private static final Class<?> zzgn = zzam();
    static final zzbt zzgo = new zzbt(true);
    private final Map<Object, zzcg.zzf<?, ?>> zzgp;

    zzbt() {
        this.zzgp = new HashMap();
    }

    private static Class<?> zzam() {
        return v.class;
    }

    public static zzbt zzan() {
        return zzbs.zzal();
    }

    private zzbt(boolean z) {
        this.zzgp = Collections.EMPTY_MAP;
    }
}
