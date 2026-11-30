package tu;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zu.k0;
import zu.z;

/* JADX INFO: renamed from: hz.h0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lhz/h0;", "", "Lzu/k0;", "locationDetailCardModel", "Lzu/z;", "arrivalWindowsModel", "<init>", "(Lzu/k0;Lzu/z;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzu/k0;", "b", "()Lzu/k0;", "Lzu/z;", "a", "()Lzu/z;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderLocationCardModel {
    public static final int $stable = z.$stable | k0.$stable;
    private final z arrivalWindowsModel;
    private final k0 locationDetailCardModel;

    public MobileOrderLocationCardModel(k0 k0Var, z zVar) {
        Intrinsics.checkNotNullParameter(k0Var, "locationDetailCardModel");
        Intrinsics.checkNotNullParameter(zVar, "arrivalWindowsModel");
        this.locationDetailCardModel = k0Var;
        this.arrivalWindowsModel = zVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final z getArrivalWindowsModel() {
        return this.arrivalWindowsModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final k0 getLocationDetailCardModel() {
        return this.locationDetailCardModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderLocationCardModel)) {
            return false;
        }
        MobileOrderLocationCardModel mobileOrderLocationCardModel = (MobileOrderLocationCardModel) other;
        return Intrinsics.areEqual(this.locationDetailCardModel, mobileOrderLocationCardModel.locationDetailCardModel) && Intrinsics.areEqual(this.arrivalWindowsModel, mobileOrderLocationCardModel.arrivalWindowsModel);
    }

    public int hashCode() {
        return (this.locationDetailCardModel.hashCode() * 31) + this.arrivalWindowsModel.hashCode();
    }

    public String toString() {
        return "MobileOrderLocationCardModel(locationDetailCardModel=" + this.locationDetailCardModel + ", arrivalWindowsModel=" + this.arrivalWindowsModel + ")";
    }
}
