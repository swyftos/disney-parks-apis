package org.jivesoftware.smackx.receipts;

import org.jivesoftware.smack.packet.Stanza;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: classes7.dex */
public interface ReceiptReceivedListener {
    void onReceiptReceived(Jid jid, Jid jid2, String str, Stanza stanza);
}
