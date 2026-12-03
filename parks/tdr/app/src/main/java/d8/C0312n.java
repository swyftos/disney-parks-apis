package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0312n extends r7.a<FastPassNonStandardDetailScreen> {
    public final hc.a<RequestStatus> b;
    public final hc.a<U7.o> c;
    public final hc.a<List<? extends AttractionV2>> d;
    public final hc.a<B8.a<FastPassNonStandardDetailScreen>> e;
    public final hc.a<U7.o> f;
    public final hc.a<String> g;

    public C0312n() {
        ((r7.a) this).a = new FastPassNonStandardDetailScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public FastPassNonStandardDetailScreen a() {
        FastPassNonStandardDetailScreen fastPassNonStandardDetailScreen = new FastPassNonStandardDetailScreen();
        fastPassNonStandardDetailScreen.a(((FastPassNonStandardDetailScreen) ((r7.a) this).a).getRequestStatus());
        fastPassNonStandardDetailScreen.l(((FastPassNonStandardDetailScreen) ((r7.a) this).a).getFastPassNonStandardInfo());
        fastPassNonStandardDetailScreen.j(((FastPassNonStandardDetailScreen) ((r7.a) this).a).d());
        fastPassNonStandardDetailScreen.h(((FastPassNonStandardDetailScreen) ((r7.a) this).a).b());
        fastPassNonStandardDetailScreen.i(((FastPassNonStandardDetailScreen) ((r7.a) this).a).getAfterChangedFastPassNonStandardInfo());
        fastPassNonStandardDetailScreen.k(((FastPassNonStandardDetailScreen) ((r7.a) this).a).getEntitlementId());
        return fastPassNonStandardDetailScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(FastPassNonStandardDetailScreen fastPassNonStandardDetailScreen) {
        if (fastPassNonStandardDetailScreen.getRequestStatus() != null && (((FastPassNonStandardDetailScreen) ((r7.a) this).a).getRequestStatus() == null || !((FastPassNonStandardDetailScreen) ((r7.a) this).a).getRequestStatus().equals(fastPassNonStandardDetailScreen.getRequestStatus()))) {
            ((FastPassNonStandardDetailScreen) ((r7.a) this).a).a(fastPassNonStandardDetailScreen.getRequestStatus());
            this.b.e(fastPassNonStandardDetailScreen.getRequestStatus());
        }
        if (fastPassNonStandardDetailScreen.getFastPassNonStandardInfo() != null && (((FastPassNonStandardDetailScreen) ((r7.a) this).a).getFastPassNonStandardInfo() == null || !((FastPassNonStandardDetailScreen) ((r7.a) this).a).getFastPassNonStandardInfo().equals(fastPassNonStandardDetailScreen.getFastPassNonStandardInfo()))) {
            ((FastPassNonStandardDetailScreen) ((r7.a) this).a).l(fastPassNonStandardDetailScreen.getFastPassNonStandardInfo());
            this.c.e(fastPassNonStandardDetailScreen.getFastPassNonStandardInfo());
        }
        if (fastPassNonStandardDetailScreen.d() != null && (((FastPassNonStandardDetailScreen) ((r7.a) this).a).d() == null || !((FastPassNonStandardDetailScreen) ((r7.a) this).a).d().equals(fastPassNonStandardDetailScreen.d()))) {
            ((FastPassNonStandardDetailScreen) ((r7.a) this).a).j(fastPassNonStandardDetailScreen.d());
            this.d.e(fastPassNonStandardDetailScreen.d());
        }
        if (((FastPassNonStandardDetailScreen) ((r7.a) this).a).b() == null || !((FastPassNonStandardDetailScreen) ((r7.a) this).a).b().equals(fastPassNonStandardDetailScreen.b())) {
            ((FastPassNonStandardDetailScreen) ((r7.a) this).a).h(fastPassNonStandardDetailScreen.b());
            this.e.e(fastPassNonStandardDetailScreen.b());
        }
        if (((FastPassNonStandardDetailScreen) ((r7.a) this).a).getAfterChangedFastPassNonStandardInfo() == null || !((FastPassNonStandardDetailScreen) ((r7.a) this).a).getAfterChangedFastPassNonStandardInfo().equals(fastPassNonStandardDetailScreen.getAfterChangedFastPassNonStandardInfo())) {
            ((FastPassNonStandardDetailScreen) ((r7.a) this).a).i(fastPassNonStandardDetailScreen.getAfterChangedFastPassNonStandardInfo());
            this.f.e(fastPassNonStandardDetailScreen.getAfterChangedFastPassNonStandardInfo());
        }
        if (((FastPassNonStandardDetailScreen) ((r7.a) this).a).getEntitlementId() == null || !((FastPassNonStandardDetailScreen) ((r7.a) this).a).getEntitlementId().equals(fastPassNonStandardDetailScreen.getEntitlementId())) {
            ((FastPassNonStandardDetailScreen) ((r7.a) this).a).k(fastPassNonStandardDetailScreen.getEntitlementId());
            this.g.e(fastPassNonStandardDetailScreen.getEntitlementId());
        }
    }
}
