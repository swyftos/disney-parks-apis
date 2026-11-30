package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class FacilityPickUpTimeRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final FacilityPickUpTimeCopyModel copyModel;
    private final boolean isArrivalWindowEnabled;
    private final Date pickUpEndTime;
    private final Date pickUpStartTime;

    public static class Builder {
        private FacilityPickUpTimeCopyModel copyModel;
        private boolean isArrivalWindowEnabled;
        private Date pickUpEndTime;
        private Date pickUpStartTime;

        public FacilityPickUpTimeRecyclerModel build() {
            return new FacilityPickUpTimeRecyclerModel(this);
        }

        public Builder setArrivalWindowEnabled(boolean z) {
            this.isArrivalWindowEnabled = z;
            return this;
        }

        public Builder setCopyModel(FacilityPickUpTimeCopyModel facilityPickUpTimeCopyModel) {
            this.copyModel = facilityPickUpTimeCopyModel;
            return this;
        }

        public Builder setPickUpEndTime(Date date) {
            this.pickUpEndTime = date;
            return this;
        }

        public Builder setPickUpStartTime(Date date) {
            this.pickUpStartTime = date;
            return this;
        }
    }

    FacilityPickUpTimeRecyclerModel(Builder builder) {
        this.pickUpStartTime = builder.pickUpStartTime;
        this.pickUpEndTime = builder.pickUpEndTime;
        this.isArrivalWindowEnabled = builder.isArrivalWindowEnabled;
        this.copyModel = builder.copyModel;
    }

    public FacilityPickUpTimeCopyModel getCopyModel() {
        return this.copyModel;
    }

    public Date getPickUpEndTime() {
        return this.pickUpEndTime;
    }

    public Date getPickUpStartTime() {
        return this.pickUpStartTime;
    }

    public int getViewType() {
        return OPPAdapterConstants.OPP_FACILITY_PICK_UP_TIME_HEADER_VIEW_TYPE;
    }

    public boolean isArrivalWindowEnabled() {
        return this.isArrivalWindowEnabled;
    }
}
