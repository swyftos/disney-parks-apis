package com.disney.wdpro.sag.data.service.mapper;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.data.service.model.AddToCartResponse;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.SignedCartResponse;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rH\u0002¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapperImpl;", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "<init>", "()V", "getSignedShoppingBag", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "signedCartResponse", "Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "getCartSessionFromAddToCartResponse", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "addToCartResponse", "Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "mapDiscountResponseToDiscountModel", "", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "discountsResponse", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignedShoppingBagMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignedShoppingBagMapper.kt\ncom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n774#2:61\n865#2,2:62\n1563#2:64\n1634#2,3:65\n*S KotlinDebug\n*F\n+ 1 SignedShoppingBagMapper.kt\ncom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapperImpl\n*L\n53#1:61\n53#1:62,2\n56#1:64\n56#1:65,3\n*E\n"})
public final class SignedShoppingBagMapperImpl implements SignedShoppingBagMapper {
    public static final int $stable = 0;

    @Inject
    public SignedShoppingBagMapperImpl() {
    }

    private final List<Discount> mapDiscountResponseToDiscountModel(List<CartItemWithDiscounts.DiscountResponse> discountsResponse) {
        if (discountsResponse == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList<CartItemWithDiscounts.DiscountResponse> arrayList = new ArrayList();
        for (Object obj : discountsResponse) {
            CartItemWithDiscounts.DiscountResponse discountResponse = (CartItemWithDiscounts.DiscountResponse) obj;
            if (!y.b(discountResponse.getName()) && !y.b(discountResponse.getShortDescription()) && discountResponse.getDiscountValue() > 0.0f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (CartItemWithDiscounts.DiscountResponse discountResponse2 : arrayList) {
            arrayList2.add(new Discount(discountResponse2.getName(), discountResponse2.getShortDescription(), discountResponse2.getDiscountValue()));
        }
        return arrayList2;
    }

    @Override // com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper
    @NotNull
    public CartSession getCartSessionFromAddToCartResponse(@NotNull AddToCartResponse addToCartResponse) {
        Intrinsics.checkNotNullParameter(addToCartResponse, "addToCartResponse");
        return new CartSession(getSignedShoppingBag(addToCartResponse.getCart()), addToCartResponse.isDisneyVisaCardDiscountApplied(), addToCartResponse.isDisneyVisaCardAffiliation());
    }

    @Override // com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper
    @NotNull
    public SignedCart getSignedShoppingBag(@NotNull SignedCartResponse signedCartResponse) {
        Intrinsics.checkNotNullParameter(signedCartResponse, "signedCartResponse");
        return new SignedCart(signedCartResponse.getSubtotal(), CollectionsKt.toMutableList(signedCartResponse.getItems()), signedCartResponse.getTotal(), signedCartResponse.getTaxes(), signedCartResponse.getTotalDiscount(), signedCartResponse.getOriginalPrice(), signedCartResponse.getOrderId(), signedCartResponse.getSignature(), signedCartResponse.getExpiration(), mapDiscountResponseToDiscountModel(signedCartResponse.getDiscountSummary()), signedCartResponse.getFeeTotal(), signedCartResponse.getFees());
    }
}
