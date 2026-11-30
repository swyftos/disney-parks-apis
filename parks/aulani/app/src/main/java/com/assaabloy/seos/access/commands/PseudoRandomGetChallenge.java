package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;
import νεββρλνλοϕγώγθθ.ήήήςςςς;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PseudoRandomGetChallenge extends GetChallenge {
    private final SymmetricKeyPair authenticationCrypto;
    private final short counter;

    PseudoRandomGetChallenge(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, short s, SelectionResult selectionResult) {
        super(symmetricAuthenticationKeyset);
        this.counter = s;
        this.authenticationCrypto = symmetricAuthenticationKeyset.authenticationKeys(selectionResult);
    }

    @Override // com.assaabloy.seos.access.commands.GetChallenge, com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        ήήήςςςς.Ѽ047C047C047CѼ047C047C(this.authenticationCrypto, ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr).оо043E043Eооо(ήςςήςςς.чч044704470447ч0447), this.counter, "R.ICC");
        return super.parseResponse(bArr);
    }
}
