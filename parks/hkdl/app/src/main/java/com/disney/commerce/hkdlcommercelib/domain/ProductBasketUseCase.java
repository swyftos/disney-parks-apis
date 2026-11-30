package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.data.repository.BasketRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductBasketRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketItem;
import com.disney.commerce.hkdlcommercelib.domain.mapper.BasketMapper;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntityKt;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001CB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0014J-\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ#\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0002\u0010\u001eJ@\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cJ@\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cJ\u001c\u0010#\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0016\u0010$\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cJW\u0010(\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u00100J\u001e\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u000fJ\u0016\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\u000fJ\u0014\u00108\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cJ\u000e\u0010;\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010<\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010=\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010>\u001a\u000209J\u0014\u0010?\u001a\u0002092\f\u0010@\u001a\b\u0012\u0004\u0012\u00020)0\u001cJ\u000e\u0010A\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010B\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "productBasketRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductBasketRepository;", "basketRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;", "productListRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository;", "<init>", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductBasketRepository;Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository;)V", "isReachedProductMaxLimit", C4Constants.LogDomain.DEFAULT, "listingsId", C4Constants.LogDomain.DEFAULT, "productId", "maxQtyAllowedPerOrder", C4Constants.LogDomain.DEFAULT, "maxQuantityPerTransaction", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;)Z", "addProductToBasket", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase$ProductResult;", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;)Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase$ProductResult;", "count", "sumOriginalPrice", C4Constants.LogDomain.DEFAULT, "productList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Double;", "getBasketItemsWithGrouping", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "previousProductList", "getBasketItemsGroupedByReferenceId", "updateReferenceIdIfNeeded", "getBasketItemCountForProduct", "getBasketItemsWithOption", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "basketItemEntityIds", "insertBasketEntity", C4Constants.LogDomain.DEFAULT, "eventId", "showtime", "Ljava/util/Date;", "showtimeTo", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "referenceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)J", "insertItemOptionGroupEntity", "basketItemEntityId", "parentItemId", "parentItemOptionGroupId", "insertItemOptionEntity", "itemOptionGroupEntityId", "itemOptionId", "markBasketItemAsDeleted", C4Constants.LogDomain.DEFAULT, "entityId", "readyBasket", "rollBackBasket", "removeAll", "removeAllBasket", "removeItemOptionGroupEntityByIds", "itemOptionGroupEntityIds", "removeUnavailableItems", "removeItems", "ProductResult", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductBasketUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductBasketUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,340:1\n1#2:341\n1#2:370\n1#2:398\n1563#3:342\n1634#3,3:343\n1491#3:346\n1516#3,3:347\n1519#3,3:357\n1056#3:373\n774#3:374\n865#3:375\n1788#3,4:376\n866#3:380\n1869#3:381\n1788#3,4:382\n295#3,2:386\n1617#3,9:388\n1869#3:397\n1870#3:399\n1626#3:400\n1870#3:401\n382#4,7:350\n136#5,9:360\n216#5:369\n217#5:371\n145#5:372\n*S KotlinDebug\n*F\n+ 1 ProductBasketUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase\n*L\n180#1:370\n231#1:398\n135#1:342\n135#1:343,3\n179#1:346\n179#1:347,3\n179#1:357,3\n189#1:373\n191#1:374\n191#1:375\n194#1:376,4\n191#1:380\n197#1:381\n209#1:382,4\n221#1:386,2\n231#1:388,9\n231#1:397\n231#1:399\n231#1:400\n197#1:401\n179#1:350,7\n180#1:360,9\n180#1:369\n180#1:371\n180#1:372\n*E\n"})
public final class ProductBasketUseCase {
    public static final int $stable = 8;
    private final Context applicationContext;
    private final BasketRepository basketRepository;
    private final ProductBasketRepository productBasketRepository;
    private final ProductListRepository productListRepository;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase$ProductResult;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", CommerceConstants.WEB_PAYMENT_STATUS_SUCCESS, "EXCEED_MAX_ALLOWED", "EXCEED_MAX_TRANSACTION_ALLOWED", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum ProductResult {
        SUCCESS,
        EXCEED_MAX_ALLOWED,
        EXCEED_MAX_TRANSACTION_ALLOWED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ProductResult> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public ProductBasketUseCase(Context context, ProductBasketRepository productBasketRepository, BasketRepository basketRepository, ProductListRepository productListRepository) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(productBasketRepository, "productBasketRepository");
        Intrinsics.checkNotNullParameter(basketRepository, "basketRepository");
        Intrinsics.checkNotNullParameter(productListRepository, "productListRepository");
        this.applicationContext = context;
        this.productBasketRepository = productBasketRepository;
        this.basketRepository = basketRepository;
        this.productListRepository = productListRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getBasketItemsGroupedByReferenceId$default(ProductBasketUseCase productBasketUseCase, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        return productBasketUseCase.getBasketItemsGroupedByReferenceId(str, str2, list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getBasketItemsWithGrouping$default(ProductBasketUseCase productBasketUseCase, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        return productBasketUseCase.getBasketItemsWithGrouping(str, str2, list, list2);
    }

    public static /* synthetic */ long insertBasketEntity$default(ProductBasketUseCase productBasketUseCase, String str, String str2, Integer num, Date date, Date date2, String str3, String str4, int i, Object obj) {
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
        return productBasketUseCase.insertBasketEntity(str, str2, num, date, date2, str3, str4);
    }

    public final ProductResult addProductToBasket(String listingsId, String productId, int maxQtyAllowedPerOrder, Integer maxQuantityPerTransaction) {
        ProductResult productResult;
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (maxQtyAllowedPerOrder == 0) {
            return ProductResult.EXCEED_MAX_ALLOWED;
        }
        Iterator<T> it = this.productBasketRepository.getBasketProduct(listingsId, productId).iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((BasketItemEntity) it.next()).getQuantity();
        }
        int i = quantity + 1;
        if (i > maxQtyAllowedPerOrder) {
            return ProductResult.EXCEED_MAX_ALLOWED;
        }
        int iIntValue = maxQuantityPerTransaction != null ? maxQuantityPerTransaction.intValue() : 20;
        int iCount = count(listingsId) + 1;
        if (iCount > iIntValue) {
            return ProductResult.EXCEED_MAX_TRANSACTION_ALLOWED;
        }
        if (i == maxQtyAllowedPerOrder) {
            productResult = ProductResult.EXCEED_MAX_ALLOWED;
        } else {
            productResult = iCount == iIntValue ? ProductResult.EXCEED_MAX_TRANSACTION_ALLOWED : ProductResult.SUCCESS;
        }
        this.productBasketRepository.updateProductQuantity(listingsId, productId);
        return productResult;
    }

    public final int count(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return this.basketRepository.count(listingsId);
    }

    public final int getBasketItemCountForProduct(String listingsId, String productId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.productBasketRepository.productCount(listingsId, productId);
    }

    public final List<BasketItem> getBasketItemsGroupedByReferenceId(String listingsId, String productId, List<HKDLProductCatalog> productList, List<HKDLProductCatalog> previousProductList) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productList, "productList");
        return BasketMapper.INSTANCE.mapBasketGroupedByReferenceId(CommerceXKt.asCommerceComponent(this.applicationContext).getCommonResourceManager(), CommerceXKt.asCommerceComponent(this.applicationContext).getFacilityRepository(), this.basketRepository.getBasketItems(listingsId, productId), productList, previousProductList);
    }

    public final List<BasketItem> getBasketItemsWithGrouping(String listingsId, String productId, List<HKDLProductCatalog> productList, List<HKDLProductCatalog> previousProductList) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productList, "productList");
        return BasketMapper.INSTANCE.mapBasket(CommerceXKt.asCommerceComponent(this.applicationContext).getCommonResourceManager(), CommerceXKt.asCommerceComponent(this.applicationContext).getFacilityRepository(), this.basketRepository.getBasketItems(listingsId, productId), productList, previousProductList);
    }

    public final List<BasketItemWithItemOptionGroupEntity> getBasketItemsWithOption(List<Integer> basketItemEntityIds) {
        Intrinsics.checkNotNullParameter(basketItemEntityIds, "basketItemEntityIds");
        return this.productBasketRepository.getBasketItemsWithOption(basketItemEntityIds);
    }

    public final long insertBasketEntity(String listingsId, String productId, Integer eventId, Date showtime, Date showtimeTo, String poiCode, String referenceId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return this.productBasketRepository.insertBasketProduct(listingsId, productId, eventId, showtime, showtimeTo, poiCode, referenceId);
    }

    public final long insertItemOptionEntity(long itemOptionGroupEntityId, String itemOptionId) {
        Intrinsics.checkNotNullParameter(itemOptionId, "itemOptionId");
        return this.productBasketRepository.insertItemOptionEntity(itemOptionGroupEntityId, itemOptionId);
    }

    public final long insertItemOptionGroupEntity(int basketItemEntityId, String parentItemId, String parentItemOptionGroupId) {
        Intrinsics.checkNotNullParameter(parentItemId, "parentItemId");
        Intrinsics.checkNotNullParameter(parentItemOptionGroupId, "parentItemOptionGroupId");
        return this.productBasketRepository.insertItemOptionGroupEntity(basketItemEntityId, parentItemId, parentItemOptionGroupId);
    }

    public final boolean isReachedProductMaxLimit(String listingsId, String productId, int maxQtyAllowedPerOrder, Integer maxQuantityPerTransaction) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (maxQtyAllowedPerOrder == 0) {
            return true;
        }
        Iterator<T> it = this.productBasketRepository.getBasketProduct(listingsId, productId).iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((BasketItemEntity) it.next()).getQuantity();
        }
        if (quantity >= maxQtyAllowedPerOrder) {
            return true;
        }
        return count(listingsId) >= (maxQuantityPerTransaction != null ? maxQuantityPerTransaction.intValue() : 20);
    }

    public final void markBasketItemAsDeleted(List<Integer> entityId) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.productBasketRepository.markBasketItemAsDeleted(entityId);
    }

    public final void readyBasket(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.basketRepository.readyBasket(listingsId);
    }

    public final void removeAll(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.basketRepository.removeAll(listingsId);
    }

    public final void removeAllBasket() {
        this.basketRepository.removeAllBasket();
    }

    public final void removeItemOptionGroupEntityByIds(List<Long> itemOptionGroupEntityIds) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntityIds, "itemOptionGroupEntityIds");
        this.productBasketRepository.removeItemOptionGroupEntityByIds(itemOptionGroupEntityIds);
    }

    public final void removeItems(List<Integer> entityId) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.basketRepository.removeItems(entityId);
    }

    public final void removeUnavailableItems(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.basketRepository.removeUnavailableItems(listingsId);
    }

    public final void rollBackBasket(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        this.basketRepository.rollBackBasket(listingsId);
    }

    public final Double sumOriginalPrice(String listingsId, List<HKDLProductCatalog> productList) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productList, "productList");
        List<BasketItemEntity> basketProductList = this.basketRepository.getBasketProductList(listingsId);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(basketProductList, 10));
        Iterator<T> it = basketProductList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((BasketItemEntity) it.next()).getId()));
        }
        return BasketItemEntityKt.sumTotalPriceWithOptionItem(this.productBasketRepository.getBasketItemsWithOption(arrayList), productList);
    }

    public final boolean updateReferenceIdIfNeeded(String listingsId, List<HKDLProductCatalog> productList) {
        int i;
        Object next;
        int i2;
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(productList, "productList");
        List<BasketItemWithItemOptionGroupEntity> basketItems = this.basketRepository.getBasketItems(listingsId, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : basketItems) {
            String strMapBasketItemGroupById = BasketMapper.INSTANCE.mapBasketItemGroupById((BasketItemWithItemOptionGroupEntity) obj);
            Object arrayList = linkedHashMap.get(strMapBasketItemGroupById);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strMapBasketItemGroupById, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            List<HKDLProductCatalog> list = productList;
            BasketItem basketItemMapBasketItem$default = BasketMapper.Companion.mapBasketItem$default(BasketMapper.INSTANCE, CommerceXKt.asCommerceComponent(this.applicationContext).getCommonResourceManager(), CommerceXKt.asCommerceComponent(this.applicationContext).getFacilityRepository(), (String) entry.getKey(), (List) entry.getValue(), list, null, 32, null);
            if (basketItemMapBasketItem$default != null) {
                arrayList2.add(basketItemMapBasketItem$default);
            }
            productList = list;
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductBasketUseCase$updateReferenceIdIfNeeded$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((BasketItem) t).getBasketItemId()), Integer.valueOf(((BasketItem) t2).getBasketItemId()));
            }
        });
        ArrayList<BasketItem> arrayList3 = new ArrayList();
        Iterator it = listSortedWith.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            List<String> allReferenceIds = ((BasketItem) next2).getAllReferenceIds();
            if (allReferenceIds != null) {
                List<String> list2 = allReferenceIds;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it2 = list2.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((String) it2.next()) == null && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i2 <= 0 && CollectionsKt.toSet(list2).size() < 2) {
                    z = false;
                }
            }
            if (z) {
                arrayList3.add(next2);
            }
        }
        boolean z2 = false;
        for (BasketItem basketItem : arrayList3) {
            List<String> allReferenceIds2 = basketItem.getAllReferenceIds();
            if (allReferenceIds2 == null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                this.productBasketRepository.updateReferenceIdByEntityIds(basketItem.getBasketEntityIds(), string);
            } else {
                List<String> list3 = allReferenceIds2;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<T> it3 = list3.iterator();
                    i = 0;
                    while (it3.hasNext()) {
                        if ((((String) it3.next()) != null) && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i > 0) {
                    Set set = CollectionsKt.toSet(CollectionsKt.filterNotNull(list3));
                    if (set.size() == 1) {
                        Iterator<T> it4 = list3.iterator();
                        do {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                        } while (!(((String) next) != null));
                        String str = (String) next;
                        if (str != null) {
                            this.productBasketRepository.updateReferenceIdByEntityIds(basketItem.getBasketEntityIds(), str);
                        }
                    } else {
                        List<BasketItemWithItemOptionGroupEntity> notReadyBasketItemsWithOptions = this.productBasketRepository.getNotReadyBasketItemsWithOptions();
                        ArrayList arrayList4 = new ArrayList();
                        Iterator<T> it5 = notReadyBasketItemsWithOptions.iterator();
                        while (it5.hasNext()) {
                            String referenceId = ((BasketItemWithItemOptionGroupEntity) it5.next()).getBasketItem().getReferenceId();
                            if (referenceId != null) {
                                arrayList4.add(referenceId);
                            }
                        }
                        String str2 = (String) CollectionsKt.firstOrNull(SetsKt.minus(set, CollectionsKt.toSet(arrayList4)));
                        if (str2 != null) {
                            this.productBasketRepository.updateReferenceIdByEntityIds(basketItem.getBasketEntityIds(), str2);
                        } else {
                            String string2 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            this.productBasketRepository.updateReferenceIdByEntityIds(basketItem.getBasketEntityIds(), string2);
                        }
                    }
                } else {
                    String string3 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    this.productBasketRepository.updateReferenceIdByEntityIds(basketItem.getBasketEntityIds(), string3);
                }
            }
            z2 = true;
        }
        return z2;
    }
}
