package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import νεββρλνλοϕγώγθθ.ήςςήςςς;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeCommand extends AkeCommandBase<ψψϕψϕψψ> {
    AkeCommand(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
        super(asymmetricAuthenticationKeyset, z);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandAkeCommand = SeosApduFactory.akeCommand(authenticationKeyset().keyReference());
        byte[] bArrEncoded = authenticationKeyset().terminalCertificate().encoded();
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write((byte) -96).writeLength(bArrEncoded.length).write(bArrEncoded);
        FluentOutputStream fluentOutputStreamEphemeralPublicKey = ephemeralPublicKey();
        apduCommandAkeCommand.setData(new FluentOutputStream().write(ήςςήςςς.ччч04470447ч0447.toBytes()).writeLength(fluentOutputStreamEphemeralPublicKey.size() + fluentOutputStreamWrite.size()).write(fluentOutputStreamWrite.toByteArray()).write(fluentOutputStreamEphemeralPublicKey.toByteArray()).toByteArray());
        return apduCommandAkeCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ψψϕψϕψψ parseResponse(byte[] bArr) {
        return parseResponseNoPrivacy(ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr)).sessionCrypto();
    }
}
