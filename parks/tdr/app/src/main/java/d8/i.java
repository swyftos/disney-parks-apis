package d8;

import io.realm.C1508f0;
import io.realm.EnumC1526i0;
import io.realm.M;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4;
import jp.tokyodisneyresort.portalapp.domain.data.InformationV4;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: NewsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ld8/i;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "newsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "g", "()Ljava/util/List;", "i", "", "id", "f", "(J)Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/InformationResponseV4;", "response", "Lza/G;", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/InformationResponseV4;)V", "n", "()V", "r", "l", "(J)V", "j", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "h", "()Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NewsService newsService;

    @p042o7.a
    public i(NewsService newsService) {
        t.f(newsService, "newsService");
        this.newsService = newsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(M m, long j, M m2) {
        NewsRealmObject newsRealmObject = (NewsRealmObject) m.x1(NewsRealmObject.class).s("id", Long.valueOf(j)).x();
        if (newsRealmObject != null) {
            newsRealmObject.ln(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m, long j, M m2) {
        NewsRealmObject newsRealmObject = (NewsRealmObject) m.x1(NewsRealmObject.class).s("id", Long.valueOf(j)).x();
        if (newsRealmObject != null) {
            newsRealmObject.mn(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m, M m2) {
        C1508f0 c1508f0W = m.x1(NewsRealmObject.class).q("shouldMarkAsRead", Boolean.TRUE).w();
        t.e(c1508f0W, "findAll(...)");
        Iterator<E> it = c1508f0W.iterator();
        while (it.hasNext()) {
            ((NewsRealmObject) it.next()).mn(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(M m, InformationResponseV4 informationResponseV4, M m2) {
        m.x1(InformationResponseV4.class).w().a();
        W<InformationV4> wZm = informationResponseV4.Zm();
        ArrayList arrayList = new ArrayList(q.v(wZm, 10));
        Iterator<InformationV4> it = wZm.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getId()));
        }
        C1508f0<NewsRealmObject> c1508f0W = m.x1(NewsRealmObject.class).w();
        t.e(c1508f0W, "findAll(...)");
        for (NewsRealmObject newsRealmObject : c1508f0W) {
            if (!arrayList.contains(Long.valueOf(newsRealmObject.getId()))) {
                newsRealmObject.Tm();
            }
        }
        for (InformationV4 informationV4 : informationResponseV4.Zm()) {
            NewsRealmObject newsRealmObject2 = (NewsRealmObject) m.x1(NewsRealmObject.class).s("id", Long.valueOf(informationV4.getId())).x();
            if (newsRealmObject2 == null) {
                NewsRealmObject newsRealmObject3 = (NewsRealmObject) m.h1(NewsRealmObject.class, Integer.valueOf((int) informationV4.getId()));
                newsRealmObject3.jn(informationV4.Zm());
                newsRealmObject3.qn(informationV4.getTitle());
                Date dateBn = informationV4.bn();
                if (dateBn == null) {
                    dateBn = new Date(0L);
                }
                newsRealmObject3.on(dateBn);
                newsRealmObject3.kn(informationV4.e9());
                newsRealmObject3.mn(true);
                newsRealmObject3.nn(false);
                newsRealmObject3.ln(false);
                newsRealmObject3.pn(informationV4.an());
            } else {
                newsRealmObject2.jn(informationV4.Zm());
                newsRealmObject2.qn(informationV4.getTitle());
                Date dateBn2 = informationV4.bn();
                if (dateBn2 == null) {
                    dateBn2 = new Date(0L);
                }
                newsRealmObject2.on(dateBn2);
                newsRealmObject2.kn(informationV4.e9());
            }
        }
        informationResponseV4.an(new W<>());
        m.r1(informationResponseV4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(M m, M m2) {
        C1508f0 c1508f0W = m.x1(NewsRealmObject.class).w();
        t.e(c1508f0W, "findAll(...)");
        Iterator<E> it = c1508f0W.iterator();
        while (it.hasNext()) {
            ((NewsRealmObject) it.next()).nn(true);
        }
    }

    public final NewsRealmObject f(long id) {
        NewsRealmObject newsRealmObject;
        M mC = z0.a.c();
        try {
            NewsRealmObject newsRealmObject2 = (NewsRealmObject) mC.x1(NewsRealmObject.class).s("id", Long.valueOf(id)).x();
            if (newsRealmObject2 == null || (newsRealmObject = (NewsRealmObject) mC.U0(newsRealmObject2)) == null) {
                throw new IllegalStateException();
            }
            Ia.b.a(mC, (Throwable) null);
            return newsRealmObject;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<NewsRealmObject> g() {
        M mC = z0.a.c();
        try {
            List<NewsRealmObject> listW0 = mC.W0(mC.x1(NewsRealmObject.class).O("category", EnumC1526i0.ASCENDING, "startAt", EnumC1526i0.DESCENDING).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final NewsService getNewsService() {
        return this.newsService;
    }

    public final List<NewsRealmObject> i() {
        M mC = z0.a.c();
        try {
            List<NewsRealmObject> listW0 = mC.W0(mC.x1(NewsRealmObject.class).q("isNew", Boolean.TRUE).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void j(final long id) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: d8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    i.k(mC, id, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void l(final long id) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: d8.f
                @Override // io.realm.M.a
                public final void a(M m) {
                    i.m(mC, id, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n() {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: d8.h
                @Override // io.realm.M.a
                public final void a(M m) {
                    i.o(mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void p(final InformationResponseV4 response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: d8.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    i.q(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void r() {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: d8.g
                @Override // io.realm.M.a
                public final void a(M m) {
                    i.s(mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
