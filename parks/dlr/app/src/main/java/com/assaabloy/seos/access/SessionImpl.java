package com.assaabloy.seos.access;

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
import com.assaabloy.seos.access.internal.b.b;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class SessionImpl implements Session {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final Logger LOGGER;
    private final ApduConnection connection;
    private boolean globalAuthentication;
    private boolean isOpen = true;
    private boolean requireSecureMessaging;
    private SelectionResult selectionResult;
    private Select.Type selectionType;
    private o sessionCrypto;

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

    static {
        init$0();
        LOGGER = LoggerFactory.getLogger(SessionImpl.class);
    }

    SessionImpl(ApduConnection apduConnection, boolean z) {
        if (apduConnection == null) {
            throw new IllegalArgumentException("ApduConnection must be specified");
        }
        this.requireSecureMessaging = z;
        this.connection = apduConnection;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void a(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r8 = 3 - r8
            byte[] r0 = com.assaabloy.seos.access.SessionImpl.$$a
            int r6 = r6 * 2
            int r6 = 99 - r6
            int r7 = r7 * 3
            int r1 = 59 - r7
            byte[] r1 = new byte[r1]
            int r7 = 58 - r7
            r2 = 0
            if (r0 != 0) goto L1a
            r6 = r7
            r3 = r0
            r4 = r2
            r0 = r8
            goto L33
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L2a:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L33:
            int r8 = -r8
            int r6 = r6 + r8
            int r6 = r6 + (-3)
            r8 = r0
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SessionImpl.a(short, byte, int, java.lang.Object[]):void");
    }

    private void authenticate(SessionParameters sessionParameters, TerminalAkeParameters terminalAkeParameters) throws SessionException {
        if (terminalAkeParameters != null) {
            this.globalAuthentication = terminalAkeParameters.getCardGlobalKey().booleanValue();
        } else if (sessionParameters.getAuthenticationKeyset() != null) {
            this.globalAuthentication = sessionParameters.getAuthenticationKeyset().isGlobalKeyReference();
        }
        MutualAuthenticationTemplate mutualAuthenticationTemplateCreateAuthenticationTemplate = createAuthenticationTemplate(sessionParameters, terminalAkeParameters, this, this.selectionResult);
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

    static void init$0() {
        $$a = new byte[]{87, -73, -5, -25, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -72, 11, -13, -7, 66, -54, -5, -3, -5, -17, -3, 66, -56, -15, -1, -3, 9, -16, 7, -18, 66, -22, -45, 3, 25, -40, 23, -20, -16, 2, 1, -8, 10, -14, 28, SeosApduFactory.INS_PUT_DATA, 8, -4, 31, -47, -1, -3, 9, -16, 7};
        $$b = 59;
    }

    private <T> CommandResult<T> processResponses(SingleCommandResponseParser<T> singleCommandResponseParser, Command<T> command, List<ApduResult> list) throws IOException {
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
        SelectionResult selectionResult;
        try {
            resetPreviousAuthenticationState();
            int i = AnonymousClass1.$SwitchMap$com$assaabloy$seos$access$Select$Type[sessionParameters.getSelect().type().ordinal()];
            if (i == 1) {
                CommandResult commandResultExecute = execute(SelectionCommands.selectAdfWithPrivacy(sessionParameters.getPrivacyKeyset(), sessionParameters.getSelect().adfOid(), sessionParameters.getSelect().additionalAdfOids()));
                verifyCommandResult(commandResultExecute, SessionException.Phase.SELECT_DF, "Failed to select ADF");
                selectionResult = (SelectionResult) commandResultExecute.responseData();
            } else if (i == 2) {
                CommandResult commandResultExecute2 = execute(SelectionCommands.extendedSelectAdfWithPrivacy(sessionParameters.getPrivacyKeyset(), sessionParameters.getSelect().adfOid(), sessionParameters.getSelect().additionalAdfOids()));
                verifyCommandResult(commandResultExecute2, SessionException.Phase.SELECT_DF, "Failed to select ADF");
                selectionResult = (SelectionResult) commandResultExecute2.responseData();
            } else if (i == 3) {
                CommandResult commandResultExecute3 = execute(SelectionCommands.selectGdfWithPrivacy(sessionParameters.getPrivacyKeyset()));
                verifyCommandResult(commandResultExecute3, SessionException.Phase.SELECT_DF, "Failed to select GDF");
                selectionResult = (SelectionResult) commandResultExecute3.responseData();
            } else {
                if (i != 4) {
                    throw new IllegalStateException("Unknown selection type");
                }
                CommandResult commandResultExecute4 = execute(SelectionCommands.selectGdfWithPrivacy(sessionParameters.getPrivacyKeyset()));
                SessionException.Phase phase = SessionException.Phase.SELECT_DF;
                verifyCommandResult(commandResultExecute4, phase, "Failed to select GDF");
                selectionResult = (SelectionResult) commandResultExecute4.responseData();
                verifyCommandResult(execute(SelectionCommands.selectGdf()), phase, "Failed to select GDF");
            }
            sessionParameters.getSelect().type();
            this.selectionResult = selectionResult;
            this.selectionType = sessionParameters.getSelect().type();
        } catch (SeosException e) {
            SessionException.Phase phase2 = SessionException.Phase.SELECT_DF;
            StringBuilder sb = new StringBuilder("Failed to select ");
            sb.append(sessionParameters.getSelect().type());
            throw new SessionException(phase2, sb.toString(), e);
        }
    }

    private ApduResult sendAndLog(ApduCommand apduCommand) throws IOException {
        ApduResult apduResultSend = this.connection.send(apduCommand);
        if (apduResultSend != null) {
            return apduResultSend;
        }
        StringBuilder sb = new StringBuilder("ApduConnection returned null while sending command");
        sb.append(apduCommand.toHexString());
        throw new SeosException(sb.toString());
    }

    private List<ApduResult> sendCommands(List<ApduCommand> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<ApduCommand> it = list.iterator();
        while (it.hasNext()) {
            ApduResult apduResultSendAndLog = sendAndLog(it.next());
            arrayList.add(apduResultSendAndLog);
            while (apduResultSendAndLog.isMoreDataStatus()) {
                apduResultSendAndLog = sendAndLog(SeosApduFactory.getResponseCommand(apduResultSendAndLog.status()));
                arrayList.add(apduResultSendAndLog);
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
        o oVar;
        if (!this.isOpen) {
            throw new IllegalStateException("Session is closed");
        }
        try {
            byte b = (byte) ($$a[47] - 1);
            byte b2 = b;
            Object[] objArr = new Object[1];
            a(b, b2, b2, objArr);
            if (Class.forName((String) objArr[0]).isInstance(command)) {
                return doTerminalAuthentication(command);
            }
            if ((command instanceof KekProtected) && (oVar = this.sessionCrypto) != null) {
                oVar.a((KekProtected) command);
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
        try {
            if (!this.isOpen) {
                throw new IllegalStateException("Session is closed");
            }
            select(sessionParameters);
            authenticate(sessionParameters, null);
            this.requireSecureMessaging = this.requireSecureMessaging && !sessionParameters.isSecureMessagingDisabled();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    synchronized void resumeSession(SelectionResult selectionResult, SessionEstablishmentResult sessionEstablishmentResult, boolean z) {
        this.selectionResult = selectionResult;
        this.sessionCrypto = b.d(sessionEstablishmentResult);
        this.requireSecureMessaging = z;
    }

    @Override // com.assaabloy.seos.access.Session
    public synchronized SelectionResult selectionResult() {
        return this.selectionResult;
    }

    synchronized void setSelectionResult(SelectionResult selectionResult) {
        this.selectionResult = selectionResult;
    }

    synchronized void setSessionCrypto(o oVar) {
        this.sessionCrypto = oVar;
    }
}
