package N4;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: renamed from: N4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0620p implements W5.f {
    private boolean a = false;
    private boolean b = false;
    private W5.b c;
    private final C0592l d;

    C0620p(C0592l c0592l) {
        this.d = c0592l;
    }

    private final void c() {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    final void a(W5.b bVar, boolean z) {
        this.a = false;
        this.c = bVar;
        this.b = z;
    }

    @Override // W5.f
    public final W5.f b(String str) throws IOException {
        c();
        this.d.g(this.c, str, this.b);
        return this;
    }

    @Override // W5.f
    public final W5.f f(boolean z) throws IOException {
        c();
        this.d.h(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
