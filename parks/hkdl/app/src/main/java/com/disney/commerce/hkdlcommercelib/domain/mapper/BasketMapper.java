package com.disney.commerce.hkdlcommercelib.domain.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketItem;
import com.disney.commerce.hkdlcommercelib.features.checkout.mapper.CheckoutMapper;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateOrderOption;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateProductDetail;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateProductItem;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateSelectedItemOption;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateVoucher;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.utilities.DateTimeUtils;
import com.disney.wdpro.facility.model.Facility;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import js.m;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/mapper/BasketMapper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BasketMapper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JQ\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 JU\u0010#\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b#\u0010$JW\u00100\u001a\u00020/2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010'\u001a\u00020&2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/mapper/BasketMapper$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "item", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateSelectedItemOption;", "mapOptionRequest", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;)Ljava/util/List;", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "basket", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "product", C4Constants.LogDomain.DEFAULT, "mapShowtimeOptionString", "(Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;)Ljava/lang/String;", "Ljs/m;", "facilityRepository", "mapPoiName", "(Ljs/m;Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;)Ljava/lang/String;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "basketItemList", "productList", "previousProductList", "mapBasket", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Ljs/m;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "mapBasketGroupedByReferenceId", "basketItem", "mapBasketItemGroupById", "(Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;)Ljava/lang/String;", "diffKey", "basketItemDataList", "mapBasketItem", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Ljs/m;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "items", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listingsConfig", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateVoucher;", "vouchers", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "cardResponse", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;", "orderOptions", "fulfillmentLocation", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;", "basketItemToCreateBasketRequest", "(Ljava/util/List;Lcom/disney/hkdlcore/data/model/OnePlatformListing;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;Ljava/lang/String;)Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nBasketMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasketMapper.kt\ncom/disney/commerce/hkdlcommercelib/domain/mapper/BasketMapper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1491#2:282\n1516#2,3:283\n1519#2,3:293\n1056#2:309\n774#2:310\n865#2,2:311\n1491#2:313\n1516#2,3:314\n1519#2,3:324\n1056#2:340\n2423#2,14:341\n1563#2:355\n1634#2,3:356\n1563#2:359\n1634#2,3:360\n1788#2,4:363\n1563#2:367\n1634#2,3:368\n1563#2:371\n1634#2,2:372\n1563#2:374\n1634#2,3:375\n1636#2:378\n1056#2:379\n382#3,7:286\n382#3,7:317\n136#4,9:296\n216#4:305\n217#4:307\n145#4:308\n136#4,9:327\n216#4:336\n217#4:338\n145#4:339\n1#5:306\n1#5:337\n*S KotlinDebug\n*F\n+ 1 BasketMapper.kt\ncom/disney/commerce/hkdlcommercelib/domain/mapper/BasketMapper$Companion\n*L\n33#1:282\n33#1:283,3\n33#1:293,3\n45#1:309\n56#1:310\n56#1:311,2\n57#1:313\n57#1:314,3\n57#1:324,3\n74#1:340\n120#1:341,14\n134#1:355\n134#1:356,3\n167#1:359\n167#1:360,3\n169#1:363,4\n211#1:367\n211#1:368,3\n242#1:371\n242#1:372,2\n244#1:374\n244#1:375,3\n242#1:378\n91#1:379\n33#1:286,7\n57#1:317,7\n35#1:296,9\n35#1:305\n35#1:307\n35#1:308\n59#1:327,9\n59#1:336\n59#1:338\n59#1:339\n35#1:306\n59#1:337\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BasketCreateRequest basketItemToCreateBasketRequest$default(Companion companion, List list, OnePlatformListing onePlatformListing, List list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                list2 = null;
            }
            if ((i & 8) != 0) {
                cardResponse = null;
            }
            if ((i & 32) != 0) {
                str = null;
            }
            return companion.basketItemToCreateBasketRequest(list, onePlatformListing, list2, cardResponse, basketCreateOrderOption, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List mapBasket$default(Companion companion, HKDLCommonResourceManager hKDLCommonResourceManager, m mVar, List list, List list2, List list3, int i, Object obj) {
            if ((i & 16) != 0) {
                list3 = null;
            }
            return companion.mapBasket(hKDLCommonResourceManager, mVar, list, list2, list3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List mapBasketGroupedByReferenceId$default(Companion companion, HKDLCommonResourceManager hKDLCommonResourceManager, m mVar, List list, List list2, List list3, int i, Object obj) {
            if ((i & 16) != 0) {
                list3 = null;
            }
            return companion.mapBasketGroupedByReferenceId(hKDLCommonResourceManager, mVar, list, list2, list3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BasketItem mapBasketItem$default(Companion companion, HKDLCommonResourceManager hKDLCommonResourceManager, m mVar, String str, List list, List list2, List list3, int i, Object obj) {
            if ((i & 32) != 0) {
                list3 = null;
            }
            return companion.mapBasketItem(hKDLCommonResourceManager, mVar, str, list, list2, list3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable mapBasketItemGroupById$lambda$0(ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity) {
            Intrinsics.checkNotNullParameter(itemOptionGroupEntityWithItemOptionEntity, "it");
            return itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable mapBasketItemGroupById$lambda$1(ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity) {
            Intrinsics.checkNotNullParameter(itemOptionGroupEntityWithItemOptionEntity, "it");
            return itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemOptionGroupId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable mapBasketItemGroupById$lambda$2(ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity) {
            Intrinsics.checkNotNullParameter(itemOptionGroupEntityWithItemOptionEntity, "it");
            return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(itemOptionGroupEntityWithItemOptionEntity.getItemOptions(), new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.BasketMapper$Companion$mapBasketItemGroupById$lambda$2$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((ItemOptionEntity) t).getItemOptionId(), ((ItemOptionEntity) t2).getItemOptionId());
                }
            }), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.f
                public final Object invoke(Object obj) {
                    return BasketMapper.Companion.mapBasketItemGroupById$lambda$2$1((ItemOptionEntity) obj);
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence mapBasketItemGroupById$lambda$2$1(ItemOptionEntity itemOptionEntity) {
            Intrinsics.checkNotNullParameter(itemOptionEntity, "subOption");
            return itemOptionEntity.getItemOptionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence mapBasketItemGroupById$lambda$3(ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity) {
            Intrinsics.checkNotNullParameter(itemOptionGroupEntityWithItemOptionEntity, "option");
            return CollectionsKt.joinToString$default(itemOptionGroupEntityWithItemOptionEntity.getItemOptions(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.a
                public final Object invoke(Object obj) {
                    return BasketMapper.Companion.mapBasketItemGroupById$lambda$3$0((ItemOptionEntity) obj);
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence mapBasketItemGroupById$lambda$3$0(ItemOptionEntity itemOptionEntity) {
            Intrinsics.checkNotNullParameter(itemOptionEntity, "subOption");
            return itemOptionEntity.getItemOptionId();
        }

        private final List<BasketCreateSelectedItemOption> mapOptionRequest(BasketItem item) {
            List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroups;
            BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity = (BasketItemWithItemOptionGroupEntity) CollectionsKt.firstOrNull(item.getBasketItems());
            if (basketItemWithItemOptionGroupEntity == null || (itemOptionGroups = basketItemWithItemOptionGroupEntity.getItemOptionGroups()) == null) {
                return null;
            }
            List<ItemOptionGroupEntityWithItemOptionEntity> list = itemOptionGroups;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity : list) {
                List<ItemOptionEntity> itemOptions = itemOptionGroupEntityWithItemOptionEntity.getItemOptions();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemOptions, 10));
                Iterator<T> it = itemOptions.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ItemOptionEntity) it.next()).getItemOptionId());
                }
                arrayList.add(new BasketCreateSelectedItemOption(arrayList2, itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemOptionGroupId(), itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemId()));
            }
            return arrayList;
        }

        private final String mapPoiName(m facilityRepository, BasketItemEntity basket, HKDLProductCatalog product) {
            Facility facilityFindWithId;
            String strFindFacilityIdByPoiCode = FacilityMapper.INSTANCE.findFacilityIdByPoiCode(product.getItems(), basket.getPoi());
            if (strFindFacilityIdByPoiCode == null || (facilityFindWithId = facilityRepository.findWithId(strFindFacilityIdByPoiCode)) == null) {
                return null;
            }
            return facilityFindWithId.getName();
        }

        private final String mapShowtimeOptionString(BasketItemEntity basket, HKDLProductCatalog product) {
            if (!basket.hasSelectedTimeSlot() || basket.getShowtime() == null) {
                return null;
            }
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Date showtime = basket.getShowtime();
            Intrinsics.checkNotNull(showtime);
            String time$default = DateTimeUtils.formatTime$default(dateTimeUtils, showtime, null, null, null, 14, null);
            if (!Intrinsics.areEqual(product.getProductDetail().getIsTimeslotDPA(), Boolean.TRUE) || !Intrinsics.areEqual(product.getProductDetail().getIsShowDPA(), Boolean.FALSE) || basket.getShowtimeTo() == null) {
                return time$default;
            }
            Date showtimeTo = basket.getShowtimeTo();
            Intrinsics.checkNotNull(showtimeTo);
            return time$default + " - " + DateTimeUtils.formatTime$default(dateTimeUtils, showtimeTo, null, null, null, 14, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final BasketCreateRequest basketItemToCreateBasketRequest(List<BasketItem> items, OnePlatformListing listingsConfig, List<BasketCreateVoucher> vouchers, CardResponse cardResponse, BasketCreateOrderOption orderOptions, String fulfillmentLocation) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(listingsConfig, "listingsConfig");
            List<BasketItem> list = items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (BasketItem basketItem : list) {
                Object basketCreateProductItem = null;
                if (basketItem.getProduct() != null) {
                    basketCreateProductItem = new BasketCreateProductItem(basketItem.getExistingReferenceId(), basketItem.getProduct().getSignature(), CollectionsKt.listOf(new BasketCreateProductDetail(basketItem.getEventId() != -1 ? Integer.valueOf(basketItem.getEventId()) : null, listingsConfig.getStoreCode(), null, BasketMapper.INSTANCE.mapOptionRequest(basketItem), 4, null)), basketItem.getQuantity());
                }
                arrayList.add(basketCreateProductItem);
            }
            return new BasketCreateRequest("MOBILE_APP", CollectionsKt.filterNotNull(arrayList), vouchers, cardResponse, orderOptions, fulfillmentLocation);
        }

        public final List<BasketItem> mapBasket(HKDLCommonResourceManager commonResourceManager, m facilityRepository, List<BasketItemWithItemOptionGroupEntity> basketItemList, List<HKDLProductCatalog> productList, List<HKDLProductCatalog> previousProductList) {
            Intrinsics.checkNotNullParameter(commonResourceManager, "commonResourceManager");
            Intrinsics.checkNotNullParameter(facilityRepository, "facilityRepository");
            Intrinsics.checkNotNullParameter(basketItemList, "basketItemList");
            Intrinsics.checkNotNullParameter(productList, "productList");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : basketItemList) {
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
                HKDLCommonResourceManager hKDLCommonResourceManager = commonResourceManager;
                m mVar = facilityRepository;
                List<HKDLProductCatalog> list = productList;
                List<HKDLProductCatalog> list2 = previousProductList;
                BasketItem basketItemMapBasketItem = BasketMapper.INSTANCE.mapBasketItem(hKDLCommonResourceManager, mVar, (String) entry.getKey(), (List) entry.getValue(), list, list2);
                if (basketItemMapBasketItem != null) {
                    arrayList2.add(basketItemMapBasketItem);
                }
                commonResourceManager = hKDLCommonResourceManager;
                facilityRepository = mVar;
                productList = list;
                previousProductList = list2;
            }
            return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.BasketMapper$Companion$mapBasket$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((BasketItem) t).getBasketItemId()), Integer.valueOf(((BasketItem) t2).getBasketItemId()));
                }
            });
        }

        public final List<BasketItem> mapBasketGroupedByReferenceId(HKDLCommonResourceManager commonResourceManager, m facilityRepository, List<BasketItemWithItemOptionGroupEntity> basketItemList, List<HKDLProductCatalog> productList, List<HKDLProductCatalog> previousProductList) {
            HKDLCommonResourceManager hKDLCommonResourceManager;
            m mVar;
            List<HKDLProductCatalog> list;
            List<HKDLProductCatalog> list2;
            BasketItem basketItemMapBasketItem;
            Intrinsics.checkNotNullParameter(commonResourceManager, "commonResourceManager");
            Intrinsics.checkNotNullParameter(facilityRepository, "facilityRepository");
            Intrinsics.checkNotNullParameter(basketItemList, "basketItemList");
            Intrinsics.checkNotNullParameter(productList, "productList");
            ArrayList arrayList = new ArrayList();
            for (Object obj : basketItemList) {
                if (((BasketItemWithItemOptionGroupEntity) obj).getBasketItem().getReferenceId() != null) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                String referenceId = ((BasketItemWithItemOptionGroupEntity) obj2).getBasketItem().getReferenceId();
                Object arrayList2 = linkedHashMap.get(referenceId);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(referenceId, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    hKDLCommonResourceManager = commonResourceManager;
                    mVar = facilityRepository;
                    list = productList;
                    list2 = previousProductList;
                    basketItemMapBasketItem = BasketMapper.INSTANCE.mapBasketItem(hKDLCommonResourceManager, mVar, str, (List) entry.getValue(), list, list2);
                } else {
                    hKDLCommonResourceManager = commonResourceManager;
                    mVar = facilityRepository;
                    list = productList;
                    list2 = previousProductList;
                    basketItemMapBasketItem = null;
                }
                if (basketItemMapBasketItem != null) {
                    arrayList3.add(basketItemMapBasketItem);
                }
                commonResourceManager = hKDLCommonResourceManager;
                facilityRepository = mVar;
                productList = list;
                previousProductList = list2;
            }
            return CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.BasketMapper$Companion$mapBasketGroupedByReferenceId$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((BasketItem) t).getBasketItemId()), Integer.valueOf(((BasketItem) t2).getBasketItemId()));
                }
            });
        }

        public final BasketItem mapBasketItem(HKDLCommonResourceManager commonResourceManager, m facilityRepository, String diffKey, List<BasketItemWithItemOptionGroupEntity> basketItemDataList, List<HKDLProductCatalog> productList, List<HKDLProductCatalog> previousProductList) {
            Object next;
            Object next2;
            String str;
            int i;
            Object next3;
            List<BasketItemWithItemOptionGroupEntity> list = basketItemDataList;
            Intrinsics.checkNotNullParameter(commonResourceManager, "commonResourceManager");
            Intrinsics.checkNotNullParameter(facilityRepository, "facilityRepository");
            String str2 = diffKey;
            Intrinsics.checkNotNullParameter(str2, "diffKey");
            Intrinsics.checkNotNullParameter(list, "basketItemDataList");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int id = ((BasketItemWithItemOptionGroupEntity) next).getBasketItem().getId();
                    while (true) {
                        Object next4 = it.next();
                        int id2 = ((BasketItemWithItemOptionGroupEntity) next4).getBasketItem().getId();
                        if (id > id2) {
                            next = next4;
                            id = id2;
                        }
                        if (!it.hasNext()) {
                            break;
                        }
                        str2 = diffKey;
                        list = basketItemDataList;
                    }
                }
            } else {
                next = null;
            }
            BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity = (BasketItemWithItemOptionGroupEntity) next;
            if (basketItemWithItemOptionGroupEntity == null) {
                return null;
            }
            BasketItemEntity basketItem = basketItemWithItemOptionGroupEntity.getBasketItem();
            int size = list.size();
            Iterator<T> it2 = productList.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((HKDLProductCatalog) next2).getProductId(), basketItem.getProductId()));
            if (next2 == null) {
                if (previousProductList != null) {
                    Iterator<T> it3 = previousProductList.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (!Intrinsics.areEqual(((HKDLProductCatalog) next3).getProductId(), basketItem.getProductId()));
                    next2 = (HKDLProductCatalog) next3;
                } else {
                    next2 = null;
                }
            }
            List<BasketItemWithItemOptionGroupEntity> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(Integer.valueOf(((BasketItemWithItemOptionGroupEntity) it4.next()).getBasketItem().getId()));
            }
            HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) next2;
            if (hKDLProductCatalog != null) {
                String optionString = CheckoutMapper.INSTANCE.formatOptionString(hKDLProductCatalog, basketItemWithItemOptionGroupEntity.getItemOptionGroups());
                Companion companion = BasketMapper.INSTANCE;
                String strMapShowtimeOptionString = companion.mapShowtimeOptionString(basketItem, hKDLProductCatalog);
                if (strMapShowtimeOptionString != null) {
                    String strMapPoiName = companion.mapPoiName(facilityRepository, basketItem, hKDLProductCatalog);
                    if (strMapPoiName != null && (!StringsKt.isBlank(strMapPoiName))) {
                        strMapShowtimeOptionString = strMapPoiName + " (" + strMapShowtimeOptionString + ")";
                    }
                    if (optionString == null) {
                        optionString = strMapShowtimeOptionString;
                    } else {
                        optionString = ((Object) optionString) + " " + strMapShowtimeOptionString;
                    }
                }
                str = optionString;
            } else {
                str = null;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((BasketItemWithItemOptionGroupEntity) it5.next()).getBasketItem().getReferenceId());
            }
            if (arrayList2.isEmpty()) {
                i = 0;
            } else {
                Iterator it6 = arrayList2.iterator();
                i = 0;
                while (it6.hasNext()) {
                    if (((String) it6.next()) == null && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return new BasketItem(basketItem.getId(), basketItem.getListingsId(), basketItem.getProductId(), hKDLProductCatalog, size, basketItem.getPoi(), basketItem.getEventID(), basketItem.getShowtime(), basketItem.getShowtimeTo(), basketItem.isAvailable(), arrayList, basketItemWithItemOptionGroupEntity.getItemOptionGroups(), str, list, str2, i > 0 ? null : basketItem.getReferenceId(), arrayList2, null, 131072, null);
        }

        public final String mapBasketItemGroupById(BasketItemWithItemOptionGroupEntity basketItem) {
            Intrinsics.checkNotNullParameter(basketItem, "basketItem");
            String str = (C4Constants.LogDomain.DEFAULT + basketItem.getBasketItem().getProductId() + ";") + CollectionsKt.joinToString$default(CollectionsKt.sortedWith(basketItem.getItemOptionGroups(), ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.b
                public final Object invoke(Object obj) {
                    return BasketMapper.Companion.mapBasketItemGroupById$lambda$0((ItemOptionGroupEntityWithItemOptionEntity) obj);
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.c
                public final Object invoke(Object obj) {
                    return BasketMapper.Companion.mapBasketItemGroupById$lambda$1((ItemOptionGroupEntityWithItemOptionEntity) obj);
                }
            }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.d
                public final Object invoke(Object obj) {
                    return BasketMapper.Companion.mapBasketItemGroupById$lambda$2((ItemOptionGroupEntityWithItemOptionEntity) obj);
                }
            }})), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.e
                public final Object invoke(Object obj) {
                    return BasketMapper.Companion.mapBasketItemGroupById$lambda$3((ItemOptionGroupEntityWithItemOptionEntity) obj);
                }
            }, 30, (Object) null);
            if (!basketItem.getBasketItem().hasSelectedTimeSlot()) {
                return str;
            }
            return str + ";" + basketItem.getBasketItem().getEventID();
        }

        private Companion() {
        }
    }
}
