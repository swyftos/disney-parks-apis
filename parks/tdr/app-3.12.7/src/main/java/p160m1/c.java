package p160m1;

import J0.x;
import M0.C1466a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleMetadataDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c implements a {
    @Override // p160m1.a
    public final x a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(bVar.f19318d);
        C1466a.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract x b(b bVar, ByteBuffer byteBuffer);
}
