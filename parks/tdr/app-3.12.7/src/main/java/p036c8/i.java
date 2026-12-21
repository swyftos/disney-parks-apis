package p036c8;

import Ia.b;
import io.realm.C3483f0;
import io.realm.EnumC3501i0;
import io.realm.M;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4;
import jp.tokyodisneyresort.portalapp.domain.data.InformationV4;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: NewsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lc8/i;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "newsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "g", "()Ljava/util/List;", "i", "", "id", "f", "(J)Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/InformationResponseV4;", "response", "Lza/G;", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/InformationResponseV4;)V", "n", "()V", "r", "l", "(J)V", "j", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "h", "()Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final NewsService newsService;

    @a
    public i(NewsService newsService) {
        C4448t.f(newsService, "newsService");
        this.newsService = newsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(M m10, long j10, M m11) {
        NewsRealmObject newsRealmObject = (NewsRealmObject) m10.x1(NewsRealmObject.class).s("id", Long.valueOf(j10)).x();
        if (newsRealmObject != null) {
            newsRealmObject.Rn(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m10, long j10, M m11) {
        NewsRealmObject newsRealmObject = (NewsRealmObject) m10.x1(NewsRealmObject.class).s("id", Long.valueOf(j10)).x();
        if (newsRealmObject != null) {
            newsRealmObject.Sn(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m10, M m11) {
        C3483f0 c3483f0W = m10.x1(NewsRealmObject.class).q("shouldMarkAsRead", Boolean.TRUE).w();
        C4448t.e(c3483f0W, "findAll(...)");
        Iterator<E> it = c3483f0W.iterator();
        while (it.hasNext()) {
            ((NewsRealmObject) it.next()).Sn(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(M m10, InformationResponseV4 informationResponseV4, M m11) {
        m10.x1(InformationResponseV4.class).w().a();
        W<InformationV4> wFn = informationResponseV4.Fn();
        ArrayList arrayList = new ArrayList(C4423q.v(wFn, 10));
        Iterator<InformationV4> it = wFn.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getId()));
        }
        C3483f0<NewsRealmObject> c3483f0W = m10.x1(NewsRealmObject.class).w();
        C4448t.e(c3483f0W, "findAll(...)");
        for (NewsRealmObject newsRealmObject : c3483f0W) {
            if (!arrayList.contains(Long.valueOf(newsRealmObject.getId()))) {
                newsRealmObject.zn();
            }
        }
        for (InformationV4 informationV4 : informationResponseV4.Fn()) {
            NewsRealmObject newsRealmObject2 = (NewsRealmObject) m10.x1(NewsRealmObject.class).s("id", Long.valueOf(informationV4.getId())).x();
            if (newsRealmObject2 == null) {
                NewsRealmObject newsRealmObject3 = (NewsRealmObject) m10.h1(NewsRealmObject.class, Integer.valueOf((int) informationV4.getId()));
                newsRealmObject3.Pn(informationV4.Fn());
                newsRealmObject3.Wn(informationV4.getTitle());
                Date dateHn = informationV4.Hn();
                if (dateHn == null) {
                    dateHn = new Date(0L);
                }
                newsRealmObject3.Un(dateHn);
                newsRealmObject3.Qn(informationV4.i9());
                newsRealmObject3.Sn(true);
                newsRealmObject3.Tn(false);
                newsRealmObject3.Rn(false);
                newsRealmObject3.Vn(informationV4.Gn());
            } else {
                newsRealmObject2.Pn(informationV4.Fn());
                newsRealmObject2.Wn(informationV4.getTitle());
                Date dateHn2 = informationV4.Hn();
                if (dateHn2 == null) {
                    dateHn2 = new Date(0L);
                }
                newsRealmObject2.Un(dateHn2);
                newsRealmObject2.Qn(informationV4.i9());
            }
        }
        informationResponseV4.Gn(new W<>());
        m10.r1(informationResponseV4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(M m10, M m11) {
        C3483f0 c3483f0W = m10.x1(NewsRealmObject.class).w();
        C4448t.e(c3483f0W, "findAll(...)");
        Iterator<E> it = c3483f0W.iterator();
        while (it.hasNext()) {
            ((NewsRealmObject) it.next()).Tn(true);
        }
    }

    public final NewsRealmObject f(long id) throws IOException {
        NewsRealmObject newsRealmObject;
        M mC = B0.f46809a.c();
        try {
            NewsRealmObject newsRealmObject2 = (NewsRealmObject) mC.x1(NewsRealmObject.class).s("id", Long.valueOf(id)).x();
            if (newsRealmObject2 == null || (newsRealmObject = (NewsRealmObject) mC.N0(newsRealmObject2)) == null) {
                throw new IllegalStateException();
            }
            b.a(mC, null);
            return newsRealmObject;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<NewsRealmObject> g() throws IOException {
        M mC = B0.f46809a.c();
        try {
            List<NewsRealmObject> listW0 = mC.W0(mC.x1(NewsRealmObject.class).O("category", EnumC3501i0.ASCENDING, "startAt", EnumC3501i0.DESCENDING).w());
            b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final NewsService getNewsService() {
        return this.newsService;
    }

    public final List<NewsRealmObject> i() throws IOException {
        M mC = B0.f46809a.c();
        try {
            List<NewsRealmObject> listW0 = mC.W0(mC.x1(NewsRealmObject.class).q("isNew", Boolean.TRUE).w());
            b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void j(final long id) throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: c8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    i.k(mC, id, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void l(final long id) throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: c8.f
                @Override // io.realm.M.a
                public final void a(M m10) {
                    i.m(mC, id, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n() throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: c8.h
                @Override // io.realm.M.a
                public final void a(M m10) {
                    i.o(mC, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void p(final InformationResponseV4 response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: c8.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    i.q(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void r() throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: c8.g
                @Override // io.realm.M.a
                public final void a(M m10) {
                    i.s(mC, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }
}
