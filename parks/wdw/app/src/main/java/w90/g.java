package w90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes30.dex */
public class g extends d {
    private final i j;

    public g(boolean z, i iVar) throws IOException {
        this.a = z;
        this.j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.F(byteBufferAllocate, 16L);
        this.c = iVar.M(byteBufferAllocate, 28L);
        this.d = iVar.M(byteBufferAllocate, 32L);
        this.e = iVar.F(byteBufferAllocate, 42L);
        this.f = iVar.F(byteBufferAllocate, 44L);
        this.g = iVar.F(byteBufferAllocate, 46L);
        this.h = iVar.F(byteBufferAllocate, 48L);
        this.i = iVar.F(byteBufferAllocate, 50L);
    }

    @Override // w90.d
    public c a(long j, int i) throws IOException {
        return new a(this.j, this, j, i);
    }

    @Override // w90.d
    public e b(long j) throws IOException {
        return new j(this.j, this, j);
    }

    @Override // w90.d
    public f c(int i) throws IOException {
        return new l(this.j, this, i);
    }
}
