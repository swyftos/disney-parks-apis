package o80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class g extends d {
    private final i j;

    public g(boolean z, i iVar) throws IOException {
        this.a = z;
        this.j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.w(byteBufferAllocate, 16L);
        this.c = iVar.K(byteBufferAllocate, 28L);
        this.d = iVar.K(byteBufferAllocate, 32L);
        this.e = iVar.w(byteBufferAllocate, 42L);
        this.f = iVar.w(byteBufferAllocate, 44L);
        this.g = iVar.w(byteBufferAllocate, 46L);
        this.h = iVar.w(byteBufferAllocate, 48L);
        this.i = iVar.w(byteBufferAllocate, 50L);
    }

    @Override // o80.d
    public c a(long j, int i) throws IOException {
        return new a(this.j, this, j, i);
    }

    @Override // o80.d
    public e b(long j) throws IOException {
        return new j(this.j, this, j);
    }

    @Override // o80.d
    public f c(int i) throws IOException {
        return new l(this.j, this, i);
    }
}
