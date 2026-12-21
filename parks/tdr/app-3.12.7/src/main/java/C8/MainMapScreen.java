package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p180n9.O1;

/* JADX INFO: renamed from: C8.w, reason: from toString */
/* JADX INFO: compiled from: MainMapScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\t0\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u001bR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R4\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\t0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-\"\u0004\b7\u0010/R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010+\u001a\u0004\b8\u0010-\"\u0004\b9\u0010/R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010D\u001a\u0004\b5\u0010E\"\u0004\bF\u0010GR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010H\u001a\u0004\b*\u0010I\"\u0004\bJ\u0010K¨\u0006L"}, d2 = {"LC8/w;", "Lo7/a;", "Lq7/a;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItems", "Lza/q;", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "", "restroomDate", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotels", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "stations", "selectedItem", "Lsa/h;", "selectedTab", "Ln9/O1;", "displayMode", "LA8/a;", "actionsError", "<init>", "(Lq7/a;Ljava/util/List;Lza/q;Ljava/util/List;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Lsa/h;Ln9/O1;LA8/a;)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lq7/a;", "f", "()Lq7/a;", "o", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "Lza/q;", "g", "()Lza/q;", "p", "(Lza/q;)V", "d", "e", "n", "j", "s", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "h", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "q", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "Lsa/h;", "i", "()Lsa/h;", "r", "(Lsa/h;)V", "Ln9/O1;", "()Ln9/O1;", "m", "(Ln9/O1;)V", "LA8/a;", "()LA8/a;", "k", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MainMapScreen implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private p337za.q<? extends List<? extends ServiceSpot>, Boolean> restroomDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends HotelSpot> hotels;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends Station> stations;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.h selectedTab;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private O1 displayMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<MainMapScreen> actionsError;

    public MainMapScreen() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final A8.a<MainMapScreen> b() {
        return this.actionsError;
    }

    public final List<TdrClusterItem> c() {
        return this.clusterItems;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final O1 getDisplayMode() {
        return this.displayMode;
    }

    public final List<HotelSpot> e() {
        return this.hotels;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainMapScreen)) {
            return false;
        }
        MainMapScreen mainMapScreen = (MainMapScreen) other;
        return this.requestStatus == mainMapScreen.requestStatus && C4448t.a(this.clusterItems, mainMapScreen.clusterItems) && C4448t.a(this.restroomDate, mainMapScreen.restroomDate) && C4448t.a(this.hotels, mainMapScreen.hotels) && C4448t.a(this.stations, mainMapScreen.stations) && C4448t.a(this.selectedItem, mainMapScreen.selectedItem) && this.selectedTab == mainMapScreen.selectedTab && this.displayMode == mainMapScreen.displayMode && C4448t.a(this.actionsError, mainMapScreen.actionsError);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final p337za.q<List<ServiceSpot>, Boolean> g() {
        return this.restroomDate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TdrClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.requestStatus.hashCode() * 31) + this.clusterItems.hashCode()) * 31) + this.restroomDate.hashCode()) * 31) + this.hotels.hashCode()) * 31) + this.stations.hashCode()) * 31;
        TdrClusterItem tdrClusterItem = this.selectedItem;
        int iHashCode2 = (((((iHashCode + (tdrClusterItem == null ? 0 : tdrClusterItem.hashCode())) * 31) + this.selectedTab.hashCode()) * 31) + this.displayMode.hashCode()) * 31;
        A8.a<MainMapScreen> aVar = this.actionsError;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final p246sa.h getSelectedTab() {
        return this.selectedTab;
    }

    public final List<Station> j() {
        return this.stations;
    }

    public final void k(A8.a<MainMapScreen> aVar) {
        this.actionsError = aVar;
    }

    public final void l(List<TdrClusterItem> list) {
        C4448t.f(list, "<set-?>");
        this.clusterItems = list;
    }

    public final void m(O1 o10) {
        C4448t.f(o10, "<set-?>");
        this.displayMode = o10;
    }

    public final void n(List<? extends HotelSpot> list) {
        C4448t.f(list, "<set-?>");
        this.hotels = list;
    }

    public final void o(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void p(p337za.q<? extends List<? extends ServiceSpot>, Boolean> qVar) {
        C4448t.f(qVar, "<set-?>");
        this.restroomDate = qVar;
    }

    public final void q(TdrClusterItem tdrClusterItem) {
        this.selectedItem = tdrClusterItem;
    }

    public final void r(p246sa.h hVar) {
        C4448t.f(hVar, "<set-?>");
        this.selectedTab = hVar;
    }

    public final void s(List<? extends Station> list) {
        C4448t.f(list, "<set-?>");
        this.stations = list;
    }

    public String toString() {
        return "MainMapScreen(requestStatus=" + this.requestStatus + ", clusterItems=" + this.clusterItems + ", restroomDate=" + this.restroomDate + ", hotels=" + this.hotels + ", stations=" + this.stations + ", selectedItem=" + this.selectedItem + ", selectedTab=" + this.selectedTab + ", displayMode=" + this.displayMode + ", actionsError=" + this.actionsError + ")";
    }

    public MainMapScreen(p217q7.a requestStatus, List<TdrClusterItem> clusterItems, p337za.q<? extends List<? extends ServiceSpot>, Boolean> restroomDate, List<? extends HotelSpot> hotels, List<? extends Station> stations, TdrClusterItem tdrClusterItem, p246sa.h selectedTab, O1 displayMode, A8.a<MainMapScreen> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(clusterItems, "clusterItems");
        C4448t.f(restroomDate, "restroomDate");
        C4448t.f(hotels, "hotels");
        C4448t.f(stations, "stations");
        C4448t.f(selectedTab, "selectedTab");
        C4448t.f(displayMode, "displayMode");
        this.requestStatus = requestStatus;
        this.clusterItems = clusterItems;
        this.restroomDate = restroomDate;
        this.hotels = hotels;
        this.stations = stations;
        this.selectedItem = tdrClusterItem;
        this.selectedTab = selectedTab;
        this.displayMode = displayMode;
        this.actionsError = aVar;
    }

    public /* synthetic */ MainMapScreen(p217q7.a aVar, List list, p337za.q qVar, List list2, List list3, TdrClusterItem tdrClusterItem, p246sa.h hVar, O1 o10, A8.a aVar2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? p217q7.a.STILL : aVar, (i10 & 2) != 0 ? C4423q.k() : list, (i10 & 4) != 0 ? new p337za.q(C4423q.k(), Boolean.FALSE) : qVar, (i10 & 8) != 0 ? C4423q.k() : list2, (i10 & 16) != 0 ? C4423q.k() : list3, (i10 & 32) != 0 ? null : tdrClusterItem, (i10 & 64) != 0 ? p246sa.h.f51666c : hVar, (i10 & 128) != 0 ? O1.MAP : o10, (i10 & 256) != 0 ? null : aVar2);
    }
}
