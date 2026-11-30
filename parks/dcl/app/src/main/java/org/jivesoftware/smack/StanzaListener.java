package org.jivesoftware.smack;

import org.jivesoftware.smack.packet.Stanza;

/* JADX INFO: loaded from: classes7.dex */
public interface StanzaListener {
    void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException;
}
