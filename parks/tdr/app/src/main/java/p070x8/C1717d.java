package p070x8;

import A8.EnumC0267b;
import D8.BaseFastPassState;
import Ka.a;
import T7.f;
import U7.B;
import U7.C1959z;
import U7.l;
import h8.k;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;

/* JADX INFO: renamed from: x8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseFastPassActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lx8/d;", "", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "<init>", "(LU7/l;Lh8/k;LT7/f;)V", "", "", "entitlementIds", "Lkotlin/Function0;", "Lw8/h;", "LD8/a;", "e", "(Ljava/util/List;)LKa/a;", "c", "()LKa/a;", "a", "LU7/l;", "b", "Lh8/k;", "LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1717d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f facilityLogic;

    public C1717d(l fastPassLogic, k premierAccessLogic, f facilityLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h d() {
        return new h(new BaseFastPassState(null, null, null, 7, null), EnumC0267b.CLEAR_FASTPASS_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h f(C1717d c1717d, List list) {
        PremierAccessContentV3 premierAccessContentV3S = c1717d.fastPassLogic.s(list);
        if (premierAccessContentV3S == null && (premierAccessContentV3S = c1717d.fastPassLogic.p(list)) == null) {
            premierAccessContentV3S = c1717d.premierAccessLogic.g(list);
        }
        String strA = null;
        if (premierAccessContentV3S instanceof FastPassStandardV2) {
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) premierAccessContentV3S;
            f fVar = c1717d.facilityLogic;
            FastPassAvailableFacility fastPassAvailableFacilityZm = fastPassStandardV2.Zm();
            strA = B.a(fastPassStandardV2, fVar.v(fastPassAvailableFacilityZm != null ? fastPassAvailableFacilityZm.a4() : null));
        } else if (premierAccessContentV3S instanceof PremierAccessContentV3) {
            h8.f.a aVar = h8.f.Q;
            PremierAccessContentV3 premierAccessContentV3 = premierAccessContentV3S;
            f fVar2 = c1717d.facilityLogic;
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn = premierAccessContentV3.an();
            strA = h8.f.a.b(aVar, premierAccessContentV3, fVar2.v(premierAccessAvailableFacilityAn != null ? premierAccessAvailableFacilityAn.a4() : null), (Entertainment) null, 4, (Object) null);
        } else if (premierAccessContentV3S instanceof FastPassNonStandardV3) {
            strA = C1959z.A((FastPassNonStandardV3) premierAccessContentV3S, c1717d.facilityLogic);
        }
        return new h(new BaseFastPassState(null, strA, null, 5, null), EnumC0267b.GET_FASTPASS_INFO);
    }

    public final a<h<BaseFastPassState>> c() {
        return new a() { // from class: x8.b
            @Override // Ka.a
            public final Object invoke() {
                return C1717d.d();
            }
        };
    }

    public final a<h<BaseFastPassState>> e(final List<String> entitlementIds) {
        C1346t.f(entitlementIds, "entitlementIds");
        return new a() { // from class: x8.c
            @Override // Ka.a
            public final Object invoke() {
                return C1717d.f(this.a, entitlementIds);
            }
        };
    }
}
