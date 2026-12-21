package L4;

import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O0 implements U5.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.c f5671d = new T5.c() { // from class: L4.N0
        @Override // T5.c
        public final void a(Object obj, Object obj2) {
            int i10 = O0.f5672e;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f5672e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5673a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5674b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T5.c f5675c = f5671d;

    @Override // U5.b
    public final /* bridge */ /* synthetic */ U5.b a(Class cls, T5.c cVar) {
        this.f5673a.put(cls, cVar);
        this.f5674b.remove(cls);
        return this;
    }

    public final P0 b() {
        return new P0(new HashMap(this.f5673a), new HashMap(this.f5674b), this.f5675c);
    }
}
