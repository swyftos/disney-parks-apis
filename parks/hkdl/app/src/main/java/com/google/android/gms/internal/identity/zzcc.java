package com.google.android.gms.internal.identity;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final /* synthetic */ class zzcc implements RemoteCall {
    static final /* synthetic */ zzcc zza = new zzcc();

    private /* synthetic */ zzcc() {
    }

    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        ((zzdz) obj).zzz((TaskCompletionSource) obj2);
    }
}
