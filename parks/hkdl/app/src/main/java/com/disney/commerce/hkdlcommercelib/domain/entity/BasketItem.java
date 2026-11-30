package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010G\u001a\u00020\u0010HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010N\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0012HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010:Jê\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00122\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0003HÖ\u0001J\t\u0010U\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010,R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\"\"\u0004\b4\u00105R$\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010.\"\u0004\b7\u00108R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006V"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", C4Constants.LogDomain.DEFAULT, "basketItemId", C4Constants.LogDomain.DEFAULT, "listingsId", C4Constants.LogDomain.DEFAULT, "productId", "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "quantity", CommerceConstants.DEEPLINK_PARAM_POI, "eventId", "showtime", "Ljava/util/Date;", "showtimeTo", "isAvailable", C4Constants.LogDomain.DEFAULT, "basketEntityIds", C4Constants.LogDomain.DEFAULT, "itemOptionGroupEntities", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntityWithItemOptionEntity;", "optionDisplayStr", "basketItems", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "diffKey", "existingReferenceId", "allReferenceIds", "totalPriceOfRow", C4Constants.LogDomain.DEFAULT, "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;ILjava/lang/String;ILjava/util/Date;Ljava/util/Date;ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;)V", "getBasketItemId", "()I", "getListingsId", "()Ljava/lang/String;", "getProductId", "getProduct", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "getQuantity", "getPoi", "getEventId", "getShowtime", "()Ljava/util/Date;", "getShowtimeTo", "()Z", "getBasketEntityIds", "()Ljava/util/List;", "getItemOptionGroupEntities", "getOptionDisplayStr", "getBasketItems", "getDiffKey", "getExistingReferenceId", "setExistingReferenceId", "(Ljava/lang/String;)V", "getAllReferenceIds", "setAllReferenceIds", "(Ljava/util/List;)V", "getTotalPriceOfRow", "()Ljava/lang/Double;", "setTotalPriceOfRow", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(ILjava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;ILjava/lang/String;ILjava/util/Date;Ljava/util/Date;ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketItem {
    public static final int $stable = 8;
    private List<String> allReferenceIds;
    private final List<Integer> basketEntityIds;
    private final int basketItemId;
    private final List<BasketItemWithItemOptionGroupEntity> basketItems;
    private final String diffKey;
    private final int eventId;
    private String existingReferenceId;
    private final boolean isAvailable;
    private final List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroupEntities;
    private final String listingsId;
    private final String optionDisplayStr;
    private final String poi;
    private final HKDLProductCatalog product;
    private final String productId;
    private final int quantity;
    private final Date showtime;
    private final Date showtimeTo;
    private Double totalPriceOfRow;

    public BasketItem(int i, String str, String str2, HKDLProductCatalog hKDLProductCatalog, int i2, String str3, int i3, Date date, Date date2, boolean z, List<Integer> list, List<ItemOptionGroupEntityWithItemOptionEntity> list2, String str4, List<BasketItemWithItemOptionGroupEntity> list3, String str5, String str6, List<String> list4, Double d) {
        Intrinsics.checkNotNullParameter(str, "listingsId");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, CommerceConstants.DEEPLINK_PARAM_POI);
        Intrinsics.checkNotNullParameter(list, "basketEntityIds");
        Intrinsics.checkNotNullParameter(list2, "itemOptionGroupEntities");
        Intrinsics.checkNotNullParameter(list3, "basketItems");
        Intrinsics.checkNotNullParameter(str5, "diffKey");
        this.basketItemId = i;
        this.listingsId = str;
        this.productId = str2;
        this.product = hKDLProductCatalog;
        this.quantity = i2;
        this.poi = str3;
        this.eventId = i3;
        this.showtime = date;
        this.showtimeTo = date2;
        this.isAvailable = z;
        this.basketEntityIds = list;
        this.itemOptionGroupEntities = list2;
        this.optionDisplayStr = str4;
        this.basketItems = list3;
        this.diffKey = str5;
        this.existingReferenceId = str6;
        this.allReferenceIds = list4;
        this.totalPriceOfRow = d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketItem copy$default(BasketItem basketItem, int i, String str, String str2, HKDLProductCatalog hKDLProductCatalog, int i2, String str3, int i3, Date date, Date date2, boolean z, List list, List list2, String str4, List list3, String str5, String str6, List list4, Double d, int i4, Object obj) {
        Double d2;
        List list5;
        int i5 = (i4 & 1) != 0 ? basketItem.basketItemId : i;
        String str7 = (i4 & 2) != 0 ? basketItem.listingsId : str;
        String str8 = (i4 & 4) != 0 ? basketItem.productId : str2;
        HKDLProductCatalog hKDLProductCatalog2 = (i4 & 8) != 0 ? basketItem.product : hKDLProductCatalog;
        int i6 = (i4 & 16) != 0 ? basketItem.quantity : i2;
        String str9 = (i4 & 32) != 0 ? basketItem.poi : str3;
        int i7 = (i4 & 64) != 0 ? basketItem.eventId : i3;
        Date date3 = (i4 & 128) != 0 ? basketItem.showtime : date;
        Date date4 = (i4 & 256) != 0 ? basketItem.showtimeTo : date2;
        boolean z2 = (i4 & 512) != 0 ? basketItem.isAvailable : z;
        List list6 = (i4 & 1024) != 0 ? basketItem.basketEntityIds : list;
        List list7 = (i4 & 2048) != 0 ? basketItem.itemOptionGroupEntities : list2;
        String str10 = (i4 & C4Constants.DocumentFlags.EXISTS) != 0 ? basketItem.optionDisplayStr : str4;
        List list8 = (i4 & 8192) != 0 ? basketItem.basketItems : list3;
        int i8 = i5;
        String str11 = (i4 & 16384) != 0 ? basketItem.diffKey : str5;
        String str12 = (i4 & 32768) != 0 ? basketItem.existingReferenceId : str6;
        List list9 = (i4 & 65536) != 0 ? basketItem.allReferenceIds : list4;
        if ((i4 & 131072) != 0) {
            list5 = list9;
            d2 = basketItem.totalPriceOfRow;
        } else {
            d2 = d;
            list5 = list9;
        }
        return basketItem.copy(i8, str7, str8, hKDLProductCatalog2, i6, str9, i7, date3, date4, z2, list6, list7, str10, list8, str11, str12, list5, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBasketItemId() {
        return this.basketItemId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final List<Integer> component11() {
        return this.basketEntityIds;
    }

    public final List<ItemOptionGroupEntityWithItemOptionEntity> component12() {
        return this.itemOptionGroupEntities;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOptionDisplayStr() {
        return this.optionDisplayStr;
    }

    public final List<BasketItemWithItemOptionGroupEntity> component14() {
        return this.basketItems;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDiffKey() {
        return this.diffKey;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getExistingReferenceId() {
        return this.existingReferenceId;
    }

    public final List<String> component17() {
        return this.allReferenceIds;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Double getTotalPriceOfRow() {
        return this.totalPriceOfRow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getListingsId() {
        return this.listingsId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HKDLProductCatalog getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPoi() {
        return this.poi;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Date getShowtime() {
        return this.showtime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Date getShowtimeTo() {
        return this.showtimeTo;
    }

    public final BasketItem copy(int basketItemId, String listingsId, String productId, HKDLProductCatalog product, int quantity, String poi, int eventId, Date showtime, Date showtimeTo, boolean isAvailable, List<Integer> basketEntityIds, List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroupEntities, String optionDisplayStr, List<BasketItemWithItemOptionGroupEntity> basketItems, String diffKey, String existingReferenceId, List<String> allReferenceIds, Double totalPriceOfRow) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(poi, CommerceConstants.DEEPLINK_PARAM_POI);
        Intrinsics.checkNotNullParameter(basketEntityIds, "basketEntityIds");
        Intrinsics.checkNotNullParameter(itemOptionGroupEntities, "itemOptionGroupEntities");
        Intrinsics.checkNotNullParameter(basketItems, "basketItems");
        Intrinsics.checkNotNullParameter(diffKey, "diffKey");
        return new BasketItem(basketItemId, listingsId, productId, product, quantity, poi, eventId, showtime, showtimeTo, isAvailable, basketEntityIds, itemOptionGroupEntities, optionDisplayStr, basketItems, diffKey, existingReferenceId, allReferenceIds, totalPriceOfRow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketItem)) {
            return false;
        }
        BasketItem basketItem = (BasketItem) other;
        return this.basketItemId == basketItem.basketItemId && Intrinsics.areEqual(this.listingsId, basketItem.listingsId) && Intrinsics.areEqual(this.productId, basketItem.productId) && Intrinsics.areEqual(this.product, basketItem.product) && this.quantity == basketItem.quantity && Intrinsics.areEqual(this.poi, basketItem.poi) && this.eventId == basketItem.eventId && Intrinsics.areEqual(this.showtime, basketItem.showtime) && Intrinsics.areEqual(this.showtimeTo, basketItem.showtimeTo) && this.isAvailable == basketItem.isAvailable && Intrinsics.areEqual(this.basketEntityIds, basketItem.basketEntityIds) && Intrinsics.areEqual(this.itemOptionGroupEntities, basketItem.itemOptionGroupEntities) && Intrinsics.areEqual(this.optionDisplayStr, basketItem.optionDisplayStr) && Intrinsics.areEqual(this.basketItems, basketItem.basketItems) && Intrinsics.areEqual(this.diffKey, basketItem.diffKey) && Intrinsics.areEqual(this.existingReferenceId, basketItem.existingReferenceId) && Intrinsics.areEqual(this.allReferenceIds, basketItem.allReferenceIds) && Intrinsics.areEqual(this.totalPriceOfRow, basketItem.totalPriceOfRow);
    }

    public final List<String> getAllReferenceIds() {
        return this.allReferenceIds;
    }

    public final List<Integer> getBasketEntityIds() {
        return this.basketEntityIds;
    }

    public final int getBasketItemId() {
        return this.basketItemId;
    }

    public final List<BasketItemWithItemOptionGroupEntity> getBasketItems() {
        return this.basketItems;
    }

    public final String getDiffKey() {
        return this.diffKey;
    }

    public final int getEventId() {
        return this.eventId;
    }

    public final String getExistingReferenceId() {
        return this.existingReferenceId;
    }

    public final List<ItemOptionGroupEntityWithItemOptionEntity> getItemOptionGroupEntities() {
        return this.itemOptionGroupEntities;
    }

    public final String getListingsId() {
        return this.listingsId;
    }

    public final String getOptionDisplayStr() {
        return this.optionDisplayStr;
    }

    public final String getPoi() {
        return this.poi;
    }

    public final HKDLProductCatalog getProduct() {
        return this.product;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final Date getShowtime() {
        return this.showtime;
    }

    public final Date getShowtimeTo() {
        return this.showtimeTo;
    }

    public final Double getTotalPriceOfRow() {
        return this.totalPriceOfRow;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.basketItemId) * 31) + this.listingsId.hashCode()) * 31) + this.productId.hashCode()) * 31;
        HKDLProductCatalog hKDLProductCatalog = this.product;
        int iHashCode2 = (((((((iHashCode + (hKDLProductCatalog == null ? 0 : hKDLProductCatalog.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31) + this.poi.hashCode()) * 31) + Integer.hashCode(this.eventId)) * 31;
        Date date = this.showtime;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.showtimeTo;
        int iHashCode4 = (((((((iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.basketEntityIds.hashCode()) * 31) + this.itemOptionGroupEntities.hashCode()) * 31;
        String str = this.optionDisplayStr;
        int iHashCode5 = (((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.basketItems.hashCode()) * 31) + this.diffKey.hashCode()) * 31;
        String str2 = this.existingReferenceId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.allReferenceIds;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Double d = this.totalPriceOfRow;
        return iHashCode7 + (d != null ? d.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final void setAllReferenceIds(List<String> list) {
        this.allReferenceIds = list;
    }

    public final void setExistingReferenceId(String str) {
        this.existingReferenceId = str;
    }

    public final void setTotalPriceOfRow(Double d) {
        this.totalPriceOfRow = d;
    }

    public String toString() {
        return "BasketItem(basketItemId=" + this.basketItemId + ", listingsId=" + this.listingsId + ", productId=" + this.productId + ", product=" + this.product + ", quantity=" + this.quantity + ", poi=" + this.poi + ", eventId=" + this.eventId + ", showtime=" + this.showtime + ", showtimeTo=" + this.showtimeTo + ", isAvailable=" + this.isAvailable + ", basketEntityIds=" + this.basketEntityIds + ", itemOptionGroupEntities=" + this.itemOptionGroupEntities + ", optionDisplayStr=" + this.optionDisplayStr + ", basketItems=" + this.basketItems + ", diffKey=" + this.diffKey + ", existingReferenceId=" + this.existingReferenceId + ", allReferenceIds=" + this.allReferenceIds + ", totalPriceOfRow=" + this.totalPriceOfRow + ")";
    }

    public /* synthetic */ BasketItem(int i, String str, String str2, HKDLProductCatalog hKDLProductCatalog, int i2, String str3, int i3, Date date, Date date2, boolean z, List list, List list2, String str4, List list3, String str5, String str6, List list4, Double d, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, hKDLProductCatalog, i2, str3, i3, date, date2, z, (i4 & 1024) != 0 ? CollectionsKt.emptyList() : list, list2, (i4 & C4Constants.DocumentFlags.EXISTS) != 0 ? null : str4, list3, str5, (32768 & i4) != 0 ? null : str6, (65536 & i4) != 0 ? null : list4, (i4 & 131072) != 0 ? null : d);
    }
}
