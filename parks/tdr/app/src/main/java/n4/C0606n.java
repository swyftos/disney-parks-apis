package N4;

import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: N4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0606n implements X5.b {
    private static final W5.c d = new W5.c() { // from class: N4.m
        @Override // W5.c
        public final void a(Object obj, Object obj2) {
            int i = C0606n.e;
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

    public final C0613o b() {
        return new C0613o(new HashMap(this.a), new HashMap(this.b), this.c);
    }
}
