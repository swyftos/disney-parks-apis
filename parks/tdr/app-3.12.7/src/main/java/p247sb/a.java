package p247sb;

import Ua.s;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.C4861a;
import p221qb.D;
import p221qb.F;
import p221qb.InterfaceC4862b;
import p221qb.h;
import p221qb.o;
import p221qb.q;
import p221qb.v;
import p314y0.e;

/* JADX INFO: compiled from: JavaNetAuthenticator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lsb/a;", "Lqb/b;", "Lqb/q;", "defaultDns", "<init>", "(Lqb/q;)V", "Ljava/net/Proxy;", "Lqb/v;", "url", "dns", "Ljava/net/InetAddress;", "b", "(Ljava/net/Proxy;Lqb/v;Lqb/q;)Ljava/net/InetAddress;", "Lqb/F;", "route", "Lqb/D;", "response", "Lqb/B;", "a", "(Lqb/F;Lqb/D;)Lqb/B;", "d", "Lqb/q;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class a implements InterfaceC4862b {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q defaultDns;

    /* JADX INFO: renamed from: sb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JavaNetAuthenticator.kt */
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public /* synthetic */ class C0490a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51694a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f51694a = iArr;
        }
    }

    public a(q defaultDns) {
        C4448t.f(defaultDns, "defaultDns");
        this.defaultDns = defaultDns;
    }

    private final InetAddress b(Proxy proxy, v vVar, q qVar) throws IOException {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0490a.f51694a[type.ordinal()]) == 1) {
            return (InetAddress) C4423q.l0(qVar.a(vVar.getHost()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        C4448t.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        C4448t.e(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // p221qb.InterfaceC4862b
    public B a(F route, D response) throws IOException {
        Proxy proxy;
        q dns;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C4861a address;
        C4448t.f(response, "response");
        List<h> listI = response.i();
        B request = response.getRequest();
        v url = request.getUrl();
        boolean z10 = response.getCode() == 407;
        if (route == null || (proxy = route.getProxy()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (h hVar : listI) {
            if (s.z("Basic", hVar.getScheme(), true)) {
                if (route == null || (address = route.getAddress()) == null || (dns = address.getDns()) == null) {
                    dns = this.defaultDns;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    C4448t.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    C4448t.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, url, dns), inetSocketAddress.getPort(), url.getScheme(), hVar.b(), hVar.getScheme(), url.t(), Authenticator.RequestorType.PROXY);
                } else {
                    String host = url.getHost();
                    C4448t.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(host, b(proxy, url, dns), url.getPort(), url.getScheme(), hVar.b(), hVar.getScheme(), url.t(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    C4448t.e(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    C4448t.e(password, "auth.password");
                    return request.h().c(str, o.a(userName, new String(password), hVar.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ a(q qVar, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? q.f50774b : qVar);
    }
}
