package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class AkeInTerminalModeEphemeralExchangeToTerminal implements Command<byte[]> {
    private static final byte[] CALLENGE_TAG;
    private static final byte[] CHALLENGE_TAG_CONTENT;
    private final boolean global;
    private final KeyNumber keyNumber;

    static {
        byte[] bArr = {0};
        CHALLENGE_TAG_CONTENT = bArr;
        CALLENGE_TAG = Arrays.concatenate(a.a.toBytes(), bArr);
    }

    AkeInTerminalModeEphemeralExchangeToTerminal(KeyNumber keyNumber, boolean z) {
        this.keyNumber = keyNumber;
        this.global = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) throws IOException {
        ApduCommand apduCommandGeneralAuthenticateEccTerminalMode = SeosApduFactory.generalAuthenticateEccTerminalMode(this.keyNumber.keyReference(this.global));
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(a.d.toBytes());
        byte[] bArr = CALLENGE_TAG;
        apduCommandGeneralAuthenticateEccTerminalMode.setData(fluentOutputStreamWrite.writeLength(bArr.length).write(bArr).toByteArray());
        return apduCommandGeneralAuthenticateEccTerminalMode;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        if (a.c(bArr).c(a.a)) {
            return bArr;
        }
        throw new SeosException("Invalid response, expected challenge tag in the authentication template");
    }
}
