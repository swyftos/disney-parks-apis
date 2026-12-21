package org.minidns.record;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MX extends Data {

    @Deprecated
    public final DnsName name;
    public final int priority;
    public final DnsName target;

    public static MX parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new MX(dataInputStream.readUnsignedShort(), DnsName.parse(dataInputStream, bArr));
    }

    public MX(int i, DnsName dnsName) {
        this.priority = i;
        this.target = dnsName;
        this.name = dnsName;
    }

    @Override // org.minidns.record.Data
    public void serialize(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.priority);
        this.target.writeToStream(dataOutputStream);
    }

    public String toString() {
        return this.priority + " " + ((Object) this.target) + '.';
    }
}
