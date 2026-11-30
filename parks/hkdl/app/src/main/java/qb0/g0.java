package qb0;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class g0 extends h0 {
    public g0(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }

    @Override // qb0.h0
    public /* bridge */ /* synthetic */ byte[] a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return super.a(byteBuffer, bArr, bArr2);
    }

    @Override // qb0.h0
    public /* bridge */ /* synthetic */ void b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        super.b(byteBuffer, bArr, bArr2, bArr3);
    }

    @Override // qb0.h0
    f0 e(byte[] bArr, int i) throws InvalidKeyException {
        return new e0(bArr, i);
    }
}
