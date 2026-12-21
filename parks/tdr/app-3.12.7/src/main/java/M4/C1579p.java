package M4;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: renamed from: M4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1579p implements T5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8431a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8432b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T5.b f8433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1551l f8434d;

    C1579p(C1551l c1551l) {
        this.f8434d = c1551l;
    }

    private final void c() {
        if (this.f8431a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f8431a = true;
    }

    @Override // T5.f
    public final T5.f a(String str) throws IOException {
        c();
        this.f8434d.g(this.f8433c, str, this.f8432b);
        return this;
    }

    final void b(T5.b bVar, boolean z10) {
        this.f8431a = false;
        this.f8433c = bVar;
        this.f8432b = z10;
    }

    @Override // T5.f
    public final T5.f f(boolean z10) throws IOException {
        c();
        this.f8434d.h(this.f8433c, z10 ? 1 : 0, this.f8432b);
        return this;
    }
}
