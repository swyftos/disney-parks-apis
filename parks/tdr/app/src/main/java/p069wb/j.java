package p069wb;

import Ua.p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C;
import p050qb.D;
import p050qb.E;
import p050qb.F;
import p050qb.v;
import p050qb.w;
import p050qb.z;
import p053rb.d;
import p065vb.c;
import p065vb.e;
import p065vb.f;

/* JADX INFO: compiled from: RetryAndFollowUpInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0007\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%¨\u0006&"}, d2 = {"Lwb/j;", "Lqb/w;", "Lqb/z;", "client", "<init>", "(Lqb/z;)V", "Ljava/io/IOException;", "e", "Lvb/e;", "call", "Lqb/B;", "userRequest", "", "requestSendStarted", "(Ljava/io/IOException;Lvb/e;Lqb/B;Z)Z", "f", "(Ljava/io/IOException;Lqb/B;)Z", "d", "(Ljava/io/IOException;Z)Z", "Lqb/D;", "userResponse", "Lvb/c;", "exchange", "c", "(Lqb/D;Lvb/c;)Lqb/B;", "", "method", "b", "(Lqb/D;Ljava/lang/String;)Lqb/B;", "", "defaultDelay", "g", "(Lqb/D;I)I", "Lqb/w$a;", "chain", "a", "(Lqb/w$a;)Lqb/D;", "Lqb/z;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class j implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final z client;

    public j(z client) {
        C1346t.f(client, "client");
        this.client = client;
    }

    private final B b(D userResponse, String method) {
        String strP;
        v vVarQ;
        if (!this.client.getFollowRedirects() || (strP = D.P(userResponse, "Location", null, 2, null)) == null || (vVarQ = userResponse.getRequest().getUrl().q(strP)) == null) {
            return null;
        }
        if (!C1346t.a(vVarQ.getScheme(), userResponse.getRequest().getUrl().getScheme()) && !this.client.getFollowSslRedirects()) {
            return null;
        }
        B.a aVarH = userResponse.getRequest().h();
        if (f.a(method)) {
            int code = userResponse.getCode();
            f fVar = f.a;
            boolean z = fVar.c(method) || code == 308 || code == 307;
            if (!fVar.b(method) || code == 308 || code == 307) {
                aVarH.g(method, z ? userResponse.getRequest().getBody() : null);
            } else {
                aVarH.g("GET", null);
            }
            if (!z) {
                aVarH.h("Transfer-Encoding");
                aVarH.h("Content-Length");
                aVarH.h("Content-Type");
            }
        }
        if (!d.j(userResponse.getRequest().getUrl(), vVarQ)) {
            aVarH.h("Authorization");
        }
        return aVarH.p(vVarQ).b();
    }

    private final B c(D userResponse, c exchange) throws IOException {
        f connection;
        F route = (exchange == null || (connection = exchange.getConnection()) == null) ? null : connection.getRoute();
        int code = userResponse.getCode();
        String method = userResponse.getRequest().getMethod();
        if (code != 307 && code != 308) {
            if (code == 401) {
                return this.client.getAuthenticator().a(route, userResponse);
            }
            if (code == 421) {
                C body = userResponse.getRequest().getBody();
                if ((body != null && body.isOneShot()) || exchange == null || !exchange.k()) {
                    return null;
                }
                exchange.getConnection().y();
                return userResponse.getRequest();
            }
            if (code == 503) {
                D priorResponse = userResponse.getPriorResponse();
                if ((priorResponse == null || priorResponse.getCode() != 503) && g(userResponse, Integer.MAX_VALUE) == 0) {
                    return userResponse.getRequest();
                }
                return null;
            }
            if (code == 407) {
                C1346t.c(route);
                if (route.getProxy().type() == Proxy.Type.HTTP) {
                    return this.client.getProxyAuthenticator().a(route, userResponse);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (code == 408) {
                if (!this.client.getRetryOnConnectionFailure()) {
                    return null;
                }
                C body2 = userResponse.getRequest().getBody();
                if (body2 != null && body2.isOneShot()) {
                    return null;
                }
                D priorResponse2 = userResponse.getPriorResponse();
                if ((priorResponse2 == null || priorResponse2.getCode() != 408) && g(userResponse, 0) <= 0) {
                    return userResponse.getRequest();
                }
                return null;
            }
            switch (code) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return b(userResponse, method);
    }

    private final boolean d(IOException e, boolean requestSendStarted) {
        if (e instanceof ProtocolException) {
            return false;
        }
        if (e instanceof InterruptedIOException) {
            return (e instanceof SocketTimeoutException) && !requestSendStarted;
        }
        return (((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException e, e call, B userRequest, boolean requestSendStarted) {
        if (this.client.getRetryOnConnectionFailure()) {
            return !(requestSendStarted && f(e, userRequest)) && d(e, requestSendStarted) && call.A();
        }
        return false;
    }

    private final boolean f(IOException e, B userRequest) {
        C body = userRequest.getBody();
        return (body != null && body.isOneShot()) || (e instanceof FileNotFoundException);
    }

    private final int g(D userResponse, int defaultDelay) {
        String strP = D.P(userResponse, "Retry-After", null, 2, null);
        if (strP == null) {
            return defaultDelay;
        }
        if (!new p("\\d+").i(strP)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strP);
        C1346t.e(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // p050qb.w
    public D a(w.a chain) throws IOException {
        D dB;
        C1346t.f(chain, "chain");
        g gVar = (g) chain;
        B request = gVar.getRequest();
        e call = gVar.getCall();
        List listK = C1321q.k();
        int i = 0;
        D d = null;
        while (true) {
            boolean z = true;
            while (true) {
                call.m(request, z);
                try {
                    if (call.getCanceled()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        try {
                            dB = gVar.b(request);
                        } catch (IOException e) {
                            if (!e(e, call, request, !(e instanceof ConnectionShutdownException))) {
                                throw d.Y(e, listK);
                            }
                            listK = C1321q.K0(listK, e);
                            call.n(true);
                            z = false;
                        }
                    } catch (RouteException e2) {
                        if (!e(e2.getLastConnectException(), call, request, false)) {
                            throw d.Y(e2.getFirstConnectException(), listK);
                        }
                        listK = C1321q.K0(listK, e2.getFirstConnectException());
                        call.n(true);
                        z = false;
                    }
                    call.n(true);
                    z = false;
                } catch (Throwable th) {
                    call.n(true);
                    throw th;
                }
            }
            if (d != null) {
                dB = dB.U().p(d.U().b(null).c()).c();
            }
            d = dB;
            c interceptorScopedExchange = call.getInterceptorScopedExchange();
            B bC = c(d, interceptorScopedExchange);
            if (bC == null) {
                if (interceptorScopedExchange != null && interceptorScopedExchange.getIsDuplex()) {
                    call.D();
                }
                call.n(false);
                return d;
            }
            C body = bC.getBody();
            if (body != null && body.isOneShot()) {
                call.n(false);
                return d;
            }
            E body2 = d.getBody();
            if (body2 != null) {
                d.m(body2);
            }
            i++;
            if (i > 20) {
                throw new ProtocolException(C1346t.n("Too many follow-up requests: ", Integer.valueOf(i)));
            }
            call.n(true);
            request = bC;
        }
    }
}
