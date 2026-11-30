package com.disney.commerce.hkdlcommercelib.repos.database;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H'J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H'J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH'J\u0016\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u001e\u0010\u001f\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010!\u001a\u00020\u0007H'J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0016\u0010#\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H'J\b\u0010%\u001a\u00020\u001dH'J\u0016\u0010&\u001a\u00020\u001d2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H'J\u0016\u0010(\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H\u0017¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao;", C4Constants.LogDomain.DEFAULT, "allBasketList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "basketList", "listingsId", C4Constants.LogDomain.DEFAULT, "product", "productId", "count", C4Constants.LogDomain.DEFAULT, "productCount", "getBasketItemsWithOptions", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "getBasketItemWithOptions", "getBasketItemWithOptionsByIds", "basketEntityIds", "getNotReadyBasketItemsWithOptions", "insertBasketItemEntity", C4Constants.LogDomain.DEFAULT, "basketItemEntity", "insertItemOptionGroupEntity", "itemOptionGroupEntity", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "insertItemOptionEntity", "itemOptionEntity", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", "updateUnavailableEntities", C4Constants.LogDomain.DEFAULT, "entityIds", "updateReferenceIdByEntityIds", "basketItemEntityIds", "referenceId", "removeUnavailableItems", "removeItems", "removeAll", "removeAllBasket", "removeItemOptionGroupEntityByIds", "itemOptionGroupEntityIds", "markBasketItemsAsDeleted", "resetNotReadyBasketItems", "resetMarkAsDeletedBasketItems", "resetBasketItems", "setBasketItemsReady", "removeMarkAsDeletedBasketItems", "updateBasketItemsIfCalculateSuccess", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BasketDao {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        @Deprecated
        public static void resetBasketItems(BasketDao basketDao, String str) {
            Intrinsics.checkNotNullParameter(str, "listingsId");
            BasketDao.super.resetBasketItems(str);
        }

        @Deprecated
        public static void updateBasketItemsIfCalculateSuccess(BasketDao basketDao, String str) {
            Intrinsics.checkNotNullParameter(str, "listingsId");
            BasketDao.super.updateBasketItemsIfCalculateSuccess(str);
        }
    }

    List<BasketItemEntity> allBasketList();

    List<BasketItemEntity> basketList(String listingsId);

    int count(String listingsId);

    List<BasketItemWithItemOptionGroupEntity> getBasketItemWithOptions(String listingsId, String productId);

    List<BasketItemWithItemOptionGroupEntity> getBasketItemWithOptionsByIds(List<Integer> basketEntityIds);

    List<BasketItemWithItemOptionGroupEntity> getBasketItemsWithOptions(String listingsId);

    List<BasketItemWithItemOptionGroupEntity> getNotReadyBasketItemsWithOptions();

    long insertBasketItemEntity(BasketItemEntity basketItemEntity);

    long insertItemOptionEntity(ItemOptionEntity itemOptionEntity);

    long insertItemOptionGroupEntity(ItemOptionGroupEntity itemOptionGroupEntity);

    void markBasketItemsAsDeleted(List<Integer> basketItemEntityIds);

    List<BasketItemEntity> product(String listingsId, String productId);

    int productCount(String listingsId, String productId);

    void removeAll(String listingsId);

    void removeAllBasket();

    void removeItemOptionGroupEntityByIds(List<Long> itemOptionGroupEntityIds);

    void removeItems(List<Integer> basketItemEntityIds);

    void removeMarkAsDeletedBasketItems(String listingsId);

    void removeUnavailableItems(String listingsId);

    default void resetBasketItems(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        resetNotReadyBasketItems(listingsId);
        resetMarkAsDeletedBasketItems(listingsId);
    }

    void resetMarkAsDeletedBasketItems(String listingsId);

    void resetNotReadyBasketItems(String listingsId);

    void setBasketItemsReady(String listingsId);

    default void updateBasketItemsIfCalculateSuccess(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        removeMarkAsDeletedBasketItems(listingsId);
        setBasketItemsReady(listingsId);
    }

    void updateReferenceIdByEntityIds(List<Integer> basketItemEntityIds, String referenceId);

    void updateUnavailableEntities(List<Integer> entityIds);
}
