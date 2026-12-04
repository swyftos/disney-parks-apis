package L4;

import java.util.Arrays;

/* JADX INFO: renamed from: L4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0199h {
    Object[] a = new Object[8];
    int b = 0;
    C0198g c;

    public final C0199h a(Object obj, Object obj2) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.a = Arrays.copyOf(objArr, C0193b.a(length, i2));
        }
        b0.a(obj, obj2);
        Object[] objArr2 = this.a;
        int i3 = this.b;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.b = i3 + 1;
        return this;
    }

    public final AbstractC0200i b() {
        C0198g c0198g = this.c;
        if (c0198g != null) {
            throw c0198g.a();
        }
        C0208q c0208qG = C0208q.g(this.b, this.a, this);
        C0198g c0198g2 = this.c;
        if (c0198g2 == null) {
            return c0208qG;
        }
        throw c0198g2.a();
    }
}
