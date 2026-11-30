package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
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
        List<Contact> value = this.conversationUseCases.getSelectedContacts().getValue();
        if (CollectionsUtils.isNullOrEmpty(value)) {
            return;
        }
        this.selectedContacts.addAll(value);
    }

    public LiveData<List<Contact>> getContactsLiveData() {
        return this.contactRepository.getContactsLiveData();
    }

    public List<Contact> getSelectedContacts() {
        return this.conversationUseCases.getSelectedContacts().getValue();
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
