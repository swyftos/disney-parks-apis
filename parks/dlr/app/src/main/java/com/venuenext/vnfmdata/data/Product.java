package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.Analytics;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Product extends BaseEntity implements Serializable {
    protected int defaultQuantity;
    protected int inventoryState;
    protected String linkedMenuItemUuid;
    protected String menuItemUuid;
    protected String modifierCategory;
    protected String name;
    protected BigDecimal price;
    protected BigDecimal priceAfterThreshold;
    protected int priceAfterThresholdInCents;
    protected int priceInCents;
    protected ProductInfo productInfo;
    protected String productSKU;

    public static class InvetoryState {
        public static final int Available = 1;
        public static final int Unavailable = 2;
        public static final int Unknown = 0;

        public static int fromString(String str) {
            if (str == null) {
                return 0;
            }
            if (str.compareToIgnoreCase("available") == 0) {
                return 1;
            }
            return str.compareToIgnoreCase("unavailable") == 0 ? 2 : 0;
        }

        public static String toString(int i) {
            if (i == 1) {
                return "available";
            }
            if (i != 2) {
                return null;
            }
            return "unavailable";
        }
    }

    public static class List extends ArrayList<Product> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        protected static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public Product getProduct(String str) {
            if (str == null) {
                return null;
            }
            for (Product product : this) {
                if (product.getMenuItemUuid() != null && product.getMenuItemUuid().equals(str)) {
                    return product;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                Product productFromJSON = Product.fromJSON(jSONArray.optJSONObject(i));
                if (productFromJSON != null) {
                    add(productFromJSON);
                }
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }
    }

    public static class Type {
        public static final int Food = 1;
        public static final int Merchandise = 2;
        public static final int Unknown = 0;

        public static int fromString(String str) {
            if (str == null) {
                return 0;
            }
            if (str.compareToIgnoreCase("Food") == 0) {
                return 1;
            }
            return str.compareToIgnoreCase("Merchandise") == 0 ? 2 : 0;
        }

        public static String toString(int i) {
            if (i == 0) {
                return "Unknown";
            }
            if (i == 1) {
                return "Food";
            }
            if (i != 2) {
                return null;
            }
            return "Merchandise";
        }
    }

    protected Product() {
        super(null);
    }

    protected static Product fromJSON(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new Product(jSONObject);
        }
        return null;
    }

    public static Product restoreFromJson(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = Utils.JSON.optString(jSONObject, Analytics.DataStore.COLUMN, null)) == null) {
            return null;
        }
        return (Product) Utils.Crypto.toObject(strOptString);
    }

    public int getDefaultQuantity() {
        return this.defaultQuantity;
    }

    public int getInventoryState() {
        return this.inventoryState;
    }

    public String getLinkedMenuItemUuid() {
        return this.linkedMenuItemUuid;
    }

    public String getMenuItemUuid() {
        return this.menuItemUuid;
    }

    public String getModifierCategory() {
        return this.modifierCategory;
    }

    public String getName() {
        return this.name;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public BigDecimal getPriceAfterThreshold() {
        return this.priceAfterThreshold;
    }

    public int getPriceAfterThresholdInCents() {
        return this.priceAfterThresholdInCents;
    }

    public int getPriceInCents() {
        return this.priceInCents;
    }

    public String getPriceLabel() {
        if (isFree()) {
            return "Free";
        }
        BigDecimal defaultPrice = getProductInfo().getDefaultPrice();
        BigDecimal bigDecimal = BigDecimal.ZERO;
        BigDecimal defaultPrice2 = defaultPrice.compareTo(bigDecimal) > 0 ? getProductInfo().getDefaultPrice() : getPrice();
        if (defaultPrice2.compareTo(bigDecimal) > 0) {
            return Utils.Str.formatPrice(defaultPrice2);
        }
        return null;
    }

    public ProductInfo getProductInfo() {
        return this.productInfo;
    }

    public String getProductSKU() {
        return this.productSKU;
    }

    public boolean isFree() {
        return this.price.compareTo(BigDecimal.ZERO) == 0;
    }

    public boolean isInventoryStateAvailable() {
        return this.inventoryState == 1;
    }

    protected void load(JSONObject jSONObject) {
        this.productInfo = new ProductInfo(jSONObject);
        this.menuItemUuid = Utils.JSON.optString(jSONObject, "menu_item_uuid", null);
        this.productSKU = Utils.JSON.optString(jSONObject, "product_sku", null);
        this.name = Utils.JSON.optString(jSONObject, "name", null);
        this.priceInCents = Utils.JSON.optInt(jSONObject, "price_in_cents", 0);
        this.priceAfterThresholdInCents = Utils.JSON.optInt(jSONObject, "price_after_threshold_in_cents", 0);
        this.price = new BigDecimal(this.priceInCents).movePointLeft(2);
        this.priceAfterThreshold = new BigDecimal(this.priceAfterThresholdInCents).movePointLeft(2);
        this.inventoryState = InvetoryState.fromString(Utils.JSON.optString(jSONObject, "inventory_state", InvetoryState.toString(1)));
        this.defaultQuantity = Utils.JSON.optInt(jSONObject, "default_quantity", 0);
        this.modifierCategory = Utils.JSON.optString(jSONObject, "modifier_category", null);
        this.linkedMenuItemUuid = Utils.JSON.optString(jSONObject, "linked_menu_item_uuid", null);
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

    protected Product(JSONObject jSONObject) {
        super(jSONObject);
        load(jSONObject);
    }
}
