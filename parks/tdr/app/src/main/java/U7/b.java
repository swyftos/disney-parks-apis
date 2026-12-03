package U7;

import O7.C0;
import i8.c;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FastPassStandExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "LP7/a;", "facility", "LU7/c;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;LP7/a;)LU7/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B {

    /* JADX INFO: compiled from: FastPassStandExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[C0.values().length];
            try {
                iArr[C0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final c a(FastPassStandardV2 fastPassStandardV2, P7.a aVar) {
        C1346t.f(fastPassStandardV2, "<this>");
        C0 c0En = fastPassStandardV2.en();
        if ((c0En == null ? -1 : a.a[c0En.ordinal()]) == 1) {
            return c.A.a(fastPassStandardV2, aVar);
        }
        FastPassAvailableFacility fastPassAvailableFacilityZm = fastPassStandardV2.Zm();
        if (fastPassAvailableFacilityZm == null || fastPassAvailableFacilityZm.a6() == null) {
            return null;
        }
        return q.A.a(fastPassStandardV2, aVar);
    }
}
