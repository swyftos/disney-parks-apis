package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p042o9.N1;

/* JADX INFO: compiled from: MainMapScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class x extends r7.a<MainMapScreen> {
    public final hc.a<u7.a> b;
    public final hc.a<List<TdrClusterItem>> c;
    public final hc.a<p079za.q<? extends List<? extends ServiceSpot>, Boolean>> d;
    public final hc.a<List<? extends HotelSpot>> e;
    public final hc.a<List<? extends Station>> f;
    public final hc.a<TdrClusterItem> g;
    public final hc.a<p058ta.h> h;
    public final hc.a<N1> i;
    public final hc.a<B8.a<MainMapScreen>> j;

    public x() {
        ((r7.a) this).a = new MainMapScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.C(((MainMapScreen) ((r7.a) this).a).getSelectedTab());
        this.i = hc.a.B();
        this.j = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MainMapScreen a() {
        MainMapScreen mainMapScreen = new MainMapScreen();
        mainMapScreen.o(((MainMapScreen) ((r7.a) this).a).getRequestStatus());
        mainMapScreen.l(((MainMapScreen) ((r7.a) this).a).c());
        mainMapScreen.p(((MainMapScreen) ((r7.a) this).a).g());
        mainMapScreen.n(((MainMapScreen) ((r7.a) this).a).e());
        mainMapScreen.s(((MainMapScreen) ((r7.a) this).a).j());
        mainMapScreen.q(((MainMapScreen) ((r7.a) this).a).getSelectedItem());
        mainMapScreen.r(((MainMapScreen) ((r7.a) this).a).getSelectedTab());
        mainMapScreen.m(((MainMapScreen) ((r7.a) this).a).getDisplayMode());
        mainMapScreen.k(((MainMapScreen) ((r7.a) this).a).b());
        return mainMapScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(MainMapScreen mainMapScreen) {
        if (mainMapScreen.getRequestStatus() != null && (((MainMapScreen) ((r7.a) this).a).getRequestStatus() == null || !((MainMapScreen) ((r7.a) this).a).getRequestStatus().equals(mainMapScreen.getRequestStatus()))) {
            ((MainMapScreen) ((r7.a) this).a).o(mainMapScreen.getRequestStatus());
            this.b.e(mainMapScreen.getRequestStatus());
        }
        if (mainMapScreen.c() != null && (((MainMapScreen) ((r7.a) this).a).c() == null || !((MainMapScreen) ((r7.a) this).a).c().equals(mainMapScreen.c()))) {
            ((MainMapScreen) ((r7.a) this).a).l(mainMapScreen.c());
            this.c.e(mainMapScreen.c());
        }
        if (mainMapScreen.g() != null && (((MainMapScreen) ((r7.a) this).a).g() == null || !((MainMapScreen) ((r7.a) this).a).g().equals(mainMapScreen.g()))) {
            ((MainMapScreen) ((r7.a) this).a).p(mainMapScreen.g());
            this.d.e(mainMapScreen.g());
        }
        if (mainMapScreen.e() != null && (((MainMapScreen) ((r7.a) this).a).e() == null || !((MainMapScreen) ((r7.a) this).a).e().equals(mainMapScreen.e()))) {
            ((MainMapScreen) ((r7.a) this).a).n(mainMapScreen.e());
            this.e.e(mainMapScreen.e());
        }
        if (mainMapScreen.j() != null && (((MainMapScreen) ((r7.a) this).a).j() == null || !((MainMapScreen) ((r7.a) this).a).j().equals(mainMapScreen.j()))) {
            ((MainMapScreen) ((r7.a) this).a).s(mainMapScreen.j());
            this.f.e(mainMapScreen.j());
        }
        if (((MainMapScreen) ((r7.a) this).a).getSelectedItem() == null || !((MainMapScreen) ((r7.a) this).a).getSelectedItem().equals(mainMapScreen.getSelectedItem())) {
            ((MainMapScreen) ((r7.a) this).a).q(mainMapScreen.getSelectedItem());
            this.g.e(mainMapScreen.getSelectedItem());
        }
        if (mainMapScreen.getSelectedTab() != null && (((MainMapScreen) ((r7.a) this).a).getSelectedTab() == null || !((MainMapScreen) ((r7.a) this).a).getSelectedTab().equals(mainMapScreen.getSelectedTab()))) {
            ((MainMapScreen) ((r7.a) this).a).r(mainMapScreen.getSelectedTab());
            this.h.e(mainMapScreen.getSelectedTab());
        }
        if (mainMapScreen.getDisplayMode() != null && (((MainMapScreen) ((r7.a) this).a).getDisplayMode() == null || !((MainMapScreen) ((r7.a) this).a).getDisplayMode().equals(mainMapScreen.getDisplayMode()))) {
            ((MainMapScreen) ((r7.a) this).a).m(mainMapScreen.getDisplayMode());
            this.i.e(mainMapScreen.getDisplayMode());
        }
        if (((MainMapScreen) ((r7.a) this).a).b() == null || !((MainMapScreen) ((r7.a) this).a).b().equals(mainMapScreen.b())) {
            ((MainMapScreen) ((r7.a) this).a).k(mainMapScreen.b());
            this.j.e(mainMapScreen.b());
        }
    }
}
