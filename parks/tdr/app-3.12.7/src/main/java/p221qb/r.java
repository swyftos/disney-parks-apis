package p221qb;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: EventListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 K2\u00020\u0001:\u0002IEB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\bJ!\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J1\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J9\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010\bJ\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\bJ\u001f\u00109\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\bJ\u001f\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\bJ\u001f\u0010C\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\bC\u0010:J\u001f\u0010D\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bD\u0010<J\u0017\u0010E\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\bJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010<J\u0017\u0010G\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\bJ\u001f\u0010H\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bH\u0010AJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bI\u0010AJ\u001f\u0010K\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010J\u001a\u00020>H\u0016¢\u0006\u0004\bK\u0010A¨\u0006L"}, d2 = {"Lqb/r;", "", "<init>", "()V", "Lqb/e;", "call", "Lza/G;", "e", "(Lqb/e;)V", "Lqb/v;", "url", "o", "(Lqb/e;Lqb/v;)V", "", "Ljava/net/Proxy;", "proxies", "n", "(Lqb/e;Lqb/v;Ljava/util/List;)V", "", "domainName", "m", "(Lqb/e;Ljava/lang/String;)V", "Ljava/net/InetAddress;", "inetAddressList", "l", "(Lqb/e;Ljava/lang/String;Ljava/util/List;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "proxy", "i", "(Lqb/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "B", "Lqb/t;", "handshake", "A", "(Lqb/e;Lqb/t;)V", "Lqb/A;", "protocol", "g", "(Lqb/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lqb/A;)V", "Ljava/io/IOException;", "ioe", "h", "(Lqb/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lqb/A;Ljava/io/IOException;)V", "Lqb/j;", "connection", "j", "(Lqb/e;Lqb/j;)V", "k", "t", "Lqb/B;", "request", "s", "(Lqb/e;Lqb/B;)V", "q", "", "byteCount", "p", "(Lqb/e;J)V", "r", "(Lqb/e;Ljava/io/IOException;)V", "y", "Lqb/D;", "response", "x", "(Lqb/e;Lqb/D;)V", "v", "u", "w", "c", "d", "f", "z", "b", "cachedResponse", "a", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public abstract class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f50777b = new a();

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"qb/r$a", "Lqb/r;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a extends r {
        a() {
        }
    }

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqb/r$c;", "", "Lqb/e;", "call", "Lqb/r;", "a", "(Lqb/e;)Lqb/r;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public interface c {
        r a(InterfaceC4865e call);
    }

    public void A(InterfaceC4865e call, t handshake) {
        C4448t.f(call, "call");
    }

    public void B(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void a(InterfaceC4865e call, D cachedResponse) {
        C4448t.f(call, "call");
        C4448t.f(cachedResponse, "cachedResponse");
    }

    public void b(InterfaceC4865e call, D response) {
        C4448t.f(call, "call");
        C4448t.f(response, "response");
    }

    public void c(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void d(InterfaceC4865e call, IOException ioe) {
        C4448t.f(call, "call");
        C4448t.f(ioe, "ioe");
    }

    public void e(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void f(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void g(InterfaceC4865e call, InetSocketAddress inetSocketAddress, Proxy proxy, A protocol) {
        C4448t.f(call, "call");
        C4448t.f(inetSocketAddress, "inetSocketAddress");
        C4448t.f(proxy, "proxy");
    }

    public void h(InterfaceC4865e call, InetSocketAddress inetSocketAddress, Proxy proxy, A protocol, IOException ioe) {
        C4448t.f(call, "call");
        C4448t.f(inetSocketAddress, "inetSocketAddress");
        C4448t.f(proxy, "proxy");
        C4448t.f(ioe, "ioe");
    }

    public void i(InterfaceC4865e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C4448t.f(call, "call");
        C4448t.f(inetSocketAddress, "inetSocketAddress");
        C4448t.f(proxy, "proxy");
    }

    public void j(InterfaceC4865e call, j connection) {
        C4448t.f(call, "call");
        C4448t.f(connection, "connection");
    }

    public void k(InterfaceC4865e call, j connection) {
        C4448t.f(call, "call");
        C4448t.f(connection, "connection");
    }

    public void l(InterfaceC4865e call, String domainName, List<InetAddress> inetAddressList) {
        C4448t.f(call, "call");
        C4448t.f(domainName, "domainName");
        C4448t.f(inetAddressList, "inetAddressList");
    }

    public void m(InterfaceC4865e call, String domainName) {
        C4448t.f(call, "call");
        C4448t.f(domainName, "domainName");
    }

    public void n(InterfaceC4865e call, v url, List<Proxy> proxies) {
        C4448t.f(call, "call");
        C4448t.f(url, "url");
        C4448t.f(proxies, "proxies");
    }

    public void o(InterfaceC4865e call, v url) {
        C4448t.f(call, "call");
        C4448t.f(url, "url");
    }

    public void p(InterfaceC4865e call, long byteCount) {
        C4448t.f(call, "call");
    }

    public void q(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void r(InterfaceC4865e call, IOException ioe) {
        C4448t.f(call, "call");
        C4448t.f(ioe, "ioe");
    }

    public void s(InterfaceC4865e call, B request) {
        C4448t.f(call, "call");
        C4448t.f(request, "request");
    }

    public void t(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void u(InterfaceC4865e call, long byteCount) {
        C4448t.f(call, "call");
    }

    public void v(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void w(InterfaceC4865e call, IOException ioe) {
        C4448t.f(call, "call");
        C4448t.f(ioe, "ioe");
    }

    public void x(InterfaceC4865e call, D response) {
        C4448t.f(call, "call");
        C4448t.f(response, "response");
    }

    public void y(InterfaceC4865e call) {
        C4448t.f(call, "call");
    }

    public void z(InterfaceC4865e call, D response) {
        C4448t.f(call, "call");
        C4448t.f(response, "response");
    }
}
