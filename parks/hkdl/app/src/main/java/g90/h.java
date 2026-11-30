package g90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class h extends d {
    private final i j;

    public h(boolean z, i iVar) throws IOException {
        this.a = z;
        this.j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.l(byteBufferAllocate, 16L);
        this.c = iVar.q(byteBufferAllocate, 32L);
        this.d = iVar.q(byteBufferAllocate, 40L);
        this.e = iVar.l(byteBufferAllocate, 54L);
        this.f = iVar.l(byteBufferAllocate, 56L);
        this.g = iVar.l(byteBufferAllocate, 58L);
        this.h = iVar.l(byteBufferAllocate, 60L);
        this.i = iVar.l(byteBufferAllocate, 62L);
    }

    @Override // g90.d
    public c a(long j, int i) throws IOException {
        return new b(this.j, this, j, i);
    }

    @Override // g90.d
    public e b(long j) throws IOException {
        return new k(this.j, this, j);
    }

    @Override // g90.d
    public f c(int i) throws IOException {
        return new m(this.j, this, i);
    }
}
