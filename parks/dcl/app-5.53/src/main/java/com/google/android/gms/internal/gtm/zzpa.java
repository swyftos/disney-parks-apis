package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzpa {
    private static final Integer zzavg = 0;
    private static final Integer zzavh = 1;
    private final ExecutorService zzajm;
    private final Context zzrm;

    public zzpa(Context context) {
        this(context, zzdf.zzgp().zzr(zzdi.zzadg));
    }

    @VisibleForTesting
    private zzpa(Context context, ExecutorService executorService) {
        this.zzrm = context;
        this.zzajm = executorService;
    }
}
