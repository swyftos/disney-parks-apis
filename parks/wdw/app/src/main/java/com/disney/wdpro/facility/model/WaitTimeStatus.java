package com.disney.wdpro.facility.model;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
@JsonDeserialize(builder = Builder.class)
public class WaitTimeStatus implements Serializable {
    private com.google.common.base.p<Integer> partySize;
    private com.google.common.base.p<String> status;
    private com.google.common.base.p<Integer> waitMinutes;

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private com.google.common.base.p<Integer> waitMinutes = com.google.common.base.p.a();
        private com.google.common.base.p<String> status = com.google.common.base.p.a();
        private com.google.common.base.p<Integer> partySize = com.google.common.base.p.a();

        public WaitTimeStatus build() {
            return new WaitTimeStatus(this);
        }

        @JsonProperty("partySize")
        public Builder partySize(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.partySize = com.google.common.base.p.a();
                return this;
            }
            this.partySize = com.google.common.base.p.e(num);
            return this;
        }

        @JsonProperty(SelfEncodeViewModel.ENCODE_STATUS)
        public Builder status(String str) {
            this.status = com.google.common.base.p.e(str);
            return this;
        }

        @JsonProperty("waitMinutes")
        public Builder waitMinutes(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.waitMinutes = com.google.common.base.p.a();
                return this;
            }
            this.waitMinutes = com.google.common.base.p.e(num);
            return this;
        }
    }

    public WaitTimeStatus(Builder builder) {
        this.partySize = builder.partySize;
        this.status = builder.status;
        this.waitMinutes = builder.waitMinutes;
    }

    public com.google.common.base.p<Integer> getPartySize() {
        return this.partySize;
    }

    public com.google.common.base.p<String> getStatus() {
        return this.status;
    }

    public com.google.common.base.p<Integer> getWaitMinutes() {
        return this.waitMinutes;
    }
}
