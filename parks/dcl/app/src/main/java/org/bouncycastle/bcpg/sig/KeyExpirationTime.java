package org.bouncycastle.bcpg.sig;

import kotlin.UByte;
import org.bouncycastle.bcpg.SignatureSubpacket;

/* JADX INFO: loaded from: classes7.dex */
public class KeyExpirationTime extends SignatureSubpacket {
    public KeyExpirationTime(boolean z, long j) {
        super(9, z, false, timeToBytes(j));
    }

    public KeyExpirationTime(boolean z, boolean z2, byte[] bArr) {
        super(9, z, z2, bArr);
    }

    protected static byte[] timeToBytes(long j) {
        return new byte[]{(byte) (j >> 24), (byte) (j >> 16), (byte) (j >> 8), (byte) j};
    }

    public long getTime() {
        byte[] bArr = this.data;
        return (((long) (bArr[0] & UByte.MAX_VALUE)) << 24) | ((long) ((bArr[1] & UByte.MAX_VALUE) << 16)) | ((long) ((bArr[2] & UByte.MAX_VALUE) << 8)) | ((long) (bArr[3] & UByte.MAX_VALUE));
    }
}
