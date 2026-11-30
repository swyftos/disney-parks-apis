package ke;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class i {
    private final a a;
    private final je.h b;
    private final je.d c;
    private final boolean d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public i(a aVar, je.h hVar, je.d dVar, boolean z) {
        this.a = aVar;
        this.b = hVar;
        this.c = dVar;
        this.d = z;
    }

    public a a() {
        return this.a;
    }

    public je.h b() {
        return this.b;
    }

    public je.d c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
