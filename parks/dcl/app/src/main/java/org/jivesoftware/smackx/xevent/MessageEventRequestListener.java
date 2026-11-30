package org.jivesoftware.smackx.xevent;

import org.jivesoftware.smack.SmackException;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: classes7.dex */
public interface MessageEventRequestListener {
    void composingNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager);

    void deliveredNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager) throws SmackException.NotConnectedException, InterruptedException;

    void displayedNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager);

    void offlineNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager);
}
