package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.MultiApduCommand;
import com.assaabloy.seos.access.domain.SelectionResult;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class CommandParser<T> {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommandParser.class);

    CommandParser() {
    }

    private boolean useSecureMessaging(boolean z, ψψϕψϕψψ r2, Command command) {
        return z && r2 != null && command.supportsSecureMessaging();
    }

    List<ApduCommand> chainAndSecureCommand(Command<T> command, SelectionResult selectionResult, ψψϕψϕψψ r12, boolean z) {
        ArrayList<ApduCommand> arrayList = new ArrayList();
        arrayList.add(command.createCommand(selectionResult));
        ArrayList arrayList2 = new ArrayList();
        if (command instanceof MultiApduCommand) {
            arrayList.addAll(((MultiApduCommand) command).createAdditionalCommands(selectionResult));
        }
        for (ApduCommand apduCommand : arrayList) {
            byte[] bArr = useSecureMessaging(z, r12, command) ? r12.оо043E043E043E043Eо(apduCommand.copyWithoutData(true, false), apduCommand.getData(), apduCommand.getLe()).о043E043E043E043Eоо() : apduCommand.getData();
            if (bArr.length > 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                while (byteArrayInputStream.available() > 0) {
                    int iMin = Math.min(ApduCommand.APDU_DATA_MAX_LENGTH, byteArrayInputStream.available());
                    byte[] bArr2 = new byte[iMin];
                    byteArrayInputStream.read(bArr2, 0, iMin);
                    ApduCommand apduCommandCopyWithoutData = apduCommand.copyWithoutData(useSecureMessaging(z, r12, command), byteArrayInputStream.available() > 0);
                    apduCommandCopyWithoutData.setData(bArr2);
                    arrayList2.add(apduCommandCopyWithoutData);
                }
                if (arrayList2.size() > 1) {
                    Integer.valueOf(arrayList2.size());
                    Integer.valueOf(bArr.length);
                }
            } else {
                arrayList2.add(apduCommand);
            }
        }
        return arrayList2;
    }
}
