package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class p {
    private static volatile zzag e;
    private static Context g;
    static final zzl a = new zzf(zzj.V("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    static final zzl b = new zzg(zzj.V("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    static final zzl c = new zzh(zzj.V("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    static final zzl d = new zzi(zzj.V("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    private static final Object f = new Object();

    static z a(String str, zzj zzjVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, zzjVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static z b(String str, boolean z, boolean z2, boolean z3) {
        return g(str, z, false, false, true);
    }

    static /* synthetic */ String c(boolean z, String str, zzj zzjVar) throws Exception {
        String str2 = (z || !f(str, zzjVar, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = B4.a.b("SHA-256");
        C0819m.l(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, B4.j.a(messageDigestB.digest(zzjVar.r4())), Boolean.valueOf(z), "12451000.false");
    }

    static synchronized void d(Context context) {
        if (g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            g = context.getApplicationContext();
        }
    }

    static boolean e() {
        boolean zA;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                zA = e.a();
            } catch (RemoteException | DynamiteModule.LoadingException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                zA = false;
            }
            return zA;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static z f(final String str, final zzj zzjVar, final boolean z, boolean z2) {
        try {
            h();
            C0819m.l(g);
            try {
                return e.P2(new u(str, zzjVar, z, z2), ObjectWrapper.r4(g.getPackageManager())) ? z.b() : new x(new Callable() { // from class: com.google.android.gms.common.n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return p.c(z, str, zzjVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return z.d("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return z.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    private static z g(String str, boolean z, boolean z2, boolean z3, boolean z8) {
        z zVarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            C0819m.l(g);
            try {
                h();
                q qVar = new q(str, z, false, ObjectWrapper.r4(g), false, true);
                try {
                    s sVarA3 = z8 ? e.A3(qVar) : e.K3(qVar);
                    if (sVarA3.X()) {
                        zVarD = z.f(sVarA3.Y());
                    } else {
                        String strH = sVarA3.h();
                        PackageManager.NameNotFoundException nameNotFoundException = sVarA3.Z() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strH == null) {
                            strH = "error checking package certificate";
                        }
                        zVarD = z.g(sVarA3.Y(), sVarA3.Z(), strH, nameNotFoundException);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    zVarD = z.d("module call", e2);
                }
            } catch (DynamiteModule.LoadingException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                zVarD = z.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zVarD;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    private static void h() throws DynamiteModule.LoadingException {
        if (e != null) {
            return;
        }
        C0819m.l(g);
        synchronized (f) {
            try {
                if (e == null) {
                    e = zzaf.S(DynamiteModule.e(g, DynamiteModule.f, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
