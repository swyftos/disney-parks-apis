package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipMessagesManager m580get() {
        return newInstance((ShipMessagesLocalDataSource) this.shipMessagesLocalDataSourceProvider.get(), (ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (ChatNotificationsManager) this.chatNotificationsManagerProvider.get());
    }

    public static ShipMessagesManager_Factory create(Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider) {
        return new ShipMessagesManager_Factory(shipMessagesLocalDataSourceProvider, chatMessageRepositoryProvider, contactRepositoryProvider, chatNotificationsManagerProvider);
    }

    public static ShipMessagesManager newInstance(ShipMessagesLocalDataSource shipMessagesLocalDataSource, ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, ChatNotificationsManager chatNotificationsManager) {
        return new ShipMessagesManager(shipMessagesLocalDataSource, chatMessageRepository, contactRepository, chatNotificationsManager);
    }
}
