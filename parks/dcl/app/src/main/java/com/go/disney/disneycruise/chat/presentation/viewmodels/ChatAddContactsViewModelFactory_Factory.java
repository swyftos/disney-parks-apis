package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatAddContactsViewModelFactory_Factory implements Factory<ChatAddContactsViewModelFactory> {
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<ConversationUseCasesImpl> conversationUseCasesProvider;

    private ChatAddContactsViewModelFactory_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.conversationUseCasesProvider = conversationUseCasesProvider;
    }

    @Override // javax.inject.Provider
    public ChatAddContactsViewModelFactory get() {
        return newInstance(this.contactRepositoryProvider.get(), this.conversationUseCasesProvider.get());
    }

    public static ChatAddContactsViewModelFactory_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider) {
        return new ChatAddContactsViewModelFactory_Factory(contactRepositoryProvider, conversationUseCasesProvider);
    }

    public static ChatAddContactsViewModelFactory newInstance(ContactRepository contactRepository, ConversationUseCasesImpl conversationUseCases) {
        return new ChatAddContactsViewModelFactory(contactRepository, conversationUseCases);
    }
}
