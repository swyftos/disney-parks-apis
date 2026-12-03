package B7;

import G7.APIErrorResponse;
import I7.VeriTransError;
import S8.b;
import S8.e;
import Ua.s;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import io.realm.M;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import qb.D;

/* JADX INFO: compiled from: ApiUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0006J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0006J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0006J\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0006J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0006J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0006¨\u0006 "}, d2 = {"LB7/a;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "b", "Landroid/content/Context;", "context", "k", "(Landroid/content/Context;)Ljava/lang/String;", "l", "c", "i", "h", "d", "f", "", "isNeedToken", "e", "(Z)Ljava/lang/String;", "m", "Lqb/D;", "response", "LG7/a;", "j", "(Lqb/D;)LG7/a;", "LI7/d;", "n", "(Lqb/D;)LI7/d;", "g", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: B7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiUtil.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0001a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private a() {
    }

    public final String a() {
        return "application/json";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String b() throws NoWhenBranchMatchedException {
        int i = C0001a.a[e.a.c().ordinal()];
        if (i == 1) {
            return "818982cd6a62e7927700a4fbabcd4534a4657a422711a83c725433839b172371";
        }
        if (i == 2) {
            return "3075c89af695f92cd3973e2dd5b3f9c970e5efe736611a94cebf6deb256027fe";
        }
        if (i == 3) {
            return "a9ca1de9464d39d71894adec541be978237fc416db741637cdaadfef4afffbe8";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String c(Context context) {
        t.f(context, "context");
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public final String d() {
        String strZm;
        M mC = z0.a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject == null || (strZm = authRealmObject.Zm()) == null) {
                strZm = "";
            }
            Ia.b.a(mC, (Throwable) null);
            return strZm;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final String e(boolean isNeedToken) {
        String strZm;
        M mC = z0.a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject == null) {
                Ia.b.a(mC, (Throwable) null);
                return "";
            }
            if (isNeedToken) {
                strZm = authRealmObject.Zm() + ":" + authRealmObject.cn();
            } else {
                strZm = authRealmObject.Zm();
            }
            Ia.b.a(mC, (Throwable) null);
            return strZm;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final String f() {
        String str;
        M mC = z0.a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject != null) {
                str = authRealmObject.Zm() + ":" + authRealmObject.cn();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            Ia.b.a(mC, (Throwable) null);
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
    public final String g() {
        String str;
        M mC = z0.a.c();
        try {
            AuthRealmObject authRealmObject = (AuthRealmObject) mC.x1(AuthRealmObject.class).x();
            if (authRealmObject == null) {
                str = "";
            } else {
                str = "Bearer " + (s.g0("prd", "dev", 0, false, 6, (Object) null) != -1 ? "00000000000000000000000000000000" : authRealmObject.an());
                if (str == null) {
                    str = "";
                }
            }
            Ia.b.a(mC, (Throwable) null);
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

    public final String h() {
        String strZm;
        M mC = z0.a.c();
        try {
            RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) mC.x1(RegisterDeviceResponse.class).x();
            if (registerDeviceResponse == null || (strZm = registerDeviceResponse.Zm()) == null) {
                strZm = "";
            }
            Ia.b.a(mC, (Throwable) null);
            return strZm;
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
        String str = Build.DEVICE;
        t.e(str, "DEVICE");
        return str;
    }

    public final APIErrorResponse j(D response) {
        t.f(response, "response");
        if (response.k() == 200 || response.a() == null) {
            this = null;
        }
        if (this == null) {
            return null;
        }
        try {
            return (APIErrorResponse) new p047q6.e().h(response.Y(Long.MAX_VALUE).string(), APIErrorResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String k(Context context) {
        t.f(context, "context");
        String string = context.getString(R$string.x_portal_language_code);
        t.e(string, "getString(...)");
        return string;
    }

    public final String l() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public final String m(Context context) {
        t.f(context, "context");
        return "TokyoDisneyResortApp/" + c(context) + " Android/" + Build.VERSION.RELEASE + " " + Build.MODEL;
    }

    public final VeriTransError n(D response) {
        t.f(response, "response");
        if (response.k() == 200 || response.a() == null) {
            this = null;
        }
        if (this == null) {
            return null;
        }
        try {
            return (VeriTransError) new p047q6.e().h(response.Y(Long.MAX_VALUE).string(), VeriTransError.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
