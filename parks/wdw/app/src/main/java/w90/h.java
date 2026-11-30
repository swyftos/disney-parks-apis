package w90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes30.dex */
public class h extends d {
    private final i j;

    public h(boolean z, i iVar) throws IOException {
        this.a = z;
        this.j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.F(byteBufferAllocate, 16L);
        this.c = iVar.H(byteBufferAllocate, 32L);
        this.d = iVar.H(byteBufferAllocate, 40L);
        this.e = iVar.F(byteBufferAllocate, 54L);
        this.f = iVar.F(byteBufferAllocate, 56L);
        this.g = iVar.F(byteBufferAllocate, 58L);
        this.h = iVar.F(byteBufferAllocate, 60L);
        this.i = iVar.F(byteBufferAllocate, 62L);
    }

    @Override // w90.d
    public c a(long j, int i) throws IOException {
        return new b(this.j, this, j, i);
    }

    @Override // w90.d
    public e b(long j) throws IOException {
        return new k(this.j, this, j);
    }

    @Override // w90.d
    public f c(int i) throws IOException {
        return new m(this.j, this, i);
    }
}
