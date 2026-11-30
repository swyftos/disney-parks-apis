package com.disney.wdpro.facility.model;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.base.Optional;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonDeserialize(builder = Builder.class)
public class WaitTimeStatus implements Serializable {
    private Optional<Integer> partySize;
    private Optional<String> status;
    private Optional<Integer> waitMinutes;

    public WaitTimeStatus(Builder builder) {
        this.partySize = builder.partySize;
        this.status = builder.status;
        this.waitMinutes = builder.waitMinutes;
    }

    public Optional<Integer> getPartySize() {
        return this.partySize;
    }

    public Optional<String> getStatus() {
        return this.status;
    }

    public Optional<Integer> getWaitMinutes() {
        return this.waitMinutes;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private Optional<Integer> waitMinutes = Optional.absent();
        private Optional<String> status = Optional.absent();
        private Optional<Integer> partySize = Optional.absent();

        public WaitTimeStatus build() {
            return new WaitTimeStatus(this);
        }

        @JsonProperty("waitMinutes")
        public Builder waitMinutes(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.waitMinutes = Optional.absent();
                return this;
            }
            this.waitMinutes = Optional.of(num);
            return this;
        }

        @JsonProperty(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
        public Builder status(String str) {
            this.status = Optional.of(str);
            return this;
        }

        @JsonProperty("partySize")
        public Builder partySize(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.partySize = Optional.absent();
                return this;
            }
            this.partySize = Optional.of(num);
            return this;
        }
    }
}
