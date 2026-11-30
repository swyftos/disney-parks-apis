package org.jivesoftware.smackx.iot.provisioning;

import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.BareJid;

/* JADX INFO: loaded from: classes7.dex */
public interface BecameFriendListener {
    void becameFriend(BareJid bareJid, Presence presence);
}
