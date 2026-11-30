package com.disney.wdpro.sag.data.service;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.model.AddToCartRequest;
import com.disney.wdpro.sag.data.service.model.AddToCartResponse;
import com.disney.wdpro.sag.data.service.model.CalculatedCartRequest;
import com.disney.wdpro.sag.data.service.model.CalculatedCartResponseWithError;
import com.disney.wdpro.sag.data.service.model.CancelOrderRequest;
import com.disney.wdpro.sag.data.service.model.CheckoutCartRequest;
import com.disney.wdpro.sag.data.service.model.CheckoutResponse;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerResponse;
import com.disney.wdpro.sag.data.service.model.ProductItemResponse;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001eJ\u001e\u0010 \u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H¦@¢\u0006\u0002\u0010$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "", "addToCart", "Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "addToCartRequest", "Lcom/disney/wdpro/sag/data/service/model/AddToCartRequest;", "(Lcom/disney/wdpro/sag/data/service/model/AddToCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateCart", "Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponseWithError;", "calculatedCartRequest", "Lcom/disney/wdpro/sag/data/service/model/CalculatedCartRequest;", "(Lcom/disney/wdpro/sag/data/service/model/CalculatedCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOrder", "", "cancelOrderRequest", "Lcom/disney/wdpro/sag/data/service/model/CancelOrderRequest;", "(Lcom/disney/wdpro/sag/data/service/model/CancelOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkoutProducts", "Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;", "checkoutCartRequest", "Lcom/disney/wdpro/sag/data/service/model/CheckoutCartRequest;", "(Lcom/disney/wdpro/sag/data/service/model/CheckoutCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemByStoreAndSku", "Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse;", "idStore", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocationSettings", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStoreStatus", "getDvicBanner", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;", "pageId", "Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;", "(Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ScanAndGoApiClient {
    @Nullable
    Object addToCart(@NotNull AddToCartRequest addToCartRequest, @NotNull Continuation<? super AddToCartResponse> continuation);

    @Nullable
    Object calculateCart(@NotNull CalculatedCartRequest calculatedCartRequest, @NotNull Continuation<? super CalculatedCartResponseWithError> continuation);

    @Nullable
    Object cancelOrder(@NotNull CancelOrderRequest cancelOrderRequest, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object checkoutProducts(@NotNull CheckoutCartRequest checkoutCartRequest, @NotNull Continuation<? super CheckoutResponse> continuation);

    @Nullable
    Object getDvicBanner(@NotNull String str, @NotNull DviBannerPage dviBannerPage, @NotNull Continuation<? super DvicBannerResponse> continuation);

    @Nullable
    Object getItemByStoreAndSku(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super ProductItemResponse> continuation);

    @Nullable
    Object getLocationSettings(@NotNull String str, @NotNull Continuation<? super StoreSettings> continuation);

    @Nullable
    Object getStoreStatus(@NotNull String str, @NotNull Continuation<? super Boolean> continuation);
}
