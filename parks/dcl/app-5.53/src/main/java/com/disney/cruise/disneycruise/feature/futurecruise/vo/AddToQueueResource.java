package com.disney.cruise.disneycruise.feature.futurecruise.vo;

import com.disney.cruise.disneycruise.model.PositionInLine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AddToQueueResource {
    public final PositionInLine data;
    public final Status status;

    public enum Status {
        SUCCESS,
        ERROR_GUEST_NOT_ELIGIBLE,
        ERROR_PLANNING_DESK_CLOSED,
        ERROR_OTHER,
        LOADING
    }

    private AddToQueueResource(Status status, PositionInLine data) {
        this.status = status;
        this.data = data;
    }

    public static AddToQueueResource success(PositionInLine positionInLine) {
        return new AddToQueueResource(Status.SUCCESS, positionInLine);
    }

    public static AddToQueueResource errorGuestNotEligible() {
        return new AddToQueueResource(Status.ERROR_GUEST_NOT_ELIGIBLE, null);
    }

    public static AddToQueueResource errorPlanningDeskClosed() {
        return new AddToQueueResource(Status.ERROR_PLANNING_DESK_CLOSED, null);
    }

    public static AddToQueueResource errorOther() {
        return new AddToQueueResource(Status.ERROR_OTHER, null);
    }

    public static AddToQueueResource loading() {
        return new AddToQueueResource(Status.LOADING, null);
    }
}
