package p069wb;

import Eb.e;
import Eb.n;
import Ua.s;
import java.io.IOException;
import java.net.ProtocolException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C;
import p050qb.D;
import p050qb.E;
import p050qb.w;
import p053rb.d;
import p065vb.c;

/* JADX INFO: compiled from: CallServerInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lwb/b;", "Lqb/w;", "", "forWebSocket", "<init>", "(Z)V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "Z", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean forWebSocket;

    public b(boolean z) {
        this.forWebSocket = z;
    }

    @Override // p050qb.w
    public D a(w.a chain) throws IOException {
        boolean z;
        D.a aVarP;
        C1346t.f(chain, "chain");
        g gVar = (g) chain;
        c exchange = gVar.getExchange();
        C1346t.c(exchange);
        B request = gVar.getRequest();
        C body = request.getBody();
        long jCurrentTimeMillis = System.currentTimeMillis();
        exchange.t(request);
        if (!f.a(request.getMethod()) || body == null) {
            exchange.n();
            z = true;
            aVarP = null;
        } else {
            if (s.z("100-continue", request.d("Expect"), true)) {
                exchange.f();
                aVarP = exchange.p(true);
                exchange.r();
                z = false;
            } else {
                z = true;
                aVarP = null;
            }
            if (aVarP != null) {
                exchange.n();
                if (!exchange.getConnection().w()) {
                    exchange.m();
                }
            } else if (body.isDuplex()) {
                exchange.f();
                body.writeTo(n.a(exchange.c(request, true)));
            } else {
                e eVarA = n.a(exchange.c(request, false));
                body.writeTo(eVarA);
                eVarA.close();
            }
        }
        if (body == null || !body.isDuplex()) {
            exchange.e();
        }
        if (aVarP == null) {
            aVarP = exchange.p(false);
            C1346t.c(aVarP);
            if (z) {
                exchange.r();
                z = false;
            }
        }
        D dC = aVarP.s(request).j(exchange.getConnection().getHandshake()).t(jCurrentTimeMillis).r(System.currentTimeMillis()).c();
        int code = dC.getCode();
        if (code == 100) {
            D.a aVarP2 = exchange.p(false);
            C1346t.c(aVarP2);
            if (z) {
                exchange.r();
            }
            dC = aVarP2.s(request).j(exchange.getConnection().getHandshake()).t(jCurrentTimeMillis).r(System.currentTimeMillis()).c();
            code = dC.getCode();
        }
        exchange.q(dC);
        D dC2 = (this.forWebSocket && code == 101) ? dC.U().b(d.c).c() : dC.U().b(exchange.o(dC)).c();
        if (s.z("close", dC2.getRequest().d("Connection"), true) || s.z("close", D.P(dC2, "Connection", null, 2, null), true)) {
            exchange.m();
        }
        if (code == 204 || code == 205) {
            E body2 = dC2.getBody();
            if ((body2 == null ? -1L : body2.getContentLength()) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(code);
                sb2.append(" had non-zero Content-Length: ");
                E body3 = dC2.getBody();
                sb2.append(body3 != null ? Long.valueOf(body3.getContentLength()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return dC2;
    }
}
