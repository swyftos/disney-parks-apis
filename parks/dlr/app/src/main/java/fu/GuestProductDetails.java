package fu;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.o, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003$\u0015\u000fJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0004R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010\u0004R\u0019\u0010/\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u0014\u001a\u0004\b0\u0010\u0004R\u0019\u00102\u001a\u0004\u0018\u0001018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010<\u001a\u0004\u0018\u00010;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010A\u001a\u0004\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lfu/o;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDateTime;", "assignmentDateTime", "Ljava/time/LocalDateTime;", "a", "()Ljava/time/LocalDateTime;", "createDate", "getCreateDate", "externalNumber", "Ljava/lang/String;", "c", "displayExternalNumber", "getDisplayExternalNumber", "publicId", "f", "productId", "getProductId", "Lfu/o$b;", "secondaryState", "Lfu/o$b;", "g", "()Lfu/o$b;", "Lfu/a;", "associatedGuest", "Lfu/a;", "b", "()Lfu/a;", "Lfu/o$c;", "state", "Lfu/o$c;", "h", "()Lfu/o$c;", "xbandId", "i", "xbandOwnerId", "getXbandOwnerId", "firmwareChangeLog", "getFirmwareChangeLog", "Lfu/o$a;", "category", "Lfu/o$a;", "getCategory", "()Lfu/o$a;", "Lfu/s;", "image", "Lfu/s;", "getImage", "()Lfu/s;", "Lfu/y;", "productMetaData", "Lfu/y;", "e", "()Lfu/y;", "Lfu/t;", "imdmState", "Lfu/t;", "d", "()Lfu/t;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestProductDetails {

    @Nullable
    private final LocalDateTime assignmentDateTime;

    @Nullable
    private final AbbreviatedGuest associatedGuest;

    @Nullable
    private final a category;

    @Nullable
    private final LocalDateTime createDate;

    @Nullable
    private final String displayExternalNumber;

    @Nullable
    private final String externalNumber;

    @Nullable
    private final String firmwareChangeLog;

    @Nullable
    private final ImageAssets image;

    @Nullable
    private final InteractiveMediaDeviceState imdmState;

    @Nullable
    private final String productId;

    @Nullable
    private final ProductMetaData productMetaData;

    @Nullable
    private final String publicId;

    @Nullable
    private final b secondaryState;

    @Nullable
    private final c state;

    @Nullable
    private final String xbandId;

    @Nullable
    private final String xbandOwnerId;

    /* JADX INFO: renamed from: fu.o$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lfu/o$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "BAND", "BAND_PLUS", "CARD", "CAST_CARD", "OTHER", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: fu.o$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lfu/o$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "DAMAGED", "RECALL", "KEEPSAKE", "LOST_IN_DELIVERY", "GUEST_LOST_OR_STOLEN", "INVENTORY", "TRANSFER_READY", "BUSINESS_NEED", "REPLACEMENT", "TRANSFER", "EXTERNAL_TRANSFER", "ORIGINAL", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: fu.o$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lfu/o$c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "INACTIVE", "VOID", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public final String getExternalNumber() {
        return this.externalNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final InteractiveMediaDeviceState getImdmState() {
        return this.imdmState;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ProductMetaData getProductMetaData() {
        return this.productMetaData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestProductDetails)) {
            return false;
        }
        GuestProductDetails guestProductDetails = (GuestProductDetails) other;
        return Intrinsics.areEqual(this.assignmentDateTime, guestProductDetails.assignmentDateTime) && Intrinsics.areEqual(this.createDate, guestProductDetails.createDate) && Intrinsics.areEqual(this.externalNumber, guestProductDetails.externalNumber) && Intrinsics.areEqual(this.displayExternalNumber, guestProductDetails.displayExternalNumber) && Intrinsics.areEqual(this.publicId, guestProductDetails.publicId) && Intrinsics.areEqual(this.productId, guestProductDetails.productId) && this.secondaryState == guestProductDetails.secondaryState && Intrinsics.areEqual(this.associatedGuest, guestProductDetails.associatedGuest) && this.state == guestProductDetails.state && Intrinsics.areEqual(this.xbandId, guestProductDetails.xbandId) && Intrinsics.areEqual(this.xbandOwnerId, guestProductDetails.xbandOwnerId) && Intrinsics.areEqual(this.firmwareChangeLog, guestProductDetails.firmwareChangeLog) && this.category == guestProductDetails.category && Intrinsics.areEqual(this.image, guestProductDetails.image) && Intrinsics.areEqual(this.productMetaData, guestProductDetails.productMetaData) && Intrinsics.areEqual(this.imdmState, guestProductDetails.imdmState);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPublicId() {
        return this.publicId;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final b getSecondaryState() {
        return this.secondaryState;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final c getState() {
        return this.state;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this.assignmentDateTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        LocalDateTime localDateTime2 = this.createDate;
        int iHashCode2 = (iHashCode + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        String str = this.externalNumber;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayExternalNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.publicId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        b bVar = this.secondaryState;
        int iHashCode7 = (iHashCode6 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        AbbreviatedGuest abbreviatedGuest = this.associatedGuest;
        int iHashCode8 = (iHashCode7 + (abbreviatedGuest == null ? 0 : abbreviatedGuest.hashCode())) * 31;
        c cVar = this.state;
        int iHashCode9 = (iHashCode8 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str5 = this.xbandId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.xbandOwnerId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.firmwareChangeLog;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        a aVar = this.category;
        int iHashCode13 = (iHashCode12 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ImageAssets imageAssets = this.image;
        int iHashCode14 = (iHashCode13 + (imageAssets == null ? 0 : imageAssets.hashCode())) * 31;
        ProductMetaData productMetaData = this.productMetaData;
        int iHashCode15 = (iHashCode14 + (productMetaData == null ? 0 : productMetaData.hashCode())) * 31;
        InteractiveMediaDeviceState tVar = this.imdmState;
        return iHashCode15 + (tVar != null ? tVar.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getXbandId() {
        return this.xbandId;
    }

    @NotNull
    public String toString() {
        return "GuestProductDetails(assignmentDateTime=" + this.assignmentDateTime + ", createDate=" + this.createDate + ", externalNumber=" + this.externalNumber + ", displayExternalNumber=" + this.displayExternalNumber + ", publicId=" + this.publicId + ", productId=" + this.productId + ", secondaryState=" + this.secondaryState + ", associatedGuest=" + this.associatedGuest + ", state=" + this.state + ", xbandId=" + this.xbandId + ", xbandOwnerId=" + this.xbandOwnerId + ", firmwareChangeLog=" + this.firmwareChangeLog + ", category=" + this.category + ", image=" + this.image + ", productMetaData=" + this.productMetaData + ", imdmState=" + this.imdmState + ")";
    }
}
