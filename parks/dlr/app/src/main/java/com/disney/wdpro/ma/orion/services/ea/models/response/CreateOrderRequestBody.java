package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateOrderRequestBody;", "", "productType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateOrderRequestBody$ProductType;", "userId", "", "guestIds", "", "offerId", "date", "Ljava/time/LocalDate;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateOrderRequestBody$ProductType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDate;)V", "getProductType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateOrderRequestBody$ProductType;", "getUserId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getOfferId", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ProductType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateOrderRequestBody {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String offerId;

    @Nullable
    private final ProductType productType;

    @Nullable
    private final String userId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateOrderRequestBody$ProductType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "GENIE_PLUS", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ProductType {
        INDIVIDUAL,
        FLEX,
        GENIE_PLUS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ProductType> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateOrderRequestBody(@Nullable ProductType productType, @Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable LocalDate localDate) {
        this.productType = productType;
        this.userId = str;
        this.guestIds = list;
        this.offerId = str2;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateOrderRequestBody copy$default(CreateOrderRequestBody createOrderRequestBody, ProductType productType, String str, List list, String str2, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            productType = createOrderRequestBody.productType;
        }
        if ((i & 2) != 0) {
            str = createOrderRequestBody.userId;
        }
        if ((i & 4) != 0) {
            list = createOrderRequestBody.guestIds;
        }
        if ((i & 8) != 0) {
            str2 = createOrderRequestBody.offerId;
        }
        if ((i & 16) != 0) {
            localDate = createOrderRequestBody.date;
        }
        LocalDate localDate2 = localDate;
        List list2 = list;
        return createOrderRequestBody.copy(productType, str, list2, str2, localDate2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductType getProductType() {
        return this.productType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    public final List<String> component3() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateOrderRequestBody copy(@Nullable ProductType productType, @Nullable String userId, @Nullable List<String> guestIds, @Nullable String offerId, @Nullable LocalDate date) {
        return new CreateOrderRequestBody(productType, userId, guestIds, offerId, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOrderRequestBody)) {
            return false;
        }
        CreateOrderRequestBody createOrderRequestBody = (CreateOrderRequestBody) other;
        return this.productType == createOrderRequestBody.productType && Intrinsics.areEqual(this.userId, createOrderRequestBody.userId) && Intrinsics.areEqual(this.guestIds, createOrderRequestBody.guestIds) && Intrinsics.areEqual(this.offerId, createOrderRequestBody.offerId) && Intrinsics.areEqual(this.date, createOrderRequestBody.date);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final ProductType getProductType() {
        return this.productType;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        ProductType productType = this.productType;
        int iHashCode = (productType == null ? 0 : productType.hashCode()) * 31;
        String str = this.userId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.offerId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode4 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateOrderRequestBody(productType=" + this.productType + ", userId=" + this.userId + ", guestIds=" + this.guestIds + ", offerId=" + this.offerId + ", date=" + this.date + ")";
    }
}
