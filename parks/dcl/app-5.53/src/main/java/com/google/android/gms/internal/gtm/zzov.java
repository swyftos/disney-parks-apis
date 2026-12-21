package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
public final class zzov {
    private final String version;
    private final List<zzox> zzatq;
    private final Map<String, List<zzot>> zzatr;
    private final int zzpw;

    private zzov(List<zzox> list, Map<String, List<zzot>> map, String str, int i) {
        this.zzatq = Collections.unmodifiableList(list);
        this.zzatr = Collections.unmodifiableMap(map);
        this.version = str;
        this.zzpw = i;
    }

    public static zzow zzmn() {
        return new zzow();
    }

    public final List<zzox> zzls() {
        return this.zzatq;
    }

    public final String getVersion() {
        return this.version;
    }

    public final Map<String, List<zzot>> zzmo() {
        return this.zzatr;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzatq);
        String strValueOf2 = String.valueOf(this.zzatr);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 17 + strValueOf2.length());
        sb.append("Rules: ");
        sb.append(strValueOf);
        sb.append("  Macros: ");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
