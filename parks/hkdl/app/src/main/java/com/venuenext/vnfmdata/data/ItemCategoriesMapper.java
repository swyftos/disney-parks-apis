package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class ItemCategoriesMapper implements Serializable {
    private String categoryUuid;
    private int sortOrder;

    public static class List extends ArrayList<ItemCategoriesMapper> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(JSONArray jSONArray) {
            return jSONArray != null ? new List(jSONArray) : new List();
        }

        protected List(JSONArray jSONArray) {
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                ItemCategoriesMapper itemCategoriesMapperFromJSON = ItemCategoriesMapper.fromJSON(jSONArray.optJSONObject(i));
                if (itemCategoriesMapperFromJSON != null) {
                    add(itemCategoriesMapperFromJSON);
                }
            }
        }
    }

    public ItemCategoriesMapper(String str, int i) {
        this.categoryUuid = str;
        this.sortOrder = i;
    }

    public static ItemCategoriesMapper fromJSON(JSONObject jSONObject) {
        return new ItemCategoriesMapper(Utils.JSON.optString(jSONObject, "uuid", null), Utils.JSON.optInt(jSONObject, "sort_order", 0));
    }

    public String getCategoryUuid() {
        return this.categoryUuid;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }
}
