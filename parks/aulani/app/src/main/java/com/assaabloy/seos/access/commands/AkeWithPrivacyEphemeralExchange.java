package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeWithPrivacyEphemeralExchange extends AkeCommandBase<byte[]> {
    AkeWithPrivacyEphemeralExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
        super(asymmetricAuthenticationKeyset, z);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(authenticationKeyset().keyReference());
        FluentOutputStream fluentOutputStreamEphemeralPublicKey = ephemeralPublicKey();
        apduCommandGeneralAuthenticateEcc.setData(new FluentOutputStream().write(ήςςήςςς.ччч04470447ч0447.toBytes()).writeLength(fluentOutputStreamEphemeralPublicKey.size()).write(fluentOutputStreamEphemeralPublicKey.toByteArray()).toByteArray());
        return apduCommandGeneralAuthenticateEcc;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        ήςςήςςς r0 = ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr);
        if (r0.о043Eо043Eооо(ήςςήςςς.чч044704470447ч0447)) {
            return r0.оо043E043Eооо(ήςςήςςς.чч044704470447ч0447);
        }
        throw new SeosException("Invalid response, expected challenge tag in the authentication template");
    }

    @Override // com.assaabloy.seos.access.commands.AkeCommandBase, com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
