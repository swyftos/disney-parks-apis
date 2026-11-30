package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SeosPinKeyDeriver;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class PinAuthenticationKeyset implements SymmetricAuthenticationKeyset {
    private final boolean global;
    private final KeyNumber keyRef;
    private Oid oid;
    private final byte[] pinData;

    private PinAuthenticationKeyset(KeyNumber keyNumber, boolean z, char[] cArr, Oid oid) {
        this.keyRef = keyNumber;
        this.global = z;
        this.oid = oid;
        this.pinData = Strings.toUTF8ByteArray(cArr);
    }

    public static PinAuthenticationKeyset globalPin(KeyNumber keyNumber, char[] cArr, Oid oid) {
        return new PinAuthenticationKeyset(keyNumber, true, cArr, oid);
    }

    public static PinAuthenticationKeyset localPin(KeyNumber keyNumber, char[] cArr) {
        return new PinAuthenticationKeyset(keyNumber, false, cArr, null);
    }

    @Override // com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset
    public final SymmetricKeyPair authenticationKeys(SelectionResult selectionResult) {
        EncryptionAlgorithm encryptionAlgorithm = selectionResult.encryptionAlgorithm();
        if (this.oid == null) {
            this.oid = selectionResult.selectedAdf();
        }
        KeyDerivationResult keyDerivationResultDeriveFromPin = new SeosPinKeyDeriver(this.keyRef, this.oid, encryptionAlgorithm, selectionResult.hashAlgorithm()).deriveFromPin(this.pinData);
        return new SymmetricKeyPair(keyDerivationResultDeriveFromPin.encryptionKey(), keyDerivationResultDeriveFromPin.macKey());
    }

    @Override // com.assaabloy.seos.access.auth.AuthenticationKeyset
    public final boolean isGlobalKeyReference() {
        return this.global;
    }

    @Override // com.assaabloy.seos.access.auth.AuthenticationKeyset
    public final byte keyReference() {
        return this.keyRef.keyReference(this.global);
    }
}
