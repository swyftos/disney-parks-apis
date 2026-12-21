package K4;

/* JADX INFO: renamed from: K4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0945d extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0947f f4530c;

    C0945d(AbstractC0947f abstractC0947f, int i10) {
        super(abstractC0947f.size(), i10);
        this.f4530c = abstractC0947f;
    }

    @Override // K4.a0
    protected final Object a(int i10) {
        return this.f4530c.get(i10);
    }
}
