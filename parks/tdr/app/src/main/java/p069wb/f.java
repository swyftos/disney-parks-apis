package p069wb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: HttpMethod.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lwb/f;", "", "<init>", "()V", "", "method", "", "d", "(Ljava/lang/String;)Z", "a", "c", "b", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f {
    public static final f a = new f();

    private f() {
    }

    public static final boolean a(String method) {
        C1346t.f(method, "method");
        return (C1346t.a(method, "GET") || C1346t.a(method, "HEAD")) ? false : true;
    }

    public static final boolean d(String method) {
        C1346t.f(method, "method");
        return C1346t.a(method, "POST") || C1346t.a(method, "PUT") || C1346t.a(method, "PATCH") || C1346t.a(method, "PROPPATCH") || C1346t.a(method, "REPORT");
    }

    public final boolean b(String method) {
        C1346t.f(method, "method");
        return !C1346t.a(method, "PROPFIND");
    }

    public final boolean c(String method) {
        C1346t.f(method, "method");
        return C1346t.a(method, "PROPFIND");
    }
}
