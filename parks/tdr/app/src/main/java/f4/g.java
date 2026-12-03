package f4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf32Header.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f17339j;

    public g(boolean z4, i iVar) throws IOException {
        this.f17325a = z4;
        this.f17339j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z4 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f17326b = iVar.E(byteBufferAllocate, 16L);
        this.f17327c = iVar.P(byteBufferAllocate, 28L);
        this.f17328d = iVar.P(byteBufferAllocate, 32L);
        this.f17329e = iVar.E(byteBufferAllocate, 42L);
        this.f17330f = iVar.E(byteBufferAllocate, 44L);
        this.f17331g = iVar.E(byteBufferAllocate, 46L);
        this.f17332h = iVar.E(byteBufferAllocate, 48L);
        this.f17333i = iVar.E(byteBufferAllocate, 50L);
    }

    @Override // f4.d
    public c a(long j5, int i5) throws IOException {
        return new a(this.f17339j, this, j5, i5);
    }

    @Override // f4.d
    public e b(long j5) throws IOException {
        return new j(this.f17339j, this, j5);
    }

    @Override // f4.d
    public f c(int i5) throws IOException {
        return new l(this.f17339j, this, i5);
    }
}
