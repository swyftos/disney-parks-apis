package U;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h extends U.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f11505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f11506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f11508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f11509l;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f11517c - iVar2.f11517c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f11511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f11512b;

        public b(h hVar) {
            this.f11512b = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f11511a.f11515a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f11523i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f11511a.f11523i[i10] = f12;
                    } else {
                        this.f11511a.f11523i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f11511a.f11523i;
                float f13 = fArr[i11] + (iVar.f11523i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f11511a.f11523i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f11511a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f11511a = iVar;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f11511a.f11523i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = iVar.f11523i[i10];
                float f11 = this.f11511a.f11523i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f11511a.f11523i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f11511a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f11511a.f11523i[i10] + " ";
                }
            }
            return str + "] " + this.f11511a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f11504g = 128;
        this.f11505h = new i[128];
        this.f11506i = new i[128];
        this.f11507j = 0;
        this.f11508k = new b(this);
        this.f11509l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f11507j + 1;
        i[] iVarArr = this.f11505h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f11505h = iVarArr2;
            this.f11506i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f11505h;
        int i12 = this.f11507j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f11507j = i13;
        if (i13 > 1 && iVarArr3[i12].f11517c > iVar.f11517c) {
            int i14 = 0;
            while (true) {
                i10 = this.f11507j;
                if (i14 >= i10) {
                    break;
                }
                this.f11506i[i14] = this.f11505h[i14];
                i14++;
            }
            Arrays.sort(this.f11506i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f11507j; i15++) {
                this.f11505h[i15] = this.f11506i[i15];
            }
        }
        iVar.f11515a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f11507j) {
            if (this.f11505h[i10] == iVar) {
                while (true) {
                    int i11 = this.f11507j;
                    if (i10 >= i11 - 1) {
                        this.f11507j = i11 - 1;
                        iVar.f11515a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f11505h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // U.b
    public void B(d dVar, U.b bVar, boolean z10) {
        i iVar = bVar.f11466a;
        if (iVar == null) {
            return;
        }
        U.b.a aVar = bVar.f11470e;
        int iF = aVar.f();
        for (int i10 = 0; i10 < iF; i10++) {
            i iVarB = aVar.b(i10);
            float fI = aVar.i(i10);
            this.f11508k.b(iVarB);
            if (this.f11508k.a(iVar, fI)) {
                F(iVarB);
            }
            this.f11467b += bVar.f11467b * fI;
        }
        G(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // U.b, U.d.a
    public i a(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f11507j; i11++) {
            i iVar = this.f11505h[i11];
            if (!zArr[iVar.f11517c]) {
                this.f11508k.b(iVar);
                if (i10 == -1) {
                    if (this.f11508k.c()) {
                        i10 = i11;
                    }
                } else if (this.f11508k.d(this.f11505h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f11505h[i10];
    }

    @Override // U.b, U.d.a
    public void b(i iVar) {
        this.f11508k.b(iVar);
        this.f11508k.e();
        iVar.f11523i[iVar.f11519e] = 1.0f;
        F(iVar);
    }

    @Override // U.b, U.d.a
    public void clear() {
        this.f11507j = 0;
        this.f11467b = 0.0f;
    }

    @Override // U.b, U.d.a
    public boolean isEmpty() {
        return this.f11507j == 0;
    }

    @Override // U.b
    public String toString() {
        String str = " goal -> (" + this.f11467b + ") : ";
        for (int i10 = 0; i10 < this.f11507j; i10++) {
            this.f11508k.b(this.f11505h[i10]);
            str = str + this.f11508k + " ";
        }
        return str;
    }
}
