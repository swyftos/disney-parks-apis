package com.go.disney.disneycruise.chat.data.repository.Sources;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.go.disney.disneycruise.chat.ChatContactType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.model.ConversationContactState;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.jvm.functions.Function1;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContactLocalDataSource {
    private static final String TAG = "ContactLocalDataSource";
    private final ChatDatabase chatDatabase;
    private final DatabaseExceptionHandler dbHandler;
    private final UserDataValues userDataValues;

    @Inject
    public ContactLocalDataSource(ChatDatabase chatDatabase, UserDataValues userDataValues, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.chatDatabase = chatDatabase;
        this.userDataValues = userDataValues;
        this.dbHandler = new DatabaseExceptionHandler(TAG, chatMetricsAnalytics);
    }

    public Contact getContact(final String id) {
        return (Contact) this.dbHandler.querySafely("getContact", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getContact$0(id);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Contact lambda$getContact$0(String str) throws Exception {
        return this.chatDatabase.contactsDao().getContact(str);
    }

    public List<Contact> getContactListByNickname(final List<String> selectedContactIdList, final String nickname) {
        return (List) this.dbHandler.querySafely("getContactListByNickname", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda26
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getContactListByNickname$1(selectedContactIdList, nickname);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getContactListByNickname$1(List list, String str) throws Exception {
        return this.chatDatabase.contactsDao().getContactListByNickname(list, str);
    }

    public Contact getContactById(final List<String> selectedContactIdList, final String contactId) {
        return (Contact) this.dbHandler.querySafely("getContactById", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda25
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getContactById$2(selectedContactIdList, contactId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Contact lambda$getContactById$2(List list, String str) throws Exception {
        return this.chatDatabase.contactsDao().getContactById(list, str);
    }

    public void saveStateRoomContact(final List<Contact> contactList) {
        this.dbHandler.runSafely("saveStateRoomContact", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveStateRoomContact$3(contactList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveStateRoomContact$3(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Contact contact = (Contact) it.next();
            if (!contact.getId().equals(this.userDataValues.getUserLocalPart())) {
                contact.setStateroom(this.userDataValues.getStateroom());
                contact.setType(ChatContactType.GUEST.getType());
                arrayList2.add(contact);
                arrayList.add(ChatConversationRepository.createChatConversation(contact.getId(), contact.getId(), Message.Type.chat, true));
            }
        }
        this.chatDatabase.contactsDao().insertAll(arrayList2);
        this.chatDatabase.chatConversationsDao().insertAll(arrayList);
    }

    public void updateContactConversationStatus(final String chatId, final String contactId, final boolean state) {
        this.dbHandler.runSafely("updateContactConversationStatus", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactConversationStatus$4(chatId, contactId, state);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactConversationStatus$4(String str, String str2, boolean z) {
        this.chatDatabase.chatConversationsDao().updateContactConversationStatus(str, str2, z);
    }

    public void updateGuestConversationStatus(final String chatId, final boolean state) {
        this.dbHandler.runSafely("updateGuestConversationStatus", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateGuestConversationStatus$5(chatId, state);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateGuestConversationStatus$5(String str, boolean z) {
        this.chatDatabase.chatConversationsDao().updateGuestConversationStatus(str, z);
    }

    public synchronized void saveConversation(final Contact contact) {
        this.dbHandler.runSafely("saveConversation", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveConversation$6(contact);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveConversation$6(Contact contact) {
        this.chatDatabase.chatConversationsDao().insert(ChatConversationRepository.createChatConversation(contact.getId(), contact.getId(), contact.getType().equalsIgnoreCase(ChatContactType.SYSTEM.toString()) ? Message.Type.headline : Message.Type.chat, true));
    }

    public synchronized void saveContact(final Contact contact) {
        this.dbHandler.runSafely("saveContact", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveContact$7(contact);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveContact$7(Contact contact) {
        this.chatDatabase.contactsDao().insert(contact);
    }

    public List<Contact> getStateroomContacts() {
        return (List) this.dbHandler.querySafely("getStateroomContacts", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda21
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getStateroomContacts$8();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getStateroomContacts$8() throws Exception {
        return this.chatDatabase.contactsDao().getStateroomContacts(this.userDataValues.getStateroom());
    }

    public List<Contact> getNotInRosterStateroomContacts() {
        return (List) this.dbHandler.querySafely("getNotInRosterStateroomContacts", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getNotInRosterStateroomContacts$9();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getNotInRosterStateroomContacts$9() throws Exception {
        return this.chatDatabase.contactsDao().getNotInRosterStateroomContacts(this.userDataValues.getStateroom());
    }

    public LiveData<List<Contact>> getContactListLiveData(final String chatId) {
        return this.chatDatabase.contactsDao().getContactListLiveData(chatId);
    }

    public Boolean isContactActive(final String contactId) {
        Boolean bool = (Boolean) this.dbHandler.querySafely("isContactActive", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$isContactActive$10(contactId);
            }
        });
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isContactActive$10(String str) throws Exception {
        return this.chatDatabase.contactsDao().isContactActive(str);
    }

    public LiveData<List<ChatContact>> getChatContactListByChatId(String chatId) {
        return this.chatDatabase.contactsDao().getChatContactListByChatId(chatId);
    }

    public LiveData<List<ChatContact>> getStateroomMinors() {
        return this.chatDatabase.contactsDao().getStateroomMinors();
    }

    public LiveData<ConversationContactState> getConversationState(String chatId) {
        return this.chatDatabase.contactsDao().getConversationStateByChatId(chatId);
    }

    public LiveData<ChatContact> getChatContactByChatId(String chatId) {
        return this.chatDatabase.contactsDao().getChatContactByChatId(chatId);
    }

    public LiveData<Boolean> hasBlockedContactsByChatIdAndChatType(String chatId, String chatType) {
        return this.chatDatabase.contactsDao().hasContactsBlockedByChatIdAndChatType(chatId, chatType);
    }

    public LiveData<Boolean> isAbleToDeactivate(String contactId) {
        return Transformations.map(this.chatDatabase.contactsDao().isContactMinor(contactId), new Function1() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return this.f$0.lambda$isAbleToDeactivate$11((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isAbleToDeactivate$11(Boolean bool) {
        return Boolean.valueOf(bool != null && bool.booleanValue() && this.userDataValues.isPrimary());
    }

    public void updateContactNickname(final String contactId, final String nickname, final boolean localChange, final String nicknameUpdateDate) {
        this.dbHandler.runSafely("updateContactNickname", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactNickname$12(contactId, nickname, localChange, nicknameUpdateDate);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactNickname$12(String str, String str2, boolean z, String str3) {
        this.chatDatabase.contactsDao().updateContactNickname(str, str2, z, str3);
    }

    public void updateContactBlocked(final String contactId, final boolean blocked) {
        this.dbHandler.runSafely("updateContactBlocked", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactBlocked$13(contactId, blocked);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactBlocked$13(String str, boolean z) {
        this.chatDatabase.contactsDao().updateContactBlocked(str, z);
    }

    public void updateContactStatus(final String contactId, final AccountStatus status) {
        this.dbHandler.runSafely("updateContactStatus", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactStatus$15(contactId, status);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactStatus$15(String str, AccountStatus accountStatus) {
        this.chatDatabase.contactsDao().updateContactStatus(str, accountStatus.getAccountStatus());
    }

    public void updateContactStatusAndPin(final String contactId, final AccountStatus status, final Integer pin) {
        this.dbHandler.runSafely("updateContactStatusAndPin", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactStatusAndPin$17(contactId, status, pin);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactStatusAndPin$17(final String str, final AccountStatus accountStatus, final Integer num) {
        this.chatDatabase.runInTransaction(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactStatusAndPin$16(str, accountStatus, num);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactStatusAndPin$16(String str, AccountStatus accountStatus, Integer num) {
        this.chatDatabase.contactsDao().updateContactStatus(str, accountStatus.getAccountStatus());
        this.chatDatabase.contactsDao().updateContactPin(str, num);
    }

    public LiveData<ChatConversation> getChatConversationByChatId(String chatId) {
        return this.chatDatabase.chatConversationsDao().getConversationByChatId(chatId);
    }

    public LiveData<Boolean> getChatConversationStatusLiveData(String chatId) {
        return this.chatDatabase.chatConversationsDao().getConversationStatusLiveData(chatId);
    }

    public ChatConversation getChatConversation(final String chatId) {
        return (ChatConversation) this.dbHandler.querySafely("getChatConversation", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getChatConversation$18(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatConversation lambda$getChatConversation$18(String str) throws Exception {
        return this.chatDatabase.chatConversationsDao().getChatConversation(str);
    }

    public void saveGroupChatConversation(final List<String> localPartJIDs, final String groupId, final boolean visibleForInbox) {
        this.dbHandler.runSafely("saveGroupChatConversation", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveGroupChatConversation$19(groupId, localPartJIDs, visibleForInbox);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveGroupChatConversation$19(String str, List list, boolean z) {
        if (this.chatDatabase.chatConversationsDao().getChatConversation(str) != null) {
            if (z) {
                this.chatDatabase.chatConversationsDao().makeChatConversationVisibleForInbox(str);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ChatConversationRepository.createChatConversation((String) it.next(), str, Message.Type.groupchat, z));
            }
            this.chatDatabase.chatConversationsDao().insertAll(arrayList);
        }
    }

    public LiveData<String> getConversationTypeLiveData(String chatId) {
        return this.chatDatabase.chatConversationsDao().getConversationTypeLiveData(chatId);
    }

    public LiveData<List<ChatGroupContactDetails>> getGroupContactDetails(String chatId) {
        return this.chatDatabase.contactsDao().getGroupContactDetailsByChatId(chatId);
    }

    public void updateContactRosterStatus(final String localPartJid, final boolean isInRoster) {
        this.dbHandler.runSafely("updateContactRosterStatus", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateContactRosterStatus$20(localPartJid, isInRoster);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateContactRosterStatus$20(String str, boolean z) {
        this.chatDatabase.contactsDao().updateContactRosterStatus(str, z);
    }

    public List<String> getWorkgroupChatsIds() {
        return (List) this.dbHandler.querySafely("getWorkgroupChatsIds", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getWorkgroupChatsIds$22();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getWorkgroupChatsIds$22() throws Exception {
        return this.chatDatabase.chatConversationsDao().getWorkgroupChatsIds();
    }

    public List<String> getChatGroupsIdsWithoutWorkgroups() {
        return (List) this.dbHandler.querySafely("getChatGroupsIdsWithoutWorkgroups", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda12
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getChatGroupsIdsWithoutWorkgroups$23();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getChatGroupsIdsWithoutWorkgroups$23() throws Exception {
        return this.chatDatabase.chatConversationsDao().getChatGroupsIdsWithoutWorkgroups();
    }

    public Boolean getContactBlockStatus(final String contactId) {
        return (Boolean) this.dbHandler.querySafely("getContactBlockStatus", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getContactBlockStatus$24(contactId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getContactBlockStatus$24(String str) throws Exception {
        return this.chatDatabase.contactsDao().getContactBlockStatus(str);
    }

    public LiveData<Boolean> getUserGroupStatusLiveData(String chatId) {
        return this.chatDatabase.chatConversationsDao().getUserGroupStatusByChatId(chatId);
    }

    public List<Contact> getAllContacts() {
        return (List) this.dbHandler.querySafely("getAllContacts", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda27
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getAllContacts$25();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllContacts$25() throws Exception {
        return this.chatDatabase.contactsDao().getAllContacts();
    }

    public LiveData<List<Contact>> getContactsLiveData() {
        return this.chatDatabase.contactsDao().getContactsLiveData();
    }

    public LiveData<Boolean> hasMinors() {
        return this.chatDatabase.contactsDao().hasMinors();
    }

    public void updateGroupCreationState(final boolean groupCreated, final String chatId) {
        this.dbHandler.runSafely("updateGroupCreationState", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateGroupCreationState$26(groupCreated, chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateGroupCreationState$26(boolean z, String str) {
        this.chatDatabase.chatConversationsDao().updateGroupCreationState(z, str);
    }

    public boolean isGroupCreated(final String chatId) {
        Boolean bool = (Boolean) this.dbHandler.querySafely("isGroupCreated", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda24
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$isGroupCreated$27(chatId);
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isGroupCreated$27(String str) throws Exception {
        return this.chatDatabase.chatConversationsDao().isGroupCreated(str);
    }

    public ChatConversation getConversationByWorkgroupId(final String workgroupId) {
        return (ChatConversation) this.dbHandler.querySafely("getConversationByWorkgroupId", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda20
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getConversationByWorkgroupId$28(workgroupId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatConversation lambda$getConversationByWorkgroupId$28(String str) throws Exception {
        return this.chatDatabase.chatConversationsDao().getConversationByWorkgroupId(str);
    }

    public LiveData<Boolean> getConversationStatusChatLiveDataByWorkgroupId(String workgroupId) {
        return this.chatDatabase.chatConversationsDao().getConversationStatusLiveDataByWorkgroupId(workgroupId);
    }

    public String getWorkgroupId(final String chatId) {
        return (String) this.dbHandler.querySafely("getWorkgroupId", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource$$ExternalSyntheticLambda22
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getWorkgroupId$29(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getWorkgroupId$29(String str) throws Exception {
        return this.chatDatabase.chatConversationsDao().getWorkgroupId(str);
    }
}
