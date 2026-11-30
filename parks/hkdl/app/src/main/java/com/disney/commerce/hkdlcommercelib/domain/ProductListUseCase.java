package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;", C4Constants.LogDomain.DEFAULT, "productListRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductListRepository;)V", "fetchRemoteProductList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProductListUseCase {
    public static final int $stable = NetworkManager.$stable;
    private final ProductListRepository productListRepository;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ProductListUseCase$fetchRemoteProductList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ProductListUseCase", f = "ProductListUseCase.kt", i = {0}, l = {18}, m = "fetchRemoteProductList", n = {RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProductListUseCase.this.fetchRemoteProductList(null, this);
        }
    }

    @Inject
    public ProductListUseCase(ProductListRepository productListRepository) {
        Intrinsics.checkNotNullParameter(productListRepository, "productListRepository");
        this.productListRepository = productListRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchRemoteProductList(String str, Continuation<? super List<HKDLProductCatalog>> continuation) {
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
        Object remoteProductListByPoiCode = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(remoteProductListByPoiCode);
            ProductListRepository productListRepository = this.productListRepository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            remoteProductListByPoiCode = productListRepository.getRemoteProductListByPoiCode(str, anonymousClass1);
            if (remoteProductListByPoiCode == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(remoteProductListByPoiCode);
        }
        return (List) remoteProductListByPoiCode;
    }
}
