package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.id.android.Guest;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Message {
    private final byte[] data;

    public static Message fromData(byte[] bArr) {
        Preconditions.assertNotNull(bArr, Guest.DATA);
        return new Message(bArr);
    }

    @SuppressFBWarnings({"EI_EXPOSE_REP"})
    Message(byte[] bArr) {
        this.data = bArr;
    }

    @SuppressFBWarnings({"EI_EXPOSE_REP"})
    public byte[] toData() {
        return this.data;
    }
}
