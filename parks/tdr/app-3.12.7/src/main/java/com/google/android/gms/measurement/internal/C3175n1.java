package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3175n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final AtomicReference f30176b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final AtomicReference f30177c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final AtomicReference f30178d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S4.e f30179a;

    public C3175n1(S4.e eVar) {
        this.f30179a = eVar;
    }

    private static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        C2608m.l(strArr);
        C2608m.l(strArr2);
        C2608m.l(atomicReference);
        C2608m.a(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            Object obj = strArr[i10];
            if (str == obj || str.equals(obj)) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i10];
                        if (str2 == null) {
                            str2 = strArr2[i10] + "(" + strArr[i10] + ")";
                            strArr3[i10] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Object obj : objArr) {
            String strB = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (strB != null) {
                if (sb2.length() != 1) {
                    sb2.append(", ");
                }
                sb2.append(strB);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected final String b(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        if (!this.f30179a.zza()) {
            return bundle.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb2.length() != 8) {
                sb2.append(", ");
            }
            sb2.append(e(str));
            sb2.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strA = a(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strA = a((Object[]) obj);
            } else {
                strA = obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb2.append(strA);
        }
        sb2.append("}]");
        return sb2.toString();
    }

    protected final String c(C3212v c3212v) {
        String string;
        if (!this.f30179a.zza()) {
            return c3212v.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("origin=");
        sb2.append(c3212v.f30337c);
        sb2.append(",name=");
        sb2.append(d(c3212v.f30335a));
        sb2.append(",params=");
        C3202t c3202t = c3212v.f30336b;
        if (c3202t == null) {
            string = null;
        } else {
            string = !this.f30179a.zza() ? c3202t.toString() : b(c3202t.Y());
        }
        sb2.append(string);
        return sb2.toString();
    }

    protected final String d(String str) {
        if (str == null) {
            return null;
        }
        return !this.f30179a.zza() ? str : g(str, S4.o.f11118c, S4.o.f11116a, f30176b);
    }

    protected final String e(String str) {
        if (str == null) {
            return null;
        }
        return !this.f30179a.zza() ? str : g(str, S4.p.f11121b, S4.p.f11120a, f30177c);
    }

    protected final String f(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f30179a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, S4.q.f11125b, S4.q.f11124a, f30178d);
        }
        return "experiment_id(" + str + ")";
    }
}
