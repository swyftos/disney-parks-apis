package p067n1;

import K0.x;
import N0.C0574a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleMetadataDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c implements a {
    @Override // p067n1.a
    public final x a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(bVar.f9966d);
        C0574a.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract x b(b bVar, ByteBuffer byteBuffer);
}
