package com.disney.wdpro.facility.model;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public class WaitTimeStatus implements Serializable {
    private com.google.common.base.m<Integer> partySize;
    private com.google.common.base.m<String> status;
    private com.google.common.base.m<Integer> waitMinutes;

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private com.google.common.base.m<Integer> waitMinutes = com.google.common.base.m.a();
        private com.google.common.base.m<String> status = com.google.common.base.m.a();
        private com.google.common.base.m<Integer> partySize = com.google.common.base.m.a();

        public WaitTimeStatus build() {
            return new WaitTimeStatus(this);
        }

        @JsonProperty("partySize")
        public Builder partySize(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.partySize = com.google.common.base.m.a();
                return this;
            }
            this.partySize = com.google.common.base.m.e(num);
            return this;
        }

        @JsonProperty(UXProxyConstants.SemanticAction.STATUS_KEY)
        public Builder status(String str) {
            this.status = com.google.common.base.m.e(str);
            return this;
        }

        @JsonProperty("waitMinutes")
        public Builder waitMinutes(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.waitMinutes = com.google.common.base.m.a();
                return this;
            }
            this.waitMinutes = com.google.common.base.m.e(num);
            return this;
        }
    }

    public WaitTimeStatus(Builder builder) {
        this.partySize = builder.partySize;
        this.status = builder.status;
        this.waitMinutes = builder.waitMinutes;
    }

    public com.google.common.base.m<Integer> getPartySize() {
        return this.partySize;
    }

    public com.google.common.base.m<String> getStatus() {
        return this.status;
    }

    public com.google.common.base.m<Integer> getWaitMinutes() {
        return this.waitMinutes;
    }
}
