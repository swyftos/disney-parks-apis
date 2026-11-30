package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.util.CommandCreator;
import java.util.Collections;
import java.util.List;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AsymmetricAuthentication extends MutualAuthenticationTemplate {
    private final AuthenticationKeyset authenticationKeyset;
    private final boolean isUseDynamicKek;
    private final boolean terminalPrivacyDisabled;

    AsymmetricAuthentication(Session session, SymmetricKeyPair symmetricKeyPair, AuthenticationKeyset authenticationKeyset, boolean z, boolean z2) {
        super(session, symmetricKeyPair);
        this.authenticationKeyset = authenticationKeyset;
        this.terminalPrivacyDisabled = z;
        this.isUseDynamicKek = z2;
    }

    @Override // com.assaabloy.seos.access.auth.MutualAuthenticationTemplate
    List<CommandCreator<byte[], byte[]>> authenticationChain() {
        return this.terminalPrivacyDisabled ? Collections.emptyList() : Collections.singletonList(new CommandCreator<byte[], byte[]>() { // from class: com.assaabloy.seos.access.auth.AsymmetricAuthentication.1
            @Override // com.assaabloy.seos.access.util.CommandCreator
            public Command<byte[]> create(byte[] bArr) {
                return AuthenticatedKeyExchangeCommands.TerminalPrivacy.ephemeralExchange((AsymmetricAuthenticationKeyset) AsymmetricAuthentication.this.authenticationKeyset, AsymmetricAuthentication.this.isUseDynamicKek);
            }
        });
    }

    @Override // com.assaabloy.seos.access.auth.MutualAuthenticationTemplate
    CommandCreator<ψψϕψϕψψ, byte[]> finalCreator() {
        return this.terminalPrivacyDisabled ? new CommandCreator<ψψϕψϕψψ, byte[]>() { // from class: com.assaabloy.seos.access.auth.AsymmetricAuthentication.2
            @Override // com.assaabloy.seos.access.util.CommandCreator
            public Command<ψψϕψϕψψ> create(byte[] bArr) {
                return AuthenticatedKeyExchangeCommands.NoTerminalPrivacy.command((AsymmetricAuthenticationKeyset) AsymmetricAuthentication.this.authenticationKeyset, AsymmetricAuthentication.this.isUseDynamicKek);
            }
        } : new CommandCreator<ψψϕψϕψψ, byte[]>() { // from class: com.assaabloy.seos.access.auth.AsymmetricAuthentication.3
            @Override // com.assaabloy.seos.access.util.CommandCreator
            public Command<ψψϕψϕψψ> create(byte[] bArr) {
                return AuthenticatedKeyExchangeCommands.TerminalPrivacy.certificateExchange((AsymmetricAuthenticationKeyset) AsymmetricAuthentication.this.authenticationKeyset, AsymmetricAuthentication.this.isUseDynamicKek, bArr);
            }
        };
    }
}
