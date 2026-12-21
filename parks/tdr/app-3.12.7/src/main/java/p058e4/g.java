package p058e4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf32Header.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f33017j;

    public g(boolean z10, i iVar) throws IOException {
        this.f33003a = z10;
        this.f33017j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f33004b = iVar.D(byteBufferAllocate, 16L);
        this.f33005c = iVar.K(byteBufferAllocate, 28L);
        this.f33006d = iVar.K(byteBufferAllocate, 32L);
        this.f33007e = iVar.D(byteBufferAllocate, 42L);
        this.f33008f = iVar.D(byteBufferAllocate, 44L);
        this.f33009g = iVar.D(byteBufferAllocate, 46L);
        this.f33010h = iVar.D(byteBufferAllocate, 48L);
        this.f33011i = iVar.D(byteBufferAllocate, 50L);
    }

    @Override // p058e4.d
    public c a(long j10, int i10) throws IOException {
        return new a(this.f33017j, this, j10, i10);
    }

    @Override // p058e4.d
    public e b(long j10) throws IOException {
        return new j(this.f33017j, this, j10);
    }

    @Override // p058e4.d
    public f c(int i10) throws IOException {
        return new l(this.f33017j, this, i10);
    }
}
