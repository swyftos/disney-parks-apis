package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.Analytics;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class ProductGroup extends BaseEntity implements Serializable, Comparable<ProductGroup> {
    private ComboGroup.List comboGroups;
    private String menuItemUuid;
    private ModifierGroup modifierGroup;
    private Map<ModifierCategory, Integer> modifiersCategories;
    private Map<ProductCategory, Integer> productCategories;
    private ProductInfo productInfo;
    private Product.List productVariants;
    private int sortOrder;
    private int type;
    private String variantGroupUuid;

    public static class List extends ArrayList<ProductGroup> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        protected static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public ProductGroup getProductGroup(String str) {
            for (ProductGroup productGroup : this) {
                if (Utils.Str.equals(str, productGroup.getMenuItemUuid())) {
                    return productGroup;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                ProductGroup productGroupCreateProductGroup = ProductGroup.createProductGroup(jSONArray.optJSONObject(i));
                if (productGroupCreateProductGroup != null) {
                    add(productGroupCreateProductGroup);
                }
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }

        public List(List list) {
            for (int i = 0; i < list.size(); i++) {
                add(new ProductGroup(list.get(i)));
            }
        }
    }

    public static class Type {
        public static final int BYO = 1;
        public static final int COMBO = 2;
        public static final int REGULAR = 0;
        public static final int UNKNOWN = -1;
    }

    public ProductGroup(JSONObject jSONObject, ProductInfo productInfo, Map<ProductCategory, Integer> map, Map<ModifierCategory, Integer> map2, int i, Product.List list, String str, String str2, ComboGroup.List list2) {
        super(jSONObject);
        this.productInfo = productInfo;
        this.productCategories = map;
        this.modifiersCategories = map2;
        this.type = i;
        this.productVariants = list;
        this.variantGroupUuid = str;
        this.menuItemUuid = str2;
        this.comboGroups = list2;
    }

    public static ProductGroup createProductGroup(JSONObject jSONObject) {
        Product.List list;
        HashMap map;
        ArrayList arrayList;
        Product.List list2;
        ProductInfo productInfo = new ProductInfo(jSONObject);
        int i = 0;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("item_variants");
            if (jSONArray != null) {
                list = new Product.List();
                map = new HashMap();
                arrayList = new ArrayList();
                list2 = new Product.List();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i2);
                    Product product = new Product(jSONObject2);
                    if (product.getMenuItemUuid() != null) {
                        if (Utils.JSON.optBoolean(jSONObject2, "modifier", false)) {
                            map.put(product.getMenuItemUuid(), product);
                            list2.add(product);
                            if (!arrayList.contains(product.getModifierCategory())) {
                                arrayList.add(product.getModifierCategory());
                            }
                        } else {
                            list.add(product);
                        }
                    }
                }
            } else {
                list = null;
                map = null;
                arrayList = null;
                list2 = null;
            }
            try {
                productInfo.setProductModifiers(map);
                productInfo.setProductModifiersList(list2);
                productInfo.setModifiersCategories(arrayList);
                Iterator<Product> it = list.iterator();
                while (it.hasNext()) {
                    it.next().productInfo = productInfo;
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            list = null;
        }
        Product.List list3 = list;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        String strOptString = Utils.JSON.optString(jSONObject, "menu_item_uuid", null);
        ComboGroup.List listFromJSON = ComboGroup.List.fromJSON(jSONObject.optJSONArray("combo_meal_groups"));
        String strOptString2 = Utils.JSON.optString(jSONObject, "variant_group_uuid", null);
        if (productInfo.isCombo()) {
            i = 2;
        } else if (productInfo.getModifierGroups().size() > 0) {
            i = 1;
        }
        ProductGroup productGroup = new ProductGroup(jSONObject, productInfo, map2, map3, i, list3, strOptString2, strOptString, listFromJSON);
        productInfo.setProductGroup(productGroup);
        return productGroup;
    }

    public static ProductGroup restoreFromJson(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = Utils.JSON.optString(jSONObject, Analytics.DataStore.COLUMN, null)) == null) {
            return null;
        }
        return (ProductGroup) Utils.Crypto.toObject(strOptString);
    }

    public void applyCategoriesMapping(ProductCategory.List list) {
        if (list == null) {
            return;
        }
        for (ProductCategory productCategory : list) {
            int iContainsProductGroup = productCategory.containsProductGroup(this);
            if (iContainsProductGroup >= 0) {
                this.productCategories.put(productCategory, Integer.valueOf(iContainsProductGroup));
            }
        }
    }

    public void applyModifiersCategoriesMapping(ModifierCategory.List list) {
        if (list == null) {
            return;
        }
        for (ModifierCategory modifierCategory : list) {
            int iContainsProductGroup = modifierCategory.containsProductGroup(this);
            if (iContainsProductGroup >= 0) {
                this.modifiersCategories.put(modifierCategory, Integer.valueOf(iContainsProductGroup));
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductGroup)) {
            return false;
        }
        ProductGroup productGroup = (ProductGroup) obj;
        if (this.sortOrder == productGroup.sortOrder && this.type == productGroup.type) {
            return this.menuItemUuid.equals(productGroup.menuItemUuid);
        }
        return false;
    }

    public ComboGroup.List getComboGroups() {
        return this.comboGroups;
    }

    public String getMenuItemUuid() {
        int i = this.type;
        if (i == 0 || i == 1) {
            return this.productVariants.get(0).getMenuItemUuid();
        }
        if (i != 2) {
            return null;
        }
        return this.menuItemUuid;
    }

    public ModifierGroup getModifierGroup() {
        return this.modifierGroup;
    }

    public Map<ModifierCategory, Integer> getModifiersCategories() {
        return this.modifiersCategories;
    }

    public String getPriceLabel() {
        int i = this.type;
        if (i != 0 && i != 1) {
            if (i != 2) {
                return null;
            }
            return Utils.Str.formatPrice(this.productInfo.getDefaultPrice());
        }
        Product product = getProductVariants().size() == 1 ? getProductVariants().get(0) : null;
        if (product != null && product.isFree()) {
            return "Free";
        }
        BigDecimal bigDecimal = new BigDecimal(0);
        BigDecimal defaultPrice = getProductInfo().getDefaultPrice();
        BigDecimal bigDecimal2 = BigDecimal.ZERO;
        if (defaultPrice.compareTo(bigDecimal2) > 0) {
            bigDecimal = getProductInfo().getDefaultPrice();
        } else if (product != null) {
            bigDecimal = product.getPrice();
        }
        if (bigDecimal.compareTo(bigDecimal2) > 0) {
            return Utils.Str.formatPrice(bigDecimal);
        }
        return null;
    }

    public Map<ProductCategory, Integer> getProductCategories() {
        return this.productCategories;
    }

    public ProductInfo getProductInfo() {
        return this.productInfo;
    }

    public Product.List getProductVariants() {
        return this.productVariants;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public int getType() {
        return this.type;
    }

    public String getVariantGroupUuid() {
        return this.variantGroupUuid;
    }

    public int hashCode() {
        return (((this.sortOrder * 31) + this.type) * 31) + this.menuItemUuid.hashCode();
    }

    public boolean isInventoryStateAvailable() {
        Product.List list = this.productVariants;
        if (list == null) {
            return false;
        }
        Iterator<Product> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInventoryStateAvailable()) {
                return true;
            }
        }
        return false;
    }

    public void setModifierGroup(ModifierGroup modifierGroup) {
        this.modifierGroup = modifierGroup;
    }

    public void setSortOrder(int i) {
        this.sortOrder = i;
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

    @Override // java.lang.Comparable
    public int compareTo(ProductGroup productGroup) {
        return new Integer(this.sortOrder).compareTo(Integer.valueOf(productGroup.sortOrder));
    }

    public ProductGroup(ProductGroup productGroup) {
        this(productGroup.getInitialJSONData(), productGroup.getProductInfo(), productGroup.getProductCategories(), productGroup.getModifiersCategories(), productGroup.getType(), productGroup.getProductVariants(), productGroup.getVariantGroupUuid(), productGroup.getMenuItemUuid(), productGroup.getComboGroups());
    }
}
