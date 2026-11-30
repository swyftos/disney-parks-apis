package com.assaabloy.seos.access.util;

import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class StrictByteArrayInputStream {
    private final ByteArrayInputStream input;

    private StrictByteArrayInputStream(ByteArrayInputStream byteArrayInputStream) {
        this.input = byteArrayInputStream;
    }

    public StrictByteArrayInputStream(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }

    public int available() {
        return this.input.available();
    }

    public int read() {
        int i = this.input.read();
        if (i != -1) {
            return i;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public byte[] read(int i) {
        byte[] bArr = new byte[i];
        if (this.input.read(bArr, 0, i) >= i) {
            return bArr;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public StrictByteArrayInputStream skip(long j) {
        if (this.input.skip(j) == j) {
            return this;
        }
        throw new ArrayIndexOutOfBoundsException();
    }
}
