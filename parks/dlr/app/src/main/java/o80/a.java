package o80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class a extends c {
    public a(i iVar, d dVar, long j, int i) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = j + ((long) (i * 8));
        this.a = iVar.K(byteBufferAllocate, j2);
        this.b = iVar.K(byteBufferAllocate, j2 + 4);
    }
}
