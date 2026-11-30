package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.KekProtected;
import com.assaabloy.seos.access.commands.PseudoRandomAuthentication;
import com.assaabloy.seos.access.commands.SelectionCommands;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.InvalidCounterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeosOfflineScript {
    private static final Logger LOGGER = LoggerFactory.getLogger(SeosOfflineScript.class);
    private final boolean requireSecureMessaging;
    private SelectionResult selectionResult;
    private ψψϕψϕψψ sessionCrypto;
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

    private static class ScriptCommand {
        private final Command command;
        private final boolean requireSecureMessaging;
        private final SelectionResult selectionResult;
        private final ψψϕψϕψψ sessionCrypto;

        ScriptCommand(Command command, SelectionResult selectionResult, ψψϕψϕψψ r3, boolean z) {
            this.command = command;
            this.selectionResult = selectionResult;
            this.sessionCrypto = r3;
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

        ψψϕψϕψψ sessionCrypto() {
            return this.sessionCrypto;
        }
    }

    private enum State {
        CREATING,
        GENERATED,
        PROCESSED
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
            addSetupCommand(SelectionCommands.generalAuthenticatePseudoRandomGetChallenge(scriptParameters.getSymmetricAuthenticationKeyset(), (short) scriptParameters.getCounter(), this.selectionResult), i2, SessionException.Phase.AUTHENTICATION);
            Command<ψψϕψϕψψ> commandGeneralAuthenticatePseudoRandomAuthentication = SelectionCommands.generalAuthenticatePseudoRandomAuthentication(scriptParameters.getSymmetricAuthenticationKeyset(), scriptParameters.getCounter(), this.selectionResult, scriptParameters.isUseTestVectors());
            addSetupCommand(commandGeneralAuthenticatePseudoRandomAuthentication, i + 2, SessionException.Phase.AUTHENTICATION);
            ψψϕψϕψψ response = commandGeneralAuthenticatePseudoRandomAuthentication.parseResponse(null);
            this.sessionCrypto = response;
            response.оо043Eооо043E(scriptParameters.kekKeyPair());
        }
    }

    public SeosOfflineScript(SelectionResult selectionResult, boolean z, ψψϕψϕψψ r4) {
        this.sessionCrypto = null;
        this.selectionResult = selectionResult;
        this.requireSecureMessaging = z;
        this.sessionCrypto = r4;
    }

    private void addSessionCommand(Command command) {
        ψψϕψϕψψ r0;
        if ((command instanceof KekProtected) && (r0 = this.sessionCrypto) != null) {
            r0.оооооо043E((KekProtected) command);
        }
        this.scriptCommands.add(new ScriptCommand(command, this.selectionResult, this.sessionCrypto, this.requireSecureMessaging));
    }

    private void addSetupCommand(Command command, int i, SessionException.Phase phase) {
        this.scriptCommands.add(new ScriptCommand(command, this.selectionResult, this.sessionCrypto, this.requireSecureMessaging));
        this.commandStates.put(Integer.valueOf(i), command);
        this.commandPhases.put(Integer.valueOf(i), phase);
    }

    private void handleInitCommand(Command command, ApduCommand apduCommand, CommandResult<byte[]> commandResult) {
        if (!(command instanceof PseudoRandomAuthentication)) {
            command.parseResponse(commandResult.responseData());
            return;
        }
        ((PseudoRandomAuthentication) command).initIfdRandomsFromApduCommand(apduCommand);
        this.sessionCrypto = (ψψϕψϕψψ) command.parseResponse(commandResult.responseData());
        this.context = new ApduCommandResponseContext(this.sessionCrypto);
    }

    private Command selectCommand(ScriptParameters scriptParameters) {
        int iOrdinal = scriptParameters.getSelect().type().ordinal();
        if (iOrdinal == 0) {
            return SelectionCommands.selectAdfWithPrivacy(scriptParameters.getPrivacyKeyset(), scriptParameters.getSelect().adfOid(), scriptParameters.getSelect().additionalAdfOids());
        }
        if (iOrdinal == 1) {
            return SelectionCommands.selectGdfWithPrivacy(scriptParameters.getPrivacyKeyset());
        }
        if (iOrdinal == 3) {
            return SelectionCommands.extendedSelectAdfWithPrivacy(scriptParameters.getPrivacyKeyset(), scriptParameters.getSelect().adfOid(), scriptParameters.getSelect().additionalAdfOids());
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
        ψψϕψϕψψ r6 = this.sessionCrypto;
        if (r6 != null) {
            r6.о043Eоооо043E();
        }
        return arrayList;
    }

    public List<CommandResult<byte[]>> processScriptResult(List<ApduCommand> list, List<ApduResult> list2) throws SessionException {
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
        ψψϕψϕψψ r0 = this.sessionCrypto;
        if (r0 != null) {
            return r0.о043E043E043E043E043Eо();
        }
        return null;
    }
}
