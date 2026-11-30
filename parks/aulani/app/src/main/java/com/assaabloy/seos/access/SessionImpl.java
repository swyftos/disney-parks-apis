package com.assaabloy.seos.access;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.auth.MutualAuthenticationFactory;
import com.assaabloy.seos.access.auth.MutualAuthenticationTemplate;
import com.assaabloy.seos.access.commands.AkeInTerminalModeCommand;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.KekProtected;
import com.assaabloy.seos.access.commands.ResetFilesystemCommand;
import com.assaabloy.seos.access.commands.SelectionCommands;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ήςήςςςς;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class SessionImpl implements Session {
    private static final Logger LOGGER = LoggerFactory.getLogger(SessionImpl.class);
    private final ApduConnection connection;
    private boolean globalAuthentication;
    private boolean isOpen = true;
    private boolean requireSecureMessaging;
    private SelectionResult selectionResult;
    private Select.Type selectionType;
    private ψψϕψϕψψ sessionCrypto;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.SessionImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$seos$access$Select$Type;

        static {
            int[] iArr = new int[Select.Type.values().length];
            $SwitchMap$com$assaabloy$seos$access$Select$Type = iArr;
            try {
                iArr[Select.Type.ADF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$Select$Type[Select.Type.EXTENDED_ADF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$Select$Type[Select.Type.GDF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$Select$Type[Select.Type.EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    SessionImpl(ApduConnection apduConnection, boolean z) {
        if (apduConnection == null) {
            throw new IllegalArgumentException("ApduConnection must be specified");
        }
        this.requireSecureMessaging = z;
        this.connection = apduConnection;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    private void authenticate(SessionParameters sessionParameters, TerminalAkeParameters terminalAkeParameters) throws SessionException {
        boolean zIsGlobalKeyReference;
        MutualAuthenticationTemplate mutualAuthenticationTemplateCreateAuthenticationTemplate;
        if (terminalAkeParameters == null) {
            if (sessionParameters.getAuthenticationKeyset() != null) {
                zIsGlobalKeyReference = sessionParameters.getAuthenticationKeyset().isGlobalKeyReference();
            }
            mutualAuthenticationTemplateCreateAuthenticationTemplate = createAuthenticationTemplate(sessionParameters, terminalAkeParameters, this, this.selectionResult);
            if (mutualAuthenticationTemplateCreateAuthenticationTemplate != null) {
                this.sessionCrypto = mutualAuthenticationTemplateCreateAuthenticationTemplate.authenticate();
            }
        }
        zIsGlobalKeyReference = terminalAkeParameters.getCardGlobalKey().booleanValue();
        this.globalAuthentication = zIsGlobalKeyReference;
        mutualAuthenticationTemplateCreateAuthenticationTemplate = createAuthenticationTemplate(sessionParameters, terminalAkeParameters, this, this.selectionResult);
        if (mutualAuthenticationTemplateCreateAuthenticationTemplate != null) {
            this.sessionCrypto = mutualAuthenticationTemplateCreateAuthenticationTemplate.authenticate();
        }
    }

    private static MutualAuthenticationTemplate createAuthenticationTemplate(SessionParameters sessionParameters, TerminalAkeParameters terminalAkeParameters, Session session, SelectionResult selectionResult) {
        if (terminalAkeParameters != null) {
            return MutualAuthenticationFactory.createTerminalAuthentication(terminalAkeParameters.getTerminalSession(), sessionParameters.getKekKeyPair(), session, terminalAkeParameters);
        }
        if (sessionParameters.getAuthenticationKeyset() != null) {
            return MutualAuthenticationFactory.createTemplate(!sessionParameters.isUseAkeAuthentication(), session, sessionParameters.getKekKeyPair(), sessionParameters.getAuthenticationKeyset(), selectionResult, sessionParameters.isUseTestVectors(), sessionParameters.isTerminalPrivacyDisabled(), sessionParameters.isUseDynamicKek());
        }
        return null;
    }

    private <T> CommandResult<T> doTerminalAuthentication(Command<T> command) {
        TerminalAkeParameters parameters = ((AkeInTerminalModeCommand) command).getParameters();
        SeosConnection cardSeosConnection = parameters.getCardSeosConnection();
        try {
            parameters.setTerminalSession(this);
            return new CommandResult<>(StatusWord.NO_ERROR, cardSeosConnection.establishCardSession(parameters));
        } catch (SessionException e) {
            throw new SeosException("Failed to perform terminal connection", e);
        }
    }

    private <T> CommandResult<T> processResponses(SingleCommandResponseParser<T> singleCommandResponseParser, Command<T> command, List<ApduResult> list) {
        Iterator<ApduResult> it = list.iterator();
        PartialCommandResult<T> partialCommandResultAppendAndDecryptResponse = null;
        while (it.hasNext()) {
            partialCommandResultAppendAndDecryptResponse = singleCommandResponseParser.appendAndDecryptResponse(command, it.next());
            if (partialCommandResultAppendAndDecryptResponse.isPartial() && !it.hasNext()) {
                throw new SeosException("Command expected more APDU responses, but none were available");
            }
            if (!partialCommandResultAppendAndDecryptResponse.isPartial() && it.hasNext()) {
                throw new SeosException("Command does not expect more APDU responses, but there are more responses available");
            }
        }
        return partialCommandResultAppendAndDecryptResponse != null ? partialCommandResultAppendAndDecryptResponse.result() : new CommandResult<>(StatusWord.UNKNOWN);
    }

    private void resetPreviousAuthenticationState() {
        if (this.sessionCrypto == null || this.globalAuthentication || this.selectionType == Select.Type.GDF) {
            return;
        }
        this.sessionCrypto = null;
        this.globalAuthentication = false;
    }

    private void select(SessionParameters sessionParameters) throws SessionException {
        CommandResult commandResultExecute;
        SelectionResult selectionResult;
        try {
            resetPreviousAuthenticationState();
            int iOrdinal = sessionParameters.getSelect().type().ordinal();
            if (iOrdinal == 0) {
                commandResultExecute = execute(SelectionCommands.selectAdfWithPrivacy(sessionParameters.getPrivacyKeyset(), sessionParameters.getSelect().adfOid(), sessionParameters.getSelect().additionalAdfOids()));
                verifyCommandResult(commandResultExecute, SessionException.Phase.SELECT_DF, "Failed to select ADF");
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        CommandResult commandResultExecute2 = execute(SelectionCommands.selectGdfWithPrivacy(sessionParameters.getPrivacyKeyset()));
                        verifyCommandResult(commandResultExecute2, SessionException.Phase.SELECT_DF, "Failed to select GDF");
                        selectionResult = (SelectionResult) commandResultExecute2.responseData();
                        verifyCommandResult(execute(SelectionCommands.selectGdf()), SessionException.Phase.SELECT_DF, "Failed to select GDF");
                    } else {
                        if (iOrdinal != 3) {
                            throw new IllegalStateException("Unknown selection type");
                        }
                        commandResultExecute = execute(SelectionCommands.extendedSelectAdfWithPrivacy(sessionParameters.getPrivacyKeyset(), sessionParameters.getSelect().adfOid(), sessionParameters.getSelect().additionalAdfOids()));
                        verifyCommandResult(commandResultExecute, SessionException.Phase.SELECT_DF, "Failed to select ADF");
                    }
                    sessionParameters.getSelect().type();
                    this.selectionResult = selectionResult;
                    this.selectionType = sessionParameters.getSelect().type();
                }
                commandResultExecute = execute(SelectionCommands.selectGdfWithPrivacy(sessionParameters.getPrivacyKeyset()));
                verifyCommandResult(commandResultExecute, SessionException.Phase.SELECT_DF, "Failed to select GDF");
            }
            selectionResult = (SelectionResult) commandResultExecute.responseData();
            sessionParameters.getSelect().type();
            this.selectionResult = selectionResult;
            this.selectionType = sessionParameters.getSelect().type();
        } catch (SeosException e) {
            throw new SessionException(SessionException.Phase.SELECT_DF, GeneratedOutlineSupport.outline1("Failed to select ").append(sessionParameters.getSelect().type()).toString(), e);
        }
    }

    private ApduResult sendAndLog(ApduCommand apduCommand) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ApduResult apduResultSend = this.connection.send(apduCommand);
        Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        if (apduResultSend != null) {
            return apduResultSend;
        }
        throw new SeosException(GeneratedOutlineSupport.outline1("ApduConnection returned null while sending command").append(apduCommand.toHexString()).toString());
    }

    private List<ApduResult> sendCommands(List<ApduCommand> list) throws IOException {
        ApduResult apduResultSendAndLog;
        ArrayList arrayList = new ArrayList();
        for (ApduCommand responseCommand : list) {
            while (true) {
                apduResultSendAndLog = sendAndLog(responseCommand);
                arrayList.add(apduResultSendAndLog);
                if (!apduResultSendAndLog.isMoreDataStatus()) {
                    break;
                }
                responseCommand = SeosApduFactory.getResponseCommand(apduResultSendAndLog.status());
            }
            if (apduResultSendAndLog.isErrorStatus()) {
                break;
            }
        }
        return arrayList;
    }

    private void verifyCommandResult(CommandResult commandResult, SessionException.Phase phase, String str) throws SessionException {
        if (commandResult.status() != CommandResult.Status.SUCCESS) {
            throw new SessionException(phase, str);
        }
    }

    @Override // com.assaabloy.seos.access.Session
    public void close() {
        this.isOpen = false;
    }

    synchronized void establishSession(SessionParameters sessionParameters, TerminalAkeParameters terminalAkeParameters) throws SessionException {
        select(sessionParameters);
        authenticate(sessionParameters, terminalAkeParameters);
    }

    @Override // com.assaabloy.seos.access.Session
    public synchronized <T> CommandResult<T> execute(Command<T> command) {
        ψψϕψϕψψ r0;
        if (!this.isOpen) {
            throw new IllegalStateException("Session is closed");
        }
        try {
            if (command instanceof AkeInTerminalModeCommand) {
                return doTerminalAuthentication(command);
            }
            if ((command instanceof KekProtected) && (r0 = this.sessionCrypto) != null) {
                r0.оооооо043E((KekProtected) command);
            }
            SingleCommandResponseParser<T> singleCommandResponseParser = new SingleCommandResponseParser<>(this.sessionCrypto, this.requireSecureMessaging);
            List<ApduResult> listSendCommands = sendCommands(singleCommandResponseParser.chainAndSecureCommand(command, this.selectionResult));
            if (command instanceof ResetFilesystemCommand) {
                close();
            }
            return processResponses(singleCommandResponseParser, command, listSendCommands);
        } catch (IOException e) {
            throw new SeosException(e);
        }
    }

    @Override // com.assaabloy.seos.access.Session
    public boolean isOpen() {
        return this.isOpen;
    }

    @Override // com.assaabloy.seos.access.Session
    public synchronized void reSelect(SessionParameters sessionParameters) throws SessionException {
        if (!this.isOpen) {
            throw new IllegalStateException("Session is closed");
        }
        select(sessionParameters);
        authenticate(sessionParameters, null);
        this.requireSecureMessaging = this.requireSecureMessaging && !sessionParameters.isSecureMessagingDisabled();
    }

    synchronized void resumeSession(SelectionResult selectionResult, SessionEstablishmentResult sessionEstablishmentResult, boolean z) {
        this.selectionResult = selectionResult;
        this.sessionCrypto = ήςήςςςς.Ѽ047CѼѼ047C047C047C(sessionEstablishmentResult);
        this.requireSecureMessaging = z;
    }

    @Override // com.assaabloy.seos.access.Session
    public synchronized SelectionResult selectionResult() {
        return this.selectionResult;
    }

    synchronized void setSelectionResult(SelectionResult selectionResult) {
        this.selectionResult = selectionResult;
    }

    synchronized void setSessionCrypto(ψψϕψϕψψ r1) {
        this.sessionCrypto = r1;
    }
}
