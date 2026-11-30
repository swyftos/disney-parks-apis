package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class ModifierCategory extends BaseEntity implements Serializable {
    private String categoryName;
    private String categoryType;
    private String categoryUuid;
    private boolean isCustomization;
    private ModifierGroup modifierGroup;
    private ProductGroup.List productGroups;
    private Stand.ConfigImageSpec toutImageSpec;

    public static class List extends ArrayList<ModifierCategory> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public ModifierCategory getByUuid(String str) {
            if (Utils.Str.isEmpty(str)) {
                return null;
            }
            for (ModifierCategory modifierCategory : this) {
                if (str.equals(modifierCategory.getCategoryUuid())) {
                    return modifierCategory;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            ModifierCategory modifierCategoryFromJSON;
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                if (jSONArray.optJSONObject(i).optBoolean("modifier", false) && (modifierCategoryFromJSON = ModifierCategory.fromJSON(jSONArray.optJSONObject(i))) != null) {
                    add(modifierCategoryFromJSON);
                }
            }
        }

        public List(List list) {
            for (int i = 0; i < list.size(); i++) {
                add(new ModifierCategory(list.get(i)));
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }
    }

    public ModifierCategory(JSONObject jSONObject) {
        super(jSONObject);
        load(jSONObject);
    }

    protected static ModifierCategory fromJSON(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new ModifierCategory(jSONObject);
        }
        return null;
    }

    private void load(JSONObject jSONObject) {
        this.categoryUuid = Utils.JSON.optString(jSONObject, "item_category_uuid", null);
        this.categoryType = Utils.JSON.optString(jSONObject, "category_type", null);
        this.categoryName = Utils.JSON.optString(jSONObject, "name", null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tout");
        if (jSONObjectOptJSONObject != null) {
            this.toutImageSpec = new Stand.ConfigImageSpec(jSONObjectOptJSONObject);
        }
        this.isCustomization = Utils.JSON.optBoolean(jSONObject, "customizations", false);
        this.productGroups = new ProductGroup.List();
    }

    public void addProductGroup(ProductGroup productGroup, int i) {
        ProductGroup productGroup2 = new ProductGroup(productGroup);
        productGroup2.setSortOrder(i);
        this.productGroups.add(productGroup2);
    }

    public int containsProductGroup(ProductGroup productGroup) {
        ItemCategoriesMapper.List categories = productGroup.getProductInfo().getCategories();
        if (categories == null) {
            return -1;
        }
        for (ItemCategoriesMapper itemCategoriesMapper : categories) {
            if (Utils.Str.equals(itemCategoriesMapper.getCategoryUuid(), this.categoryUuid)) {
                return itemCategoriesMapper.getSortOrder();
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ModifierCategory modifierCategory = (ModifierCategory) obj;
            String str = this.categoryUuid;
            if (str != null) {
                return str.equals(modifierCategory.categoryUuid);
            }
            if (modifierCategory.categoryUuid == null) {
                return true;
            }
        }
        return false;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public String getCategoryType() {
        return this.categoryType;
    }

    public String getCategoryUuid() {
        return this.categoryUuid;
    }

    public ModifierGroup getModifierGroup() {
        return this.modifierGroup;
    }

    public ProductGroup.List getProductGroups() {
        return this.productGroups;
    }

    public Stand.ConfigImageSpec getToutImageSpec() {
        return this.toutImageSpec;
    }

    public int hashCode() {
        String str = this.categoryUuid;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isCustomization() {
        return this.isCustomization;
    }

    public void setModifierGroup(ModifierGroup modifierGroup) {
        this.modifierGroup = modifierGroup;
    }

    public void setProductGroups(ProductGroup.List list) {
        this.productGroups = list;
    }

    public void sortItem() {
        Collections.sort(this.productGroups);
    }

    public ModifierCategory(JSONObject jSONObject, String str, String str2, String str3, Stand.ConfigImageSpec configImageSpec, boolean z, ProductGroup.List list) {
        super(jSONObject);
        this.categoryUuid = str;
        this.categoryType = str2;
        this.categoryName = str3;
        this.toutImageSpec = configImageSpec;
        this.isCustomization = z;
        this.productGroups = new ProductGroup.List(list);
    }

    public ModifierCategory(ModifierCategory modifierCategory) {
        this(modifierCategory.getInitialJSONData(), modifierCategory.getCategoryUuid(), modifierCategory.getCategoryType(), modifierCategory.getCategoryName(), modifierCategory.getToutImageSpec(), modifierCategory.isCustomization(), modifierCategory.productGroups);
    }
}
