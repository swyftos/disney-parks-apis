package com.disney.wdpro.facility.model;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public class CategoryListItem implements Serializable {
    private ClientPopulated clientPopulated;
    private boolean defaultCategory;
    private boolean defaultDashboardCategory;
    private String icon;
    private String id;
    private String name;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private ClientPopulated clientPopulated;
        private boolean defaultCategory;
        private boolean defaultDashboardCategory;
        private String icon;
        private String id;
        private String name;

        public CategoryListItem build() {
            return new CategoryListItem(this);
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

        @JsonProperty("icon")
        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID)
        public Builder id(String str) {
            this.id = str;
            return this;
        }

        @JsonProperty("name")
        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    public enum ClientPopulated {
        WAIT_TIMES("wait-times"),
        CHARACTERS("characters"),
        UNKNOWN(UXProxyConstants.Telemetry.UNKNOWN_VALUE);

        private String id;

        ClientPopulated(String str) {
            this.id = str;
        }

        public static ClientPopulated findById(String str) {
            for (ClientPopulated clientPopulated : values()) {
                if (clientPopulated.id.equals(str)) {
                    return clientPopulated;
                }
            }
            return UNKNOWN;
        }

        public String getId() {
            return this.id;
        }
    }

    public ClientPopulated getClientPopulated() {
        return this.clientPopulated;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public boolean isDefaultCategory() {
        return this.defaultCategory;
    }

    public boolean isDefaultDashboardCategory() {
        return this.defaultDashboardCategory;
    }

    private CategoryListItem(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.icon = builder.icon;
        this.clientPopulated = builder.clientPopulated;
        this.defaultCategory = builder.defaultCategory;
        this.defaultDashboardCategory = builder.defaultDashboardCategory;
    }
}
