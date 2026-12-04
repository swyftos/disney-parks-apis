package D8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.E, reason: from toString */
/* JADX INFO: compiled from: OtherTabContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u0019\u0010\u001dR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u0014\"\u0004\b%\u0010&R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010/\u001a\u0004\b'\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"LD8/E;", "Lw8/j;", "Lw8/t;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "allServiceSpots", "", "displaySize", "serviceSpots", "", "isShowFooter", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "<init>", "(Lw8/t;Ljava/util/List;ILjava/util/List;ZLcom/google/android/gms/maps/model/LatLng;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "e", "()Lw8/t;", "(Lw8/t;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "c", "I", "i", "(I)V", "d", "f", "k", "Z", "g", "()Z", "l", "(Z)V", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "j", "(Lcom/google/android/gms/maps/model/LatLng;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class OtherTabContent implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private List<? extends ServiceSpot> allServiceSpots;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private int displaySize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private List<? extends ServiceSpot> serviceSpots;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private boolean isShowFooter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private LatLng latLng;

    public OtherTabContent() {
        this(null, null, 0, null, false, null, 63, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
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
        return C1346t.a(this.requestStatus, otherTabContent.requestStatus) && C1346t.a(this.allServiceSpots, otherTabContent.allServiceSpots) && this.displaySize == otherTabContent.displaySize && C1346t.a(this.serviceSpots, otherTabContent.serviceSpots) && this.isShowFooter == otherTabContent.isShowFooter && C1346t.a(this.latLng, otherTabContent.latLng);
    }

    public final List<ServiceSpot> f() {
        return this.serviceSpots;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsShowFooter() {
        return this.isShowFooter;
    }

    public final void h(List<? extends ServiceSpot> list) {
        C1346t.f(list, "<set-?>");
        this.allServiceSpots = list;
    }

    public int hashCode() {
        return (((((((((this.requestStatus.hashCode() * 31) + this.allServiceSpots.hashCode()) * 31) + Integer.hashCode(this.displaySize)) * 31) + this.serviceSpots.hashCode()) * 31) + Boolean.hashCode(this.isShowFooter)) * 31) + this.latLng.hashCode();
    }

    public final void i(int i) {
        this.displaySize = i;
    }

    public final void j(LatLng latLng) {
        C1346t.f(latLng, "<set-?>");
        this.latLng = latLng;
    }

    public final void k(List<? extends ServiceSpot> list) {
        C1346t.f(list, "<set-?>");
        this.serviceSpots = list;
    }

    public final void l(boolean z) {
        this.isShowFooter = z;
    }

    public String toString() {
        return "OtherTabContent(requestStatus=" + this.requestStatus + ", allServiceSpots=" + this.allServiceSpots + ", displaySize=" + this.displaySize + ", serviceSpots=" + this.serviceSpots + ", isShowFooter=" + this.isShowFooter + ", latLng=" + this.latLng + ")";
    }

    public OtherTabContent(RequestStatus requestStatus, List<? extends ServiceSpot> allServiceSpots, int i, List<? extends ServiceSpot> serviceSpots, boolean z, LatLng latLng) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(allServiceSpots, "allServiceSpots");
        C1346t.f(serviceSpots, "serviceSpots");
        C1346t.f(latLng, "latLng");
        this.requestStatus = requestStatus;
        this.allServiceSpots = allServiceSpots;
        this.displaySize = i;
        this.serviceSpots = serviceSpots;
        this.isShowFooter = z;
        this.latLng = latLng;
    }

    public /* synthetic */ OtherTabContent(RequestStatus requestStatus, List list, int i, List list2, boolean z, LatLng latLng, int i2, C1338k c1338k) {
        this((i2 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i2 & 2) != 0 ? C1321q.k() : list, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? C1321q.k() : list2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? new LatLng(0.0d, 0.0d) : latLng);
    }
}
