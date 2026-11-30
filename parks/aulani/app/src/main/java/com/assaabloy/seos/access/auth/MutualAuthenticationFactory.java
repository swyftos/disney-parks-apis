package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.TerminalAkeParameters;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MutualAuthenticationFactory {
    public static MutualAuthenticationTemplate createTemplate(boolean z, Session session, SymmetricKeyPair symmetricKeyPair, AuthenticationKeyset authenticationKeyset, SelectionResult selectionResult, boolean z2, boolean z3, boolean z4) {
        return z ? new SymmetricAuthentication(session, symmetricKeyPair, authenticationKeyset, selectionResult, z2) : new AsymmetricAuthentication(session, symmetricKeyPair, authenticationKeyset, z3, z4);
    }

    public static MutualAuthenticationTemplate createTerminalAuthentication(Session session, SymmetricKeyPair symmetricKeyPair, Session session2, TerminalAkeParameters terminalAkeParameters) {
        return new TerminalAsymmetricAuthentication(session, symmetricKeyPair, session2, terminalAkeParameters);
    }
}
