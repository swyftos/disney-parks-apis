package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.util.CommandCreator;
import com.assaabloy.seos.access.util.SeosException;
import java.util.List;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class MultipleSessionMutualAuthenticationTemplate extends MutualAuthenticationTemplate {
    private final SymmetricKeyPair kekKeyPair;
    private final Session localSession;
    private final Session remoteSession;

    MultipleSessionMutualAuthenticationTemplate(Session session, SymmetricKeyPair symmetricKeyPair, Session session2) {
        super(session, symmetricKeyPair);
        this.localSession = session;
        this.kekKeyPair = symmetricKeyPair;
        this.remoteSession = session2;
        DataValidator.ofEqualSize(authenticationChain(), remoteChain(), "local commands", "remote commands");
    }

    @Override // com.assaabloy.seos.access.auth.MutualAuthenticationTemplate
    public ψψϕψϕψψ authenticate() throws SessionException {
        DataValidator.ofEqualSize(authenticationChain(), remoteChain(), "local commands", "remote commands");
        try {
            List<CommandCreator<byte[], byte[]>> listAuthenticationChain = authenticationChain();
            List<CommandCreator<byte[], byte[]>> listRemoteChain = remoteChain();
            CommandCreator<ψψϕψϕψψ, byte[]> commandCreatorFinalCreator = finalCreator();
            byte[] bArr = null;
            for (int i = 0; i < listAuthenticationChain.size(); i++) {
                CommandResult commandResultExecute = this.localSession.execute(listAuthenticationChain.get(i).create(bArr));
                MutualAuthenticationTemplate.verify(commandResultExecute, SessionException.Phase.AUTHENTICATION, "Local authentication failed at APDU #" + i);
                CommandResult commandResultExecute2 = this.remoteSession.execute(listRemoteChain.get(i).create(commandResultExecute.responseData()));
                MutualAuthenticationTemplate.verify(commandResultExecute2, SessionException.Phase.AUTHENTICATION, "Remote authentication failed at APDU #" + i);
                bArr = (byte[]) commandResultExecute2.responseData();
            }
            Command<ψψϕψϕψψ> commandCreate = commandCreatorFinalCreator.create(bArr);
            CommandResult commandResultExecute3 = this.localSession.execute(commandCreate);
            MutualAuthenticationTemplate.verify(commandResultExecute3, SessionException.Phase.AUTHENTICATION, String.format("%s failed", commandCreate.getClass().getSimpleName()));
            ψψϕψϕψψ r0 = (ψψϕψϕψψ) commandResultExecute3.responseData();
            r0.оо043Eооо043E(this.kekKeyPair);
            return r0;
        } catch (SeosException e) {
            throw new SessionException(SessionException.Phase.AUTHENTICATION, "Failed to authenticate", e);
        }
    }

    abstract List<CommandCreator<byte[], byte[]>> remoteChain();
}
