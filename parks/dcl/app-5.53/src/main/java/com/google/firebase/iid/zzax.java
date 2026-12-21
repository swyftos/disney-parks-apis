package com.google.firebase.iid;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class zzax extends com.google.android.gms.internal.firebase_messaging.zze {
    private final /* synthetic */ zzau zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzax(zzau zzauVar, Looper looper) {
        super(looper);
        this.zza = zzauVar;
    }

    public final void handleMessage(Message message) {
        this.zza.zza(message);
    }
}
