package com.google.firebase.iid;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zze implements Continuation {
    static final Continuation zza = new zze();

    private zze() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return Integer.valueOf(C4Constants.HttpError.FORBIDDEN);
    }
}
