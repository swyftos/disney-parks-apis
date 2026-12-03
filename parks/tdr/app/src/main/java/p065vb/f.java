package p065vb;

import Eb.n;
import Ka.a;
import Ua.s;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p050qb.A;
import p050qb.B;
import p050qb.C1565a;
import p050qb.C1571g;
import p050qb.D;
import p050qb.F;
import p050qb.InterfaceC1569e;
import p050qb.i;
import p050qb.j;
import p050qb.l;
import p050qb.r;
import p050qb.t;
import p050qb.v;
import p050qb.z;
import p069wb.g;
import p076yb.e;
import p080zb.h;

/* JADX INFO: compiled from: RealConnection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u0001cB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020)2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020)2\u0006\u0010\"\u001a\u00020!2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H\u0000¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0011H\u0000¢\u0006\u0004\b5\u00103JE\u00107\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u00106\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b7\u00108J'\u0010<\u001a\u00020)2\u0006\u0010:\u001a\u0002092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010'H\u0000¢\u0006\u0004\b<\u0010=J\u001f\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0011¢\u0006\u0004\bG\u00103J\u000f\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020)2\u0006\u0010K\u001a\u00020)¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00112\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u001f\u0010V\u001a\u00020\u00112\u0006\u0010S\u001a\u00020R2\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u0011\u0010X\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bX\u0010YJ'\u0010]\u001a\u00020\u00112\u0006\u0010?\u001a\u00020>2\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020[H\u0000¢\u0006\u0004\b]\u0010^J!\u0010`\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020_2\b\u0010G\u001a\u0004\u0018\u00010[H\u0000¢\u0006\u0004\b`\u0010aJ\u000f\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bf\u0010gR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bP\u0010h\u001a\u0004\bi\u0010jR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010mR\u0018\u0010o\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010mR\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010yR#\u0010\u0080\u0001\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010{R'\u0010\u0086\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010\u001cR\u0019\u0010\u0088\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0082\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0082\u0001R\u0018\u0010\u008b\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010\u0082\u0001R*\u0010\u0090\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020_0\u008d\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u008e\u0001\u001a\u0006\b\u0087\u0001\u0010\u008f\u0001R)\u0010\u0096\u0001\u001a\u00030\u0091\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bX\u0010\u0092\u0001\u001a\u0006\b\u0089\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010\u0098\u0001\u001a\u00020)8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010}¨\u0006\u0099\u0001"}, d2 = {"Lvb/f;", "Lyb/e$c;", "Lqb/j;", "Lvb/g;", "connectionPool", "Lqb/F;", "route", "<init>", "(Lvb/g;Lqb/F;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "Lqb/e;", "call", "Lqb/r;", "eventListener", "Lza/G;", "k", "(IIILqb/e;Lqb/r;)V", "i", "(IILqb/e;Lqb/r;)V", "Lvb/b;", "connectionSpecSelector", "pingIntervalMillis", "n", "(Lvb/b;ILqb/e;Lqb/r;)V", "F", "(I)V", "j", "(Lvb/b;)V", "Lqb/B;", "tunnelRequest", "Lqb/v;", "url", "l", "(IILqb/B;Lqb/v;)Lqb/B;", "m", "()Lqb/B;", "", "candidates", "", "B", "(Ljava/util/List;)Z", "G", "(Lqb/v;)Z", "Lqb/t;", "handshake", "f", "(Lqb/v;Lqb/t;)Z", "z", "()V", "y", "t", "connectionRetryEnabled", "g", "(IIIIZLqb/e;Lqb/r;)V", "Lqb/a;", "address", "routes", "u", "(Lqb/a;Ljava/util/List;)Z", "Lqb/z;", "client", "Lwb/g;", "chain", "Lwb/d;", "x", "(Lqb/z;Lwb/g;)Lwb/d;", "A", "()Lqb/F;", "e", "Ljava/net/Socket;", "E", "()Ljava/net/Socket;", "doExtensiveChecks", "v", "(Z)Z", "Lyb/h;", "stream", "c", "(Lyb/h;)V", "Lyb/e;", "connection", "Lyb/l;", "settings", "b", "(Lyb/e;Lyb/l;)V", "s", "()Lqb/t;", "failedRoute", "Ljava/io/IOException;", "failure", "h", "(Lqb/z;Lqb/F;Ljava/io/IOException;)V", "Lvb/e;", "H", "(Lvb/e;Ljava/io/IOException;)V", "Lqb/A;", "a", "()Lqb/A;", "", "toString", "()Ljava/lang/String;", "Lvb/g;", "getConnectionPool", "()Lvb/g;", "d", "Lqb/F;", "Ljava/net/Socket;", "rawSocket", "socket", "Lqb/t;", "Lqb/A;", "protocol", "Lyb/e;", "http2Connection", "LEb/f;", "LEb/f;", "source", "LEb/e;", "LEb/e;", "sink", "Z", "q", "()Z", "D", "(Z)V", "noNewExchanges", "noCoalescedConnections", "I", "r", "()I", "setRouteFailureCount$okhttp", "routeFailureCount", "o", "successCount", "p", "refusedStreamCount", "allocationLimit", "", "Ljava/lang/ref/Reference;", "Ljava/util/List;", "()Ljava/util/List;", "calls", "", "J", "()J", "C", "(J)V", "idleAtNs", "w", "isMultiplexed", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f extends e.c implements j {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final F route;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Socket rawSocket;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Socket socket;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private t handshake;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private A protocol;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private e http2Connection;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Eb.f source;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Eb.e sink;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean noNewExchanges;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean noCoalescedConnections;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int routeFailureCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int successCount;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int refusedStreamCount;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int allocationLimit;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List<Reference<e>> calls;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private long idleAtNs;

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/Certificate;", "a", "()Ljava/util/List;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends AbstractC1348v implements a<List<? extends Certificate>> {
        final /* synthetic */ C1571g a;
        final /* synthetic */ t b;
        final /* synthetic */ C1565a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C1571g c1571g, t tVar, C1565a c1565a) {
            super(0);
            this.a = c1571g;
            this.b = tVar;
            this.c = c1565a;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> invoke() {
            Cb.c cVarD = this.a.getCertificateChainCleaner();
            C1346t.c(cVarD);
            return cVarD.a(this.b.d(), this.c.getUrl().getHost());
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/X509Certificate;", "a", "()Ljava/util/List;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends AbstractC1348v implements a<List<? extends X509Certificate>> {
        d() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> invoke() {
            t tVar = f.this.handshake;
            C1346t.c(tVar);
            List<Certificate> listD = tVar.d();
            ArrayList arrayList = new ArrayList(C1321q.v(listD, 10));
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add((X509Certificate) ((Certificate) it.next()));
            }
            return arrayList;
        }
    }

    public f(g connectionPool, F route) {
        C1346t.f(connectionPool, "connectionPool");
        C1346t.f(route, "route");
        this.connectionPool = connectionPool;
        this.route = route;
        this.allocationLimit = 1;
        this.calls = new ArrayList();
        this.idleAtNs = Long.MAX_VALUE;
    }

    private final boolean B(List<F> candidates) {
        if (candidates != null && candidates.isEmpty()) {
            return false;
        }
        for (F f : candidates) {
            Proxy.Type type = f.getProxy().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.route.getProxy().type() == type2 && C1346t.a(this.route.getSocketAddress(), f.getSocketAddress())) {
                return true;
            }
        }
        return false;
    }

    private final void F(int pingIntervalMillis) throws IOException {
        Socket socket = this.socket;
        C1346t.c(socket);
        Eb.f fVar = this.source;
        C1346t.c(fVar);
        Eb.e eVar = this.sink;
        C1346t.c(eVar);
        socket.setSoTimeout(0);
        e eVarA = new e.a(true, p062ub.e.i).s(socket, this.route.getAddress().getUrl().getHost(), fVar, eVar).k(this).l(pingIntervalMillis).a();
        this.http2Connection = eVarA;
        this.allocationLimit = e.INSTANCE.a().d();
        e.s1(eVarA, false, null, 3, null);
    }

    private final boolean G(v url) {
        t tVar;
        if (p053rb.d.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        v url2 = this.route.getAddress().getUrl();
        if (url.getPort() != url2.getPort()) {
            return false;
        }
        if (C1346t.a(url.getHost(), url2.getHost())) {
            return true;
        }
        if (!this.noCoalescedConnections && (tVar = this.handshake) != null) {
            C1346t.c(tVar);
            if (f(url, tVar)) {
                return true;
            }
        }
        return false;
    }

    private final boolean f(v url, t handshake) {
        List<Certificate> listD = handshake.d();
        return !listD.isEmpty() && Cb.d.a.e(url.getHost(), (X509Certificate) listD.get(0));
    }

    private final void i(int connectTimeout, int readTimeout, InterfaceC1569e call, r eventListener) throws IOException {
        Socket socketCreateSocket;
        Proxy proxy = this.route.getProxy();
        C1565a address = this.route.getAddress();
        Proxy.Type type = proxy.type();
        int i = type == null ? -1 : b.a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = address.getSocketFactory().createSocket();
            C1346t.c(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.rawSocket = socketCreateSocket;
        eventListener.i(call, this.route.getSocketAddress(), proxy);
        socketCreateSocket.setSoTimeout(readTimeout);
        try {
            h.INSTANCE.g().f(socketCreateSocket, this.route.getSocketAddress(), connectTimeout);
            try {
                this.source = n.b(n.g(socketCreateSocket));
                this.sink = n.a(n.d(socketCreateSocket));
            } catch (NullPointerException e) {
                if (C1346t.a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException(C1346t.n("Failed to connect to ", this.route.getSocketAddress()));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void j(p065vb.b connectionSpecSelector) throws Throwable {
        C1565a address = this.route.getAddress();
        SSLSocketFactory sslSocketFactory = address.getSslSocketFactory();
        SSLSocket sSLSocket = null;
        try {
            C1346t.c(sslSocketFactory);
            Socket socketCreateSocket = sslSocketFactory.createSocket(this.rawSocket, address.getUrl().getHost(), address.getUrl().getPort(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                l lVarA = connectionSpecSelector.a(sSLSocket2);
                if (lVarA.getSupportsTlsExtensions()) {
                    h.INSTANCE.g().e(sSLSocket2, address.getUrl().getHost(), address.f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                t.Companion companion = t.INSTANCE;
                C1346t.e(sslSocketSession, "sslSocketSession");
                t tVarA = companion.a(sslSocketSession);
                HostnameVerifier hostnameVerifier = address.getHostnameVerifier();
                C1346t.c(hostnameVerifier);
                if (hostnameVerifier.verify(address.getUrl().getHost(), sslSocketSession)) {
                    C1571g certificatePinner = address.getCertificatePinner();
                    C1346t.c(certificatePinner);
                    this.handshake = new t(tVarA.getTlsVersion(), tVarA.getCipherSuite(), tVarA.c(), new c(certificatePinner, tVarA, address));
                    certificatePinner.b(address.getUrl().getHost(), new d());
                    String strG = lVarA.getSupportsTlsExtensions() ? h.INSTANCE.g().g(sSLSocket2) : null;
                    this.socket = sSLSocket2;
                    this.source = n.b(n.g(sSLSocket2));
                    this.sink = n.a(n.d(sSLSocket2));
                    this.protocol = strG != null ? A.INSTANCE.a(strG) : A.HTTP_1_1;
                    h.INSTANCE.g().b(sSLSocket2);
                    return;
                }
                List<Certificate> listD = tVarA.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + address.getUrl().getHost() + " not verified (no certificates)");
                }
                X509Certificate x509Certificate = (X509Certificate) listD.get(0);
                throw new SSLPeerUnverifiedException(s.l("\n              |Hostname " + address.getUrl().getHost() + " not verified:\n              |    certificate: " + C1571g.INSTANCE.a(x509Certificate) + "\n              |    DN: " + ((Object) x509Certificate.getSubjectDN().getName()) + "\n              |    subjectAltNames: " + Cb.d.a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    h.INSTANCE.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    p053rb.d.n(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void k(int connectTimeout, int readTimeout, int writeTimeout, InterfaceC1569e call, r eventListener) throws IOException {
        B bM = m();
        v url = bM.getUrl();
        int i = 0;
        while (i < 21) {
            i++;
            i(connectTimeout, readTimeout, call, eventListener);
            bM = l(readTimeout, writeTimeout, bM, url);
            if (bM == null) {
                return;
            }
            Socket socket = this.rawSocket;
            if (socket != null) {
                p053rb.d.n(socket);
            }
            this.rawSocket = null;
            this.sink = null;
            this.source = null;
            eventListener.g(call, this.route.getSocketAddress(), this.route.getProxy(), null);
        }
    }

    private final B l(int readTimeout, int writeTimeout, B tunnelRequest, v url) throws IOException {
        String str = "CONNECT " + p053rb.d.Q(url, true) + " HTTP/1.1";
        while (true) {
            Eb.f fVar = this.source;
            C1346t.c(fVar);
            Eb.e eVar = this.sink;
            C1346t.c(eVar);
            p073xb.b bVar = new p073xb.b(null, this, fVar, eVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            fVar.getTimeout().g(readTimeout, timeUnit);
            eVar.getTimeout().g(writeTimeout, timeUnit);
            bVar.A(tunnelRequest.getHeaders(), str);
            bVar.a();
            D.a aVarF = bVar.f(false);
            C1346t.c(aVarF);
            D dC = aVarF.s(tunnelRequest).c();
            bVar.z(dC);
            int code = dC.getCode();
            if (code == 200) {
                if (fVar.getBufferField().r0() && eVar.getBufferField().r0()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (code != 407) {
                throw new IOException(C1346t.n("Unexpected response code for CONNECT: ", Integer.valueOf(dC.getCode())));
            }
            B bA = this.route.getAddress().getProxyAuthenticator().a(this.route, dC);
            if (bA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (s.z("close", D.P(dC, "Connection", null, 2, null), true)) {
                return bA;
            }
            tunnelRequest = bA;
        }
    }

    private final B m() throws IOException {
        B b2 = new B.a().p(this.route.getAddress().getUrl()).g("CONNECT", null).e("Host", p053rb.d.Q(this.route.getAddress().getUrl(), true)).e("Proxy-Connection", "Keep-Alive").e("User-Agent", "okhttp/4.10.0").b();
        B bA = this.route.getAddress().getProxyAuthenticator().a(this.route, new D.a().s(b2).q(A.HTTP_1_1).g(407).n("Preemptive Authenticate").b(p053rb.d.c).t(-1L).r(-1L).k("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return bA == null ? b2 : bA;
    }

    private final void n(p065vb.b connectionSpecSelector, int pingIntervalMillis, InterfaceC1569e call, r eventListener) throws Throwable {
        if (this.route.getAddress().getSslSocketFactory() != null) {
            eventListener.B(call);
            j(connectionSpecSelector);
            eventListener.A(call, this.handshake);
            if (this.protocol == A.HTTP_2) {
                F(pingIntervalMillis);
                return;
            }
            return;
        }
        List<A> listF = this.route.getAddress().f();
        A a = A.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(a)) {
            this.socket = this.rawSocket;
            this.protocol = A.HTTP_1_1;
        } else {
            this.socket = this.rawSocket;
            this.protocol = a;
            F(pingIntervalMillis);
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public F getRoute() {
        return this.route;
    }

    public final void C(long j) {
        this.idleAtNs = j;
    }

    public final void D(boolean z) {
        this.noNewExchanges = z;
    }

    public Socket E() {
        Socket socket = this.socket;
        C1346t.c(socket);
        return socket;
    }

    public final synchronized void H(e call, IOException e) {
        try {
            C1346t.f(call, "call");
            if (e instanceof StreamResetException) {
                if (((StreamResetException) e).errorCode == p076yb.a.REFUSED_STREAM) {
                    int i = this.refusedStreamCount + 1;
                    this.refusedStreamCount = i;
                    if (i > 1) {
                        this.noNewExchanges = true;
                        this.routeFailureCount++;
                    }
                } else if (((StreamResetException) e).errorCode != p076yb.a.CANCEL || !call.getCanceled()) {
                    this.noNewExchanges = true;
                    this.routeFailureCount++;
                }
            } else if (!w() || (e instanceof ConnectionShutdownException)) {
                this.noNewExchanges = true;
                if (this.successCount == 0) {
                    if (e != null) {
                        h(call.getClient(), this.route, e);
                    }
                    this.routeFailureCount++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p050qb.j
    public A a() {
        A a = this.protocol;
        C1346t.c(a);
        return a;
    }

    @Override // yb.e.c
    public synchronized void b(e connection, p076yb.l settings) {
        C1346t.f(connection, "connection");
        C1346t.f(settings, "settings");
        this.allocationLimit = settings.d();
    }

    @Override // yb.e.c
    public void c(p076yb.h stream) throws IOException {
        C1346t.f(stream, "stream");
        stream.d(p076yb.a.REFUSED_STREAM, null);
    }

    public final void e() {
        Socket socket = this.rawSocket;
        if (socket == null) {
            return;
        }
        p053rb.d.n(socket);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:63:0x013b A[LOOP:0: B:71:0x0092->B:63:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0141 A[SYNTHETIC] */
    public final void g(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled, InterfaceC1569e call, r eventListener) throws Throwable {
        IOException iOException;
        Socket socket;
        Socket socket2;
        InterfaceC1569e call2 = call;
        r eventListener2 = eventListener;
        C1346t.f(call2, "call");
        C1346t.f(eventListener2, "eventListener");
        if (this.protocol != null) {
            throw new IllegalStateException("already connected");
        }
        List<l> listB = this.route.getAddress().b();
        p065vb.b bVar = new p065vb.b(listB);
        if (this.route.getAddress().getSslSocketFactory() == null) {
            if (!listB.contains(l.k)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String host = this.route.getAddress().getUrl().getHost();
            if (!h.INSTANCE.g().i(host)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + host + " not permitted by network security policy"));
            }
        } else if (this.route.getAddress().f().contains(A.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.route.c()) {
                    r rVar = eventListener2;
                    InterfaceC1569e interfaceC1569e = call2;
                    try {
                        k(connectTimeout, readTimeout, writeTimeout, interfaceC1569e, rVar);
                        call2 = interfaceC1569e;
                        eventListener2 = rVar;
                        try {
                            if (this.rawSocket != null) {
                                break;
                            } else {
                                break;
                            }
                        } catch (IOException e) {
                            e = e;
                            iOException = e;
                            socket = this.socket;
                            if (socket != null) {
                                p053rb.d.n(socket);
                            }
                            socket2 = this.rawSocket;
                            if (socket2 != null) {
                                p053rb.d.n(socket2);
                            }
                            this.socket = null;
                            this.rawSocket = null;
                            this.source = null;
                            this.sink = null;
                            this.handshake = null;
                            this.protocol = null;
                            this.http2Connection = null;
                            this.allocationLimit = 1;
                            eventListener2.h(call2, this.route.getSocketAddress(), this.route.getProxy(), null, iOException);
                            if (routeException == null) {
                                routeException = new RouteException(iOException);
                            } else {
                                routeException.a(iOException);
                            }
                            if (connectionRetryEnabled) {
                                throw routeException;
                            }
                            if (bVar.b(iOException)) {
                                throw routeException;
                            }
                            call2 = call;
                            eventListener2 = eventListener;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        call2 = interfaceC1569e;
                        eventListener2 = rVar;
                    }
                } else {
                    i(connectTimeout, readTimeout, call2, eventListener2);
                }
                try {
                    n(bVar, pingIntervalMillis, call2, eventListener2);
                    eventListener2.g(call2, this.route.getSocketAddress(), this.route.getProxy(), this.protocol);
                    break;
                } catch (IOException e3) {
                    e = e3;
                    iOException = e;
                    socket = this.socket;
                    if (socket != null) {
                        p053rb.d.n(socket);
                    }
                    socket2 = this.rawSocket;
                    if (socket2 != null) {
                        p053rb.d.n(socket2);
                    }
                    this.socket = null;
                    this.rawSocket = null;
                    this.source = null;
                    this.sink = null;
                    this.handshake = null;
                    this.protocol = null;
                    this.http2Connection = null;
                    this.allocationLimit = 1;
                    eventListener2.h(call2, this.route.getSocketAddress(), this.route.getProxy(), null, iOException);
                    if (routeException == null) {
                        routeException = new RouteException(iOException);
                    } else {
                        routeException.a(iOException);
                    }
                    if (connectionRetryEnabled) {
                        throw routeException;
                    }
                    if (bVar.b(iOException)) {
                        throw routeException;
                    }
                    call2 = call;
                    eventListener2 = eventListener;
                }
            } catch (IOException e4) {
                e = e4;
            }
            call2 = call;
            eventListener2 = eventListener;
        }
        if (this.route.c() && this.rawSocket == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.idleAtNs = System.nanoTime();
    }

    public final void h(z client, F failedRoute, IOException failure) {
        C1346t.f(client, "client");
        C1346t.f(failedRoute, "failedRoute");
        C1346t.f(failure, "failure");
        if (failedRoute.getProxy().type() != Proxy.Type.DIRECT) {
            C1565a address = failedRoute.getAddress();
            address.getProxySelector().connectFailed(address.getUrl().s(), failedRoute.getProxy().address(), failure);
        }
        client.getRouteDatabase().b(failedRoute);
    }

    public final List<Reference<e>> o() {
        return this.calls;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getIdleAtNs() {
        return this.idleAtNs;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getRouteFailureCount() {
        return this.routeFailureCount;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public t getHandshake() {
        return this.handshake;
    }

    public final synchronized void t() {
        this.successCount++;
    }

    public String toString() {
        i cipherSuite;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.route.getAddress().getUrl().getHost());
        sb2.append(':');
        sb2.append(this.route.getAddress().getUrl().getPort());
        sb2.append(", proxy=");
        sb2.append(this.route.getProxy());
        sb2.append(" hostAddress=");
        sb2.append(this.route.getSocketAddress());
        sb2.append(" cipherSuite=");
        t tVar = this.handshake;
        Object obj = "none";
        if (tVar != null && (cipherSuite = tVar.getCipherSuite()) != null) {
            obj = cipherSuite;
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.protocol);
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean u(C1565a address, List<F> routes) {
        C1346t.f(address, "address");
        if (p053rb.d.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        if (this.calls.size() >= this.allocationLimit || this.noNewExchanges || !this.route.getAddress().d(address)) {
            return false;
        }
        if (C1346t.a(address.getUrl().getHost(), getRoute().getAddress().getUrl().getHost())) {
            return true;
        }
        if (this.http2Connection == null || routes == null || !B(routes) || address.getHostnameVerifier() != Cb.d.a || !G(address.getUrl())) {
            return false;
        }
        try {
            C1571g certificatePinner = address.getCertificatePinner();
            C1346t.c(certificatePinner);
            String host = address.getUrl().getHost();
            t handshake = getHandshake();
            C1346t.c(handshake);
            certificatePinner.a(host, handshake.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final boolean v(boolean doExtensiveChecks) {
        long idleAtNs;
        if (p053rb.d.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.rawSocket;
        C1346t.c(socket);
        Socket socket2 = this.socket;
        C1346t.c(socket2);
        Eb.f fVar = this.source;
        C1346t.c(fVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        e eVar = this.http2Connection;
        if (eVar != null) {
            return eVar.d1(jNanoTime);
        }
        synchronized (this) {
            idleAtNs = jNanoTime - getIdleAtNs();
        }
        if (idleAtNs < 10000000000L || !doExtensiveChecks) {
            return true;
        }
        return p053rb.d.F(socket2, fVar);
    }

    public final boolean w() {
        return this.http2Connection != null;
    }

    public final p069wb.d x(z client, g chain) throws SocketException {
        C1346t.f(client, "client");
        C1346t.f(chain, "chain");
        Socket socket = this.socket;
        C1346t.c(socket);
        Eb.f fVar = this.source;
        C1346t.c(fVar);
        Eb.e eVar = this.sink;
        C1346t.c(eVar);
        e eVar2 = this.http2Connection;
        if (eVar2 != null) {
            return new p076yb.f(client, this, chain, eVar2);
        }
        socket.setSoTimeout(chain.k());
        Eb.B bTimeout = fVar.getTimeout();
        long jH = chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bTimeout.g(jH, timeUnit);
        eVar.getTimeout().g(chain.getWriteTimeoutMillis(), timeUnit);
        return new p073xb.b(client, this, fVar, eVar);
    }

    public final synchronized void y() {
        this.noCoalescedConnections = true;
    }

    public final synchronized void z() {
        this.noNewExchanges = true;
    }
}
