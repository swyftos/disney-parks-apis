package com.go.disney.disneycruise.chat.data.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.ChatContactType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.model.ConversationContactState;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.model.MinorStateroomGuestPin;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.vo.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContactRepository {
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ContactLocalDataSource contactLocalDataSource;
    private final ContactRemoteDataSource contactRemoteDataSource;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final ShipMessagesLocalDataSource shipMessagesLocalDataSource;
    private final SmackConfigValues smackConfigValues;
    private final UserDataValues userDataValues;
    private final VoyageShipData voyageShipData;

    @Inject
    public ContactRepository(ContactLocalDataSource contactLocalDataSource, ContactRemoteDataSource contactRemoteDataSource, ShipMessagesLocalDataSource shipMessagesLocalDataSource, UserDataValues userDataValues, SmackConfigValues smackConfigValues, VoyageShipData voyageShipData, GuestData guestData, RemoteConfig remoteConfig, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.contactLocalDataSource = contactLocalDataSource;
        this.contactRemoteDataSource = contactRemoteDataSource;
        this.shipMessagesLocalDataSource = shipMessagesLocalDataSource;
        this.userDataValues = userDataValues;
        this.smackConfigValues = smackConfigValues;
        this.voyageShipData = voyageShipData;
        this.guestData = guestData;
        this.remoteConfig = remoteConfig;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public void saveContact(final Contact contact) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.ContactRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveContact$0(contact);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveContact$0(Contact contact) {
        try {
            insertContactIfNecessary(contact);
        } catch (Exception e) {
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public boolean isGroupChatConversationNotCreated(final String groupId) {
        return this.contactLocalDataSource.getChatConversation(groupId) == null;
    }

    public void saveGroupChatConversation(final List<String> localPartJIDs, final String groupId, boolean visibleForInbox) {
        this.contactLocalDataSource.saveGroupChatConversation(localPartJIDs, groupId, visibleForInbox);
    }

    public LiveData<String> getConversationTypeLiveData(String chatId) {
        return this.contactLocalDataSource.getConversationTypeLiveData(chatId);
    }

    public LiveData<List<ChatGroupContactDetails>> getGroupContactDetailsLiveData(String chatId) {
        return this.contactLocalDataSource.getGroupContactDetails(chatId);
    }

    public LiveData<Boolean> getUserGroupStatusLiveData(String chatId) {
        return this.contactLocalDataSource.getUserGroupStatusLiveData(chatId);
    }

    public LiveData<List<Contact>> getContactsLiveData() {
        return this.contactLocalDataSource.getContactsLiveData();
    }

    public LiveData<Boolean> hasMinors() {
        return this.contactLocalDataSource.hasMinors();
    }

    public LiveData<List<Contact>> getContactList(final String chatId) {
        return this.contactLocalDataSource.getContactListLiveData(chatId);
    }

    public ContactLocalDataSource getContactLocalDataSource() {
        return this.contactLocalDataSource;
    }

    public void insertContactIfNecessary(final Contact contact) {
        Contact contact2 = getContact(contact.getId());
        if (contact2 == null) {
            this.contactLocalDataSource.saveContact(contact);
            this.contactLocalDataSource.saveConversation(contact);
        } else if (this.contactLocalDataSource.getChatConversation(contact.getId()) == null) {
            this.contactLocalDataSource.saveConversation(contact2);
        }
    }

    public boolean isConversationNotCreated(final String chatId) {
        return this.contactLocalDataSource.getChatConversation(chatId) == null;
    }

    public void saveConversation(final Contact contact) {
        this.contactLocalDataSource.saveConversation(contact);
    }

    public Contact getContact(String id) {
        return this.contactLocalDataSource.getContact(id);
    }

    public List<Contact> getAllContacts() {
        return this.contactLocalDataSource.getAllContacts();
    }

    public LiveData<Resource<Object>> storeStateroomContacts() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.ContactRepository$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$storeStateroomContacts$1(mutableLiveData);
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$storeStateroomContacts$1(MutableLiveData mutableLiveData) {
        try {
            if (!CollectionsUtils.isNullOrEmpty(this.contactLocalDataSource.getStateroomContacts())) {
                mutableLiveData.postValue(Resource.success(null));
                return;
            }
            Response<List<Contact>> stateroomGuests = this.contactRemoteDataSource.getStateroomGuests();
            if (stateroomGuests.isSuccessful()) {
                List<Contact> list = (List) stateroomGuests.body();
                if (!CollectionsUtils.isNullOrEmpty(list)) {
                    this.contactLocalDataSource.saveStateRoomContact(list);
                }
                mutableLiveData.postValue(Resource.success(null));
                return;
            }
            mutableLiveData.postValue(Resource.error(stateroomGuests.message(), null));
        } catch (Exception e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            mutableLiveData.postValue(Resource.error(e.getLocalizedMessage(), null));
        }
    }

    public List<Contact> getContactsSearchResult(String input, List<String> selectedContacts) {
        if (TextUtils.isDigitsOnly(input) && input.length() == 6 && !selectedContacts.contains(input) && !this.smackConfigValues.getUserLocalpart().equals(input)) {
            ArrayList arrayList = new ArrayList();
            Contact contactById = this.contactLocalDataSource.getContactById(selectedContacts, input);
            if (contactById == null) {
                try {
                    arrayList.add((Contact) this.contactRemoteDataSource.searchRemoteContact(input).body());
                    return arrayList;
                } catch (IOException e) {
                    this.chatMetricsAnalytics.recordHandledException(e);
                    return arrayList;
                }
            }
            arrayList.add(contactById);
            return arrayList;
        }
        return this.contactLocalDataSource.getContactListByNickname(selectedContacts, input);
    }

    public void updateContactStatus(String contactId) {
        if (this.contactLocalDataSource.isContactActive(contactId).booleanValue()) {
            return;
        }
        this.contactLocalDataSource.updateContactStatus(contactId, AccountStatus.ACTIVE);
    }

    public synchronized boolean storeContact(final String localPartJid, boolean isInRoster) throws IOException {
        Contact contact = this.contactLocalDataSource.getContact(localPartJid);
        if (contact == null) {
            if (this.remoteConfig.getShipToGuestKeys().toLowerCase().contains(localPartJid)) {
                storeSystemContact(localPartJid);
                return true;
            }
            Response<Contact> responseLookupGuest = this.contactRemoteDataSource.lookupGuest(this.userDataValues.getVoyageNumber(), localPartJid);
            if (!responseLookupGuest.isSuccessful()) {
                return false;
            }
            Contact contact2 = (Contact) responseLookupGuest.body();
            contact2.setAddedToRoster(isInRoster);
            insertContactIfNecessary(contact2);
            return true;
        }
        if (this.contactLocalDataSource.getChatConversation(localPartJid) != null) {
            return false;
        }
        this.contactLocalDataSource.saveConversation(contact);
        return true;
    }

    private void storeSystemContact(String localPartJid) {
        Contact contactCreateSystemContact = this.shipMessagesLocalDataSource.createSystemContact(localPartJid);
        this.contactLocalDataSource.saveContact(contactCreateSystemContact);
        this.contactLocalDataSource.saveConversation(contactCreateSystemContact);
    }

    public synchronized void storeGroupContact(final String localPartJid) throws IOException {
        if (this.contactLocalDataSource.getContact(localPartJid) == null) {
            Response<Contact> responseLookupGuest = this.contactRemoteDataSource.lookupGuest(this.userDataValues.getVoyageNumber(), localPartJid);
            if (responseLookupGuest.isSuccessful() && responseLookupGuest.body() != null) {
                Contact contact = (Contact) responseLookupGuest.body();
                contact.setAddedToRoster(false);
                this.contactLocalDataSource.saveContact(contact);
            }
        }
    }

    public List<Contact> getNotInRosterStateroomContacts() {
        return this.contactLocalDataSource.getNotInRosterStateroomContacts();
    }

    public void executeContactStoreAndUpdateProcess(final String localPartJid, boolean isInRoster) throws IOException {
        if (storeContact(localPartJid, isInRoster)) {
            return;
        }
        this.contactLocalDataSource.updateContactRosterStatus(localPartJid, isInRoster);
    }

    public void updateContactRosterStatus(String localPartJid, boolean isInRoster) {
        this.contactLocalDataSource.updateContactRosterStatus(localPartJid, isInRoster);
    }

    public LiveData<List<ChatContact>> getChatContactListByChatId(String chatId) {
        return this.contactLocalDataSource.getChatContactListByChatId(chatId);
    }

    public LiveData<List<ChatContact>> getStateroomMinors() {
        return this.contactLocalDataSource.getStateroomMinors();
    }

    public LiveData<ConversationContactState> getConversationContactState(String chatId) {
        return this.contactLocalDataSource.getConversationState(chatId);
    }

    public LiveData<Boolean> getChatConversationStateLiveData(String chatId) {
        return this.contactLocalDataSource.getChatConversationStatusLiveData(chatId);
    }

    public LiveData<ChatContact> getChatContactByChatId(String chatId) {
        return this.contactLocalDataSource.getChatContactByChatId(chatId);
    }

    public LiveData<Boolean> hasBlockedContactsByChatIdAndChatType(String chatId, String chatType) {
        return this.contactLocalDataSource.hasBlockedContactsByChatIdAndChatType(chatId, chatType);
    }

    public LiveData<Boolean> isAbleToDeactivate(String contactId) {
        return this.contactLocalDataSource.isAbleToDeactivate(contactId);
    }

    public void updateContactNickName(final String contactId, final String nickname, final boolean localChange, final String nicknameUpdateDate) {
        this.contactLocalDataSource.updateContactNickname(contactId, nickname, localChange, nicknameUpdateDate);
    }

    public void blockContact(final String contactId) {
        this.contactLocalDataSource.updateContactBlocked(contactId, true);
    }

    public void unblockContact(final String contactId) {
        this.contactLocalDataSource.updateContactBlocked(contactId, false);
    }

    public LiveData<Resource<Object>> deactivateGuest(final String contactId, final long contactGuestId) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.contactRemoteDataSource.deactivateGuest(contactGuestId, new AnonymousClass1(contactGuestId, contactId, mutableLiveData));
        return mutableLiveData;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.repository.ContactRepository$1, reason: invalid class name */
    class AnonymousClass1 extends MegalodonCallback<MinorStateroomGuestPin> {
        final /* synthetic */ long val$contactGuestId;
        final /* synthetic */ String val$contactId;
        final /* synthetic */ MutableLiveData val$resultLiveData;

        AnonymousClass1(final long val$contactGuestId, final String val$contactId, final MutableLiveData val$resultLiveData) {
            this.val$contactGuestId = val$contactGuestId;
            this.val$contactId = val$contactId;
            this.val$resultLiveData = val$resultLiveData;
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseSuccess(MinorStateroomGuestPin minorStateroomGuestPin, boolean fromCache) {
            if (minorStateroomGuestPin.getPinGuestId() == this.val$contactGuestId) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                final String str = this.val$contactId;
                final MutableLiveData mutableLiveData = this.val$resultLiveData;
                executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.ContactRepository$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onResponseSuccess$0(str, mutableLiveData);
                    }
                });
                return;
            }
            this.val$resultLiveData.setValue(Resource.error(null, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResponseSuccess$0(String str, MutableLiveData mutableLiveData) {
            try {
                ContactRepository.this.contactLocalDataSource.updateContactStatusAndPin(str, AccountStatus.DEACTIVATED, null);
                mutableLiveData.postValue(Resource.success(null));
            } catch (Exception e) {
                ContactRepository.this.chatMetricsAnalytics.recordHandledException(e);
                mutableLiveData.postValue(Resource.error(e.getLocalizedMessage(), null));
            }
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseError(int errorCode) {
            this.val$resultLiveData.setValue(Resource.error(null, null));
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onFailure(Exception e) {
            this.val$resultLiveData.setValue(Resource.error(null, null));
        }
    }

    public LiveData<Resource<Object>> requestNewGuestPin(final String contactId, final long contactGuestId) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.contactRemoteDataSource.requestNewGuestPin(contactGuestId, new AnonymousClass2(contactGuestId, contactId, mutableLiveData));
        return mutableLiveData;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.repository.ContactRepository$2, reason: invalid class name */
    class AnonymousClass2 extends MegalodonCallback<MinorStateroomGuestPin> {
        final /* synthetic */ long val$contactGuestId;
        final /* synthetic */ String val$contactId;
        final /* synthetic */ MutableLiveData val$resultLiveData;

        AnonymousClass2(final long val$contactGuestId, final String val$contactId, final MutableLiveData val$resultLiveData) {
            this.val$contactGuestId = val$contactGuestId;
            this.val$contactId = val$contactId;
            this.val$resultLiveData = val$resultLiveData;
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseSuccess(final MinorStateroomGuestPin guestPin, boolean fromCache) {
            if (guestPin.getPinGuestId() == this.val$contactGuestId) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                final String str = this.val$contactId;
                final MutableLiveData mutableLiveData = this.val$resultLiveData;
                executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.ContactRepository$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onResponseSuccess$0(str, guestPin, mutableLiveData);
                    }
                });
                return;
            }
            this.val$resultLiveData.setValue(Resource.error(null, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResponseSuccess$0(String str, MinorStateroomGuestPin minorStateroomGuestPin, MutableLiveData mutableLiveData) {
            try {
                ContactRepository.this.contactLocalDataSource.updateContactStatusAndPin(str, AccountStatus.INACTIVE, Integer.valueOf(minorStateroomGuestPin.getPin()));
                mutableLiveData.postValue(Resource.success(null));
            } catch (Exception e) {
                ContactRepository.this.chatMetricsAnalytics.recordHandledException(e);
                mutableLiveData.postValue(Resource.error(e.getLocalizedMessage(), null));
            }
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseError(int errorCode) {
            this.val$resultLiveData.setValue(Resource.error(null, null));
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onFailure(Exception e) {
            this.val$resultLiveData.setValue(Resource.error(null, null));
        }
    }

    public void updateGuestConversationStatus(final String chatId, final boolean active) {
        this.contactLocalDataSource.updateGuestConversationStatus(chatId, active);
    }

    public LiveData<ChatConversation> getChatConversationByChatId(String chatId) {
        return this.contactLocalDataSource.getChatConversationByChatId(chatId);
    }

    public List<String> getWorkgroupChatsIds() {
        return this.contactLocalDataSource.getWorkgroupChatsIds();
    }

    public List<String> getChatGroupsIdsWithoutWorkgroups() {
        return this.contactLocalDataSource.getChatGroupsIdsWithoutWorkgroups();
    }

    public boolean isContactBlocked(final String contactId) {
        Boolean contactBlockStatus = this.contactLocalDataSource.getContactBlockStatus(contactId);
        return contactBlockStatus != null && contactBlockStatus.booleanValue();
    }

    public void updateGroupChatContactState(final String groupId, final String localPart, boolean joined) {
        this.contactLocalDataSource.updateContactConversationStatus(groupId, localPart, joined);
    }

    public void updateGroupCreationState(boolean groupCreated, String chatId) {
        this.contactLocalDataSource.updateGroupCreationState(groupCreated, chatId);
    }

    public boolean isGroupCreated(String chatId) {
        return this.contactLocalDataSource.isGroupCreated(chatId);
    }

    public LiveData<Resource<Void>> updateNickname(final String nickname) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.contactRemoteDataSource.updateNickname(this.voyageShipData.getVoyageNumber(), this.guestData.getGuestId(), nickname, new MegalodonCallback<Void>() { // from class: com.go.disney.disneycruise.chat.data.repository.ContactRepository.3
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(Void aVoid, boolean fromCache) {
                ContactRepository.this.guestData.setNickname(nickname);
                mutableLiveData.setValue(Resource.success(null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                mutableLiveData.setValue(Resource.error("Error code: " + errorCode, null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                mutableLiveData.setValue(Resource.error(e.toString(), null));
            }
        });
        return mutableLiveData;
    }

    public ChatConversation getConversationByWorkgroupId(String workgroupId) {
        return this.contactLocalDataSource.getConversationByWorkgroupId(workgroupId);
    }

    public LiveData<Boolean> getChatConversationStatusLiveDataByWorkgroupId(String workgroupId) {
        return this.contactLocalDataSource.getConversationStatusChatLiveDataByWorkgroupId(workgroupId);
    }

    public synchronized void storeWorkgroupContact(final String chatId, final String workgroupId, final String name) {
        if (this.contactLocalDataSource.getContact(chatId) == null) {
            this.contactLocalDataSource.saveContact(createWorkgroupContact(workgroupId, chatId, name));
        }
    }

    private Contact createWorkgroupContact(final String workgroupId, String chatId, String name) {
        Contact contact = new Contact();
        contact.setId(chatId);
        contact.setNickname(name);
        contact.setUserName(chatId);
        contact.setType(ChatContactType.HELP_DESK.getType());
        contact.setStatus(AccountStatus.ACTIVE.getAccountStatus());
        contact.setBlock(false);
        contact.setAddedToRoster(false);
        contact.setWorkgroupId(workgroupId);
        return contact;
    }

    public String getWorkgroupId(String chatId) {
        return this.contactLocalDataSource.getWorkgroupId(chatId);
    }
}
