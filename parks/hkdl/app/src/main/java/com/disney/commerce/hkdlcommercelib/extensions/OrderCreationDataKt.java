package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketCreateProductDetailData;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketCreateSelectedItemData;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketCreateSelectedItemOptionData;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateCharge;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreatePriceVoucher;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreatePriceVoucherEligibility;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemData;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemDiscountList;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemPrice;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreationData;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.SelectedItemList;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.SelectedItemOptionList;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Charge;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.DiscountList;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceSummary;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceVoucher;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceVoucherEligibility;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Product;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductDetail;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductPrice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"toPricesCalculateData", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", "toProduct", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Product;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemData;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderCreationData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderCreationData.kt\ncom/disney/commerce/hkdlcommercelib/extensions/OrderCreationDataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1563#2:118\n1634#2,3:119\n1563#2:122\n1634#2,3:123\n1563#2:126\n1634#2,3:127\n1563#2:130\n1634#2,3:131\n1563#2:134\n1634#2,3:135\n1563#2:138\n1634#2,2:139\n1563#2:141\n1634#2,3:142\n1636#2:145\n1563#2:146\n1634#2,2:147\n1563#2:149\n1634#2,3:150\n1636#2:153\n1563#2:154\n1634#2,2:155\n1563#2:157\n1634#2,3:158\n1563#2:161\n1634#2,3:162\n1636#2:165\n1563#2:166\n1634#2,3:167\n*S KotlinDebug\n*F\n+ 1 OrderCreationData.kt\ncom/disney/commerce/hkdlcommercelib/extensions/OrderCreationDataKt\n*L\n22#1:118\n22#1:119,3\n32#1:122\n32#1:123,3\n41#1:126\n41#1:127,3\n44#1:130\n44#1:131,3\n47#1:134\n47#1:135,3\n50#1:138\n50#1:139,2\n53#1:141\n53#1:142,3\n50#1:145\n61#1:146\n61#1:147,2\n64#1:149\n64#1:150,3\n61#1:153\n82#1:154\n82#1:155,2\n86#1:157\n86#1:158,3\n91#1:161\n91#1:162,3\n82#1:165\n106#1:166\n106#1:167,3\n*E\n"})
public final class OrderCreationDataKt {
    public static final PricesCalculateData toPricesCalculateData(OrderCreationData orderCreationData) {
        PriceSummary priceSummary;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(orderCreationData, "<this>");
        ArrayList arrayList3 = null;
        if (orderCreationData.getPriceSummary() != null) {
            double originalPrice = orderCreationData.getPriceSummary().getOriginalPrice();
            List<OrderCreateProductItemDiscountList> discounts = orderCreationData.getPriceSummary().getDiscounts();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(discounts, 10));
            for (OrderCreateProductItemDiscountList orderCreateProductItemDiscountList : discounts) {
                arrayList4.add(new DiscountList(orderCreateProductItemDiscountList.getDiscountName(), orderCreateProductItemDiscountList.getDiscountCode(), orderCreateProductItemDiscountList.getDiscountAmount(), orderCreateProductItemDiscountList.getMaRelated()));
            }
            double rounding = orderCreationData.getPriceSummary().getRounding();
            double price = orderCreationData.getPriceSummary().getPrice();
            List<OrderCreateCharge> charges = orderCreationData.getPriceSummary().getCharges();
            if (charges != null) {
                List<OrderCreateCharge> list = charges;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (OrderCreateCharge orderCreateCharge : list) {
                    arrayList5.add(new Charge(orderCreateCharge.getChargeName(), orderCreateCharge.getChargeCode(), orderCreateCharge.getChargeAmount()));
                }
                arrayList2 = arrayList5;
            } else {
                arrayList2 = null;
            }
            priceSummary = new PriceSummary(originalPrice, arrayList4, rounding, price, arrayList2);
        } else {
            priceSummary = null;
        }
        List<OrderCreateProductItemData> availableItems = orderCreationData.getAvailableItems();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableItems, 10));
        Iterator<T> it = availableItems.iterator();
        while (it.hasNext()) {
            arrayList6.add(toProduct((OrderCreateProductItemData) it.next()));
        }
        List<OrderCreateProductItemData> updatedItems = orderCreationData.getUpdatedItems();
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(updatedItems, 10));
        Iterator<T> it2 = updatedItems.iterator();
        while (it2.hasNext()) {
            arrayList7.add(toProduct((OrderCreateProductItemData) it2.next()));
        }
        List<OrderCreateProductItemData> unavailableItems = orderCreationData.getUnavailableItems();
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(unavailableItems, 10));
        Iterator<T> it3 = unavailableItems.iterator();
        while (it3.hasNext()) {
            arrayList8.add(toProduct((OrderCreateProductItemData) it3.next()));
        }
        List<OrderCreatePriceVoucher> inapplicableVouchers = orderCreationData.getInapplicableVouchers();
        if (inapplicableVouchers != null) {
            List<OrderCreatePriceVoucher> list2 = inapplicableVouchers;
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (OrderCreatePriceVoucher orderCreatePriceVoucher : list2) {
                String voucherCode = orderCreatePriceVoucher.getVoucherCode();
                List<OrderCreatePriceVoucherEligibility> eligibilities = orderCreatePriceVoucher.getEligibilities();
                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilities, 10));
                for (OrderCreatePriceVoucherEligibility orderCreatePriceVoucherEligibility : eligibilities) {
                    arrayList10.add(new PriceVoucherEligibility(orderCreatePriceVoucherEligibility.getEligibilityId(), orderCreatePriceVoucherEligibility.getEligibilityTypeId()));
                }
                arrayList9.add(new PriceVoucher(voucherCode, arrayList10));
            }
            arrayList = arrayList9;
        } else {
            arrayList = null;
        }
        List<OrderCreatePriceVoucher> applicableVouchers = orderCreationData.getApplicableVouchers();
        if (applicableVouchers != null) {
            List<OrderCreatePriceVoucher> list3 = applicableVouchers;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (OrderCreatePriceVoucher orderCreatePriceVoucher2 : list3) {
                String voucherCode2 = orderCreatePriceVoucher2.getVoucherCode();
                List<OrderCreatePriceVoucherEligibility> eligibilities2 = orderCreatePriceVoucher2.getEligibilities();
                ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilities2, 10));
                for (OrderCreatePriceVoucherEligibility orderCreatePriceVoucherEligibility2 : eligibilities2) {
                    arrayList11.add(new PriceVoucherEligibility(orderCreatePriceVoucherEligibility2.getEligibilityId(), orderCreatePriceVoucherEligibility2.getEligibilityTypeId()));
                }
                arrayList3.add(new PriceVoucher(voucherCode2, arrayList11));
            }
        }
        return new PricesCalculateData(priceSummary, arrayList6, arrayList7, arrayList8, arrayList, arrayList3, orderCreationData.getApplicableCard(), orderCreationData.getInapplicableCard());
    }

    public static final Product toProduct(OrderCreateProductItemData orderCreateProductItemData) {
        ProductPrice productPrice;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(orderCreateProductItemData, "<this>");
        String referenceId = orderCreateProductItemData.getReferenceId();
        String signature = orderCreateProductItemData.getSignature();
        List<BasketCreateProductDetailData> detail = orderCreateProductItemData.getDetail();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(detail, 10));
        Iterator<T> it = detail.iterator();
        while (true) {
            productPrice = null;
            ArrayList arrayList4 = null;
            arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            BasketCreateProductDetailData basketCreateProductDetailData = (BasketCreateProductDetailData) it.next();
            Integer eventId = basketCreateProductDetailData.getEventId();
            String poiCode = basketCreateProductDetailData.getPoiCode();
            List<BasketCreateSelectedItemData> selectedItems = basketCreateProductDetailData.getSelectedItems();
            if (selectedItems != null) {
                List<BasketCreateSelectedItemData> list = selectedItems;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new SelectedItemList(((BasketCreateSelectedItemData) it2.next()).getItemId()));
                }
            } else {
                arrayList2 = null;
            }
            List<BasketCreateSelectedItemOptionData> selectedItemOptions = basketCreateProductDetailData.getSelectedItemOptions();
            if (selectedItemOptions != null) {
                List<BasketCreateSelectedItemOptionData> list2 = selectedItemOptions;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (BasketCreateSelectedItemOptionData basketCreateSelectedItemOptionData : list2) {
                    arrayList4.add(new SelectedItemOptionList(basketCreateSelectedItemOptionData.getItemOptionIds(), basketCreateSelectedItemOptionData.getParentItemOptionGroup(), basketCreateSelectedItemOptionData.getParentItem()));
                }
            }
            arrayList3.add(new ProductDetail(eventId, poiCode, arrayList2, arrayList4));
        }
        int quantity = orderCreateProductItemData.getQuantity();
        OrderCreateProductItemPrice price = orderCreateProductItemData.getPrice();
        if (price != null) {
            Double unitPrice = price.getUnitPrice();
            Double unitPriceAdjustment = price.getUnitPriceAdjustment();
            Double totalPrice = price.getTotalPrice();
            List<OrderCreateProductItemDiscountList> discounts = price.getDiscounts();
            if (discounts != null) {
                List<OrderCreateProductItemDiscountList> list3 = discounts;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (OrderCreateProductItemDiscountList orderCreateProductItemDiscountList : list3) {
                    arrayList.add(new DiscountList(orderCreateProductItemDiscountList.getDiscountName(), orderCreateProductItemDiscountList.getDiscountCode(), orderCreateProductItemDiscountList.getDiscountAmount(), orderCreateProductItemDiscountList.getMaRelated()));
                }
            }
            productPrice = new ProductPrice(unitPrice, unitPriceAdjustment, totalPrice, arrayList);
        }
        return new Product(referenceId, signature, arrayList3, quantity, productPrice);
    }
}
