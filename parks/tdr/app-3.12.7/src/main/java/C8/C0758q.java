package C8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import p089g9.FacilityFilterPredicator;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: C8.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001aR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b\u001f\u0010\"\"\u0004\b9\u0010$R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b*\u0010\"\"\u0004\b:\u0010$R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010;\u001a\u0004\b3\u0010<\"\u0004\b=\u0010>R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010?\u001a\u0004\b-\u0010@\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"LC8/q;", "Lo7/a;", "Lq7/a;", "requestStatus", "", "Lsa/g;", "enabledSortTypes", "LL7/N;", "locationPark", "selectedPark", "Lsa/h;", "selectedTab", "Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "selectedSortTypes", "LM7/a;", "allFacilities", "facilities", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lg9/b;", "facilityFilterPredicator", "<init>", "(Lq7/a;Ljava/util/List;LL7/N;LL7/N;Lsa/h;Ljp/tokyodisneyresort/portalapp/ui/main/list/v;Ljava/util/List;Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;Lg9/b;)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "Lq7/a;", "h", "()Lq7/a;", "r", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "m", "(Ljava/util/List;)V", "LL7/N;", "g", "()LL7/N;", "q", "(LL7/N;)V", "d", "i", "s", "e", "Lsa/h;", "k", "()Lsa/h;", "u", "(Lsa/h;)V", "f", "Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "j", "()Ljp/tokyodisneyresort/portalapp/ui/main/list/v;", "t", "(Ljp/tokyodisneyresort/portalapp/ui/main/list/v;)V", "l", "n", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "p", "(Lcom/google/android/gms/maps/model/LatLng;)V", "Lg9/b;", "()Lg9/b;", "o", "(Lg9/b;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0758q implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends p246sa.g> enabledSortTypes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private L7.N locationPark;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private L7.N selectedPark;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private p246sa.h selectedTab;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private PerTabSortTypes selectedSortTypes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<? extends M7.a> allFacilities;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private List<? extends M7.a> facilities;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LatLng latLng;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private FacilityFilterPredicator facilityFilterPredicator;

    public C0758q() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<M7.a> b() {
        return this.allFacilities;
    }

    public final List<p246sa.g> c() {
        return this.enabledSortTypes;
    }

    public final List<M7.a> d() {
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
    public final L7.N getLocationPark() {
        return this.locationPark;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final L7.N getSelectedPark() {
        return this.selectedPark;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final PerTabSortTypes getSelectedSortTypes() {
        return this.selectedSortTypes;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final p246sa.h getSelectedTab() {
        return this.selectedTab;
    }

    public final void l(List<? extends M7.a> list) {
        C4448t.f(list, "<set-?>");
        this.allFacilities = list;
    }

    public final void m(List<? extends p246sa.g> list) {
        C4448t.f(list, "<set-?>");
        this.enabledSortTypes = list;
    }

    public final void n(List<? extends M7.a> list) {
        C4448t.f(list, "<set-?>");
        this.facilities = list;
    }

    public final void o(FacilityFilterPredicator facilityFilterPredicator) {
        C4448t.f(facilityFilterPredicator, "<set-?>");
        this.facilityFilterPredicator = facilityFilterPredicator;
    }

    public final void p(LatLng latLng) {
        C4448t.f(latLng, "<set-?>");
        this.latLng = latLng;
    }

    public final void q(L7.N n10) {
        this.locationPark = n10;
    }

    public final void r(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void s(L7.N n10) {
        this.selectedPark = n10;
    }

    public final void t(PerTabSortTypes vVar) {
        C4448t.f(vVar, "<set-?>");
        this.selectedSortTypes = vVar;
    }

    public final void u(p246sa.h hVar) {
        C4448t.f(hVar, "<set-?>");
        this.selectedTab = hVar;
    }

    public C0758q(p217q7.a requestStatus, List<? extends p246sa.g> enabledSortTypes, L7.N n10, L7.N n11, p246sa.h selectedTab, PerTabSortTypes selectedSortTypes, List<? extends M7.a> allFacilities, List<? extends M7.a> facilities, LatLng latLng, FacilityFilterPredicator facilityFilterPredicator) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(enabledSortTypes, "enabledSortTypes");
        C4448t.f(selectedTab, "selectedTab");
        C4448t.f(selectedSortTypes, "selectedSortTypes");
        C4448t.f(allFacilities, "allFacilities");
        C4448t.f(facilities, "facilities");
        C4448t.f(latLng, "latLng");
        C4448t.f(facilityFilterPredicator, "facilityFilterPredicator");
        this.requestStatus = requestStatus;
        this.enabledSortTypes = enabledSortTypes;
        this.locationPark = n10;
        this.selectedPark = n11;
        this.selectedTab = selectedTab;
        this.selectedSortTypes = selectedSortTypes;
        this.allFacilities = allFacilities;
        this.facilities = facilities;
        this.latLng = latLng;
        this.facilityFilterPredicator = facilityFilterPredicator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0758q(p217q7.a aVar, List list, L7.N n10, L7.N n11, p246sa.h hVar, PerTabSortTypes vVar, List list2, List list3, LatLng latLng, FacilityFilterPredicator facilityFilterPredicator, int i10, C4440k c4440k) {
        FacilityFilterPredicator facilityFilterPredicator2;
        p217q7.a aVar2 = (i10 & 1) != 0 ? p217q7.a.STILL : aVar;
        List listK = (i10 & 2) != 0 ? C4423q.k() : list;
        List list4 = null;
        Object[] objArr = 0;
        L7.N n12 = (i10 & 4) != 0 ? null : n10;
        L7.N n13 = (i10 & 8) != 0 ? null : n11;
        p246sa.h hVar2 = (i10 & 16) != 0 ? p246sa.h.f51666c : hVar;
        PerTabSortTypes vVar2 = (i10 & 32) != 0 ? new PerTabSortTypes(null, null, null, null, null, 31, null) : vVar;
        List listK2 = (i10 & 64) != 0 ? C4423q.k() : list2;
        List listK3 = (i10 & 128) != 0 ? C4423q.k() : list3;
        LatLng latLng2 = (i10 & 256) != 0 ? new LatLng(0.0d, 0.0d) : latLng;
        if ((i10 & 512) != 0) {
            facilityFilterPredicator2 = new FacilityFilterPredicator(list4, 1, objArr == true ? 1 : 0);
        } else {
            facilityFilterPredicator2 = facilityFilterPredicator;
        }
        this(aVar2, listK, n12, n13, hVar2, vVar2, listK2, listK3, latLng2, facilityFilterPredicator2);
    }
}
