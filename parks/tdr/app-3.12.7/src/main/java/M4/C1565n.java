package M4;

import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: M4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1565n implements U5.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.c f8387d = new T5.c() { // from class: M4.m
        @Override // T5.c
        public final void a(Object obj, Object obj2) {
            int i10 = C1565n.f8388e;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8388e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8389a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8390b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T5.c f8391c = f8387d;

    @Override // U5.b
    public final /* bridge */ /* synthetic */ U5.b a(Class cls, T5.c cVar) {
        this.f8389a.put(cls, cVar);
        this.f8390b.remove(cls);
        return this;
    }

    public final C1572o b() {
        return new C1572o(new HashMap(this.f8389a), new HashMap(this.f8390b), this.f8391c);
    }
}
