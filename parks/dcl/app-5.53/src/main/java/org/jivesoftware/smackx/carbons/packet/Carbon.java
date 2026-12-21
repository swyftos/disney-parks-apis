package org.jivesoftware.smackx.carbons.packet;

import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.SimpleIQ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Carbon {
    public static final String NAMESPACE = "urn:xmpp:carbons:2";

    public static class Enable extends SimpleIQ {
        public static final String ELEMENT = "enable";

        public Enable() {
            super("enable", "urn:xmpp:carbons:2");
            setType(IQ.Type.set);
        }
    }

    public static class Disable extends SimpleIQ {
        public static final String ELEMENT = "disable";

        public Disable() {
            super("disable", "urn:xmpp:carbons:2");
            setType(IQ.Type.set);
        }
    }
}
