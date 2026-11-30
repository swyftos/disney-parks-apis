package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@KeepForSdk
@Instrumented
public class m {
    private static final Object c = new Object();
    private static n1 d;
    private final Context a;
    private final Executor b = new androidx.profileinstaller.g();

    public m(Context context) {
        this.a = context;
    }

    public static /* synthetic */ Task a(Context context, Intent intent, boolean z, Task task) {
        return (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) ? e(context, intent, z).continueWith(new androidx.profileinstaller.g(), new Continuation() { // from class: com.google.firebase.messaging.k
            public final Object then(Task task2) {
                return m.d(task2);
            }
        }) : task;
    }

    public static /* synthetic */ Integer c(Task task) {
        return -1;
    }

    public static /* synthetic */ Integer d(Task task) {
        return 403;
    }

    private static Task<Integer> e(Context context, Intent intent, boolean z) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            LogInstrumentation.d("FirebaseMessaging", "Binding to service");
        }
        n1 n1VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z) {
            return n1VarF.d(intent).continueWith(new androidx.profileinstaller.g(), new Continuation() { // from class: com.google.firebase.messaging.l
                public final Object then(Task task) {
                    return m.c(task);
                }
            });
        }
        if (x0.b().e(context)) {
            i1.e(context, n1VarF, intent);
        } else {
            n1VarF.d(intent);
        }
        return Tasks.forResult(-1);
    }

    private static n1 f(Context context, String str) {
        n1 n1Var;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new n1(context, str);
                }
                n1Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n1Var;
    }

    @KeepForSdk
    public Task<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public Task<Integer> h(final Context context, final Intent intent) {
        boolean z = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.call(this.b, new Callable() { // from class: com.google.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(x0.b().g(context, intent));
            }
        }).continueWithTask(this.b, new Continuation() { // from class: com.google.firebase.messaging.j
            public final Object then(Task task) {
                return m.a(context, intent, z2, task);
            }
        }) : e(context, intent, z2);
    }
}
