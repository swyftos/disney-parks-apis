package xz;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, d2 = {"Lxz/f;", "Lcom/disney/wdpro/commons/adapter/g;", "", "getViewType", "()I", "", "obj", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "name", "c", "locationLandArea", "a", "locationParkResort", "b", "state", "I", "e", "primaryStatus", "d", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class f implements com.disney.wdpro.commons.adapter.g {
    private final String locationLandArea;
    private final String locationParkResort;
    private final String name;
    private final String orderId;
    private final String primaryStatus;
    private final int state;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLocationLandArea() {
        return this.locationLandArea;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLocationParkResort() {
        return this.locationParkResort;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPrimaryStatus() {
        return this.primaryStatus;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(getClass(), obj.getClass())) {
            f fVar = (f) obj;
            if (this.state == fVar.state && Intrinsics.areEqual(this.orderId, fVar.orderId) && Intrinsics.areEqual(this.name, fVar.name) && Intrinsics.areEqual(this.locationLandArea, fVar.locationLandArea) && Intrinsics.areEqual(this.locationParkResort, fVar.locationParkResort)) {
                return true;
            }
        }
        return false;
    }

    public int getViewType() {
        return 2500;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.locationLandArea;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.locationParkResort;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.state) * 31;
        String str5 = this.primaryStatus;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
