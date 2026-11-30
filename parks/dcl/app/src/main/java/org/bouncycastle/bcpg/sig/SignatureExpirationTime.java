package org.bouncycastle.bcpg.sig;

import kotlin.UByte;
import org.bouncycastle.bcpg.SignatureSubpacket;

/* JADX INFO: loaded from: classes7.dex */
public class SignatureExpirationTime extends SignatureSubpacket {
    public SignatureExpirationTime(boolean z, long j) {
        super(3, z, false, timeToBytes(j));
    }

    public SignatureExpirationTime(boolean z, boolean z2, byte[] bArr) {
        super(3, z, z2, bArr);
    }

    protected static byte[] timeToBytes(long j) {
        return new byte[]{(byte) (j >> 24), (byte) (j >> 16), (byte) (j >> 8), (byte) j};
    }

    public long getTime() {
        byte[] bArr = this.data;
        return (((long) (bArr[0] & UByte.MAX_VALUE)) << 24) | ((long) ((bArr[1] & UByte.MAX_VALUE) << 16)) | ((long) ((bArr[2] & UByte.MAX_VALUE) << 8)) | ((long) (bArr[3] & UByte.MAX_VALUE));
    }
}
