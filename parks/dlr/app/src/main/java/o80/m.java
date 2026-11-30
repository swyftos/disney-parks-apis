package o80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class m extends f {
    public m(i iVar, d dVar, int i) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.a = iVar.K(byteBufferAllocate, dVar.d + ((long) (i * dVar.g)) + 44);
    }
}
