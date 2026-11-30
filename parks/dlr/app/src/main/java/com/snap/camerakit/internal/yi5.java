package com.snap.camerakit.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yi5 implements ey4 {
    public static final yi5 a = new yi5();

    @Override // com.snap.camerakit.internal.ey4
    public final Object a(byte[] bArr) throws IOException {
        vc0.j(bArr, "byteArray");
        if (bArr.length == 0) {
            throw new IOException(new IllegalStateException("Cannot read from an empty byte array"));
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        String utf = dataInputStream.readUTF();
        byte[] bArrB = o41.b(dataInputStream);
        vc0.i(utf, "extensionName");
        return new v26(utf, bArrB);
    }

    @Override // com.snap.camerakit.internal.ey4
    public final void a(Object obj, OutputStream outputStream) throws IOException {
        v26 v26Var = (v26) obj;
        vc0.j(v26Var, "value");
        vc0.j(outputStream, "outputStream");
        if (v26Var.b.length != 0) {
            new DataOutputStream(outputStream).writeUTF(v26Var.a);
            outputStream.write(v26Var.b);
        } else {
            throw new IOException(new IllegalStateException("Expected non-empty data in the provided value: " + v26Var));
        }
    }
}
