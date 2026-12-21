package p311xa;

import L7.H;
import L7.y0;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ServiceSpotExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)Z", "canMakeOnlineReservation", "LL7/y0;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)LL7/y0;", "reservationSiteId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class U0 {

    /* JADX INFO: compiled from: ServiceSpotExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60595a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.RESTAURANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.BBQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.SHOW_RESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60595a = iArr;
        }
    }

    public static final boolean a(ServiceSpot serviceSpot) {
        C4448t.f(serviceSpot, "<this>");
        return serviceSpot.Jn() != null;
    }

    public static final y0 b(ServiceSpot serviceSpot) {
        C4448t.f(serviceSpot, "<this>");
        H hJn = serviceSpot.Jn();
        int i10 = hJn == null ? -1 : a.f60595a[hJn.ordinal()];
        if (i10 == 1) {
            return y0.TVC2_RES_RESTAURANT;
        }
        if (i10 == 2) {
            return y0.TVC2_RES_BBQ;
        }
        if (i10 != 3) {
            return null;
        }
        return y0.TVC2_RES_SHOWRESTAURANT;
    }
}
