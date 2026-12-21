package K4;

import java.util.List;

/* JADX INFO: renamed from: K4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0946e extends AbstractC0947f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f4531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f4532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC0947f f4533f;

    C0946e(AbstractC0947f abstractC0947f, int i10, int i11) {
        this.f4533f = abstractC0947f;
        this.f4531d = i10;
        this.f4532e = i11;
    }

    @Override // K4.AbstractC0944c
    final int d() {
        return this.f4533f.g() + this.f4531d + this.f4532e;
    }

    @Override // K4.AbstractC0944c
    final int g() {
        return this.f4533f.g() + this.f4531d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Y.a(i10, this.f4532e, "index");
        return this.f4533f.get(i10 + this.f4531d);
    }

    @Override // K4.AbstractC0944c
    final Object[] h() {
        return this.f4533f.h();
    }

    @Override // K4.AbstractC0947f
    /* JADX INFO: renamed from: i */
    public final AbstractC0947f subList(int i10, int i11) {
        Y.c(i10, i11, this.f4532e);
        int i12 = this.f4531d;
        return this.f4533f.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4532e;
    }

    @Override // K4.AbstractC0947f, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
