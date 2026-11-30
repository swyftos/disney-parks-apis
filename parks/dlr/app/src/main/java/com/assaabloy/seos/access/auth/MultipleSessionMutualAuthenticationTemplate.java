package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.util.CommandCreator;
import com.assaabloy.seos.access.util.SeosException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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
    public o authenticate() throws SessionException {
        DataValidator.ofEqualSize(authenticationChain(), remoteChain(), "local commands", "remote commands");
        try {
            List<CommandCreator<byte[], byte[]>> listAuthenticationChain = authenticationChain();
            List<CommandCreator<byte[], byte[]>> listRemoteChain = remoteChain();
            CommandCreator<o, byte[]> commandCreatorFinalCreator = finalCreator();
            byte[] bArr = null;
            for (int i = 0; i < listAuthenticationChain.size(); i++) {
                CommandResult commandResultExecute = this.localSession.execute(listAuthenticationChain.get(i).create(bArr));
                SessionException.Phase phase = SessionException.Phase.AUTHENTICATION;
                MutualAuthenticationTemplate.verify(commandResultExecute, phase, "Local authentication failed at APDU #".concat(String.valueOf(i)));
                CommandResult commandResultExecute2 = this.remoteSession.execute(listRemoteChain.get(i).create((byte[]) commandResultExecute.responseData()));
                MutualAuthenticationTemplate.verify(commandResultExecute2, phase, "Remote authentication failed at APDU #".concat(String.valueOf(i)));
                bArr = (byte[]) commandResultExecute2.responseData();
            }
            Command<o> commandCreate = commandCreatorFinalCreator.create(bArr);
            CommandResult commandResultExecute3 = this.localSession.execute(commandCreate);
            MutualAuthenticationTemplate.verify(commandResultExecute3, SessionException.Phase.AUTHENTICATION, String.format("%s failed", commandCreate.getClass().getSimpleName()));
            o oVar = (o) commandResultExecute3.responseData();
            oVar.d(this.kekKeyPair);
            return oVar;
        } catch (SeosException e) {
            throw new SessionException(SessionException.Phase.AUTHENTICATION, "Failed to authenticate", e);
        }
    }

    abstract List<CommandCreator<byte[], byte[]>> remoteChain();
}
