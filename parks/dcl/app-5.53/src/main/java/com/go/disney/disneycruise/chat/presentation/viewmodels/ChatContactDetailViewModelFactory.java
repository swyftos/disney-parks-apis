package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.analytics.ChatContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactDetailViewModelFactory implements ViewModelProvider.Factory {
    private AcceptanceServiceManager acceptanceServiceManager;
    private ChatContactDetailsAnalytics chatContactDetailsAnalytics;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private ChildPermissionManager childPermissionManager;
    private final ContactRepository contactRepository;
    private final Executor executor;
    private final ChatMessageRepository messageRepository;
    private MinorPermissionsSettings minorPermissionsSettings;
    private final NotificationsSettings notificationsSettings;
    private final RosterManager rosterManager;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    @Inject
    public ChatContactDetailViewModelFactory(ContactRepository contactRepository, ChatMessageRepository messageRepository, ShipConnectivityLiveData shipConnectivityLiveData, RosterManager rosterManager, Executor executor, NotificationsSettings notificationsSettings, ChatMetricsAnalytics chatMetricsAnalytics, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionManager childPermissionManager, MinorPermissionsSettings minorPermissionsSettings, ChatContactDetailsAnalytics chatContactDetailsAnalytics) {
        this.contactRepository = contactRepository;
        this.messageRepository = messageRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.rosterManager = rosterManager;
        this.executor = executor;
        this.notificationsSettings = notificationsSettings;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionManager = childPermissionManager;
        this.minorPermissionsSettings = minorPermissionsSettings;
        this.chatContactDetailsAnalytics = chatContactDetailsAnalytics;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(ChatContactDetailViewModel.class)) {
            return new ChatContactDetailViewModel(this.contactRepository, this.messageRepository, this.shipConnectivityLiveData, this.rosterManager, this.executor, this.notificationsSettings, this.chatMetricsAnalytics, this.acceptanceServiceManager, this.childPermissionManager, this.minorPermissionsSettings, this.chatContactDetailsAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
