package com.disney.cruise.disneycruise.feature.futurecruise.vo;

import com.disney.cruise.disneycruise.model.PositionInLine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
