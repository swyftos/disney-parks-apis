package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.util.CommandCreator;
import com.assaabloy.seos.access.util.SeosException;
import java.util.Iterator;
import java.util.List;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public abstract class MutualAuthenticationTemplate {
    private final SymmetricKeyPair kekKeyPair;
    private final Session session;

    MutualAuthenticationTemplate(Session session, SymmetricKeyPair symmetricKeyPair) {
        this.session = session;
        this.kekKeyPair = symmetricKeyPair;
    }

    static void verify(CommandResult commandResult, SessionException.Phase phase, String str) throws SessionException {
        if (commandResult.status() != CommandResult.Status.SUCCESS) {
            throw new SessionException(phase, str);
        }
    }

    public ψψϕψϕψψ authenticate() throws SessionException {
        try {
            List<CommandCreator<byte[], byte[]>> listAuthenticationChain = authenticationChain();
            CommandCreator<ψψϕψϕψψ, byte[]> commandCreatorFinalCreator = finalCreator();
            Iterator<CommandCreator<byte[], byte[]>> it = listAuthenticationChain.iterator();
            byte[] bArr = null;
            while (it.hasNext()) {
                Command<byte[]> commandCreate = it.next().create(bArr);
                if (commandCreate != null) {
                    CommandResult commandResultExecute = this.session.execute(commandCreate);
                    verify(commandResultExecute, SessionException.Phase.AUTHENTICATION, String.format("%s failed", commandCreate.getClass().getSimpleName()));
                    bArr = (byte[]) commandResultExecute.responseData();
                }
            }
            Command<ψψϕψϕψψ> commandCreate2 = commandCreatorFinalCreator.create(bArr);
            CommandResult commandResultExecute2 = this.session.execute(commandCreate2);
            verify(commandResultExecute2, SessionException.Phase.AUTHENTICATION, String.format("%s failed", commandCreate2.getClass().getSimpleName()));
            ψψϕψϕψψ r0 = (ψψϕψϕψψ) commandResultExecute2.responseData();
            r0.оо043Eооо043E(this.kekKeyPair);
            return r0;
        } catch (SeosException e) {
            throw new SessionException(SessionException.Phase.AUTHENTICATION, "Failed to authenticate", e);
        }
    }

    abstract List<CommandCreator<byte[], byte[]>> authenticationChain();

    abstract CommandCreator<ψψϕψϕψψ, byte[]> finalCreator();
}
