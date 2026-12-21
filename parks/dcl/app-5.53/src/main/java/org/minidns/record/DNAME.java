package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DNAME extends RRWithTarget {
    public static DNAME parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new DNAME(DnsName.parse(dataInputStream, bArr));
    }

    public DNAME(DnsName dnsName) {
        super(dnsName);
    }
}
