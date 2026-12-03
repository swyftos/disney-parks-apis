package G8;

import D8.C;
import D8.LocationState;
import Ka.l;
import Tb.h;
import android.content.Context;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.utils.T;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.q;
import p070x8.C1722e;
import p070x8.C1830s1;
import p070x8.R2;
import p079za.G;

/* JADX INFO: compiled from: RequestWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\b\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\u00168\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010\u0019\u0012\u0004\b+\u0010\b\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR\"\u00102\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010.\u001a\u0004\b!\u0010/\"\u0004\b0\u00101R\"\u00108\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u00104\u001a\u0004\b\u0018\u00105\"\u0004\b6\u00107R\u0016\u0010;\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010:¨\u0006<"}, d2 = {"LG8/f;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lza/G;", "i", "()V", "l", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lx8/R2;", "b", "Lx8/R2;", "g", "()Lx8/R2;", "setNewsActionCreator", "(Lx8/R2;)V", "newsActionCreator", "Lw8/q;", "LD8/C;", "c", "Lw8/q;", "h", "()Lw8/q;", "setNewsDispatcher", "(Lw8/q;)V", "getNewsDispatcher$annotations", "newsDispatcher", "Lx8/s1;", "d", "Lx8/s1;", "e", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "LD8/u;", "f", "setLocationDispatcher", "getLocationDispatcher$annotations", "locationDispatcher", "Lw8/d;", "Lw8/d;", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/e;", "Lx8/e;", "()Lx8/e;", "setBaseActionCreator", "(Lx8/e;)V", "baseActionCreator", "LTb/h;", "LTb/h;", "subscription", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public R2 newsActionCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public q<C> newsDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public C1722e baseActionCreator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private h subscription;

    public f(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        y7.a.a.a(context).h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(f fVar, Long l) {
        v7.f.a.i1(new Date().getTime());
        q.g(fVar.h(), new Ka.a[]{fVar.g().d()}, null, null, 6, null);
        q.g(fVar.f(), new Ka.a[]{fVar.e().g()}, null, null, 6, null);
        p066w8.d.c(fVar.d(), new ActionCreate[]{fVar.c().q(fVar.context)}, null, null, 6, null);
        p066w8.d.c(fVar.d(), new ActionCreate[]{fVar.c().w()}, null, null, 6, null);
        p066w8.d.c(fVar.d(), new ActionCreate[]{fVar.c().r()}, null, null, 6, null);
        p066w8.d.c(fVar.d(), new ActionCreate[]{fVar.c().p()}, null, null, 6, null);
        p066w8.d.c(fVar.d(), new ActionCreate[]{fVar.c().o()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final C1722e c() {
        C1722e c1722e = this.baseActionCreator;
        if (c1722e != null) {
            return c1722e;
        }
        C1346t.w("baseActionCreator");
        return null;
    }

    public final p066w8.d d() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1830s1 e() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final q<LocationState> f() {
        q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    public final R2 g() {
        R2 r2 = this.newsActionCreator;
        if (r2 != null) {
            return r2;
        }
        C1346t.w("newsActionCreator");
        return null;
    }

    public final q<C> h() {
        q<C> qVar = this.newsDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("newsDispatcher");
        return null;
    }

    public final void i() {
        long jA = T.a.a(v7.f.a.N(), 180000L);
        h hVar = this.subscription;
        if (hVar != null) {
            if (hVar == null) {
                C1346t.w("subscription");
                hVar = null;
            }
            if (!hVar.b()) {
                return;
            }
        }
        Tb.c<Long> cVarO = Tb.c.l(jA, 180000L, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final l lVar = new l() { // from class: G8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return f.j(this.a, (Long) obj);
            }
        };
        this.subscription = cVarO.v(new Xb.b() { // from class: G8.e
            @Override // Xb.b
            public final void a(Object obj) {
                f.k(lVar, obj);
            }
        });
    }

    public final void l() {
        h hVar = this.subscription;
        if (hVar != null) {
            h hVar2 = null;
            if (hVar == null) {
                C1346t.w("subscription");
                hVar = null;
            }
            if (hVar.b()) {
                return;
            }
            h hVar3 = this.subscription;
            if (hVar3 == null) {
                C1346t.w("subscription");
            } else {
                hVar2 = hVar3;
            }
            hVar2.d();
        }
    }
}
