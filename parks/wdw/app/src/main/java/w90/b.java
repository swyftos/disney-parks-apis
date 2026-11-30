package w90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes30.dex */
public class b extends c {
    public b(i iVar, d dVar, long j, int i) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = j + ((long) (i * 16));
        this.a = iVar.H(byteBufferAllocate, j2);
        this.b = iVar.H(byteBufferAllocate, j2 + 8);
    }
}
