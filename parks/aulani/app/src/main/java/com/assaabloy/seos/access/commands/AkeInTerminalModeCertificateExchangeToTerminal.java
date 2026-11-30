package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosException;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeInTerminalModeCertificateExchangeToTerminal implements Command<byte[]> {
    private final byte[] ephemeralResponseFromCard;
    private final boolean isTerminalGlobalKey;
    private final KeyNumber keyNumber;

    AkeInTerminalModeCertificateExchangeToTerminal(byte[] bArr, KeyNumber keyNumber, boolean z) {
        this.ephemeralResponseFromCard = bArr;
        this.keyNumber = keyNumber;
        this.isTerminalGlobalKey = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandGeneralAuthenticateEccTerminalMode = SeosApduFactory.generalAuthenticateEccTerminalMode(this.keyNumber.keyReference(this.isTerminalGlobalKey));
        apduCommandGeneralAuthenticateEccTerminalMode.setData(this.ephemeralResponseFromCard);
        return apduCommandGeneralAuthenticateEccTerminalMode;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        if (ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr).о043Eо043Eооо(ήςςήςςς.ч0447ч04470447ч0447)) {
            return bArr;
        }
        throw new SeosException("Invalid response, expected encrypted certificate tag in the authentication template");
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
