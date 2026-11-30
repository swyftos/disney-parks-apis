package n7;

import com.google.common.base.p;
import e6.f;
import java.nio.ByteBuffer;
import x5.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class d implements a {
    @Override // n7.a
    public final u a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) p.s(((f) bVar).d);
        p.d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract u b(b bVar, ByteBuffer byteBuffer);
}
