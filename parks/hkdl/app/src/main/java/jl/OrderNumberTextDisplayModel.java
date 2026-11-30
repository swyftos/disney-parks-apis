package jl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\f¨\u0006\u0018"}, d2 = {"Ljl/g;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "rightIconResId", "rightIconColorResId", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "I", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderNumberTextDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Integer rightIconResId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int rightIconColorResId;

    public OrderNumberTextDisplayModel(String str, Integer num, int i) {
        this.title = str;
        this.rightIconResId = num;
        this.rightIconColorResId = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getRightIconColorResId() {
        return this.rightIconColorResId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getRightIconResId() {
        return this.rightIconResId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderNumberTextDisplayModel)) {
            return false;
        }
        OrderNumberTextDisplayModel orderNumberTextDisplayModel = (OrderNumberTextDisplayModel) other;
        return Intrinsics.areEqual(this.title, orderNumberTextDisplayModel.title) && Intrinsics.areEqual(this.rightIconResId, orderNumberTextDisplayModel.rightIconResId) && this.rightIconColorResId == orderNumberTextDisplayModel.rightIconColorResId;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.rightIconResId;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.rightIconColorResId);
    }

    public String toString() {
        return "OrderNumberTextDisplayModel(title=" + this.title + ", rightIconResId=" + this.rightIconResId + ", rightIconColorResId=" + this.rightIconColorResId + ")";
    }

    public /* synthetic */ OrderNumberTextDisplayModel(String str, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? j70.c.hyperion_blue_actionable : i);
    }
}
