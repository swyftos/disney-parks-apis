package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0814h {
    private static final Object a = new Object();
    private static g0 b = null;
    static HandlerThread c = null;
    private static Executor d = null;
    private static boolean e = false;

    public static int a() {
        return 4225;
    }

    public static AbstractC0814h b(Context context) {
        synchronized (a) {
            try {
                if (b == null) {
                    b = new g0(context.getApplicationContext(), e ? c().getLooper() : context.getMainLooper(), d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public static HandlerThread c() {
        synchronized (a) {
            try {
                HandlerThread handlerThread = c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                c = handlerThread2;
                handlerThread2.start();
                return c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void d(b0 b0Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        d(new b0(str, str2, 4225, z), serviceConnection, str3);
    }

    protected abstract boolean f(b0 b0Var, ServiceConnection serviceConnection, String str, Executor executor);
}
