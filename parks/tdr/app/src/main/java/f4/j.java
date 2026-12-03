package f4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Program32Header.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j extends e {
    public j(i iVar, d dVar, long j5) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f17325a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j6 = dVar.f17327c + (j5 * ((long) dVar.f17329e));
        this.f17334a = iVar.P(byteBufferAllocate, j6);
        this.f17335b = iVar.P(byteBufferAllocate, 4 + j6);
        this.f17336c = iVar.P(byteBufferAllocate, 8 + j6);
        this.f17337d = iVar.P(byteBufferAllocate, j6 + 20);
    }
}
