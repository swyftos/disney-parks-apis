package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import org.bouncycastle.util.Arrays;
import νεββρλνλοϕγώγθθ.ήςςήςςς;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AkeInTerminalModeEphemeralExchangeToTerminal implements Command<byte[]> {
    private static final byte[] CALLENGE_TAG;
    private static final byte[] CHALLENGE_TAG_CONTENT;
    private final boolean global;
    private final KeyNumber keyNumber;

    static {
        byte[] bArr = {0};
        CHALLENGE_TAG_CONTENT = bArr;
        CALLENGE_TAG = Arrays.concatenate(ήςςήςςς.чч044704470447ч0447.toBytes(), bArr);
    }

    AkeInTerminalModeEphemeralExchangeToTerminal(KeyNumber keyNumber, boolean z) {
        this.keyNumber = keyNumber;
        this.global = z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandGeneralAuthenticateEccTerminalMode = SeosApduFactory.generalAuthenticateEccTerminalMode(this.keyNumber.keyReference(this.global));
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(ήςςήςςς.ччч04470447ч0447.toBytes());
        byte[] bArr = CALLENGE_TAG;
        apduCommandGeneralAuthenticateEccTerminalMode.setData(fluentOutputStreamWrite.writeLength(bArr.length).write(bArr).toByteArray());
        return apduCommandGeneralAuthenticateEccTerminalMode;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        if (ήςςήςςς.Ѽ047CѼ047C047CѼ047C(bArr).о043Eо043Eооо(ήςςήςςς.чч044704470447ч0447)) {
            return bArr;
        }
        throw new SeosException("Invalid response, expected challenge tag in the authentication template");
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        return false;
    }
}
