package s7;

import com.google.common.base.s;
import e6.u;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class d implements a {
    @Override // s7.a
    public final u a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) s.s(bVar.d);
        s.d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract u b(b bVar, ByteBuffer byteBuffer);
}
