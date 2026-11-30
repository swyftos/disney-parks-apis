package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.LocalBasketDataSource;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u0015\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;", C4Constants.LogDomain.DEFAULT, "localBasketDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalBasketDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalBasketDataSource;)V", "getBasketItems", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "listingsId", C4Constants.LogDomain.DEFAULT, "productId", "getAllBasketProductList", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "getBasketProductList", "count", C4Constants.LogDomain.DEFAULT, "readyBasket", C4Constants.LogDomain.DEFAULT, "rollBackBasket", "removeUnavailableItems", "removeItems", "entityIds", "removeAll", "removeAllBasket", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BasketRepository {
    public static final int $stable = 8;
    private final LocalBasketDataSource localBasketDataSource;

    @Inject
    public BasketRepository(LocalBasketDataSource localBasketDataSource) {
        Intrinsics.checkNotNullParameter(localBasketDataSource, "localBasketDataSource");
        this.localBasketDataSource = localBasketDataSource;
    }

    public static /* synthetic */ List getBasketItems$default(BasketRepository basketRepository, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return basketRepository.getBasketItems(str, str2);
    }

    public final int count(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return this.localBasketDataSource.count(listingsId);
    }

    public final List<BasketItemEntity> getAllBasketProductList() {
        return this.localBasketDataSource.getAllBasketProductList();
    }

    public final List<BasketItemWithItemOptionGroupEntity> getBasketItems(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return this.localBasketDataSource.getBasket(listingsId, productId);
    }

    public final List<BasketItemEntity> getBasketProductList(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return this.localBasketDataSource.getBasketProductList(listingsId);
    }

    public final void readyBasket(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.localBasketDataSource.readyBasket(listingsId);
    }

    public final void removeAll(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.localBasketDataSource.removeAll(listingsId);
    }

    public final void removeAllBasket() {
        this.localBasketDataSource.removeAllBasket();
    }

    public final void removeItems(List<Integer> entityIds) {
        Intrinsics.checkNotNullParameter(entityIds, "entityIds");
        this.localBasketDataSource.removeItems(entityIds);
    }

    public final void removeUnavailableItems(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.localBasketDataSource.removeUnavailableItems(listingsId);
    }

    public final void rollBackBasket(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.localBasketDataSource.rollBackBasket(listingsId);
    }
}
