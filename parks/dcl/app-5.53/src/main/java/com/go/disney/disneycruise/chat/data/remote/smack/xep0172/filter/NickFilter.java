package com.go.disney.disneycruise.chat.data.remote.smack.xep0172.filter;

import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class NickFilter extends StanzaExtensionFilter {
    public static final StanzaFilter INSTANCE = new NickFilter("http://jabber.org/protocol/nick");

    private NickFilter(String namespace) {
        super(namespace);
    }
}
