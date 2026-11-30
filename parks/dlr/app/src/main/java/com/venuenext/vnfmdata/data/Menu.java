package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnlocationservice.Analytics;
import com.venuenext.vnlocationservice.stadium.Crowdedness;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Menu extends BaseEntity implements Serializable {
    public static final String DEFAULT_CATEGORY_UUID = UUID.randomUUID().toString();
    protected String businessHoursDisplayString;
    protected int crowdedness;
    protected String disabledMessage;
    protected String displayDescription;
    protected String displayName;
    protected String endTime;
    protected Stand.ConfigImageSpec listBlockImageSpec;
    protected boolean m_AlcoholEnabled;
    protected int m_AlcoholLimit;
    protected boolean m_DeliveryWaitWarn;
    protected boolean m_ExpressWaitWarn;
    protected float m_MaxTotalPrice;
    protected String m_MicroMenuId;
    protected boolean m_OrdersEnabled;
    protected ProductGroup.List m_Products;
    protected int m_ServiceType;
    protected String m_StandMenuUuid;
    protected int m_WaitTime;
    protected BigDecimal maxOrderAmountInDollars;
    protected ProductCategory.List menuCategories;
    protected boolean orderAHead;
    protected Date orderEndDate;
    protected boolean orderNow;
    protected Date orderStartDate;
    protected PackagingRequirementsList packagingRequirements;
    protected ArrayList<String> placeOrderDetails;
    protected String serviceTypeDisplayName;
    protected String serviceTypeName;
    protected boolean showWaitWarn;
    protected SpecialEventHours.List specialEventsHours;
    protected String startTime;
    protected float taxRate;
    protected Stand.ConfigImageSpec toutImageSpec;
    protected int usageType;
    protected boolean usesQRCode;
    protected String waitWarnMessage;

    public static class List extends ArrayList<Menu> implements Serializable {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public Menu getMenu(int i) {
            for (Menu menu : this) {
                if (menu.getServiceType() == i) {
                    return menu;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                Menu menuFromJSON = Menu.fromJSON(jSONArray.optJSONObject(i));
                if (menuFromJSON != null) {
                    add(menuFromJSON);
                }
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }

        public static List fromJSON(JSONObject jSONObject) {
            if (jSONObject != null) {
                return fromJSON(jSONObject.optJSONArray("stand_menus"));
            }
            return null;
        }

        public Menu getMenu(String str) {
            for (Menu menu : this) {
                if (menu.getStandMenuUuid().equals(str)) {
                    return menu;
                }
            }
            return null;
        }
    }

    public static class PackagingRequirementsList extends ArrayList<String> implements Serializable {
        public PackagingRequirementsList() {
        }

        public static PackagingRequirementsList fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new PackagingRequirementsList(jSONArray);
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArray.getString(i);
                    if (string != null) {
                        add(string);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        protected PackagingRequirementsList(JSONArray jSONArray) {
            load(jSONArray);
        }
    }

    protected Menu() {
        super(null);
    }

    private void fillCombosData() {
        ComboGroup.List comboGroups;
        ProductGroup.List list = this.m_Products;
        if (list == null) {
            return;
        }
        for (ProductGroup productGroup : list) {
            if (productGroup.getType() == 2 && (comboGroups = productGroup.getComboGroups()) != null) {
                comboGroups.fillCombosData(this.m_Products);
            }
        }
    }

    private void fillProductModifiers(ProductGroup productGroup, ModifierCategory.List list) {
        for (ModifierGroup modifierGroup : productGroup.getProductInfo().getModifierGroups()) {
            ModifierCategory modifierCategory = getModifierCategory(list, modifierGroup.getCategoryUuid());
            if (modifierCategory != null) {
                modifierGroup.setModifierCategory(modifierCategory);
                modifierGroup.setParentModifierItem(productGroup);
                for (ProductGroup productGroup2 : modifierCategory.getProductGroups()) {
                    productGroup2.setModifierGroup(modifierGroup);
                    fillProductModifiers(productGroup2, list);
                }
            }
        }
    }

    protected static Menu fromJSON(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new Menu(jSONObject);
        }
        return null;
    }

    private ModifierCategory getModifierCategory(ModifierCategory.List list, String str) {
        for (ModifierCategory modifierCategory : list) {
            if (str.equals(modifierCategory.getCategoryUuid())) {
                return modifierCategory;
            }
        }
        return null;
    }

    public static Menu restoreFromJson(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = Utils.JSON.optString(jSONObject, Analytics.DataStore.COLUMN, null)) == null) {
            return null;
        }
        return (Menu) Utils.Crypto.toObject(strOptString);
    }

    public void applyCategoriesMapping(ProductCategory.List list, ModifierCategory.List list2) {
        ProductGroup.List list3;
        ComboGroup.List comboGroups;
        if (list == null || (list3 = this.m_Products) == null) {
            return;
        }
        for (ProductGroup productGroup : list3) {
            productGroup.applyCategoriesMapping(list);
            for (ProductCategory productCategory : productGroup.getProductCategories().keySet()) {
                if (!this.menuCategories.contains(productCategory)) {
                    this.menuCategories.add(productCategory);
                }
                productCategory.addProductGroup(productGroup);
            }
        }
        Collections.sort(this.menuCategories);
        if (list2 == null) {
            return;
        }
        for (ProductGroup productGroup2 : this.m_Products) {
            productGroup2.applyModifiersCategoriesMapping(list2);
            Map<ModifierCategory, Integer> modifiersCategories = productGroup2.getModifiersCategories();
            for (ModifierCategory modifierCategory : modifiersCategories.keySet()) {
                modifierCategory.addProductGroup(productGroup2, modifiersCategories.get(modifierCategory).intValue());
            }
        }
        Iterator<ModifierCategory> it = list2.iterator();
        while (it.hasNext()) {
            it.next().sortItem();
        }
        Iterator<ProductCategory> it2 = this.menuCategories.iterator();
        while (it2.hasNext()) {
            for (ProductGroup productGroup3 : it2.next().getProductGroups()) {
                fillProductModifiers(productGroup3, list2);
                if (productGroup3.getType() == 2 && (comboGroups = productGroup3.getComboGroups()) != null) {
                    Iterator<ComboGroup> it3 = comboGroups.iterator();
                    while (it3.hasNext()) {
                        Iterator<ProductGroup> it4 = it3.next().getItems().iterator();
                        while (it4.hasNext()) {
                            fillProductModifiers(it4.next(), list2);
                        }
                    }
                }
            }
        }
    }

    public int getAlcoholLimit() {
        return this.m_AlcoholLimit;
    }

    public String getBusinessHoursDisplayString() {
        return this.businessHoursDisplayString;
    }

    public int getCrowdedness() {
        return this.crowdedness;
    }

    public String getDisabledMessage() {
        return this.disabledMessage;
    }

    public String getDisplayDescription() {
        return this.displayDescription;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public Stand.ConfigImageSpec getListBlockImageSpec() {
        return this.listBlockImageSpec;
    }

    public ProductCategory.List getMajorCategories() {
        if (this.menuCategories == null) {
            return null;
        }
        ProductCategory.List list = new ProductCategory.List();
        for (ProductCategory productCategory : this.menuCategories) {
            if (productCategory.isMajor()) {
                list.add(productCategory);
            }
        }
        return list;
    }

    public int getMaxOrderAmount() {
        try {
            return getMaxOrderAmountInDollars().intValueExact();
        } catch (ArithmeticException e) {
            e.printStackTrace();
            return Math.round(getMaxTotalPrice());
        }
    }

    public int getMaxOrderAmountInCents() {
        try {
            return getMaxOrderAmountInDollars().intValueExact() * 100;
        } catch (ArithmeticException e) {
            e.printStackTrace();
            return Math.round(getMaxTotalPrice() * 100.0f);
        }
    }

    public BigDecimal getMaxOrderAmountInDollars() {
        return this.maxOrderAmountInDollars;
    }

    public float getMaxTotalPrice() {
        return this.m_MaxTotalPrice;
    }

    public ProductCategory.List getMenuCategories() {
        ProductCategory.List list = new ProductCategory.List();
        ProductCategory.List list2 = this.menuCategories;
        for (ProductCategory productCategory : list2) {
            if (productCategory.getCategoryName().contentEquals(ProductCategory.NAME_UNCATEGORIZED)) {
                list.add(productCategory);
            }
        }
        if (list.isEmpty()) {
            return list2;
        }
        list2.removeAll(list);
        return list2;
    }

    public String getMicroMenuId() {
        return this.m_MicroMenuId;
    }

    public ProductCategory.List getMinorCategories() {
        if (this.menuCategories == null) {
            return null;
        }
        ProductCategory.List list = new ProductCategory.List();
        for (ProductCategory productCategory : this.menuCategories) {
            if (!productCategory.isMajor()) {
                list.add(productCategory);
            }
        }
        return list;
    }

    public Date getOrderEndDate() {
        return this.orderEndDate;
    }

    public Date getOrderStartDate() {
        return this.orderStartDate;
    }

    public PackagingRequirementsList getPackagingRequirements() {
        return this.packagingRequirements;
    }

    public ArrayList<String> getPlaceOrderDetails() {
        return this.placeOrderDetails;
    }

    public Product getProduct(String str) {
        if (str == null) {
            return null;
        }
        Iterator<ProductGroup> it = this.m_Products.iterator();
        while (it.hasNext()) {
            for (Product product : it.next().getProductVariants()) {
                String menuItemUuid = product.getMenuItemUuid();
                if (menuItemUuid != null && menuItemUuid.equals(str)) {
                    return product;
                }
            }
        }
        return null;
    }

    public ProductGroup.List getProductGroups() {
        return this.m_Products;
    }

    public Product getServiceFeeProduct() {
        ProductGroup.List list = this.m_Products;
        if (list == null) {
            return null;
        }
        for (ProductGroup productGroup : list) {
            if (productGroup.getProductInfo().isServiceFee() && productGroup.getProductVariants().size() > 0) {
                return productGroup.getProductVariants().get(0);
            }
        }
        return null;
    }

    public int getServiceType() {
        return this.m_ServiceType;
    }

    public String getServiceTypeDisplayName() {
        return this.serviceTypeDisplayName;
    }

    public String getServiceTypeName() {
        return this.serviceTypeName;
    }

    public SpecialEventHours.List getSpecialEventsHours() {
        return this.specialEventsHours;
    }

    public String getStandMenuUuid() {
        return this.m_StandMenuUuid;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public float getTaxRate() {
        return this.taxRate;
    }

    public String getTimeWindow() {
        String timeWindowStart = getTimeWindowStart();
        String timeWindowEnd = getTimeWindowEnd();
        return (timeWindowStart == null || timeWindowEnd == null) ? Utils.Str.EMPTY_STRING : String.format("%s - %s", timeWindowStart, timeWindowEnd);
    }

    public String getTimeWindowEnd() {
        String endTime = getEndTime();
        if (endTime == null) {
            return endTime;
        }
        String[] strArrSplit = endTime.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        int i2 = Integer.parseInt(strArrSplit[1]);
        String str = i >= 12 ? "PM" : "AM";
        if (i == 0) {
            i = 12;
        }
        if (i != 12) {
            i %= 12;
        }
        return i + ":" + String.format("%02d", Integer.valueOf(i2)) + Constants.SINGLE_SPACE + str;
    }

    public String getTimeWindowStart() {
        String startTime = getStartTime();
        if (startTime == null) {
            return startTime;
        }
        String[] strArrSplit = startTime.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        int i2 = Integer.parseInt(strArrSplit[1]);
        String str = i >= 12 ? "PM" : "AM";
        if (i == 0) {
            i = 12;
        }
        if (i != 12) {
            i %= 12;
        }
        return i + ":" + String.format("%02d", Integer.valueOf(i2)) + Constants.SINGLE_SPACE + str;
    }

    public Stand.ConfigImageSpec getToutImageSpec() {
        return this.toutImageSpec;
    }

    public int getUsageType() {
        return this.usageType;
    }

    public int getWaitTime() {
        return this.m_WaitTime;
    }

    public String getWaitWarnMessage() {
        return this.waitWarnMessage;
    }

    public boolean isAlcoholEnabled() {
        return this.m_AlcoholEnabled;
    }

    public boolean isDeliveryWaitWarn() {
        return this.m_DeliveryWaitWarn;
    }

    public boolean isExpressWaitWarn() {
        return this.m_ExpressWaitWarn;
    }

    public boolean isOrderAHead() {
        return this.orderAHead;
    }

    public boolean isOrderNow() {
        return this.orderNow;
    }

    public boolean isOrdersEnabled() {
        return this.m_OrdersEnabled;
    }

    public boolean isShowWaitWarn() {
        return this.showWaitWarn;
    }

    public boolean isUsesQRCode() {
        return this.usesQRCode;
    }

    protected void load(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        this.serviceTypeName = Utils.JSON.optString(jSONObject, "service_type", null);
        this.serviceTypeDisplayName = Utils.JSON.optString(jSONObject, "service_type_display_name", null);
        this.m_ServiceType = Stand.Type.fromString(this.serviceTypeName);
        this.usageType = Stand.UsageType.fromString(Utils.JSON.optString(jSONObject, "usage_type", null));
        this.usesQRCode = Utils.JSON.optBoolean(jSONObject, "uses_qr_code", false);
        boolean z = true;
        if (this.usageType == 0) {
            if (jSONObject.has("uses_qr_code")) {
                this.usageType = this.usesQRCode ? 1 : 2;
            } else {
                this.usageType = 0;
            }
        }
        this.displayName = Utils.JSON.optString(jSONObject, "display_name", null);
        this.displayDescription = Utils.JSON.optString(jSONObject, "display_description", null);
        this.taxRate = Utils.JSON.optFloat(jSONObject, "tax_rate", 0.0f);
        try {
            this.packagingRequirements = PackagingRequirementsList.fromJSON(jSONObject.getJSONArray("packaging_requirements"));
        } catch (JSONException e) {
            VenueNextLog.e("Menu.TAGS", "load: e.printStackTrace: ", (Exception) e);
        }
        this.m_MicroMenuId = Utils.JSON.optString(jSONObject, "micros_menu_id", null);
        this.m_StandMenuUuid = Utils.JSON.optString(jSONObject, "stand_menu_uuid", null);
        if (!Utils.JSON.optBoolean(jSONObject, "orders_enabled", false) && !Utils.JSON.optBoolean(jSONObject, "is_available", false)) {
            z = false;
        }
        this.m_OrdersEnabled = z;
        this.m_AlcoholEnabled = Utils.JSON.optBoolean(jSONObject, "alcohol_enabled", false);
        this.m_AlcoholLimit = Utils.JSON.optInt(jSONObject, "alcohol_limit", 0);
        this.m_MaxTotalPrice = Utils.JSON.optInt(jSONObject, "max_order_amount_in_dollars", 0);
        this.m_WaitTime = Utils.JSON.optInt(jSONObject, "wait_time_in_minutes", 40);
        this.m_DeliveryWaitWarn = Utils.JSON.optBoolean(jSONObject, "show_delivery_wait_warning", false);
        this.m_ExpressWaitWarn = Utils.JSON.optBoolean(jSONObject, "show_express_pickup_wait_warning", false);
        this.orderNow = Utils.JSON.optBoolean(jSONObject, "order_now", false);
        this.orderAHead = Utils.JSON.optBoolean(jSONObject, "order_ahead", false);
        this.placeOrderDetails = Utils.JSON.optStringList(jSONObject, "place_order_details", null);
        this.showWaitWarn = Utils.JSON.optBoolean(jSONObject, "show_wait_warning", false);
        this.disabledMessage = Utils.JSON.optString(jSONObject, "disabled_message", null);
        this.waitWarnMessage = Utils.JSON.optString(jSONObject, "wait_warning_message", null);
        this.crowdedness = Crowdedness.fromString(Utils.JSON.optString(jSONObject, "crowdedness", null));
        this.startTime = Utils.JSON.optString(jSONObject, "start_time", null);
        this.endTime = Utils.JSON.optString(jSONObject, "end_time", null);
        this.orderStartDate = Utils.JSON.optIsoDate(jSONObject, "ordering_start_date", null);
        this.orderEndDate = Utils.JSON.optIsoDate(jSONObject, "ordering_end_date", null);
        this.maxOrderAmountInDollars = new BigDecimal(Utils.JSON.optInt(jSONObject, "max_order_amount_in_dollars", 0));
        this.businessHoursDisplayString = Utils.JSON.optString(jSONObject, "business_hours_display_string", null);
        this.specialEventsHours = jSONObject != null ? SpecialEventHours.List.fromJSON(jSONObject.optJSONArray("special_event_hours")) : null;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("tout");
        if (jSONObjectOptJSONObject2 != null) {
            this.toutImageSpec = new Stand.ConfigImageSpec(jSONObjectOptJSONObject2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("list_block");
        if (jSONObjectOptJSONObject3 != null) {
            this.listBlockImageSpec = new Stand.ConfigImageSpec(jSONObjectOptJSONObject3);
        }
        ProductGroup.List listFromJSON = ProductGroup.List.fromJSON(jSONObject.optJSONArray("items"));
        if (listFromJSON == null) {
            listFromJSON = ProductGroup.List.fromJSON(jSONObject.optJSONArray("menu_items"));
        }
        if (listFromJSON == null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("menu_items")) != null) {
            ProductGroup.List listFromJSON2 = ProductGroup.List.fromJSON(jSONObjectOptJSONObject.optJSONArray("preferred"));
            ProductGroup.List listFromJSON3 = ProductGroup.List.fromJSON(jSONObjectOptJSONObject.optJSONArray("no_preference"));
            ProductGroup.List list = new ProductGroup.List();
            if (listFromJSON2 != null) {
                list.addAll(listFromJSON2);
            }
            if (listFromJSON3 != null) {
                list.addAll(listFromJSON3);
            }
            listFromJSON = list;
        }
        setProductGroups(listFromJSON);
        this.menuCategories = new ProductCategory.List();
    }

    public void setOrderNow(boolean z) {
        this.orderNow = z;
    }

    public void setProductGroups(ProductGroup.List list) {
        this.m_Products = list;
        fillCombosData();
    }

    @Override // com.venuenext.vncoredata.BaseEntity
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

    protected Menu(JSONObject jSONObject) {
        super(jSONObject);
        load(jSONObject);
    }

    public ProductGroup.List getProductGroups(java.util.List<String> list) {
        if (list == null) {
            return null;
        }
        ProductGroup.List list2 = new ProductGroup.List();
        for (String str : list) {
            for (ProductGroup productGroup : this.m_Products) {
                Iterator<Product> it = productGroup.getProductVariants().iterator();
                while (it.hasNext()) {
                    String menuItemUuid = it.next().getMenuItemUuid();
                    if (menuItemUuid != null && menuItemUuid.equals(str)) {
                        list2.add(productGroup);
                        break;
                    }
                }
            }
        }
        return list2;
    }
}
