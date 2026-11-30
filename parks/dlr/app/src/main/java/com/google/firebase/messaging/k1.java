package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Instrumented
class k1 extends Binder {
    private final a a;

    interface a {
        Task<Void> a(Intent intent);
    }

    k1(a aVar) {
        this.a = aVar;
    }

    void b(final n1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            LogInstrumentation.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.a.a(aVar.a).addOnCompleteListener(new androidx.profileinstaller.g(), new OnCompleteListener() { // from class: com.google.firebase.messaging.j1
            public final void onComplete(Task task) {
                aVar.d();
            }
        });
    }
}
