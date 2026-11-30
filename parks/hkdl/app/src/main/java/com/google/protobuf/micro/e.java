package com.google.protobuf.micro;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class e {
    public abstract int getCachedSize();

    public abstract int getSerializedSize();

    public abstract e mergeFrom(b bVar) throws IOException;

    public e mergeFrom(byte[] bArr) throws d {
        return mergeFrom(bArr, 0, bArr.length);
    }

    protected boolean parseUnknownField(b bVar, int i) throws IOException {
        return bVar.z(i);
    }

    public byte[] toByteArray() {
        int serializedSize = getSerializedSize();
        byte[] bArr = new byte[serializedSize];
        toByteArray(bArr, 0, serializedSize);
        return bArr;
    }

    public abstract void writeTo(c cVar) throws IOException;

    public e mergeFrom(byte[] bArr, int i, int i2) throws d {
        try {
            b bVarD = b.d(bArr, i, i2);
            mergeFrom(bVarD);
            bVarD.a(0);
            return this;
        } catch (d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public void toByteArray(byte[] bArr, int i, int i2) {
        try {
            c cVarZ = c.z(bArr, i, i2);
            writeTo(cVarZ);
            cVarZ.a();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }
}
