package fu;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lfu/c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", StringUtils.EMPTY, "Lfu/a;", "guests", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lfu/y;", "productMetaData", "Lfu/y;", "b", "()Lfu/y;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AssignableGuestResponse {

    @Nullable
    private final List<AbbreviatedGuest> guests;

    @Nullable
    private final ProductMetaData productMetaData;

    @Nullable
    public final List<AbbreviatedGuest> a() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ProductMetaData getProductMetaData() {
        return this.productMetaData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssignableGuestResponse)) {
            return false;
        }
        AssignableGuestResponse assignableGuestResponse = (AssignableGuestResponse) other;
        return Intrinsics.areEqual(this.guests, assignableGuestResponse.guests) && Intrinsics.areEqual(this.productMetaData, assignableGuestResponse.productMetaData);
    }

    public int hashCode() {
        List<AbbreviatedGuest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ProductMetaData productMetaData = this.productMetaData;
        return iHashCode + (productMetaData != null ? productMetaData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssignableGuestResponse(guests=" + this.guests + ", productMetaData=" + this.productMetaData + ")";
    }
}
