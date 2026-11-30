package com.disney.wdpro.bookingservices.model;

import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0005()*+,B5\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"H\u0016J\b\u0010#\u001a\u00020\u001aH\u0016J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060%H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u000bH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody;", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "Lcom/disney/wdpro/bookingservices/model/TicketOrderItemListProvider;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/bookingservices/model/AnalyticsData;", PhotoPassConstants.DESTINATION_ID_KEY, "", "paymentPlan", "", PhotoPassConstants.STORE_ID_KEY, "productList", "", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$TicketOrderItem;", "analyticsContextData", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$AnalyticsContextData;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$AnalyticsContextData;)V", "getDestinationId", "()Ljava/lang/String;", "getStoreId", "getProductList", "()Ljava/util/List;", "getAnalyticsContextData", "()Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$AnalyticsContextData;", "IS_FLEX", "QUANTITY", "", "PHOTO_PASS_UNIT", "getBody", "", "getProductString", "getPartySize", "getPartyMakeup", "getTicketOrderItemAffiliations", "", "getTicketDays", "getAnalyticsExtras", "", "getTicketOrderItemList", "Lcom/disney/wdpro/bookingservices/model/TicketOrderItem;", "ImageDto", "TicketOrderItem", "ProductDto", "CreateOrderRequestDto", "AnalyticsContextData", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotopassCheckoutBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotopassCheckoutBody.kt\ncom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1563#2:103\n1634#2,3:104\n1563#2:107\n1634#2,3:108\n*S KotlinDebug\n*F\n+ 1 PhotopassCheckoutBody.kt\ncom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody\n*L\n19#1:103\n19#1:104,3\n90#1:107\n90#1:108,3\n*E\n"})
public final class PhotopassCheckoutBody implements CheckoutBody, TicketOrderItemListProvider, Serializable, AnalyticsData {
    private final boolean IS_FLEX;

    @NotNull
    private final String PHOTO_PASS_UNIT;
    private final int QUANTITY;

    @NotNull
    private final AnalyticsContextData analyticsContextData;

    @NotNull
    private final String destinationId;
    private final boolean paymentPlan;

    @NotNull
    private final List<TicketOrderItem> productList;

    @NotNull
    private final String storeId;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J?\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$AnalyticsContextData;", "Ljava/io/Serializable;", "productString", "", "lifetimeValueIncreaseContext", "", "extras", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getProductString", "()Ljava/lang/String;", "getLifetimeValueIncreaseContext", "()Ljava/util/Map;", "getExtras", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsContextData implements Serializable {

        @NotNull
        private final Map<String, String> extras;

        @NotNull
        private final Map<String, String> lifetimeValueIncreaseContext;

        @NotNull
        private final String productString;

        public AnalyticsContextData(@NotNull String str, @NotNull Map<String, String> map, @NotNull Map<String, String> map2) {
            Intrinsics.checkNotNullParameter(str, "productString");
            Intrinsics.checkNotNullParameter(map, "lifetimeValueIncreaseContext");
            Intrinsics.checkNotNullParameter(map2, "extras");
            this.productString = str;
            this.lifetimeValueIncreaseContext = map;
            this.extras = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnalyticsContextData copy$default(AnalyticsContextData analyticsContextData, String str, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = analyticsContextData.productString;
            }
            if ((i & 2) != 0) {
                map = analyticsContextData.lifetimeValueIncreaseContext;
            }
            if ((i & 4) != 0) {
                map2 = analyticsContextData.extras;
            }
            return analyticsContextData.copy(str, map, map2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductString() {
            return this.productString;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.lifetimeValueIncreaseContext;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.extras;
        }

        @NotNull
        public final AnalyticsContextData copy(@NotNull String productString, @NotNull Map<String, String> lifetimeValueIncreaseContext, @NotNull Map<String, String> extras) {
            Intrinsics.checkNotNullParameter(productString, "productString");
            Intrinsics.checkNotNullParameter(lifetimeValueIncreaseContext, "lifetimeValueIncreaseContext");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new AnalyticsContextData(productString, lifetimeValueIncreaseContext, extras);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnalyticsContextData)) {
                return false;
            }
            AnalyticsContextData analyticsContextData = (AnalyticsContextData) other;
            return Intrinsics.areEqual(this.productString, analyticsContextData.productString) && Intrinsics.areEqual(this.lifetimeValueIncreaseContext, analyticsContextData.lifetimeValueIncreaseContext) && Intrinsics.areEqual(this.extras, analyticsContextData.extras);
        }

        @NotNull
        public final Map<String, String> getExtras() {
            return this.extras;
        }

        @NotNull
        public final Map<String, String> getLifetimeValueIncreaseContext() {
            return this.lifetimeValueIncreaseContext;
        }

        @NotNull
        public final String getProductString() {
            return this.productString;
        }

        public int hashCode() {
            return (((this.productString.hashCode() * 31) + this.lifetimeValueIncreaseContext.hashCode()) * 31) + this.extras.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsContextData(productString=" + this.productString + ", lifetimeValueIncreaseContext=" + this.lifetimeValueIncreaseContext + ", extras=" + this.extras + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$CreateOrderRequestDto;", "Ljava/io/Serializable;", PhotoPassConstants.DESTINATION_ID_KEY, "", "paymentPlan", "", "products", "", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$ProductDto;", PhotoPassConstants.STORE_ID_KEY, "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getPaymentPlan", "()Z", "getProducts", "()Ljava/util/List;", "getStoreId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CreateOrderRequestDto implements Serializable {

        @NotNull
        private final String destinationId;
        private final boolean paymentPlan;

        @NotNull
        private final List<ProductDto> products;

        @NotNull
        private final String storeId;

        public CreateOrderRequestDto(@NotNull String str, boolean z, @NotNull List<ProductDto> list, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, PhotoPassConstants.DESTINATION_ID_KEY);
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(str2, PhotoPassConstants.STORE_ID_KEY);
            this.destinationId = str;
            this.paymentPlan = z;
            this.products = list;
            this.storeId = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CreateOrderRequestDto copy$default(CreateOrderRequestDto createOrderRequestDto, String str, boolean z, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = createOrderRequestDto.destinationId;
            }
            if ((i & 2) != 0) {
                z = createOrderRequestDto.paymentPlan;
            }
            if ((i & 4) != 0) {
                list = createOrderRequestDto.products;
            }
            if ((i & 8) != 0) {
                str2 = createOrderRequestDto.storeId;
            }
            return createOrderRequestDto.copy(str, z, list, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDestinationId() {
            return this.destinationId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPaymentPlan() {
            return this.paymentPlan;
        }

        @NotNull
        public final List<ProductDto> component3() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStoreId() {
            return this.storeId;
        }

        @NotNull
        public final CreateOrderRequestDto copy(@NotNull String destinationId, boolean paymentPlan, @NotNull List<ProductDto> products, @NotNull String storeId) {
            Intrinsics.checkNotNullParameter(destinationId, PhotoPassConstants.DESTINATION_ID_KEY);
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(storeId, PhotoPassConstants.STORE_ID_KEY);
            return new CreateOrderRequestDto(destinationId, paymentPlan, products, storeId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreateOrderRequestDto)) {
                return false;
            }
            CreateOrderRequestDto createOrderRequestDto = (CreateOrderRequestDto) other;
            return Intrinsics.areEqual(this.destinationId, createOrderRequestDto.destinationId) && this.paymentPlan == createOrderRequestDto.paymentPlan && Intrinsics.areEqual(this.products, createOrderRequestDto.products) && Intrinsics.areEqual(this.storeId, createOrderRequestDto.storeId);
        }

        @NotNull
        public final String getDestinationId() {
            return this.destinationId;
        }

        public final boolean getPaymentPlan() {
            return this.paymentPlan;
        }

        @NotNull
        public final List<ProductDto> getProducts() {
            return this.products;
        }

        @NotNull
        public final String getStoreId() {
            return this.storeId;
        }

        public int hashCode() {
            return (((((this.destinationId.hashCode() * 31) + Boolean.hashCode(this.paymentPlan)) * 31) + this.products.hashCode()) * 31) + this.storeId.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateOrderRequestDto(destinationId=" + this.destinationId + ", paymentPlan=" + this.paymentPlan + ", products=" + this.products + ", storeId=" + this.storeId + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$ImageDto;", "", "mediaId", "", "<init>", "(Ljava/lang/String;)V", "getMediaId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ImageDto {

        @Nullable
        private final String mediaId;

        public ImageDto(@Nullable String str) {
            this.mediaId = str;
        }

        public static /* synthetic */ ImageDto copy$default(ImageDto imageDto, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = imageDto.mediaId;
            }
            return imageDto.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMediaId() {
            return this.mediaId;
        }

        @NotNull
        public final ImageDto copy(@Nullable String mediaId) {
            return new ImageDto(mediaId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageDto) && Intrinsics.areEqual(this.mediaId, ((ImageDto) other).mediaId);
        }

        @Nullable
        public final String getMediaId() {
            return this.mediaId;
        }

        public int hashCode() {
            String str = this.mediaId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageDto(mediaId=" + this.mediaId + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$ProductDto;", "Ljava/io/Serializable;", DineConstants.DEEP_LINK_PARAMETER_ID, "", "categoryId", "contextId", "quantity", "", "images", "", "Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$ImageDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getId", "()Ljava/lang/String;", "getCategoryId", "getContextId", "getQuantity", "()I", "getImages", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductDto implements Serializable {

        @NotNull
        private final String categoryId;

        @NotNull
        private final String contextId;

        @NotNull
        private final String id;

        @Nullable
        private final List<ImageDto> images;
        private final int quantity;

        public ProductDto(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, @Nullable List<ImageDto> list) {
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, "categoryId");
            Intrinsics.checkNotNullParameter(str3, "contextId");
            this.id = str;
            this.categoryId = str2;
            this.contextId = str3;
            this.quantity = i;
            this.images = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductDto copy$default(ProductDto productDto, String str, String str2, String str3, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = productDto.id;
            }
            if ((i2 & 2) != 0) {
                str2 = productDto.categoryId;
            }
            if ((i2 & 4) != 0) {
                str3 = productDto.contextId;
            }
            if ((i2 & 8) != 0) {
                i = productDto.quantity;
            }
            if ((i2 & 16) != 0) {
                list = productDto.images;
            }
            List list2 = list;
            String str4 = str3;
            return productDto.copy(str, str2, str4, i, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContextId() {
            return this.contextId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final List<ImageDto> component5() {
            return this.images;
        }

        @NotNull
        public final ProductDto copy(@NotNull String id, @NotNull String categoryId, @NotNull String contextId, int quantity, @Nullable List<ImageDto> images) {
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(contextId, "contextId");
            return new ProductDto(id, categoryId, contextId, quantity, images);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductDto)) {
                return false;
            }
            ProductDto productDto = (ProductDto) other;
            return Intrinsics.areEqual(this.id, productDto.id) && Intrinsics.areEqual(this.categoryId, productDto.categoryId) && Intrinsics.areEqual(this.contextId, productDto.contextId) && this.quantity == productDto.quantity && Intrinsics.areEqual(this.images, productDto.images);
        }

        @NotNull
        public final String getCategoryId() {
            return this.categoryId;
        }

        @NotNull
        public final String getContextId() {
            return this.contextId;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final List<ImageDto> getImages() {
            return this.images;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        public int hashCode() {
            int iHashCode = ((((((this.id.hashCode() * 31) + this.categoryId.hashCode()) * 31) + this.contextId.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31;
            List<ImageDto> list = this.images;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProductDto(id=" + this.id + ", categoryId=" + this.categoryId + ", contextId=" + this.contextId + ", quantity=" + this.quantity + ", images=" + this.images + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PhotopassCheckoutBody$TicketOrderItem;", "Ljava/io/Serializable;", "productInstanceId", "", "dtiStoreId", "categoryId", "mediaId", "total", "Lcom/disney/wdpro/bookingservices/model/Price;", "tax", "importantDetails", "", "Lcom/disney/wdpro/bookingservices/model/PolicyItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Ljava/util/List;)V", "getProductInstanceId", "()Ljava/lang/String;", "getDtiStoreId", "getCategoryId", "getMediaId", "getTotal", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getTax", "getImportantDetails", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TicketOrderItem implements Serializable {

        @NotNull
        private final String categoryId;

        @NotNull
        private final String dtiStoreId;

        @NotNull
        private final List<PolicyItem> importantDetails;

        @Nullable
        private final String mediaId;

        @NotNull
        private final String productInstanceId;

        @Nullable
        private final Price tax;

        @NotNull
        private final Price total;

        /* JADX WARN: Multi-variable type inference failed */
        public TicketOrderItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull Price price, @Nullable Price price2, @NotNull List<? extends PolicyItem> list) {
            Intrinsics.checkNotNullParameter(str, "productInstanceId");
            Intrinsics.checkNotNullParameter(str2, "dtiStoreId");
            Intrinsics.checkNotNullParameter(str3, "categoryId");
            Intrinsics.checkNotNullParameter(price, "total");
            Intrinsics.checkNotNullParameter(list, "importantDetails");
            this.productInstanceId = str;
            this.dtiStoreId = str2;
            this.categoryId = str3;
            this.mediaId = str4;
            this.total = price;
            this.tax = price2;
            this.importantDetails = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TicketOrderItem copy$default(TicketOrderItem ticketOrderItem, String str, String str2, String str3, String str4, Price price, Price price2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ticketOrderItem.productInstanceId;
            }
            if ((i & 2) != 0) {
                str2 = ticketOrderItem.dtiStoreId;
            }
            if ((i & 4) != 0) {
                str3 = ticketOrderItem.categoryId;
            }
            if ((i & 8) != 0) {
                str4 = ticketOrderItem.mediaId;
            }
            if ((i & 16) != 0) {
                price = ticketOrderItem.total;
            }
            if ((i & 32) != 0) {
                price2 = ticketOrderItem.tax;
            }
            if ((i & 64) != 0) {
                list = ticketOrderItem.importantDetails;
            }
            Price price3 = price2;
            List list2 = list;
            Price price4 = price;
            String str5 = str3;
            return ticketOrderItem.copy(str, str2, str5, str4, price4, price3, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductInstanceId() {
            return this.productInstanceId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDtiStoreId() {
            return this.dtiStoreId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMediaId() {
            return this.mediaId;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Price getTotal() {
            return this.total;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Price getTax() {
            return this.tax;
        }

        @NotNull
        public final List<PolicyItem> component7() {
            return this.importantDetails;
        }

        @NotNull
        public final TicketOrderItem copy(@NotNull String productInstanceId, @NotNull String dtiStoreId, @NotNull String categoryId, @Nullable String mediaId, @NotNull Price total, @Nullable Price tax, @NotNull List<? extends PolicyItem> importantDetails) {
            Intrinsics.checkNotNullParameter(productInstanceId, "productInstanceId");
            Intrinsics.checkNotNullParameter(dtiStoreId, "dtiStoreId");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
            return new TicketOrderItem(productInstanceId, dtiStoreId, categoryId, mediaId, total, tax, importantDetails);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketOrderItem)) {
                return false;
            }
            TicketOrderItem ticketOrderItem = (TicketOrderItem) other;
            return Intrinsics.areEqual(this.productInstanceId, ticketOrderItem.productInstanceId) && Intrinsics.areEqual(this.dtiStoreId, ticketOrderItem.dtiStoreId) && Intrinsics.areEqual(this.categoryId, ticketOrderItem.categoryId) && Intrinsics.areEqual(this.mediaId, ticketOrderItem.mediaId) && Intrinsics.areEqual(this.total, ticketOrderItem.total) && Intrinsics.areEqual(this.tax, ticketOrderItem.tax) && Intrinsics.areEqual(this.importantDetails, ticketOrderItem.importantDetails);
        }

        @NotNull
        public final String getCategoryId() {
            return this.categoryId;
        }

        @NotNull
        public final String getDtiStoreId() {
            return this.dtiStoreId;
        }

        @NotNull
        public final List<PolicyItem> getImportantDetails() {
            return this.importantDetails;
        }

        @Nullable
        public final String getMediaId() {
            return this.mediaId;
        }

        @NotNull
        public final String getProductInstanceId() {
            return this.productInstanceId;
        }

        @Nullable
        public final Price getTax() {
            return this.tax;
        }

        @NotNull
        public final Price getTotal() {
            return this.total;
        }

        public int hashCode() {
            int iHashCode = ((((this.productInstanceId.hashCode() * 31) + this.dtiStoreId.hashCode()) * 31) + this.categoryId.hashCode()) * 31;
            String str = this.mediaId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.total.hashCode()) * 31;
            Price price = this.tax;
            return ((iHashCode2 + (price != null ? price.hashCode() : 0)) * 31) + this.importantDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "TicketOrderItem(productInstanceId=" + this.productInstanceId + ", dtiStoreId=" + this.dtiStoreId + ", categoryId=" + this.categoryId + ", mediaId=" + this.mediaId + ", total=" + this.total + ", tax=" + this.tax + ", importantDetails=" + this.importantDetails + ")";
        }
    }

    public PhotopassCheckoutBody(@NotNull String str, boolean z, @NotNull String str2, @NotNull List<TicketOrderItem> list, @NotNull AnalyticsContextData analyticsContextData) {
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(str2, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(list, "productList");
        Intrinsics.checkNotNullParameter(analyticsContextData, "analyticsContextData");
        this.destinationId = str;
        this.paymentPlan = z;
        this.storeId = str2;
        this.productList = list;
        this.analyticsContextData = analyticsContextData;
        this.QUANTITY = 1;
        this.PHOTO_PASS_UNIT = "PhotoPass";
    }

    @NotNull
    public final AnalyticsContextData getAnalyticsContextData() {
        return this.analyticsContextData;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public Map<String, String> getAnalyticsExtras() {
        return MapsKt.toMutableMap(this.analyticsContextData.getExtras());
    }

    @Override // com.disney.wdpro.bookingservices.model.CheckoutBody
    @NotNull
    public Object getBody() {
        List<TicketOrderItem> list = this.productList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TicketOrderItem ticketOrderItem : list) {
            arrayList.add(new ProductDto(ticketOrderItem.getProductInstanceId(), ticketOrderItem.getCategoryId(), ticketOrderItem.getDtiStoreId(), this.productList.size(), CollectionsKt.arrayListOf(new ImageDto[]{new ImageDto(ticketOrderItem.getMediaId())})));
        }
        return new CreateOrderRequestDto(this.destinationId, this.paymentPlan, arrayList, this.storeId);
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public String getPartyMakeup() {
        return "";
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getPartySize() {
        return 0;
    }

    @NotNull
    public final List<TicketOrderItem> getProductList() {
        return this.productList;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public String getProductString() {
        return this.analyticsContextData.getProductString();
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    public int getTicketDays() {
        return 0;
    }

    @Override // com.disney.wdpro.bookingservices.model.AnalyticsData
    @NotNull
    public List<String> getTicketOrderItemAffiliations() {
        return CollectionsKt.toMutableList(CollectionsKt.emptyList());
    }

    @Override // com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider
    @NotNull
    public List<com.disney.wdpro.bookingservices.model.TicketOrderItem> getTicketOrderItemList() {
        List<TicketOrderItem> list = this.productList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TicketOrderItem ticketOrderItem : list) {
            arrayList.add(new com.disney.wdpro.bookingservices.model.TicketOrderItem.Builder(ticketOrderItem.getProductInstanceId(), ticketOrderItem.getCategoryId(), "", this.QUANTITY, this.IS_FLEX, this.PHOTO_PASS_UNIT, "").build());
        }
        return CollectionsKt.toList(arrayList);
    }
}
