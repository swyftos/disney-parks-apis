package org.minidns.record;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.Inet4Address;
import kotlin.UByte;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class A extends InternetAddressRR<Inet4Address> {
    public A(Inet4Address inet4Address) {
        super(inet4Address);
    }

    public A(byte[] bArr) {
        super(bArr);
        if (bArr.length != 4) {
            throw new IllegalArgumentException("IPv4 address in A record is always 4 byte");
        }
    }

    public static A parse(DataInputStream dataInputStream) throws IOException {
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        return new A(bArr);
    }

    public String toString() {
        return Integer.toString(this.ip[0] & UByte.MAX_VALUE) + "." + Integer.toString(this.ip[1] & UByte.MAX_VALUE) + "." + Integer.toString(this.ip[2] & UByte.MAX_VALUE) + "." + Integer.toString(this.ip[3] & UByte.MAX_VALUE);
    }
}
