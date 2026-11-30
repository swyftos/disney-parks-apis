package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class DLV extends DelegatingDnssecRR {
    public static DLV parse(DataInputStream dataInputStream, int i) throws IOException {
        DelegatingDnssecRR.SharedData sharedData = DelegatingDnssecRR.parseSharedData(dataInputStream, i);
        return new DLV(sharedData.keyTag, sharedData.algorithm, sharedData.digestType, sharedData.digest);
    }

    public DLV(int i, byte b, byte b2, byte[] bArr) {
        super(i, b, b2, bArr);
    }

    @Override // org.minidns.record.Data
    public Record.TYPE getType() {
        return Record.TYPE.DLV;
    }
}
