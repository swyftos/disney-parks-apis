package androidx.media3.exoplayer.upstream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class r {
    private static final Comparator<b> h = new Comparator() { // from class: androidx.media3.exoplayer.upstream.p
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return r.b((r.b) obj, (r.b) obj2);
        }
    };
    private static final Comparator<b> i = new Comparator() { // from class: androidx.media3.exoplayer.upstream.q
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((r.b) obj).c, ((r.b) obj2).c);
        }
    };
    private final int a;
    private int e;
    private int f;
    private int g;
    private final b[] c = new b[5];
    private final ArrayList<b> b = new ArrayList<>();
    private int d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {
        public int a;
        public int b;
        public float c;

        private b() {
        }
    }

    public r(int i2) {
        this.a = i2;
    }

    public static /* synthetic */ int b(b bVar, b bVar2) {
        return bVar.a - bVar2.a;
    }

    private void d() {
        if (this.d != 1) {
            Collections.sort(this.b, h);
            this.d = 1;
        }
    }

    private void e() {
        if (this.d != 0) {
            Collections.sort(this.b, i);
            this.d = 0;
        }
    }

    public void c(int i2, float f) {
        b bVar;
        d();
        int i3 = this.g;
        if (i3 > 0) {
            b[] bVarArr = this.c;
            int i4 = i3 - 1;
            this.g = i4;
            bVar = bVarArr[i4];
        } else {
            bVar = new b();
        }
        int i5 = this.e;
        this.e = i5 + 1;
        bVar.a = i5;
        bVar.b = i2;
        bVar.c = f;
        this.b.add(bVar);
        this.f += i2;
        while (true) {
            int i10 = this.f;
            int i11 = this.a;
            if (i10 <= i11) {
                return;
            }
            int i12 = i10 - i11;
            b bVar2 = this.b.get(0);
            int i13 = bVar2.b;
            if (i13 <= i12) {
                this.f -= i13;
                this.b.remove(0);
                int i14 = this.g;
                if (i14 < 5) {
                    b[] bVarArr2 = this.c;
                    this.g = i14 + 1;
                    bVarArr2[i14] = bVar2;
                }
            } else {
                bVar2.b = i13 - i12;
                this.f -= i12;
            }
        }
    }

    public float f(float f) {
        e();
        float f2 = f * this.f;
        int i2 = 0;
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            b bVar = this.b.get(i3);
            i2 += bVar.b;
            if (i2 >= f2) {
                return bVar.c;
            }
        }
        if (this.b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.b;
        return arrayList.get(arrayList.size() - 1).c;
    }

    public void g() {
        this.b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
    }
}
