package K4;

import java.util.Arrays;

/* JADX INFO: renamed from: K4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C0949h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f4539a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4540b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C0948g f4541c;

    public final C0949h a(Object obj, Object obj2) {
        int i10 = this.f4540b + 1;
        Object[] objArr = this.f4539a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f4539a = Arrays.copyOf(objArr, C0943b.a(length, i11));
        }
        b0.a(obj, obj2);
        Object[] objArr2 = this.f4539a;
        int i12 = this.f4540b;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f4540b = i12 + 1;
        return this;
    }

    public final AbstractC0950i b() {
        C0948g c0948g = this.f4541c;
        if (c0948g != null) {
            throw c0948g.a();
        }
        C0958q c0958qG = C0958q.g(this.f4540b, this.f4539a, this);
        C0948g c0948g2 = this.f4541c;
        if (c0948g2 == null) {
            return c0958qG;
        }
        throw c0948g2.a();
    }
}
