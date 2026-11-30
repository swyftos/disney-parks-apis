package com.go.disney.disneycruise.chat.presentation.activities;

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

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity, com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((ChatComponentProvider) getApplication()).getChatComponent().inject(this);
        this.chatViewModel = (ChatViewModel) ViewModelProviders.of(this, this.chatViewModelFactory).get(ChatViewModel.class);
        checkPushNotificationsTapped();
        setForAuthenticatedUserOnly(true);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.OnInteractionListener
    public void onDetailIconClicked(String chatId, boolean groupChat) {
        trackDetailsIconPressedAction();
        Intent intent = new Intent(this, (Class<?>) ChatContactDetailsActivity.class);
        intent.putExtra("conversationType", (groupChat ? Message.Type.groupchat : Message.Type.chat).name());
        intent.putExtra("chatId", chatId);
        startSecondLevelActivity(intent);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment.OnInteractionListener
    public void onAddContactsClicked() {
        startSecondLevelActivity(new Intent(this, (Class<?>) ChatAddContactsActivity.class));
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        trackChatActivityDismissedAction();
        super.onDismissButtonPressed();
    }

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
