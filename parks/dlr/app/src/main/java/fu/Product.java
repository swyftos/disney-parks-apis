package fu;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.x, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003).\u0016J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lfu/x;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "xbandId", "Ljava/lang/String;", "j", "externalNumber", "e", "displayExternalNumber", "d", "Ljava/time/LocalDateTime;", "assignmentDateTime", "Ljava/time/LocalDateTime;", "a", "()Ljava/time/LocalDateTime;", "createdDate", "getCreatedDate", "Lfu/x$c;", "status", "Lfu/x$c;", "i", "()Lfu/x$c;", "publicId", "getPublicId", "Lfu/x$b;", "secondaryState", "Lfu/x$b;", "h", "()Lfu/x$b;", "Lfu/x$a;", "category", "Lfu/x$a;", "c", "()Lfu/x$a;", "Lfu/a;", "associatedGuest", "Lfu/a;", "b", "()Lfu/a;", "Lfu/s;", "imageAssets", "Lfu/s;", "f", "()Lfu/s;", "Lfu/y;", "productMetaData", "Lfu/y;", "g", "()Lfu/y;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Product {

    @Nullable
    private final LocalDateTime assignmentDateTime;

    @Nullable
    private final AbbreviatedGuest associatedGuest;

    @Nullable
    private final a category;

    @Nullable
    private final LocalDateTime createdDate;

    @Nullable
    private final String displayExternalNumber;

    @Nullable
    private final String externalNumber;

    @Nullable
    private final ImageAssets imageAssets;

    @Nullable
    private final ProductMetaData productMetaData;

    @Nullable
    private final String publicId;

    @Nullable
    private final b secondaryState;

    @Nullable
    private final c status;

    @Nullable
    private final String xbandId;

    /* JADX INFO: renamed from: fu.x$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lfu/x$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "BAND", "BAND_PLUS", "CARD", "CAST_CARD", "OTHER", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: fu.x$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lfu/x$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "DAMAGED", "RECALL", "KEEPSAKE", "LOST_IN_DELIVERY", "GUEST_LOST_OR_STOLEN", "INVENTORY", "TRANSFER_READY", "BUSINESS_NEED", "REPLACEMENT", "TRANSFER", "EXTERNAL_TRANSFER", "ORIGINAL", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: fu.x$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lfu/x$c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "INACTIVE", "VOID", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c {
        ACTIVE,
        INACTIVE,
        VOID;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final LocalDateTime getAssignmentDateTime() {
        return this.assignmentDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final AbbreviatedGuest getAssociatedGuest() {
        return this.associatedGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDisplayExternalNumber() {
        return this.displayExternalNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        return Intrinsics.areEqual(this.xbandId, product.xbandId) && Intrinsics.areEqual(this.externalNumber, product.externalNumber) && Intrinsics.areEqual(this.displayExternalNumber, product.displayExternalNumber) && Intrinsics.areEqual(this.assignmentDateTime, product.assignmentDateTime) && Intrinsics.areEqual(this.createdDate, product.createdDate) && this.status == product.status && Intrinsics.areEqual(this.publicId, product.publicId) && this.secondaryState == product.secondaryState && this.category == product.category && Intrinsics.areEqual(this.associatedGuest, product.associatedGuest) && Intrinsics.areEqual(this.imageAssets, product.imageAssets) && Intrinsics.areEqual(this.productMetaData, product.productMetaData);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final ImageAssets getImageAssets() {
        return this.imageAssets;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final ProductMetaData getProductMetaData() {
        return this.productMetaData;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final b getSecondaryState() {
        return this.secondaryState;
    }

    public int hashCode() {
        String str = this.xbandId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.externalNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayExternalNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalDateTime localDateTime = this.assignmentDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.createdDate;
        int iHashCode5 = (iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        c cVar = this.status;
        int iHashCode6 = (iHashCode5 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str4 = this.publicId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        b bVar = this.secondaryState;
        int iHashCode8 = (iHashCode7 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        a aVar = this.category;
        int iHashCode9 = (iHashCode8 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        AbbreviatedGuest abbreviatedGuest = this.associatedGuest;
        int iHashCode10 = (iHashCode9 + (abbreviatedGuest == null ? 0 : abbreviatedGuest.hashCode())) * 31;
        ImageAssets imageAssets = this.imageAssets;
        int iHashCode11 = (iHashCode10 + (imageAssets == null ? 0 : imageAssets.hashCode())) * 31;
        ProductMetaData productMetaData = this.productMetaData;
        return iHashCode11 + (productMetaData != null ? productMetaData.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final c getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getXbandId() {
        return this.xbandId;
    }

    @NotNull
    public String toString() {
        return "Product(xbandId=" + this.xbandId + ", externalNumber=" + this.externalNumber + ", displayExternalNumber=" + this.displayExternalNumber + ", assignmentDateTime=" + this.assignmentDateTime + ", createdDate=" + this.createdDate + ", status=" + this.status + ", publicId=" + this.publicId + ", secondaryState=" + this.secondaryState + ", category=" + this.category + ", associatedGuest=" + this.associatedGuest + ", imageAssets=" + this.imageAssets + ", productMetaData=" + this.productMetaData + ")";
    }
}
