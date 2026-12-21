package org.bouncycastle.tsp.ers;

import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
class ByteArrayComparator implements Comparator {
    ByteArrayComparator() {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        for (int i = 0; i < bArr.length && i < bArr2.length; i++) {
            int i2 = bArr[i] & CBORConstants.BYTE_BREAK;
            int i3 = bArr2[i] & CBORConstants.BYTE_BREAK;
            if (i2 != i3) {
                return i2 - i3;
            }
        }
        return bArr.length - bArr2.length;
    }
}
