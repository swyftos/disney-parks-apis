package com.go.disney.disneycruise.chat.presentation.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.PushNotificationsAnalytics;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModelFactory;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.remote.MessageStatus;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatActivity extends DclChatActivity implements ChatFragment.OnInteractionListener {

    @Inject
    ChatAnalytics chatAnalytics;
    private ChatViewModel chatViewModel;

    @Inject
    ChatViewModelFactory chatViewModelFactory;

    @Inject
    GuestData guestData;

    @Inject
    PushNotificationsAnalytics pushNotificationsAnalytics;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity, com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((ChatComponentProvider) getApplication()).getChatComponent().inject(this);
        this.chatViewModel = (ChatViewModel) ViewModelProviders.of(this, this.chatViewModelFactory).get(ChatViewModel.class);
        checkPushNotificationsTapped();
        setForAuthenticatedUserOnly(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.OnInteractionListener
    public void onDetailIconClicked(String chatId, boolean groupChat) {
        trackDetailsIconPressedAction();
        Intent intent = new Intent((Context) this, (Class<?>) ChatContactDetailsActivity.class);
        intent.putExtra("conversationType", (groupChat ? Message.Type.groupchat : Message.Type.chat).name());
        intent.putExtra("chatId", chatId);
        startSecondLevelActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.OnInteractionListener
    public void onAddContactsClicked() {
        startSecondLevelActivity(new Intent((Context) this, (Class<?>) ChatAddContactsActivity.class));
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        trackChatActivityDismissedAction();
        super.onDismissButtonPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void checkPushNotificationsTapped() {
        if (getIntent().getExtras() == null || !getIntent().getExtras().getBoolean(AnalyticsConstants.CHAT_PUSH_ACTION)) {
            return;
        }
        this.pushNotificationsAnalytics.trackPushNotificationsTapped();
        String string = getIntent().getExtras().getString("messageId");
        if (string != null) {
            this.chatViewModel.trackPushNotification(this.guestData.getChatNumber(), string, MessageStatus.PN_TAPPED);
        }
    }

    private void trackDetailsIconPressedAction() {
        this.chatAnalytics.trackDetailsIconPressed();
    }

    private void trackChatActivityDismissedAction() {
        this.chatAnalytics.trackChatActivityDismissed();
    }
}
