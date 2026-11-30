package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductPriceRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductPriceResponse;
import com.disney.commerce.hkdlcommercelib.domain.mapper.ProductPriceMapper;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase;", C4Constants.LogDomain.DEFAULT, "productPriceRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductPriceRepository;", "productPriceMapper", "Lcom/disney/commerce/hkdlcommercelib/domain/mapper/ProductPriceMapper;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductPriceRepository;Lcom/disney/commerce/hkdlcommercelib/domain/mapper/ProductPriceMapper;)V", "getProductDiscountPrice", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", MethodChannelParams.DATE, "Ljava/util/Date;", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapProductListWithPricing", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "productList", "pricing", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductDiscountPriceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDiscountPriceUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1869#2:40\n1563#2:41\n1634#2,3:42\n1870#2:45\n*S KotlinDebug\n*F\n+ 1 ProductDiscountPriceUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase\n*L\n29#1:40\n31#1:41\n31#1:42,3\n29#1:45\n*E\n"})
public final class ProductDiscountPriceUseCase {
    public static final int $stable = NetworkManager.$stable;
    private final ProductPriceMapper productPriceMapper;
    private final ProductPriceRepository productPriceRepository;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ProductDiscountPriceUseCase$getProductDiscountPrice$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ProductDiscountPriceUseCase$getProductDiscountPrice$2", f = "ProductDiscountPriceUseCase.kt", i = {0, 0}, l = {21}, m = "invokeSuspend", n = {"dateStr", "url"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ProductDiscountPrice>>, Object> {
        final /* synthetic */ Date $date;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ProductDiscountPriceUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Date date, ProductDiscountPriceUseCase productDiscountPriceUseCase, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$date = date;
            this.this$0 = productDiscountPriceUseCase;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$date, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String dateRequest = CoreXKt.formatDateRequest(this.$date);
                String str = "/webc/store/product-catalog/price/" + dateRequest + ".json";
                ProductPriceRepository productPriceRepository = this.this$0.productPriceRepository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(dateRequest);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                obj = productPriceRepository.getProductPrice(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ProductPriceResponse productPriceResponse = (ProductPriceResponse) obj;
            if (productPriceResponse == null) {
                return null;
            }
            return this.this$0.productPriceMapper.convertProductPrice(productPriceResponse);
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<ProductDiscountPrice>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProductDiscountPriceUseCase(ProductPriceRepository productPriceRepository, ProductPriceMapper productPriceMapper) {
        Intrinsics.checkNotNullParameter(productPriceRepository, "productPriceRepository");
        Intrinsics.checkNotNullParameter(productPriceMapper, "productPriceMapper");
        this.productPriceRepository = productPriceRepository;
        this.productPriceMapper = productPriceMapper;
    }

    public final Object getProductDiscountPrice(Date date, Continuation<? super List<ProductDiscountPrice>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(date, this, null), continuation);
    }

    public final List<HKDLProductCatalog> mapProductListWithPricing(List<HKDLProductCatalog> productList, List<ProductDiscountPrice> pricing) {
        Object next;
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        for (HKDLProductCatalog hKDLProductCatalog : productList) {
            List<POILocationsForSales> poiLocationsForSales = hKDLProductCatalog.getPoiLocationsForSales();
            if (poiLocationsForSales != null) {
                List<POILocationsForSales> list = poiLocationsForSales;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((POILocationsForSales) it.next()).getPoiCode());
                }
                Iterator<T> it2 = pricing.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    ProductDiscountPrice productDiscountPrice = (ProductDiscountPrice) next;
                    if (Intrinsics.areEqual(productDiscountPrice.getProductId(), hKDLProductCatalog.getProductId()) && arrayList.contains(productDiscountPrice.getPoiCode())) {
                        break;
                    }
                }
                hKDLProductCatalog.setDiscountPrice((ProductDiscountPrice) next);
            }
        }
        return productList;
    }
}
