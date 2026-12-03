package p076p1;

import K0.x;
import N0.C0574a;
import N0.v;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p067n1.c;

/* JADX INFO: compiled from: EventMessageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends c {
    @Override // p067n1.c
    protected x b(p067n1.b bVar, ByteBuffer byteBuffer) {
        return new x(c(new v(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(v vVar) {
        return new a((String) C0574a.e(vVar.B()), (String) C0574a.e(vVar.B()), vVar.A(), vVar.A(), Arrays.copyOfRange(vVar.e(), vVar.f(), vVar.g()));
    }
}
