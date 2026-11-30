package o80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class k extends e {
    public k(i iVar, d dVar, long j) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = dVar.c + (j * ((long) dVar.e));
        this.a = iVar.K(byteBufferAllocate, j2);
        this.b = iVar.D(byteBufferAllocate, 8 + j2);
        this.c = iVar.D(byteBufferAllocate, 16 + j2);
        this.d = iVar.D(byteBufferAllocate, j2 + 40);
    }
}
