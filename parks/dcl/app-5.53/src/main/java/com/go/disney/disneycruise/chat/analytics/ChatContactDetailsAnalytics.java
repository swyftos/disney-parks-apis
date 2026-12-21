package com.go.disney.disneycruise.chat.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatContactDetailsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/chat/analytics/ChatContactDetailsAnalytics;", "", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackState", "", "trackActionForEditName", "trackActionForBlockContact", "trackActionForUnBlockContact", "trackActionForConfirmBlockContact", "trackActionForCancelBlockContact", "trackActionForActivateContact", "trackActionForDeActivateContact", "trackActionForConfirmDeActivateContact", "trackActionForCancelDeActivateContact", "trackActionForRequestNewPin", "trackActionForClearMessage", "trackActionForYesClearMessage", "trackActionForNoClearMessage", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatContactDetailsAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public ChatContactDetailsAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public final void trackState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("tools/chat/contactdetails");
    }

    public final void trackActionForEditName() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "Profile").trackAction("NameChange");
    }

    public final void trackActionForBlockContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction("BlockContact");
    }

    public final void trackActionForUnBlockContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.UNBLOCK_CONTACT);
    }

    public final void trackActionForConfirmBlockContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.CONFIRM_BLOCK_CONTACT);
    }

    public final void trackActionForCancelBlockContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.CANCEL_BLOCK_CONTACT);
    }

    public final void trackActionForActivateContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.ACTIVATE_CONTACT);
    }

    public final void trackActionForDeActivateContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.DEACTIVATE_CONTACT);
    }

    public final void trackActionForConfirmDeActivateContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.CONFIRM_DEACTIVATE_CONTACT);
    }

    public final void trackActionForCancelDeActivateContact() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.CANCEL_DEACTIVATE_CONTACT);
    }

    public final void trackActionForRequestNewPin() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction(AnalyticsConstants.REQUEST_NEW_PIN);
    }

    public final void trackActionForClearMessage() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction("ClearMessage");
    }

    public final void trackActionForYesClearMessage() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction("YesClear");
    }

    public final void trackActionForNoClearMessage() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("link.category=", "ContactDetails").trackAction("NoClear");
    }
}
