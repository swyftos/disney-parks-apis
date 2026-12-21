package org.jivesoftware.smack.util.stringencoder;

import org.jxmpp.jid.BareJid;
import org.jxmpp.jid.impl.JidCreate;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class BareJidEncoder implements StringEncoder<BareJid> {

    @Deprecated
    public static class LegacyEncoder extends BareJidEncoder {
        @Override // org.jivesoftware.smack.util.stringencoder.StringEncoder
        public String encode(BareJid bareJid) {
            return bareJid.toString();
        }

        @Override // org.jivesoftware.smack.util.stringencoder.StringEncoder
        public BareJid decode(String str) {
            try {
                return JidCreate.bareFrom(str);
            } catch (XmppStringprepException e) {
                throw new IllegalArgumentException("BareJid cannot be decoded.", e);
            }
        }
    }

    public static class UrlSafeEncoder extends BareJidEncoder {
        @Override // org.jivesoftware.smack.util.stringencoder.StringEncoder
        public String encode(BareJid bareJid) {
            return bareJid.asUrlEncodedString();
        }

        @Override // org.jivesoftware.smack.util.stringencoder.StringEncoder
        public BareJid decode(String str) {
            try {
                return JidCreate.bareFromUrlEncoded(str);
            } catch (XmppStringprepException e) {
                throw new IllegalArgumentException("BareJid cannot be decoded.", e);
            }
        }
    }
}
