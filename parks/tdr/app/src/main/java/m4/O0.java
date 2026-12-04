package M4;

import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O0 implements X5.b {
    private static final W5.c d = new W5.c() { // from class: M4.N0
        @Override // W5.c
        public final void a(Object obj, Object obj2) {
            int i = O0.e;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    public static final /* synthetic */ int e = 0;
    private final Map a = new HashMap();
    private final Map b = new HashMap();
    private final W5.c c = d;

    @Override // X5.b
    public final /* bridge */ /* synthetic */ X5.b a(Class cls, W5.c cVar) {
        this.a.put(cls, cVar);
        this.b.remove(cls);
        return this;
    }

    public final P0 b() {
        return new P0(new HashMap(this.a), new HashMap(this.b), this.c);
    }
}
