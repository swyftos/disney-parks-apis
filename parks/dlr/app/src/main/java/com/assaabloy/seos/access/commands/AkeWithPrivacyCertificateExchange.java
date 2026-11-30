package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class AkeWithPrivacyCertificateExchange extends AkeCommandBase<o> {
    private byte[] cardEphemeralPublicKey;

    AkeWithPrivacyCertificateExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z, byte[] bArr) {
        super(asymmetricAuthenticationKeyset, z);
        DataValidator.notNull(asymmetricAuthenticationKeyset, "akeGenesisKeyset");
        DataValidator.notEmpty(bArr, "cardEphemeral");
        this.cardEphemeralPublicKey = bArr;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) throws IOException {
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(authenticationKeyset().keyReference());
        byte[] bArrEncoded = authenticationKeyset().terminalCertificate().encoded();
        byte[] bArrCopyOf = Arrays.copyOf(authenticationKeyset().terminalEphemeralKey().getX(), 8);
        byte[] bArrEncryptCertificate = encryptCertificate(authenticationKeyset().terminalEphemeralKey().getPrivateKey().deriveKeys(this.cardEphemeralPublicKey, new FluentOutputStream().write(AkeCommandBase.ALGORITHM_CONSTANT).write(bArrCopyOf).write(Arrays.copyOfRange(this.cardEphemeralPublicKey, 1, 9)).toByteArray(), 0).get((byte) 0), bArrEncoded);
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write((byte) -128).writeLength(bArrEncryptCertificate.length).write(bArrEncryptCertificate);
        apduCommandGeneralAuthenticateEcc.setData(new FluentOutputStream().write(a.d.toBytes()).writeLength(fluentOutputStreamWrite.size()).write(fluentOutputStreamWrite.toByteArray()).toByteArray());
        return apduCommandGeneralAuthenticateEcc;
    }

    @Override // com.assaabloy.seos.access.commands.AkeCommandBase, com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public o parseResponse(byte[] bArr) {
        return parseResponseWithPrivacy(this.cardEphemeralPublicKey, a.c(bArr)).sessionCrypto();
    }
}
