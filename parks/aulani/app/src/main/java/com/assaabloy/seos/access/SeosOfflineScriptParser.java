package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.PseudoRandomAuthentication;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;
import νεββρλνλοϕγώγθθ.ψψϕϕψψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeosOfflineScriptParser {
    private final SeosOfflineScript script;

    public SeosOfflineScriptParser(ScriptParameters scriptParameters) {
        this.script = new SeosOfflineScript(scriptParameters);
    }

    private static List<ApduCommand> chainCommand(ApduCommand apduCommand, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            int iMin = Math.min(ApduCommand.APDU_DATA_MAX_LENGTH, byteArrayInputStream.available());
            byte[] bArr2 = new byte[iMin];
            if (byteArrayInputStream.read(bArr2, 0, iMin) != iMin) {
                throw new IllegalStateException("Failed to read expected length from data");
            }
            ApduCommand apduCommandCopyWithoutData = apduCommand.copyWithoutData(false, byteArrayInputStream.available() > 0);
            apduCommandCopyWithoutData.setData(bArr2);
            arrayList.add(apduCommandCopyWithoutData);
        }
        return arrayList;
    }

    private byte[] decryptBody(ψψϕψϕψψ r1, ByteArrayOutputStream byteArrayOutputStream, ApduCommand apduCommand) {
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (!apduCommand.usesSecureMessaging()) {
            return byteArray;
        }
        ψψϕϕψψψ r2 = ψψϕϕψψψ.о043Eо043E043Eоо(byteArray);
        return (r2.ооо043E043Eоо(ψψϕϕψψψ.ψϕϕϕψψψ.ѸѸ0478Ѹ0478ѸѸ) == null || r1 == null) ? byteArray : r1.оооо043E043Eо(r2.ооо043E043Eоо(ψψϕϕψψψ.ψϕϕϕψψψ.ѸѸ0478Ѹ0478ѸѸ).о043E043Eоо043Eо());
    }

    public List<ApduCommand> decrypt(List<ApduCommand> list) {
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ψψϕψϕψψ r5 = null;
        for (int i = 0; i < list.size(); i++) {
            Command command = this.script.commandStates().get(Integer.valueOf(i));
            if (command == null) {
                ApduCommand apduCommand = list.get(i);
                byteArrayOutputStream.write(apduCommand.getData(), 0, apduCommand.getData().length);
                if (!apduCommand.isChained()) {
                    byte[] bArrDecryptBody = decryptBody(r5, byteArrayOutputStream, apduCommand);
                    byteArrayOutputStream.reset();
                    arrayList.addAll(chainCommand(apduCommand, bArrDecryptBody));
                }
            } else if (command instanceof PseudoRandomAuthentication) {
                ((PseudoRandomAuthentication) command).initIfdRandomsFromApduCommand(list.get(i));
                r5 = (ψψϕψϕψψ) command.parseResponse(null);
            }
        }
        return arrayList;
    }
}
