package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
class v0 {
    private final Executor a;
    private final Map<String, Task<String>> b = new androidx.collection.a();

    interface a {
        Task<String> start();
    }

    v0(Executor executor) {
        this.a = executor;
    }

    public static /* synthetic */ Task a(v0 v0Var, String str, Task task) {
        synchronized (v0Var) {
            v0Var.b.remove(str);
        }
        return task;
    }

    synchronized Task<String> b(final String str, a aVar) {
        Task<String> task = this.b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                LogInstrumentation.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            LogInstrumentation.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task<String> taskContinueWithTask = aVar.start().continueWithTask(this.a, new Continuation() { // from class: com.google.firebase.messaging.u0
            public final Object then(Task task2) {
                return v0.a(this.a, str, task2);
            }
        });
        this.b.put(str, taskContinueWithTask);
        return taskContinueWithTask;
    }
}
