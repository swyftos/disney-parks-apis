package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.LocalBasketDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007JW\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nJ\u0016\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\nJ\u001c\u0010$\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0006\u0010\u001b\u001a\u00020\nJ\u0014\u0010&\u001a\u00020\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007J\u0014\u0010(\u001a\u00020\r2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007J\u0014\u0010*\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductBasketRepository;", C4Constants.LogDomain.DEFAULT, "localBasketDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalBasketDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalBasketDataSource;)V", "getBasketProduct", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "listingsId", C4Constants.LogDomain.DEFAULT, "productId", "updateProductQuantity", C4Constants.LogDomain.DEFAULT, "productCount", C4Constants.LogDomain.DEFAULT, "getBasketItemsWithOption", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "basketItemEntityIds", "getNotReadyBasketItemsWithOptions", "insertBasketProduct", C4Constants.LogDomain.DEFAULT, "eventId", "showtime", "Ljava/util/Date;", "showtimeTo", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "referenceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)J", "insertItemOptionGroupEntity", "basketItemEntityId", "parentItemId", "parentItemOptionGroupId", "insertItemOptionEntity", "itemOptionGroupEntityId", "itemOptionId", "updateReferenceIdByEntityIds", "basketEntityIds", "markBasketItemAsDeleted", "entityId", "removeItemOptionGroupEntityByIds", "itemOptionGroupEntityIds", "updateUnavailableEntities", "entityIds", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProductBasketRepository {
    public static final int $stable = 8;
    private final LocalBasketDataSource localBasketDataSource;

    @Inject
    public ProductBasketRepository(LocalBasketDataSource localBasketDataSource) {
        Intrinsics.checkNotNullParameter(localBasketDataSource, "localBasketDataSource");
        this.localBasketDataSource = localBasketDataSource;
    }

    public static /* synthetic */ long insertBasketProduct$default(ProductBasketRepository productBasketRepository, String str, String str2, Integer num, Date date, Date date2, String str3, String str4, int i, Object obj) {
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
        return productBasketRepository.insertBasketProduct(str, str2, num, date, date2, str3, str4);
    }

    public final List<BasketItemWithItemOptionGroupEntity> getBasketItemsWithOption(List<Integer> basketItemEntityIds) {
        Intrinsics.checkNotNullParameter(basketItemEntityIds, "basketItemEntityIds");
        return this.localBasketDataSource.getBasketItemsWithOption(basketItemEntityIds);
    }

    public final List<BasketItemEntity> getBasketProduct(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.localBasketDataSource.getBasketProduct(listingsId, productId);
    }

    public final List<BasketItemWithItemOptionGroupEntity> getNotReadyBasketItemsWithOptions() {
        return this.localBasketDataSource.getNotReadyBasketItemsWithOptions();
    }

    public final long insertBasketProduct(String listingsId, String productId, Integer eventId, Date showtime, Date showtimeTo, String poiCode, String referenceId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.localBasketDataSource.insertBasketProduct(listingsId, productId, eventId, showtime, showtimeTo, poiCode, referenceId);
    }

    public final long insertItemOptionEntity(long itemOptionGroupEntityId, String itemOptionId) {
        Intrinsics.checkNotNullParameter(itemOptionId, "itemOptionId");
        return this.localBasketDataSource.insertItemOptionEntity(itemOptionGroupEntityId, itemOptionId);
    }

    public final long insertItemOptionGroupEntity(int basketItemEntityId, String parentItemId, String parentItemOptionGroupId) {
        Intrinsics.checkNotNullParameter(parentItemId, "parentItemId");
        Intrinsics.checkNotNullParameter(parentItemOptionGroupId, "parentItemOptionGroupId");
        return this.localBasketDataSource.insertItemOptionGroupEntity(basketItemEntityId, parentItemId, parentItemOptionGroupId);
    }

    public final void markBasketItemAsDeleted(List<Integer> entityId) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.localBasketDataSource.markBasketItemAsDeleted(entityId);
    }

    public final int productCount(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.localBasketDataSource.productCount(listingsId, productId);
    }

    public final void removeItemOptionGroupEntityByIds(List<Long> itemOptionGroupEntityIds) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntityIds, "itemOptionGroupEntityIds");
        this.localBasketDataSource.removeItemOptionGroupEntityByIds(itemOptionGroupEntityIds);
    }

    public final void updateProductQuantity(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        LocalBasketDataSource.insertBasketProduct$default(this.localBasketDataSource, listingsId, productId, null, null, null, null, null, 124, null);
    }

    public final void updateReferenceIdByEntityIds(List<Integer> basketEntityIds, String referenceId) {
        Intrinsics.checkNotNullParameter(basketEntityIds, "basketEntityIds");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        this.localBasketDataSource.updateReferenceIdByEntityIds(basketEntityIds, referenceId);
    }

    public final void updateUnavailableEntities(List<Integer> entityIds) {
        Intrinsics.checkNotNullParameter(entityIds, "entityIds");
        this.localBasketDataSource.updateUnavailableEntities(entityIds);
    }
}
