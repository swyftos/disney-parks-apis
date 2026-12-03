package p008b1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: SlidingPercentile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<b> f13190h = new Comparator() { // from class: b1.i
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.b((k.b) obj, (k.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<b> f13191i = new Comparator() { // from class: b1.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((k.b) obj).f13201c, ((k.b) obj2).f13201c);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13192a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13198g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f13194c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f13193b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13195d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SlidingPercentile.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f13201c;

        private b() {
        }
    }

    public k(int i5) {
        this.f13192a = i5;
    }

    public static /* synthetic */ int b(b bVar, b bVar2) {
        return bVar.f13199a - bVar2.f13199a;
    }

    private void d() {
        if (this.f13195d != 1) {
            Collections.sort(this.f13193b, f13190h);
            this.f13195d = 1;
        }
    }

    private void e() {
        if (this.f13195d != 0) {
            Collections.sort(this.f13193b, f13191i);
            this.f13195d = 0;
        }
    }

    public void c(int i5, float f5) {
        b bVar;
        d();
        int i6 = this.f13198g;
        if (i6 > 0) {
            b[] bVarArr = this.f13194c;
            int i7 = i6 - 1;
            this.f13198g = i7;
            bVar = bVarArr[i7];
        } else {
            bVar = new b();
        }
        int i8 = this.f13196e;
        this.f13196e = i8 + 1;
        bVar.f13199a = i8;
        bVar.f13200b = i5;
        bVar.f13201c = f5;
        this.f13193b.add(bVar);
        this.f13197f += i5;
        while (true) {
            int i9 = this.f13197f;
            int i10 = this.f13192a;
            if (i9 <= i10) {
                return;
            }
            int i11 = i9 - i10;
            b bVar2 = this.f13193b.get(0);
            int i12 = bVar2.f13200b;
            if (i12 <= i11) {
                this.f13197f -= i12;
                this.f13193b.remove(0);
                int i13 = this.f13198g;
                if (i13 < 5) {
                    b[] bVarArr2 = this.f13194c;
                    this.f13198g = i13 + 1;
                    bVarArr2[i13] = bVar2;
                }
            } else {
                bVar2.f13200b = i12 - i11;
                this.f13197f -= i11;
            }
        }
    }

    public float f(float f5) {
        e();
        float f6 = f5 * this.f13197f;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f13193b.size(); i6++) {
            b bVar = this.f13193b.get(i6);
            i5 += bVar.f13200b;
            if (i5 >= f6) {
                return bVar.f13201c;
            }
        }
        if (this.f13193b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.f13193b;
        return arrayList.get(arrayList.size() - 1).f13201c;
    }

    public void g() {
        this.f13193b.clear();
        this.f13195d = -1;
        this.f13196e = 0;
        this.f13197f = 0;
    }
}
