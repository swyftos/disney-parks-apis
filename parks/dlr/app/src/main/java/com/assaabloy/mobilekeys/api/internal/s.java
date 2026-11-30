package com.assaabloy.mobilekeys.api.internal;

import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.StatusWord;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface s {
    @NotNull
    com.assaabloy.mobilekeys.api.internal.a.e getEventBroadcaster();

    @NotNull
    Log4KeysLogger getLogger();

    @Nullable
    Object onSessionClosedEvent();

    @Nullable
    Object onSessionInfoEvent(@NotNull StatusWord statusWord);

    @Nullable
    Object onSessionOpenedEvent();

    void reportOnClosed(@NotNull com.assaabloy.mobilekeys.api.internal.util.i iVar);
}
