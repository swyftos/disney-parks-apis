package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.ChatContactType;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.model.ShipToGuestContactType;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ShipMessagesLocalDataSource {
    protected final List<ShipToGuestContactType> contactTypeList = initContactTypeList();
    private List<Contact> contacts = new ArrayList();
    private List<Message> messages = new ArrayList();
    private final RemoteConfig remoteConfig;
    private final SmackUtils smackUtils;

    @Inject
    public ShipMessagesLocalDataSource(RemoteConfig remoteConfig, SmackUtils smackUtils) {
        this.remoteConfig = remoteConfig;
        this.smackUtils = smackUtils;
        addShipToGuestContacts();
        Message message = new Message();
        Message.Type type = Message.Type.headline;
        message.setFrom(smackUtils.getEntityBareJid("welcomecenter", type));
        message.setBody(remoteConfig.getWelcomeMessageContent());
        message.setType(type);
        this.messages.add(message);
    }

    public List<Contact> getContacts() {
        return this.contacts;
    }

    public List<Message> getMessages() {
        return this.messages;
    }

    public Contact createSystemContact(ShipToGuestContactType contactType) {
        Contact contact = new Contact();
        contact.setId(contactType.localPartJid());
        contact.setNickname(getSystemContactNickname(contactType.key()));
        contact.setHierarchyOrder(contactType.order());
        EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(contactType.localPartJid());
        if (entityBareJid != null) {
            contact.setUserName(entityBareJid.toString());
        } else {
            contact.setUserName("");
        }
        contact.setType(ChatContactType.SYSTEM.getType());
        contact.setStatus(AccountStatus.ACTIVE.getAccountStatus());
        contact.setBlock(false);
        contact.setAddedToRoster(true);
        return contact;
    }

    public Contact createSystemContact(final String localPartJid) {
        Optional<ShipToGuestContactType> optionalFindFirst = this.contactTypeList.stream().filter(new Predicate() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((ShipToGuestContactType) obj).localPartJid().equals(localPartJid);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return createSystemContact(optionalFindFirst.get());
        }
        return createFallbackContact();
    }

    public String getSystemContactNickname(String key) {
        return this.remoteConfig.getShipToGuestSenderName(key);
    }

    private List<ShipToGuestContactType> initContactTypeList() {
        ArrayList arrayList = new ArrayList(Arrays.asList(this.remoteConfig.getShipToGuestKeys().split(",\\s*")));
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(new ShipToGuestContactType((String) arrayList.get(i), ((String) arrayList.get(i)).toLowerCase(), arrayList.size() - i));
        }
        return arrayList2;
    }

    private Contact createWelcomeCenterContact() {
        Contact contact = new Contact();
        contact.setId("welcomecenter");
        EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid("welcomecenter", Message.Type.headline);
        if (entityBareJid != null) {
            contact.setUserName(entityBareJid.asEntityBareJidString());
        } else {
            contact.setUserName("");
        }
        contact.setType(ChatContactType.SYSTEM.getType());
        contact.setNickname(this.remoteConfig.getWelcomeMessageTitle());
        contact.setStatus(AccountStatus.ACTIVE.getAccountStatus());
        return contact;
    }

    private Contact createFallbackContact() {
        Contact contact = new Contact();
        contact.setId("");
        contact.setNickname("");
        contact.setUserName("");
        contact.setType(ChatContactType.SYSTEM.getType());
        contact.setStatus(AccountStatus.ACTIVE.getAccountStatus());
        return contact;
    }

    private void addShipToGuestContacts() {
        this.contacts.add(createWelcomeCenterContact());
        Iterator<ShipToGuestContactType> it = this.contactTypeList.iterator();
        while (it.hasNext()) {
            this.contacts.add(createSystemContact(it.next()));
        }
    }
}
