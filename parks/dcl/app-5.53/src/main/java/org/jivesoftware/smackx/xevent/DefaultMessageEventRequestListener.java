package org.jivesoftware.smackx.xevent;

import org.jivesoftware.smack.SmackException;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DefaultMessageEventRequestListener implements MessageEventRequestListener {
    @Override // org.jivesoftware.smackx.xevent.MessageEventRequestListener
    public void composingNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager) {
    }

    @Override // org.jivesoftware.smackx.xevent.MessageEventRequestListener
    public void displayedNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager) {
    }

    @Override // org.jivesoftware.smackx.xevent.MessageEventRequestListener
    public void offlineNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager) {
    }

    @Override // org.jivesoftware.smackx.xevent.MessageEventRequestListener
    public void deliveredNotificationRequested(Jid jid, String str, MessageEventManager messageEventManager) throws SmackException.NotConnectedException, InterruptedException {
        messageEventManager.sendDeliveredNotification(jid, str);
    }
}
