package j4;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class o<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    n<T> f17164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    n<T> f17165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f17166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<n<T>> f17167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    v<T> f17168f;

    @SafeVarargs
    o(n<T>... nVarArr) {
        this.f17163a = nVarArr.length;
        this.f17167e = Arrays.asList(nVarArr);
        this.f17164b = nVarArr[0];
        n<T> nVar = nVarArr[this.f17163a - 1];
        this.f17165c = nVar;
        this.f17166d = nVar.c();
    }

    static o<Float> a(float... fArr) {
        int length = fArr.length;
        n.a[] aVarArr = new n.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (n.a) n.f(0.0f);
            aVarArr[1] = (n.a) n.g(1.0f, fArr[0]);
            Float.isNaN(fArr[0]);
        } else {
            aVarArr[0] = (n.a) n.g(0.0f, fArr[0]);
            for (int i6 = 1; i6 < length; i6++) {
                aVarArr[i6] = (n.a) n.g(i6 / (length - 1), fArr[i6]);
                Float.isNaN(fArr[i6]);
            }
        }
        return new j(aVarArr);
    }

    @Override // j4.p
    public void o0(v<T> vVar) {
        this.f17168f = vVar;
    }

    @Override // j4.p
    public List<n<T>> q() {
        return this.f17167e;
    }

    public String toString() {
        String str = " ";
        for (int i6 = 0; i6 < this.f17163a; i6++) {
            str = str + this.f17167e.get(i6).d() + "  ";
        }
        return str;
    }
}
