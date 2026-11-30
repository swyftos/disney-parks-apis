package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/OnePlatformProductListUseCase;", C4Constants.LogDomain.DEFAULT, "availabilityUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase;", "productDiscountPriceUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase;)V", "mapProductListWithExtraInformation", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "productList", "productAvailability", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "pricing", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "getAvailability", "config", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPricing", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OnePlatformProductListUseCase {
    public static final int $stable = NetworkManager.$stable;
    private final ProductAvailabilityUseCase availabilityUseCase;
    private final ProductDiscountPriceUseCase productDiscountPriceUseCase;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.OnePlatformProductListUseCase$getPricing$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.OnePlatformProductListUseCase", f = "OnePlatformProductListUseCase.kt", i = {}, l = {45}, m = "getPricing", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformProductListUseCase.this.getPricing(this);
        }
    }

    @Inject
    public OnePlatformProductListUseCase(ProductAvailabilityUseCase productAvailabilityUseCase, ProductDiscountPriceUseCase productDiscountPriceUseCase) {
        Intrinsics.checkNotNullParameter(productAvailabilityUseCase, "availabilityUseCase");
        Intrinsics.checkNotNullParameter(productDiscountPriceUseCase, "productDiscountPriceUseCase");
        this.availabilityUseCase = productAvailabilityUseCase;
        this.productDiscountPriceUseCase = productDiscountPriceUseCase;
    }

    public final Object getAvailability(OnePlatformListing onePlatformListing, Continuation<? super AvailabilityData> continuation) {
        String withItemOptionAvailabilityUrl = onePlatformListing.getWithItemOptionAvailabilityUrl();
        if (withItemOptionAvailabilityUrl == null) {
            return null;
        }
        return this.availabilityUseCase.getAvailability(withItemOptionAvailabilityUrl, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPricing(Continuation<? super List<ProductDiscountPrice>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object productDiscountPrice = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(productDiscountPrice);
            ProductDiscountPriceUseCase productDiscountPriceUseCase = this.productDiscountPriceUseCase;
            Date date = new Date();
            anonymousClass1.label = 1;
            productDiscountPrice = productDiscountPriceUseCase.getProductDiscountPrice(date, anonymousClass1);
            if (productDiscountPrice == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(productDiscountPrice);
        }
        return (List) productDiscountPrice;
    }

    public final List<HKDLProductCatalog> mapProductListWithExtraInformation(List<HKDLProductCatalog> productList, AvailabilityData productAvailability, List<ProductDiscountPrice> pricing) {
        List<HKDLProductCatalog> list = productList;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (productAvailability != null) {
            productList = this.availabilityUseCase.filterProductWithAvailability(productAvailability, productList);
        }
        ProductDiscountPriceUseCase productDiscountPriceUseCase = this.productDiscountPriceUseCase;
        if (productList == null) {
            productList = CollectionsKt.emptyList();
        }
        if (pricing == null) {
            pricing = CollectionsKt.emptyList();
        }
        return productDiscountPriceUseCase.mapProductListWithPricing(productList, pricing);
    }
}
