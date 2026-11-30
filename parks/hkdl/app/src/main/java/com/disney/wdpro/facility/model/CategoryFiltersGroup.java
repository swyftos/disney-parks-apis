package com.disney.wdpro.facility.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.collect.u0;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public final class CategoryFiltersGroup implements Serializable {
    private static final long serialVersionUID = 1;
    private String groupId;
    private String groupName;
    private List<CategoryFiltersOption> options;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String groupId;
        private String groupName;
        private List<CategoryFiltersOption> options;

        public CategoryFiltersGroup build() {
            return new CategoryFiltersGroup(this);
        }

        @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID)
        public Builder groupId(String str) {
            this.groupId = str;
            return this;
        }

        @JsonProperty("name")
        public Builder groupName(String str) {
            this.groupName = str;
            return this;
        }

        @JsonProperty("options")
        public Builder options(List<CategoryFiltersOption> list) {
            this.options = list;
            return this;
        }
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public List<CategoryFiltersOption> getOptions() {
        return this.options;
    }

    private CategoryFiltersGroup(Builder builder) {
        this.options = u0.h();
        this.groupId = builder.groupId;
        this.groupName = builder.groupName;
        this.options = builder.options;
    }
}
