package p065vb;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.C1565a;
import p050qb.F;
import p050qb.r;
import p050qb.v;
import p050qb.z;
import p069wb.g;
import p076yb.a;
import p079za.G;

/* JADX INFO: compiled from: ExchangeFinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010(J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00107R\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00109R\u0016\u0010=\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lvb/d;", "", "Lvb/g;", "connectionPool", "Lqb/a;", "address", "Lvb/e;", "call", "Lqb/r;", "eventListener", "<init>", "(Lvb/g;Lqb/a;Lvb/e;Lqb/r;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "", "connectionRetryEnabled", "doExtensiveHealthChecks", "Lvb/f;", "c", "(IIIIZZ)Lvb/f;", "b", "(IIIIZ)Lvb/f;", "Lqb/F;", "f", "()Lqb/F;", "Lqb/z;", "client", "Lwb/g;", "chain", "Lwb/d;", "a", "(Lqb/z;Lwb/g;)Lwb/d;", "Ljava/io/IOException;", "e", "Lza/G;", "h", "(Ljava/io/IOException;)V", "()Z", "Lqb/v;", "url", "g", "(Lqb/v;)Z", "Lvb/g;", "Lqb/a;", "d", "()Lqb/a;", "Lvb/e;", "Lqb/r;", "Lvb/i$b;", "Lvb/i$b;", "routeSelection", "Lvb/i;", "Lvb/i;", "routeSelector", "I", "refusedStreamCount", "connectionShutdownCount", "i", "otherFailureCount", "j", "Lqb/F;", "nextRouteToTry", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final C1565a address;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final e call;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private i.b routeSelection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private i routeSelector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int refusedStreamCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int connectionShutdownCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int otherFailureCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private F nextRouteToTry;

    public d(g connectionPool, C1565a address, e call, r eventListener) {
        C1346t.f(connectionPool, "connectionPool");
        C1346t.f(address, "address");
        C1346t.f(call, "call");
        C1346t.f(eventListener, "eventListener");
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final f b(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled) throws IOException {
        List<F> listA;
        f fVar;
        Socket socketZ;
        if (this.call.getCanceled()) {
            throw new IOException("Canceled");
        }
        f connection = this.call.getConnection();
        if (connection != null) {
            synchronized (connection) {
                try {
                    socketZ = (connection.getNoNewExchanges() || !g(connection.getRoute().getAddress().getUrl())) ? this.call.z() : null;
                    G g = G.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.call.getConnection() != null) {
                if (socketZ == null) {
                    return connection;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketZ != null) {
                p053rb.d.n(socketZ);
            }
            this.eventListener.k(this.call, connection);
        }
        this.refusedStreamCount = 0;
        this.connectionShutdownCount = 0;
        this.otherFailureCount = 0;
        if (this.connectionPool.a(this.address, this.call, null, false)) {
            f connection2 = this.call.getConnection();
            C1346t.c(connection2);
            this.eventListener.j(this.call, connection2);
            return connection2;
        }
        F fC = this.nextRouteToTry;
        try {
            if (fC == null) {
                i.b bVar = this.routeSelection;
                if (bVar != null) {
                    C1346t.c(bVar);
                    if (bVar.b()) {
                        i.b bVar2 = this.routeSelection;
                        C1346t.c(bVar2);
                        fC = bVar2.c();
                    }
                    fVar = new f(this.connectionPool, fC);
                    this.call.B(fVar);
                    fVar.g(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
                    this.call.B(null);
                    this.call.getClient().getRouteDatabase().a(fVar.getRoute());
                    if (this.connectionPool.a(this.address, this.call, listA, true)) {
                        f connection3 = this.call.getConnection();
                        C1346t.c(connection3);
                        this.nextRouteToTry = fC;
                        p053rb.d.n(fVar.E());
                        this.eventListener.j(this.call, connection3);
                        return connection3;
                    }
                    synchronized (fVar) {
                        this.connectionPool.e(fVar);
                        this.call.e(fVar);
                        G g2 = G.a;
                    }
                    this.eventListener.j(this.call, fVar);
                    return fVar;
                }
                i iVar = this.routeSelector;
                if (iVar == null) {
                    iVar = new i(this.address, this.call.getClient().getRouteDatabase(), this.call, this.eventListener);
                    this.routeSelector = iVar;
                }
                i.b bVarC = iVar.c();
                this.routeSelection = bVarC;
                listA = bVarC.a();
                if (this.call.getCanceled()) {
                    throw new IOException("Canceled");
                }
                if (this.connectionPool.a(this.address, this.call, listA, false)) {
                    f connection4 = this.call.getConnection();
                    C1346t.c(connection4);
                    this.eventListener.j(this.call, connection4);
                    return connection4;
                }
                fC = bVarC.c();
                fVar = new f(this.connectionPool, fC);
                this.call.B(fVar);
                fVar.g(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
                this.call.B(null);
                this.call.getClient().getRouteDatabase().a(fVar.getRoute());
                if (this.connectionPool.a(this.address, this.call, listA, true)) {
                    f connection5 = this.call.getConnection();
                    C1346t.c(connection5);
                    this.nextRouteToTry = fC;
                    p053rb.d.n(fVar.E());
                    this.eventListener.j(this.call, connection5);
                    return connection5;
                }
                synchronized (fVar) {
                    this.connectionPool.e(fVar);
                    this.call.e(fVar);
                    G g3 = G.a;
                    this.eventListener.j(this.call, fVar);
                    return fVar;
                }
            }
            C1346t.c(fC);
            this.nextRouteToTry = null;
            fVar.g(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
            this.call.B(null);
            this.call.getClient().getRouteDatabase().a(fVar.getRoute());
            if (this.connectionPool.a(this.address, this.call, listA, true)) {
                f connection6 = this.call.getConnection();
                C1346t.c(connection6);
                this.nextRouteToTry = fC;
                p053rb.d.n(fVar.E());
                this.eventListener.j(this.call, connection6);
                return connection6;
            }
            synchronized (fVar) {
                this.connectionPool.e(fVar);
                this.call.e(fVar);
                G g4 = G.a;
                this.eventListener.j(this.call, fVar);
                return fVar;
            }
        } catch (Throwable th2) {
            this.call.B(null);
            throw th2;
        }
        listA = null;
        fVar = new f(this.connectionPool, fC);
        this.call.B(fVar);
    }

    private final f c(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled, boolean doExtensiveHealthChecks) throws IOException {
        while (true) {
            f fVarB = b(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled);
            if (fVarB.v(doExtensiveHealthChecks)) {
                return fVarB;
            }
            fVarB.z();
            if (this.nextRouteToTry == null) {
                i.b bVar = this.routeSelection;
                if (bVar == null ? true : bVar.b()) {
                    continue;
                } else {
                    i iVar = this.routeSelector;
                    if (!(iVar != null ? iVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    private final F f() {
        f connection;
        if (this.refusedStreamCount > 1 || this.connectionShutdownCount > 1 || this.otherFailureCount > 0 || (connection = this.call.getConnection()) == null) {
            return null;
        }
        synchronized (connection) {
            if (connection.getRouteFailureCount() != 0) {
                return null;
            }
            if (p053rb.d.j(connection.getRoute().getAddress().getUrl(), getAddress().getUrl())) {
                return connection.getRoute();
            }
            return null;
        }
    }

    public final p069wb.d a(z client, g chain) {
        d dVar;
        C1346t.f(client, "client");
        C1346t.f(chain, "chain");
        try {
            dVar = this;
            try {
                return dVar.c(chain.getConnectTimeoutMillis(), chain.getReadTimeoutMillis(), chain.getWriteTimeoutMillis(), client.getPingIntervalMillis(), client.getRetryOnConnectionFailure(), !C1346t.a(chain.getRequest().getMethod(), "GET")).x(client, chain);
            } catch (IOException e) {
                e = e;
                IOException iOException = e;
                dVar.h(iOException);
                throw new RouteException(iOException);
            } catch (RouteException e2) {
                e = e2;
                RouteException routeException = e;
                dVar.h(routeException.getLastConnectException());
                throw routeException;
            }
        } catch (IOException e3) {
            e = e3;
            dVar = this;
        } catch (RouteException e4) {
            e = e4;
            dVar = this;
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C1565a getAddress() {
        return this.address;
    }

    public final boolean e() {
        i iVar;
        if (this.refusedStreamCount == 0 && this.connectionShutdownCount == 0 && this.otherFailureCount == 0) {
            return false;
        }
        if (this.nextRouteToTry != null) {
            return true;
        }
        F f = f();
        if (f != null) {
            this.nextRouteToTry = f;
            return true;
        }
        i.b bVar = this.routeSelection;
        if ((bVar != null && bVar.b()) || (iVar = this.routeSelector) == null) {
            return true;
        }
        return iVar.a();
    }

    public final boolean g(v url) {
        C1346t.f(url, "url");
        v url2 = this.address.getUrl();
        return url.getPort() == url2.getPort() && C1346t.a(url.getHost(), url2.getHost());
    }

    public final void h(IOException e) {
        C1346t.f(e, "e");
        this.nextRouteToTry = null;
        if ((e instanceof StreamResetException) && ((StreamResetException) e).errorCode == a.REFUSED_STREAM) {
            this.refusedStreamCount++;
        } else if (e instanceof ConnectionShutdownException) {
            this.connectionShutdownCount++;
        } else {
            this.otherFailureCount++;
        }
    }
}
