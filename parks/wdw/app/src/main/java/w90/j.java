package w90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes30.dex */
public class j extends e {
    public j(i iVar, d dVar, long j) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = dVar.c + (j * ((long) dVar.e));
        this.a = iVar.M(byteBufferAllocate, j2);
        this.b = iVar.M(byteBufferAllocate, 4 + j2);
        this.c = iVar.M(byteBufferAllocate, 8 + j2);
        this.d = iVar.M(byteBufferAllocate, j2 + 20);
    }
}
