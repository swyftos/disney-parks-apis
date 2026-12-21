package org.jivesoftware.smackx.pubsub.packet;

import org.jivesoftware.smackx.pubsub.EventElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public enum PubSubNamespace {
    basic(null),
    error("errors"),
    event(EventElement.ELEMENT),
    owner("owner");

    private final String fragment;
    private final String fullNamespace;

    PubSubNamespace(String str) {
        this.fragment = str;
        if (str != null) {
            this.fullNamespace = "http://jabber.org/protocol/pubsub#" + str;
            return;
        }
        this.fullNamespace = "http://jabber.org/protocol/pubsub";
    }

    public String getXmlns() {
        return this.fullNamespace;
    }

    public String getFragment() {
        return this.fragment;
    }

    public static PubSubNamespace valueOfFromXmlns(String str) {
        int iLastIndexOf = str.lastIndexOf(35);
        if (iLastIndexOf != -1) {
            if (iLastIndexOf > str.length()) {
                throw new IllegalArgumentException(str + " is not a valid PubSub namespace");
            }
            return valueOf(str.substring(iLastIndexOf + 1));
        }
        if (!"http://jabber.org/protocol/pubsub".equals(str)) {
            throw new IllegalArgumentException(str + " is not a valid PubSub namespace");
        }
        return basic;
    }
}
