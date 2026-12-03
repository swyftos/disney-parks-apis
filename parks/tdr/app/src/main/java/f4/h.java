package f4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf64Header.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f17340j;

    public h(boolean z4, i iVar) throws IOException {
        this.f17325a = z4;
        this.f17340j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z4 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f17326b = iVar.E(byteBufferAllocate, 16L);
        this.f17327c = iVar.G(byteBufferAllocate, 32L);
        this.f17328d = iVar.G(byteBufferAllocate, 40L);
        this.f17329e = iVar.E(byteBufferAllocate, 54L);
        this.f17330f = iVar.E(byteBufferAllocate, 56L);
        this.f17331g = iVar.E(byteBufferAllocate, 58L);
        this.f17332h = iVar.E(byteBufferAllocate, 60L);
        this.f17333i = iVar.E(byteBufferAllocate, 62L);
    }

    @Override // f4.d
    public c a(long j5, int i5) throws IOException {
        return new b(this.f17340j, this, j5, i5);
    }

    @Override // f4.d
    public e b(long j5) throws IOException {
        return new k(this.f17340j, this, j5);
    }

    @Override // f4.d
    public f c(int i5) throws IOException {
        return new m(this.f17340j, this, i5);
    }
}
