package org.minidns.record;

import io.flutter.embedding.android.KeyboardMap;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.minidns.dnsname.DnsName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SOA extends Data {
    public final int expire;
    public final long minimum;
    public final DnsName mname;
    public final int refresh;
    public final int retry;
    public final DnsName rname;
    public final long serial;

    public static SOA parse(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        return new SOA(DnsName.parse(dataInputStream, bArr), DnsName.parse(dataInputStream, bArr), ((long) dataInputStream.readInt()) & KeyboardMap.kValueMask, dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), KeyboardMap.kValueMask & ((long) dataInputStream.readInt()));
    }

    public SOA(DnsName dnsName, DnsName dnsName2, long j, int i, int i2, int i3, long j2) {
        this.mname = dnsName;
        this.rname = dnsName2;
        this.serial = j;
        this.refresh = i;
        this.retry = i2;
        this.expire = i3;
        this.minimum = j2;
    }

    @Override // org.minidns.record.Data
    public void serialize(DataOutputStream dataOutputStream) throws IOException {
        this.mname.writeToStream(dataOutputStream);
        this.rname.writeToStream(dataOutputStream);
        dataOutputStream.writeInt((int) this.serial);
        dataOutputStream.writeInt(this.refresh);
        dataOutputStream.writeInt(this.retry);
        dataOutputStream.writeInt(this.expire);
        dataOutputStream.writeInt((int) this.minimum);
    }

    public String toString() {
        return ((CharSequence) this.mname) + ". " + ((CharSequence) this.rname) + ". " + this.serial + ' ' + this.refresh + ' ' + this.retry + ' ' + this.expire + ' ' + this.minimum;
    }
}
