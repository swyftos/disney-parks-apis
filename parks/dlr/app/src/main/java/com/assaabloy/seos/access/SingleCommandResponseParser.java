package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class SingleCommandResponseParser<T> extends CommandParser<T> {
    private static final Logger LOGGER = LoggerFactory.getLogger(SingleCommandResponseParser.class);
    private final boolean requireSecureMessaging;
    private final o sessionCrypto;
    private ByteArrayOutputStream readBuffer = new ByteArrayOutputStream();
    private int responsesToProcess = -1;

    SingleCommandResponseParser(o oVar, boolean z) {
        this.sessionCrypto = oVar;
        this.requireSecureMessaging = z;
    }

    private boolean useSecureMessaging(Command<T> command) {
        return this.requireSecureMessaging && this.sessionCrypto != null && command.supportsSecureMessaging();
    }

    PartialCommandResult<T> appendAndDecryptResponse(Command<T> command, ApduResult apduResult) throws IOException {
        if (this.responsesToProcess == -1) {
            throw new IllegalStateException("response parser is uninitialized");
        }
        if (apduResult.hasData()) {
            this.readBuffer.write(apduResult.data(), 0, apduResult.data().length);
        }
        if (!apduResult.isValidStatus()) {
            return new PartialCommandResult<>(new CommandResult(apduResult.status()), apduResult.isMoreDataStatus() ? PartialCommandResult.State.PARTIAL_RESPONSE : PartialCommandResult.State.FULL);
        }
        int i = this.responsesToProcess - 1;
        this.responsesToProcess = i;
        if (i <= 0) {
            return new PartialCommandResult<>(new CommandResult(apduResult.status(), command.parseResponse(useSecureMessaging(command) ? SecureResponseUtil.parseSecureData(this.sessionCrypto, this.readBuffer.toByteArray(), apduResult.status(), LOGGER) : this.readBuffer.toByteArray()), apduResult.toHexString()), PartialCommandResult.State.FULL);
        }
        return new PartialCommandResult<>(new CommandResult(apduResult.status()), PartialCommandResult.State.PARTIAL_RESPONSE);
    }

    List<ApduCommand> chainAndSecureCommand(Command<T> command, SelectionResult selectionResult) throws IOException {
        List<ApduCommand> listChainAndSecureCommand = super.chainAndSecureCommand(command, selectionResult, this.sessionCrypto, this.requireSecureMessaging);
        this.readBuffer = new ByteArrayOutputStream();
        this.responsesToProcess = listChainAndSecureCommand.size();
        return listChainAndSecureCommand;
    }
}
