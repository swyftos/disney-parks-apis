package com.disney.wdpro.facility.model;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public final class FeaturedFilter {
    private final IconDTO icon;
    private final String id;
    private final Integer maxContractedRows;
    private final TextDTO subtitle;
    private final TextDTO title;
    private final String type;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private IconDTO icon;
        private String id;
        private Integer maxContractedRows;
        private TextDTO subtitle;
        private TextDTO title;
        private String type;

        public FeaturedFilter build() {
            return new FeaturedFilter(this);
        }

        @JsonProperty("icon")
        public Builder icon(IconDTO iconDTO) {
            this.icon = iconDTO;
            return this;
        }

        @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID)
        public Builder id(String str) {
            this.id = str;
            return this;
        }

        @JsonProperty("maxContractedRows")
        public Builder maxContractedRows(Integer num) {
            this.maxContractedRows = num;
            return this;
        }

        @JsonProperty("subtitle")
        public Builder subtitle(TextDTO textDTO) {
            this.subtitle = textDTO;
            return this;
        }

        @JsonProperty("title")
        public Builder title(TextDTO textDTO) {
            this.title = textDTO;
            return this;
        }

        @JsonProperty(UXProxyConstants.FlowControl.TYPE_KEY)
        public Builder type(String str) {
            this.type = str;
            return this;
        }
    }

    public IconDTO getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public Integer getMaxContractedRows() {
        return this.maxContractedRows;
    }

    public TextDTO getSubtitle() {
        return this.subtitle;
    }

    public TextDTO getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    private FeaturedFilter(Builder builder) {
        this.icon = builder.icon;
        this.title = builder.title;
        this.subtitle = builder.subtitle;
        this.id = builder.id;
        this.type = builder.type;
        this.maxContractedRows = builder.maxContractedRows;
    }
}
