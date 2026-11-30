package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.util.SeosException;
import java.io.ByteArrayOutputStream;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class ApduCommandResponseContext extends CommandParser<byte[]> {
    private static final Logger LOGGER = LoggerFactory.getLogger(ApduCommandResponseContext.class);
    private ByteArrayOutputStream readBuffer = new ByteArrayOutputStream();
    private final ψψϕψϕψψ sessionCrypto;

    ApduCommandResponseContext(ψψϕψϕψψ r2) {
        this.sessionCrypto = r2;
    }

    PartialCommandResult<byte[]> appendAndDecryptResponse(ApduCommand apduCommand, ApduResult apduResult) {
        if (apduResult.hasData()) {
            this.readBuffer.write(apduResult.data(), 0, apduResult.data().length);
        }
        if (apduResult.isMoreDataStatus()) {
            return new PartialCommandResult<>(new CommandResult(apduResult.status()), PartialCommandResult.State.PARTIAL_RESPONSE);
        }
        if (apduCommand.isChained()) {
            return new PartialCommandResult<>(new CommandResult(apduResult.status()), PartialCommandResult.State.PARTIAL_COMMAND);
        }
        if (apduCommand.usesSecureMessaging() && this.readBuffer.size() == 0) {
            throw new SeosException("Secure messaging response body missing");
        }
        byte[] secureData = apduCommand.usesSecureMessaging() ? SecureResponseUtil.parseSecureData(this.sessionCrypto, this.readBuffer.toByteArray(), apduResult.status(), LOGGER) : this.readBuffer.toByteArray();
        this.readBuffer.reset();
        StatusWord statusWordStatus = apduResult.status();
        if (secureData.length == 0) {
            secureData = null;
        }
        return new PartialCommandResult<>(new CommandResult(statusWordStatus, secureData), PartialCommandResult.State.FULL);
    }

    List<ApduCommand> chainAndSecureCommand(Command command, SelectionResult selectionResult, boolean z) {
        return super.chainAndSecureCommand(command, selectionResult, this.sessionCrypto, z);
    }
}
