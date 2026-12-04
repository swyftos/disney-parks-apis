package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.firebase.messaging.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1460m {
    private static final Object c = new Object();
    private static o0 d;
    private final Context a;
    private final Executor b = new androidx.profileinstaller.g();

    public C1460m(Context context) {
        this.a = context;
    }

    public static /* synthetic */ AbstractC0766j a(Context context, Intent intent, boolean z, AbstractC0766j abstractC0766j) {
        return (B4.m.h() && ((Integer) abstractC0766j.n()).intValue() == 402) ? e(context, intent, z).k(new androidx.profileinstaller.g(), new InterfaceC0759c() { // from class: com.google.firebase.messaging.k
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j2) {
                return C1460m.d(abstractC0766j2);
            }
        }) : abstractC0766j;
    }

    public static /* synthetic */ Integer c(AbstractC0766j abstractC0766j) {
        return -1;
    }

    public static /* synthetic */ Integer d(AbstractC0766j abstractC0766j) {
        return 403;
    }

    private static AbstractC0766j<Integer> e(Context context, Intent intent, boolean z) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        o0 o0VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z) {
            return o0VarF.d(intent).k(new androidx.profileinstaller.g(), new InterfaceC0759c() { // from class: com.google.firebase.messaging.l
                @Override // X4.InterfaceC0759c
                public final Object a(AbstractC0766j abstractC0766j) {
                    return C1460m.c(abstractC0766j);
                }
            });
        }
        if (Y.b().e(context)) {
            j0.e(context, o0VarF, intent);
        } else {
            o0VarF.d(intent);
        }
        return C0769m.f(-1);
    }

    private static o0 f(Context context, String str) {
        o0 o0Var;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new o0(context, str);
                }
                o0Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0Var;
    }

    public AbstractC0766j<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public AbstractC0766j<Integer> h(final Context context, final Intent intent) {
        boolean z = B4.m.h() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? C0769m.c(this.b, new Callable() { // from class: com.google.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(Y.b().g(context, intent));
            }
        }).l(this.b, new InterfaceC0759c() { // from class: com.google.firebase.messaging.j
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j) {
                return C1460m.a(context, intent, z2, abstractC0766j);
            }
        }) : e(context, intent, z2);
    }
}
