package Z5;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class i implements W5.f {
    private boolean a = false;
    private boolean b = false;
    private W5.b c;
    private final f d;

    i(f fVar) {
        this.d = fVar;
    }

    private void a() {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override // W5.f
    public W5.f b(String str) throws IOException {
        a();
        this.d.h(this.c, str, this.b);
        return this;
    }

    void c(W5.b bVar, boolean z) {
        this.a = false;
        this.c = bVar;
        this.b = z;
    }

    @Override // W5.f
    public W5.f f(boolean z) throws IOException {
        a();
        this.d.n(this.c, z, this.b);
        return this;
    }
}
