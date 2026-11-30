package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class AkeCommand extends AkeCommandBase<o> {
    AkeCommand(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
        super(asymmetricAuthenticationKeyset, z);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) throws IOException {
        ApduCommand apduCommandAkeCommand = SeosApduFactory.akeCommand(authenticationKeyset().keyReference());
        byte[] bArrEncoded = authenticationKeyset().terminalCertificate().encoded();
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write((byte) -96).writeLength(bArrEncoded.length).write(bArrEncoded);
        FluentOutputStream fluentOutputStreamEphemeralPublicKey = ephemeralPublicKey();
        apduCommandAkeCommand.setData(new FluentOutputStream().write(a.d.toBytes()).writeLength(fluentOutputStreamWrite.size() + fluentOutputStreamEphemeralPublicKey.size()).write(fluentOutputStreamWrite.toByteArray()).write(fluentOutputStreamEphemeralPublicKey.toByteArray()).toByteArray());
        return apduCommandAkeCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public o parseResponse(byte[] bArr) {
        return parseResponseNoPrivacy(a.c(bArr)).sessionCrypto();
    }
}
