package U7;

import O7.H;
import O7.y0;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ServiceSpotExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)Z", "canMakeOnlineReservation", "LO7/y0;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)LO7/y0;", "reservationSiteId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class S0 {

    /* JADX INFO: compiled from: ServiceSpotExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final boolean a(ServiceSpot serviceSpot) {
        C1346t.f(serviceSpot, "<this>");
        return serviceSpot.dn() != null;
    }

    public static final y0 b(ServiceSpot serviceSpot) {
        C1346t.f(serviceSpot, "<this>");
        H hDn = serviceSpot.dn();
        int i = hDn == null ? -1 : a.a[hDn.ordinal()];
        if (i == 1) {
            return y0.c;
        }
        if (i == 2) {
            return y0.i;
        }
        if (i != 3) {
            return null;
        }
        return y0.d;
    }
}
