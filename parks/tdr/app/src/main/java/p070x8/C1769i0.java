package p070x8;

import A8.EnumC0285q;
import D8.FastPassDetailScreen;
import P7.a;
import P7.b;
import T7.f;
import U7.B;
import U7.c;
import U7.l;
import U7.o;
import U7.q;
import h8.k;
import i8.h;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: x8.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#¨\u0006$"}, d2 = {"Lx8/i0;", "", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "Li8/h;", "priorityPassLogic", "<init>", "(LU7/l;Lh8/k;LT7/f;Li8/h;)V", "", "entitlementId", "Lkotlin/Function0;", "Lw8/h;", "LD8/i;", "f", "(Ljava/lang/String;)LKa/a;", "LU7/c;", "fastPassInfo", "", "canceledEntitlementIds", "LO7/l;", "facilityCategory", "h", "(LU7/c;Ljava/util/List;LO7/l;)LKa/a;", "d", "()LKa/a;", "a", "LU7/l;", "b", "Lh8/k;", "c", "LT7/f;", "Li8/h;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1769i0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final h priorityPassLogic;

    public C1769i0(l fastPassLogic, k premierAccessLogic, f facilityLogic, h priorityPassLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.facilityLogic = facilityLogic;
        this.priorityPassLogic = priorityPassLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h e() {
        return new p066w8.h(new FastPassDetailScreen(null, null, null, null, null, 31, null), EnumC0285q.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[ADDED_TO_REGION] */
    public static final p066w8.h g(C1769i0 c1769i0, String str) {
        a aVarV;
        Entertainment entertainmentM;
        c cVar;
        c cVarA;
        PremierAccessAvailableFacility premierAccessAvailableFacilityAn;
        O7.l lVarA6;
        FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility;
        O7.l lVar;
        h8.f fVar;
        O7.l lVarA7;
        FastPassAvailableFacility fastPassAvailableFacilityZm;
        PremierAccessContentV3 premierAccessContentV3S = c1769i0.fastPassLogic.s(C1321q.e(str));
        if (premierAccessContentV3S == null && (premierAccessContentV3S = c1769i0.fastPassLogic.p(C1321q.e(str))) == null) {
            premierAccessContentV3S = c1769i0.premierAccessLogic.g(C1321q.e(str));
        }
        boolean z = premierAccessContentV3S instanceof FastPassStandardV2;
        List listH = null;
        if (z) {
            f fVar2 = c1769i0.facilityLogic;
            FastPassAvailableFacility fastPassAvailableFacilityZm2 = ((FastPassStandardV2) premierAccessContentV3S).Zm();
            aVarV = fVar2.v(fastPassAvailableFacilityZm2 != null ? fastPassAvailableFacilityZm2.a4() : null);
        } else if (premierAccessContentV3S instanceof FastPassNonStandardV3) {
            f fVar3 = c1769i0.facilityLogic;
            RealmString realmString = (RealmString) C1321q.n0(((FastPassNonStandardV3) premierAccessContentV3S).Zm());
            aVarV = fVar3.v(realmString != null ? realmString.Zm() : null);
        } else if (premierAccessContentV3S instanceof PremierAccessContentV3) {
            f fVar4 = c1769i0.facilityLogic;
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn2 = premierAccessContentV3S.an();
            aVarV = fVar4.v(premierAccessAvailableFacilityAn2 != null ? premierAccessAvailableFacilityAn2.a4() : null);
        } else {
            aVarV = null;
        }
        boolean z2 = premierAccessContentV3S instanceof PremierAccessContentV3;
        if (z2) {
            f fVar5 = c1769i0.facilityLogic;
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn3 = premierAccessContentV3S.an();
            entertainmentM = fVar5.m(premierAccessAvailableFacilityAn3 != null ? premierAccessAvailableFacilityAn3.a4() : null);
        } else {
            entertainmentM = null;
        }
        if (!z) {
            if (premierAccessContentV3S instanceof FastPassNonStandardV3) {
                if (aVarV != null) {
                    cVarA = o.F.b((FastPassNonStandardV3) premierAccessContentV3S, aVarV);
                } else {
                    cVarA = null;
                }
            } else if (!z2) {
                cVar = null;
            } else if (aVarV != null) {
                cVarA = h8.f.Q.a(premierAccessContentV3S, aVarV, entertainmentM);
            } else {
                cVarA = null;
            }
            if (z) {
                fastPassAvailableFacilityZm = ((FastPassStandardV2) premierAccessContentV3S).Zm();
                if (fastPassAvailableFacilityZm != null) {
                    lVarA6 = fastPassAvailableFacilityZm.a6();
                    lVar = lVarA6;
                } else {
                    lVar = null;
                }
            } else if (premierAccessContentV3S instanceof FastPassNonStandardV3) {
                fastPassNonStandardAvailableFacility = (FastPassNonStandardAvailableFacility) C1321q.n0(((FastPassNonStandardV3) premierAccessContentV3S).an());
                if (fastPassNonStandardAvailableFacility != null) {
                    lVarA6 = fastPassNonStandardAvailableFacility.Zm();
                    lVar = lVarA6;
                } else {
                    lVar = null;
                }
            } else if (z2 || (premierAccessAvailableFacilityAn = premierAccessContentV3S.an()) == null) {
                lVar = null;
            } else {
                lVarA6 = premierAccessAvailableFacilityAn.a6();
                lVar = lVarA6;
            }
            if (!(cVar instanceof q) && lVar != null) {
                listH = c1769i0.fastPassLogic.t(((q) cVar).Pe(), lVar);
            } else if (cVar instanceof o) {
                listH = c1769i0.fastPassLogic.q(((o) cVar).Pe());
            } else if (cVar instanceof h8.f) {
                fVar = (h8.f) cVar;
                lVarA7 = fVar.a6();
                if (lVarA7 != null) {
                    listH = c1769i0.premierAccessLogic.h(fVar.Pe(), lVarA7);
                }
            } else if ((cVar instanceof i8.c) && lVar != null) {
                listH = c1769i0.priorityPassLogic.h(((i8.c) cVar).Pe());
            }
            return new p066w8.h(new FastPassDetailScreen(null, listH, cVar, lVar, null, 17, null), EnumC0285q.INITIALIZE);
        }
        cVarA = B.a((FastPassStandardV2) premierAccessContentV3S, aVarV);
        cVar = cVarA;
        if (z) {
            fastPassAvailableFacilityZm = ((FastPassStandardV2) premierAccessContentV3S).Zm();
            if (fastPassAvailableFacilityZm != null) {
                lVarA6 = fastPassAvailableFacilityZm.a6();
                lVar = lVarA6;
            } else {
                lVar = null;
            }
        } else if (premierAccessContentV3S instanceof FastPassNonStandardV3) {
            fastPassNonStandardAvailableFacility = (FastPassNonStandardAvailableFacility) C1321q.n0(((FastPassNonStandardV3) premierAccessContentV3S).an());
            if (fastPassNonStandardAvailableFacility != null) {
                lVarA6 = fastPassNonStandardAvailableFacility.Zm();
                lVar = lVarA6;
            } else {
                lVar = null;
            }
        } else {
            if (z2) {
            }
            lVar = null;
        }
        if (!(cVar instanceof q)) {
            if (cVar instanceof o) {
                listH = c1769i0.fastPassLogic.q(((o) cVar).Pe());
            } else if (cVar instanceof h8.f) {
                fVar = (h8.f) cVar;
                lVarA7 = fVar.a6();
                if (lVarA7 != null) {
                    listH = c1769i0.premierAccessLogic.h(fVar.Pe(), lVarA7);
                }
            } else if (cVar instanceof i8.c) {
                listH = c1769i0.priorityPassLogic.h(((i8.c) cVar).Pe());
            }
        } else if (cVar instanceof o) {
            listH = c1769i0.fastPassLogic.q(((o) cVar).Pe());
        } else if (cVar instanceof h8.f) {
            fVar = (h8.f) cVar;
            lVarA7 = fVar.a6();
            if (lVarA7 != null) {
                listH = c1769i0.premierAccessLogic.h(fVar.Pe(), lVarA7);
            }
        } else if (cVar instanceof i8.c) {
            listH = c1769i0.priorityPassLogic.h(((i8.c) cVar).Pe());
        }
        return new p066w8.h(new FastPassDetailScreen(null, listH, cVar, lVar, null, 17, null), EnumC0285q.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h i(c cVar, O7.l lVar, C1769i0 c1769i0, List list) {
        List listPe = cVar.Pe();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPe) {
            if (!list.contains(((b) obj).rl())) {
                arrayList.add(obj);
            }
        }
        List listH = null;
        if (cVar instanceof q) {
            if (lVar != null) {
                l lVar2 = c1769i0.fastPassLogic;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof FastPassStandardEntitlementV2) {
                        arrayList2.add(obj2);
                    }
                }
                listH = lVar2.t(arrayList2, lVar);
            }
        } else if (cVar instanceof o) {
            l lVar3 = c1769i0.fastPassLogic;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (obj3 instanceof FastPassNonStandardEntitlementV3) {
                    arrayList3.add(obj3);
                }
            }
            listH = lVar3.q(arrayList3);
        } else if (cVar instanceof h8.f) {
            O7.l lVarA6 = ((h8.f) cVar).a6();
            if (lVarA6 != null) {
                k kVar = c1769i0.premierAccessLogic;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : arrayList) {
                    if (obj4 instanceof PremierAccessEntitlementV2) {
                        arrayList4.add(obj4);
                    }
                }
                listH = kVar.h(arrayList4, lVarA6);
            }
        } else if (cVar instanceof i8.c) {
            h hVar = c1769i0.priorityPassLogic;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : arrayList) {
                if (obj5 instanceof FastPassStandardEntitlementV2) {
                    arrayList5.add(obj5);
                }
            }
            listH = hVar.h(arrayList5);
        }
        return new p066w8.h(new FastPassDetailScreen(null, listH, null, null, null, 29, null), EnumC0285q.UPDATE_TICKETS);
    }

    public final Ka.a<p066w8.h<FastPassDetailScreen>> d() {
        return new Ka.a() { // from class: x8.f0
            @Override // Ka.a
            public final Object invoke() {
                return C1769i0.e();
            }
        };
    }

    public final Ka.a<p066w8.h<FastPassDetailScreen>> f(final String entitlementId) {
        C1346t.f(entitlementId, "entitlementId");
        return new Ka.a() { // from class: x8.h0
            @Override // Ka.a
            public final Object invoke() {
                return C1769i0.g(this.a, entitlementId);
            }
        };
    }

    public final Ka.a<p066w8.h<FastPassDetailScreen>> h(final c fastPassInfo, final List<String> canceledEntitlementIds, final O7.l facilityCategory) {
        C1346t.f(fastPassInfo, "fastPassInfo");
        C1346t.f(canceledEntitlementIds, "canceledEntitlementIds");
        return new Ka.a() { // from class: x8.g0
            @Override // Ka.a
            public final Object invoke() {
                return C1769i0.i(fastPassInfo, facilityCategory, this, canceledEntitlementIds);
            }
        };
    }
}
