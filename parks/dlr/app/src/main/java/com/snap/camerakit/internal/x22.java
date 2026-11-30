package com.snap.camerakit.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x22 {
    public static x22 e;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final Object c = new Object();
    public int d = 0;

    public x22(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new oi1(this), intentFilter);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0046 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0049 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public static int b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return 1;
            }
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                        return 3;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 4;
                    case 13:
                        break;
                    case 16:
                    case 19:
                    default:
                        return 6;
                    case 18:
                        return 2;
                    case 20:
                        if (up3.a >= 29) {
                            return 9;
                        }
                        return 0;
                }
            } else {
                if (type == 1) {
                    return 2;
                }
                if (type == 9) {
                    return 7;
                }
                if (type == 4 || type == 5) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                            return 3;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            return 4;
                        case 13:
                            break;
                        case 16:
                        case 19:
                        default:
                            return 6;
                        case 18:
                            return 2;
                        case 20:
                            if (up3.a >= 29) {
                                return 9;
                            }
                            return 0;
                    }
                } else if (type != 6) {
                    return 8;
                }
            }
            return 5;
        } catch (SecurityException unused) {
            return 0;
        }
    }

    public static void d(x22 x22Var, int i) {
        synchronized (x22Var.c) {
            try {
                if (x22Var.d == i) {
                    return;
                }
                x22Var.d = i;
                for (WeakReference weakReference : x22Var.b) {
                    j81 j81Var = (j81) weakReference.get();
                    if (j81Var != null) {
                        j81Var.a(i);
                    } else {
                        x22Var.b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int a() {
        int i;
        synchronized (this.c) {
            i = this.d;
        }
        return i;
    }

    public final /* synthetic */ void c(j81 j81Var) {
        j81Var.a(a());
    }

    public final void e(final j81 j81Var) {
        for (WeakReference weakReference : this.b) {
            if (weakReference.get() == null) {
                this.b.remove(weakReference);
            }
        }
        this.b.add(new WeakReference(j81Var));
        this.a.post(new Runnable() { // from class: com.snap.camerakit.internal.w22
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(j81Var);
            }
        });
    }
}
