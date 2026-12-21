package org.jivesoftware.smackx.muc;

import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface UserStatusListener {
    default void adminGranted() {
    }

    default void adminRevoked() {
    }

    default void banned(Jid jid, String str) {
    }

    default void kicked(Jid jid, String str) {
    }

    default void membershipGranted() {
    }

    default void membershipRevoked() {
    }

    default void moderatorGranted() {
    }

    default void moderatorRevoked() {
    }

    default void ownershipGranted() {
    }

    default void ownershipRevoked() {
    }

    default void removed(MUCUser mUCUser, Presence presence) {
    }

    default void roomDestroyed(MultiUserChat multiUserChat, String str) {
    }

    default void voiceGranted() {
    }

    default void voiceRevoked() {
    }
}
