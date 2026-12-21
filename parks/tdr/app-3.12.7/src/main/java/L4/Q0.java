package L4;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Q0 implements T5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5701a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5702b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T5.b f5703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0 f5704d;

    Q0(M0 m10) {
        this.f5704d = m10;
    }

    private final void c() {
        if (this.f5701a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5701a = true;
    }

    @Override // T5.f
    public final T5.f a(String str) throws IOException {
        c();
        this.f5704d.g(this.f5703c, str, this.f5702b);
        return this;
    }

    final void b(T5.b bVar, boolean z10) {
        this.f5701a = false;
        this.f5703c = bVar;
        this.f5702b = z10;
    }

    @Override // T5.f
    public final T5.f f(boolean z10) throws IOException {
        c();
        this.f5704d.h(this.f5703c, z10 ? 1 : 0, this.f5702b);
        return this;
    }
}
