package L4;

/* JADX INFO: renamed from: L4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0195d extends a0 {
    private final AbstractC0197f c;

    C0195d(AbstractC0197f abstractC0197f, int i) {
        super(abstractC0197f.size(), i);
        this.c = abstractC0197f;
    }

    @Override // L4.a0
    protected final Object a(int i) {
        return this.c.get(i);
    }
}
