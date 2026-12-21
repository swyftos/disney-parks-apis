package org.pgpainless.key.generation;

import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import org.bouncycastle.openpgp.PGPException;
import org.pgpainless.key.collection.PGPKeyRing;
import org.pgpainless.util.Passphrase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
