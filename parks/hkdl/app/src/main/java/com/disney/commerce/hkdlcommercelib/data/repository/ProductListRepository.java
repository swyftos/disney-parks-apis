package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.responses.ExternalLink;
import com.disney.commerce.hkdlcommercelib.models.responses.Item;
import com.disney.commerce.hkdlcommercelib.models.responses.POIInfo;
import com.disney.commerce.hkdlcommercelib.models.responses.ProductResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.ItemDetail;
import com.disney.commerce.hkdlcommercelib.models.ui.ProductDetail;
import com.disney.commerce.hkdlcommercelib.models.ui.ProductPackageType;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0087@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\f\u0010!\u001a\u00020\"*\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository;", C4Constants.LogDomain.DEFAULT, "rawProductListRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/RawProductListRepository;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/RawProductListRepository;)V", "getRemoteProductList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRemoteProductListByPoiCode", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createProductCatalog", "productList", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductResponse;", "getProductDetailFromResponse", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;", "detail", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductDetail;", "getItemFromResponse", "Lcom/disney/commerce/hkdlcommercelib/models/ui/Item;", "item", "Lcom/disney/commerce/hkdlcommercelib/models/responses/Item;", "getItemDetailFromResponse", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail;", "itemDetail", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemDetail;", "getPoiInfoFromResponse", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "poiInfo", "Lcom/disney/commerce/hkdlcommercelib/models/responses/POIInfo;", "toUiModel", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ExternalLink;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ExternalLink;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductListRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductListRepository.kt\ncom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n774#2:151\n865#2,2:152\n1573#2:154\n1604#2,3:155\n1563#2:158\n1634#2,3:159\n1607#2:162\n1563#2:163\n1634#2,3:164\n*S KotlinDebug\n*F\n+ 1 ProductListRepository.kt\ncom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository\n*L\n53#1:151\n53#1:152,2\n54#1:154\n54#1:155,3\n71#1:158\n71#1:159,3\n54#1:162\n122#1:163\n122#1:164,3\n*E\n"})
public final class ProductListRepository {
    public static final int $stable = NetworkManager.$stable;
    private final RawProductListRepository rawProductListRepository;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository$getRemoteProductList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository$getRemoteProductList$2", f = "ProductListRepository.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends HKDLProductCatalog>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductListRepository.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RawProductListRepository rawProductListRepository = ProductListRepository.this.rawProductListRepository;
                this.label = 1;
                obj = rawProductListRepository.getRemoteProductList(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ProductListRepository.this.createProductCatalog((List) obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<HKDLProductCatalog>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository$getRemoteProductListByPoiCode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository$getRemoteProductListByPoiCode$2", f = "ProductListRepository.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01742 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends HKDLProductCatalog>>, Object> {
        final /* synthetic */ String $poiCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01742(String str, Continuation<? super C01742> continuation) {
            super(2, continuation);
            this.$poiCode = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductListRepository.this.new C01742(this.$poiCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RawProductListRepository rawProductListRepository = ProductListRepository.this.rawProductListRepository;
                String str = this.$poiCode;
                this.label = 1;
                obj = rawProductListRepository.getRemoteProductListByPoiCode(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ProductListRepository.this.createProductCatalog((List) obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<HKDLProductCatalog>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProductListRepository(RawProductListRepository rawProductListRepository) {
        Intrinsics.checkNotNullParameter(rawProductListRepository, "rawProductListRepository");
        this.rawProductListRepository = rawProductListRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<HKDLProductCatalog> createProductCatalog(List<ProductResponse> productList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : productList) {
            if (!((ProductResponse) obj).getItems().isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProductResponse productResponse = (ProductResponse) next;
            String signature = productResponse.getSignature();
            String productId = productResponse.getProductId();
            String productCode = productResponse.getProductCode();
            String productType = productResponse.getProductType();
            String productSubType = productResponse.getProductSubType();
            List<String> productTag = productResponse.getProductTag();
            String productName = productResponse.getProductName();
            String productNameEn = productResponse.getProductNameEn();
            String productDescription = productResponse.getProductDescription();
            ProductDetail productDetailFromResponse = getProductDetailFromResponse(productResponse.getProductDetail());
            String imageURL = productResponse.getImageURL();
            List<String> additionalImageURLs = productResponse.getAdditionalImageURLs();
            double unitPrice = productResponse.getUnitPrice();
            int displayOrder = productResponse.getDisplayOrder();
            int maxQtyAllowedPerOrder = productResponse.getMaxQtyAllowedPerOrder();
            List<Item> items = productResponse.getItems();
            Iterator it2 = it;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it3 = items.iterator();
            while (it3.hasNext()) {
                arrayList3.add(getItemFromResponse((Item) it3.next()));
            }
            arrayList2.add(new HKDLProductCatalog(signature, productId, productCode, productType, productSubType, productTag, productName, productNameEn, productDescription, productDetailFromResponse, imageURL, additionalImageURLs, unitPrice, displayOrder, maxQtyAllowedPerOrder, arrayList3, productResponse.getTncURL(), productResponse.getCancelPolicyURL(), productResponse.getThumbnailURL(), productResponse.getUnit(), productResponse.getPoiLocationsForSales(), productResponse.getAnalyticsKey(), null, null, 12582912, null));
            it = it2;
            i = i2;
        }
        return arrayList2;
    }

    private final ItemDetail getItemDetailFromResponse(com.disney.commerce.hkdlcommercelib.models.responses.ItemDetail itemDetail) {
        ProductPackageType packageType = itemDetail.getPackageType();
        int maxSelection = itemDetail.getMaxSelection();
        int validDays = itemDetail.getValidDays();
        String productInclude = itemDetail.getProductInclude();
        List<POIInfo> poiList = itemDetail.getPoiList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(poiList, 10));
        Iterator<T> it = poiList.iterator();
        while (it.hasNext()) {
            arrayList.add(getPoiInfoFromResponse((POIInfo) it.next()));
        }
        return new ItemDetail(packageType, maxSelection, validDays, productInclude, arrayList, itemDetail.getImportantDetails(), itemDetail.getRecommendedProductId(), itemDetail.getNotice(), itemDetail.getTagline());
    }

    private final com.disney.commerce.hkdlcommercelib.models.ui.Item getItemFromResponse(Item item) {
        return new com.disney.commerce.hkdlcommercelib.models.ui.Item(item.getSignature(), item.getItemId(), item.getProductType(), item.getProductSubType(), getItemDetailFromResponse(item.getItemDetail()), item.getItemName(), item.getItemDescription(), item.getUnitPriceAdjustment(), item.getDisplayOrder(), item.getIsOptional(), item.getItemOptionGroups());
    }

    private final com.disney.commerce.hkdlcommercelib.models.ui.POIInfo getPoiInfoFromResponse(POIInfo poiInfo) {
        return new com.disney.commerce.hkdlcommercelib.models.ui.POIInfo(poiInfo.getName(), poiInfo.getPoiCode(), poiInfo.getFacilityId(), poiInfo.getType(), poiInfo.getTimeslot(), poiInfo.getDisplayOrder(), poiInfo.getHasSelectableTimeslot());
    }

    private final ProductDetail getProductDetailFromResponse(com.disney.commerce.hkdlcommercelib.models.responses.ProductDetail detail) {
        String longDescription = detail.getLongDescription();
        String additionalInformation = detail.getAdditionalInformation();
        List<String> importantDetails = detail.getImportantDetails();
        String highlightInformation = detail.getHighlightInformation();
        Boolean isTimeslotDPA = detail.getIsTimeslotDPA();
        Boolean isShowDPA = detail.getIsShowDPA();
        ExternalLink externalLink = detail.getExternalLink();
        return new ProductDetail(longDescription, additionalInformation, importantDetails, highlightInformation, isTimeslotDPA, isShowDPA, externalLink != null ? toUiModel(externalLink) : null);
    }

    private final com.disney.commerce.hkdlcommercelib.models.ui.ExternalLink toUiModel(ExternalLink externalLink) {
        return new com.disney.commerce.hkdlcommercelib.models.ui.ExternalLink(externalLink.getLabel(), externalLink.getUrl());
    }

    @Deprecated(message = "Get Product by store")
    public final Object getRemoteProductList(Continuation<? super List<HKDLProductCatalog>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    public final Object getRemoteProductListByPoiCode(String str, Continuation<? super List<HKDLProductCatalog>> continuation) {
        return i.g(g1.b(), new C01742(str, null), continuation);
    }
}
