package o80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class h extends d {
    private final i j;

    public h(boolean z, i iVar) throws IOException {
        this.a = z;
        this.j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.w(byteBufferAllocate, 16L);
        this.c = iVar.D(byteBufferAllocate, 32L);
        this.d = iVar.D(byteBufferAllocate, 40L);
        this.e = iVar.w(byteBufferAllocate, 54L);
        this.f = iVar.w(byteBufferAllocate, 56L);
        this.g = iVar.w(byteBufferAllocate, 58L);
        this.h = iVar.w(byteBufferAllocate, 60L);
        this.i = iVar.w(byteBufferAllocate, 62L);
    }

    @Override // o80.d
    public c a(long j, int i) throws IOException {
        return new b(this.j, this, j, i);
    }

    @Override // o80.d
    public e b(long j) throws IOException {
        return new k(this.j, this, j);
    }

    @Override // o80.d
    public f c(int i) throws IOException {
        return new m(this.j, this, i);
    }
}
