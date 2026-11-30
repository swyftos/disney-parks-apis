package jl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.m, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Ljl/m;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "iconTitleDisplayModel", "Ljl/r;", "sectionDisplayModel", C4Constants.LogDomain.DEFAULT, "containerContentDescription", "<init>", "(Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;Ljl/r;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "()Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "b", "Ljl/r;", "()Ljl/r;", "c", "Ljava/lang/String;", "getContainerContentDescription", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PickupLocationDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final IconTitleDisplayModel iconTitleDisplayModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final SectionDisplayModel sectionDisplayModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String containerContentDescription;

    public PickupLocationDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, SectionDisplayModel sectionDisplayModel, String str) {
        Intrinsics.checkNotNullParameter(iconTitleDisplayModel, "iconTitleDisplayModel");
        Intrinsics.checkNotNullParameter(sectionDisplayModel, "sectionDisplayModel");
        this.iconTitleDisplayModel = iconTitleDisplayModel;
        this.sectionDisplayModel = sectionDisplayModel;
        this.containerContentDescription = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final IconTitleDisplayModel getIconTitleDisplayModel() {
        return this.iconTitleDisplayModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SectionDisplayModel getSectionDisplayModel() {
        return this.sectionDisplayModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupLocationDisplayModel)) {
            return false;
        }
        PickupLocationDisplayModel pickupLocationDisplayModel = (PickupLocationDisplayModel) other;
        return Intrinsics.areEqual(this.iconTitleDisplayModel, pickupLocationDisplayModel.iconTitleDisplayModel) && Intrinsics.areEqual(this.sectionDisplayModel, pickupLocationDisplayModel.sectionDisplayModel) && Intrinsics.areEqual(this.containerContentDescription, pickupLocationDisplayModel.containerContentDescription);
    }

    public int hashCode() {
        int iHashCode = ((this.iconTitleDisplayModel.hashCode() * 31) + this.sectionDisplayModel.hashCode()) * 31;
        String str = this.containerContentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PickupLocationDisplayModel(iconTitleDisplayModel=" + this.iconTitleDisplayModel + ", sectionDisplayModel=" + this.sectionDisplayModel + ", containerContentDescription=" + this.containerContentDescription + ")";
    }

    public /* synthetic */ PickupLocationDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, SectionDisplayModel sectionDisplayModel, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconTitleDisplayModel, sectionDisplayModel, (i & 4) != 0 ? null : str);
    }
}
