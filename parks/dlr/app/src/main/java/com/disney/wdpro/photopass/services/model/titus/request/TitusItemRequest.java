package com.disney.wdpro.photopass.services.model.titus.request;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JW\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemRequest;", "", "productId", "", "productPrice", "", "validityDate", "salesChannel", "bookingContactIdType", "bookingContactIdValue", "itemGuests", "", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemGuestRequest;", "<init>", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getProductPrice", "()F", "getValidityDate", "getSalesChannel", "getBookingContactIdType", "getBookingContactIdValue", "getItemGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusItemRequest {

    @NotNull
    private final String bookingContactIdType;

    @Nullable
    private final String bookingContactIdValue;

    @NotNull
    private final List<TitusItemGuestRequest> itemGuests;

    @NotNull
    private final String productId;
    private final float productPrice;

    @NotNull
    private final String salesChannel;

    @NotNull
    private final String validityDate;

    public TitusItemRequest(@NotNull String str, float f, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull List<TitusItemGuestRequest> list) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "validityDate");
        Intrinsics.checkNotNullParameter(str3, "salesChannel");
        Intrinsics.checkNotNullParameter(str4, "bookingContactIdType");
        Intrinsics.checkNotNullParameter(list, "itemGuests");
        this.productId = str;
        this.productPrice = f;
        this.validityDate = str2;
        this.salesChannel = str3;
        this.bookingContactIdType = str4;
        this.bookingContactIdValue = str5;
        this.itemGuests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TitusItemRequest copy$default(TitusItemRequest titusItemRequest, String str, float f, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusItemRequest.productId;
        }
        if ((i & 2) != 0) {
            f = titusItemRequest.productPrice;
        }
        if ((i & 4) != 0) {
            str2 = titusItemRequest.validityDate;
        }
        if ((i & 8) != 0) {
            str3 = titusItemRequest.salesChannel;
        }
        if ((i & 16) != 0) {
            str4 = titusItemRequest.bookingContactIdType;
        }
        if ((i & 32) != 0) {
            str5 = titusItemRequest.bookingContactIdValue;
        }
        if ((i & 64) != 0) {
            list = titusItemRequest.itemGuests;
        }
        String str6 = str5;
        List list2 = list;
        String str7 = str4;
        String str8 = str2;
        return titusItemRequest.copy(str, f, str8, str3, str7, str6, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getProductPrice() {
        return this.productPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidityDate() {
        return this.validityDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBookingContactIdType() {
        return this.bookingContactIdType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBookingContactIdValue() {
        return this.bookingContactIdValue;
    }

    @NotNull
    public final List<TitusItemGuestRequest> component7() {
        return this.itemGuests;
    }

    @NotNull
    public final TitusItemRequest copy(@NotNull String productId, float productPrice, @NotNull String validityDate, @NotNull String salesChannel, @NotNull String bookingContactIdType, @Nullable String bookingContactIdValue, @NotNull List<TitusItemGuestRequest> itemGuests) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(validityDate, "validityDate");
        Intrinsics.checkNotNullParameter(salesChannel, "salesChannel");
        Intrinsics.checkNotNullParameter(bookingContactIdType, "bookingContactIdType");
        Intrinsics.checkNotNullParameter(itemGuests, "itemGuests");
        return new TitusItemRequest(productId, productPrice, validityDate, salesChannel, bookingContactIdType, bookingContactIdValue, itemGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusItemRequest)) {
            return false;
        }
        TitusItemRequest titusItemRequest = (TitusItemRequest) other;
        return Intrinsics.areEqual(this.productId, titusItemRequest.productId) && Float.compare(this.productPrice, titusItemRequest.productPrice) == 0 && Intrinsics.areEqual(this.validityDate, titusItemRequest.validityDate) && Intrinsics.areEqual(this.salesChannel, titusItemRequest.salesChannel) && Intrinsics.areEqual(this.bookingContactIdType, titusItemRequest.bookingContactIdType) && Intrinsics.areEqual(this.bookingContactIdValue, titusItemRequest.bookingContactIdValue) && Intrinsics.areEqual(this.itemGuests, titusItemRequest.itemGuests);
    }

    @NotNull
    public final String getBookingContactIdType() {
        return this.bookingContactIdType;
    }

    @Nullable
    public final String getBookingContactIdValue() {
        return this.bookingContactIdValue;
    }

    @NotNull
    public final List<TitusItemGuestRequest> getItemGuests() {
        return this.itemGuests;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final float getProductPrice() {
        return this.productPrice;
    }

    @NotNull
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    @NotNull
    public final String getValidityDate() {
        return this.validityDate;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.productId.hashCode() * 31) + Float.hashCode(this.productPrice)) * 31) + this.validityDate.hashCode()) * 31) + this.salesChannel.hashCode()) * 31) + this.bookingContactIdType.hashCode()) * 31;
        String str = this.bookingContactIdValue;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.itemGuests.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusItemRequest(productId=" + this.productId + ", productPrice=" + this.productPrice + ", validityDate=" + this.validityDate + ", salesChannel=" + this.salesChannel + ", bookingContactIdType=" + this.bookingContactIdType + ", bookingContactIdValue=" + this.bookingContactIdValue + ", itemGuests=" + this.itemGuests + ")";
    }
}
