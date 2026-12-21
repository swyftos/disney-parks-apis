package org.jivesoftware.smackx.ox.exception;

import org.jxmpp.jid.BareJid;
import org.pgpainless.key.OpenPgpV4Fingerprint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MissingUserIdOnKeyException extends Exception {
    private static final long serialVersionUID = 1;

    public MissingUserIdOnKeyException(BareJid bareJid, OpenPgpV4Fingerprint openPgpV4Fingerprint) {
        super("Key " + openPgpV4Fingerprint.toString() + " does not have a user-id of \"xmpp:" + bareJid.toString() + "\".");
    }
}
