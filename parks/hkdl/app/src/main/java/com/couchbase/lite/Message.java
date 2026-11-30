package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class Message {
    private final byte[] data;

    @SuppressFBWarnings({"EI_EXPOSE_REP"})
    Message(byte[] bArr) {
        this.data = bArr;
    }

    public static Message fromData(byte[] bArr) {
        Preconditions.assertNotNull(bArr, MethodChannelParams.DATA);
        return new Message(bArr);
    }

    @SuppressFBWarnings({"EI_EXPOSE_REP"})
    public byte[] toData() {
        return this.data;
    }
}
