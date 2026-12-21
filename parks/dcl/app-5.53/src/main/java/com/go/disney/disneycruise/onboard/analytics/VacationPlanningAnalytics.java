package com.go.disney.disneycruise.onboard.analytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public VacationPlanningAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackFinderDetailsState(String venueName, String venueArea, String tabName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("decknumber", venueArea).addContextData("page.detailname", venueName).addContextData("entity.type", tabName).trackState(String.format("content/finder/detail/%s", AnalyticsConstants.VACATION_PLANNING_STATE));
    }

    public void trackDismissAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.VACATION_PLANNING_CONTEXT).trackAction("Dismiss");
    }

    public void trackBackButtonAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.VACATION_PLANNING_CONTEXT).trackAction("Back");
    }

    public void trackNextVacationImageAction(String imagePosition, String entityType) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.VACATION_PLANNING_CONTEXT).addContextData("entity.type", entityType).trackAction(AnalyticsConstants.VACATION_PLANNING_NEXT_IMAGE_ACTION + imagePosition);
    }

    public void trackReservePlaceholderAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.NEXT_DISNEY_VACATION_CATEGORY_CONTEXT).trackAction("ReservePlaceholder");
    }

    public void trackGetDetailsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.NEXT_DISNEY_VACATION_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.GET_DETAILS);
    }

    public void trackViewMoreAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.NEXT_DISNEY_VACATION_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.VIEW_MORE);
    }

    public void trackWhatIsFutureCruiseAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.WHAT_IS_FUTURE_CRUISE_PLACEHOLDER);
    }

    public void trackOneStateRoomAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.ONE_STATE_ROOM);
    }

    public void trackTwoStateRoomsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.TWO_STATE_ROOMS);
    }

    public void trackDismissFutureCruiseAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction("Dismiss");
    }

    public void trackYourNextCruiseState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackState(String.format("content/finder/detail/%s", AnalyticsConstants.YOUR_NEXT_CRUISE_STATE));
    }

    public void trackEmailEntryState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackState(String.format("content/finder/detail/%s", AnalyticsConstants.EMAIL_ENTRY_STATE));
    }

    public void trackNextAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.NEXT);
    }

    public void trackBackBookingFlowAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction("Back");
    }

    public void trackTravelAgentState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackState(String.format("content/finder/detail/%s", AnalyticsConstants.TRAVEL_AGENT_STATE));
    }

    public void trackYesAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.YES);
    }

    public void trackNoAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.NO);
    }

    public void trackYesProceedAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.YES_PROCEED);
    }

    public void trackNoProceedAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.NO_PROCEED);
    }

    public void trackDepositPaymentState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackState(String.format("content/finder/detail/%s", AnalyticsConstants.DEPOSIT_PAYMENT_STATE));
    }

    public void trackAnotherCardAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.ANOTHER_CARD);
    }

    public void trackResetAccountPINAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.RESET_ACCOUNT_PIN);
    }

    public void trackTermsAndConditionsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.TERMS_AND_CONDITIONS);
    }

    public void trackPayDepositAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PAY_DEPOSIT);
    }

    public void trackUserAlertAction(String message) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).addContextData(AnalyticsConstants.ALERT_MESSAGE, message).trackAction(AnalyticsConstants.USER_ALERT_ACTION);
    }

    public void trackCancelAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackAction(AnalyticsConstants.CANCEL);
    }

    public void trackOKAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackAction(AnalyticsConstants.OK);
    }

    public void trackAnotherCardState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", AnalyticsConstants.FUTURE_CRUISE).trackState(String.format("content/finder/detail/%s", AnalyticsConstants.ANOTHER_CARD_STATE));
    }

    public void trackPaymentPendingAction(int numberOfRooms, int totalPrice) {
        String str;
        if (numberOfRooms > 1) {
            str = AnalyticsConstants.FUTURE_CRUISE_TWO_STATE_ROOMS;
        } else {
            str = AnalyticsConstants.FUTURE_CRUISE_ONE_STATE_ROOM;
        }
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FUTURE_CRUISE_CATEGORY_CONTEXT).addContextData(AnalyticsConstants.FUTURE_CRUISE_SELF_SERVICE_TYPE).addContextData("Selfservice.completed", "1").addContextData(AnalyticsConstants.FUTURE_CRUISE_PRODUCTS).addContextData(AnalyticsConstants.PLACEHOLDER_BOOKING, "1").addContextData(AnalyticsConstants.FUTURE_CRUISE_STATE_ROOMS, String.valueOf(numberOfRooms)).addContextData("price", String.valueOf(totalPrice)).addContextData(AnalyticsConstants.FUTURE_CRUISE_STORE).addContextData(AnalyticsConstants.PAGE_VARIANT, str).trackAction(AnalyticsConstants.PAYMENT_PENDING);
    }
}
