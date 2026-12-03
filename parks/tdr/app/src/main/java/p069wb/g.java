package p069wb;

import java.io.IOException;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.D;
import p050qb.InterfaceC1569e;
import p050qb.j;
import p050qb.w;
import p065vb.c;
import p065vb.e;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0003\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0003\u0010\u001aJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b)\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b*\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b+\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010\u0018R\u0016\u0010-\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010#¨\u0006."}, d2 = {"Lwb/g;", "Lqb/w$a;", "Lvb/e;", "call", "", "Lqb/w;", "interceptors", "", "index", "Lvb/c;", "exchange", "Lqb/B;", "request", "connectTimeoutMillis", "readTimeoutMillis", "writeTimeoutMillis", "<init>", "(Lvb/e;Ljava/util/List;ILvb/c;Lqb/B;III)V", "c", "(ILvb/c;Lqb/B;III)Lwb/g;", "Lqb/j;", "a", "()Lqb/j;", "k", "()I", "Lqb/e;", "()Lqb/e;", "()Lqb/B;", "Lqb/D;", "b", "(Lqb/B;)Lqb/D;", "Lvb/e;", "e", "()Lvb/e;", "Ljava/util/List;", "I", "d", "Lvb/c;", "g", "()Lvb/c;", "Lqb/B;", "i", "f", "h", "j", "calls", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g implements w.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e call;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<w> interceptors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final c exchange;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final B request;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int connectTimeoutMillis;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int readTimeoutMillis;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int writeTimeoutMillis;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int calls;

    /* JADX WARN: Multi-variable type inference failed */
    public g(e call, List<? extends w> interceptors, int i, c cVar, B request, int i2, int i3, int i4) {
        C1346t.f(call, "call");
        C1346t.f(interceptors, "interceptors");
        C1346t.f(request, "request");
        this.call = call;
        this.interceptors = interceptors;
        this.index = i;
        this.exchange = cVar;
        this.request = request;
        this.connectTimeoutMillis = i2;
        this.readTimeoutMillis = i3;
        this.writeTimeoutMillis = i4;
    }

    public static /* synthetic */ g d(g gVar, int i, c cVar, B b, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = gVar.index;
        }
        if ((i5 & 2) != 0) {
            cVar = gVar.exchange;
        }
        if ((i5 & 4) != 0) {
            b = gVar.request;
        }
        if ((i5 & 8) != 0) {
            i2 = gVar.connectTimeoutMillis;
        }
        if ((i5 & 16) != 0) {
            i3 = gVar.readTimeoutMillis;
        }
        if ((i5 & 32) != 0) {
            i4 = gVar.writeTimeoutMillis;
        }
        int i6 = i3;
        int i7 = i4;
        return gVar.c(i, cVar, b, i2, i6, i7);
    }

    @Override // qb.w.a
    public j a() {
        c cVar = this.exchange;
        if (cVar == null) {
            return null;
        }
        return cVar.getConnection();
    }

    @Override // qb.w.a
    public D b(B request) throws IOException {
        C1346t.f(request, "request");
        if (this.index >= this.interceptors.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.calls++;
        c cVar = this.exchange;
        if (cVar != null) {
            if (!cVar.getFinder().g(request.getUrl())) {
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must retain the same host and port").toString());
            }
            if (this.calls != 1) {
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarD = d(this, this.index + 1, null, request, 0, 0, 0, 58, null);
        w wVar = this.interceptors.get(this.index);
        D dA = wVar.a(gVarD);
        if (dA == null) {
            throw new NullPointerException("interceptor " + wVar + " returned null");
        }
        if (this.exchange != null && this.index + 1 < this.interceptors.size() && gVarD.calls != 1) {
            throw new IllegalStateException(("network interceptor " + wVar + " must call proceed() exactly once").toString());
        }
        if (dA.getBody() != null) {
            return dA;
        }
        throw new IllegalStateException(("interceptor " + wVar + " returned a response with no body").toString());
    }

    public final g c(int index, c exchange, B request, int connectTimeoutMillis, int readTimeoutMillis, int writeTimeoutMillis) {
        C1346t.f(request, "request");
        return new g(this.call, this.interceptors, index, exchange, request, connectTimeoutMillis, readTimeoutMillis, writeTimeoutMillis);
    }

    @Override // qb.w.a
    public InterfaceC1569e call() {
        return this.call;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final e getCall() {
        return this.call;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final c getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final B getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    public int k() {
        return this.readTimeoutMillis;
    }

    @Override // qb.w.a
    public B request() {
        return this.request;
    }
}
