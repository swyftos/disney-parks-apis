package org.pgpainless.key.generation;

import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import org.bouncycastle.openpgp.PGPException;
import org.pgpainless.key.collection.PGPKeyRing;
import org.pgpainless.util.Passphrase;

/* JADX INFO: loaded from: classes3.dex */
public interface KeyRingBuilderInterface {

    public interface Build {
        PGPKeyRing build() throws NoSuchAlgorithmException, PGPException, InvalidAlgorithmParameterException;
    }

    public interface WithPassphrase {
        Build withPassphrase(Passphrase passphrase);

        Build withoutPassphrase();
    }

    public interface WithPrimaryUserId {
        WithPassphrase withPrimaryUserId(String str);
    }

    WithPrimaryUserId withMasterKey(KeySpec keySpec);
}
