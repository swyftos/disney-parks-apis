package w90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes30.dex */
public class k extends e {
    public k(i iVar, d dVar, long j) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = dVar.c + (j * ((long) dVar.e));
        this.a = iVar.M(byteBufferAllocate, j2);
        this.b = iVar.H(byteBufferAllocate, 8 + j2);
        this.c = iVar.H(byteBufferAllocate, 16 + j2);
        this.d = iVar.H(byteBufferAllocate, j2 + 40);
    }
}
