package com.go.disney.disneycruise.chat.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import disney.com.stickies.lib.EmoMain;
import disney.com.stickies.lib.beans.Emo;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public ChatAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackPreferenceCenterTapAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction("CommunicationPreferences");
    }

    public void trackChatFragmentState(boolean isSystemChat, int partySize, String workgroupName, boolean inputTextEnabled) {
        if (workgroupName != null) {
            if (inputTextEnabled) {
                this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(String.format(AnalyticsConstants.CHAT_QUEUE_VIEW_INVITATION_STATE_FORMAT, workgroupName));
                return;
            } else {
                this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(String.format(AnalyticsConstants.CHAT_QUEUE_DISABLED_VIEW_INVITATION_STATE_FORMAT, workgroupName));
                return;
            }
        }
        if (partySize == 0) {
            return;
        }
        if (isSystemChat) {
            this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.CHAT_SERVICE_STATE);
        } else if (partySize == 1) {
            this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.TOTAL_PARTYSIZE, String.valueOf(partySize)).trackState(AnalyticsConstants.CHAT_SINGLE_STATE);
        } else {
            this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.TOTAL_PARTYSIZE, String.valueOf(partySize)).trackState(AnalyticsConstants.CHAT_GROUP_STATE);
        }
    }

    public void trackDetailsIconPressed() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.CHAT_DETAILS_ACTION);
    }

    public void trackChatActivityDismissed() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction("Dismiss");
    }

    public void trackMessageReceived(String chatType) {
        String str;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT);
        if (chatType.equals("groupchat")) {
            str = AnalyticsConstants.CHAT_RECEIVE_GROUP_ACTION;
        } else {
            str = AnalyticsConstants.CHAT_RECEIVE_SINGLE_ACTION;
        }
        analyticsBuilderAddContextData.trackAction(str);
    }

    public void trackEmojiKeyboardOpened() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.CHAT_EMOTICON_KEYBOARD_ACTION);
    }

    public void trackMessageSent(String str, String str2, String str3) {
        String strSubstring;
        String str4;
        boolean zHasEmosInCharSequence = EmoMain.hasEmosInCharSequence(str);
        StringBuilder sb = new StringBuilder();
        if (!zHasEmosInCharSequence) {
            strSubstring = "";
        } else {
            for (Emo emo : EmoMain.findEmosInCharSequence(str)) {
                sb.append(emo.getCategory().getName());
                sb.append(":");
                sb.append(emo.getName());
                sb.append(Constants.SEMICOLON);
            }
            strSubstring = sb.substring(0, sb.length() - 1);
        }
        if (str3 != null) {
            str4 = String.format(AnalyticsConstants.SEND_QUEUE_CHAT_MESSAGE_ACTION_FORMAT, str3);
        } else if (str2.equals("groupchat")) {
            str4 = AnalyticsConstants.CHAT_SEND_GROUP_ACTION;
        } else {
            str4 = AnalyticsConstants.CHAT_SEND_SINGLE_ACTION;
        }
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData(AnalyticsConstants.EMOTICON_USAGE, String.valueOf(zHasEmosInCharSequence ? 1 : 0)).addContextData(AnalyticsConstants.EMOTICON_NAME, strSubstring).trackAction(str4);
    }

    public void trackSendMessageFailedAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData(AnalyticsConstants.ALERT_MESSAGE, AnalyticsConstants.FAILED_MESSAGE_ACTION).trackAction(AnalyticsConstants.USER_ALERT);
    }

    public void trackSendMessageRetryAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.USER_ALERT_RETRY);
    }

    public void trackEditNameAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction("EditName");
    }

    public void trackChatQueueState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.CHAT_QUEUE_STATE);
    }

    public void trackChatLeftQueueState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.CHAT_LEFT_QUEUE_STATE);
    }

    public void trackQueueRemoveMeAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.REMOVE_ME_CHAT_ACTION);
    }

    public void trackQueueReturnInboxAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.RETURN_TO_INBOX_ACTION);
    }

    public void trackQueueRemoveMeConfirmationAction(String waitTime) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData("waittime", waitTime).trackAction(AnalyticsConstants.REMOVE_ME_CHAT_CONFIRM_ACTION);
    }

    public void trackQueueRemoveMeDeclineAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.REMOVE_ME_CHAT_DECLINE_ACTION);
    }

    public void trackDeskSelectionState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.DESK_SELECTION_STATE);
    }

    public void trackDeskSelectionAction(String cardTitle) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData("assetid", cardTitle).trackAction(AnalyticsConstants.DESK_SELECTION_ACTION);
    }

    public void trackDeskSelectionCtaAction(String cardTitle, String closedButtonTitle) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData("assetid", cardTitle != null ? cardTitle.replace(" ", "") : "").trackAction(closedButtonTitle != null ? closedButtonTitle.replace(" ", "") : "");
    }

    public void trackChatQueueJoinedAction(String cardTitle, String waitTime) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData("assetid", cardTitle).addContextData("waittime", waitTime).trackAction(AnalyticsConstants.CHAT_QUEUE_JOINED_ACTION);
    }

    public void trackChatLeaveQueueLoadingState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.LEAVE_QUEUE_LOADING_STATE);
    }

    public void trackChatEnterQueueLoadingState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.ENTER_QUEUE_LOADING_STATE);
    }

    public void trackVirtualGuestServicesAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.GUEST_SERVICES_CHAT_CTA_ACTION);
    }

    public void trackChatNowAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.CHAT_NOW_ACTION);
    }

    public void trackChatMessagesTabState(String state, String totalMessages) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").addContextData(AnalyticsConstants.TOTAL_MESSAGES, totalMessages).trackState(state);
    }

    public void trackCNewChatAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.CHAT_NEWCHAT_ACTION);
    }

    public void trackClearMessagesAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction("ClearMessage");
    }

    public void trackBlockContactAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction("BlockContact");
    }

    public void trackContactDetailsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction("ContactDetails");
    }

    public void trackRejoinChatAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.REJOIN_CHAT_ACTION);
    }

    public void trackChatQueueErrorState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.CHAT_QUEUE_ERROR_STATE);
    }

    public void trackChatQueueReJoinedAction(String cardTitle, String waitTime) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHAT_LINK_CATEGORY_CONTEXT).addContextData("assetid", cardTitle).addContextData("waittime", waitTime).trackAction(AnalyticsConstants.REJOIN_CHAT_QUEUE);
    }

    public void trackRejoinChatQueueAutomaticallyAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackAction(AnalyticsConstants.REJOIN_CHAT_QUEUE_AUTOMATICALLY);
    }

    public void trackChatErrorAgeRestrictionState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "Chat").trackState(AnalyticsConstants.CHAR_ERROR_AGE_RESTRICTION_STATE);
    }
}
