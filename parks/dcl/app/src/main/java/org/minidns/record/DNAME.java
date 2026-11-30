package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: classes3.dex */
public class DNAME extends RRWithTarget {
    public static DNAME parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new DNAME(DnsName.parse(dataInputStream, bArr));
    }

    public DNAME(DnsName dnsName) {
        super(dnsName);
    }
}
