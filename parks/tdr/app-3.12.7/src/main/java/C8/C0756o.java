package C8;

import L7.EnumC1451l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import p089g9.FacilityFilterPredicator;
import p089g9.PerTabFilterPredicators;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: C8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Filter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00050\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0018R:\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001d\u0010 \"\u0004\b3\u0010\"R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u00104\u001a\u0004\b-\u00105\"\u0004\b6\u00107¨\u00068"}, d2 = {"LC8/o;", "Lo7/a;", "Lq7/a;", "requestStatus", "", "Lza/q;", "LL7/l;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroupPairs", "Lsa/h;", "selectedTab", "Lg9/q;", "filterPredicators", "Lg9/b;", "supposeFilterPredicator", "LM7/a;", "facilities", "", "filteredSize", "<init>", "(Lq7/a;Ljava/util/List;Lsa/h;Lg9/q;Lg9/b;Ljava/util/List;I)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "Lq7/a;", "f", "()Lq7/a;", "m", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "Lsa/h;", "g", "()Lsa/h;", "n", "(Lsa/h;)V", "d", "Lg9/q;", "()Lg9/q;", "k", "(Lg9/q;)V", "e", "Lg9/b;", "h", "()Lg9/b;", "o", "(Lg9/b;)V", "i", "I", "()I", "l", "(I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0756o implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends p337za.q<? extends EnumC1451l, ? extends List<? extends FacilityFilterGroup>>> filterGroupPairs;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p246sa.h selectedTab;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private PerTabFilterPredicators filterPredicators;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private FacilityFilterPredicator supposeFilterPredicator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<? extends M7.a> facilities;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int filteredSize;

    public C0756o() {
        this(null, null, null, null, null, null, 0, 127, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final List<M7.a> b() {
        return this.facilities;
    }

    public final List<p337za.q<EnumC1451l, List<FacilityFilterGroup>>> c() {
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
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final p246sa.h getSelectedTab() {
        return this.selectedTab;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final FacilityFilterPredicator getSupposeFilterPredicator() {
        return this.supposeFilterPredicator;
    }

    public final void i(List<? extends M7.a> list) {
        C4448t.f(list, "<set-?>");
        this.facilities = list;
    }

    public final void j(List<? extends p337za.q<? extends EnumC1451l, ? extends List<? extends FacilityFilterGroup>>> list) {
        C4448t.f(list, "<set-?>");
        this.filterGroupPairs = list;
    }

    public final void k(PerTabFilterPredicators qVar) {
        C4448t.f(qVar, "<set-?>");
        this.filterPredicators = qVar;
    }

    public final void l(int i10) {
        this.filteredSize = i10;
    }

    public final void m(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void n(p246sa.h hVar) {
        C4448t.f(hVar, "<set-?>");
        this.selectedTab = hVar;
    }

    public final void o(FacilityFilterPredicator bVar) {
        C4448t.f(bVar, "<set-?>");
        this.supposeFilterPredicator = bVar;
    }

    public C0756o(p217q7.a requestStatus, List<? extends p337za.q<? extends EnumC1451l, ? extends List<? extends FacilityFilterGroup>>> filterGroupPairs, p246sa.h selectedTab, PerTabFilterPredicators filterPredicators, FacilityFilterPredicator supposeFilterPredicator, List<? extends M7.a> facilities, int i10) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(filterGroupPairs, "filterGroupPairs");
        C4448t.f(selectedTab, "selectedTab");
        C4448t.f(filterPredicators, "filterPredicators");
        C4448t.f(supposeFilterPredicator, "supposeFilterPredicator");
        C4448t.f(facilities, "facilities");
        this.requestStatus = requestStatus;
        this.filterGroupPairs = filterGroupPairs;
        this.selectedTab = selectedTab;
        this.filterPredicators = filterPredicators;
        this.supposeFilterPredicator = supposeFilterPredicator;
        this.facilities = facilities;
        this.filteredSize = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0756o(p217q7.a aVar, List list, p246sa.h hVar, PerTabFilterPredicators qVar, FacilityFilterPredicator bVar, List list2, int i10, int i11, C4440k c4440k) {
        FacilityFilterPredicator bVar2;
        aVar = (i11 & 1) != 0 ? p217q7.a.STILL : aVar;
        list = (i11 & 2) != 0 ? C4423q.k() : list;
        hVar = (i11 & 4) != 0 ? p246sa.h.f51666c : hVar;
        qVar = (i11 & 8) != 0 ? new PerTabFilterPredicators(null, null, null, null, 15, null) : qVar;
        if ((i11 & 16) != 0) {
            bVar2 = new FacilityFilterPredicator(null, 1, 0 == true ? 1 : 0);
        } else {
            bVar2 = bVar;
        }
        this(aVar, list, hVar, qVar, bVar2, (i11 & 32) != 0 ? C4423q.k() : list2, (i11 & 64) != 0 ? -1 : i10);
    }
}
