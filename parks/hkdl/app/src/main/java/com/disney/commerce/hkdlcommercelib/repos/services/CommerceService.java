package com.disney.commerce.hkdlcommercelib.repos.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.JsonXKt;
import com.disney.commerce.hkdlcommercelib.repos.services.CommerceService;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.squareup.moshi.q;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/services/CommerceService;", C4Constants.LogDomain.DEFAULT, "retrofitManager", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;)V", "uds", "Lretrofit2/Retrofit;", "getUds", "()Lretrofit2/Retrofit;", "uds$delegate", "Lkotlin/Lazy;", "product", "Lcom/disney/commerce/hkdlcommercelib/repos/services/ProductService;", "getProduct", "()Lcom/disney/commerce/hkdlcommercelib/repos/services/ProductService;", "product$delegate", "basket", "Lcom/disney/commerce/hkdlcommercelib/repos/services/BasketService;", "getBasket", "()Lcom/disney/commerce/hkdlcommercelib/repos/services/BasketService;", "basket$delegate", "myPurchase", "Lcom/disney/commerce/hkdlcommercelib/repos/services/MyPurchaseService;", "getMyPurchase", "()Lcom/disney/commerce/hkdlcommercelib/repos/services/MyPurchaseService;", "myPurchase$delegate", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CommerceService {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: basket$delegate, reason: from kotlin metadata */
    private final Lazy basket;

    /* JADX INFO: renamed from: myPurchase$delegate, reason: from kotlin metadata */
    private final Lazy myPurchase;

    /* JADX INFO: renamed from: product$delegate, reason: from kotlin metadata */
    private final Lazy product;
    private final HKDLRetrofitManager retrofitManager;

    /* JADX INFO: renamed from: uds$delegate, reason: from kotlin metadata */
    private final Lazy uds;

    @Inject
    public CommerceService(HKDLRetrofitManager hKDLRetrofitManager) {
        Intrinsics.checkNotNullParameter(hKDLRetrofitManager, "retrofitManager");
        this.retrofitManager = hKDLRetrofitManager;
        this.uds = LazyKt.lazy(new Function0() { // from class: rk.b
            public final Object invoke() {
                return CommerceService.uds_delegate$lambda$0(this.a);
            }
        });
        this.product = LazyKt.lazy(new Function0() { // from class: rk.c
            public final Object invoke() {
                return CommerceService.product_delegate$lambda$0(this.a);
            }
        });
        this.basket = LazyKt.lazy(new Function0() { // from class: rk.d
            public final Object invoke() {
                return CommerceService.basket_delegate$lambda$0(this.a);
            }
        });
        this.myPurchase = LazyKt.lazy(new Function0() { // from class: rk.e
            public final Object invoke() {
                return CommerceService.myPurchase_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BasketService basket_delegate$lambda$0(CommerceService commerceService) {
        return (BasketService) commerceService.getUds().create(BasketService.class);
    }

    private final Retrofit getUds() {
        return (Retrofit) this.uds.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MyPurchaseService myPurchase_delegate$lambda$0(CommerceService commerceService) {
        return (MyPurchaseService) commerceService.getUds().create(MyPurchaseService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductService product_delegate$lambda$0(CommerceService commerceService) {
        return (ProductService) commerceService.getUds().create(ProductService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit uds_delegate$lambda$0(CommerceService commerceService) {
        return commerceService.retrofitManager.uds(new Function1() { // from class: rk.a
            public final Object invoke(Object obj) {
                return CommerceService.uds_delegate$lambda$0$0((q.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uds_delegate$lambda$0$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$uds");
        JsonXKt.addCommerceEnumAdapters(bVar);
        return Unit.INSTANCE;
    }

    public final BasketService getBasket() {
        Object value = this.basket.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BasketService) value;
    }

    public final MyPurchaseService getMyPurchase() {
        Object value = this.myPurchase.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MyPurchaseService) value;
    }

    public final ProductService getProduct() {
        Object value = this.product.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProductService) value;
    }
}
