package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class GetChallenge implements Command<byte[]> {
    private final SymmetricAuthenticationKeyset symmetricAuthenticationKeyset;

    GetChallenge(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset) {
        this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        return SeosApduFactory.getChallengeCommand(this.symmetricAuthenticationKeyset.keyReference(), new ήςςήςςς(ήςςήςςς.чч044704470447ч0447).ѼѼ047C047C047CѼ047C());
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        ήςςήςςς r0 = ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr);
        if (r0.о043Eо043Eооо(ήςςήςςς.чч044704470447ч0447)) {
            return r0.оо043E043Eооо(ήςςήςςς.чч044704470447ч0447);
        }
        throw new SeosException("Invalid response, expected challenge tag in the authentication template");
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Get Challenge {symmetricAuthenticationKeyset=").append(HexUtils.toHex(this.symmetricAuthenticationKeyset.keyReference())).append('}').toString();
    }
}
