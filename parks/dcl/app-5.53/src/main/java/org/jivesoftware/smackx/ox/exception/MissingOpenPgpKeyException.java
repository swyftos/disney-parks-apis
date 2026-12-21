package org.jivesoftware.smackx.ox.exception;

import org.jxmpp.jid.BareJid;
import org.pgpainless.key.OpenPgpV4Fingerprint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MissingOpenPgpKeyException extends Exception {
    private static final long serialVersionUID = 1;
    private final OpenPgpV4Fingerprint fingerprint;
    private final BareJid owner;

    public MissingOpenPgpKeyException(BareJid bareJid, OpenPgpV4Fingerprint openPgpV4Fingerprint) {
        super("Missing key " + openPgpV4Fingerprint.toString() + " for owner " + ((Object) bareJid) + ".");
        this.owner = bareJid;
        this.fingerprint = openPgpV4Fingerprint;
    }

    public MissingOpenPgpKeyException(BareJid bareJid, OpenPgpV4Fingerprint openPgpV4Fingerprint, Throwable th) {
        super("Missing key " + openPgpV4Fingerprint.toString() + " for owner " + ((Object) bareJid) + ".", th);
        this.owner = bareJid;
        this.fingerprint = openPgpV4Fingerprint;
    }

    public BareJid getOwner() {
        return this.owner;
    }

    public OpenPgpV4Fingerprint getFingerprint() {
        return this.fingerprint;
    }
}
