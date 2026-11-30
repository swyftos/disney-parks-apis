package com.google.firebase.iid;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.3 */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
final /* synthetic */ class FirebaseInstanceId$$Lambda$2 implements Executor {
    static final Executor $instance = new FirebaseInstanceId$$Lambda$2();

    private FirebaseInstanceId$$Lambda$2() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
