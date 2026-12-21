package W5;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class i implements T5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12745a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12746b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T5.b f12747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f12748d;

    i(f fVar) {
        this.f12748d = fVar;
    }

    private void b() {
        if (this.f12745a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f12745a = true;
    }

    @Override // T5.f
    public T5.f a(String str) throws IOException {
        b();
        this.f12748d.h(this.f12747c, str, this.f12746b);
        return this;
    }

    void c(T5.b bVar, boolean z10) {
        this.f12745a = false;
        this.f12747c = bVar;
        this.f12746b = z10;
    }

    @Override // T5.f
    public T5.f f(boolean z10) throws IOException {
        b();
        this.f12748d.n(this.f12747c, z10, this.f12746b);
        return this;
    }
}
