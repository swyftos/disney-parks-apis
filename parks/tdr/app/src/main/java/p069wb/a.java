package p069wb;

import Eb.k;
import Ua.s;
import java.io.IOException;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C;
import p050qb.D;
import p050qb.E;
import p050qb.m;
import p050qb.n;
import p050qb.w;
import p050qb.x;
import p053rb.d;

/* JADX INFO: compiled from: BridgeInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lwb/a;", "Lqb/w;", "Lqb/n;", "cookieJar", "<init>", "(Lqb/n;)V", "", "Lqb/m;", "cookies", "", "b", "(Ljava/util/List;)Ljava/lang/String;", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "Lqb/n;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final n cookieJar;

    public a(n cookieJar) {
        C1346t.f(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    private final String b(List<m> cookies) {
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (Object obj : cookies) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
            }
            m mVar = (m) obj;
            if (i > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.getName());
            sb2.append('=');
            sb2.append(mVar.getValue());
            i = i2;
        }
        String string = sb2.toString();
        C1346t.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // p050qb.w
    public D a(w.a chain) throws IOException {
        E body;
        C1346t.f(chain, "chain");
        B bRequest = chain.request();
        B.a aVarH = bRequest.h();
        C body2 = bRequest.getBody();
        if (body2 != null) {
            x contentType = body2.getContentType();
            if (contentType != null) {
                aVarH.e("Content-Type", contentType.getMediaType());
            }
            long jContentLength = body2.contentLength();
            if (jContentLength != -1) {
                aVarH.e("Content-Length", String.valueOf(jContentLength));
                aVarH.h("Transfer-Encoding");
            } else {
                aVarH.e("Transfer-Encoding", "chunked");
                aVarH.h("Content-Length");
            }
        }
        boolean z = false;
        if (bRequest.d("Host") == null) {
            aVarH.e("Host", d.R(bRequest.getUrl(), false, 1, null));
        }
        if (bRequest.d("Connection") == null) {
            aVarH.e("Connection", "Keep-Alive");
        }
        if (bRequest.d("Accept-Encoding") == null && bRequest.d("Range") == null) {
            aVarH.e("Accept-Encoding", "gzip");
            z = true;
        }
        List<m> listA = this.cookieJar.a(bRequest.getUrl());
        if (!listA.isEmpty()) {
            aVarH.e("Cookie", b(listA));
        }
        if (bRequest.d("User-Agent") == null) {
            aVarH.e("User-Agent", "okhttp/4.10.0");
        }
        D dB = chain.b(aVarH.b());
        e.f(this.cookieJar, bRequest.getUrl(), dB.getHeaders());
        D.a aVarS = dB.U().s(bRequest);
        if (z && s.z("gzip", D.P(dB, "Content-Encoding", null, 2, null), true) && e.b(dB) && (body = dB.getBody()) != null) {
            k kVar = new k(body.getSource());
            aVarS.l(dB.getHeaders().g().g("Content-Encoding").g("Content-Length").e());
            aVarS.b(new h(D.P(dB, "Content-Type", null, 2, null), -1L, Eb.n.b(kVar)));
        }
        return aVarS.c();
    }
}
