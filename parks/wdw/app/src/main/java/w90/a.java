package w90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes30.dex */
public class a extends c {
    public a(i iVar, d dVar, long j, int i) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = j + ((long) (i * 8));
        this.a = iVar.M(byteBufferAllocate, j2);
        this.b = iVar.M(byteBufferAllocate, j2 + 4);
    }
}
