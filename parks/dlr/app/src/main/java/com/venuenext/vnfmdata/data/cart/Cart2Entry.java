package com.venuenext.vnfmdata.data.cart;

import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnfmdata.data.ComboGroup;
import com.venuenext.vnfmdata.data.ModifierCategory;
import com.venuenext.vnfmdata.data.ModifierGroup;
import com.venuenext.vnfmdata.data.Product;
import com.venuenext.vnfmdata.data.ProductGroup;
import com.venuenext.vnlocationservice.Analytics;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class Cart2Entry implements Serializable {
    private static final String FREE_PRICE_TEXT = "Free";
    protected Cart2 cart;
    protected String entryIdentifier;
    protected String notes;
    protected String paymentType;
    protected ProductGroup productGroup;
    protected int quantity;

    public Cart2Entry(String str, Cart2 cart2, ProductGroup productGroup, int i, String str2, String str3) {
        this.cart = cart2;
        this.productGroup = productGroup;
        this.entryIdentifier = str;
        this.quantity = i;
        this.notes = str2;
        this.paymentType = str3;
    }

    public static Cart2Entry createCopy(Cart2Entry cart2Entry) {
        if (cart2Entry instanceof Cart2ProductEntry) {
            return new Cart2ProductEntry((Cart2ProductEntry) cart2Entry);
        }
        if (cart2Entry instanceof Cart2ComboEntry) {
            return new Cart2ComboEntry((Cart2ComboEntry) cart2Entry);
        }
        return null;
    }

    public abstract int getAlcoholCount();

    public abstract String getDescription();

    public String getEntryIdentifier() {
        return this.entryIdentifier;
    }

    public abstract String getName();

    public String getNotes() {
        return this.notes;
    }

    public abstract JSONObject getOrderJsonData();

    public String getPaymentType() {
        return this.paymentType;
    }

    public ProductGroup getProductGroup() {
        return this.productGroup;
    }

    public abstract String getProductGroupIdentifier();

    public abstract String getProductMenuItemUuid();

    public int getQuantity() {
        return this.quantity;
    }

    public abstract BigDecimal getSinglePrice();

    public abstract int getSinglePriceInCents();

    public abstract BigDecimal getTotalPrice();

    public abstract int getTotalPriceInCents();

    public abstract boolean isValid();

    public void setNotes(String str) {
        this.notes = str;
    }

    public void setPaymentType(String str) {
        this.paymentType = str;
    }

    public void setQuantity(int i) {
        this.quantity = i;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("className", getClass().getSimpleName());
            ProductGroup productGroup = this.productGroup;
            jSONObject.put("productGroup", productGroup != null ? productGroup.toJson() : JSONObject.NULL);
            Object obj = this.entryIdentifier;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("entryIdentifier", obj);
            jSONObject.put("quantity", this.quantity);
            Object obj2 = this.notes;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("notes", obj2);
            Object obj3 = this.paymentType;
            if (obj3 == null) {
                obj3 = JSONObject.NULL;
            }
            jSONObject.put("paymentType", obj3);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public static class Cart2ComboEntry extends Cart2Entry {
        private Map<ComboGroup, ArrayList<Cart2ProductEntry>> productEntries;

        public Cart2ComboEntry(String str, Cart2 cart2, ProductGroup productGroup, int i, Map<ComboGroup, ArrayList<Cart2ProductEntry>> map, String str2, String str3) {
            super(str, cart2, productGroup, i, str2, str3);
            this.productEntries = map;
        }

        private Cart2ProductEntry getProductEntry(ProductGroup productGroup, ArrayList<Cart2ProductEntry> arrayList) {
            for (Cart2ProductEntry cart2ProductEntry : arrayList) {
                if (Utils.Str.equals(cart2ProductEntry.getProductGroup().getMenuItemUuid(), productGroup.getMenuItemUuid())) {
                    return cart2ProductEntry;
                }
            }
            return null;
        }

        private boolean isCompleted(ComboGroup comboGroup) {
            boolean z;
            int maxCount = comboGroup.getMaxCount();
            int minCount = comboGroup.getMinCount();
            ArrayList<Cart2ProductEntry> arrayList = this.productEntries.get(comboGroup);
            int size = arrayList != null ? arrayList.size() : 0;
            boolean z2 = size >= minCount && size <= maxCount;
            if (arrayList == null) {
                z = true;
                break;
            }
            Iterator<Cart2ProductEntry> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                if (!it.next().isValid()) {
                    z = false;
                    break;
                }
            }
            return z2 && z;
        }

        private void orderSelectedComboGroups() {
            ComboGroup.List comboGroups = this.productGroup.getComboGroups();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (ComboGroup comboGroup : comboGroups) {
                ArrayList<Cart2ProductEntry> arrayList = this.productEntries.get(comboGroup);
                if (arrayList != null) {
                    linkedHashMap.put(comboGroup, orderSelectedComboItems(comboGroup, arrayList));
                }
            }
            this.productEntries = linkedHashMap;
        }

        private ArrayList<Cart2ProductEntry> orderSelectedComboItems(ComboGroup comboGroup, ArrayList<Cart2ProductEntry> arrayList) {
            ProductGroup.List items = comboGroup.getItems();
            ArrayList<Cart2ProductEntry> arrayList2 = new ArrayList<>();
            Iterator<ProductGroup> it = items.iterator();
            while (it.hasNext()) {
                Cart2ProductEntry productEntry = getProductEntry(it.next(), arrayList);
                if (productEntry != null) {
                    arrayList2.add(productEntry);
                }
            }
            return arrayList2;
        }

        public static Cart2ProductEntry restoreFromJson(Cart2 cart2, JSONObject jSONObject) {
            return null;
        }

        public void addProductEntry(ComboGroup comboGroup, Cart2ProductEntry cart2ProductEntry) {
            ArrayList<Cart2ProductEntry> arrayList = this.productEntries.get(comboGroup);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.productEntries.put(comboGroup, arrayList);
            }
            arrayList.add(cart2ProductEntry);
            orderSelectedComboGroups();
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public int getAlcoholCount() {
            Iterator<ComboGroup> it = this.productEntries.keySet().iterator();
            int alcoholCount = 0;
            while (it.hasNext()) {
                Iterator<Cart2ProductEntry> it2 = this.productEntries.get(it.next()).iterator();
                while (it2.hasNext()) {
                    alcoholCount += it2.next().getAlcoholCount();
                }
            }
            return this.quantity * alcoholCount;
        }

        public ArrayList<Cart2ProductEntry> getAllProductEntries() {
            ArrayList<Cart2ProductEntry> arrayList = new ArrayList<>();
            Iterator<ComboGroup> it = this.productEntries.keySet().iterator();
            while (it.hasNext()) {
                arrayList.addAll(this.productEntries.get(it.next()));
            }
            return arrayList;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getDescription() {
            return this.productGroup.getProductInfo().getCombinedDescription();
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getName() {
            return this.productGroup.getProductInfo().getName();
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public JSONObject getOrderJsonData() {
            String str;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("menu_item_uuid", this.productGroup.getMenuItemUuid());
                int quantity = getQuantity();
                jSONObject.put("quantity", quantity);
                if (!Utils.Str.isEmpty(this.notes) && (str = this.notes) != null && !str.equals(Constants.SINGLE_SPACE)) {
                    jSONObject.put("notes", this.notes);
                }
                jSONObject.put("payment_type", !Utils.Str.isEmpty(this.paymentType) ? this.paymentType : JSONObject.NULL);
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < quantity; i++) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<ComboGroup> it = this.productEntries.keySet().iterator();
                    while (it.hasNext()) {
                        Iterator<Cart2ProductEntry> it2 = this.productEntries.get(it.next()).iterator();
                        while (it2.hasNext()) {
                            jSONArray2.put(it2.next().getOrderJsonData());
                        }
                    }
                    jSONArray.put(jSONArray2);
                }
                jSONObject.put("combo_items", jSONArray);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getProductGroupIdentifier() {
            String menuItemUuid = this.productGroup.getMenuItemUuid();
            StringBuilder sb = new StringBuilder(Utils.Str.EMPTY_STRING);
            Iterator<ComboGroup> it = this.productEntries.keySet().iterator();
            while (it.hasNext()) {
                Iterator<Cart2ProductEntry> it2 = this.productEntries.get(it.next()).iterator();
                while (it2.hasNext()) {
                    sb.append(it2.next().getProductGroupIdentifier());
                }
            }
            return menuItemUuid + sb.toString();
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getProductMenuItemUuid() {
            return this.productGroup.getMenuItemUuid();
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public BigDecimal getSinglePrice() {
            BigDecimal defaultPrice = this.productGroup.getProductInfo().getDefaultPrice();
            for (ComboGroup comboGroup : this.productEntries.keySet()) {
                ArrayList<Cart2ProductEntry> arrayList = this.productEntries.get(comboGroup);
                int secondaryPriceThresholdCount = comboGroup.getSecondaryPriceThresholdCount();
                for (int i = 0; i < arrayList.size(); i++) {
                    Cart2ProductEntry cart2ProductEntry = arrayList.get(i);
                    defaultPrice = com.venuenext.vnfmdata.utils.Utils.Modifiers.primaryPrice(secondaryPriceThresholdCount, i) ? defaultPrice.add(cart2ProductEntry.getModifiersPrice()) : defaultPrice.add(cart2ProductEntry.getSinglePriceAfterThreshold());
                }
            }
            return defaultPrice;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public int getSinglePriceInCents() {
            try {
                return getSinglePrice().movePointRight(2).intValueExact();
            } catch (ArithmeticException e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public BigDecimal getTotalPrice() {
            return new BigDecimal(this.quantity).multiply(getSinglePrice());
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public int getTotalPriceInCents() {
            try {
                return getTotalPrice().movePointRight(2).intValueExact();
            } catch (ArithmeticException e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public boolean isValid() {
            ComboGroup.List comboGroups = getProductGroup().getComboGroups();
            if (comboGroups == null || comboGroups.size() <= 0) {
                return true;
            }
            Iterator<ComboGroup> it = comboGroups.iterator();
            while (it.hasNext()) {
                if (!isCompleted(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void removeOneProductEntry(ComboGroup comboGroup) {
            ArrayList<Cart2ProductEntry> arrayList = this.productEntries.get(comboGroup);
            if (arrayList == null || arrayList.size() == 0) {
                return;
            }
            arrayList.remove(arrayList.size() - 1);
            orderSelectedComboGroups();
            if (arrayList.size() == 0) {
                this.productEntries.remove(comboGroup);
            }
        }

        public void removeProductEntry(ComboGroup comboGroup, Cart2ProductEntry cart2ProductEntry) {
            Cart2ProductEntry next;
            ArrayList<Cart2ProductEntry> arrayList = this.productEntries.get(comboGroup);
            if (arrayList == null) {
                return;
            }
            Iterator<Cart2ProductEntry> it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Utils.Str.equals(next.getEntryIdentifier(), cart2ProductEntry.getEntryIdentifier()));
            if (next != null) {
                arrayList.remove(next);
                orderSelectedComboGroups();
                if (arrayList.size() == 0) {
                    this.productEntries.remove(comboGroup);
                }
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public JSONObject toJson() {
            return null;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<ComboGroup> it = this.productEntries.keySet().iterator();
            while (it.hasNext()) {
                for (Cart2ProductEntry cart2ProductEntry : this.productEntries.get(it.next())) {
                    sb.append(cart2ProductEntry.getProductGroup().getProductInfo().getName());
                    sb.append("\n");
                    String string = cart2ProductEntry.toString();
                    if (Utils.Str.lenght(string) > 0) {
                        sb.append("\t");
                        sb.append(string);
                        sb.append("\n");
                    }
                }
            }
            return sb.toString();
        }

        public Cart2ComboEntry(Cart2ComboEntry cart2ComboEntry) {
            this(cart2ComboEntry.entryIdentifier, cart2ComboEntry.cart, cart2ComboEntry.productGroup, cart2ComboEntry.quantity, cart2ComboEntry.productEntries, cart2ComboEntry.notes, cart2ComboEntry.paymentType);
        }
    }

    public static class Cart2ProductEntry extends Cart2Entry {
        private HashMap<String, Object> additionalSettings;
        private List<Cart2Entry> linkedEntries;
        private Product productVariant;
        private ModifierCartEntry.List selectedModifiers;

        public Cart2ProductEntry(String str, Cart2 cart2, ProductGroup productGroup, Product product, int i, ModifierCartEntry.List list, String str2, String str3) {
            super(str, cart2, productGroup, i, str2, str3);
            this.productVariant = product;
            this.selectedModifiers = new ModifierCartEntry.List();
            this.selectedModifiers = ModifierCartEntry.List.copy(list);
            VenueNextLog.d(this, "Selected Modifiers = " + this.selectedModifiers + " :from: " + list);
        }

        private BigDecimal addModifiersPrice(BigDecimal bigDecimal, ModifierCartEntry.List list) {
            double dDoubleValue;
            int i;
            HashMap map = new HashMap();
            if (list != null && !list.isEmpty()) {
                for (ModifierCartEntry modifierCartEntry : list) {
                    ModifierCartEntry.List list2 = modifierCartEntry.subModifiers;
                    if (list2 != null && !list2.isEmpty()) {
                        bigDecimal = addModifiersPrice(bigDecimal, list2);
                    }
                    ProductGroup productGroup = modifierCartEntry.getProductGroup();
                    Product product = productGroup.getProductVariants().get(0);
                    int count = modifierCartEntry.getCount();
                    String categoryUuid = productGroup.getModifierGroup().getCategoryUuid();
                    int iIntValue = map.containsKey(categoryUuid) ? ((Integer) map.get(categoryUuid)).intValue() : 0;
                    int secondaryPriceThresholdCount = productGroup.getModifierGroup().getSecondaryPriceThresholdCount();
                    if (secondaryPriceThresholdCount <= 0) {
                        bigDecimal = bigDecimal.add(BigDecimal.valueOf(product.getPrice().doubleValue() * ((double) count)));
                    } else {
                        int i2 = secondaryPriceThresholdCount - iIntValue;
                        if (i2 > 0) {
                            if (i2 >= count) {
                                i2 = count;
                            }
                            i = count - i2;
                            double dDoubleValue2 = product.getPrice().doubleValue();
                            if (i2 <= 0) {
                                i2 = 1;
                            }
                            dDoubleValue = dDoubleValue2 * ((double) i2);
                            modifierCartEntry.setVisiblePrice(product.getPrice());
                        } else {
                            dDoubleValue = 0.0d;
                            i = count;
                        }
                        if (i > 0) {
                            dDoubleValue += product.getPriceAfterThreshold().doubleValue() * ((double) i);
                            modifierCartEntry.setVisiblePrice(product.getPriceAfterThreshold());
                        }
                        bigDecimal = bigDecimal.add(BigDecimal.valueOf(dDoubleValue));
                        map.put(productGroup.getModifierGroup().getCategoryUuid(), Integer.valueOf(count + iIntValue));
                    }
                }
            }
            return bigDecimal;
        }

        private Set<ProductGroup> getAllSelectedModifiers() {
            return new HashSet();
        }

        private JSONArray getLinkedEntriesData() {
            List<Cart2Entry> list = this.linkedEntries;
            if (list == null || list.isEmpty()) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.quantity; i++) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<Cart2Entry> it = this.linkedEntries.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next().getOrderJsonData());
                }
                jSONArray.put(jSONArray2);
            }
            return jSONArray;
        }

        private JSONObject getMenuItemJsonData() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("menu_item_uuid", this.productVariant.getMenuItemUuid());
                jSONObject.put("quantity", this.quantity);
                jSONObject.put("modifiers", getModifiersData(this.quantity, this.selectedModifiers));
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return new JSONObject();
            }
        }

        private JSONArray getModifiersData(int i, List<ModifierCartEntry> list) {
            String categoryUuid;
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < i; i2++) {
                JSONArray jSONArray2 = new JSONArray();
                if (list != null && list.size() > 0) {
                    for (ModifierCartEntry modifierCartEntry : list) {
                        ProductGroup productGroup = modifierCartEntry.getProductGroup();
                        String str = null;
                        if (productGroup != null) {
                            String menuItemUuid = productGroup.getMenuItemUuid();
                            categoryUuid = productGroup.getModifierGroup() != null ? productGroup.getModifierGroup().getCategoryUuid() : null;
                            str = menuItemUuid;
                        } else {
                            categoryUuid = null;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("menu_item_uuid", str);
                            jSONObject.put("category_uuid", categoryUuid);
                            jSONObject.put("quantity", modifierCartEntry.getCount());
                            ModifierCartEntry.List subModifiers = modifierCartEntry.getSubModifiers();
                            if (subModifiers != null && subModifiers.size() > 0) {
                                jSONObject.put("modifiers", getModifiersData(1, subModifiers));
                            }
                            jSONArray2.put(jSONObject);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
                jSONArray.put(jSONArray2);
            }
            return jSONArray;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BigDecimal getModifiersPrice() {
            return addModifiersPrice(new BigDecimal(0), this.selectedModifiers);
        }

        private String getModifiersUuids() {
            StringBuilder sb = new StringBuilder();
            Iterator<ProductGroup> it = getAllSelectedModifiers().iterator();
            while (it.hasNext()) {
                sb.append(it.next().getMenuItemUuid());
            }
            return sb.toString();
        }

        private int getSelectedModifiersCount(ModifierGroup modifierGroup) {
            ModifierCategory modifierCategory = modifierGroup.getModifierCategory();
            ModifierCartEntry.List selectedModifiers = getSelectedModifiers();
            int count = 0;
            if (selectedModifiers != null && !selectedModifiers.isEmpty()) {
                for (ModifierCartEntry modifierCartEntry : selectedModifiers) {
                    if (Utils.Str.equals(modifierCartEntry.getProductGroup().getModifierGroup().getModifierCategory() != null ? modifierCartEntry.getProductGroup().getModifierGroup().getModifierCategory().getCategoryUuid() : null, modifierCategory != null ? modifierCategory.getCategoryUuid() : null)) {
                        count += modifierCartEntry.getCount();
                    }
                }
            }
            return count;
        }

        private boolean isCompleted(ModifierGroup modifierGroup) {
            int maxCount = modifierGroup.getMaxCount();
            int minCount = modifierGroup.getMinCount();
            int selectedModifiersCount = getSelectedModifiersCount(modifierGroup);
            return selectedModifiersCount >= minCount && selectedModifiersCount <= maxCount;
        }

        private void putAdditionalSettings(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            HashMap<String, Object> map = this.additionalSettings;
            if (map == null || map.isEmpty()) {
                return;
            }
            for (Map.Entry<String, Object> entry : this.additionalSettings.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (Utils.Str.isNotEmpty(key) && value != null && ((value instanceof String) || (value instanceof Boolean) || (value instanceof Integer) || (value instanceof JSONObject))) {
                    try {
                        jSONObject.put(key, value);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public static Cart2ProductEntry restoreFromJson(Cart2 cart2, JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            ProductGroup productGroupRestoreFromJson = ProductGroup.restoreFromJson(jSONObject.optJSONObject("productGroup"));
            return new Cart2ProductEntry(Utils.JSON.optString(jSONObject, "entryIdentifier", null), cart2, productGroupRestoreFromJson, Product.restoreFromJson(jSONObject.optJSONObject("productVariant")), jSONObject.optInt("quantity", 0), ModifierCartEntry.List.restoreFromJson(jSONObject.optJSONObject("selectedModifiers")), Utils.JSON.optString(jSONObject, "notes", null), Utils.JSON.optString(jSONObject, "paymentType", null));
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public int getAlcoholCount() {
            if (this.productVariant.getProductInfo().isAlcohol()) {
                return this.quantity;
            }
            return 0;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getDescription() {
            return this.productGroup.getProductInfo().getCombinedDescription();
        }

        public List<Cart2Entry> getLinkedEntries() {
            return this.linkedEntries;
        }

        public List<JSONObject> getLinkedEntriesJsonData() {
            List<Cart2Entry> list = this.linkedEntries;
            if (list == null || list.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Cart2Entry> it = this.linkedEntries.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getOrderJsonData());
            }
            return arrayList;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getName() {
            String str;
            if (Utils.Str.lenght(this.productVariant.getName()) > 0) {
                str = " / " + this.productVariant.getName();
            } else {
                str = Utils.Str.EMPTY_STRING;
            }
            return String.format("%s%s", this.productGroup.getProductInfo().getName(), str);
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public JSONObject getOrderJsonData() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("menu_item_uuid", this.productVariant.getMenuItemUuid());
                jSONObject.put("quantity", this.quantity);
                jSONObject.put("notes", !Utils.Str.isEmpty(this.notes) ? this.notes : JSONObject.NULL);
                jSONObject.put("payment_type", !Utils.Str.isEmpty(this.paymentType) ? this.paymentType : JSONObject.NULL);
                jSONObject.put("modifiers", getModifiersData(this.quantity, this.selectedModifiers));
                JSONArray linkedEntriesData = getLinkedEntriesData();
                if (linkedEntriesData != null) {
                    jSONObject.put("linked_items", linkedEntriesData);
                }
                putAdditionalSettings(jSONObject);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getProductGroupIdentifier() {
            return this.productVariant.getMenuItemUuid() + getModifiersUuids();
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String getProductMenuItemUuid() {
            return this.productVariant.getMenuItemUuid();
        }

        public ModifierCartEntry.List getSelectedModifiers() {
            return this.selectedModifiers;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public BigDecimal getSinglePrice() {
            return this.productVariant.getPrice().add(getModifiersPrice());
        }

        public BigDecimal getSinglePriceAfterThreshold() {
            return this.productVariant.getPriceAfterThreshold().add(getModifiersPrice());
        }

        public int getSinglePriceAfterThresholdInCents() {
            try {
                return getSinglePriceAfterThreshold().movePointRight(2).intValueExact();
            } catch (ArithmeticException e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public int getSinglePriceInCents() {
            try {
                return getSinglePrice().movePointRight(2).intValueExact();
            } catch (ArithmeticException e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public BigDecimal getTotalPrice() {
            return new BigDecimal(this.quantity).multiply(getSinglePrice());
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public int getTotalPriceInCents() {
            try {
                return getTotalPrice().movePointRight(2).intValueExact();
            } catch (ArithmeticException e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public boolean isValid() {
            Iterator<ModifierGroup> it = getProductGroup().getProductInfo().getModifierGroups().iterator();
            while (it.hasNext()) {
                if (!isCompleted(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public Cart2Entry removeLinkedEntry(String str) {
            Cart2Entry next;
            List<Cart2Entry> list = this.linkedEntries;
            if (list != null && list.size() > 0) {
                Iterator<Cart2Entry> it = this.linkedEntries.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Utils.Str.equals(next.getEntryIdentifier(), str));
            } else {
                next = null;
                break;
            }
            if (next != null) {
                this.linkedEntries.remove(next);
            }
            return next;
        }

        public void setSelectedModifiers(ModifierCartEntry.List list) {
            this.selectedModifiers = list;
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public JSONObject toJson() {
            JSONObject json = super.toJson();
            if (json == null) {
                json = new JSONObject();
            }
            try {
                Product product = this.productVariant;
                json.put("productVariant", product != null ? product.toJson() : JSONObject.NULL);
                ModifierCartEntry.List list = this.selectedModifiers;
                json.put("selectedModifiers", list != null ? list.toJson() : JSONObject.NULL);
                return json;
            } catch (JSONException e) {
                e.printStackTrace();
                return json;
            }
        }

        @Override // com.venuenext.vnfmdata.data.cart.Cart2Entry
        public String toString() {
            int iMax;
            StringBuilder sb = new StringBuilder(Utils.Str.EMPTY_STRING);
            HashMap map = new HashMap();
            ModifierCartEntry.List list = this.selectedModifiers;
            if (list != null) {
                for (ModifierCartEntry modifierCartEntry : list) {
                    ProductGroup productGroup = modifierCartEntry.getProductGroup();
                    Product product = productGroup.getProductVariants().get(0);
                    String categoryUuid = (productGroup.getModifierGroup() == null || productGroup.getModifierGroup().getModifierCategory() == null) ? null : productGroup.getModifierGroup().getModifierCategory().getCategoryUuid();
                    int iIntValue = map.containsKey(categoryUuid) ? ((Integer) map.get(categoryUuid)).intValue() : 0;
                    int secondaryPriceThresholdCount = productGroup.getModifierGroup().getSecondaryPriceThresholdCount();
                    BigDecimal price = product.getPrice();
                    BigDecimal bigDecimal = BigDecimal.ZERO;
                    String price2 = price.compareTo(bigDecimal) > 0 ? Utils.Str.formatPrice(product.getPrice()) : Cart2Entry.FREE_PRICE_TEXT;
                    String price3 = product.getPriceAfterThreshold().compareTo(bigDecimal) > 0 ? Utils.Str.formatPrice(product.getPriceAfterThreshold()) : Cart2Entry.FREE_PRICE_TEXT;
                    int i = modifierCartEntry.count + iIntValue;
                    int i2 = -1;
                    if (secondaryPriceThresholdCount <= 0) {
                        i2 = modifierCartEntry.count;
                        iMax = -1;
                    } else if (iIntValue >= secondaryPriceThresholdCount) {
                        iMax = modifierCartEntry.count;
                    } else {
                        i2 = i <= secondaryPriceThresholdCount ? modifierCartEntry.count : secondaryPriceThresholdCount - iIntValue;
                        iMax = Math.max(modifierCartEntry.count - i2, 0);
                    }
                    map.put(categoryUuid, Integer.valueOf(i));
                    if (i2 > 0) {
                        String str = i2 > 1 ? String.format("%d x ", Integer.valueOf(i2)) : Utils.Str.EMPTY_STRING;
                        String str2 = Cart2Entry.FREE_PRICE_TEXT.equals(price2) ? Utils.Str.EMPTY_STRING : String.format(" - %s each", price2);
                        sb.append(str);
                        sb.append(modifierCartEntry.getProductGroup().getProductInfo().getName());
                        sb.append(str2);
                        sb.append("\n");
                    }
                    if (iMax > 0) {
                        String str3 = iMax > 1 ? String.format("%d x ", Integer.valueOf(iMax)) : Utils.Str.EMPTY_STRING;
                        String str4 = Cart2Entry.FREE_PRICE_TEXT.equals(price3) ? Utils.Str.EMPTY_STRING : String.format(" - %s each", price3);
                        sb.append(str3);
                        sb.append(modifierCartEntry.getProductGroup().getProductInfo().getName());
                        sb.append(str4);
                        sb.append("\n");
                    }
                }
            }
            return sb.toString();
        }

        public Cart2ProductEntry(String str, Cart2 cart2, ProductGroup productGroup, Product product, int i, ModifierCartEntry.List list, String str2, String str3, List<Cart2Entry> list2) {
            this(str, cart2, productGroup, product, i, list, str2, str3, list2, null);
        }

        public Cart2ProductEntry(String str, Cart2 cart2, ProductGroup productGroup, Product product, int i, ModifierCartEntry.List list, String str2, String str3, List<Cart2Entry> list2, HashMap map) {
            this(str, cart2, productGroup, product, i, list, str2, str3);
            this.linkedEntries = list2;
            this.additionalSettings = map;
        }

        public Cart2ProductEntry(Cart2ProductEntry cart2ProductEntry) {
            this(cart2ProductEntry.entryIdentifier, cart2ProductEntry.cart, cart2ProductEntry.productGroup, cart2ProductEntry.productVariant, cart2ProductEntry.quantity, cart2ProductEntry.selectedModifiers, cart2ProductEntry.notes, cart2ProductEntry.paymentType);
        }
    }

    public static class ModifierCartEntry implements Serializable {
        private int count;
        private ModifierCartEntry parent;
        private ProductGroup productGroup;
        private List subModifiers;
        private BigDecimal visiblePrice;

        public static class List extends ArrayList<ModifierCartEntry> implements Serializable {
            public static List copy(List list) {
                if (list == null) {
                    return null;
                }
                List list2 = new List();
                if (!list.isEmpty()) {
                    Iterator<ModifierCartEntry> it = list.iterator();
                    while (it.hasNext()) {
                        list2.add(new ModifierCartEntry(it.next()));
                    }
                }
                return list2;
            }

            public static List restoreFromJson(JSONObject jSONObject) {
                String strOptString;
                if (jSONObject == null || (strOptString = Utils.JSON.optString(jSONObject, Analytics.DataStore.COLUMN, null)) == null) {
                    return null;
                }
                return (List) Utils.Crypto.toObject(strOptString);
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.Collection, java.util.List
            public boolean equals(Object obj) {
                if (!(obj instanceof List)) {
                    return false;
                }
                List list = (List) obj;
                if (list.size() != size()) {
                    return false;
                }
                Iterator<ModifierCartEntry> it = iterator();
                while (it.hasNext()) {
                    if (!list.contains(it.next())) {
                        return false;
                    }
                }
                return true;
            }

            public JSONObject toJson() {
                String base64String = Utils.Crypto.toBase64String(this);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(Analytics.DataStore.COLUMN, base64String);
                    return jSONObject;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return jSONObject;
                }
            }
        }

        public ModifierCartEntry(ProductGroup productGroup, List list, ModifierCartEntry modifierCartEntry, int i) {
            this.productGroup = productGroup;
            this.subModifiers = list;
            this.parent = modifierCartEntry;
            this.count = i;
        }

        public void addModifier(ModifierCartEntry modifierCartEntry) {
            if (this.subModifiers == null) {
                this.subModifiers = new List();
            }
            this.subModifiers.add(modifierCartEntry);
        }

        public void decreaseCount() {
            int i = this.count;
            if (i > 0) {
                this.count = i - 1;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ModifierCartEntry)) {
                return false;
            }
            ModifierCartEntry modifierCartEntry = (ModifierCartEntry) obj;
            if (this.count != modifierCartEntry.count || !this.productGroup.equals(modifierCartEntry.productGroup)) {
                return false;
            }
            List list = this.subModifiers;
            if (list != null) {
                return list.equals(modifierCartEntry.subModifiers);
            }
            List list2 = modifierCartEntry.subModifiers;
            return list2 == null || list2.isEmpty();
        }

        public int getCount() {
            return this.count;
        }

        public ModifierCartEntry getParent() {
            return this.parent;
        }

        public ProductGroup getProductGroup() {
            return this.productGroup;
        }

        public List getSubModifiers() {
            return this.subModifiers;
        }

        public String getVisiblePriceText() {
            int type = this.productGroup.getType();
            if (type != 0 && type != 1) {
                return type != 2 ? Utils.Str.EMPTY_STRING : Utils.Str.formatPrice(this.productGroup.getProductInfo().getDefaultPrice());
            }
            Product product = this.productGroup.getProductVariants().size() == 1 ? this.productGroup.getProductVariants().get(0) : null;
            boolean z = product != null && product.isFree();
            BigDecimal bigDecimal = this.visiblePrice;
            if (bigDecimal == null) {
                return Utils.Str.formatPrice(this.productGroup.getProductInfo().getDefaultPrice());
            }
            if (bigDecimal.compareTo(BigDecimal.ZERO) > 0) {
                return Utils.Str.formatPrice(this.visiblePrice);
            }
            return z ? Cart2Entry.FREE_PRICE_TEXT : Utils.Str.EMPTY_STRING;
        }

        public int hashCode() {
            int iHashCode = this.productGroup.hashCode() * 31;
            List list = this.subModifiers;
            return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.count;
        }

        public void increaseCount() {
            this.count++;
        }

        public void setCount(int i) {
            this.count = i;
        }

        public void setParent(ModifierCartEntry modifierCartEntry) {
            this.parent = modifierCartEntry;
        }

        public void setProductGroup(ProductGroup productGroup) {
            this.productGroup = productGroup;
        }

        public void setSubModifiers(List list) {
            this.subModifiers = list;
        }

        public void setVisiblePrice(BigDecimal bigDecimal) {
            this.visiblePrice = bigDecimal;
        }

        public ModifierCartEntry(ProductGroup productGroup, List list, ModifierCartEntry modifierCartEntry) {
            this(productGroup, list, modifierCartEntry, 1);
        }

        public ModifierCartEntry(ModifierCartEntry modifierCartEntry) {
            this(modifierCartEntry.productGroup, List.copy(modifierCartEntry.subModifiers), modifierCartEntry.parent, modifierCartEntry.count);
        }
    }

    protected Cart2Entry() {
    }
}
