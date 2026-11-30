package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.util.Arrays;
import νεββρλνλοϕγώγθθ.ήςςήςςς;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeWithPrivacyCertificateExchange extends AkeCommandBase<ψψϕψϕψψ> {
    private byte[] cardEphemeralPublicKey;

    AkeWithPrivacyCertificateExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z, byte[] bArr) {
        super(asymmetricAuthenticationKeyset, z);
        DataValidator.notNull(asymmetricAuthenticationKeyset, "akeGenesisKeyset");
        DataValidator.notEmpty(bArr, "cardEphemeral");
        this.cardEphemeralPublicKey = bArr;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(authenticationKeyset().keyReference());
        byte[] bArrEncoded = authenticationKeyset().terminalCertificate().encoded();
        byte[] bArrCopyOf = Arrays.copyOf(authenticationKeyset().terminalEphemeralKey().getX(), 8);
        byte[] bArrEncryptCertificate = encryptCertificate(authenticationKeyset().terminalEphemeralKey().getPrivateKey().deriveKeys(this.cardEphemeralPublicKey, new FluentOutputStream().write(AkeCommandBase.ALGORITHM_CONSTANT).write(bArrCopyOf).write(Arrays.copyOfRange(this.cardEphemeralPublicKey, 1, 9)).toByteArray(), 0).get((byte) 0), bArrEncoded);
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write((byte) -128).writeLength(bArrEncryptCertificate.length).write(bArrEncryptCertificate);
        apduCommandGeneralAuthenticateEcc.setData(new FluentOutputStream().write(ήςςήςςς.ччч04470447ч0447.toBytes()).writeLength(fluentOutputStreamWrite.size()).write(fluentOutputStreamWrite.toByteArray()).toByteArray());
        return apduCommandGeneralAuthenticateEcc;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ψψϕψϕψψ parseResponse(byte[] bArr) {
        return parseResponseWithPrivacy(this.cardEphemeralPublicKey, ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr)).sessionCrypto();
    }

    @Override // com.assaabloy.seos.access.commands.AkeCommandBase, com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
