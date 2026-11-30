package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.KekProtected;
import com.assaabloy.seos.access.commands.PseudoRandomAuthentication;
import com.assaabloy.seos.access.commands.SelectionCommands;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.util.InvalidCounterException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes13.dex */
public class SeosOfflineScript {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final Logger LOGGER;
    private final boolean requireSecureMessaging;
    private SelectionResult selectionResult;
    private o sessionCrypto;
    private final List<ScriptCommand> scriptCommands = new ArrayList();
    private ApduCommandResponseContext context = null;
    private State state = State.CREATING;
    private final Map<Integer, Command> commandStates = new HashMap();
    private final Map<Integer, SessionException.Phase> commandPhases = new HashMap();

    /* JADX INFO: renamed from: com.assaabloy.seos.access.SeosOfflineScript$1, reason: invalid class name */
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
        }
    }

    static class ScriptCommand {
        private final Command command;
        private final boolean requireSecureMessaging;
        private final SelectionResult selectionResult;
        private final o sessionCrypto;

        ScriptCommand(Command command, SelectionResult selectionResult, o oVar, boolean z) {
            this.command = command;
            this.selectionResult = selectionResult;
            this.sessionCrypto = oVar;
            this.requireSecureMessaging = z;
        }

        Command command() {
            return this.command;
        }

        boolean isRequireSecureMessaging() {
            return this.requireSecureMessaging;
        }

        SelectionResult selectionResult() {
            return this.selectionResult;
        }

        o sessionCrypto() {
            return this.sessionCrypto;
        }
    }

    enum State {
        CREATING,
        GENERATED,
        PROCESSED
    }

    static {
        init$0();
        LOGGER = LoggerFactory.getLogger(SeosOfflineScript.class);
    }

    public SeosOfflineScript(ScriptParameters scriptParameters) {
        this.sessionCrypto = null;
        this.requireSecureMessaging = scriptParameters.isRequireSecureMessaging();
        int i = 0;
        if (scriptParameters.isSelectApplet()) {
            addSetupCommand(SelectionCommands.selectSeosByAID(), 0, SessionException.Phase.SELECT_SEOS);
            i = 1;
        }
        int i2 = i + 1;
        addSetupCommand(selectCommand(scriptParameters), i, SessionException.Phase.SELECT_DF);
        if (scriptParameters.getSymmetricAuthenticationKeyset() != null) {
            this.selectionResult = scriptParameters.selectionResult();
            Command<byte[]> commandGeneralAuthenticatePseudoRandomGetChallenge = SelectionCommands.generalAuthenticatePseudoRandomGetChallenge(scriptParameters.getSymmetricAuthenticationKeyset(), (short) scriptParameters.getCounter(), this.selectionResult);
            SessionException.Phase phase = SessionException.Phase.AUTHENTICATION;
            addSetupCommand(commandGeneralAuthenticatePseudoRandomGetChallenge, i2, phase);
            Command<o> commandGeneralAuthenticatePseudoRandomAuthentication = SelectionCommands.generalAuthenticatePseudoRandomAuthentication(scriptParameters.getSymmetricAuthenticationKeyset(), scriptParameters.getCounter(), this.selectionResult, scriptParameters.isUseTestVectors());
            addSetupCommand(commandGeneralAuthenticatePseudoRandomAuthentication, i + 2, phase);
            o response = commandGeneralAuthenticatePseudoRandomAuthentication.parseResponse(null);
            this.sessionCrypto = response;
            response.d(scriptParameters.kekKeyPair());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void a(int r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = com.assaabloy.seos.access.SeosOfflineScript.$$a
            int r7 = r7 * 4
            int r7 = r7 + 61
            int r9 = r9 * 3
            int r9 = 99 - r9
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r9
            r4 = r2
            r9 = r8
            goto L2c
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r6
        L2c:
            int r3 = -r3
            int r8 = r8 + r3
            int r9 = r9 + 1
            int r8 = r8 + (-3)
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosOfflineScript.a(int, short, int, java.lang.Object[]):void");
    }

    private void addSessionCommand(Command command) {
        o oVar;
        if ((command instanceof KekProtected) && (oVar = this.sessionCrypto) != null) {
            oVar.a((KekProtected) command);
        }
        this.scriptCommands.add(new ScriptCommand(command, this.selectionResult, this.sessionCrypto, this.requireSecureMessaging));
    }

    private void addSetupCommand(Command command, int i, SessionException.Phase phase) {
        this.scriptCommands.add(new ScriptCommand(command, this.selectionResult, this.sessionCrypto, this.requireSecureMessaging));
        this.commandStates.put(Integer.valueOf(i), command);
        this.commandPhases.put(Integer.valueOf(i), phase);
    }

    private void handleInitCommand(Command command, ApduCommand apduCommand, CommandResult<byte[]> commandResult) {
        byte b = $$a[54];
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        if (!Class.forName((String) objArr[0]).isInstance(command)) {
            command.parseResponse(commandResult.responseData());
            return;
        }
        ((PseudoRandomAuthentication) command).initIfdRandomsFromApduCommand(apduCommand);
        this.sessionCrypto = (o) command.parseResponse(commandResult.responseData());
        this.context = new ApduCommandResponseContext(this.sessionCrypto);
    }

    static void init$0() {
        $$a = new byte[]{87, 1, 126, SeosApduFactory.INS_SELECT_ADF, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -72, 11, -13, -7, 66, -54, -5, -3, -5, -17, -3, 66, -56, -15, -1, -3, 9, -16, 7, -18, 66, SeosApduFactory.INS_PUT_DATA, -38, 11, SeosApduFactory.INS_REMOVE, 14, -14, 26, -18, -16, 7, -14, -1, 41, -55, -2, 9, 0, -12, -9, 8, 3, -1, -22, 8, -9, -2};
        $$b = 113;
    }

    private Command selectCommand(ScriptParameters scriptParameters) {
        int i = AnonymousClass1.$SwitchMap$com$assaabloy$seos$access$Select$Type[scriptParameters.getSelect().type().ordinal()];
        if (i == 1) {
            return SelectionCommands.selectAdfWithPrivacy(scriptParameters.getPrivacyKeyset(), scriptParameters.getSelect().adfOid(), scriptParameters.getSelect().additionalAdfOids());
        }
        if (i == 2) {
            return SelectionCommands.extendedSelectAdfWithPrivacy(scriptParameters.getPrivacyKeyset(), scriptParameters.getSelect().adfOid(), scriptParameters.getSelect().additionalAdfOids());
        }
        if (i == 3) {
            return SelectionCommands.selectGdfWithPrivacy(scriptParameters.getPrivacyKeyset());
        }
        throw new IllegalStateException("Unknown selection type");
    }

    public SeosOfflineScript addScriptCommand(Command command) {
        if (this.state != State.CREATING) {
            throw new IllegalStateException("The script has already been committed");
        }
        addSessionCommand(command);
        return this;
    }

    Map<Integer, Command> commandStates() {
        return this.commandStates;
    }

    public List<ApduCommand> generateScript() {
        State state = this.state;
        if (state == State.PROCESSED) {
            throw new IllegalStateException("Script has already been executed");
        }
        State state2 = State.GENERATED;
        if (state == state2) {
            throw new IllegalStateException("The script has already been generated");
        }
        this.state = state2;
        ArrayList arrayList = new ArrayList();
        for (ScriptCommand scriptCommand : this.scriptCommands) {
            List<ApduCommand> listChainAndSecureCommand = new ApduCommandResponseContext(scriptCommand.sessionCrypto()).chainAndSecureCommand(scriptCommand.command(), scriptCommand.selectionResult(), scriptCommand.isRequireSecureMessaging());
            if (LOGGER.isDebugEnabled()) {
                Iterator<ApduCommand> it = listChainAndSecureCommand.iterator();
                while (it.hasNext()) {
                    it.next().toHexString();
                }
            }
            arrayList.addAll(listChainAndSecureCommand);
        }
        o oVar = this.sessionCrypto;
        if (oVar != null) {
            oVar.c();
        }
        return arrayList;
    }

    public List<CommandResult<byte[]>> processScriptResult(List<ApduCommand> list, List<ApduResult> list2) throws IOException, SessionException {
        this.state = State.PROCESSED;
        if (list2 == null) {
            throw new IllegalArgumentException("apduResults must not be null");
        }
        ArrayList arrayList = new ArrayList();
        this.context = new ApduCommandResponseContext(this.sessionCrypto);
        int i = 0;
        for (ApduResult apduResult : list2) {
            try {
                apduResult.toHexString();
                PartialCommandResult<byte[]> partialCommandResultAppendAndDecryptResponse = this.context.appendAndDecryptResponse(list.get(i), apduResult);
                if (partialCommandResultAppendAndDecryptResponse.state() == PartialCommandResult.State.FULL) {
                    Command command = this.commandStates.get(Integer.valueOf(i));
                    CommandResult<byte[]> commandResultResult = partialCommandResultAppendAndDecryptResponse.result();
                    if (command == null) {
                        arrayList.add(commandResultResult);
                    } else {
                        handleInitCommand(command, list.get(i), commandResultResult);
                    }
                }
                if (partialCommandResultAppendAndDecryptResponse.state() != PartialCommandResult.State.PARTIAL_RESPONSE) {
                    i++;
                }
            } catch (InvalidCounterException e) {
                throw new AuthenticationCounterException(e.expectedCounter());
            } catch (RuntimeException e2) {
                SessionException.Phase phase = this.commandPhases.get(Integer.valueOf(i));
                if (phase != null) {
                    throw new SessionException(phase, "Failed to process script results", e2);
                }
                throw e2;
            }
        }
        return arrayList;
    }

    public SessionEstablishmentResult sessionKeys() {
        o oVar = this.sessionCrypto;
        if (oVar != null) {
            return oVar.a();
        }
        return null;
    }

    public SeosOfflineScript(SelectionResult selectionResult, boolean z, o oVar) {
        this.sessionCrypto = null;
        this.selectionResult = selectionResult;
        this.requireSecureMessaging = z;
        this.sessionCrypto = oVar;
    }
}
