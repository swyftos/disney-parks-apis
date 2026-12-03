package D8;

import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;

/* JADX INFO: renamed from: D8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DetailScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0304f extends r7.a<DetailScreen> {
    public final hc.a<P7.a> b;
    public final hc.a<PremierAccessMasterV3> c;

    public C0304f() {
        ((r7.a) this).a = new DetailScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public DetailScreen a() {
        DetailScreen detailScreen = new DetailScreen();
        detailScreen.c(((DetailScreen) ((r7.a) this).a).getFacility());
        detailScreen.d(((DetailScreen) ((r7.a) this).a).getPremierAccessMaster());
        return detailScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(DetailScreen detailScreen) {
        if (detailScreen.getFacility() != null && (((DetailScreen) ((r7.a) this).a).getFacility() == null || !((DetailScreen) ((r7.a) this).a).getFacility().equals(detailScreen.getFacility()))) {
            ((DetailScreen) ((r7.a) this).a).c(detailScreen.getFacility());
            this.b.e(detailScreen.getFacility());
        }
        if (((DetailScreen) ((r7.a) this).a).getPremierAccessMaster() == null || !((DetailScreen) ((r7.a) this).a).getPremierAccessMaster().equals(detailScreen.getPremierAccessMaster())) {
            ((DetailScreen) ((r7.a) this).a).d(detailScreen.getPremierAccessMaster());
            this.c.e(detailScreen.getPremierAccessMaster());
        }
    }
}
