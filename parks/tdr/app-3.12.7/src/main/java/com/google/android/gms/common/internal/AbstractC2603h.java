package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2603h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f26729a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g0 f26730b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static HandlerThread f26731c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f26732d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f26733e = false;

    public static int a() {
        return 4225;
    }

    public static AbstractC2603h b(Context context) {
        synchronized (f26729a) {
            try {
                if (f26730b == null) {
                    f26730b = new g0(context.getApplicationContext(), f26733e ? c().getLooper() : context.getMainLooper(), f26732d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f26730b;
    }

    public static HandlerThread c() {
        synchronized (f26729a) {
            try {
                HandlerThread handlerThread = f26731c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f26731c = handlerThread2;
                handlerThread2.start();
                return f26731c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void d(b0 b0Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z10) {
        d(new b0(str, str2, 4225, z10), serviceConnection, str3);
    }

    protected abstract boolean f(b0 b0Var, ServiceConnection serviceConnection, String str, Executor executor);
}
