package com.assaabloy.seos.access;

import com.assaabloy.seos.access.auth.GenesisPrivacyKeyset;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.SelectionCommands;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.domain.AlgorithmInfo;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeosConnection {
    private final ApduConnection apduConnection;
    private Session currentSession;

    public SeosConnection(ApduConnection apduConnection) {
        this.apduConnection = apduConnection;
    }

    private Session establishSession(SessionParameters sessionParameters, TerminalAkeParameters terminalAkeParameters) throws SessionException {
        Session session = this.currentSession;
        if (session != null && session.isOpen()) {
            throw new IllegalStateException("There is already an open session on this ApduConnection");
        }
        SessionImpl sessionImpl = new SessionImpl(this.apduConnection, sessionParameters.isRequireSecureMessaging() || terminalAkeParameters != null);
        if (this.apduConnection.requiresSelectAid()) {
            verifyCommandResult(sessionImpl.execute(SelectionCommands.selectSeosByAID()), "Could not select Seos");
        }
        sessionImpl.establishSession(sessionParameters, terminalAkeParameters);
        this.currentSession = sessionImpl;
        return sessionImpl;
    }

    private void verifyCommandResult(CommandResult commandResult, String str) throws SessionException {
        if (commandResult.status() != CommandResult.Status.SUCCESS) {
            throw new SessionException(SessionException.Phase.SELECT_SEOS, str);
        }
    }

    Session establishCardSession(TerminalAkeParameters terminalAkeParameters) throws SessionException {
        return establishSession(terminalAkeParameters.getCardSessionParameters(), terminalAkeParameters);
    }

    public Session establishSession(SessionParameters sessionParameters) throws SessionException {
        return establishSession(sessionParameters, null);
    }

    public AlgorithmInfo readAlgorithmInfo() {
        SelectionResult selectionResult;
        Session session = this.currentSession;
        if (session != null) {
            selectionResult = session.selectionResult();
        } else {
            SessionImpl sessionImpl = new SessionImpl(this.apduConnection, false);
            if (this.apduConnection.requiresSelectAid() && sessionImpl.execute(SelectionCommands.selectSeosByAID()).status() != CommandResult.Status.SUCCESS) {
                throw new SeosException("Could not select Seos");
            }
            CommandResult commandResultExecute = sessionImpl.execute(SelectionCommands.selectGdfWithPrivacy(new GenesisPrivacyKeyset()));
            if (commandResultExecute.status() != CommandResult.Status.SUCCESS || !commandResultExecute.hasResponseData()) {
                throw new SeosException("Failed to read Seos algorithm info");
            }
            selectionResult = (SelectionResult) commandResultExecute.responseData();
        }
        return selectionResult.algorithmInfo();
    }

    public Session resumeSession(SelectionResult selectionResult, SessionEstablishmentResult sessionEstablishmentResult, boolean z) throws SessionException {
        Session session = this.currentSession;
        if (session != null && session.isOpen()) {
            throw new IllegalStateException("There is already an open session on this ApduConnection");
        }
        SessionImpl sessionImpl = new SessionImpl(this.apduConnection, z);
        if (this.apduConnection.requiresSelectAid()) {
            verifyCommandResult(sessionImpl.execute(SelectionCommands.selectSeosByAID()), "Could not select Seos");
        }
        sessionImpl.resumeSession(selectionResult, sessionEstablishmentResult, z);
        this.currentSession = sessionImpl;
        return sessionImpl;
    }
}
