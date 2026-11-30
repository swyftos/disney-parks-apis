package com.go.disney.disneycruise.chat.data.remote.smack.xepd002;

import org.jivesoftware.smack.filter.FlexibleStanzaTypeFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes5.dex */
public class MinorDeactivationMessageFilter extends FlexibleStanzaTypeFilter<Message> {
    public static final StanzaFilter INSTANCE = new MinorDeactivationMessageFilter();

    private MinorDeactivationMessageFilter() {
        super(Message.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jivesoftware.smack.filter.FlexibleStanzaTypeFilter
    public boolean acceptSpecific(Message message) {
        String subject = message.getSubject();
        if (subject == null) {
            return false;
        }
        return subject.equalsIgnoreCase("Deactivated");
    }

    @Override // org.jivesoftware.smack.filter.FlexibleStanzaTypeFilter
    public String toString() {
        return getClass().getSimpleName();
    }
}
