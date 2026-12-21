package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.go.disney.disneycruise.chat.analytics.ChatContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.vo.Resource;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class ChatContactDetailViewModel extends ChatBaseViewModel {
    public static final String TAG = "ChatContactDetailViewModel";
    private AcceptanceServiceManager acceptanceServiceManager;
    private final MutableLiveData<Resource<Object>> blockUserResultLiveData;
    private ChatContactDetailsAnalytics chatContactDetailsAnalytics;
    private LiveData<ChatContact> chatContactLiveData;
    private final MutableLiveData<String> chatIdInput;
    private LiveData<List<ChatItemMessage>> chatMessagesLiveData;
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private ChildPermissionManager childPermissionManager;
    private final ContactRepository contactRepository;
    private MediatorLiveData<Resource<Object>> deactivateUserLiveData;
    private LiveData<Resource<Object>> deactivateUserResourceLiveData;
    private final Executor executor;
    private LiveData<Boolean> isAbleToDeactivate;
    private final ChatMessageRepository messageRepository;
    private MinorPermissionsSettings minorPermissionsSettings;
    private final LiveData<Resource<Object>> newPinLiveData;
    private NotificationsSettings notificationsSettings;
    private final MutableLiveData<Boolean> requestNewPinLiveData;
    private final RosterManager rosterManager;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final MutableLiveData<Resource<Object>> unblockUserResultLiveData;

    public ChatContactDetailViewModel(final ContactRepository contactRepository, final ChatMessageRepository messageRepository, final ShipConnectivityLiveData shipConnectivityLiveData, final RosterManager rosterManager, final Executor executor, final NotificationsSettings notificationsSettings, final ChatMetricsAnalytics chatMetricsAnalytics, final AcceptanceServiceManager acceptanceServiceManager, final ChildPermissionManager childPermissionManager, final MinorPermissionsSettings minorPermissionsSettings, final ChatContactDetailsAnalytics chatContactDetailsAnalytics) {
        this.contactRepository = contactRepository;
        this.messageRepository = messageRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.rosterManager = rosterManager;
        this.executor = executor;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.chatIdInput = mutableLiveData;
        this.blockUserResultLiveData = new MutableLiveData<>();
        this.unblockUserResultLiveData = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.requestNewPinLiveData = mutableLiveData2;
        this.deactivateUserLiveData = new MediatorLiveData<>();
        this.notificationsSettings = notificationsSettings;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionManager = childPermissionManager;
        this.minorPermissionsSettings = minorPermissionsSettings;
        this.chatContactDetailsAnalytics = chatContactDetailsAnalytics;
        Objects.requireNonNull(contactRepository);
        this.chatContactLiveData = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return contactRepository.getChatContactByChatId((String) obj);
            }
        });
        Objects.requireNonNull(messageRepository);
        this.chatMessagesLiveData = Transformations.switchMap(mutableLiveData, new ChatContactDetailViewModel$$ExternalSyntheticLambda1(messageRepository));
        this.isAbleToDeactivate = Transformations.switchMap(this.chatContactLiveData, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                ChatContact chatContact = (ChatContact) obj;
                return contactRepository.isAbleToDeactivate(chatContact != null ? chatContact.getContactId() : "");
            }
        });
        this.newPinLiveData = Transformations.switchMap(mutableLiveData2, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$1(contactRepository, (Boolean) obj);
            }
        });
        setBaseContactRepository(contactRepository);
        getMinorContactList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$1(ContactRepository contactRepository, Boolean bool) {
        ChatContact chatContact = (ChatContact) this.chatContactLiveData.getValue();
        return contactRepository.requestNewGuestPin(chatContact.getContactId(), chatContact.getGuestId());
    }

    public void setChatId(String chatId) {
        this.chatIdInput.setValue(chatId);
    }

    public LiveData<ChatContact> getChatContactLiveData() {
        return this.chatContactLiveData;
    }

    public LiveData<List<ChatItemMessage>> getChatMessagesLiveData() {
        return this.chatMessagesLiveData;
    }

    public ShipConnectivityLiveData getShipConnectivityLiveData() {
        return this.shipConnectivityLiveData;
    }

    public void editContactNickname(final String nickname) {
        final ChatContact chatContact = (ChatContact) this.chatContactLiveData.getValue();
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$editContactNickname$2(chatContact, nickname);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$editContactNickname$2(ChatContact chatContact, String str) {
        this.contactRepository.updateContactNickName(chatContact.getContactId(), str, true, null);
    }

    public void clearMessages() {
        if (this.chatIdInput.getValue() != null) {
            this.messageRepository.deleteAllMessagesFromChat((String) this.chatIdInput.getValue());
        }
    }

    public void blockContact() {
        if (this.chatIdInput.getValue() != null) {
            this.executor.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda5
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
                @Override // java.lang.Runnable
                public final void run() throws SmackException.NotConnectedException, SmackException.NoResponseException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
                    this.f$0.lambda$blockContact$3();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    public /* synthetic */ void lambda$blockContact$3() throws SmackException.NotConnectedException, SmackException.NoResponseException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        try {
            this.rosterManager.blockContact((String) this.chatIdInput.getValue());
            this.blockUserResultLiveData.postValue(Resource.success(null));
        } catch (InterruptedException | SmackException.NotLoggedInException | XMPPException.XMPPErrorException | SmackException.NotConnectedException | SmackException.NoResponseException e) {
            LogInstrumentation.d(TAG, "Exception blocking contact: " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            this.blockUserResultLiveData.postValue(Resource.error(null, null));
        }
    }

    public void unblockContact() {
        if (this.chatIdInput.getValue() != null) {
            this.executor.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda4
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
                /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
                @Override // java.lang.Runnable
                public final void run() throws SmackException.NotConnectedException, SmackException.NoResponseException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
                    this.f$0.lambda$unblockContact$4();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    public /* synthetic */ void lambda$unblockContact$4() throws SmackException.NotConnectedException, SmackException.NoResponseException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        try {
            this.rosterManager.unblockContact((String) this.chatIdInput.getValue());
            this.unblockUserResultLiveData.postValue(Resource.success(null));
        } catch (InterruptedException | SmackException.NotLoggedInException | XMPPException.XMPPErrorException | SmackException.NotConnectedException | SmackException.NoResponseException e) {
            LogInstrumentation.d(TAG, "Exception unblocking contact: " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            this.unblockUserResultLiveData.postValue(Resource.error(null, null));
        }
    }

    public void deactivateGuest() {
        ChatContact chatContact = (ChatContact) this.chatContactLiveData.getValue();
        if (chatContact.getStatusAsAccountStatus() != AccountStatus.DEACTIVATED) {
            this.deactivateUserLiveData.removeSource(this.deactivateUserResourceLiveData);
            LiveData<Resource<Object>> liveDataDeactivateGuest = this.contactRepository.deactivateGuest(chatContact.getContactId(), chatContact.getGuestId());
            this.deactivateUserResourceLiveData = liveDataDeactivateGuest;
            this.deactivateUserLiveData.addSource(liveDataDeactivateGuest, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModel$$ExternalSyntheticLambda7
                public final void onChanged(Object obj) {
                    this.f$0.lambda$deactivateGuest$5((Resource) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deactivateGuest$5(Resource resource) {
        this.deactivateUserLiveData.setValue(resource);
    }

    public void requestNewGuestPin() {
        if (((ChatContact) this.chatContactLiveData.getValue()).getStatusAsAccountStatus() == AccountStatus.DEACTIVATED) {
            this.requestNewPinLiveData.setValue(Boolean.TRUE);
        }
    }

    public LiveData<Boolean> isAbleToDeactivateLiveData() {
        return this.isAbleToDeactivate;
    }

    public LiveData<Resource<Object>> getNewPinLiveData() {
        return this.newPinLiveData;
    }

    public LiveData<Resource<Object>> getDeactivateUserLiveData() {
        return this.deactivateUserLiveData;
    }

    public NotificationsSettings getNotificationsSettings() {
        return this.notificationsSettings;
    }

    public void getAcceptance() {
        setChildPermissionProcessViewState(ChildPermissionProcessViewState.Loading.INSTANCE);
        getUserAcceptance(this.acceptanceServiceManager, this.childPermissionManager);
    }

    public void getFeatureMinorEnabled() {
        if (this.minorPermissionsSettings.isMinorPermissionFeatureEnabled()) {
            setChildPermissionProcessViewState(ChildPermissionProcessViewState.FeatureEnabled.INSTANCE);
        } else {
            setChildPermissionProcessViewState(ChildPermissionProcessViewState.FeatureDisabled.INSTANCE);
        }
    }

    public void trackState() {
        this.chatContactDetailsAnalytics.trackState();
    }

    public void trackActionForEditName() {
        this.chatContactDetailsAnalytics.trackActionForEditName();
    }

    public void trackActionForBlockContact() {
        this.chatContactDetailsAnalytics.trackActionForBlockContact();
    }

    public void trackActionForUnBlockContact() {
        this.chatContactDetailsAnalytics.trackActionForUnBlockContact();
    }

    public void trackActionForConfirmBlockContact() {
        this.chatContactDetailsAnalytics.trackActionForConfirmBlockContact();
    }

    public void trackActionForCancelBlockContact() {
        this.chatContactDetailsAnalytics.trackActionForCancelBlockContact();
    }

    public void trackActionForActivateContact() {
        this.chatContactDetailsAnalytics.trackActionForActivateContact();
    }

    public void trackActionForDeActivateContact() {
        this.chatContactDetailsAnalytics.trackActionForDeActivateContact();
    }

    public void trackActionForConfirmDeActivateContact() {
        this.chatContactDetailsAnalytics.trackActionForConfirmDeActivateContact();
    }

    public void trackActionForCancelDeActivateContact() {
        this.chatContactDetailsAnalytics.trackActionForCancelDeActivateContact();
    }

    public void trackActionForRequestNewPin() {
        this.chatContactDetailsAnalytics.trackActionForRequestNewPin();
    }

    public void trackActionForClearMessage() {
        this.chatContactDetailsAnalytics.trackActionForClearMessage();
    }

    public void trackActionForYesClearMessage() {
        this.chatContactDetailsAnalytics.trackActionForYesClearMessage();
    }

    public void trackActionForNoClearMessage() {
        this.chatContactDetailsAnalytics.trackActionForNoClearMessage();
    }
}
