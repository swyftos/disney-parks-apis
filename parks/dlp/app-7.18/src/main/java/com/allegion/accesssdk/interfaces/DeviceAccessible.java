package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.models.AccessPayload;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/allegion/accesssdk/interfaces/DeviceAccessible;", "", "delegate", "Lcom/allegion/accesssdk/interfaces/DeviceAccessibleDelegate;", "getDelegate", "()Lcom/allegion/accesssdk/interfaces/DeviceAccessibleDelegate;", "setDelegate", "(Lcom/allegion/accesssdk/interfaces/DeviceAccessibleDelegate;)V", "sendPayload", "", "payload", "Lcom/allegion/accesssdk/models/AccessPayload;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceAccessible {
    @Nullable
    DeviceAccessibleDelegate getDelegate();

    void sendPayload(@NotNull AccessPayload payload) throws MobileAccessException;

    void setDelegate(@Nullable DeviceAccessibleDelegate deviceAccessibleDelegate);
}
