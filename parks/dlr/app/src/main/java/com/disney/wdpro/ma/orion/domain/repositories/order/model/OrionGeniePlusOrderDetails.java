package com.disney.wdpro.ma.orion.domain.repositories.order.model;

import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "", "id", "", "totalPrice", "subTotalPrice", "items", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTotalPrice", "getSubTotalPrice", "getItems", "()Ljava/util/List;", "totalPartySize", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "OrionGeniePlusOrderItemDetails", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusOrderDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusOrderDetails.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1563#2:31\n1634#2,3:32\n2783#2,7:35\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusOrderDetails.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails\n*L\n27#1:31\n27#1:32,3\n28#1:35,7\n*E\n"})
public final /* data */ class OrionGeniePlusOrderDetails {

    @NotNull
    private final String id;

    @NotNull
    private final List<OrionGeniePlusOrderItemDetails> items;

    @NotNull
    private final String subTotalPrice;

    @NotNull
    private final String totalPrice;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "", "id", "", "productId", "productContentId", "productName", "productPricePer", "date", "Ljava/time/LocalDate;", "totalPrice", "subTotalPrice", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "warningStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getProductId", "getProductContentId", "getProductName", "getProductPricePer", "getDate", "()Ljava/time/LocalDate;", "getTotalPrice", "getSubTotalPrice", "getGuests", "()Ljava/util/List;", "getWarningStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusOrderItemDetails {

        @NotNull
        private final LocalDate date;

        @NotNull
        private final List<Guest> guests;

        @NotNull
        private final String id;

        @NotNull
        private final String productContentId;

        @NotNull
        private final String productId;

        @NotNull
        private final String productName;

        @NotNull
        private final String productPricePer;

        @NotNull
        private final String subTotalPrice;

        @NotNull
        private final String totalPrice;

        @Nullable
        private final String warningStatus;

        public OrionGeniePlusOrderItemDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull LocalDate localDate, @NotNull String str6, @NotNull String str7, @NotNull List<Guest> list, @Nullable String str8) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "productId");
            Intrinsics.checkNotNullParameter(str3, "productContentId");
            Intrinsics.checkNotNullParameter(str4, "productName");
            Intrinsics.checkNotNullParameter(str5, "productPricePer");
            Intrinsics.checkNotNullParameter(localDate, "date");
            Intrinsics.checkNotNullParameter(str6, "totalPrice");
            Intrinsics.checkNotNullParameter(str7, "subTotalPrice");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.id = str;
            this.productId = str2;
            this.productContentId = str3;
            this.productName = str4;
            this.productPricePer = str5;
            this.date = localDate;
            this.totalPrice = str6;
            this.subTotalPrice = str7;
            this.guests = list;
            this.warningStatus = str8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusOrderItemDetails copy$default(OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails, String str, String str2, String str3, String str4, String str5, LocalDate localDate, String str6, String str7, List list, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGeniePlusOrderItemDetails.id;
            }
            if ((i & 2) != 0) {
                str2 = orionGeniePlusOrderItemDetails.productId;
            }
            if ((i & 4) != 0) {
                str3 = orionGeniePlusOrderItemDetails.productContentId;
            }
            if ((i & 8) != 0) {
                str4 = orionGeniePlusOrderItemDetails.productName;
            }
            if ((i & 16) != 0) {
                str5 = orionGeniePlusOrderItemDetails.productPricePer;
            }
            if ((i & 32) != 0) {
                localDate = orionGeniePlusOrderItemDetails.date;
            }
            if ((i & 64) != 0) {
                str6 = orionGeniePlusOrderItemDetails.totalPrice;
            }
            if ((i & 128) != 0) {
                str7 = orionGeniePlusOrderItemDetails.subTotalPrice;
            }
            if ((i & 256) != 0) {
                list = orionGeniePlusOrderItemDetails.guests;
            }
            if ((i & 512) != 0) {
                str8 = orionGeniePlusOrderItemDetails.warningStatus;
            }
            List list2 = list;
            String str9 = str8;
            String str10 = str6;
            String str11 = str7;
            String str12 = str5;
            LocalDate localDate2 = localDate;
            return orionGeniePlusOrderItemDetails.copy(str, str2, str3, str4, str12, localDate2, str10, str11, list2, str9);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getWarningStatus() {
            return this.warningStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProductName() {
            return this.productName;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getProductPricePer() {
            return this.productPricePer;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSubTotalPrice() {
            return this.subTotalPrice;
        }

        @NotNull
        public final List<Guest> component9() {
            return this.guests;
        }

        @NotNull
        public final OrionGeniePlusOrderItemDetails copy(@NotNull String id, @NotNull String productId, @NotNull String productContentId, @NotNull String productName, @NotNull String productPricePer, @NotNull LocalDate date, @NotNull String totalPrice, @NotNull String subTotalPrice, @NotNull List<Guest> guests, @Nullable String warningStatus) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(productName, "productName");
            Intrinsics.checkNotNullParameter(productPricePer, "productPricePer");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new OrionGeniePlusOrderItemDetails(id, productId, productContentId, productName, productPricePer, date, totalPrice, subTotalPrice, guests, warningStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusOrderItemDetails)) {
                return false;
            }
            OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails = (OrionGeniePlusOrderItemDetails) other;
            return Intrinsics.areEqual(this.id, orionGeniePlusOrderItemDetails.id) && Intrinsics.areEqual(this.productId, orionGeniePlusOrderItemDetails.productId) && Intrinsics.areEqual(this.productContentId, orionGeniePlusOrderItemDetails.productContentId) && Intrinsics.areEqual(this.productName, orionGeniePlusOrderItemDetails.productName) && Intrinsics.areEqual(this.productPricePer, orionGeniePlusOrderItemDetails.productPricePer) && Intrinsics.areEqual(this.date, orionGeniePlusOrderItemDetails.date) && Intrinsics.areEqual(this.totalPrice, orionGeniePlusOrderItemDetails.totalPrice) && Intrinsics.areEqual(this.subTotalPrice, orionGeniePlusOrderItemDetails.subTotalPrice) && Intrinsics.areEqual(this.guests, orionGeniePlusOrderItemDetails.guests) && Intrinsics.areEqual(this.warningStatus, orionGeniePlusOrderItemDetails.warningStatus);
        }

        @NotNull
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<Guest> getGuests() {
            return this.guests;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final String getProductName() {
            return this.productName;
        }

        @NotNull
        public final String getProductPricePer() {
            return this.productPricePer;
        }

        @NotNull
        public final String getSubTotalPrice() {
            return this.subTotalPrice;
        }

        @NotNull
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        @Nullable
        public final String getWarningStatus() {
            return this.warningStatus;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.productPricePer.hashCode()) * 31) + this.date.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + this.guests.hashCode()) * 31;
            String str = this.warningStatus;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusOrderItemDetails(id=" + this.id + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", productName=" + this.productName + ", productPricePer=" + this.productPricePer + ", date=" + this.date + ", totalPrice=" + this.totalPrice + ", subTotalPrice=" + this.subTotalPrice + ", guests=" + this.guests + ", warningStatus=" + this.warningStatus + ")";
        }
    }

    public OrionGeniePlusOrderDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<OrionGeniePlusOrderItemDetails> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "totalPrice");
        Intrinsics.checkNotNullParameter(str3, "subTotalPrice");
        Intrinsics.checkNotNullParameter(list, "items");
        this.id = str;
        this.totalPrice = str2;
        this.subTotalPrice = str3;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusOrderDetails copy$default(OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePlusOrderDetails.id;
        }
        if ((i & 2) != 0) {
            str2 = orionGeniePlusOrderDetails.totalPrice;
        }
        if ((i & 4) != 0) {
            str3 = orionGeniePlusOrderDetails.subTotalPrice;
        }
        if ((i & 8) != 0) {
            list = orionGeniePlusOrderDetails.items;
        }
        return orionGeniePlusOrderDetails.copy(str, str2, str3, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @NotNull
    public final List<OrionGeniePlusOrderItemDetails> component4() {
        return this.items;
    }

    @NotNull
    public final OrionGeniePlusOrderDetails copy(@NotNull String id, @NotNull String totalPrice, @NotNull String subTotalPrice, @NotNull List<OrionGeniePlusOrderItemDetails> items) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
        Intrinsics.checkNotNullParameter(items, "items");
        return new OrionGeniePlusOrderDetails(id, totalPrice, subTotalPrice, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusOrderDetails)) {
            return false;
        }
        OrionGeniePlusOrderDetails orionGeniePlusOrderDetails = (OrionGeniePlusOrderDetails) other;
        return Intrinsics.areEqual(this.id, orionGeniePlusOrderDetails.id) && Intrinsics.areEqual(this.totalPrice, orionGeniePlusOrderDetails.totalPrice) && Intrinsics.areEqual(this.subTotalPrice, orionGeniePlusOrderDetails.subTotalPrice) && Intrinsics.areEqual(this.items, orionGeniePlusOrderDetails.items);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<OrionGeniePlusOrderItemDetails> getItems() {
        return this.items;
    }

    @NotNull
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @NotNull
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.totalPrice.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusOrderDetails(id=" + this.id + ", totalPrice=" + this.totalPrice + ", subTotalPrice=" + this.subTotalPrice + ", items=" + this.items + ")";
    }

    public final int totalPartySize() {
        List<OrionGeniePlusOrderItemDetails> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((OrionGeniePlusOrderItemDetails) it.next()).getGuests().size()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            next = Integer.valueOf(((Number) next).intValue() + ((Number) it2.next()).intValue());
        }
        return ((Number) next).intValue();
    }
}
