package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: classes32.dex */
public class Message {
    private final byte[] data;

    @SuppressFBWarnings({"EI_EXPOSE_REP"})
    Message(byte[] bArr) {
        this.data = bArr;
    }

    public static Message fromData(byte[] bArr) {
        Preconditions.assertNotNull(bArr, "data");
        return new Message(bArr);
    }

    @SuppressFBWarnings({"EI_EXPOSE_REP"})
    public byte[] toData() {
        return this.data;
    }
}
