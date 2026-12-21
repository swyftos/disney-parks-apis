package p308x7;

import D7.APIErrorResponse;
import F7.VeriTransError;
import R8.b;
import R8.e;
import Ua.s;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import io.realm.M;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p221qb.D;

/* JADX INFO: compiled from: ApiUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0006J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0006J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0006J\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0006J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0006J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0006¨\u0006 "}, d2 = {"Lx7/a;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "b", "Landroid/content/Context;", "context", "k", "(Landroid/content/Context;)Ljava/lang/String;", "l", "c", "i", "h", "d", "f", "", "isNeedToken", "e", "(Z)Ljava/lang/String;", "m", "Lqb/D;", "response", "LD7/a;", "j", "(Lqb/D;)LD7/a;", "LF7/d;", "n", "(Lqb/D;)LF7/d;", "g", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60394a = new a();

    /* JADX INFO: renamed from: x7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiUtil.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0568a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60395a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.TVC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60395a = iArr;
        }
    }

    private a() {
    }

    public final String a() {
        return "application/json";
    }

    public final String b() {
        int i10 = C0568a.f60395a[e.f10734a.c().ordinal()];
        if (i10 == 1) {
            return "818982cd6a62e7927700a4fbabcd4534a4657a422711a83c725433839b172371";
        }
        if (i10 == 2) {
            return "3075c89af695f92cd3973e2dd5b3f9c970e5efe736611a94cebf6deb256027fe";
        }
        if (i10 == 3) {
            return "a9ca1de9464d39d71894adec541be978237fc416db741637cdaadfef4afffbe8";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String c(Context context) {
        C4448t.f(context, "context");
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public final String d() throws IOException {
        String strFn;
        M mC = B0.f46809a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject == null || (strFn = authRealmObject.Fn()) == null) {
                strFn = "";
            }
            Ia.b.a(mC, null);
            return strFn;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final String e(boolean isNeedToken) throws IOException {
        String strFn;
        M mC = B0.f46809a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject == null) {
                Ia.b.a(mC, null);
                return "";
            }
            if (isNeedToken) {
                strFn = authRealmObject.Fn() + ":" + authRealmObject.In();
            } else {
                strFn = authRealmObject.Fn();
            }
            Ia.b.a(mC, null);
            return strFn;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final String f() throws IOException {
        String str;
        M mC = B0.f46809a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject != null) {
                str = authRealmObject.Fn() + ":" + authRealmObject.In();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            Ia.b.a(mC, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    public final String g() throws IOException {
        String str;
        M mC = B0.f46809a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject == null) {
                str = "";
            } else {
                str = "Bearer " + (s.g0("prd", "dev", 0, false, 6, null) != -1 ? "00000000000000000000000000000000" : authRealmObject.Gn());
                if (str == null) {
                    str = "";
                }
            }
            Ia.b.a(mC, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final String h() throws IOException {
        String strFn;
        M mC = B0.f46809a.c();
        try {
            RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) mC.x1(RegisterDeviceResponse.class).x();
            if (registerDeviceResponse == null || (strFn = registerDeviceResponse.Fn()) == null) {
                strFn = "";
            }
            Ia.b.a(mC, null);
            return strFn;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final String i() {
        String DEVICE = Build.DEVICE;
        C4448t.e(DEVICE, "DEVICE");
        return DEVICE;
    }

    public final APIErrorResponse j(D response) {
        C4448t.f(response, "response");
        if (response.getCode() == 200 || response.getBody() == null) {
            this = null;
        }
        if (this == null) {
            return null;
        }
        try {
            return (APIErrorResponse) new p165m6.e().i(response.W(Long.MAX_VALUE).string(), APIErrorResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String k(Context context) {
        C4448t.f(context, "context");
        String string = context.getString(R$string.x_portal_language_code);
        C4448t.e(string, "getString(...)");
        return string;
    }

    public final String l() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public final String m(Context context) {
        C4448t.f(context, "context");
        return "TokyoDisneyResortApp/" + c(context) + " Android/" + Build.VERSION.RELEASE + " " + Build.MODEL;
    }

    public final VeriTransError n(D response) {
        C4448t.f(response, "response");
        if (response.getCode() == 200 || response.getBody() == null) {
            this = null;
        }
        if (this == null) {
            return null;
        }
        try {
            return (VeriTransError) new p165m6.e().i(response.W(Long.MAX_VALUE).string(), VeriTransError.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
