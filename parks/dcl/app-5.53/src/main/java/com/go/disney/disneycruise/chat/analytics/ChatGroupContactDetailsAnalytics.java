package com.go.disney.disneycruise.chat.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGroupContactDetailsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/chat/analytics/ChatGroupContactDetailsAnalytics;", "", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackState", "", "trackActionForLeaveGroup", "trackActionForRejoinGroup", "trackActionForConfirmLeaveGroup", "trackActionForCancelLeaveGroup", "trackActionForClearMessage", "trackActionForYesClearMessage", "trackActionForNoClearMessage", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatGroupContactDetailsAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public ChatGroupContactDetailsAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public final void trackState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("tools/chat/groupdetails");
    }

    public final void trackActionForLeaveGroup() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction("LeaveGroup");
    }

    public final void trackActionForRejoinGroup() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction("RejoinGroup");
    }

    public final void trackActionForConfirmLeaveGroup() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction(AnalyticsConstants.CONFIRM_LEAVE_GROUP);
    }

    public final void trackActionForCancelLeaveGroup() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction(AnalyticsConstants.CANCEL_LEAVE_GROUP);
    }

    public final void trackActionForClearMessage() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction("ClearMessage");
    }

    public final void trackActionForYesClearMessage() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction("YesClear");
    }

    public final void trackActionForNoClearMessage() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", AnalyticsConstants.GROUP_DETAILS).trackAction("NoClear");
    }
}
