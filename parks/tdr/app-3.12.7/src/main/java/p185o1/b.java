package p185o1;

import J0.x;
import M0.C1466a;
import M0.v;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p160m1.c;

/* JADX INFO: compiled from: EventMessageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b extends c {
    @Override // p160m1.c
    protected x b(p160m1.b bVar, ByteBuffer byteBuffer) {
        return new x(c(new v(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(v vVar) {
        return new a((String) C1466a.e(vVar.B()), (String) C1466a.e(vVar.B()), vVar.A(), vVar.A(), Arrays.copyOfRange(vVar.e(), vVar.f(), vVar.g()));
    }
}
