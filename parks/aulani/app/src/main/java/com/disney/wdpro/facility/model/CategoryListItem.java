package com.disney.wdpro.facility.model;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonDeserialize(builder = Builder.class)
public class CategoryListItem implements Serializable {
    private ClientPopulated clientPopulated;
    private boolean defaultCategory;
    private boolean defaultDashboardCategory;
    private String icon;
    private String id;
    private String name;

    private CategoryListItem(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.icon = builder.icon;
        this.clientPopulated = builder.clientPopulated;
        this.defaultCategory = builder.defaultCategory;
        this.defaultDashboardCategory = builder.defaultDashboardCategory;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getIcon() {
        return this.icon;
    }

    public ClientPopulated getClientPopulated() {
        return this.clientPopulated;
    }

    public boolean isDefaultCategory() {
        return this.defaultCategory;
    }

    public boolean isDefaultDashboardCategory() {
        return this.defaultDashboardCategory;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private ClientPopulated clientPopulated;
        private boolean defaultCategory;
        private boolean defaultDashboardCategory;
        private String icon;
        private String id;
        private String name;

        @JsonProperty("id")
        public Builder id(String str) {
            this.id = str;
            return this;
        }

        @JsonProperty("name")
        public Builder name(String str) {
            this.name = str;
            return this;
        }

        @JsonProperty("icon")
        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        @JsonProperty("clientPopulated")
        public Builder clientPopulated(String str) {
            this.clientPopulated = ClientPopulated.findById(str);
            return this;
        }

        @JsonProperty("defaultCategory")
        public Builder defaultCategory(boolean z) {
            this.defaultCategory = z;
            return this;
        }

        @JsonProperty("defaultDashboardCategory")
        public Builder defaultDashboardCategory(boolean z) {
            this.defaultDashboardCategory = z;
            return this;
        }

        public CategoryListItem build() {
            return new CategoryListItem(this);
        }
    }

    public enum ClientPopulated {
        WAIT_TIMES("wait-times"),
        CHARACTERS("characters"),
        UNKNOWN(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN);

        private String id;

        ClientPopulated(String str) {
            this.id = str;
        }

        public String getId() {
            return this.id;
        }

        public static ClientPopulated findById(String str) {
            for (ClientPopulated clientPopulated : values()) {
                if (clientPopulated.id.equals(str)) {
                    return clientPopulated;
                }
            }
            return UNKNOWN;
        }
    }
}
