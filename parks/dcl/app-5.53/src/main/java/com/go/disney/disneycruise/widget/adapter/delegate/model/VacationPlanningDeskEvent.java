package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningDeskEvent {
    public final VacationPlanningDesk data;
    public final Status status;

    public enum Status {
        LOADING,
        LINE_ME_UP,
        POSITION_IN_LINE,
        REMOVE_FROM_QUEUE_CONFIRMATION,
        GUEST_NOT_AUTHENTICATED,
        ERROR
    }

    private VacationPlanningDeskEvent(Status status, VacationPlanningDesk vacationPlanningDesk) {
        this.status = status;
        this.data = vacationPlanningDesk;
    }

    public static VacationPlanningDeskEvent loading(VacationPlanningDesk vacationPlanningDesk) {
        return new VacationPlanningDeskEvent(Status.LOADING, vacationPlanningDesk);
    }

    public static VacationPlanningDeskEvent lineMeUp(VacationPlanningDesk vacationPlanningDesk) {
        return new VacationPlanningDeskEvent(Status.LINE_ME_UP, vacationPlanningDesk);
    }

    public static VacationPlanningDeskEvent positionInLine(VacationPlanningDesk vacationPlanningDesk) {
        return new VacationPlanningDeskEvent(Status.POSITION_IN_LINE, vacationPlanningDesk);
    }
}
