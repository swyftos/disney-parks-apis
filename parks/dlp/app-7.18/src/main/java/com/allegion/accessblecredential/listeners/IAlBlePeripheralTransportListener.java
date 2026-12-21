package com.allegion.accessblecredential.listeners;

import com.allegion.accessblecredential.exception.AlBleComponentException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0014\u0010\t\u001a\u00020\u00032\n\u0010\n\u001a\u00060\u000bj\u0002`\fH&¨\u0006\r"}, d2 = {"Lcom/allegion/accessblecredential/listeners/IAlBlePeripheralTransportListener;", "", "onConnection", "", "onConnectionFailed", "onDataReceived", "data", "", "onDisconnection", "onException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IAlBlePeripheralTransportListener {
    void onConnection();

    void onConnectionFailed();

    void onDataReceived(@NotNull byte[] data) throws AlBleComponentException;

    void onDisconnection();

    void onException(@NotNull Exception e);
}
