package com.disney.cruise.disneycruise.feature.futurecruise.vo;

import com.disney.cruise.disneycruise.model.PositionInLine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
