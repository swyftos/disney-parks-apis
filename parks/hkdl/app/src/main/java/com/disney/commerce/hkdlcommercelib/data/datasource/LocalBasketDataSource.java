package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007JW\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nJ\u0016\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\nJ\u001c\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0006\u0010\u001d\u001a\u00020\nJ\u0014\u0010)\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\u000e\u0010+\u001a\u00020'2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010,\u001a\u00020'J\u0014\u0010-\u001a\u00020'2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007J\u000e\u0010/\u001a\u00020'2\u0006\u0010\t\u001a\u00020\nJ\u0014\u00100\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\u0014\u00101\u001a\u00020'2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\u000e\u00103\u001a\u00020'2\u0006\u0010\t\u001a\u00020\nJ\u000e\u00104\u001a\u00020'2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalBasketDataSource;", C4Constants.LogDomain.DEFAULT, "commerceDatabase", "Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;)V", "getBasketProduct", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "listingsId", C4Constants.LogDomain.DEFAULT, "productId", "getAllBasketProductList", "getBasketProductList", "count", C4Constants.LogDomain.DEFAULT, "productCount", "getBasket", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "getBasketItemsWithOption", "basketItemEntityIds", "getNotReadyBasketItemsWithOptions", "insertBasketProduct", C4Constants.LogDomain.DEFAULT, "eventId", "showtime", "Ljava/util/Date;", "showtimeTo", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "referenceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)J", "insertItemOptionGroupEntity", "basketItemEntityId", "parentItemId", "parentItemOptionGroupId", "insertItemOptionEntity", "itemOptionGroupEntityId", "itemOptionId", "updateReferenceIdByEntityIds", C4Constants.LogDomain.DEFAULT, "basketEntityIds", "updateUnavailableEntities", "entityIds", "removeAll", "removeAllBasket", "removeItemOptionGroupEntityByIds", "itemOptionGroupEntityIds", "removeUnavailableItems", "removeItems", "markBasketItemAsDeleted", "entityId", "rollBackBasket", "readyBasket", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocalBasketDataSource {
    public static final int $stable = 8;
    private final HKDLCommerceDatabase commerceDatabase;

    @Inject
    public LocalBasketDataSource(HKDLCommerceDatabase hKDLCommerceDatabase) {
        Intrinsics.checkNotNullParameter(hKDLCommerceDatabase, "commerceDatabase");
        this.commerceDatabase = hKDLCommerceDatabase;
    }

    public static /* synthetic */ List getBasket$default(LocalBasketDataSource localBasketDataSource, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return localBasketDataSource.getBasket(str, str2);
    }

    public static /* synthetic */ long insertBasketProduct$default(LocalBasketDataSource localBasketDataSource, String str, String str2, Integer num, Date date, Date date2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            date = null;
        }
        if ((i & 16) != 0) {
            date2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        return localBasketDataSource.insertBasketProduct(str, str2, num, date, date2, str3, str4);
    }

    public final int count(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return this.commerceDatabase.basketDao().count(listingsId);
    }

    public final List<BasketItemEntity> getAllBasketProductList() {
        return this.commerceDatabase.basketDao().allBasketList();
    }

    public final List<BasketItemWithItemOptionGroupEntity> getBasket(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return productId != null ? this.commerceDatabase.basketDao().getBasketItemWithOptions(listingsId, productId) : this.commerceDatabase.basketDao().getBasketItemsWithOptions(listingsId);
    }

    public final List<BasketItemWithItemOptionGroupEntity> getBasketItemsWithOption(List<Integer> basketItemEntityIds) {
        Intrinsics.checkNotNullParameter(basketItemEntityIds, "basketItemEntityIds");
        return this.commerceDatabase.basketDao().getBasketItemWithOptionsByIds(basketItemEntityIds);
    }

    public final List<BasketItemEntity> getBasketProduct(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.commerceDatabase.basketDao().product(listingsId, productId);
    }

    public final List<BasketItemEntity> getBasketProductList(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return this.commerceDatabase.basketDao().basketList(listingsId);
    }

    public final List<BasketItemWithItemOptionGroupEntity> getNotReadyBasketItemsWithOptions() {
        return this.commerceDatabase.basketDao().getNotReadyBasketItemsWithOptions();
    }

    public final long insertBasketProduct(String listingsId, String productId, Integer eventId, Date showtime, Date showtimeTo, String poiCode, String referenceId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.commerceDatabase.basketDao().insertBasketItemEntity(new BasketItemEntity(0, productId, 1, poiCode == null ? C4Constants.LogDomain.DEFAULT : poiCode, eventId != null ? eventId.intValue() : -1, showtime, showtimeTo, false, listingsId, false, false, referenceId, 1665, null));
    }

    public final long insertItemOptionEntity(long itemOptionGroupEntityId, String itemOptionId) {
        Intrinsics.checkNotNullParameter(itemOptionId, "itemOptionId");
        return this.commerceDatabase.basketDao().insertItemOptionEntity(new ItemOptionEntity(0L, itemOptionGroupEntityId, itemOptionId, 1, null));
    }

    public final long insertItemOptionGroupEntity(int basketItemEntityId, String parentItemId, String parentItemOptionGroupId) {
        Intrinsics.checkNotNullParameter(parentItemId, "parentItemId");
        Intrinsics.checkNotNullParameter(parentItemOptionGroupId, "parentItemOptionGroupId");
        return this.commerceDatabase.basketDao().insertItemOptionGroupEntity(new ItemOptionGroupEntity(0L, basketItemEntityId, parentItemId, parentItemOptionGroupId, null, 17, null));
    }

    public final void markBasketItemAsDeleted(List<Integer> entityId) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.commerceDatabase.basketDao().markBasketItemsAsDeleted(entityId);
    }

    public final int productCount(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.commerceDatabase.basketDao().productCount(listingsId, productId);
    }

    public final void readyBasket(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.commerceDatabase.basketDao().updateBasketItemsIfCalculateSuccess(listingsId);
    }

    public final void removeAll(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.commerceDatabase.basketDao().removeAll(listingsId);
    }

    public final void removeAllBasket() {
        this.commerceDatabase.basketDao().removeAllBasket();
    }

    public final void removeItemOptionGroupEntityByIds(List<Long> itemOptionGroupEntityIds) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntityIds, "itemOptionGroupEntityIds");
        this.commerceDatabase.basketDao().removeItemOptionGroupEntityByIds(itemOptionGroupEntityIds);
    }

    public final void removeItems(List<Integer> entityIds) {
        Intrinsics.checkNotNullParameter(entityIds, "entityIds");
        this.commerceDatabase.basketDao().removeItems(entityIds);
    }

    public final void removeUnavailableItems(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.commerceDatabase.basketDao().removeUnavailableItems(listingsId);
    }

    public final void rollBackBasket(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.commerceDatabase.basketDao().resetBasketItems(listingsId);
    }

    public final void updateReferenceIdByEntityIds(List<Integer> basketEntityIds, String referenceId) {
        Intrinsics.checkNotNullParameter(basketEntityIds, "basketEntityIds");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        this.commerceDatabase.basketDao().updateReferenceIdByEntityIds(basketEntityIds, referenceId);
    }

    public final void updateUnavailableEntities(List<Integer> entityIds) {
        Intrinsics.checkNotNullParameter(entityIds, "entityIds");
        this.commerceDatabase.basketDao().updateUnavailableEntities(entityIds);
    }
}
