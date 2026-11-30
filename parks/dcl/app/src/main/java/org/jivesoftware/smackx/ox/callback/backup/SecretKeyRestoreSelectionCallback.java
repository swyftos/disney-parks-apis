package org.jivesoftware.smackx.ox.callback.backup;

import java.util.Set;
import org.pgpainless.key.OpenPgpV4Fingerprint;

/* JADX INFO: loaded from: classes7.dex */
public interface SecretKeyRestoreSelectionCallback {
    OpenPgpV4Fingerprint selectSecretKeyToRestore(Set<OpenPgpV4Fingerprint> set);
}
