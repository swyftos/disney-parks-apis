package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3199s1 extends AbstractC3186p2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char f30287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f30288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f30289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C3190q1 f30290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C3190q1 f30291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C3190q1 f30292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C3190q1 f30293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C3190q1 f30294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C3190q1 f30295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C3190q1 f30296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C3190q1 f30297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C3190q1 f30298n;

    C3199s1(W1 w10) {
        super(w10);
        this.f30287c = (char) 0;
        this.f30288d = -1L;
        this.f30290f = new C3190q1(this, 6, false, false);
        this.f30291g = new C3190q1(this, 6, true, false);
        this.f30292h = new C3190q1(this, 6, false, true);
        this.f30293i = new C3190q1(this, 5, false, false);
        this.f30294j = new C3190q1(this, 5, true, false);
        this.f30295k = new C3190q1(this, 5, false, true);
        this.f30296l = new C3190q1(this, 4, false, false);
        this.f30297m = new C3190q1(this, 3, false, false);
        this.f30298n = new C3190q1(this, 2, false, false);
    }

    static String A(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strB = B(z10, obj);
        String strB2 = B(z10, obj2);
        String strB3 = B(z10, obj3);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb2.append(str2);
            sb2.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb2.append(str3);
            sb2.append(strB3);
        }
        return sb2.toString();
    }

    @VisibleForTesting
    static String B(boolean z10, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z10) {
                return obj.toString();
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return obj.toString();
            }
            String str = obj.toString().charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l10.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof C3194r1) {
                return ((C3194r1) obj).f30243a;
            }
            return z10 ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z10 ? th.getClass().getName() : th.toString());
        String strG = G(W1.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && G(className).equals(strG)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
        }
        return sb2.toString();
    }

    private static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    protected static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new C3194r1(str);
    }

    @VisibleForTesting
    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    protected final String C() {
        String str;
        synchronized (this) {
            try {
                if (this.f30289e == null) {
                    if (this.f30193a.Q() != null) {
                        this.f30289e = this.f30193a.Q();
                    } else {
                        this.f30289e = this.f30193a.z().w();
                    }
                }
                C2608m.l(this.f30289e);
                str = this.f30289e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    protected final void F(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && Log.isLoggable(C(), i10)) {
            Log.println(i10, C(), A(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        C2608m.l(str);
        U1 u1G = this.f30193a.G();
        if (u1G == null) {
            Log.println(6, C(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!u1G.n()) {
                Log.println(6, C(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i10 >= 9) {
                i10 = 8;
            }
            u1G.z(new RunnableC3185p1(this, i10, str, obj, obj2, obj3));
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    protected final boolean j() {
        return false;
    }

    public final C3190q1 q() {
        return this.f30297m;
    }

    public final C3190q1 r() {
        return this.f30290f;
    }

    public final C3190q1 s() {
        return this.f30292h;
    }

    public final C3190q1 t() {
        return this.f30291g;
    }

    public final C3190q1 u() {
        return this.f30296l;
    }

    public final C3190q1 v() {
        return this.f30298n;
    }

    public final C3190q1 w() {
        return this.f30293i;
    }

    public final C3190q1 x() {
        return this.f30295k;
    }

    public final C3190q1 y() {
        return this.f30294j;
    }
}
