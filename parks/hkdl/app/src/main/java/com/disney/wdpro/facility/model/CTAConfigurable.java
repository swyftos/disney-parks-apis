package com.disney.wdpro.facility.model;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public final class CTAConfigurable implements Serializable {
    private final Map<String, String> commonContext;
    private final List<CtaData> detail;
    private final List<CtaData> map;

    public static class Builder {
        private Map<String, String> commonContext;
        private List<CtaData> detail;
        private List<CtaData> map;

        public CTAConfigurable build() {
            return new CTAConfigurable(this);
        }

        @JsonProperty("commonContext")
        public Builder commonContext(Map<String, String> map) {
            this.commonContext = map;
            return this;
        }

        @JsonProperty(UXProxyConstants.Telemetry.DETAIL_KEY)
        public Builder detail(List<CtaData> list) {
            this.detail = list;
            return this;
        }

        @JsonProperty("map")
        public Builder map(List<CtaData> list) {
            this.map = list;
            return this;
        }
    }

    @JsonDeserialize(builder = Builder.class)
    public static class CtaData implements Serializable {
        private final String id;

        public static class Builder {
            private String id;

            public CtaData build() {
                return new CtaData(this);
            }

            @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID)
            public Builder id(String str) {
                this.id = str;
                return this;
            }
        }

        public String getId() {
            return this.id;
        }

        private CtaData(Builder builder) {
            this.id = builder.id;
        }
    }

    public Map<String, String> getCommonContext() {
        return this.commonContext;
    }

    public List<CtaData> getDetail() {
        return this.detail;
    }

    public List<CtaData> getMap() {
        return this.map;
    }

    private CTAConfigurable(Builder builder) {
        this.commonContext = builder.commonContext;
        this.detail = builder.detail;
        this.map = builder.map;
    }
}
