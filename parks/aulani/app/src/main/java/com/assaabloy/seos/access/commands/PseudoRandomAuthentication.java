package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import java.util.Arrays;
import νεββρλνλοϕγώγθθ.ήήήςςςς;
import νεββρλνλοϕγώγθθ.ήήςήςςς;
import νεββρλνλοϕγώγθθ.ήςήςςςς;
import νεββρλνλοϕγώγθθ.ήςςήςςς;
import νεββρλνλοϕγώγθθ.ψψϕψψψψ;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PseudoRandomAuthentication implements Command<ψψϕψϕψψ> {
    private final SymmetricKeyPair authenticationKeys;
    private final short counter;
    private byte[] keyIcc;
    private byte[] keyIfd;
    private byte[] randomIcc;
    private byte[] randomIfd;
    private final SelectionResult selectionResult;
    private final SymmetricAuthenticationKeyset symmetricAuthenticationKeyset;

    PseudoRandomAuthentication(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, int i, SelectionResult selectionResult, boolean z) {
        this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
        short s = (short) i;
        this.counter = s;
        this.selectionResult = selectionResult;
        SymmetricKeyPair symmetricKeyPairAuthenticationKeys = symmetricAuthenticationKeyset.authenticationKeys(selectionResult);
        this.authenticationKeys = symmetricKeyPairAuthenticationKeys;
        this.keyIfd = ήήήςςςς.Ѽ047CѼѼѼ047C047C(z);
        this.randomIfd = ήήήςςςς.ѼѼѼѼѼ047C047C(z);
        ψψϕψψψψ.ψϕϕψψψψ r1 = ψψϕψψψψ.оо043Eоооо(symmetricKeyPairAuthenticationKeys, s);
        this.keyIcc = r1.ѼѼ047C047C047C047C047C();
        this.randomIcc = r1.о043Eооооо();
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.mutualAuthenticationCommand(this.symmetricAuthenticationKeyset.keyReference(), ήήήςςςς.Ѽ047C047C047C047CѼ047C(this.authenticationKeys, this.randomIfd, this.randomIcc, this.keyIfd).ѼѼ047C047C047CѼ047C());
    }

    byte[] getKeyIcc() {
        return ArrayUtils.copy(this.keyIcc);
    }

    byte[] getRandomIcc() {
        return ArrayUtils.copy(this.randomIcc);
    }

    public void initIfdRandomsFromApduCommand(ApduCommand apduCommand) {
        byte[] bArr = ήςςήςςς.Ѽ047CѼ047C047CѼ047C(apduCommand.getData()).оо043E043Eооо(ήςςήςςς.ч0447044704470447ч0447);
        byte[] bArrDecrypt = this.authenticationKeys.encryptionKey().decrypt(Arrays.copyOf(bArr, bArr.length - 8), new byte[this.authenticationKeys.encryptionAlgorithm().blockSize()], false);
        this.randomIfd = Arrays.copyOfRange(bArrDecrypt, 0, 8);
        this.keyIfd = Arrays.copyOfRange(bArrDecrypt, 16, 32);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ψψϕψϕψψ parseResponse(byte[] bArr) {
        if (bArr != null) {
            ήήήςςςς.ѼѼѼ047CѼ047C047C(bArr, this.authenticationKeys, this.counter, this.randomIfd);
        }
        return ήςήςςςς.ѼѼѼѼ047C047C047C(this.selectionResult.encryptionAlgorithm(), this.selectionResult.hashAlgorithm(), new ήήςήςςς(this.randomIfd, this.randomIcc, this.keyIfd, this.keyIcc));
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
