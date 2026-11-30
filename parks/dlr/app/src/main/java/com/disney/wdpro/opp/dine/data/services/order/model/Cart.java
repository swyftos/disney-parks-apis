package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.order.mappers.VnMenuMapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.MooPaymentType;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanAddOnProductDetails;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanFoodCategory;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanItem;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.NonDinePlanProduct;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNCart2Wrapper;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWithUuidsWrapper;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.venuenext.vncore.error.VNError;
import com.venuenext.vncore.error.VNErrorCode;
import com.venuenext.vncore.error.VNErrorDomain;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.Stand;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class Cart implements Serializable {
    private static final int UNKNOWN_ITEM_TRACKER_ID = -1;
    private static final long serialVersionUID = 1;
    CartDinePlanInfo cartDinePlanInfo;
    private HashMap<Integer, CartEntryDinePlanInfo> cartEntryDinePlanInfoHashMap;
    private LinkedHashMap<String, CartEntry> cartEntryHashMap;
    private HashMap<Integer, CartEntryCouponUserSelection> cartEntryUserSelectionHashMap;
    private Facility facility;
    private int nextAvailableItemTrackerId;
    private VNCart2Wrapper vnCart2Wrapper;
    private String orderUuid = "";
    private Set<String> newAddedCartItems = new HashSet();

    public static final class Total {
        private final int discountAmount;
        private final double discountRate;
        private final int serviceCharge;
        private final int taxAmount;
        private final double taxRate;
        private final int totalAmount;

        public static class Builder {
            private final int totalAmount;
            private int discountAmount = 0;
            private double discountRate = 0.0d;
            private int taxAmount = 0;
            private double taxRate = 0.0d;
            private int serviceCharge = 0;

            public Builder(int i) {
                this.totalAmount = i;
            }

            public Total build() {
                return new Total(this.discountAmount, this.discountRate, this.taxAmount, this.taxRate, this.serviceCharge, this.totalAmount);
            }

            public Builder setDiscountAmount(int i) {
                this.discountAmount = i;
                return this;
            }

            public Builder setDiscountRate(double d) {
                this.discountRate = d;
                return this;
            }

            public Builder setServiceCharge(int i) {
                this.serviceCharge = i;
                return this;
            }

            public Builder setTaxAmount(int i) {
                this.taxAmount = i;
                return this;
            }

            public Builder setTaxRate(double d) {
                this.taxRate = d;
                return this;
            }
        }

        public int getDiscountAmount() {
            return this.discountAmount;
        }

        public double getDiscountRate() {
            return this.discountRate;
        }

        public int getServiceCharge() {
            return this.serviceCharge;
        }

        public int getTaxAmount() {
            return this.taxAmount;
        }

        public double getTaxRate() {
            return this.taxRate;
        }

        public int getTotalAmount() {
            return this.totalAmount;
        }

        private Total(int i, double d, int i2, double d2, int i3, int i4) {
            this.discountAmount = i;
            this.discountRate = d;
            this.taxAmount = i2;
            this.taxRate = d2;
            this.serviceCharge = i3;
            this.totalAmount = i4;
        }
    }

    public Cart() {
        setupVars(null);
    }

    private void addEntryByGivenQty(CartEntry cartEntry, int i) {
        if (i <= 0) {
            return;
        }
        this.newAddedCartItems.clear();
        this.cartEntryHashMap.put(cartEntry.getId(), cartEntry);
        this.newAddedCartItems.add(cartEntry.getId());
        for (int i2 = 1; i2 < i; i2++) {
            CartEntry cartEntryNewClone = cartEntry.newClone(getNextTrackerId());
            this.cartEntryHashMap.put(cartEntryNewClone.getId(), cartEntryNewClone);
            this.newAddedCartItems.add(cartEntryNewClone.getId());
        }
    }

    private void cloneEntriesByGivenQty(CartEntry cartEntry, CartEntry cartEntry2, int i) {
        if (i <= 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            linkAndAddCartEntries(cartEntry.newClone(getNextTrackerId()), cartEntry2.newClone(getNextTrackerId()));
        }
    }

    private static VNError createVNError(Exception exc) {
        return new VNError(exc.fillInStackTrace(), VNErrorDomain.Cart2ValidationDomain, VNErrorCode.Cart2ValidationError_InvalidSelection, (String[]) null, "Please make a valid selection", (String) null);
    }

    private int getNonDinningPlanItemsSubTotal() {
        if (CollectionUtils.isNullOrEmpty(this.cartDinePlanInfo.getNonDinePlanProducts())) {
            return 0;
        }
        final List list = (List) this.cartDinePlanInfo.getNonDinePlanProducts().stream().map(new Function() { // from class: com.disney.wdpro.opp.dine.data.services.order.model.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((NonDinePlanProduct) obj).getItemTrackerId());
            }
        }).collect(Collectors.toList());
        return ((List) getCartEntryList().stream().filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.data.services.order.model.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return list.contains(Integer.valueOf(((CartEntry) obj).getItemTrackerId()));
            }
        }).collect(Collectors.toList())).stream().mapToInt(new ToIntFunction() { // from class: com.disney.wdpro.opp.dine.data.services.order.model.c
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((CartEntry) obj).getEntryFullPrice();
            }
        }).sum();
    }

    private void linkAndAddCartEntries(CartEntry cartEntry, CartEntry cartEntry2) {
        cartEntry.setLinkedUpsellCartEntryId(cartEntry2.getId());
        cartEntry2.setLinkedParentCartEntryId(cartEntry.getId());
        this.cartEntryHashMap.put(cartEntry.getId(), cartEntry);
        this.cartEntryHashMap.put(cartEntry2.getId(), cartEntry2);
    }

    private void linkParentCartEntry(CartEntry cartEntry) {
        CartEntry cartEntry2;
        String linkedParentCartEntryId = cartEntry.getLinkedParentCartEntryId();
        if (com.google.common.base.y.b(linkedParentCartEntryId) || (cartEntry2 = this.cartEntryHashMap.get(linkedParentCartEntryId)) == null) {
            return;
        }
        cartEntry2.setLinkedUpsellCartEntryId(cartEntry.getId());
    }

    private com.google.common.base.p<VNErrorWrapper> processEqualEntries(CartEntry cartEntry, CartEntry cartEntry2, int i) {
        if (i <= 1) {
            return com.google.common.base.p.a();
        }
        int i2 = i - 1;
        com.google.common.base.p<VNErrorWrapper> pVarAddEntry = this.vnCart2Wrapper.addEntry(cartEntry, cartEntry2, i2);
        if (pVarAddEntry.d()) {
            return pVarAddEntry;
        }
        if (cartEntry2 == null) {
            cartEntry.setLinkedParentCartEntryId(null);
            addEntryByGivenQty(cartEntry, i2);
        } else {
            cloneEntriesByGivenQty(cartEntry, cartEntry2, i2);
        }
        return com.google.common.base.p.a();
    }

    private com.google.common.base.p<VNErrorWrapper> processNotEqualEntries(CartEntry cartEntry, CartEntry cartEntry2, CartEntry cartEntry3, int i) {
        this.vnCart2Wrapper.decreaseQtyOrRemoveEntry(cartEntry);
        String linkedUpsellCartEntryId = cartEntry.getLinkedUpsellCartEntryId();
        if (!com.google.common.base.y.b(linkedUpsellCartEntryId)) {
            removeCartEntry(linkedUpsellCartEntryId);
        }
        com.google.common.base.p<VNErrorWrapper> pVarAddEntry = this.vnCart2Wrapper.addEntry(cartEntry2, cartEntry3, i);
        if (pVarAddEntry.d()) {
            this.vnCart2Wrapper.addEntry(cartEntry, 1);
            return pVarAddEntry;
        }
        if (cartEntry3 != null) {
            com.google.common.base.p<VNErrorWrapper> pVarAddEntry2 = this.vnCart2Wrapper.addEntry(cartEntry3, i);
            if (pVarAddEntry2.d()) {
                this.vnCart2Wrapper.decreaseQtyOrRemoveEntry(cartEntry2);
                this.vnCart2Wrapper.addEntry(cartEntry, 1);
                return pVarAddEntry2;
            }
        }
        this.cartEntryHashMap.remove(cartEntry.getId());
        CartEntry cartEntryNewClone = cartEntry2.newClone(cartEntry.getItemTrackerId());
        this.cartEntryHashMap.put(cartEntryNewClone.getId(), cartEntryNewClone);
        if (cartEntry3 == null) {
            linkParentCartEntry(cartEntryNewClone);
            cartEntry2.setLinkedParentCartEntryId(null);
            addEntryByGivenQty(cartEntry2, i - 1);
        } else {
            this.cartEntryHashMap.put(cartEntry3.getId(), cartEntry3);
            cloneEntriesByGivenQty(cartEntry2, cartEntry3, i - 1);
        }
        return com.google.common.base.p.a();
    }

    private void setupVars(VNCart2Wrapper vNCart2Wrapper) {
        this.orderUuid = UUID.randomUUID().toString();
        this.cartEntryHashMap = new LinkedHashMap<>();
        this.cartEntryDinePlanInfoHashMap = new HashMap<>();
        this.cartEntryUserSelectionHashMap = new HashMap<>();
        this.vnCart2Wrapper = vNCart2Wrapper;
        this.nextAvailableItemTrackerId = 1;
    }

    private void unlinkCartRelationships(CartEntry cartEntry) {
        String linkedUpsellCartEntryId = cartEntry.getLinkedUpsellCartEntryId();
        String linkedParentCartEntryId = cartEntry.getLinkedParentCartEntryId();
        if (!com.google.common.base.y.b(linkedUpsellCartEntryId)) {
            cartEntry.setLinkedUpsellCartEntryId(null);
            CartEntry cartEntry2 = this.cartEntryHashMap.get(linkedUpsellCartEntryId);
            if (cartEntry2 != null) {
                cartEntry2.setLinkedParentCartEntryId(null);
            }
        }
        if (com.google.common.base.y.b(linkedParentCartEntryId)) {
            return;
        }
        cartEntry.setLinkedParentCartEntryId(null);
        CartEntry cartEntry3 = this.cartEntryHashMap.get(linkedParentCartEntryId);
        if (cartEntry3 != null) {
            cartEntry3.setLinkedUpsellCartEntryId(null);
        }
    }

    public com.google.common.base.p<VNErrorWrapper> addEntry(CartEntry cartEntry, int i) {
        return addEntry(cartEntry, null, i);
    }

    public void applyDinePlanApplicability(DinePlanApplicability dinePlanApplicability) {
        if (dinePlanApplicability == null) {
            return;
        }
        this.cartEntryDinePlanInfoHashMap.clear();
        if (dinePlanApplicability.getDinePlanItems() == null) {
            return;
        }
        for (DinePlanItem dinePlanItem : dinePlanApplicability.getDinePlanItems()) {
            List<DinePlanProduct> items = dinePlanItem.getItems();
            if (CollectionUtils.isNullOrEmpty(items)) {
                break;
            }
            String couponCode = dinePlanItem.getCouponCode();
            int year = dinePlanItem.getYear();
            int entitlementCost = dinePlanItem.getEntitlementCost();
            int primaryItemTrackerId = items.size() > 1 ? getPrimaryItemTrackerId(items) : -1;
            for (DinePlanProduct dinePlanProduct : items) {
                CartEntryDinePlanInfo.Builder year2 = new CartEntryDinePlanInfo.Builder().setItemTrackerId(dinePlanProduct.getItemTrackerId()).setSkuId(dinePlanProduct.getItemSku()).setFoodCategory(dinePlanProduct.getFoodCategory()).setCouponCode(couponCode).setYear(year);
                if (primaryItemTrackerId == -1 || primaryItemTrackerId == dinePlanProduct.getItemTrackerId()) {
                    year2.setEntitlementCost(entitlementCost);
                } else {
                    year2.setIncluded(true);
                    year2.setEntitlementCost(0);
                }
                if (!CollectionUtils.isNullOrEmpty(dinePlanProduct.getAddOnItems())) {
                    for (DinePlanAddOnProductDetails dinePlanAddOnProductDetails : dinePlanProduct.getAddOnItems()) {
                        year2.addCartEntryModifierDinePlanInfo(new CartEntryModifierDinePlanInfo.Builder().setSkuId(dinePlanAddOnProductDetails.getItemSku()).setParentItemSku(dinePlanAddOnProductDetails.getParentItemSku()).setEntitlementCost(dinePlanAddOnProductDetails.getEntitlementCost()).setPrice(dinePlanAddOnProductDetails.getPrice().doubleValue()).setDiningPlanEligible(dinePlanAddOnProductDetails.isDinePlanEligible()).setYear(year).build());
                    }
                }
                this.cartEntryDinePlanInfoHashMap.put(Integer.valueOf(dinePlanProduct.getItemTrackerId()), year2.build());
            }
        }
        this.cartDinePlanInfo = new CartDinePlanInfo(dinePlanApplicability.getEntitlementCosts(), dinePlanApplicability.getGuestOutOfPocketCostInCents(), dinePlanApplicability.getUnfilledItems(), dinePlanApplicability.getNonDinePlanItems());
    }

    public void clearCouponUserSelections() {
        this.cartEntryUserSelectionHashMap.clear();
    }

    public void clearDinePlanInfo() {
        this.cartDinePlanInfo = null;
        this.cartEntryDinePlanInfoHashMap.clear();
    }

    public boolean couponsModifiedByUser() {
        return !this.cartEntryUserSelectionHashMap.isEmpty();
    }

    public int getAlcoholQuantity() {
        return this.vnCart2Wrapper.getAlcoholQuantity();
    }

    public CartDinePlanInfo getCartDinePlanInfo() {
        return this.cartDinePlanInfo;
    }

    public CartEntry getCartEntry(String str) {
        return this.cartEntryHashMap.get(str);
    }

    public CartEntryDinePlanInfo getCartEntryDinePlanInfo(CartEntry cartEntry) {
        return this.cartEntryDinePlanInfoHashMap.get(Integer.valueOf(cartEntry.getItemTrackerId()));
    }

    public Collection<CartEntry> getCartEntryList() {
        return this.cartEntryHashMap.values();
    }

    public CartEntryCouponUserSelection getCouponUserSelection(CartEntry cartEntry) {
        if (cartEntry == null) {
            return null;
        }
        return this.cartEntryUserSelectionHashMap.get(Integer.valueOf(cartEntry.getItemTrackerId()));
    }

    public CartEntryDinePlanInfo getDinePlanInfoForCartEntry(CartEntry cartEntry) {
        if (cartEntry == null) {
            return null;
        }
        return this.cartEntryDinePlanInfoHashMap.get(Integer.valueOf(cartEntry.getItemTrackerId()));
    }

    public Facility getFacility() {
        return this.facility;
    }

    int getHighestPricedProductTackerId(List<DinePlanProduct> list) {
        DinePlanProduct dinePlanProduct = null;
        double d = 0.0d;
        boolean z = false;
        for (DinePlanProduct dinePlanProduct2 : list) {
            double price = dinePlanProduct2.getPrice();
            if (price > d) {
                z = false;
                dinePlanProduct = dinePlanProduct2;
                d = price;
            } else if (d == price) {
                z = true;
            }
        }
        if (z || dinePlanProduct == null) {
            return -1;
        }
        return dinePlanProduct.getItemTrackerId();
    }

    public int getNextTrackerId() {
        int i = this.nextAvailableItemTrackerId;
        this.nextAvailableItemTrackerId = i + 1;
        return i;
    }

    public String getOrderUuid() {
        return this.orderUuid;
    }

    public String getPaymentTypeForCartEntry(CartEntry cartEntry) {
        return this.cartEntryDinePlanInfoHashMap.get(Integer.valueOf(cartEntry.getItemTrackerId())) == null ? MooPaymentType.DISNEY_APP : MooPaymentType.DISNEY_DINING_PLAN;
    }

    int getPrimaryItemTrackerId(List<DinePlanProduct> list) {
        int itemTrackerId;
        Pattern patternCompile = Pattern.compile(Pattern.quote(DinePlanFoodCategory.ENTREE), 2);
        Iterator<DinePlanProduct> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                itemTrackerId = -1;
                break;
            }
            DinePlanProduct next = it.next();
            String foodCategory = next.getFoodCategory();
            if (foodCategory != null && patternCompile.matcher(foodCategory).find()) {
                itemTrackerId = next.getItemTrackerId();
                break;
            }
        }
        if (itemTrackerId != -1) {
            return itemTrackerId;
        }
        int highestPricedProductTackerId = getHighestPricedProductTackerId(list);
        return highestPricedProductTackerId != -1 ? highestPricedProductTackerId : list.get(0).getItemTrackerId();
    }

    public int getSubtotal() {
        int entryFullPrice = 0;
        if (this.cartEntryHashMap.isEmpty()) {
            return 0;
        }
        Iterator<CartEntry> it = this.cartEntryHashMap.values().iterator();
        while (it.hasNext()) {
            entryFullPrice += it.next().getEntryFullPrice();
        }
        return entryFullPrice;
    }

    public int getTotalItemCount() {
        return this.cartEntryHashMap.size();
    }

    public void initCart(Facility facility) {
        this.facility = facility;
        Stand vnStand = facility.getVnStand();
        this.vnCart2Wrapper = new VNCart2Wrapper(this.orderUuid, vnStand, VnMenuMapper.getVnMenuFromStand(vnStand));
    }

    public boolean isDinePlanOnly() {
        CartDinePlanInfo cartDinePlanInfo = this.cartDinePlanInfo;
        return cartDinePlanInfo != null && cartDinePlanInfo.getOutOfPocketTotal() == 0 && getNonDinningPlanItemsSubTotal() == 0;
    }

    public boolean isInitialized() {
        return this.vnCart2Wrapper != null;
    }

    public void putCouponUserSelection(CartEntry cartEntry, CartEntryCouponUserSelection cartEntryCouponUserSelection) {
        if (cartEntry == null) {
            return;
        }
        this.cartEntryUserSelectionHashMap.put(Integer.valueOf(cartEntry.getItemTrackerId()), cartEntryCouponUserSelection);
    }

    public void putDinePlanInfoForCartEntry(CartEntry cartEntry, CartEntryDinePlanInfo cartEntryDinePlanInfo) {
        if (cartEntry == null || cartEntryDinePlanInfo == null) {
            return;
        }
        this.cartEntryDinePlanInfoHashMap.put(Integer.valueOf(cartEntry.getItemTrackerId()), cartEntryDinePlanInfo);
    }

    public CartEntry removeCartEntry(String str) {
        CartEntry cartEntry = this.cartEntryHashMap.get(str);
        if (cartEntry == null) {
            return null;
        }
        try {
            if (!this.vnCart2Wrapper.decreaseQtyOrRemoveEntry(cartEntry).d()) {
                unlinkCartRelationships(cartEntry);
                CartEntry cartEntryRemove = this.cartEntryHashMap.remove(str);
                removeCouponUserSelection(cartEntryRemove);
                removeDinePlanInfoForCartEntry(cartEntryRemove);
                return cartEntryRemove;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void removeCouponUserSelection(CartEntry cartEntry) {
        if (cartEntry == null) {
            return;
        }
        this.cartEntryUserSelectionHashMap.remove(Integer.valueOf(cartEntry.getItemTrackerId()));
    }

    public void removeDinePlanInfoForCartEntry(CartEntry cartEntry) {
        if (cartEntry == null) {
            return;
        }
        this.cartEntryDinePlanInfoHashMap.remove(Integer.valueOf(cartEntry.getItemTrackerId()));
    }

    public void resetOrderUuid() {
        this.orderUuid = UUID.randomUUID().toString();
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
        Stand vnStand = facility.getVnStand();
        this.vnCart2Wrapper.setStand(vnStand);
        Menu vnMenuFromStand = VnMenuMapper.getVnMenuFromStand(vnStand);
        if (vnMenuFromStand != null) {
            this.vnCart2Wrapper.setMenu(vnMenuFromStand);
        }
    }

    public com.google.common.base.p<VNErrorWrapper> updateCartEntry(String str, CartEntry cartEntry, CartEntry cartEntry2, int i) {
        if (cartEntry == null || i <= 0) {
            return com.google.common.base.p.e(new VNErrorWrapper("Invalid input. Cart entry must not be null. Quantity must be 1 or greater."));
        }
        CartEntry cartEntry3 = this.cartEntryHashMap.get(str);
        if (cartEntry3 == null) {
            return com.google.common.base.p.e(new VNErrorWrapper("Unable to update item. Invalid input."));
        }
        return cartEntry3.equals(cartEntry) ? processEqualEntries(cartEntry, cartEntry2, i) : processNotEqualEntries(cartEntry3, cartEntry, cartEntry2, i);
    }

    public com.google.common.base.p<VNErrorWithUuidsWrapper> updateCartEntryQuantity(CartEntry cartEntry, CartEntry cartEntry2, CartEntry cartEntry3, List<String> list, int i) {
        com.google.common.base.p.a();
        com.google.common.base.p<VNErrorWrapper> pVarRemoveAllFromEntry = this.vnCart2Wrapper.removeAllFromEntry(cartEntry);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (pVarRemoveAllFromEntry.d()) {
            return com.google.common.base.p.e(new VNErrorWithUuidsWrapper((VNErrorWrapper) pVarRemoveAllFromEntry.c(), list));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.cartEntryHashMap.remove((String) it.next());
        }
        unlinkCartRelationships(cartEntry);
        com.google.common.base.p<VNErrorWrapper> pVarAddEntry = addEntry(cartEntry2, cartEntry3, i);
        if (pVarAddEntry.d()) {
            addEntry(cartEntry, cartEntry3, list.size());
        }
        return com.google.common.base.p.e(new VNErrorWithUuidsWrapper(pVarAddEntry.d() ? (VNErrorWrapper) pVarAddEntry.c() : null, new ArrayList(this.newAddedCartItems)));
    }

    public com.google.common.base.p<VNErrorWrapper> addEntry(CartEntry cartEntry, CartEntry cartEntry2, int i) {
        if (i <= 0) {
            return com.google.common.base.p.a();
        }
        try {
            com.google.common.base.p<VNErrorWrapper> pVarAddEntry = this.vnCart2Wrapper.addEntry(cartEntry, cartEntry2, i);
            if (!pVarAddEntry.d()) {
                if (cartEntry2 != null) {
                    com.google.common.base.p<VNErrorWrapper> pVarAddEntry2 = this.vnCart2Wrapper.addEntry(cartEntry2, i);
                    if (pVarAddEntry2.d()) {
                        this.vnCart2Wrapper.decreaseQtyOrRemoveEntry(cartEntry, true);
                        return pVarAddEntry2;
                    }
                    this.cartEntryHashMap.put(cartEntry.getId(), cartEntry);
                    this.cartEntryHashMap.put(cartEntry2.getId(), cartEntry2);
                    cloneEntriesByGivenQty(cartEntry, cartEntry2, i - 1);
                    return pVarAddEntry2;
                }
                addEntryByGivenQty(cartEntry, i);
            }
            return pVarAddEntry;
        } catch (Exception e) {
            return com.google.common.base.p.e(new VNErrorWrapper(createVNError(e)));
        }
    }

    public Cart(VNCart2Wrapper vNCart2Wrapper) {
        if (vNCart2Wrapper != null) {
            setupVars(vNCart2Wrapper);
            return;
        }
        throw new NullPointerException("Can't be null.");
    }

    public com.google.common.base.p<VNErrorWrapper> updateCartEntry(String str, CartEntry cartEntry, int i) {
        return updateCartEntry(str, cartEntry, null, i);
    }

    public Cart(Facility facility) {
        Stand vnStand = facility.getVnStand();
        setupVars(new VNCart2Wrapper(this.orderUuid, vnStand, VnMenuMapper.getVnMenuFromStand(vnStand)));
    }
}
