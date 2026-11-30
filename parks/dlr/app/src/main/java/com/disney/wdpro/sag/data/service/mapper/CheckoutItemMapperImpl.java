package com.disney.wdpro.sag.data.service.mapper;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.checkout.model.CheckoutOrder;
import com.disney.wdpro.sag.data.model.PaymentMethod;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.CheckoutResponse;
import com.disney.wdpro.sag.data.service.model.PaymentMethodResponse;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapperImpl;", "Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "bagMapper", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "<init>", "(Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;)V", "getCheckoutItemsFromBagItemsRequest", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "cartItems", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "getCheckoutOrderFromCheckoutResponse", "Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;", "checkoutResponse", "Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;", "getPaymentMethodsFromPaymentMethodsResponse", "Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "paymentMethodsResponse", "Lcom/disney/wdpro/sag/data/service/model/PaymentMethodResponse;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckoutItemMapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutItemMapperImpl.kt\ncom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1563#2:61\n1634#2,3:62\n1563#2:65\n1634#2,3:66\n*S KotlinDebug\n*F\n+ 1 CheckoutItemMapperImpl.kt\ncom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapperImpl\n*L\n23#1:61\n23#1:62,3\n48#1:65\n48#1:66,3\n*E\n"})
public final class CheckoutItemMapperImpl implements CheckoutItemMapper {
    public static final int $stable = 8;

    @NotNull
    private final SignedShoppingBagMapper bagMapper;

    @Inject
    public CheckoutItemMapperImpl(@NotNull SignedShoppingBagMapper signedShoppingBagMapper) {
        Intrinsics.checkNotNullParameter(signedShoppingBagMapper, "bagMapper");
        this.bagMapper = signedShoppingBagMapper;
    }

    @Override // com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper
    @NotNull
    public List<CheckoutItem> getCheckoutItemsFromBagItemsRequest(@NotNull List<CartItemWithDiscounts> cartItems) {
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        List<CartItemWithDiscounts> list = cartItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CartItemWithDiscounts cartItemWithDiscounts : list) {
            String name = cartItemWithDiscounts.getName();
            float cost = cartItemWithDiscounts.getCost();
            String sku = cartItemWithDiscounts.getSku();
            String image = cartItemWithDiscounts.getImage();
            List<CartItemWithDiscounts.DiscountResponse> discounts = cartItemWithDiscounts.getDiscounts();
            if (discounts == null) {
                discounts = CollectionsKt.emptyList();
            }
            List<CartItemWithDiscounts.DiscountResponse> list2 = discounts;
            float originalTotal = cartItemWithDiscounts.getOriginalTotal();
            float originalUnitCost = cartItemWithDiscounts.getOriginalUnitCost();
            float unitCost = cartItemWithDiscounts.getUnitCost();
            float total = cartItemWithDiscounts.getTotal();
            List<Prop65Warning> prop65Warnings = cartItemWithDiscounts.getProp65Warnings();
            if (prop65Warnings == null) {
                prop65Warnings = CollectionsKt.emptyList();
            }
            arrayList.add(new CheckoutItem(name, cost, sku, image, list2, originalTotal, originalUnitCost, unitCost, total, cartItemWithDiscounts.getQuantity(), prop65Warnings));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper
    @NotNull
    public CheckoutOrder getCheckoutOrderFromCheckoutResponse(@NotNull CheckoutResponse checkoutResponse) {
        Intrinsics.checkNotNullParameter(checkoutResponse, "checkoutResponse");
        return new CheckoutOrder(checkoutResponse.getConfirmationId(), this.bagMapper.getSignedShoppingBag(checkoutResponse.getCart()), getPaymentMethodsFromPaymentMethodsResponse(checkoutResponse.getPaymentMethods()));
    }

    @Override // com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper
    @NotNull
    public List<PaymentMethod> getPaymentMethodsFromPaymentMethodsResponse(@NotNull List<PaymentMethodResponse> paymentMethodsResponse) {
        Intrinsics.checkNotNullParameter(paymentMethodsResponse, "paymentMethodsResponse");
        List<PaymentMethodResponse> list = paymentMethodsResponse;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PaymentMethodResponse paymentMethodResponse : list) {
            arrayList.add(new PaymentMethod(paymentMethodResponse.getAmount(), paymentMethodResponse.getCardProductName(), paymentMethodResponse.getCardType(), paymentMethodResponse.getDisplayNumber(), IssuerNameEnum.valueOf(paymentMethodResponse.getIssuerName()), paymentMethodResponse.isStored()));
        }
        return arrayList;
    }
}
