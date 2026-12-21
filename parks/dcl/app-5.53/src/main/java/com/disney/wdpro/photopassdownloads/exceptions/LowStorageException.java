package com.disney.wdpro.photopassdownloads.exceptions;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: LowStorageException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/exceptions/LowStorageException;", "Ljava/io/IOException;", "requiredBytes", "", "<init>", "(J)V", "getRequiredBytes", "()J", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LowStorageException extends IOException {
    private final long requiredBytes;

    public final long getRequiredBytes() {
        return this.requiredBytes;
    }

    public LowStorageException(long j) {
        super("Device storage is low. Unable to download media.");
        this.requiredBytes = j;
    }
}
