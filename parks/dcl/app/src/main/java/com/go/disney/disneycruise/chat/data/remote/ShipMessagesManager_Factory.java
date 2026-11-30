package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ShipMessagesManager_Factory implements Factory<ShipMessagesManager> {
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatNotificationsManager> chatNotificationsManagerProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider;

    private ShipMessagesManager_Factory(Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider) {
        this.shipMessagesLocalDataSourceProvider = shipMessagesLocalDataSourceProvider;
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.chatNotificationsManagerProvider = chatNotificationsManagerProvider;
    }

    @Override // javax.inject.Provider
    public ShipMessagesManager get() {
        return newInstance(this.shipMessagesLocalDataSourceProvider.get(), this.chatMessageRepositoryProvider.get(), this.contactRepositoryProvider.get(), this.chatNotificationsManagerProvider.get());
    }

    public static ShipMessagesManager_Factory create(Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider) {
        return new ShipMessagesManager_Factory(shipMessagesLocalDataSourceProvider, chatMessageRepositoryProvider, contactRepositoryProvider, chatNotificationsManagerProvider);
    }

    public static ShipMessagesManager newInstance(ShipMessagesLocalDataSource shipMessagesLocalDataSource, ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, ChatNotificationsManager chatNotificationsManager) {
        return new ShipMessagesManager(shipMessagesLocalDataSource, chatMessageRepository, contactRepository, chatNotificationsManager);
    }
}
