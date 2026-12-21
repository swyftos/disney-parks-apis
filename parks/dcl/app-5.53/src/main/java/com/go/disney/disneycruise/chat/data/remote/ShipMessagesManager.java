package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import java.util.Iterator;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ShipMessagesManager {
    private final ChatMessageRepository chatMessageRepository;
    private final ChatNotificationsManager chatNotificationsManager;
    private final ContactRepository contactRepository;
    private final ShipMessagesLocalDataSource shipMessagesLocalDataSource;

    @Inject
    public ShipMessagesManager(ShipMessagesLocalDataSource shipMessagesLocalDataSource, ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, ChatNotificationsManager chatNotificationsManager) {
        this.shipMessagesLocalDataSource = shipMessagesLocalDataSource;
        this.chatMessageRepository = chatMessageRepository;
        this.contactRepository = contactRepository;
        this.chatNotificationsManager = chatNotificationsManager;
    }

    public void init() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.lambda$init$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0() throws Throwable {
        storeSystemContacts();
        storeSystemMessages();
        this.chatNotificationsManager.refreshUnreadMessagesNotification(true);
    }

    private void storeSystemContacts() {
        Iterator<Contact> it = this.shipMessagesLocalDataSource.getContacts().iterator();
        while (it.hasNext()) {
            this.contactRepository.insertContactIfNecessary(it.next());
        }
    }

    private void storeSystemMessages() throws Throwable {
        if (this.chatMessageRepository.isSystemMessageStored()) {
            return;
        }
        Iterator<Message> it = this.shipMessagesLocalDataSource.getMessages().iterator();
        while (it.hasNext()) {
            this.chatMessageRepository.storeMessage(it.next(), "welcomecenter", "Delivered", MessageType.MESSAGE);
        }
    }
}
