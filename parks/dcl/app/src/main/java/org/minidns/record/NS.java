package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: classes3.dex */
public class NS extends RRWithTarget {
    public static NS parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new NS(DnsName.parse(dataInputStream, bArr));
    }

    public NS(DnsName dnsName) {
        super(dnsName);
    }
}
