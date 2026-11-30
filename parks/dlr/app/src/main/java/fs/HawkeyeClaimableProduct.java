package fs;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fs.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b!\u0010\u001d¨\u0006\""}, d2 = {"Lfs/a;", StringUtils.EMPTY, StringUtils.EMPTY, "swid", "externalNumber", "displayExternalNumber", "productId", StringUtils.EMPTY, "isClaimable", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "mediaType", "isSupportedMediaType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;Z)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "a", "d", "Z", "f", "()Z", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "c", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "g", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeClaimableProduct {

    @NotNull
    private final String displayExternalNumber;

    @NotNull
    private final String externalNumber;
    private final boolean isClaimable;
    private final boolean isSupportedMediaType;

    @Nullable
    private final HawkeyeGuestProduct.b mediaType;

    @NotNull
    private final String productId;

    @NotNull
    private final String swid;

    public HawkeyeClaimableProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @Nullable HawkeyeGuestProduct.b bVar, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(str2, "externalNumber");
        Intrinsics.checkNotNullParameter(str3, "displayExternalNumber");
        Intrinsics.checkNotNullParameter(str4, "productId");
        this.swid = str;
        this.externalNumber = str2;
        this.displayExternalNumber = str3;
        this.productId = str4;
        this.isClaimable = z;
        this.mediaType = bVar;
        this.isSupportedMediaType = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayExternalNumber() {
        return this.displayExternalNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeGuestProduct.b getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeClaimableProduct)) {
            return false;
        }
        HawkeyeClaimableProduct hawkeyeClaimableProduct = (HawkeyeClaimableProduct) other;
        return Intrinsics.areEqual(this.swid, hawkeyeClaimableProduct.swid) && Intrinsics.areEqual(this.externalNumber, hawkeyeClaimableProduct.externalNumber) && Intrinsics.areEqual(this.displayExternalNumber, hawkeyeClaimableProduct.displayExternalNumber) && Intrinsics.areEqual(this.productId, hawkeyeClaimableProduct.productId) && this.isClaimable == hawkeyeClaimableProduct.isClaimable && this.mediaType == hawkeyeClaimableProduct.mediaType && this.isSupportedMediaType == hawkeyeClaimableProduct.isSupportedMediaType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsClaimable() {
        return this.isClaimable;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsSupportedMediaType() {
        return this.isSupportedMediaType;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.swid.hashCode() * 31) + this.externalNumber.hashCode()) * 31) + this.displayExternalNumber.hashCode()) * 31) + this.productId.hashCode()) * 31) + Boolean.hashCode(this.isClaimable)) * 31;
        HawkeyeGuestProduct.b bVar = this.mediaType;
        return ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31) + Boolean.hashCode(this.isSupportedMediaType);
    }

    @NotNull
    public String toString() {
        return "HawkeyeClaimableProduct(swid=" + this.swid + ", externalNumber=" + this.externalNumber + ", displayExternalNumber=" + this.displayExternalNumber + ", productId=" + this.productId + ", isClaimable=" + this.isClaimable + ", mediaType=" + this.mediaType + ", isSupportedMediaType=" + this.isSupportedMediaType + ")";
    }
}
