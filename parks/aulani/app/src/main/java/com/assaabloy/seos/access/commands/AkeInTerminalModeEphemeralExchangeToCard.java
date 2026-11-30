package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosException;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeInTerminalModeEphemeralExchangeToCard implements Command<byte[]> {
    private final KeyNumber cardKeyNumber;
    private final byte[] ephemeralExchangeTerminalResponse;
    private final boolean isCardGlobalKey;

    AkeInTerminalModeEphemeralExchangeToCard(byte[] bArr, KeyNumber keyNumber, boolean z) {
        this.ephemeralExchangeTerminalResponse = bArr;
        this.cardKeyNumber = keyNumber;
        this.isCardGlobalKey = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(this.cardKeyNumber.keyReference(this.isCardGlobalKey));
        apduCommandGeneralAuthenticateEcc.setData(this.ephemeralExchangeTerminalResponse);
        return apduCommandGeneralAuthenticateEcc;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        if (ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr).о043Eо043Eооо(ήςςήςςς.чч044704470447ч0447)) {
            return bArr;
        }
        throw new SeosException("Invalid response, expected challenge tag in the authentication template");
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
