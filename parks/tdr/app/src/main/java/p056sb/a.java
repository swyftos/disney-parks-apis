package p056sb;

import Ua.s;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C1565a;
import p050qb.D;
import p050qb.F;
import p050qb.InterfaceC1566b;
import p050qb.h;
import p050qb.o;
import p050qb.q;
import p050qb.v;

/* JADX INFO: compiled from: JavaNetAuthenticator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lsb/a;", "Lqb/b;", "Lqb/q;", "defaultDns", "<init>", "(Lqb/q;)V", "Ljava/net/Proxy;", "Lqb/v;", "url", "dns", "Ljava/net/InetAddress;", "b", "(Ljava/net/Proxy;Lqb/v;Lqb/q;)Ljava/net/InetAddress;", "Lqb/F;", "route", "Lqb/D;", "response", "Lqb/B;", "a", "(Lqb/F;Lqb/D;)Lqb/B;", "d", "Lqb/q;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a implements InterfaceC1566b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final q defaultDns;

    /* JADX INFO: renamed from: sb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JavaNetAuthenticator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class C0186a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            a = iArr;
        }
    }

    public a(q defaultDns) {
        C1346t.f(defaultDns, "defaultDns");
        this.defaultDns = defaultDns;
    }

    private final InetAddress b(Proxy proxy, v vVar, q qVar) throws IOException {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0186a.a[type.ordinal()]) == 1) {
            return (InetAddress) C1321q.l0(qVar.a(vVar.getHost()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        C1346t.e(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // p050qb.InterfaceC1566b
    public B a(F route, D response) throws IOException {
        C1565a address;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C1346t.f(response, "response");
        List<h> listI = response.i();
        B request = response.getRequest();
        v url = request.getUrl();
        boolean z = response.getCode() == 407;
        Proxy proxy = route == null ? null : route.getProxy();
        if (proxy == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (h hVar : listI) {
            if (s.z("Basic", hVar.getScheme(), true)) {
                q dns = (route == null || (address = route.getAddress()) == null) ? null : address.getDns();
                if (dns == null) {
                    dns = this.defaultDns;
                }
                if (z) {
                    SocketAddress socketAddressAddress = proxy.address();
                    if (socketAddressAddress == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    C1346t.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, url, dns), inetSocketAddress.getPort(), url.getScheme(), hVar.b(), hVar.getScheme(), url.t(), Authenticator.RequestorType.PROXY);
                } else {
                    String host = url.getHost();
                    C1346t.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(host, b(proxy, url, dns), url.getPort(), url.getScheme(), hVar.b(), hVar.getScheme(), url.t(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    C1346t.e(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    C1346t.e(password, "auth.password");
                    return request.h().e(str, o.a(userName, new String(password), hVar.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ a(q qVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? q.b : qVar);
    }
}
