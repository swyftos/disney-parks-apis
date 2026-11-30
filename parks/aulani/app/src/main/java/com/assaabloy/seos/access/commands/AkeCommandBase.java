package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.InvalidSignatureException;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AkeCertificate;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosConstants;
import com.assaabloy.seos.access.util.SeosException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class AkeCommandBase<T> implements Command<T> {
    static final byte[] ALGORITHM_CONSTANT = HexUtils.toBytes("0909");
    static final byte CERTIFICATE_TAG = -96;
    static final byte ENCRYPTED_CERT_TAG = -128;
    private static final byte ENC_LABEL = 4;
    static final int IDENTITY_LENGTH = 8;
    static final byte K0_LABEL = 0;
    private static final byte K1_LABEL = 1;
    private static final byte K2_LABEL = 2;
    private static final byte KEK_ENC_LABEL = 5;
    private static final byte KEK_MAC_LABEL = 7;
    private static final byte MAC_LABEL = 6;
    private static final int PUBLIC_KEY_ENCODED_LENGTH = 65;
    private static final byte PUBLIC_KEY_ENCODING = 4;
    private static final byte PUBLIC_KEY_TAG = -127;
    private final AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset;
    private final boolean useDynamicKek;

    AkeCommandBase(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
        DataValidator.notNull(asymmetricAuthenticationKeyset, "akeGenesisKeyset");
        this.asymmetricAuthenticationKeyset = asymmetricAuthenticationKeyset;
        this.useDynamicKek = z;
    }

    private AkeCertificate decryptCertificate(SymmetricKey symmetricKey, byte[] bArr) throws InvalidSignatureException {
        return AkeCertificate.parse(symmetricKey.decrypt(bArr, new byte[16], Boolean.TRUE.booleanValue()), this.asymmetricAuthenticationKeyset.cardRootPublicKey());
    }

    AsymmetricAuthenticationKeyset authenticationKeyset() {
        return this.asymmetricAuthenticationKeyset;
    }

    byte[] encryptCertificate(SymmetricKey symmetricKey, byte[] bArr) {
        return symmetricKey.encrypt(bArr, new byte[16], Boolean.TRUE.booleanValue());
    }

    FluentOutputStream ephemeralPublicKey() {
        return new FluentOutputStream().write(PUBLIC_KEY_TAG).writeLength(65).write((byte) 4).write(this.asymmetricAuthenticationKeyset.terminalEphemeralKey().getX()).write(this.asymmetricAuthenticationKeyset.terminalEphemeralKey().getY());
    }

    SessionEstablishmentResult parseResponse(byte[] bArr, byte[] bArr2) throws InvalidSignatureException {
        byte[] bArrCopyOf = Arrays.copyOf(this.asymmetricAuthenticationKeyset.terminalEphemeralKey().getX(), 8);
        byte[] bArrCopyOf2 = Arrays.copyOf(this.asymmetricAuthenticationKeyset.terminalStaticKey().getX(), 8);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, 9);
        Map<Byte, SymmetricKey> mapDeriveKeys = this.asymmetricAuthenticationKeyset.terminalStaticKey().deriveKeys(bArr, new FluentOutputStream().write(ALGORITHM_CONSTANT).write(bArrCopyOf2).write(bArrCopyOfRange).toByteArray(), K1_LABEL, K2_LABEL);
        byte[] bArrCmac = mapDeriveKeys.get(Byte.valueOf(K2_LABEL)).cmac(new byte[1]);
        AkeCertificate akeCertificateDecryptCertificate = decryptCertificate(mapDeriveKeys.get(Byte.valueOf(K1_LABEL)), bArr2);
        Iterator<SymmetricKey> it = mapDeriveKeys.values().iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        byte[] bArr3 = this.useDynamicKek ? new byte[]{4, MAC_LABEL, KEK_ENC_LABEL, KEK_MAC_LABEL} : new byte[]{4, MAC_LABEL};
        EccKeyPair eccKeyPairTerminalEphemeralKey = this.asymmetricAuthenticationKeyset.terminalEphemeralKey();
        byte[] bArrPublicPoint = akeCertificateDecryptCertificate.publicPoint();
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        byte[] bArr4 = ALGORITHM_CONSTANT;
        Map<Byte, SymmetricKey> mapDeriveKeys2 = eccKeyPairTerminalEphemeralKey.deriveKeys(bArrPublicPoint, fluentOutputStream.write(bArr4).write(bArrCopyOf2).write(bArrCopyOfRange).write(bArrCopyOf).write(bArrCmac).toByteArray(), bArr3);
        return new SessionEstablishmentResult(EncryptionAlgorithm.AES_128, new KeyDerivationResult(mapDeriveKeys2.get((byte) 4), mapDeriveKeys2.get(Byte.valueOf(MAC_LABEL)), mapDeriveKeys2.get(Byte.valueOf(KEK_ENC_LABEL)), mapDeriveKeys2.get(Byte.valueOf(KEK_MAC_LABEL))), mapDeriveKeys2.get(Byte.valueOf(MAC_LABEL)).cmac(new FluentOutputStream().write(bArr4).write(bArrCopyOf2).write(bArrCopyOfRange).write(bArrCopyOf).write(SeosConstants.getSeosRootOid()).toByteArray()));
    }

    SessionEstablishmentResult parseResponseNoPrivacy(ήςςήςςς r3) {
        try {
            return parseResponse(r3.оо043E043Eооо(ήςςήςςς.чч044704470447ч0447), r3.оо043E043Eооо(ήςςήςςς.ч0447ч04470447ч0447));
        } catch (Exception e) {
            throw new SeosException(e);
        }
    }

    SessionEstablishmentResult parseResponseWithPrivacy(byte[] bArr, ήςςήςςς r3) {
        try {
            return parseResponse(bArr, r3.оо043E043Eооо(ήςςήςςς.ч0447ч04470447ч0447));
        } catch (Exception e) {
            throw new SeosException(e);
        }
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
