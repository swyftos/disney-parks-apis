package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatAddContactsViewModelFactory implements ViewModelProvider.Factory {
    private final ContactRepository contactRepository;
    private final ConversationUseCasesImpl conversationUseCases;

    @Inject
    public ChatAddContactsViewModelFactory(ContactRepository contactRepository, ConversationUseCasesImpl conversationUseCases) {
        this.contactRepository = contactRepository;
        this.conversationUseCases = conversationUseCases;
    }

    public ChatAddContactsViewModel create(Class modelClass) {
        if (ChatAddContactsViewModel.class.isAssignableFrom(modelClass)) {
            return new ChatAddContactsViewModel(this.contactRepository, this.conversationUseCases);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
