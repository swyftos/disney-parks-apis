package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.util.CommandCreator;
import com.assaabloy.seos.access.util.SeosException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    public o authenticate() throws SessionException {
        try {
            List<CommandCreator<byte[], byte[]>> listAuthenticationChain = authenticationChain();
            CommandCreator<o, byte[]> commandCreatorFinalCreator = finalCreator();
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
            Command<o> commandCreate2 = commandCreatorFinalCreator.create(bArr);
            CommandResult commandResultExecute2 = this.session.execute(commandCreate2);
            verify(commandResultExecute2, SessionException.Phase.AUTHENTICATION, String.format("%s failed", commandCreate2.getClass().getSimpleName()));
            o oVar = (o) commandResultExecute2.responseData();
            oVar.d(this.kekKeyPair);
            return oVar;
        } catch (SeosException e) {
            throw new SessionException(SessionException.Phase.AUTHENTICATION, "Failed to authenticate", e);
        }
    }

    abstract List<CommandCreator<byte[], byte[]>> authenticationChain();

    abstract CommandCreator<o, byte[]> finalCreator();
}
