package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosException;
import νεββρλνλοϕγώγθθ.ήςςήςςς;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeInTerminalModeSessionCrypto implements Command<ψψϕψϕψψ> {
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
    public ψψϕψϕψψ parseResponse(byte[] bArr) {
        SymmetricKeyBc symmetricKeyBc;
        SymmetricKeyBc symmetricKeyBc2;
        ήςςήςςς r6 = ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr);
        if (!r6.о043Eо043Eооо(ήςςήςςς.ччччч04470447)) {
            throw new SeosException("Invalid response, expected session keys tag in the authentication template");
        }
        SymmetricKeyBc symmetricKeyBc3 = new SymmetricKeyBc(EncryptionAlgorithm.AES_128, r6.оо043E043Eооо(ήςςήςςς.ч0447ччч04470447));
        SymmetricKeyBc symmetricKeyBc4 = new SymmetricKeyBc(EncryptionAlgorithm.AES_128, r6.оо043E043Eооо(ήςςήςςς.чч0447чч04470447));
        boolean z = r6.о043Eо043Eооо(ήςςήςςς.ч04470447чч04470447) && r6.о043Eо043Eооо(ήςςήςςς.ччч0447ч04470447);
        if (z) {
            symmetricKeyBc = new SymmetricKeyBc(EncryptionAlgorithm.AES_128, r6.оо043E043Eооо(ήςςήςςς.ч04470447чч04470447));
            symmetricKeyBc2 = new SymmetricKeyBc(EncryptionAlgorithm.AES_128, r6.оо043E043Eооо(ήςςήςςς.ччч0447ч04470447));
        } else {
            symmetricKeyBc = null;
            symmetricKeyBc2 = null;
        }
        return new SessionEstablishmentResult(EncryptionAlgorithm.AES_128, z ? new KeyDerivationResult(symmetricKeyBc3, symmetricKeyBc4, symmetricKeyBc, symmetricKeyBc2) : new KeyDerivationResult(symmetricKeyBc3, symmetricKeyBc4), r6.оо043E043Eооо(ήςςήςςς.ч0447ч0447ч04470447)).sessionCrypto();
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
