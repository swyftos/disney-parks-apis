package org.jivesoftware.smackx.mood;

import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.mood.element.MoodElement;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: classes7.dex */
public interface MoodListener {
    void onMoodUpdated(EntityBareJid entityBareJid, MoodElement moodElement, String str, Message message);
}
