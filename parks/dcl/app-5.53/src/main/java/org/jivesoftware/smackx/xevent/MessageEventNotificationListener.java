package org.jivesoftware.smackx.xevent;

import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface MessageEventNotificationListener {
    void cancelledNotification(Jid jid, String str);

    void composingNotification(Jid jid, String str);

    void deliveredNotification(Jid jid, String str);

    void displayedNotification(Jid jid, String str);

    void offlineNotification(Jid jid, String str);
}
