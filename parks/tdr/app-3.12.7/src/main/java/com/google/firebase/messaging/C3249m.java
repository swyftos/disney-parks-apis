package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.firebase.messaging.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C3249m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f32088c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static o0 f32089d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f32091b = new androidx.profileinstaller.g();

    public C3249m(Context context) {
        this.f32090a = context;
    }

    public static /* synthetic */ AbstractC2002j a(Context context, Intent intent, boolean z10, AbstractC2002j abstractC2002j) {
        return (A4.l.h() && ((Integer) abstractC2002j.n()).intValue() == 402) ? e(context, intent, z10).k(new androidx.profileinstaller.g(), new InterfaceC1995c() { // from class: com.google.firebase.messaging.k
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j2) {
                return C3249m.d(abstractC2002j2);
            }
        }) : abstractC2002j;
    }

    public static /* synthetic */ Integer c(AbstractC2002j abstractC2002j) {
        return -1;
    }

    public static /* synthetic */ Integer d(AbstractC2002j abstractC2002j) {
        return 403;
    }

    private static AbstractC2002j<Integer> e(Context context, Intent intent, boolean z10) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        o0 o0VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return o0VarF.d(intent).k(new androidx.profileinstaller.g(), new InterfaceC1995c() { // from class: com.google.firebase.messaging.l
                @Override // W4.InterfaceC1995c
                public final Object a(AbstractC2002j abstractC2002j) {
                    return C3249m.c(abstractC2002j);
                }
            });
        }
        if (Y.b().e(context)) {
            j0.e(context, o0VarF, intent);
        } else {
            o0VarF.d(intent);
        }
        return C2005m.f(-1);
    }

    private static o0 f(Context context, String str) {
        o0 o0Var;
        synchronized (f32088c) {
            try {
                if (f32089d == null) {
                    f32089d = new o0(context, str);
                }
                o0Var = f32089d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0Var;
    }

    public AbstractC2002j<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f32090a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public AbstractC2002j<Integer> h(final Context context, final Intent intent) {
        boolean z10 = A4.l.h() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? C2005m.c(this.f32091b, new Callable() { // from class: com.google.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(Y.b().g(context, intent));
            }
        }).l(this.f32091b, new InterfaceC1995c() { // from class: com.google.firebase.messaging.j
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j) {
                return C3249m.a(context, intent, z11, abstractC2002j);
            }
        }) : e(context, intent, z11);
    }
}
