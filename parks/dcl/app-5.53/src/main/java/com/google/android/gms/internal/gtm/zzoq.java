package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzoq {
    private String zzafk;

    @VisibleForTesting
    private Map<String, Object> zzasp;
    private final Map<String, Object> zzasq;
    private final zzpa zzauz;
    private final Context zzrm;
    private final Clock zzsd;

    public zzoq(Context context) {
        this(context, new HashMap(), new zzpa(context), DefaultClock.getInstance());
    }

    @VisibleForTesting
    private zzoq(Context context, Map<String, Object> map, zzpa zzpaVar, Clock clock) {
        this.zzafk = null;
        this.zzasp = new HashMap();
        this.zzrm = context;
        this.zzsd = clock;
        this.zzauz = zzpaVar;
        this.zzasq = map;
    }

    public final void zzcr(String str) {
        this.zzafk = str;
    }
}
