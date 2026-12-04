package D8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: D8.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001aR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b\u001f\u0010\"\"\u0004\b9\u0010$R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b*\u0010\"\"\u0004\b:\u0010$R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010;\u001a\u0004\b3\u0010<\"\u0004\b=\u0010>R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010?\u001a\u0004\b-\u0010@\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"LD8/q;", "Ls7/a;", "Lu7/a;", "requestStatus", "", "Lta/g;", "enabledSortTypes", "LO7/N;", "locationPark", "selectedPark", "Lta/h;", "selectedTab", "Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "selectedSortTypes", "LP7/a;", "allFacilities", "facilities", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lh9/b;", "facilityFilterPredicator", "<init>", "(Lu7/a;Ljava/util/List;LO7/N;LO7/N;Lta/h;Ljp/tokyodisneyresort/portalapp/ui/main/list/v;Ljava/util/List;Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;Lh9/b;)V", "status", "Lza/G;", "a", "(Lu7/a;)V", "Lu7/a;", "h", "()Lu7/a;", "r", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "m", "(Ljava/util/List;)V", "LO7/N;", "g", "()LO7/N;", "q", "(LO7/N;)V", "d", "i", "s", "e", "Lta/h;", "k", "()Lta/h;", "u", "(Lta/h;)V", "f", "Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "j", "()Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "t", "(Ljp/tokyodisneyresort/portalapp/ui/main/list/v;)V", "l", "n", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "p", "(Lcom/google/android/gms/maps/model/LatLng;)V", "Lh9/b;", "()Lh9/b;", "o", "(Lh9/b;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0315q implements s7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private u7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends p058ta.g> enabledSortTypes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private O7.N locationPark;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private O7.N selectedPark;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private p058ta.h selectedTab;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private PerTabSortTypes selectedSortTypes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List<? extends P7.a> allFacilities;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List<? extends P7.a> facilities;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private LatLng latLng;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private FacilityFilterPredicator facilityFilterPredicator;

    public C0315q() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public void a(u7.a status) {
        C1346t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<P7.a> b() {
        return this.allFacilities;
    }

    public final List<p058ta.g> c() {
        return this.enabledSortTypes;
    }

    public final List<P7.a> d() {
        return this.facilities;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final FacilityFilterPredicator getFacilityFilterPredicator() {
        return this.facilityFilterPredicator;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final LatLng getLatLng() {
        return this.latLng;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final O7.N getLocationPark() {
        return this.locationPark;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final u7.a getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final O7.N getSelectedPark() {
        return this.selectedPark;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final PerTabSortTypes getSelectedSortTypes() {
        return this.selectedSortTypes;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final p058ta.h getSelectedTab() {
        return this.selectedTab;
    }

    public final void l(List<? extends P7.a> list) {
        C1346t.f(list, "<set-?>");
        this.allFacilities = list;
    }

    public final void m(List<? extends p058ta.g> list) {
        C1346t.f(list, "<set-?>");
        this.enabledSortTypes = list;
    }

    public final void n(List<? extends P7.a> list) {
        C1346t.f(list, "<set-?>");
        this.facilities = list;
    }

    public final void o(FacilityFilterPredicator facilityFilterPredicator) {
        C1346t.f(facilityFilterPredicator, "<set-?>");
        this.facilityFilterPredicator = facilityFilterPredicator;
    }

    public final void p(LatLng latLng) {
        C1346t.f(latLng, "<set-?>");
        this.latLng = latLng;
    }

    public final void q(O7.N n) {
        this.locationPark = n;
    }

    public final void r(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void s(O7.N n) {
        this.selectedPark = n;
    }

    public final void t(PerTabSortTypes vVar) {
        C1346t.f(vVar, "<set-?>");
        this.selectedSortTypes = vVar;
    }

    public final void u(p058ta.h hVar) {
        C1346t.f(hVar, "<set-?>");
        this.selectedTab = hVar;
    }

    public C0315q(u7.a requestStatus, List<? extends p058ta.g> enabledSortTypes, O7.N n, O7.N n2, p058ta.h selectedTab, PerTabSortTypes selectedSortTypes, List<? extends P7.a> allFacilities, List<? extends P7.a> facilities, LatLng latLng, FacilityFilterPredicator facilityFilterPredicator) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(enabledSortTypes, "enabledSortTypes");
        C1346t.f(selectedTab, "selectedTab");
        C1346t.f(selectedSortTypes, "selectedSortTypes");
        C1346t.f(allFacilities, "allFacilities");
        C1346t.f(facilities, "facilities");
        C1346t.f(latLng, "latLng");
        C1346t.f(facilityFilterPredicator, "facilityFilterPredicator");
        this.requestStatus = requestStatus;
        this.enabledSortTypes = enabledSortTypes;
        this.locationPark = n;
        this.selectedPark = n2;
        this.selectedTab = selectedTab;
        this.selectedSortTypes = selectedSortTypes;
        this.allFacilities = allFacilities;
        this.facilities = facilities;
        this.latLng = latLng;
        this.facilityFilterPredicator = facilityFilterPredicator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0315q(u7.a aVar, List list, O7.N n, O7.N n2, p058ta.h hVar, PerTabSortTypes vVar, List list2, List list3, LatLng latLng, FacilityFilterPredicator facilityFilterPredicator, int i, C1338k c1338k) {
        FacilityFilterPredicator facilityFilterPredicator2;
        u7.a aVar2 = (i & 1) != 0 ? u7.a.b : aVar;
        List listK = (i & 2) != 0 ? C1321q.k() : list;
        List list4 = null;
        Object[] objArr = 0;
        O7.N n3 = (i & 4) != 0 ? null : n;
        O7.N n4 = (i & 8) != 0 ? null : n2;
        p058ta.h hVar2 = (i & 16) != 0 ? p058ta.h.c : hVar;
        PerTabSortTypes vVar2 = (i & 32) != 0 ? new PerTabSortTypes(null, null, null, null, null, 31, null) : vVar;
        List listK2 = (i & 64) != 0 ? C1321q.k() : list2;
        List listK3 = (i & 128) != 0 ? C1321q.k() : list3;
        LatLng latLng2 = (i & 256) != 0 ? new LatLng(0.0d, 0.0d) : latLng;
        if ((i & 512) != 0) {
            facilityFilterPredicator2 = new FacilityFilterPredicator(list4, 1, objArr == true ? 1 : 0);
        } else {
            facilityFilterPredicator2 = facilityFilterPredicator;
        }
        this(aVar2, listK, n3, n4, hVar2, vVar2, listK2, listK3, latLng2, facilityFilterPredicator2);
    }
}
