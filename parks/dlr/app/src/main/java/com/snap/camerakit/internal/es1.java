package com.snap.camerakit.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class es1 implements v43 {
    public final /* synthetic */ do4 a;

    public es1(do4 do4Var) {
        this.a = do4Var;
    }

    @Override // com.snap.camerakit.internal.v43
    public final InputStream a(Object obj) {
        return new di1((dx2) obj);
    }

    @Override // com.snap.camerakit.internal.v43
    public final Object e(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    sw2 sw2Var = new sw2(byteArray, byteArray.length);
                    dx2 dx2VarA = this.a.a();
                    dx2VarA.b(sw2Var);
                    return dx2VarA;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            throw lg2.n.e("Failed parsing nano proto message").b(e).d();
        }
    }
}
