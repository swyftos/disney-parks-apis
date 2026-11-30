package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class ComboGroup extends BaseEntity implements Serializable {
    private String groupName;
    private ProductGroup.List items;
    private java.util.List<String> itemsUuids;
    private int maxCount;
    private int minCount;
    private int secondaryPriceThresholdCount;

    public static class List extends ArrayList<ComboGroup> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public void fillCombosData(ProductGroup.List list) {
            for (ComboGroup comboGroup : this) {
                Iterator it = comboGroup.itemsUuids.iterator();
                while (it.hasNext()) {
                    ProductGroup productGroup = list.getProductGroup((String) it.next());
                    if (productGroup != null) {
                        comboGroup.addComboItem(productGroup);
                    }
                }
            }
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                ComboGroup comboGroupFromJSON = jSONObjectOptJSONObject != null ? ComboGroup.fromJSON(jSONObjectOptJSONObject) : null;
                if (comboGroupFromJSON != null) {
                    add(comboGroupFromJSON);
                }
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }
    }

    public ComboGroup(JSONObject jSONObject) {
        super(jSONObject);
        this.items = new ProductGroup.List();
        load(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addComboItem(ProductGroup productGroup) {
        this.items.add(productGroup);
    }

    protected static ComboGroup fromJSON(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new ComboGroup(jSONObject);
        }
        return null;
    }

    private void load(JSONObject jSONObject) {
        this.groupName = Utils.JSON.optString(jSONObject, "group_name", null);
        this.minCount = Utils.JSON.optInt(jSONObject, "minimum_count", 0);
        this.maxCount = Utils.JSON.optInt(jSONObject, "maximum_count", 0);
        this.secondaryPriceThresholdCount = Utils.JSON.optInt(jSONObject, "secondary_price_threshold_count", 0);
        this.itemsUuids = Utils.JSON.optList(jSONObject.optJSONArray("menu_items"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComboGroup)) {
            return false;
        }
        ComboGroup comboGroup = (ComboGroup) obj;
        String str = this.groupName;
        if (str != null) {
            return str.equals(comboGroup.groupName);
        }
        return comboGroup.groupName == null;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public ProductGroup.List getItems() {
        return this.items;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public int getMinCount() {
        return this.minCount;
    }

    public int getSecondaryPriceThresholdCount() {
        return this.secondaryPriceThresholdCount;
    }

    public int hashCode() {
        String str = this.groupName;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isRequired() {
        return this.minCount > 0;
    }

    public boolean isSingleSelection() {
        return this.maxCount == 1 && this.minCount == 1;
    }
}
