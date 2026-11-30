package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface Command<T> {
    ApduCommand createCommand(SelectionResult selectionResult);

    T parseResponse(byte[] bArr);

    boolean supportsSecureMessaging();
}
