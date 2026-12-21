package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile zzag f26824e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Context f26826g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final zzl f26820a = new zzf(zzj.V("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final zzl f26821b = new zzg(zzj.V("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final zzl f26822c = new zzh(zzj.V("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final zzl f26823d = new zzi(zzj.V("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f26825f = new Object();

    static z a(String str, zzj zzjVar, boolean z10, boolean z11) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, zzjVar, z10, z11);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static z b(String str, boolean z10, boolean z11, boolean z12) {
        return g(str, z10, false, false, true);
    }

    static /* synthetic */ String c(boolean z10, String str, zzj zzjVar) throws Exception {
        String str2 = (z10 || !f(str, zzjVar, true, false).f26843a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = A4.a.b("SHA-256");
        C2608m.l(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, A4.i.a(messageDigestB.digest(zzjVar.r4())), Boolean.valueOf(z10), "12451000.false");
    }

    static synchronized void d(Context context) {
        if (f26826g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f26826g = context.getApplicationContext();
        }
    }

    static boolean e() {
        boolean zA;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                zA = f26824e.a();
            } catch (RemoteException | DynamiteModule.LoadingException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                zA = false;
            }
            return zA;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static z f(final String str, final zzj zzjVar, final boolean z10, boolean z11) {
        try {
            h();
            C2608m.l(f26826g);
            try {
                return f26824e.Q2(new u(str, zzjVar, z10, z11), ObjectWrapper.r4(f26826g.getPackageManager())) ? z.b() : new x(new Callable() { // from class: com.google.android.gms.common.n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return p.c(z10, str, zzjVar);
                    }
                }, null);
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return z.d("module call", e10);
            }
        } catch (DynamiteModule.LoadingException e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return z.d("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    private static z g(String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        z zVarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            C2608m.l(f26826g);
            try {
                h();
                q qVar = new q(str, z10, false, ObjectWrapper.r4(f26826g), false, true);
                try {
                    s sVarA3 = z13 ? f26824e.A3(qVar) : f26824e.J3(qVar);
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
                } catch (RemoteException e10) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                    zVarD = z.d("module call", e10);
                }
            } catch (DynamiteModule.LoadingException e11) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                zVarD = z.d("module init: ".concat(String.valueOf(e11.getMessage())), e11);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zVarD;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    private static void h() throws DynamiteModule.LoadingException {
        if (f26824e != null) {
            return;
        }
        C2608m.l(f26826g);
        synchronized (f26825f) {
            try {
                if (f26824e == null) {
                    f26824e = zzaf.S(DynamiteModule.e(f26826g, DynamiteModule.f26858f, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
