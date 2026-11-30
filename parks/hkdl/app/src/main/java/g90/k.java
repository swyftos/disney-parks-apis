package g90;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class k extends e {
    public k(i iVar, d dVar, long j) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = dVar.c + (j * ((long) dVar.e));
        this.a = iVar.y(byteBufferAllocate, j2);
        this.b = iVar.q(byteBufferAllocate, 8 + j2);
        this.c = iVar.q(byteBufferAllocate, 16 + j2);
        this.d = iVar.q(byteBufferAllocate, j2 + 40);
    }
}
