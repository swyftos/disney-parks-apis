package g90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class g extends d {
    private final i j;

    public g(boolean z, i iVar) throws IOException {
        this.a = z;
        this.j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.l(byteBufferAllocate, 16L);
        this.c = iVar.y(byteBufferAllocate, 28L);
        this.d = iVar.y(byteBufferAllocate, 32L);
        this.e = iVar.l(byteBufferAllocate, 42L);
        this.f = iVar.l(byteBufferAllocate, 44L);
        this.g = iVar.l(byteBufferAllocate, 46L);
        this.h = iVar.l(byteBufferAllocate, 48L);
        this.i = iVar.l(byteBufferAllocate, 50L);
    }

    @Override // g90.d
    public c a(long j, int i) throws IOException {
        return new a(this.j, this, j, i);
    }

    @Override // g90.d
    public e b(long j) throws IOException {
        return new j(this.j, this, j);
    }

    @Override // g90.d
    public f c(int i) throws IOException {
        return new l(this.j, this, i);
    }
}
