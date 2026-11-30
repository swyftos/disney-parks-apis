package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: classes3.dex */
public class PTR extends RRWithTarget {
    public static PTR parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new PTR(DnsName.parse(dataInputStream, bArr));
    }

    PTR(DnsName dnsName) {
        super(dnsName);
    }
}
