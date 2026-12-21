package p002a1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: SlidingPercentile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<b> f14411h = new Comparator() { // from class: a1.i
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.b((k.b) obj, (k.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<b> f14412i = new Comparator() { // from class: a1.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((k.b) obj).f14422c, ((k.b) obj2).f14422c);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14413a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14419g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f14415c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f14414b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14416d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SlidingPercentile.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f14422c;

        private b() {
        }
    }

    public k(int i10) {
        this.f14413a = i10;
    }

    public static /* synthetic */ int b(b bVar, b bVar2) {
        return bVar.f14420a - bVar2.f14420a;
    }

    private void d() {
        if (this.f14416d != 1) {
            Collections.sort(this.f14414b, f14411h);
            this.f14416d = 1;
        }
    }

    private void e() {
        if (this.f14416d != 0) {
            Collections.sort(this.f14414b, f14412i);
            this.f14416d = 0;
        }
    }

    public void c(int i10, float f10) {
        b bVar;
        d();
        int i11 = this.f14419g;
        if (i11 > 0) {
            b[] bVarArr = this.f14415c;
            int i12 = i11 - 1;
            this.f14419g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f14417e;
        this.f14417e = i13 + 1;
        bVar.f14420a = i13;
        bVar.f14421b = i10;
        bVar.f14422c = f10;
        this.f14414b.add(bVar);
        this.f14418f += i10;
        while (true) {
            int i14 = this.f14418f;
            int i15 = this.f14413a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f14414b.get(0);
            int i17 = bVar2.f14421b;
            if (i17 <= i16) {
                this.f14418f -= i17;
                this.f14414b.remove(0);
                int i18 = this.f14419g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f14415c;
                    this.f14419g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f14421b = i17 - i16;
                this.f14418f -= i16;
            }
        }
    }

    public float f(float f10) {
        e();
        float f11 = f10 * this.f14418f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f14414b.size(); i11++) {
            b bVar = this.f14414b.get(i11);
            i10 += bVar.f14421b;
            if (i10 >= f11) {
                return bVar.f14422c;
            }
        }
        if (this.f14414b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.f14414b;
        return arrayList.get(arrayList.size() - 1).f14422c;
    }

    public void g() {
        this.f14414b.clear();
        this.f14416d = -1;
        this.f14417e = 0;
        this.f14418f = 0;
    }
}
