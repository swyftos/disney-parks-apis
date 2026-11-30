package com.disney.wdpro.sag.data.repository.bag;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerContent;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006J\"\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0012\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000eJ \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "", "addToCart", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "newSkuItem", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFromCart", "uuid", "changeQuantity", "newQuantity", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshCart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCart", "", "getSavedCart", "deleteCart", "getDvicBannerContent", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "storeId", "bannerPage", "Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;", "(Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ShoppingBagRepository {
    @Nullable
    Object addToCart(@Nullable String str, @NotNull Continuation<? super CartSession> continuation);

    @Nullable
    Object changeQuantity(@Nullable String str, int i, @NotNull Continuation<? super CartSession> continuation);

    @Nullable
    Object deleteCart(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object getDvicBannerContent(@NotNull String str, @NotNull DviBannerPage dviBannerPage, @NotNull Continuation<? super DvicBannerContent> continuation);

    @Nullable
    Object getSavedCart(@NotNull Continuation<? super CartSession> continuation);

    @Nullable
    Object refreshCart(@NotNull Continuation<? super CartSession> continuation);

    @Nullable
    Object removeFromCart(@Nullable String str, @NotNull Continuation<? super CartSession> continuation);

    @Nullable
    Object saveCart(@NotNull Continuation<? super Unit> continuation);
}
