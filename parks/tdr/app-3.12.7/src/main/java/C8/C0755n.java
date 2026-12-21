package C8;

import R7.FastPassNonStandardInfoV2;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0755n extends p178n7.a<FastPassNonStandardDetailScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<FastPassNonStandardInfoV2> f1293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<List<? extends AttractionV2>> f1294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<A8.a<FastPassNonStandardDetailScreen>> f1295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<FastPassNonStandardInfoV2> f1296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<String> f1297g;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.m, T] */
    public C0755n() {
        this.f48859a = new FastPassNonStandardDetailScreen();
        this.f1292b = hc.a.B();
        this.f1293c = hc.a.B();
        this.f1294d = hc.a.B();
        this.f1295e = hc.a.B();
        this.f1296f = hc.a.B();
        this.f1297g = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public FastPassNonStandardDetailScreen a() {
        FastPassNonStandardDetailScreen fastPassNonStandardDetailScreen = new FastPassNonStandardDetailScreen();
        fastPassNonStandardDetailScreen.a(((FastPassNonStandardDetailScreen) this.f48859a).getRequestStatus());
        fastPassNonStandardDetailScreen.l(((FastPassNonStandardDetailScreen) this.f48859a).getFastPassNonStandardInfo());
        fastPassNonStandardDetailScreen.j(((FastPassNonStandardDetailScreen) this.f48859a).d());
        fastPassNonStandardDetailScreen.h(((FastPassNonStandardDetailScreen) this.f48859a).b());
        fastPassNonStandardDetailScreen.i(((FastPassNonStandardDetailScreen) this.f48859a).getAfterChangedFastPassNonStandardInfo());
        fastPassNonStandardDetailScreen.k(((FastPassNonStandardDetailScreen) this.f48859a).getEntitlementId());
        return fastPassNonStandardDetailScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(FastPassNonStandardDetailScreen fastPassNonStandardDetailScreen) {
        if (fastPassNonStandardDetailScreen.getRequestStatus() != null && (((FastPassNonStandardDetailScreen) this.f48859a).getRequestStatus() == null || !((FastPassNonStandardDetailScreen) this.f48859a).getRequestStatus().equals(fastPassNonStandardDetailScreen.getRequestStatus()))) {
            ((FastPassNonStandardDetailScreen) this.f48859a).a(fastPassNonStandardDetailScreen.getRequestStatus());
            this.f1292b.e(fastPassNonStandardDetailScreen.getRequestStatus());
        }
        if (fastPassNonStandardDetailScreen.getFastPassNonStandardInfo() != null && (((FastPassNonStandardDetailScreen) this.f48859a).getFastPassNonStandardInfo() == null || !((FastPassNonStandardDetailScreen) this.f48859a).getFastPassNonStandardInfo().equals(fastPassNonStandardDetailScreen.getFastPassNonStandardInfo()))) {
            ((FastPassNonStandardDetailScreen) this.f48859a).l(fastPassNonStandardDetailScreen.getFastPassNonStandardInfo());
            this.f1293c.e(fastPassNonStandardDetailScreen.getFastPassNonStandardInfo());
        }
        if (fastPassNonStandardDetailScreen.d() != null && (((FastPassNonStandardDetailScreen) this.f48859a).d() == null || !((FastPassNonStandardDetailScreen) this.f48859a).d().equals(fastPassNonStandardDetailScreen.d()))) {
            ((FastPassNonStandardDetailScreen) this.f48859a).j(fastPassNonStandardDetailScreen.d());
            this.f1294d.e(fastPassNonStandardDetailScreen.d());
        }
        if (((FastPassNonStandardDetailScreen) this.f48859a).b() == null || !((FastPassNonStandardDetailScreen) this.f48859a).b().equals(fastPassNonStandardDetailScreen.b())) {
            ((FastPassNonStandardDetailScreen) this.f48859a).h(fastPassNonStandardDetailScreen.b());
            this.f1295e.e(fastPassNonStandardDetailScreen.b());
        }
        if (((FastPassNonStandardDetailScreen) this.f48859a).getAfterChangedFastPassNonStandardInfo() == null || !((FastPassNonStandardDetailScreen) this.f48859a).getAfterChangedFastPassNonStandardInfo().equals(fastPassNonStandardDetailScreen.getAfterChangedFastPassNonStandardInfo())) {
            ((FastPassNonStandardDetailScreen) this.f48859a).i(fastPassNonStandardDetailScreen.getAfterChangedFastPassNonStandardInfo());
            this.f1296f.e(fastPassNonStandardDetailScreen.getAfterChangedFastPassNonStandardInfo());
        }
        if (((FastPassNonStandardDetailScreen) this.f48859a).getEntitlementId() == null || !((FastPassNonStandardDetailScreen) this.f48859a).getEntitlementId().equals(fastPassNonStandardDetailScreen.getEntitlementId())) {
            ((FastPassNonStandardDetailScreen) this.f48859a).k(fastPassNonStandardDetailScreen.getEntitlementId());
            this.f1297g.e(fastPassNonStandardDetailScreen.getEntitlementId());
        }
    }
}
