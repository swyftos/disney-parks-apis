package de;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i {
    private final a a;
    private final ce.h b;
    private final ce.d c;
    private final boolean d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public i(a aVar, ce.h hVar, ce.d dVar, boolean z) {
        this.a = aVar;
        this.b = hVar;
        this.c = dVar;
        this.d = z;
    }

    public a a() {
        return this.a;
    }

    public ce.h b() {
        return this.b;
    }

    public ce.d c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
