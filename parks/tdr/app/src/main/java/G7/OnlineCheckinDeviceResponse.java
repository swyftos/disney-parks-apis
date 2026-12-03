package G7;

import O7.OnlineCheckinDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.k, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinDeviceResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"LG7/k;", "", "", "LO7/B;", "devices", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "setDevices", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinDeviceResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("devices")
    private List<OnlineCheckinDevice> devices;

    /* JADX WARN: Illegal instructions before constructor call */
    public OnlineCheckinDeviceResponse() {
        List list = null;
        this(list, 1, list);
    }

    public final List<OnlineCheckinDevice> a() {
        return this.devices;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnlineCheckinDeviceResponse) && kotlin.jvm.internal.t.a(this.devices, ((OnlineCheckinDeviceResponse) other).devices);
    }

    public int hashCode() {
        return this.devices.hashCode();
    }

    public String toString() {
        return "OnlineCheckinDeviceResponse(devices=" + this.devices + ")";
    }

    public OnlineCheckinDeviceResponse(List<OnlineCheckinDevice> list) {
        kotlin.jvm.internal.t.f(list, "devices");
        this.devices = list;
    }

    public /* synthetic */ OnlineCheckinDeviceResponse(List list, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? kotlin.collections.q.k() : list);
    }
}
