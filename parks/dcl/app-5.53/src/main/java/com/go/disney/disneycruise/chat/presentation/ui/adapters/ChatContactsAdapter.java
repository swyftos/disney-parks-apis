package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactAdditionalSectionDelegate;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactsAdapter extends MultiViewTypeAdapter {
    private ChatContactDelegate chatContactDelegate;
    private List<Contact> stateroomContacts = new ArrayList();
    private List<Contact> notInStateroomContacts = new ArrayList();
    private ChatContactAdditionalSectionDelegate chatContactAdditionalSectionDelegate = new ChatContactAdditionalSectionDelegate();

    public ChatContactsAdapter(ChatContactDelegate.OnContactSelectedListener listener) {
        this.chatContactDelegate = new ChatContactDelegate(listener);
        putDelegate(ViewType.CHAT_CONTACT.ordinal(), this.chatContactDelegate);
        putDelegate(ViewType.CHAT_CONTACT_SECTION_HEADER.ordinal(), this.chatContactAdditionalSectionDelegate);
    }

    public void setItems(List<Contact> contacts, List<Contact> selectedContacts) {
        clearItemList();
        buildStateroomContactList(contacts);
        this.chatContactDelegate.setSelectedContacts(selectedContacts);
        if (!this.stateroomContacts.isEmpty()) {
            addItems(ViewType.CHAT_CONTACT.ordinal(), this.stateroomContacts);
        }
        if (!this.notInStateroomContacts.isEmpty()) {
            addItem(ViewType.CHAT_CONTACT_SECTION_HEADER.ordinal(), Boolean.valueOf(!this.stateroomContacts.isEmpty()));
            addItems(ViewType.CHAT_CONTACT.ordinal(), this.notInStateroomContacts);
        }
        this.chatContactDelegate.setContactsCount(this.stateroomContacts.size(), this.notInStateroomContacts.size());
        this.chatContactAdditionalSectionDelegate.setContactsCount(this.notInStateroomContacts.size());
    }

    private void buildStateroomContactList(List<Contact> contacts) {
        this.stateroomContacts.clear();
        this.notInStateroomContacts.clear();
        for (Contact contact : contacts) {
            if (contact.getStateroom() != 0) {
                this.stateroomContacts.add(contact);
            } else {
                this.notInStateroomContacts.add(contact);
            }
        }
    }
}
