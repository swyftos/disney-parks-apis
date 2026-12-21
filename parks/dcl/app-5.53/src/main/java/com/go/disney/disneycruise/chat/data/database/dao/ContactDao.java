package com.go.disney.disneycruise.chat.data.database.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.model.ConversationContactState;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ContactDao extends BaseDao<Contact> {
    List<Contact> getAllContacts();

    LiveData<ChatContact> getChatContactByChatId(String chatId);

    LiveData<List<ChatContact>> getChatContactListByChatId(String chatId);

    Contact getContact(String contactId);

    Boolean getContactBlockStatus(String contactId);

    Contact getContactById(List<String> selectedContactIdList, String contactId);

    List<Contact> getContactListByNickname(List<String> selectedContactIdList, String nickname);

    LiveData<List<Contact>> getContactListLiveData(String chatId);

    LiveData<List<Contact>> getContactsLiveData();

    LiveData<ConversationContactState> getConversationStateByChatId(String chatId);

    LiveData<List<ChatGroupContactDetails>> getGroupContactDetailsByChatId(String chatId);

    List<Contact> getNotInRosterStateroomContacts(long stateroom);

    List<Contact> getStateroomContacts(long stateroom);

    LiveData<List<ChatContact>> getStateroomMinors();

    LiveData<Boolean> hasContactsBlockedByChatIdAndChatType(String chatId, String chatType);

    LiveData<Boolean> hasMinors();

    void insert(Contact contact);

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    void insertAll(List<Contact> contacts);

    Boolean isContactActive(String contactId);

    LiveData<Boolean> isContactMinor(String contactId);

    void updateContactBlocked(String contactId, boolean blocked);

    void updateContactNickname(String contactId, String nickname, boolean localChange, String nicknameUpdateDate);

    void updateContactPin(String contactId, Integer pin);

    void updateContactRosterStatus(String contactId, boolean isInRoster);

    void updateContactStatus(String contactId, String status);
}
