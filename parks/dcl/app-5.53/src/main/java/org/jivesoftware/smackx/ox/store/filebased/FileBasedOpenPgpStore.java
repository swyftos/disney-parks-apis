package org.jivesoftware.smackx.ox.store.filebased;

import java.io.File;
import org.jivesoftware.smack.util.Objects;
import org.jivesoftware.smackx.ox.store.abstr.AbstractOpenPgpStore;
import org.jxmpp.jid.BareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class FileBasedOpenPgpStore extends AbstractOpenPgpStore {
    public FileBasedOpenPgpStore(File file) {
        super(new FileBasedOpenPgpKeyStore(file), new FileBasedOpenPgpMetadataStore(file), new FileBasedOpenPgpTrustStore(file));
    }

    public static File getContactsPath(File file, BareJid bareJid) {
        return new File(file, (String) Objects.requireNonNull(bareJid.asUrlEncodedString()));
    }
}
