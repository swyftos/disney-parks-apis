package com.disney.wdpro.opp.dine.data.services.order.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuOptionalModifier extends MenuProductModifier {
    private final String imageUrl;
    private final boolean isUpsell;
    private final String skuId;

    public static class Builder {
        private String defaultSelectedProductId;
        private String id;
        private String imageUrl;
        private boolean isUpsell;
        private int maxCount;
        private int minCount;
        private String name;
        private String skuId;
        private List<MenuProduct> productList = new ArrayList();
        private boolean isAvailable = true;

        public Builder addMenuProduct(MenuProduct menuProduct) {
            this.productList.add(menuProduct);
            return this;
        }

        public MenuOptionalModifier build() {
            return new MenuOptionalModifier(this);
        }

        public Builder isAvailable(boolean z) {
            this.isAvailable = z;
            return this;
        }

        public Builder setDefaultSelectedProductId(String str) {
            this.defaultSelectedProductId = str;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder setMaxCount(int i) {
            this.maxCount = i;
            return this;
        }

        public Builder setMinCount(int i) {
            this.minCount = i;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setSkuId(String str) {
            this.skuId = str;
            return this;
        }

        public Builder setUpsell(boolean z) {
            this.isUpsell = z;
            return this;
        }
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public boolean isUpsell() {
        return this.isUpsell;
    }

    private MenuOptionalModifier(Builder builder) {
        super(builder.id, builder.name, builder.productList, builder.maxCount, builder.minCount, builder.defaultSelectedProductId, builder.isAvailable);
        this.isUpsell = builder.isUpsell;
        this.imageUrl = builder.imageUrl;
        this.skuId = builder.skuId;
    }
}
