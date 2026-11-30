package qr;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0097\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0014B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lqr/b;", "", "", "checkoutSectionStatus", "Lqr/c;", "contentElements", "", "reservationReferences", "<init>", "(Ljava/lang/String;Lqr/c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "setCheckoutSectionStatus", "(Ljava/lang/String;)V", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lqr/c;", "b", "()Lqr/c;", "setContentElements", "(Lqr/c;)V", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckoutDetails {
    private String checkoutSectionStatus;
    private final List<Object> reservationReferences;

    public CheckoutDetails() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getCheckoutSectionStatus() {
        return this.checkoutSectionStatus;
    }

    public c b() {
        return null;
    }

    public List<Object> c() {
        return this.reservationReferences;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutDetails)) {
            return false;
        }
        CheckoutDetails checkoutDetails = (CheckoutDetails) other;
        if (!Intrinsics.areEqual(getCheckoutSectionStatus(), checkoutDetails.getCheckoutSectionStatus())) {
            return false;
        }
        b();
        checkoutDetails.b();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(c(), checkoutDetails.c());
    }

    public int hashCode() {
        int iHashCode = getCheckoutSectionStatus() == null ? 0 : getCheckoutSectionStatus().hashCode();
        b();
        return (iHashCode * 961) + (c() != null ? c().hashCode() : 0);
    }

    public String toString() {
        String checkoutSectionStatus = getCheckoutSectionStatus();
        b();
        return "CheckoutDetails(checkoutSectionStatus=" + checkoutSectionStatus + ", contentElements=" + ((Object) null) + ", reservationReferences=" + c() + ")";
    }

    public CheckoutDetails(String str, c cVar, List<Object> list) {
        this.checkoutSectionStatus = str;
        this.reservationReferences = list;
    }

    public /* synthetic */ CheckoutDetails(String str, c cVar, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cVar, (i & 4) != 0 ? null : list);
    }
}
