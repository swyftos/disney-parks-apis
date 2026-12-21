package p058e4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Elf64Header.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f33018j;

    public h(boolean z10, i iVar) throws IOException {
        this.f33003a = z10;
        this.f33018j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f33004b = iVar.D(byteBufferAllocate, 16L);
        this.f33005c = iVar.H(byteBufferAllocate, 32L);
        this.f33006d = iVar.H(byteBufferAllocate, 40L);
        this.f33007e = iVar.D(byteBufferAllocate, 54L);
        this.f33008f = iVar.D(byteBufferAllocate, 56L);
        this.f33009g = iVar.D(byteBufferAllocate, 58L);
        this.f33010h = iVar.D(byteBufferAllocate, 60L);
        this.f33011i = iVar.D(byteBufferAllocate, 62L);
    }

    @Override // p058e4.d
    public c a(long j10, int i10) throws IOException {
        return new b(this.f33018j, this, j10, i10);
    }

    @Override // p058e4.d
    public e b(long j10) throws IOException {
        return new k(this.f33018j, this, j10);
    }

    @Override // p058e4.d
    public f c(int i10) throws IOException {
        return new m(this.f33018j, this, i10);
    }
}
