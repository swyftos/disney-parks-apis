package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SeosOfflineScriptExecutor {
    private final ApduConnection connection;

    public SeosOfflineScriptExecutor(ApduConnection apduConnection) {
        this.connection = apduConnection;
    }

    public List<ApduResult> execute(List<ApduCommand> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (ApduCommand responseCommand : list) {
            ApduConnection apduConnection = this.connection;
            while (true) {
                ApduResult apduResultSend = apduConnection.send(responseCommand);
                arrayList.add(apduResultSend);
                if (apduResultSend.isMoreDataStatus()) {
                    apduConnection = this.connection;
                    responseCommand = SeosApduFactory.getResponseCommand(apduResultSend.status());
                }
            }
        }
        return arrayList;
    }
}
