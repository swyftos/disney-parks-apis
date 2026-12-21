package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatAddContactsViewModelFactory_Factory implements Factory<ChatAddContactsViewModelFactory> {
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<ConversationUseCasesImpl> conversationUseCasesProvider;

    private ChatAddContactsViewModelFactory_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.conversationUseCasesProvider = conversationUseCasesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatAddContactsViewModelFactory m820get() {
        return newInstance((ContactRepository) this.contactRepositoryProvider.get(), (ConversationUseCasesImpl) this.conversationUseCasesProvider.get());
    }

    public static ChatAddContactsViewModelFactory_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider) {
        return new ChatAddContactsViewModelFactory_Factory(contactRepositoryProvider, conversationUseCasesProvider);
    }

    public static ChatAddContactsViewModelFactory newInstance(ContactRepository contactRepository, ConversationUseCasesImpl conversationUseCases) {
        return new ChatAddContactsViewModelFactory(contactRepository, conversationUseCases);
    }
}
