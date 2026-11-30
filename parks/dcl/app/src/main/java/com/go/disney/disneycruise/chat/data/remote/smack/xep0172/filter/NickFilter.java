package com.go.disney.disneycruise.chat.data.remote.smack.xep0172.filter;

import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smackx.nick.packet.Nick;

/* JADX INFO: loaded from: classes5.dex */
public class NickFilter extends StanzaExtensionFilter {
    public static final StanzaFilter INSTANCE = new NickFilter(Nick.NAMESPACE);

    private NickFilter(String namespace) {
        super(namespace);
    }
}
