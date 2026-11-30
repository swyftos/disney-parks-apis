package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: classes3.dex */
public class CNAME extends RRWithTarget {
    public static CNAME parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new CNAME(DnsName.parse(dataInputStream, bArr));
    }

    public CNAME(DnsName dnsName) {
        super(dnsName);
    }
}
