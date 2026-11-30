package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class ModifierGroup extends BaseEntity implements Serializable, Comparable<ModifierGroup> {
    private String categoryUuid;
    private java.util.List<String> defaultMenuItemsUuids;
    private java.util.List<String> featuredMenuItemsUuids;
    private int maxCount;
    private int minCount;
    private ModifierCategory modifierCategory;
    private ProductGroup parentModifierItem;
    private int secondaryPriceThresholdCount;
    private int sortOrder;
    private String toggleCopy;
    private java.util.List<String> toggleableProductUuids;

    public static class List extends ArrayList<ModifierGroup> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(ProductGroup productGroup, JSONObject jSONObject) {
            return jSONObject != null ? new List(productGroup, jSONObject) : new List();
        }

        protected void load(ProductGroup productGroup, JSONObject jSONObject) {
            clear();
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    ModifierGroup modifierGroupFromJSON = ModifierGroup.fromJSON(next, productGroup, jSONObject.optJSONObject(next));
                    if (modifierGroupFromJSON != null) {
                        add(modifierGroupFromJSON);
                    }
                }
            }
        }

        protected List(ProductGroup productGroup, JSONObject jSONObject) {
            load(productGroup, jSONObject);
        }
    }

    public ModifierGroup(JSONObject jSONObject, String str, int i, int i2, int i3, int i4, String str2, ModifierCategory modifierCategory, ProductGroup productGroup, java.util.List<String> list, java.util.List<String> list2, java.util.List<String> list3) {
        super(jSONObject);
        this.categoryUuid = str;
        this.maxCount = i;
        this.minCount = i2;
        this.secondaryPriceThresholdCount = i3;
        this.sortOrder = i4;
        this.toggleCopy = str2;
        this.modifierCategory = modifierCategory;
        this.parentModifierItem = productGroup;
        this.defaultMenuItemsUuids = list;
        this.featuredMenuItemsUuids = list2;
        this.toggleableProductUuids = list3;
    }

    public static ModifierGroup createInstance(String str, ProductGroup productGroup, JSONObject jSONObject) {
        return new ModifierGroup(jSONObject, str, Utils.JSON.optInt(jSONObject, "maximum_modifier_count", 0), Utils.JSON.optInt(jSONObject, "minimum_modifier_count", 0), Utils.JSON.optInt(jSONObject, "secondary_price_threshold_count", 0), Utils.JSON.optInt(jSONObject, "sort_order", 0), Utils.JSON.optString(jSONObject, "toggle_copy", Utils.Str.EMPTY_STRING), null, productGroup, Utils.JSON.optList(jSONObject.optJSONArray("defaults")), Utils.JSON.optList(jSONObject.optJSONArray("featured")), Utils.JSON.optList(jSONObject.optJSONArray("toggleable")));
    }

    protected static ModifierGroup fromJSON(String str, ProductGroup productGroup, JSONObject jSONObject) {
        if (jSONObject != null) {
            return createInstance(str, productGroup, jSONObject);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModifierGroup)) {
            return false;
        }
        ModifierGroup modifierGroup = (ModifierGroup) obj;
        String str = this.categoryUuid;
        if (str != null) {
            return str.equals(modifierGroup.categoryUuid);
        }
        return modifierGroup.categoryUuid == null;
    }

    public String getCategoryUuid() {
        return this.categoryUuid;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public int getMinCount() {
        return this.minCount;
    }

    public ModifierCategory getModifierCategory() {
        return this.modifierCategory;
    }

    public ProductGroup getParentModifierItem() {
        return this.parentModifierItem;
    }

    public int getSecondaryPriceThresholdCount() {
        return this.secondaryPriceThresholdCount;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public String getToggleCopy() {
        return this.toggleCopy;
    }

    public java.util.List<String> getToggleableProductUuids() {
        return this.toggleableProductUuids;
    }

    public int hashCode() {
        String str = this.categoryUuid;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isDefault(ProductGroup productGroup) {
        if (this.defaultMenuItemsUuids == null) {
            return false;
        }
        return this.defaultMenuItemsUuids.contains(productGroup.getMenuItemUuid());
    }

    public boolean isFeatured(ProductGroup productGroup) {
        if (this.featuredMenuItemsUuids == null) {
            return false;
        }
        return this.featuredMenuItemsUuids.contains(productGroup.getMenuItemUuid());
    }

    public boolean isRequired() {
        return this.minCount > 0;
    }

    public boolean isSingleSelection() {
        return this.maxCount == 1;
    }

    public void setModifierCategory(ModifierCategory modifierCategory) {
        this.modifierCategory = modifierCategory;
    }

    public void setParentModifierItem(ProductGroup productGroup) {
        this.parentModifierItem = productGroup;
    }

    @Override // java.lang.Comparable
    public int compareTo(ModifierGroup modifierGroup) {
        return new Integer(this.sortOrder).compareTo(new Integer(modifierGroup.sortOrder));
    }

    public ModifierGroup(ModifierGroup modifierGroup) {
        this(modifierGroup.getInitialJSONData(), modifierGroup.getCategoryUuid(), modifierGroup.getMaxCount(), modifierGroup.getMinCount(), modifierGroup.getSecondaryPriceThresholdCount(), modifierGroup.getSortOrder(), modifierGroup.getToggleCopy(), modifierGroup.getModifierCategory(), modifierGroup.getParentModifierItem(), modifierGroup.defaultMenuItemsUuids, modifierGroup.featuredMenuItemsUuids, modifierGroup.getToggleableProductUuids());
    }
}
