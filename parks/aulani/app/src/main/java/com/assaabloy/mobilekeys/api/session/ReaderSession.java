package com.assaabloy.mobilekeys.api.session;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ReaderSession extends SessionBase {
    ApduResult process(ApduCommand apduCommand);
}
