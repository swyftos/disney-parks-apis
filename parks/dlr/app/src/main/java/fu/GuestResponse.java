package fu;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.q, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lfu/q;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lfu/l;", "activeGuest", "Lfu/l;", "a", "()Lfu/l;", StringUtils.EMPTY, "managedGuests", "Ljava/util/List;", "c", "()Ljava/util/List;", "linkedGuests", "b", "Lfu/s;", "imageAssets", "Lfu/s;", "getImageAssets", "()Lfu/s;", "Lfu/y;", "productMetaData", "Lfu/y;", "getProductMetaData", "()Lfu/y;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestResponse {

    @Nullable
    private final Guest activeGuest;

    @Nullable
    private final ImageAssets imageAssets;

    @Nullable
    private final List<Guest> linkedGuests;

    @Nullable
    private final List<Guest> managedGuests;

    @Nullable
    private final ProductMetaData productMetaData;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Guest getActiveGuest() {
        return this.activeGuest;
    }

    @Nullable
    public final List<Guest> b() {
        return this.linkedGuests;
    }

    @Nullable
    public final List<Guest> c() {
        return this.managedGuests;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestResponse)) {
            return false;
        }
        GuestResponse guestResponse = (GuestResponse) other;
        return Intrinsics.areEqual(this.activeGuest, guestResponse.activeGuest) && Intrinsics.areEqual(this.managedGuests, guestResponse.managedGuests) && Intrinsics.areEqual(this.linkedGuests, guestResponse.linkedGuests) && Intrinsics.areEqual(this.imageAssets, guestResponse.imageAssets) && Intrinsics.areEqual(this.productMetaData, guestResponse.productMetaData);
    }

    public int hashCode() {
        Guest guest = this.activeGuest;
        int iHashCode = (guest == null ? 0 : guest.hashCode()) * 31;
        List<Guest> list = this.managedGuests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Guest> list2 = this.linkedGuests;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ImageAssets imageAssets = this.imageAssets;
        int iHashCode4 = (iHashCode3 + (imageAssets == null ? 0 : imageAssets.hashCode())) * 31;
        ProductMetaData productMetaData = this.productMetaData;
        return iHashCode4 + (productMetaData != null ? productMetaData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestResponse(activeGuest=" + this.activeGuest + ", managedGuests=" + this.managedGuests + ", linkedGuests=" + this.linkedGuests + ", imageAssets=" + this.imageAssets + ", productMetaData=" + this.productMetaData + ")";
    }
}
