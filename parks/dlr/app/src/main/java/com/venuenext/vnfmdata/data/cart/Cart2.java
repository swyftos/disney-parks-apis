package com.venuenext.vnfmdata.data.cart;

import com.venuenext.vncore.error.VNError;
import com.venuenext.vncore.error.VNErrorCode;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.Product;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnlocationservice.Analytics;
import com.venuenext.vnlocationservice.stadium.Seat;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Cart2 implements Serializable {
    private List<Cart2Entry> entries;
    private Fulfilment fulfilment;
    private Map<Listener, Void> listeners;
    private Menu menu;
    private String orderUuid;
    private PTSTOrderData ptstOrderData;
    private Stand stand;
    private Total total;

    public static class Listener implements Serializable {
        public void onCart2EntryQuantityChanged() {
        }

        public void onCart2TotalChanged() {
        }
    }

    public Cart2(String str, PTSTOrderData pTSTOrderData, Stand stand, Menu menu, Total total, Fulfilment fulfilment, List<Cart2Entry> list) {
        this.listeners = new HashMap();
        setOrderUuid(str);
        setPtstOrderData(pTSTOrderData);
        setStand(stand);
        setMenu(menu);
        setTotal(total);
        setFulfilment(fulfilment);
        setEntries(list);
    }

    private void addFulfilmentJSONData(JSONObject jSONObject) {
        Fulfilment fulfilment;
        if (jSONObject == null || (fulfilment = this.fulfilment) == null) {
            return;
        }
        try {
            Date date = fulfilment.getDate();
            if (date != null) {
                jSONObject.put("fulfillment_date", new SimpleDateFormat(Utils.DateTime.DATE_FORMAT_2).format(date));
            }
            com.venuenext.vnfmdata.utils.Utils.TimeSlots.TimeSlot slot = this.fulfilment.getSlot();
            if (slot != null) {
                jSONObject.put("fulfillment_slot", slot.getSlot());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void addLinkedItems(Cart2Entry cart2Entry, JSONArray jSONArray) {
        List<JSONObject> linkedEntriesJsonData;
        if (!(cart2Entry instanceof Cart2Entry.Cart2ProductEntry) || (linkedEntriesJsonData = ((Cart2Entry.Cart2ProductEntry) cart2Entry).getLinkedEntriesJsonData()) == null) {
            return;
        }
        Iterator<JSONObject> it = linkedEntriesJsonData.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
    }

    private void addPTSTJSONData(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        PTSTOrderData pTSTOrderData = this.ptstOrderData;
        int i = pTSTOrderData.serviceType;
        try {
            if (i == 2) {
                Seat seat = ((PTSTOrderData.DeliveryOrderData) pTSTOrderData.data).seat;
                jSONObject.put("seat", seat.toJSON());
                jSONObject.put("order_location_uuid", seat.getSeatUuid());
            } else if (i == 3) {
                PTSTOrderData.FriendDeliveryOrderData friendDeliveryOrderData = (PTSTOrderData.FriendDeliveryOrderData) pTSTOrderData.data;
                String str = friendDeliveryOrderData.friendName;
                if (str != null) {
                    jSONObject.put("friend_name", str);
                }
                String str2 = friendDeliveryOrderData.friendPhone;
                if (str2 != null) {
                    jSONObject.put("friend_phone", str2);
                }
                Seat seat2 = friendDeliveryOrderData.friendSeat;
                if (seat2 != null) {
                    jSONObject.put("seat", seat2.toJSON());
                    jSONObject.put("order_location_uuid", seat2.getSeatUuid());
                }
            } else if (i == 6) {
                jSONObject.put("location", ((PTSTOrderData.FindDeliveryOrderData) pTSTOrderData.data).location);
            }
            JSONObject json = this.ptstOrderData.getUserAttributes().toJson();
            if (json != null) {
                jSONObject.put("user_attributes", json);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private JSONObject buildMenuItemsJson(JSONObject jSONObject) {
        Product serviceFeeProduct;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (Cart2Entry cart2Entry : this.entries) {
                jSONArray.put(cart2Entry.getOrderJsonData());
                addLinkedItems(cart2Entry, jSONArray);
            }
            int serviceType = this.menu.getServiceType();
            if ((serviceType == 2 || serviceType == 3) && jSONArray.length() > 0 && (serviceFeeProduct = this.menu.getServiceFeeProduct()) != null && serviceFeeProduct.getMenuItemUuid() != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("menu_item_uuid", serviceFeeProduct.getMenuItemUuid());
                jSONObject2.put("quantity", 1);
                jSONArray.put(jSONObject2);
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("stand_menu_uuid", this.menu.getStandMenuUuid());
                jSONObject.put("order_menu_items", jSONArray);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private VNError checkMaxItemQuantity(Cart2Entry cart2Entry) {
        int maxItemQuantity = cart2Entry.productGroup.getProductInfo().getMaxItemQuantity();
        if (maxItemQuantity == -1) {
            return null;
        }
        for (Cart2Entry cart2Entry2 : this.entries) {
            if (cart2Entry2.productGroup == cart2Entry.productGroup && cart2Entry2.quantity + cart2Entry.quantity > maxItemQuantity) {
                return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_InvalidQuantity, "Only " + maxItemQuantity + " of this item per order allowed.");
            }
        }
        if (cart2Entry.quantity <= maxItemQuantity) {
            return null;
        }
        return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_InvalidQuantity, "Only " + maxItemQuantity + " of this item per order allowed.");
    }

    private String getAnalyticsJsonParam(Cart2Entry cart2Entry) {
        if (cart2Entry == null || cart2Entry.getProductGroup() == null) {
            return null;
        }
        return String.format("{\"type\":\"FM\",\"uuid\":\"%s\"}", cart2Entry.getProductGroup().getMenuItemUuid());
    }

    private int getEntryIndexInCart(Cart2Entry cart2Entry) {
        for (int i = 0; i < this.entries.size(); i++) {
            if (this.entries.get(i).getEntryIdentifier().equals(cart2Entry.getEntryIdentifier())) {
                return i;
            }
        }
        return -1;
    }

    public static Cart2 restoreFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Cart2 cart2 = new Cart2(Utils.JSON.optString(jSONObject, "orderUuid", null), PTSTOrderData.restoreFromJson(jSONObject.optJSONObject("ptstOrderData")), Stand.restoreFromJson(jSONObject.optJSONObject("stand")), Menu.restoreFromJson(jSONObject.optJSONObject("menu")), Total.restoreFromJson(jSONObject.optJSONObject("total")), Fulfilment.restoreFromJson(jSONObject.optJSONObject("fulfilment")), null);
        cart2.setEntries(restoreFromJsonEntries(cart2, jSONObject.optJSONArray("entries")));
        return cart2;
    }

    private static List<Cart2Entry> restoreFromJsonEntries(Cart2 cart2, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString("className");
                arrayList.add("Cart2ProductEntry".equals(strOptString) ? Cart2Entry.Cart2ProductEntry.restoreFromJson(cart2, jSONObjectOptJSONObject) : "Cart2ComboEntry".equals(strOptString) ? Cart2Entry.Cart2ComboEntry.restoreFromJson(cart2, jSONObjectOptJSONObject) : null);
            }
        }
        return arrayList;
    }

    private void sendEntryAnalytics(Cart2Entry cart2Entry) {
        Menu menu;
        Stand stand;
        getAnalyticsJsonParam(cart2Entry);
        String name = cart2Entry.getName();
        if (Utils.Str.isEmpty(name)) {
            name = cart2Entry.getDescription();
        }
        if (Utils.Str.isEmpty(name)) {
            name = (cart2Entry.getProductGroup() == null || cart2Entry.getProductGroup().getProductInfo() == null) ? null : cart2Entry.getProductGroup().getProductInfo().getMarketingDescription();
        }
        if (Analytics.getInstance() != null) {
            Analytics analytics = Analytics.getInstance();
            Analytics.Categories categories = Analytics.Categories.MOBILE;
            Analytics.Actions actions = Analytics.Actions.ADD_TO_CART;
            Analytics.Property property = new Analytics.Property(Analytics.Properties.ADD_TO_CART_ITEM_NAME, name);
            Analytics.Property property2 = new Analytics.Property(Analytics.Properties.ADD_TO_CART_ITEM_TYPE, "FM");
            Analytics.Property property3 = new Analytics.Property(Analytics.Properties.ADD_TO_CART_ITEM_UUID, cart2Entry.getProductGroup() != null ? cart2Entry.getProductGroup().getMenuItemUuid() : Utils.Str.EMPTY_STRING);
            Analytics.Properties properties = Analytics.Properties.PRODUCT_TYPE;
            Cart2 cart2 = cart2Entry.cart;
            Analytics.Property property4 = new Analytics.Property(properties, Product.Type.toString((cart2 == null || (stand = cart2.stand) == null) ? 0 : stand.getProductType()));
            Analytics.Properties properties2 = Analytics.Properties.SERVICE_TYPE;
            Cart2 cart3 = cart2Entry.cart;
            analytics.send(categories, actions, new Analytics.Property[]{property, property2, property3, property4, new Analytics.Property(properties2, (cart3 == null || (menu = cart3.menu) == null) ? "unknown" : menu.getServiceTypeName())});
        }
    }

    private JSONArray toJsonEntries(List<Cart2Entry> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<Cart2Entry> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJson());
        }
        return jSONArray;
    }

    private VNError validateCart2Entry(Cart2Entry cart2Entry) {
        String displayName = getMenu().getDisplayName();
        boolean z = false;
        if (!(getMenu() != null ? getMenu().isOrdersEnabled() : false)) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_OrdersDisabled, !Utils.Str.isEmpty(displayName) ? String.format("%s is not available", displayName) : "Orders are not available at the moment");
        }
        if (!getMenu().isOrderNow() && !getMenu().isOrderAHead()) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_FulfillmentTime, !Utils.Str.isEmpty(displayName) ? String.format("%s is available between %s", displayName, getMenu().getTimeWindow()) : String.format("Orders are available between %s", getMenu().getTimeWindow()));
        }
        int alcoholCount = cart2Entry.getAlcoholCount();
        int totalAlcoholQuantity = getTotalAlcoholQuantity();
        int alcoholLimit = getMenu().getAlcoholLimit();
        if (alcoholCount > 0 && totalAlcoholQuantity + alcoholCount > alcoholLimit) {
            z = true;
        }
        if (z) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_AlcoholLimit, !Utils.Str.isEmpty(getStand().getAlcoholLimitMessage()) ? getStand().getAlcoholLimitMessage() : "Alcohol limit reached");
        }
        if (cart2Entry.getQuantity() <= 0) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_InvalidQuantity, "Please select quantity");
        }
        if (!cart2Entry.isValid()) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_InvalidSelection, "Please make a valid selection");
        }
        BigDecimal maxOrderAmountInDollars = getMenu().getMaxOrderAmountInDollars();
        float fFloatValue = maxOrderAmountInDollars.floatValue();
        float fFloatValue2 = getTotalItemsPrice().floatValue();
        float fFloatValue3 = cart2Entry.getTotalPrice().floatValue();
        if (fFloatValue > 0.0f && fFloatValue < fFloatValue2 + fFloatValue3) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_MaxOrderAmount, String.format("Max order amount reached - $%s", maxOrderAmountInDollars));
        }
        String alcoholWarningMessage = getStand().getAlcoholWarningMessage();
        if (alcoholCount > 0 && totalAlcoholQuantity == 0 && !Utils.Str.isEmpty(alcoholWarningMessage)) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_AlcoholWarning, alcoholWarningMessage);
        }
        VNError vNErrorCheckMaxItemQuantity = checkMaxItemQuantity(cart2Entry);
        if (vNErrorCheckMaxItemQuantity != null) {
            return vNErrorCheckMaxItemQuantity;
        }
        return null;
    }

    private VNError validateEntryForUpdate(Cart2Entry cart2Entry, float f, int i) {
        BigDecimal maxOrderAmountInDollars = getMenu().getMaxOrderAmountInDollars();
        float fFloatValue = maxOrderAmountInDollars.floatValue();
        float fFloatValue2 = getTotalItemsPrice().floatValue();
        float fFloatValue3 = cart2Entry.getTotalPrice().floatValue();
        int alcoholCount = cart2Entry.getAlcoholCount();
        int totalAlcoholQuantity = getTotalAlcoholQuantity();
        int alcoholLimit = getMenu().getAlcoholLimit();
        if (alcoholCount > 0 && alcoholLimit < (totalAlcoholQuantity + alcoholCount) - i) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_AlcoholLimit, !Utils.Str.isEmpty(getStand().getAlcoholLimitMessage()) ? getStand().getAlcoholLimitMessage() : "Alcohol limit reached");
        }
        if (!cart2Entry.isValid()) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_InvalidSelection, "Pleases make a valid selection");
        }
        if (fFloatValue > 0.0f && fFloatValue < (fFloatValue2 + fFloatValue3) - f) {
            return VNError.buildCartValidationError(VNErrorCode.Cart2ValidationError_MaxOrderAmount, String.format("Max order amount reached - $%s", maxOrderAmountInDollars));
        }
        VNError vNErrorCheckMaxItemQuantity = checkMaxItemQuantity(cart2Entry);
        if (vNErrorCheckMaxItemQuantity != null) {
            return vNErrorCheckMaxItemQuantity;
        }
        return null;
    }

    public VNError addEntry(Cart2Entry cart2Entry) {
        VNError vNErrorValidateCart2Entry = validateCart2Entry(cart2Entry);
        if (vNErrorValidateCart2Entry != null && vNErrorValidateCart2Entry.getCode() != VNErrorCode.Cart2ValidationError_AlcoholWarning) {
            return vNErrorValidateCart2Entry;
        }
        Cart2Entry cart2EntryHasEntry = hasEntry(cart2Entry);
        if (cart2EntryHasEntry != null) {
            cart2EntryHasEntry.quantity += cart2Entry.quantity;
        } else {
            this.entries.add(cart2Entry);
        }
        notifyListeners("onCart2EntryQuantityChanged");
        sendEntryAnalytics(cart2Entry);
        setTotal(null);
        return vNErrorValidateCart2Entry;
    }

    public void addListener(Listener listener) {
        this.listeners.put(listener, null);
    }

    public void clear() {
        this.entries.clear();
        setTotal(null);
        notifyListeners("onCart2EntryQuantityChanged");
    }

    public void clearTimeSlot() {
        if (getFulfilment() != null) {
            getFulfilment().clearSlot();
        }
    }

    public Product getDeliveryFee() {
        if (Stand.UsageType.getUsageType(this.ptstOrderData.serviceType) == 2) {
            return this.menu.getServiceFeeProduct();
        }
        return null;
    }

    public List<Cart2Entry> getEntries() {
        return this.entries;
    }

    public Fulfilment getFulfilment() {
        return this.fulfilment;
    }

    protected Class getListenerClass() {
        return Listener.class;
    }

    public Menu getMenu() {
        return this.menu;
    }

    public String getOrderUuid() {
        return this.orderUuid;
    }

    public JSONObject getPostData() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (Utils.Str.lenght(this.orderUuid) > 0) {
                jSONObject.put("order_uuid", this.orderUuid);
            }
            buildMenuItemsJson(jSONObject);
            addPTSTJSONData(jSONObject);
            addFulfilmentJSONData(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public PTSTOrderData getPtstOrderData() {
        return this.ptstOrderData;
    }

    public Stand getStand() {
        return this.stand;
    }

    public Total getTotal() {
        return this.total;
    }

    public int getTotalAlcoholQuantity() {
        Iterator<Cart2Entry> it = this.entries.iterator();
        int alcoholCount = 0;
        while (it.hasNext()) {
            alcoholCount += it.next().getAlcoholCount();
        }
        return alcoholCount;
    }

    public BigDecimal getTotalItemsPrice() {
        BigDecimal bigDecimal = new BigDecimal(0);
        Iterator<Cart2Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            bigDecimal = bigDecimal.add(it.next().getTotalPrice());
        }
        return bigDecimal;
    }

    public int getTotalItemsPriceInCents() {
        try {
            return getTotalItemsPrice().movePointRight(2).intValueExact();
        } catch (ArithmeticException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public BigDecimal getTotalPrice() {
        if (this.total != null) {
            return new BigDecimal(this.total.getTotalAmountInCents()).movePointLeft(2);
        }
        BigDecimal totalItemsPrice = getTotalItemsPrice();
        Product deliveryFee = getDeliveryFee();
        return deliveryFee != null ? totalItemsPrice.add(deliveryFee.getPrice()) : totalItemsPrice;
    }

    public int getTotalPriceInCents() {
        try {
            return getTotalPrice().movePointRight(2).intValueExact();
        } catch (ArithmeticException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int getTotalQuantity() {
        Iterator<Cart2Entry> it = this.entries.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += it.next().getQuantity();
        }
        return quantity;
    }

    public BigDecimal getTotalTaxRate() {
        return this.total == null ? BigDecimal.ZERO : new BigDecimal(this.total.getTaxRate());
    }

    public BigDecimal getTotalTaxValue() {
        return this.total == null ? BigDecimal.ZERO : new BigDecimal(this.total.getTaxAmountInCents()).movePointLeft(2);
    }

    public int getTotalTaxValueInCents() {
        Total total = this.total;
        if (total == null) {
            return 0;
        }
        return total.getTaxAmountInCents();
    }

    public Cart2Entry hasEntry(Cart2Entry cart2Entry) {
        for (Cart2Entry cart2Entry2 : this.entries) {
            boolean zEquals = cart2Entry2.getProductGroupIdentifier().equals(cart2Entry.getProductGroupIdentifier());
            boolean zEquals2 = Utils.Str.equals(cart2Entry2.getNotes(), cart2Entry.getNotes());
            if (zEquals && zEquals2) {
                if ((cart2Entry instanceof Cart2Entry.Cart2ProductEntry) && (cart2Entry2 instanceof Cart2Entry.Cart2ProductEntry)) {
                    Cart2Entry.ModifierCartEntry.List selectedModifiers = ((Cart2Entry.Cart2ProductEntry) cart2Entry).getSelectedModifiers();
                    Cart2Entry.ModifierCartEntry.List selectedModifiers2 = ((Cart2Entry.Cart2ProductEntry) cart2Entry2).getSelectedModifiers();
                    boolean z = true;
                    boolean z2 = selectedModifiers == null || selectedModifiers.isEmpty();
                    if (selectedModifiers2 != null && !selectedModifiers2.isEmpty()) {
                        z = false;
                    }
                    if (z2 && z) {
                        return cart2Entry2;
                    }
                    if (z2 || z || !selectedModifiers.equals(selectedModifiers2)) {
                    }
                }
                return cart2Entry2;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return this.entries.isEmpty();
    }

    protected void notifyListeners(String str) {
        Method method;
        Class listenerClass = getListenerClass();
        if (listenerClass != null) {
            try {
                method = listenerClass.getMethod(str, null);
            } catch (Exception unused) {
                method = null;
            }
        } else {
            method = null;
        }
        if (method == null || this.listeners == null) {
            return;
        }
        Iterator it = new HashSet(this.listeners.keySet()).iterator();
        while (it.hasNext()) {
            try {
                method.invoke((Listener) it.next(), null);
            } catch (Exception unused2) {
            }
        }
    }

    public void removeEntry(Cart2Entry cart2Entry) {
        int i = 0;
        while (true) {
            if (i >= this.entries.size()) {
                i = -1;
                break;
            } else if (this.entries.get(i).getEntryIdentifier().equals(cart2Entry.getEntryIdentifier())) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.entries.remove(i);
            setTotal(null);
        }
        notifyListeners("onCart2EntryQuantityChanged");
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public VNError replaceEntry(Cart2Entry cart2Entry) {
        int entryIndexInCart = getEntryIndexInCart(cart2Entry);
        VNError vNErrorValidateReplaceEntry = validateReplaceEntry(cart2Entry);
        if (vNErrorValidateReplaceEntry != null) {
            return vNErrorValidateReplaceEntry;
        }
        Cart2Entry cart2EntryHasEntry = hasEntry(cart2Entry);
        if (cart2EntryHasEntry == null || entryIndexInCart < 0 || this.entries.size() <= 1) {
            if (entryIndexInCart >= 0) {
                this.entries.set(entryIndexInCart, cart2Entry);
            }
        } else if (cart2EntryHasEntry.getEntryIdentifier().equals(cart2Entry.getEntryIdentifier())) {
            cart2EntryHasEntry.quantity = cart2Entry.quantity;
        } else {
            cart2EntryHasEntry.quantity += cart2Entry.quantity;
            this.entries.remove(entryIndexInCart);
        }
        notifyListeners("onCart2EntryQuantityChanged");
        setTotal(null);
        return null;
    }

    public void setEntries(List<Cart2Entry> list) {
        this.entries = list;
        if (list == null) {
            this.entries = new ArrayList();
        }
    }

    public void setFulfilment(Fulfilment fulfilment) {
        this.fulfilment = fulfilment;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public void setOrderUuid(String str) {
        if (str == null) {
            str = UUID.randomUUID().toString();
        }
        this.orderUuid = str;
    }

    public void setPromoCode(String str) {
        this.ptstOrderData.getUserAttributes().setPromoCode(str);
    }

    public void setPtstOrderData(PTSTOrderData pTSTOrderData) {
        this.ptstOrderData = pTSTOrderData;
    }

    public void setStand(Stand stand) {
        this.stand = stand;
    }

    public void setTotal(Total total) {
        this.total = total;
        notifyListeners("onCart2TotalChanged");
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = this.orderUuid;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("orderUuid", obj);
            Stand stand = this.stand;
            jSONObject.put("stand", stand != null ? stand.toJson() : JSONObject.NULL);
            Menu menu = this.menu;
            jSONObject.put("menu", menu != null ? menu.toJson() : JSONObject.NULL);
            PTSTOrderData pTSTOrderData = this.ptstOrderData;
            jSONObject.put("ptstOrderData", pTSTOrderData != null ? pTSTOrderData.toJson() : JSONObject.NULL);
            Total total = this.total;
            jSONObject.put("total", total != null ? total.toJson() : JSONObject.NULL);
            Fulfilment fulfilment = this.fulfilment;
            jSONObject.put("fulfilment", fulfilment != null ? fulfilment.toJson() : JSONObject.NULL);
            List<Cart2Entry> list = this.entries;
            jSONObject.put("entries", (list == null || list.size() <= 0) ? JSONObject.NULL : toJsonEntries(this.entries));
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public JSONObject toRecommendationsJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (Utils.Str.lenght(this.orderUuid) > 0) {
                jSONObject.put("order_uuid", this.orderUuid);
            }
            buildMenuItemsJson(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Cart2Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append("\n");
        }
        String str = this.orderUuid;
        Object obj = this.total;
        if (obj == null) {
            obj = Utils.Str.EMPTY_STRING;
        }
        return String.format("order uuid:%s\n\ntotal:\n%s\n\nentries:\n%s", str, obj, sb.toString());
    }

    public void unlinkEntry(String str, String str2) {
        int i = 0;
        while (true) {
            if (i >= this.entries.size()) {
                i = -1;
                break;
            } else if (this.entries.get(i).getEntryIdentifier().equals(str2)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            Cart2Entry cart2Entry = this.entries.get(i);
            if (cart2Entry instanceof Cart2Entry.Cart2ProductEntry) {
                ((Cart2Entry.Cart2ProductEntry) cart2Entry).removeLinkedEntry(str);
                notifyListeners("onCart2EntryQuantityChanged");
            }
        }
    }

    public VNError validateReplaceEntry(Cart2Entry cart2Entry) {
        int entryIndexInCart = getEntryIndexInCart(cart2Entry);
        if (entryIndexInCart < 0) {
            return null;
        }
        Cart2Entry cart2Entry2 = this.entries.get(entryIndexInCart);
        VNError vNErrorValidateEntryForUpdate = validateEntryForUpdate(cart2Entry, cart2Entry2.getTotalPrice().floatValue(), cart2Entry2.getAlcoholCount());
        if (vNErrorValidateEntryForUpdate != null) {
            return vNErrorValidateEntryForUpdate;
        }
        return null;
    }

    public int getTotalAlcoholQuantity(String str) {
        for (Cart2Entry cart2Entry : this.entries) {
            if (cart2Entry.getProductGroupIdentifier().equals(str)) {
                return cart2Entry.getAlcoholCount();
            }
        }
        return 0;
    }

    public Cart2(Cart2 cart2) {
        this(cart2.getOrderUuid(), cart2.getPtstOrderData(), cart2.getStand(), cart2.getMenu(), cart2.getTotal(), cart2.getFulfilment(), cart2.getEntries());
    }
}
