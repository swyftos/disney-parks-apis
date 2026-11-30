package tu;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hz.c0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004¨\u0006\u001c"}, d2 = {"Lhz/c0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "Ltu/n;", "headerModel", "Ltu/n;", "b", "()Ltu/n;", "", "Lhz/h0;", "locations", "Ljava/util/List;", "c", "()Ljava/util/List;", "emptyListMessage", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderListSectionModel {
    private final String emptyListMessage;
    private final n headerModel;
    private final String id;
    private final List<MobileOrderLocationCardModel> locations;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEmptyListMessage() {
        return this.emptyListMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final n getHeaderModel() {
        return this.headerModel;
    }

    public final List<MobileOrderLocationCardModel> c() {
        return this.locations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderListSectionModel)) {
            return false;
        }
        MobileOrderListSectionModel mobileOrderListSectionModel = (MobileOrderListSectionModel) other;
        return Intrinsics.areEqual(this.id, mobileOrderListSectionModel.id) && Intrinsics.areEqual(this.headerModel, mobileOrderListSectionModel.headerModel) && Intrinsics.areEqual(this.locations, mobileOrderListSectionModel.locations) && Intrinsics.areEqual(this.emptyListMessage, mobileOrderListSectionModel.emptyListMessage);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.headerModel.hashCode()) * 31) + this.locations.hashCode()) * 31) + this.emptyListMessage.hashCode();
    }

    public String toString() {
        return "MobileOrderListSectionModel(id=" + this.id + ", headerModel=" + this.headerModel + ", locations=" + this.locations + ", emptyListMessage=" + this.emptyListMessage + ")";
    }
}
