package C8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.F, reason: from toString */
/* JADX INFO: compiled from: OtherTabContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u0019\u0010\u001dR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u0014\"\u0004\b%\u0010&R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010/\u001a\u0004\b'\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"LC8/F;", "Lv8/k;", "Lv8/u;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "allServiceSpots", "", "displaySize", "serviceSpots", "", "isShowFooter", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "<init>", "(Lv8/u;Ljava/util/List;ILjava/util/List;ZLcom/google/android/gms/maps/model/LatLng;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "e", "()Lv8/u;", "(Lv8/u;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "c", "I", "i", "(I)V", "d", "f", "k", "Z", "g", "()Z", "l", "(Z)V", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "j", "(Lcom/google/android/gms/maps/model/LatLng;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtherTabContent implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends ServiceSpot> allServiceSpots;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int displaySize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends ServiceSpot> serviceSpots;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isShowFooter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private LatLng latLng;

    public OtherTabContent() {
        this(null, null, 0, null, false, null, 63, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final List<ServiceSpot> b() {
        return this.allServiceSpots;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDisplaySize() {
        return this.displaySize;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LatLng getLatLng() {
        return this.latLng;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtherTabContent)) {
            return false;
        }
        OtherTabContent otherTabContent = (OtherTabContent) other;
        return C4448t.a(this.requestStatus, otherTabContent.requestStatus) && C4448t.a(this.allServiceSpots, otherTabContent.allServiceSpots) && this.displaySize == otherTabContent.displaySize && C4448t.a(this.serviceSpots, otherTabContent.serviceSpots) && this.isShowFooter == otherTabContent.isShowFooter && C4448t.a(this.latLng, otherTabContent.latLng);
    }

    public final List<ServiceSpot> f() {
        return this.serviceSpots;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsShowFooter() {
        return this.isShowFooter;
    }

    public final void h(List<? extends ServiceSpot> list) {
        C4448t.f(list, "<set-?>");
        this.allServiceSpots = list;
    }

    public int hashCode() {
        return (((((((((this.requestStatus.hashCode() * 31) + this.allServiceSpots.hashCode()) * 31) + Integer.hashCode(this.displaySize)) * 31) + this.serviceSpots.hashCode()) * 31) + Boolean.hashCode(this.isShowFooter)) * 31) + this.latLng.hashCode();
    }

    public final void i(int i10) {
        this.displaySize = i10;
    }

    public final void j(LatLng latLng) {
        C4448t.f(latLng, "<set-?>");
        this.latLng = latLng;
    }

    public final void k(List<? extends ServiceSpot> list) {
        C4448t.f(list, "<set-?>");
        this.serviceSpots = list;
    }

    public final void l(boolean z10) {
        this.isShowFooter = z10;
    }

    public String toString() {
        return "OtherTabContent(requestStatus=" + this.requestStatus + ", allServiceSpots=" + this.allServiceSpots + ", displaySize=" + this.displaySize + ", serviceSpots=" + this.serviceSpots + ", isShowFooter=" + this.isShowFooter + ", latLng=" + this.latLng + ")";
    }

    public OtherTabContent(RequestStatus requestStatus, List<? extends ServiceSpot> allServiceSpots, int i10, List<? extends ServiceSpot> serviceSpots, boolean z10, LatLng latLng) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(allServiceSpots, "allServiceSpots");
        C4448t.f(serviceSpots, "serviceSpots");
        C4448t.f(latLng, "latLng");
        this.requestStatus = requestStatus;
        this.allServiceSpots = allServiceSpots;
        this.displaySize = i10;
        this.serviceSpots = serviceSpots;
        this.isShowFooter = z10;
        this.latLng = latLng;
    }

    public /* synthetic */ OtherTabContent(RequestStatus requestStatus, List list, int i10, List list2, boolean z10, LatLng latLng, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i11 & 2) != 0 ? C4423q.k() : list, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? C4423q.k() : list2, (i11 & 16) != 0 ? false : z10, (i11 & 32) != 0 ? new LatLng(0.0d, 0.0d) : latLng);
    }
}
