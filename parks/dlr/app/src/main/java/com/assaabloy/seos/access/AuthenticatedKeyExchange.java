package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.o;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AuthenticatedKeyExchange {
    private final AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset;
    private final boolean useDynamicKek;

    public AuthenticatedKeyExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
        this.asymmetricAuthenticationKeyset = asymmetricAuthenticationKeyset;
        this.useDynamicKek = z;
    }

    private Command<o> createAkeCommand() {
        return AuthenticatedKeyExchangeCommands.NoTerminalPrivacy.command(this.asymmetricAuthenticationKeyset, this.useDynamicKek);
    }

    private void validateResponse(List<ApduResult> list) throws SessionException {
        int i = 0;
        for (ApduResult apduResult : list) {
            if (apduResult.status() != StatusWord.NO_ERROR) {
                SessionException.Phase phase = i == 0 ? SessionException.Phase.SELECT_SEOS : SessionException.Phase.AUTHENTICATION;
                StringBuilder sb = new StringBuilder("Session establishment failed with status word: ");
                sb.append(apduResult.status());
                throw new SessionException(phase, sb.toString());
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
