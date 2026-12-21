package C8;

import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;

/* JADX INFO: renamed from: C8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DetailScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0747f extends p178n7.a<DetailScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<M7.a> f1254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<PremierAccessMasterV3> f1255c;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.e, T] */
    public C0747f() {
        this.f48859a = new DetailScreen();
        this.f1254b = hc.a.B();
        this.f1255c = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public DetailScreen a() {
        DetailScreen detailScreen = new DetailScreen();
        detailScreen.c(((DetailScreen) this.f48859a).getFacility());
        detailScreen.d(((DetailScreen) this.f48859a).getPremierAccessMaster());
        return detailScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(DetailScreen detailScreen) {
        if (detailScreen.getFacility() != null && (((DetailScreen) this.f48859a).getFacility() == null || !((DetailScreen) this.f48859a).getFacility().equals(detailScreen.getFacility()))) {
            ((DetailScreen) this.f48859a).c(detailScreen.getFacility());
            this.f1254b.e(detailScreen.getFacility());
        }
        if (((DetailScreen) this.f48859a).getPremierAccessMaster() == null || !((DetailScreen) this.f48859a).getPremierAccessMaster().equals(detailScreen.getPremierAccessMaster())) {
            ((DetailScreen) this.f48859a).d(detailScreen.getPremierAccessMaster());
            this.f1255c.e(detailScreen.getPremierAccessMaster());
        }
    }
}
