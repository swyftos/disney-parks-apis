package com.snap.camerakit.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v24 implements ey4 {
    public static final v24 a = new v24();

    @Override // com.snap.camerakit.internal.ey4
    public final Object a(byte[] bArr) throws IOException {
        vc0.j(bArr, "byteArray");
        if (bArr.length == 0) {
            throw new IOException(new IllegalStateException("Cannot read from an empty byte array"));
        }
        if (bArr.length == 8) {
            throw new IOException(new IllegalStateException("Provided byte array contains only the timestamp, actual event data is missing"));
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        long j = dataInputStream.readLong();
        byte[] bArr2 = new byte[bArr.length - 8];
        dataInputStream.readFully(bArr2);
        return new zc4(j, bArr2);
    }

    @Override // com.snap.camerakit.internal.ey4
    public final void a(Object obj, OutputStream outputStream) throws IOException {
        zc4 zc4Var = (zc4) obj;
        vc0.j(zc4Var, "value");
        vc0.j(outputStream, "outputStream");
        if (zc4Var.b.length != 0) {
            new DataOutputStream(outputStream).writeLong(zc4Var.a);
            outputStream.write(zc4Var.b);
        } else {
            throw new IOException(new IllegalStateException("Expected non-empty data in the provided value: " + zc4Var));
        }
    }
}
