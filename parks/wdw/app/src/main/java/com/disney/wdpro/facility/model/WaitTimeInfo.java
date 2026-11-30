package com.disney.wdpro.facility.model;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@JsonDeserialize(builder = Builder.class)
public class WaitTimeInfo implements Serializable {
    private static final String CAPACITY = "Capacity";
    private static final String CLOSED_STATUS = "Closed";
    private static final String COMING_SOON_STATUS = "Coming Soon";
    private static final String DOWN_STATUS = "Down";
    private static final String FASTPASS_NOT_AVAILABLE = "FASTPASS is Not Available";
    private static final String GUIDE_STATUS = "See Times Guide";
    private static final String OPERATING_STATUS = "Operating";
    private static final String PARKING_LOT_AT_CAPACITY = "Parking Lot at Capacity";
    private static final String RENEWAL_STATUS = "Renewal";
    private static final String RESERVATION_ONLY = "Reservation Only";
    private static final String VIRTUAL_QUEUE = "Virtual Queue";
    private static final long serialVersionUID = -1287577658531188861L;
    private String id;
    private WaitTimeInformation waitTime;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String id;
        private WaitTimeInformation information;

        public Builder() {
            WaitTimeInformation waitTimeInformation = new WaitTimeInformation();
            this.information = waitTimeInformation;
            waitTimeInformation.fastPass = new FastPassInformation();
        }

        @JsonProperty("alternateId")
        public Builder alternateId(String str) {
            this.information.alternateId = str;
            return this;
        }

        public WaitTimeInfo build() {
            return new WaitTimeInfo(this);
        }

        @JsonProperty("fastPassAvailable")
        public Builder fastPassAvailable(boolean z) {
            this.information.fastPass.available = z;
            return this;
        }

        @JsonProperty("fastPassEndTime")
        public Builder fastPassEndTime(String str) {
            this.information.fastPass.endTime = com.google.common.base.p.b(str);
            return this;
        }

        @JsonProperty("fastPassStartTime")
        public Builder fastPassStartTime(String str) {
            this.information.fastPass.startTime = com.google.common.base.p.b(str);
            return this;
        }

        @JsonProperty("id")
        public Builder id(String str) {
            this.id = str;
            return this;
        }

        @JsonProperty("singleRider")
        public Builder singleRider(boolean z) {
            this.information.singleRider = z;
            return this;
        }

        @JsonProperty(SelfEncodeViewModel.ENCODE_STATUS)
        public Builder status(String str) {
            this.information.status = str;
            return this;
        }

        @JsonProperty("statuses")
        public Builder statuses(List<WaitTimeStatus> list) {
            if (list == null || list.isEmpty()) {
                this.information.statuses = com.google.common.base.p.a();
                return this;
            }
            this.information.statuses = com.google.common.base.p.e(list);
            return this;
        }

        @JsonProperty("waitMinutes")
        public Builder waitMinutes(Integer num) {
            if (num == null || num.intValue() < 0) {
                this.information.postedWaitMinutes = com.google.common.base.p.a();
                return this;
            }
            this.information.postedWaitMinutes = com.google.common.base.p.e(num);
            return this;
        }
    }

    private static class FastPassInformation implements Serializable {
        private static final long serialVersionUID = -8524930053482579044L;
        private boolean available;
        private com.google.common.base.p<String> endTime;
        private com.google.common.base.p<String> startTime;

        private FastPassInformation() {
            this.startTime = com.google.common.base.p.a();
            this.endTime = com.google.common.base.p.a();
        }
    }

    private static class WaitTimeInformation implements Serializable {
        private static final long serialVersionUID = 3621487480300244153L;
        private String alternateId;
        private FastPassInformation fastPass;
        private com.google.common.base.p<Integer> postedWaitMinutes;
        private com.google.common.base.p<String> rollUpStatus;
        private com.google.common.base.p<String> rollUpWaitTimeMessage;
        private boolean singleRider;
        private String status;
        private com.google.common.base.p<List<WaitTimeStatus>> statuses;

        private WaitTimeInformation() {
            this.postedWaitMinutes = com.google.common.base.p.a();
            this.rollUpStatus = com.google.common.base.p.a();
            this.rollUpWaitTimeMessage = com.google.common.base.p.a();
            this.statuses = com.google.common.base.p.a();
        }
    }

    public String getAlternateId() {
        return this.waitTime.alternateId;
    }

    public String getDisplayableWaitTime() {
        return isDisplayable() ? Integer.toString(((Integer) getWaitTime().c()).intValue()) : "";
    }

    public String getFacilityId() {
        return this.id;
    }

    public String getFastPassEnd() {
        return isFastPassAvailable() ? (String) this.waitTime.fastPass.endTime.g("") : "";
    }

    public String getFastPassStart() {
        return isFastPassAvailable() ? (String) this.waitTime.fastPass.startTime.g("") : "";
    }

    public String getRollUpStatus() {
        WaitTimeInformation waitTimeInformation = this.waitTime;
        return waitTimeInformation != null ? (String) waitTimeInformation.rollUpStatus.g("") : "";
    }

    public String getRollUpWaitTimeMessage() {
        WaitTimeInformation waitTimeInformation = this.waitTime;
        return waitTimeInformation != null ? (String) waitTimeInformation.rollUpWaitTimeMessage.g("") : "";
    }

    public com.google.common.base.p<List<WaitTimeStatus>> getStatuses() {
        WaitTimeInformation waitTimeInformation = this.waitTime;
        return waitTimeInformation != null ? waitTimeInformation.statuses : com.google.common.base.p.a();
    }

    public com.google.common.base.p<Integer> getWaitTime() {
        WaitTimeInformation waitTimeInformation = this.waitTime;
        return waitTimeInformation != null ? waitTimeInformation.postedWaitMinutes : com.google.common.base.p.a();
    }

    public boolean isCapacity() {
        return CAPACITY.equals(this.waitTime.status);
    }

    public boolean isClosed() {
        return CLOSED_STATUS.equals(this.waitTime.status);
    }

    public boolean isComingSoon() {
        return COMING_SOON_STATUS.equals(this.waitTime.status);
    }

    public boolean isDisplayable() {
        return getWaitTime().d();
    }

    public boolean isDown() {
        return DOWN_STATUS.equals(this.waitTime.status);
    }

    public boolean isFastPassAvailable() {
        WaitTimeInformation waitTimeInformation = this.waitTime;
        return (waitTimeInformation == null || waitTimeInformation.fastPass == null || !this.waitTime.fastPass.available) ? false : true;
    }

    public boolean isFastPassStartTimeEmpty() {
        return isFastPassAvailable() && this.waitTime.fastPass.startTime.d() && ((String) this.waitTime.fastPass.startTime.c()).equals("");
    }

    public boolean isFastPassStartTimeNotAvailable() {
        return isFastPassAvailable() && FASTPASS_NOT_AVAILABLE.equalsIgnoreCase((String) this.waitTime.fastPass.startTime.h());
    }

    public boolean isOperating() {
        return OPERATING_STATUS.equals(this.waitTime.status);
    }

    public boolean isParkingLotAtCapacity() {
        return PARKING_LOT_AT_CAPACITY.equals(this.waitTime.status);
    }

    public boolean isRenewal() {
        return RENEWAL_STATUS.equals(this.waitTime.status);
    }

    public boolean isReservationOnly() {
        return RESERVATION_ONLY.equals(this.waitTime.status);
    }

    public boolean isSingleRider() {
        WaitTimeInformation waitTimeInformation = this.waitTime;
        return waitTimeInformation != null && waitTimeInformation.singleRider;
    }

    public boolean isTimesGuide() {
        return GUIDE_STATUS.equals(this.waitTime.status);
    }

    public boolean isVirtualQueue() {
        return VIRTUAL_QUEUE.equals(this.waitTime.status);
    }

    public String toString() {
        return com.google.common.base.m.c(this).d("FacilityId", getFacilityId()).d("Status", this.waitTime.status).d("WaitTime", getWaitTime()).d("DisplayableWaitTime", getDisplayableWaitTime()).toString();
    }

    private WaitTimeInfo(Builder builder) {
        this.id = builder.id;
        this.waitTime = builder.information;
    }
}
