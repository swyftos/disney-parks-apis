package com.disney.cruise.disneycruise.feature.futurecruise.vo;

import com.disney.cruise.disneycruise.model.PositionInLine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class RemoveFromQueueResource {
    public final PositionInLine data;
    public final Status status;

    public enum Status {
        SUCCESS,
        ERROR,
        LOADING,
        ALERT_CAN_REJOIN_NOW,
        ALERT_CAN_REJOIN_LATER,
        ALERT_CANNOT_REJOIN
    }

    private RemoveFromQueueResource(Status status, PositionInLine data) {
        this.status = status;
        this.data = data;
    }

    public static RemoveFromQueueResource success() {
        return new RemoveFromQueueResource(Status.SUCCESS, null);
    }

    public static RemoveFromQueueResource error(PositionInLine positionInLine) {
        return new RemoveFromQueueResource(Status.ERROR, positionInLine);
    }

    public static RemoveFromQueueResource loading() {
        return new RemoveFromQueueResource(Status.LOADING, null);
    }

    public static RemoveFromQueueResource alertCanRejoinNow() {
        return new RemoveFromQueueResource(Status.ALERT_CAN_REJOIN_NOW, null);
    }

    public static RemoveFromQueueResource alertCanRejoinLater() {
        return new RemoveFromQueueResource(Status.ALERT_CAN_REJOIN_LATER, null);
    }

    public static RemoveFromQueueResource alertCannotRejoin() {
        return new RemoveFromQueueResource(Status.ALERT_CANNOT_REJOIN, null);
    }
}
