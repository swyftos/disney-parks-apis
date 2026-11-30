package com.assaabloy.seos.access;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.domain.SelectionResult;
import java.util.Arrays;
import java.util.List;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AuthenticatedKeyExchange {
    private final AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset;
    private final boolean useDynamicKek;

    public AuthenticatedKeyExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
        this.asymmetricAuthenticationKeyset = asymmetricAuthenticationKeyset;
        this.useDynamicKek = z;
    }

    private Command<ψψϕψϕψψ> createAkeCommand() {
        return AuthenticatedKeyExchangeCommands.NoTerminalPrivacy.command(this.asymmetricAuthenticationKeyset, this.useDynamicKek);
    }

    private void validateResponse(List<ApduResult> list) throws SessionException {
        int i = 0;
        for (ApduResult apduResult : list) {
            if (apduResult.status() != StatusWord.NO_ERROR) {
                throw new SessionException(i == 0 ? SessionException.Phase.SELECT_SEOS : SessionException.Phase.AUTHENTICATION, GeneratedOutlineSupport.outline1("Session establishment failed with status word: ").append(apduResult.status()).toString());
            }
            i++;
        }
    }

    public SeosOfflineScript akeAuthenticatedScript(List<ApduResult> list) throws SessionException {
        validateResponse(list);
        return new SeosOfflineScript(new SelectionResult(EncryptionAlgorithm.AES_128, HashAlgorithm.SHA_256, null, null), true, createAkeCommand().parseResponse(list.get(list.size() - 1).data()));
    }

    public List<ApduCommand> generateAkeChallenge() {
        return Arrays.asList(createAkeCommand().createCommand(null));
    }
}
