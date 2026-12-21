package org.bouncycastle.gpg.keybox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.openpgp.PGPPublicKeyRing;
import org.bouncycastle.openpgp.operator.KeyFingerPrintCalculator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class PublicKeyRingBlob extends KeyBlob {
    private final KeyFingerPrintCalculator fingerPrintCalculator;

    private PublicKeyRingBlob(int i, long j, BlobType blobType, int i2, int i3, int i4, List list, byte[] bArr, int i5, List list2, int i6, List list3, int i7, int i8, long j2, long j3, long j4, byte[] bArr2, byte[] bArr3, byte[] bArr4, KeyFingerPrintCalculator keyFingerPrintCalculator) {
        super(i, j, blobType, i2, i3, i4, list, bArr, i5, list2, i6, list3, i7, i8, j2, j3, j4, bArr2, bArr3, bArr4);
        this.fingerPrintCalculator = keyFingerPrintCalculator;
    }

    static Blob parseContent(int i, long j, BlobType blobType, int i2, KeyBoxByteBuffer keyBoxByteBuffer, KeyFingerPrintCalculator keyFingerPrintCalculator, BlobVerifier blobVerifier) {
        KeyBlob.verifyDigest(i, j, keyBoxByteBuffer, blobVerifier);
        int iU16 = keyBoxByteBuffer.u16();
        long jU32 = keyBoxByteBuffer.u32();
        long jU33 = keyBoxByteBuffer.u32();
        int iU17 = keyBoxByteBuffer.u16();
        int iU18 = keyBoxByteBuffer.u16();
        ArrayList arrayList = new ArrayList();
        for (int i3 = iU17 - 1; i3 >= 0; i3--) {
            arrayList.add(KeyInformation.getInstance(keyBoxByteBuffer, iU18, i));
        }
        byte[] bArrBN = keyBoxByteBuffer.bN(keyBoxByteBuffer.u16());
        int iU19 = keyBoxByteBuffer.u16();
        keyBoxByteBuffer.u16();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = iU19 - 1; i4 >= 0; i4--) {
            arrayList2.add(UserID.getInstance(keyBoxByteBuffer, i));
        }
        int iU110 = keyBoxByteBuffer.u16();
        keyBoxByteBuffer.u16();
        ArrayList arrayList3 = new ArrayList();
        int i5 = iU110 - 1;
        while (i5 >= 0) {
            arrayList3.add(Long.valueOf(keyBoxByteBuffer.u32()));
            i5--;
            iU110 = iU110;
        }
        int i6 = iU110;
        int iU8 = keyBoxByteBuffer.u8();
        int iU9 = keyBoxByteBuffer.u8();
        keyBoxByteBuffer.u16();
        long jU34 = keyBoxByteBuffer.u32();
        long jU35 = keyBoxByteBuffer.u32();
        long jU36 = keyBoxByteBuffer.u32();
        long jU37 = keyBoxByteBuffer.u32();
        if (jU37 > keyBoxByteBuffer.remaining()) {
            throw new IllegalStateException("sizeOfReservedSpace exceeds content remaining in buffer");
        }
        byte[] bArrBN2 = keyBoxByteBuffer.bN((int) jU37);
        long j2 = i;
        long j3 = jU32 + j2;
        byte[] bArrRangeOf = keyBoxByteBuffer.rangeOf((int) j3, (int) (j3 + jU33));
        keyBoxByteBuffer.bN((int) ((j - ((long) (keyBoxByteBuffer.position() - i))) - 20));
        long j4 = j2 + j;
        byte[] bArrRangeOf2 = keyBoxByteBuffer.rangeOf((int) (j4 - 20), (int) j4);
        keyBoxByteBuffer.consume(bArrRangeOf2.length);
        return new PublicKeyRingBlob(i, j, blobType, i2, iU16, iU17, arrayList, bArrBN, iU19, arrayList2, i6, arrayList3, iU8, iU9, jU34, jU35, jU36, bArrRangeOf, bArrBN2, bArrRangeOf2, keyFingerPrintCalculator);
    }

    public PGPPublicKeyRing getPGPPublicKeyRing() throws IOException {
        if (this.type == BlobType.OPEN_PGP_BLOB) {
            return new PGPPublicKeyRing(getKeyBytes(), this.fingerPrintCalculator);
        }
        throw new IllegalStateException("Blob is not PGP blob, it is " + this.type.name());
    }
}
