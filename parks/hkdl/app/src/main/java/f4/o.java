package f4;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class o<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    n<T> f12476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    n<T> f12477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f12478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<n<T>> f12479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    v<T> f12480f;

    @SafeVarargs
    o(n<T>... nVarArr) {
        this.f12475a = nVarArr.length;
        this.f12479e = Arrays.asList(nVarArr);
        this.f12476b = nVarArr[0];
        n<T> nVar = nVarArr[this.f12475a - 1];
        this.f12477c = nVar;
        this.f12478d = nVar.c();
    }

    static o<Float> a(float... fArr) {
        int length = fArr.length;
        n.a[] aVarArr = new n.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (n.a) n.g(0.0f);
            aVarArr[1] = (n.a) n.h(1.0f, fArr[0]);
            Float.isNaN(fArr[0]);
        } else {
            aVarArr[0] = (n.a) n.h(0.0f, fArr[0]);
            for (int i6 = 1; i6 < length; i6++) {
                aVarArr[i6] = (n.a) n.h(i6 / (length - 1), fArr[i6]);
                Float.isNaN(fArr[i6]);
            }
        }
        return new j(aVarArr);
    }

    @Override // f4.p
    public void W(v<T> vVar) {
        this.f12480f = vVar;
    }

    @Override // f4.p
    public List<n<T>> i() {
        return this.f12479e;
    }

    public String toString() {
        String str = " ";
        for (int i6 = 0; i6 < this.f12475a; i6++) {
            str = str + this.f12479e.get(i6).d() + "  ";
        }
        return str;
    }
}
