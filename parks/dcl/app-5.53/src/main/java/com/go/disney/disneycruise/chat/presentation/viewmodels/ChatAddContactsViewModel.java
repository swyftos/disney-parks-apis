package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatAddContactsViewModel extends ViewModel {
    private final ContactRepository contactRepository;
    private final ConversationUseCasesImpl conversationUseCases;
    private final List<Contact> selectedContacts = new ArrayList();

    ChatAddContactsViewModel(ContactRepository contactRepository, ConversationUseCasesImpl conversationUseCases) {
        this.contactRepository = contactRepository;
        this.conversationUseCases = conversationUseCases;
        initSelectedContacts();
    }

    private void initSelectedContacts() {
        List list = (List) this.conversationUseCases.getSelectedContacts().getValue();
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return;
        }
        this.selectedContacts.addAll(list);
    }

    public LiveData<List<Contact>> getContactsLiveData() {
        return this.contactRepository.getContactsLiveData();
    }

    public List<Contact> getSelectedContacts() {
        return (List) this.conversationUseCases.getSelectedContacts().getValue();
    }

    public void onContactSelected(Contact contact) {
        this.selectedContacts.add(contact);
    }

    public void onContactDeselected(Contact contact) {
        this.selectedContacts.remove(contact);
    }

    public void storeSelectedContacts() {
        this.conversationUseCases.setSelectedContacts(this.selectedContacts);
    }
}
