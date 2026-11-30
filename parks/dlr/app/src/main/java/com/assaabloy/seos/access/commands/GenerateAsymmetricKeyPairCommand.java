package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.b.h;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class GenerateAsymmetricKeyPairCommand implements Command<byte[]> {
    private static final byte CERTIFICATE_TAG = -112;
    private static final byte CSR_TAG = -110;
    private static final byte DATA_TEMPLATE_TAG = 77;
    private static final byte ROOT_PUBLIC_KEY_TAG = -111;
    private SeosTag csrTag;
    private final KeyNumber keyNumber;
    private final SeosTag rootPublicKeyTag;
    private final SeosTag x509CertificateTag;

    GenerateAsymmetricKeyPairCommand(KeyNumber keyNumber, SeosTag seosTag, SeosTag seosTag2) {
        DataValidator.notNull(keyNumber, "keyNumber");
        DataValidator.notNull(seosTag, "x509CertificateTag");
        DataValidator.notNull(seosTag2, "rootPublicKeyTag");
        this.keyNumber = keyNumber;
        this.x509CertificateTag = seosTag;
        this.rootPublicKeyTag = seosTag2;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) throws IOException {
        ApduCommand apduCommandGeneraAsymmetricKeyPairCommand = SeosApduFactory.generaAsymmetricKeyPairCommand(this.keyNumber.keyReference(false));
        byte[] bytes = this.x509CertificateTag.toBytes();
        byte[] bytes2 = this.rootPublicKeyTag.toBytes();
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(CERTIFICATE_TAG).writeLength(bytes.length).write(bytes);
        FluentOutputStream fluentOutputStreamWrite2 = new FluentOutputStream().write(ROOT_PUBLIC_KEY_TAG).writeLength(bytes2.length).write(bytes2);
        byte[] byteArray = new byte[0];
        if (this.csrTag != null) {
            byteArray = new FluentOutputStream().write(CSR_TAG).writeLength(this.csrTag.toBytes().length).write(this.csrTag.toBytes()).toByteArray();
        }
        apduCommandGeneraAsymmetricKeyPairCommand.setData(new FluentOutputStream().write(DATA_TEMPLATE_TAG).writeLength(fluentOutputStreamWrite.size() + fluentOutputStreamWrite2.size() + byteArray.length).write(fluentOutputStreamWrite.toByteArray()).write(fluentOutputStreamWrite2.toByteArray()).write(byteArray).toByteArray());
        return apduCommandGeneraAsymmetricKeyPairCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return true;
    }

    public String toString() {
        KeyNumber keyNumber = this.keyNumber;
        String hexString = this.x509CertificateTag.toHexString();
        String hexString2 = this.rootPublicKeyTag.toHexString();
        SeosTag seosTag = this.csrTag;
        return String.format("Generate Asymmetric Key Pair {keyNumber = %1$s, x509CertificateTag = %2$s, rootPublicKeyTag = %3$s, csrTag = %4$s", keyNumber, hexString, hexString2, seosTag != null ? seosTag.toHexString() : null);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        h hVarB = h.b(bArr);
        SeosTag seosTag = h.b;
        if (hVarB.c(seosTag)) {
            return hVarB.d(seosTag);
        }
        throw new SeosException("Invalid response, expected public point tag in the response template");
    }

    GenerateAsymmetricKeyPairCommand(KeyNumber keyNumber, SeosTag seosTag, SeosTag seosTag2, SeosTag seosTag3) {
        this(keyNumber, seosTag, seosTag2);
        DataValidator.notNull(seosTag3, "csrTag");
        this.csrTag = seosTag3;
    }
}
