package com.disney.cruise.disneycruise.feature.futurecruise.vo;

import com.disney.cruise.disneycruise.model.PositionInLine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class CheckPositionInQueueResource {
    public final PositionInLine data;
    public final Status status;

    public enum Status {
        SUCCESS_GUEST_POSITION_IN_QUEUE,
        SUCCESS_GUEST_NOT_IN_QUEUE,
        ERROR
    }

    private CheckPositionInQueueResource(Status status, PositionInLine data) {
        this.status = status;
        this.data = data;
    }

    public static CheckPositionInQueueResource successGuestPositionInQueue(PositionInLine positionInLine) {
        return new CheckPositionInQueueResource(Status.SUCCESS_GUEST_POSITION_IN_QUEUE, positionInLine);
    }

    public static CheckPositionInQueueResource successGuestNotInQueue() {
        return new CheckPositionInQueueResource(Status.SUCCESS_GUEST_NOT_IN_QUEUE, null);
    }

    public static CheckPositionInQueueResource error() {
        return new CheckPositionInQueueResource(Status.ERROR, null);
    }
}
