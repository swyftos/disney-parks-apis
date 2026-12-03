package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p020h9.PerTabFilterPredicators;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: D8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Filter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00050\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0018R:\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001d\u0010 \"\u0004\b3\u0010\"R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u00104\u001a\u0004\b-\u00105\"\u0004\b6\u00107¨\u00068"}, d2 = {"LD8/o;", "Ls7/a;", "Lu7/a;", "requestStatus", "", "Lza/q;", "LO7/l;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroupPairs", "Lta/h;", "selectedTab", "Lh9/q;", "filterPredicators", "Lh9/b;", "supposeFilterPredicator", "LP7/a;", "facilities", "", "filteredSize", "<init>", "(Lu7/a;Ljava/util/List;Lta/h;Lh9/q;Lh9/b;Ljava/util/List;I)V", "status", "Lza/G;", "a", "(Lu7/a;)V", "Lu7/a;", "f", "()Lu7/a;", "m", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "Lta/h;", "g", "()Lta/h;", "n", "(Lta/h;)V", "d", "Lh9/q;", "()Lh9/q;", "k", "(Lh9/q;)V", "e", "Lh9/b;", "h", "()Lh9/b;", "o", "(Lh9/b;)V", "i", "I", "()I", "l", "(I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0313o implements s7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private u7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends p079za.q<? extends O7.l, ? extends List<? extends FacilityFilterGroup>>> filterGroupPairs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private p058ta.h selectedTab;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private PerTabFilterPredicators filterPredicators;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private FacilityFilterPredicator supposeFilterPredicator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private List<? extends P7.a> facilities;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int filteredSize;

    public C0313o() {
        this(null, null, null, null, null, null, 0, 127, null);
    }

    public void a(u7.a status) {
        C1346t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<P7.a> b() {
        return this.facilities;
    }

    public final List<p079za.q<O7.l, List<FacilityFilterGroup>>> c() {
        return this.filterGroupPairs;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PerTabFilterPredicators getFilterPredicators() {
        return this.filterPredicators;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getFilteredSize() {
        return this.filteredSize;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final u7.a getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final p058ta.h getSelectedTab() {
        return this.selectedTab;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final FacilityFilterPredicator getSupposeFilterPredicator() {
        return this.supposeFilterPredicator;
    }

    public final void i(List<? extends P7.a> list) {
        C1346t.f(list, "<set-?>");
        this.facilities = list;
    }

    public final void j(List<? extends p079za.q<? extends O7.l, ? extends List<? extends FacilityFilterGroup>>> list) {
        C1346t.f(list, "<set-?>");
        this.filterGroupPairs = list;
    }

    public final void k(PerTabFilterPredicators qVar) {
        C1346t.f(qVar, "<set-?>");
        this.filterPredicators = qVar;
    }

    public final void l(int i) {
        this.filteredSize = i;
    }

    public final void m(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void n(p058ta.h hVar) {
        C1346t.f(hVar, "<set-?>");
        this.selectedTab = hVar;
    }

    public final void o(FacilityFilterPredicator bVar) {
        C1346t.f(bVar, "<set-?>");
        this.supposeFilterPredicator = bVar;
    }

    public C0313o(u7.a requestStatus, List<? extends p079za.q<? extends O7.l, ? extends List<? extends FacilityFilterGroup>>> filterGroupPairs, p058ta.h selectedTab, PerTabFilterPredicators filterPredicators, FacilityFilterPredicator supposeFilterPredicator, List<? extends P7.a> facilities, int i) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(filterGroupPairs, "filterGroupPairs");
        C1346t.f(selectedTab, "selectedTab");
        C1346t.f(filterPredicators, "filterPredicators");
        C1346t.f(supposeFilterPredicator, "supposeFilterPredicator");
        C1346t.f(facilities, "facilities");
        this.requestStatus = requestStatus;
        this.filterGroupPairs = filterGroupPairs;
        this.selectedTab = selectedTab;
        this.filterPredicators = filterPredicators;
        this.supposeFilterPredicator = supposeFilterPredicator;
        this.facilities = facilities;
        this.filteredSize = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0313o(u7.a aVar, List list, p058ta.h hVar, PerTabFilterPredicators qVar, FacilityFilterPredicator bVar, List list2, int i, int i2, C1338k c1338k) {
        FacilityFilterPredicator bVar2;
        aVar = (i2 & 1) != 0 ? u7.a.b : aVar;
        list = (i2 & 2) != 0 ? C1321q.k() : list;
        hVar = (i2 & 4) != 0 ? p058ta.h.c : hVar;
        qVar = (i2 & 8) != 0 ? new PerTabFilterPredicators(null, null, null, null, 15, null) : qVar;
        if ((i2 & 16) != 0) {
            bVar2 = new FacilityFilterPredicator(null, 1, 0 == true ? 1 : 0);
        } else {
            bVar2 = bVar;
        }
        this(aVar, list, hVar, qVar, bVar2, (i2 & 32) != 0 ? C1321q.k() : list2, (i2 & 64) != 0 ? -1 : i);
    }
}
