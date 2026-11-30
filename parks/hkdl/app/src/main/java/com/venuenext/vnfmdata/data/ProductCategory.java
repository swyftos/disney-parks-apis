package com.venuenext.vnfmdata.data;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class ProductCategory extends BaseEntity implements Serializable, Comparable<ProductCategory> {
    public static final String NAME_UNCATEGORIZED = "Uncategorized";
    private String categoryCustomImageUrl;
    private String categoryName;
    private String categoryType;
    private String categoryUuid;
    private boolean isFeatured;
    private boolean isMajor;
    private int orderIndex;
    private ProductGroup.List productGroups;
    private Stand.ConfigImageSpec toutImageSpec;
    private String userAttributes;
    private ProductCategoryClassification.List userClassifications;
    private String userHeader;
    private String userLongDescription;
    private String userShortDescription;

    public static class List extends ArrayList<ProductCategory> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        public static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public ProductCategory getByUuid(String str) {
            if (Utils.Str.isEmpty(str)) {
                return null;
            }
            for (ProductCategory productCategory : this) {
                if (str.equals(productCategory.getCategoryUuid())) {
                    return productCategory;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            ProductCategory productCategoryFromJSON;
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                if (!jSONArray.optJSONObject(i).optBoolean("modifier", false) && (productCategoryFromJSON = ProductCategory.fromJSON(i, jSONArray.optJSONObject(i))) != null) {
                    add(productCategoryFromJSON);
                }
            }
        }

        public List(List list) {
            for (int i = 0; i < list.size(); i++) {
                add(new ProductCategory(list.get(i)));
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }
    }

    public static class ProductCategoryClassification implements Serializable {
        private String id;
        private String name;
        private String parentId;

        public static class List extends ArrayList<ProductCategoryClassification> {
            public List(JSONArray jSONArray) {
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    ProductCategoryClassification productCategoryClassificationConstruct = ProductCategoryClassification.construct(jSONArray.optJSONObject(i));
                    if (productCategoryClassificationConstruct != null) {
                        add(productCategoryClassificationConstruct);
                    }
                }
            }
        }

        public ProductCategoryClassification(String str, String str2, String str3) {
            this.id = str;
            this.name = str2;
            this.parentId = str3;
        }

        public static ProductCategoryClassification construct(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new ProductCategoryClassification(jSONObject.optString("id"), jSONObject.optString("name"), jSONObject.optString("parentId"));
        }

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getParentId() {
            return this.parentId;
        }
    }

    public ProductCategory(int i, JSONObject jSONObject) {
        super(jSONObject);
        this.userAttributes = null;
        this.userHeader = null;
        this.userShortDescription = null;
        this.userLongDescription = null;
        load(i, jSONObject);
    }

    protected static ProductCategory fromJSON(int i, JSONObject jSONObject) {
        if (jSONObject != null) {
            return new ProductCategory(i, jSONObject);
        }
        return null;
    }

    private void load(int i, JSONObject jSONObject) {
        this.orderIndex = i;
        this.categoryUuid = Utils.JSON.optString(jSONObject, "item_category_uuid", null);
        this.categoryType = Utils.JSON.optString(jSONObject, "category_type", NAME_UNCATEGORIZED);
        this.categoryName = Utils.JSON.optString(jSONObject, "name", null);
        this.categoryCustomImageUrl = Utils.JSON.optString(jSONObject, "custom_image_url", null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tout");
        if (jSONObjectOptJSONObject != null) {
            this.toutImageSpec = new Stand.ConfigImageSpec(jSONObjectOptJSONObject);
        }
        this.isMajor = Utils.JSON.optBoolean(jSONObject, "major_category", false);
        this.isFeatured = Utils.JSON.optBoolean(jSONObject, "featured", false);
        this.productGroups = new ProductGroup.List();
        setUserAttributes(jSONObject.optJSONObject("user_attributes"));
    }

    private void setUserAttributes(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.userAttributes = null;
            return;
        }
        this.userAttributes = JSONObjectInstrumentation.toString(jSONObject);
        this.userHeader = jSONObject.optString("header", null);
        this.userShortDescription = jSONObject.optString("short_description", null);
        this.userLongDescription = jSONObject.optString("long_description", null);
        this.userClassifications = new ProductCategoryClassification.List(jSONObject.optJSONArray("classifications"));
    }

    public void addProductGroup(ProductGroup productGroup) {
        this.productGroups.add(new ProductGroup(productGroup));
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
            ProductCategory productCategory = (ProductCategory) obj;
            String str = this.categoryUuid;
            if (str != null) {
                return str.equals(productCategory.categoryUuid);
            }
            if (productCategory.categoryUuid == null) {
                return true;
            }
        }
        return false;
    }

    public String getCategoryCustomImageUrl() {
        return this.categoryCustomImageUrl;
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

    public int getOrderIndex() {
        return this.orderIndex;
    }

    public ProductGroup.List getProductGroups() {
        return this.productGroups;
    }

    public Stand.ConfigImageSpec getToutImageSpec() {
        return this.toutImageSpec;
    }

    public JSONObject getUserAttributes() {
        if (this.userAttributes == null) {
            return null;
        }
        try {
            return new JSONObject(this.userAttributes);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public ProductCategoryClassification.List getUserClassifications() {
        return this.userClassifications;
    }

    public String getUserHeader() {
        return this.userHeader;
    }

    public String getUserLongDescription() {
        return this.userLongDescription;
    }

    public String getUserShortDescription() {
        return this.userShortDescription;
    }

    public int hashCode() {
        String str = this.categoryUuid;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isEmpty() {
        ProductGroup.List list = this.productGroups;
        if (list == null || list.size() == 0) {
            return true;
        }
        return this.productGroups.size() == 1 && this.productGroups.get(0).getProductInfo().isServiceFee();
    }

    public boolean isFeatured() {
        return this.isFeatured;
    }

    public boolean isMajor() {
        return this.isMajor;
    }

    public void sortItem() {
    }

    @Override // java.lang.Comparable
    public int compareTo(ProductCategory productCategory) {
        return new Integer(this.orderIndex).compareTo(Integer.valueOf(productCategory.orderIndex));
    }

    public ProductCategory(int i, String str, String str2, String str3, String str4, Stand.ConfigImageSpec configImageSpec, boolean z, boolean z2, ProductGroup.List list, JSONObject jSONObject) {
        super(null);
        this.userAttributes = null;
        this.userHeader = null;
        this.userShortDescription = null;
        this.userLongDescription = null;
        this.orderIndex = i;
        this.categoryUuid = str;
        this.categoryType = str2;
        this.categoryName = str3;
        this.categoryCustomImageUrl = str4;
        this.toutImageSpec = configImageSpec;
        this.isMajor = z;
        this.isFeatured = z2;
        this.productGroups = new ProductGroup.List(list);
        setUserAttributes(jSONObject);
    }

    public ProductCategory(ProductCategory productCategory) {
        this(productCategory.getOrderIndex(), productCategory.getCategoryUuid(), productCategory.getCategoryType(), productCategory.getCategoryName(), productCategory.categoryCustomImageUrl, productCategory.getToutImageSpec(), productCategory.isMajor(), productCategory.isFeatured, productCategory.productGroups, productCategory.getUserAttributes());
    }
}
