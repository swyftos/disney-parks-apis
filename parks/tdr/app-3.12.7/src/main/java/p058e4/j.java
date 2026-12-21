package p058e4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Program32Header.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j extends e {
    public j(i iVar, d dVar, long j10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f33003a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = dVar.f33005c + (j10 * ((long) dVar.f33007e));
        this.f33012a = iVar.K(byteBufferAllocate, j11);
        this.f33013b = iVar.K(byteBufferAllocate, 4 + j11);
        this.f33014c = iVar.K(byteBufferAllocate, 8 + j11);
        this.f33015d = iVar.K(byteBufferAllocate, j11 + 20);
    }
}
