package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.util.SeosException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class AkeInTerminalModeSessionCrypto implements Command<o> {
    private final byte[] cardResponse;
    private final boolean global;
    private final KeyNumber keyNumber;

    AkeInTerminalModeSessionCrypto(byte[] bArr, KeyNumber keyNumber, boolean z) {
        this.cardResponse = bArr;
        this.keyNumber = keyNumber;
        this.global = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandGeneralAuthenticateEccTerminalMode = SeosApduFactory.generalAuthenticateEccTerminalMode(this.keyNumber.keyReference(this.global));
        apduCommandGeneralAuthenticateEccTerminalMode.setData(this.cardResponse);
        return apduCommandGeneralAuthenticateEccTerminalMode;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public o parseResponse(byte[] bArr) {
        SymmetricKeyBc symmetricKeyBc;
        SymmetricKeyBc symmetricKeyBc2;
        a aVarC = a.c(bArr);
        if (!aVarC.c(a.c)) {
            throw new SeosException("Invalid response, expected session keys tag in the authentication template");
        }
        EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
        SymmetricKeyBc symmetricKeyBc3 = new SymmetricKeyBc(encryptionAlgorithm, aVarC.d(a.j));
        SymmetricKeyBc symmetricKeyBc4 = new SymmetricKeyBc(encryptionAlgorithm, aVarC.d(a.h));
        SeosTag seosTag = a.i;
        boolean z = aVarC.c(seosTag) && aVarC.c(a.f);
        if (z) {
            symmetricKeyBc = new SymmetricKeyBc(encryptionAlgorithm, aVarC.d(seosTag));
            symmetricKeyBc2 = new SymmetricKeyBc(encryptionAlgorithm, aVarC.d(a.f));
        } else {
            symmetricKeyBc = null;
            symmetricKeyBc2 = null;
        }
        return new SessionEstablishmentResult(encryptionAlgorithm, z ? new KeyDerivationResult(symmetricKeyBc3, symmetricKeyBc4, symmetricKeyBc, symmetricKeyBc2) : new KeyDerivationResult(symmetricKeyBc3, symmetricKeyBc4), aVarC.d(a.g)).sessionCrypto();
    }
}
