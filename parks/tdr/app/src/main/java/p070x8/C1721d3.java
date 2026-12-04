package p070x8;

import A8.O;
import D8.OtherTabContent;
import Ka.a;
import O7.N;
import T7.f;
import U7.C1939o0;
import com.google.android.gms.maps.model.LatLng;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;

/* JADX INFO: renamed from: x8.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lx8/d3;", "", "LT7/f;", "facilityLogic", "<init>", "(LT7/f;)V", "", "isInPark", "LO7/N;", "parkType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "displaySize", "Lkotlin/Function0;", "Lw8/h;", "LD8/E;", "c", "(ZLO7/N;Lcom/google/android/gms/maps/model/LatLng;I)LKa/a;", "requestSize", "e", "(I)LKa/a;", "a", "LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1721d3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    public C1721d3(f facilityLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h d(boolean z, N n, C1721d3 c1721d3, LatLng latLng, int i) {
        return new h(new OtherTabContent(null, (!z || n == null) ? C1321q.k() : C1939o0.Q(c1721d3.facilityLogic.H(n), latLng.a, latLng.b), i, null, false, latLng, 25, null), O.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h f(int i) {
        return new h(new OtherTabContent(null, null, i, null, false, null, 59, null), O.MORE);
    }

    public final a<h<OtherTabContent>> c(final boolean isInPark, final N parkType, final LatLng latLng, final int displaySize) {
        C1346t.f(latLng, "latLng");
        return new a() { // from class: x8.c3
            @Override // Ka.a
            public final Object invoke() {
                return C1721d3.d(isInPark, parkType, this, latLng, displaySize);
            }
        };
    }

    public final a<h<OtherTabContent>> e(final int requestSize) {
        return new a() { // from class: x8.b3
            @Override // Ka.a
            public final Object invoke() {
                return C1721d3.f(requestSize);
            }
        };
    }
}
