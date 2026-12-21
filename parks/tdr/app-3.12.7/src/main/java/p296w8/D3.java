package p296w8;

import C8.OtherTabContent;
import Ka.a;
import L7.N;
import Q7.f;
import com.google.android.gms.maps.model.LatLng;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p283v8.i;
import p311xa.C5738p0;
import p335z8.O;

/* JADX INFO: compiled from: OtherTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lw8/D3;", "", "LQ7/f;", "facilityLogic", "<init>", "(LQ7/f;)V", "", "isInPark", "LL7/N;", "parkType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "displaySize", "Lkotlin/Function0;", "Lv8/i;", "LC8/F;", "c", "(ZLL7/N;Lcom/google/android/gms/maps/model/LatLng;I)LKa/a;", "requestSize", "e", "(I)LKa/a;", "a", "LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    public D3(f facilityLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i d(boolean z10, N n10, D3 d10, LatLng latLng, int i10) {
        return new i(new OtherTabContent(null, (!z10 || n10 == null) ? C4423q.k() : C5738p0.Q(d10.facilityLogic.J(n10), latLng.f29389a, latLng.f29390b), i10, null, false, latLng, 25, null), O.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i f(int i10) {
        return new i(new OtherTabContent(null, null, i10, null, false, null, 59, null), O.MORE);
    }

    public final a<i<OtherTabContent>> c(final boolean isInPark, final N parkType, final LatLng latLng, final int displaySize) {
        C4448t.f(latLng, "latLng");
        return new a() { // from class: w8.C3
            @Override // Ka.a
            public final Object invoke() {
                return D3.d(isInPark, parkType, this, latLng, displaySize);
            }
        };
    }

    public final a<i<OtherTabContent>> e(final int requestSize) {
        return new a() { // from class: w8.B3
            @Override // Ka.a
            public final Object invoke() {
                return D3.f(requestSize);
            }
        };
    }
}
