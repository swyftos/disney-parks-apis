package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p180n9.O1;

/* JADX INFO: compiled from: MainMapScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class x extends p178n7.a<MainMapScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<TdrClusterItem>> f1378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<p337za.q<? extends List<? extends ServiceSpot>, Boolean>> f1379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<List<? extends HotelSpot>> f1380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<List<? extends Station>> f1381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<TdrClusterItem> f1382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<p246sa.h> f1383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<O1> f1384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final hc.a<A8.a<MainMapScreen>> f1385j;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [C8.w, T] */
    public x() {
        this.f48859a = new MainMapScreen();
        this.f1377b = hc.a.B();
        this.f1378c = hc.a.B();
        this.f1379d = hc.a.B();
        this.f1380e = hc.a.B();
        this.f1381f = hc.a.B();
        this.f1382g = hc.a.B();
        this.f1383h = hc.a.C(((MainMapScreen) this.f48859a).getSelectedTab());
        this.f1384i = hc.a.B();
        this.f1385j = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MainMapScreen a() {
        MainMapScreen mainMapScreen = new MainMapScreen();
        mainMapScreen.o(((MainMapScreen) this.f48859a).getRequestStatus());
        mainMapScreen.l(((MainMapScreen) this.f48859a).c());
        mainMapScreen.p(((MainMapScreen) this.f48859a).g());
        mainMapScreen.n(((MainMapScreen) this.f48859a).e());
        mainMapScreen.s(((MainMapScreen) this.f48859a).j());
        mainMapScreen.q(((MainMapScreen) this.f48859a).getSelectedItem());
        mainMapScreen.r(((MainMapScreen) this.f48859a).getSelectedTab());
        mainMapScreen.m(((MainMapScreen) this.f48859a).getDisplayMode());
        mainMapScreen.k(((MainMapScreen) this.f48859a).b());
        return mainMapScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(MainMapScreen mainMapScreen) {
        if (mainMapScreen.getRequestStatus() != null && (((MainMapScreen) this.f48859a).getRequestStatus() == null || !((MainMapScreen) this.f48859a).getRequestStatus().equals(mainMapScreen.getRequestStatus()))) {
            ((MainMapScreen) this.f48859a).o(mainMapScreen.getRequestStatus());
            this.f1377b.e(mainMapScreen.getRequestStatus());
        }
        if (mainMapScreen.c() != null && (((MainMapScreen) this.f48859a).c() == null || !((MainMapScreen) this.f48859a).c().equals(mainMapScreen.c()))) {
            ((MainMapScreen) this.f48859a).l(mainMapScreen.c());
            this.f1378c.e(mainMapScreen.c());
        }
        if (mainMapScreen.g() != null && (((MainMapScreen) this.f48859a).g() == null || !((MainMapScreen) this.f48859a).g().equals(mainMapScreen.g()))) {
            ((MainMapScreen) this.f48859a).p(mainMapScreen.g());
            this.f1379d.e(mainMapScreen.g());
        }
        if (mainMapScreen.e() != null && (((MainMapScreen) this.f48859a).e() == null || !((MainMapScreen) this.f48859a).e().equals(mainMapScreen.e()))) {
            ((MainMapScreen) this.f48859a).n(mainMapScreen.e());
            this.f1380e.e(mainMapScreen.e());
        }
        if (mainMapScreen.j() != null && (((MainMapScreen) this.f48859a).j() == null || !((MainMapScreen) this.f48859a).j().equals(mainMapScreen.j()))) {
            ((MainMapScreen) this.f48859a).s(mainMapScreen.j());
            this.f1381f.e(mainMapScreen.j());
        }
        if (((MainMapScreen) this.f48859a).getSelectedItem() == null || !((MainMapScreen) this.f48859a).getSelectedItem().equals(mainMapScreen.getSelectedItem())) {
            ((MainMapScreen) this.f48859a).q(mainMapScreen.getSelectedItem());
            this.f1382g.e(mainMapScreen.getSelectedItem());
        }
        if (mainMapScreen.getSelectedTab() != null && (((MainMapScreen) this.f48859a).getSelectedTab() == null || !((MainMapScreen) this.f48859a).getSelectedTab().equals(mainMapScreen.getSelectedTab()))) {
            ((MainMapScreen) this.f48859a).r(mainMapScreen.getSelectedTab());
            this.f1383h.e(mainMapScreen.getSelectedTab());
        }
        if (mainMapScreen.getDisplayMode() != null && (((MainMapScreen) this.f48859a).getDisplayMode() == null || !((MainMapScreen) this.f48859a).getDisplayMode().equals(mainMapScreen.getDisplayMode()))) {
            ((MainMapScreen) this.f48859a).m(mainMapScreen.getDisplayMode());
            this.f1384i.e(mainMapScreen.getDisplayMode());
        }
        if (((MainMapScreen) this.f48859a).b() == null || !((MainMapScreen) this.f48859a).b().equals(mainMapScreen.b())) {
            ((MainMapScreen) this.f48859a).k(mainMapScreen.b());
            this.f1385j.e(mainMapScreen.b());
        }
    }
}
