package com.assaabloy.mobilekeys.api;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface SeosResource extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws SeosResourceException;

    void open() throws SeosResourceException;

    @Nullable
    ApduCommand read() throws SeosResourceException;

    void write(@NotNull ApduResult apduResult) throws SeosResourceException;
}
