package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.MultiApduCommand;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class CommandParser<T> {
    private static final Logger LOGGER = LoggerFactory.getLogger(CommandParser.class);

    CommandParser() {
    }

    private boolean useSecureMessaging(boolean z, o oVar, Command command) {
        return z && oVar != null && command.supportsSecureMessaging();
    }

    List<ApduCommand> chainAndSecureCommand(Command<T> command, SelectionResult selectionResult, o oVar, boolean z) throws IOException {
        byte[] data;
        ArrayList<ApduCommand> arrayList = new ArrayList();
        arrayList.add(command.createCommand(selectionResult));
        ArrayList arrayList2 = new ArrayList();
        if (command instanceof MultiApduCommand) {
            arrayList.addAll(((MultiApduCommand) command).createAdditionalCommands(selectionResult));
        }
        for (ApduCommand apduCommand : arrayList) {
            if (useSecureMessaging(z, oVar, command)) {
                ApduCommand apduCommandCopyWithoutData = apduCommand.copyWithoutData(true, false);
                byte[] data2 = apduCommand.getData();
                apduCommand.getLe();
                data = oVar.b(apduCommandCopyWithoutData, data2).d();
            } else {
                data = apduCommand.getData();
            }
            if (data.length > 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(data);
                while (byteArrayInputStream.available() > 0) {
                    int iMin = Math.min(ApduCommand.APDU_DATA_MAX_LENGTH, byteArrayInputStream.available());
                    byte[] bArr = new byte[iMin];
                    byteArrayInputStream.read(bArr, 0, iMin);
                    ApduCommand apduCommandCopyWithoutData2 = apduCommand.copyWithoutData(useSecureMessaging(z, oVar, command), byteArrayInputStream.available() > 0);
                    apduCommandCopyWithoutData2.setData(bArr);
                    arrayList2.add(apduCommandCopyWithoutData2);
                }
                if (arrayList2.size() > 1) {
                    arrayList2.size();
                }
            } else {
                arrayList2.add(apduCommand);
            }
        }
        return arrayList2;
    }
}
