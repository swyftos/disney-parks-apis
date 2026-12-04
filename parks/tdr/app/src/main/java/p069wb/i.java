package p069wb;

import java.net.Proxy;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.v;

/* JADX INFO: compiled from: RequestLine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lwb/i;", "", "<init>", "()V", "Lqb/B;", "request", "Ljava/net/Proxy$Type;", "proxyType", "", "b", "(Lqb/B;Ljava/net/Proxy$Type;)Z", "", "a", "(Lqb/B;Ljava/net/Proxy$Type;)Ljava/lang/String;", "Lqb/v;", "url", "c", "(Lqb/v;)Ljava/lang/String;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i {
    public static final i a = new i();

    private i() {
    }

    private final boolean b(B request, Proxy.Type proxyType) {
        return !request.f() && proxyType == Proxy.Type.HTTP;
    }

    public final String a(B request, Proxy.Type proxyType) {
        C1346t.f(request, "request");
        C1346t.f(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.getMethod());
        sb2.append(' ');
        i iVar = a;
        if (iVar.b(request, proxyType)) {
            sb2.append(request.getUrl());
        } else {
            sb2.append(iVar.c(request.getUrl()));
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        C1346t.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(v url) {
        C1346t.f(url, "url");
        String strD = url.d();
        String strF = url.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + ((Object) strF);
    }
}
