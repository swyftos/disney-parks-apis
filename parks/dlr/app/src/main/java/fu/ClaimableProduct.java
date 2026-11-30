package fu;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0014,(J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010*\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010.\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-¨\u00060"}, d2 = {"Lfu/d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "mediaIdType", "Ljava/lang/String;", "getMediaIdType", "xbandId", "getXbandId", "externalNumber", "d", "displayExternalNumber", "c", "swid", "f", "publicId", "getPublicId", "productId", "e", "Lfu/d$c;", "state", "Lfu/d$c;", "getState", "()Lfu/d$c;", "Lfu/d$b;", "secondaryState", "Lfu/d$b;", "getSecondaryState", "()Lfu/d$b;", "Lfu/d$a;", "category", "Lfu/d$a;", "a", "()Lfu/d$a;", "claimable", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "isSupportedMediaType", "g", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClaimableProduct {

    @Nullable
    private final a category;

    @Nullable
    private final Boolean claimable;

    @Nullable
    private final String displayExternalNumber;

    @Nullable
    private final String externalNumber;

    @Nullable
    private final Boolean isSupportedMediaType;

    @Nullable
    private final String mediaIdType;

    @Nullable
    private final String productId;

    @Nullable
    private final String publicId;

    @Nullable
    private final b secondaryState;

    @Nullable
    private final c state;

    @Nullable
    private final String swid;

    @Nullable
    private final String xbandId;

    /* JADX INFO: renamed from: fu.d$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lfu/d$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "BAND", "BAND_PLUS", "CARD", "CAST_CARD", "OTHER", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        BAND,
        BAND_PLUS,
        CARD,
        CAST_CARD,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: fu.d$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lfu/d$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "DAMAGED", "RECALL", "KEEPSAKE", "LOST_IN_DELIVERY", "GUEST_LOST_OR_STOLEN", "INVENTORY", "TRANSFER_READY", "BUSINESS_NEED", "REPLACEMENT", "TRANSFER", "EXTERNAL_TRANSFER", "ORIGINAL", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        DAMAGED,
        RECALL,
        KEEPSAKE,
        LOST_IN_DELIVERY,
        GUEST_LOST_OR_STOLEN,
        INVENTORY,
        TRANSFER_READY,
        BUSINESS_NEED,
        REPLACEMENT,
        TRANSFER,
        EXTERNAL_TRANSFER,
        ORIGINAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: fu.d$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lfu/d$c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "INACTIVE", "GUEST_LOST_OR_STOLEN", "VOID", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c {
        ACTIVE,
        INACTIVE,
        GUEST_LOST_OR_STOLEN,
        VOID;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getClaimable() {
        return this.claimable;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDisplayExternalNumber() {
        return this.displayExternalNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClaimableProduct)) {
            return false;
        }
        ClaimableProduct claimableProduct = (ClaimableProduct) other;
        return Intrinsics.areEqual(this.mediaIdType, claimableProduct.mediaIdType) && Intrinsics.areEqual(this.xbandId, claimableProduct.xbandId) && Intrinsics.areEqual(this.externalNumber, claimableProduct.externalNumber) && Intrinsics.areEqual(this.displayExternalNumber, claimableProduct.displayExternalNumber) && Intrinsics.areEqual(this.swid, claimableProduct.swid) && Intrinsics.areEqual(this.publicId, claimableProduct.publicId) && Intrinsics.areEqual(this.productId, claimableProduct.productId) && this.state == claimableProduct.state && this.secondaryState == claimableProduct.secondaryState && this.category == claimableProduct.category && Intrinsics.areEqual(this.claimable, claimableProduct.claimable) && Intrinsics.areEqual(this.isSupportedMediaType, claimableProduct.isSupportedMediaType);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsSupportedMediaType() {
        return this.isSupportedMediaType;
    }

    public int hashCode() {
        String str = this.mediaIdType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.xbandId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.externalNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayExternalNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.swid;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.publicId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.productId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        c cVar = this.state;
        int iHashCode8 = (iHashCode7 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        b bVar = this.secondaryState;
        int iHashCode9 = (iHashCode8 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        a aVar = this.category;
        int iHashCode10 = (iHashCode9 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Boolean bool = this.claimable;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isSupportedMediaType;
        return iHashCode11 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClaimableProduct(mediaIdType=" + this.mediaIdType + ", xbandId=" + this.xbandId + ", externalNumber=" + this.externalNumber + ", displayExternalNumber=" + this.displayExternalNumber + ", swid=" + this.swid + ", publicId=" + this.publicId + ", productId=" + this.productId + ", state=" + this.state + ", secondaryState=" + this.secondaryState + ", category=" + this.category + ", claimable=" + this.claimable + ", isSupportedMediaType=" + this.isSupportedMediaType + ")";
    }
}
