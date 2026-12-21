package com.google.crypto.tink.subtle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class ImmutableByteArray {
    private final byte[] data;

    public static ImmutableByteArray of(final byte[] data) {
        if (data == null) {
            return null;
        }
        return of(data, 0, data.length);
    }

    public static ImmutableByteArray of(final byte[] data, final int start, final int len) {
        return new ImmutableByteArray(data, start, len);
    }

    public byte[] getBytes() {
        byte[] bArr = this.data;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public int getLength() {
        return this.data.length;
    }

    private ImmutableByteArray(final byte[] buf, final int start, final int len) {
        byte[] bArr = new byte[len];
        this.data = bArr;
        System.arraycopy(buf, start, bArr, 0, len);
    }
}
