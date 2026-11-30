package com.google.firebase.iid;

import android.os.Bundle;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.3 */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
final /* synthetic */ class Rpc$$Lambda$4 implements SuccessContinuation {
    static final SuccessContinuation $instance = new Rpc$$Lambda$4();

    private Rpc$$Lambda$4() {
    }

    public final Task then(Object obj) {
        return Rpc.lambda$registerRpcViaIntent$1$Rpc((Bundle) obj);
    }
}
