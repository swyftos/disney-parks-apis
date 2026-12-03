package p059tb;

import Ua.s;
import java.io.IOException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p050qb.A;
import p050qb.B;
import p050qb.C1567c;
import p050qb.D;
import p050qb.E;
import p050qb.InterfaceC1569e;
import p050qb.r;
import p050qb.u;
import p050qb.w;
import p053rb.d;
import p065vb.e;

/* JADX INFO: compiled from: CacheInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ltb/a;", "Lqb/w;", "Lqb/c;", "cache", "<init>", "(Lqb/c;)V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: tb.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CacheInterceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Ltb/a$a;", "", "<init>", "()V", "Lqb/D;", "response", "f", "(Lqb/D;)Lqb/D;", "Lqb/u;", "cachedHeaders", "networkHeaders", "c", "(Lqb/u;Lqb/u;)Lqb/u;", "", "fieldName", "", "e", "(Ljava/lang/String;)Z", "d", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final u c(u cachedHeaders, u networkHeaders) {
            u.a aVar = new u.a();
            int size = cachedHeaders.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                String strD = cachedHeaders.d(i2);
                String strI = cachedHeaders.i(i2);
                if ((!s.z("Warning", strD, true) || !s.N(strI, "1", false, 2, null)) && (d(strD) || !e(strD) || networkHeaders.a(strD) == null)) {
                    aVar.d(strD, strI);
                }
                i2 = i3;
            }
            int size2 = networkHeaders.size();
            while (i < size2) {
                int i4 = i + 1;
                String strD2 = networkHeaders.d(i);
                if (!d(strD2) && e(strD2)) {
                    aVar.d(strD2, networkHeaders.i(i));
                }
                i = i4;
            }
            return aVar.e();
        }

        private final boolean d(String fieldName) {
            return s.z("Content-Length", fieldName, true) || s.z("Content-Encoding", fieldName, true) || s.z("Content-Type", fieldName, true);
        }

        private final boolean e(String fieldName) {
            return (s.z("Connection", fieldName, true) || s.z("Keep-Alive", fieldName, true) || s.z("Proxy-Authenticate", fieldName, true) || s.z("Proxy-Authorization", fieldName, true) || s.z("TE", fieldName, true) || s.z("Trailers", fieldName, true) || s.z("Transfer-Encoding", fieldName, true) || s.z("Upgrade", fieldName, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final D f(D response) {
            return (response == null ? null : response.getBody()) != null ? response.U().b(null).c() : response;
        }

        private Companion() {
        }
    }

    public a(C1567c c1567c) {
    }

    @Override // p050qb.w
    public D a(w.a chain) throws IOException {
        C1346t.f(chain, "chain");
        InterfaceC1569e interfaceC1569eCall = chain.call();
        b bVarB = new b.C0188b(System.currentTimeMillis(), chain.request(), null).b();
        B b = bVarB.getNetworkRequest();
        D dA = bVarB.getCacheResponse();
        e eVar = interfaceC1569eCall instanceof e ? (e) interfaceC1569eCall : null;
        r eventListener = eVar == null ? null : eVar.getEventListener();
        if (eventListener == null) {
            eventListener = r.b;
        }
        if (b == null && dA == null) {
            D dC = new D.a().s(chain.request()).q(A.HTTP_1_1).g(504).n("Unsatisfiable Request (only-if-cached)").b(d.c).t(-1L).r(System.currentTimeMillis()).c();
            eventListener.z(interfaceC1569eCall, dC);
            return dC;
        }
        if (b == null) {
            C1346t.c(dA);
            D dC2 = dA.U().d(INSTANCE.f(dA)).c();
            eventListener.b(interfaceC1569eCall, dC2);
            return dC2;
        }
        if (dA != null) {
            eventListener.a(interfaceC1569eCall, dA);
        }
        D dB = chain.b(b);
        if (dA != null) {
            if (dB != null && dB.getCode() == 304) {
                D.a aVarU = dA.U();
                Companion companion = INSTANCE;
                aVarU.l(companion.c(dA.getHeaders(), dB.getHeaders())).t(dB.getSentRequestAtMillis()).r(dB.getReceivedResponseAtMillis()).d(companion.f(dA)).o(companion.f(dB)).c();
                E body = dB.getBody();
                C1346t.c(body);
                body.close();
                C1346t.c(null);
                throw null;
            }
            E body2 = dA.getBody();
            if (body2 != null) {
                d.m(body2);
            }
        }
        C1346t.c(dB);
        D.a aVarU2 = dB.U();
        Companion companion2 = INSTANCE;
        return aVarU2.d(companion2.f(dA)).o(companion2.f(dB)).c();
    }
}
