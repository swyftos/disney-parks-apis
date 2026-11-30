package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class ChatAddContactsViewModelFactory implements ViewModelProvider.Factory {
    private final ContactRepository contactRepository;
    private final ConversationUseCasesImpl conversationUseCases;

    @Inject
    public ChatAddContactsViewModelFactory(ContactRepository contactRepository, ConversationUseCasesImpl conversationUseCases) {
        this.contactRepository = contactRepository;
        this.conversationUseCases = conversationUseCases;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ChatAddContactsViewModel create(Class modelClass) {
        if (ChatAddContactsViewModel.class.isAssignableFrom(modelClass)) {
            return new ChatAddContactsViewModel(this.contactRepository, this.conversationUseCases);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
