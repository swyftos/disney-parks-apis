package org.jivesoftware.smackx.xevent;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jivesoftware.smack.Manager;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.MessageTypeFilter;
import org.jivesoftware.smack.filter.NotFilter;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.MessageBuilder;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smackx.xevent.packet.MessageEvent;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class MessageEventManager extends Manager {
    private final List<MessageEventNotificationListener> messageEventNotificationListeners;
    private final List<MessageEventRequestListener> messageEventRequestListeners;
    private static final Logger LOGGER = Logger.getLogger(MessageEventManager.class.getName());
    private static final Map<XMPPConnection, MessageEventManager> INSTANCES = new WeakHashMap();
    private static final StanzaFilter PACKET_FILTER = new AndFilter(new StanzaExtensionFilter(new MessageEvent()), new NotFilter(MessageTypeFilter.ERROR));

    public static synchronized MessageEventManager getInstanceFor(XMPPConnection xMPPConnection) {
        MessageEventManager messageEventManager;
        Map<XMPPConnection, MessageEventManager> map = INSTANCES;
        messageEventManager = map.get(xMPPConnection);
        if (messageEventManager == null) {
            messageEventManager = new MessageEventManager(xMPPConnection);
            map.put(xMPPConnection, messageEventManager);
        }
        return messageEventManager;
    }

    private MessageEventManager(XMPPConnection xMPPConnection) {
        super(xMPPConnection);
        this.messageEventNotificationListeners = new CopyOnWriteArrayList();
        this.messageEventRequestListeners = new CopyOnWriteArrayList();
        xMPPConnection.addAsyncStanzaListener(new StanzaListener() { // from class: org.jivesoftware.smackx.xevent.MessageEventManager.1
            @Override // org.jivesoftware.smack.StanzaListener
            public void processStanza(Stanza stanza) {
                Message message = (Message) stanza;
                MessageEvent messageEvent = (MessageEvent) message.getExtensionElement("x", MessageEvent.NAMESPACE);
                if (messageEvent.isMessageEventRequest()) {
                    Iterator<String> it = messageEvent.getEventTypes().iterator();
                    while (it.hasNext()) {
                        MessageEventManager.this.fireMessageEventRequestListeners(message.getFrom(), message.getStanzaId(), it.next().concat("NotificationRequested"));
                    }
                    return;
                }
                Iterator<String> it2 = messageEvent.getEventTypes().iterator();
                while (it2.hasNext()) {
                    MessageEventManager.this.fireMessageEventNotificationListeners(message.getFrom(), messageEvent.getStanzaId(), it2.next().concat("Notification"));
                }
            }
        }, PACKET_FILTER);
    }

    public static void addNotificationsRequests(Message message, boolean z, boolean z2, boolean z3, boolean z4) {
        MessageEvent messageEvent = new MessageEvent();
        messageEvent.setOffline(z);
        messageEvent.setDelivered(z2);
        messageEvent.setDisplayed(z3);
        messageEvent.setComposing(z4);
        message.addExtension(messageEvent);
    }

    public void addMessageEventRequestListener(MessageEventRequestListener messageEventRequestListener) {
        this.messageEventRequestListeners.add(messageEventRequestListener);
    }

    public void removeMessageEventRequestListener(MessageEventRequestListener messageEventRequestListener) {
        this.messageEventRequestListeners.remove(messageEventRequestListener);
    }

    public void addMessageEventNotificationListener(MessageEventNotificationListener messageEventNotificationListener) {
        this.messageEventNotificationListeners.add(messageEventNotificationListener);
    }

    public void removeMessageEventNotificationListener(MessageEventNotificationListener messageEventNotificationListener) {
        this.messageEventNotificationListeners.remove(messageEventNotificationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireMessageEventRequestListeners(Jid jid, String str, String str2) {
        try {
            Method declaredMethod = MessageEventRequestListener.class.getDeclaredMethod(str2, Jid.class, String.class, MessageEventManager.class);
            Iterator<MessageEventRequestListener> it = this.messageEventRequestListeners.iterator();
            while (it.hasNext()) {
                declaredMethod.invoke(it.next(), jid, str, this);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error while invoking MessageEventRequestListener's  " + str2, (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireMessageEventNotificationListeners(Jid jid, String str, String str2) {
        try {
            Method declaredMethod = MessageEventNotificationListener.class.getDeclaredMethod(str2, Jid.class, String.class);
            Iterator<MessageEventNotificationListener> it = this.messageEventNotificationListeners.iterator();
            while (it.hasNext()) {
                declaredMethod.invoke(it.next(), jid, str);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error while invoking MessageEventNotificationListener's " + str2, (Throwable) e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendDeliveredNotification(Jid jid, String str) throws SmackException.NotConnectedException, InterruptedException {
        MessageEvent messageEvent = new MessageEvent();
        messageEvent.setDelivered(true);
        messageEvent.setStanzaId(str);
        XMPPConnection xMPPConnectionConnection = connection();
        xMPPConnectionConnection.sendStanza(((MessageBuilder) ((MessageBuilder) xMPPConnectionConnection.getStanzaFactory().buildMessageStanza().to(jid)).addExtension(messageEvent)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendDisplayedNotification(Jid jid, String str) throws SmackException.NotConnectedException, InterruptedException {
        MessageEvent messageEvent = new MessageEvent();
        messageEvent.setDisplayed(true);
        messageEvent.setStanzaId(str);
        XMPPConnection xMPPConnectionConnection = connection();
        xMPPConnectionConnection.sendStanza(((MessageBuilder) ((MessageBuilder) xMPPConnectionConnection.getStanzaFactory().buildMessageStanza().to(jid)).addExtension(messageEvent)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendComposingNotification(Jid jid, String str) throws SmackException.NotConnectedException, InterruptedException {
        MessageEvent messageEvent = new MessageEvent();
        messageEvent.setComposing(true);
        messageEvent.setStanzaId(str);
        XMPPConnection xMPPConnectionConnection = connection();
        xMPPConnectionConnection.sendStanza(((MessageBuilder) ((MessageBuilder) xMPPConnectionConnection.getStanzaFactory().buildMessageStanza().to(jid)).addExtension(messageEvent)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendCancelledNotification(Jid jid, String str) throws SmackException.NotConnectedException, InterruptedException {
        MessageEvent messageEvent = new MessageEvent();
        messageEvent.setCancelled(true);
        messageEvent.setStanzaId(str);
        connection().sendStanza(((MessageBuilder) ((MessageBuilder) connection().getStanzaFactory().buildMessageStanza().to(jid)).addExtension(messageEvent)).build());
    }
}
