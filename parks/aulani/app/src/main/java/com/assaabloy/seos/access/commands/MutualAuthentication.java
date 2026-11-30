package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.util.Arrays;
import νεββρλνλοϕγώγθθ.ήήήςςςς;
import νεββρλνλοϕγώγθθ.ήήςήςςς;
import νεββρλνλοϕγώγθθ.ήςήςςςς;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MutualAuthentication implements Command<ψψϕψϕψψ> {
    private static final int RANDOM_LENGTH = 8;
    private final SymmetricKeyPair authenticationKeys;
    private final byte[] keyIfd;
    private final byte keyReference;
    private final byte[] randomIcc;
    private final byte[] randomIfd;
    private final SelectionResult selectionResult;

    MutualAuthentication(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, byte[] bArr, SelectionResult selectionResult, boolean z) {
        if (symmetricAuthenticationKeyset == null) {
            throw new SeosException("Mutual authentication requires an authentication key");
        }
        if (bArr == null || bArr.length == 0) {
            throw new SeosException("Random ICC must be initialized");
        }
        if (selectionResult == null) {
            throw new SeosException("Mutual authentication requires a selectionResult");
        }
        this.randomIcc = Arrays.copyOf(bArr, bArr.length);
        this.selectionResult = selectionResult;
        this.keyReference = symmetricAuthenticationKeyset.keyReference();
        this.authenticationKeys = symmetricAuthenticationKeyset.authenticationKeys(selectionResult);
        this.keyIfd = ήήήςςςς.Ѽ047CѼѼѼ047C047C(z);
        this.randomIfd = ήήήςςςς.ѼѼѼѼѼ047C047C(z);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.mutualAuthenticationCommand(this.keyReference, ήήήςςςς.Ѽ047C047C047C047CѼ047C(this.authenticationKeys, this.randomIfd, this.randomIcc, this.keyIfd).ѼѼ047C047C047CѼ047C());
    }

    byte[] getKeyIfd() {
        byte[] bArr = this.keyIfd;
        return Arrays.copyOf(bArr, bArr.length);
    }

    byte[] getRandomIfd() {
        byte[] bArr = this.randomIfd;
        return Arrays.copyOf(bArr, bArr.length);
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ψψϕψϕψψ parseResponse(byte[] bArr) {
        byte[] bArr2 = ήήήςςςς.Ѽ047CѼ047CѼ047C047C(bArr, this.authenticationKeys, this.randomIcc, this.randomIfd);
        return ήςήςςςς.ѼѼѼѼ047C047C047C(this.selectionResult.encryptionAlgorithm(), this.selectionResult.hashAlgorithm(), new ήήςήςςς(this.randomIfd, this.randomIcc, this.keyIfd, Arrays.copyOfRange(bArr2, 16, bArr2.length)));
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Mutual Authentication {authenticationKeyset=").append(HexUtils.toHex(this.keyReference)).append('}').toString();
    }
}
