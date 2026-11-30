package b4;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class h extends b4.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f8284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f8285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f8287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f8288l;

    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f8296c - iVar2.f8296c;
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f8290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f8291b;

        public b(h hVar) {
            this.f8291b = hVar;
        }

        public boolean a(i iVar, float f6) {
            boolean z5 = true;
            if (!this.f8290a.f8294a) {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f7 = iVar.f8302i[i6];
                    if (f7 != 0.0f) {
                        float f8 = f7 * f6;
                        if (Math.abs(f8) < 1.0E-4f) {
                            f8 = 0.0f;
                        }
                        this.f8290a.f8302i[i6] = f8;
                    } else {
                        this.f8290a.f8302i[i6] = 0.0f;
                    }
                }
                return true;
            }
            for (int i7 = 0; i7 < 9; i7++) {
                float[] fArr = this.f8290a.f8302i;
                float f9 = fArr[i7] + (iVar.f8302i[i7] * f6);
                fArr[i7] = f9;
                if (Math.abs(f9) < 1.0E-4f) {
                    this.f8290a.f8302i[i7] = 0.0f;
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                h.this.G(this.f8290a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f8290a = iVar;
        }

        public final boolean c() {
            for (int i6 = 8; i6 >= 0; i6--) {
                float f6 = this.f8290a.f8302i[i6];
                if (f6 > 0.0f) {
                    return false;
                }
                if (f6 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            for (int i6 = 8; i6 >= 0; i6--) {
                float f6 = iVar.f8302i[i6];
                float f7 = this.f8290a.f8302i[i6];
                if (f7 != f6) {
                    if (f7 < f6) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f8290a.f8302i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f8290a != null) {
                for (int i6 = 0; i6 < 9; i6++) {
                    str = str + this.f8290a.f8302i[i6] + " ";
                }
            }
            return str + "] " + this.f8290a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f8283g = 128;
        this.f8284h = new i[128];
        this.f8285i = new i[128];
        this.f8286j = 0;
        this.f8287k = new b(this);
        this.f8288l = cVar;
    }

    private final void F(i iVar) {
        int i6;
        int i7 = this.f8286j + 1;
        i[] iVarArr = this.f8284h;
        if (i7 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f8284h = iVarArr2;
            this.f8285i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f8284h;
        int i8 = this.f8286j;
        iVarArr3[i8] = iVar;
        int i9 = i8 + 1;
        this.f8286j = i9;
        if (i9 > 1 && iVarArr3[i8].f8296c > iVar.f8296c) {
            int i10 = 0;
            while (true) {
                i6 = this.f8286j;
                if (i10 >= i6) {
                    break;
                }
                this.f8285i[i10] = this.f8284h[i10];
                i10++;
            }
            Arrays.sort(this.f8285i, 0, i6, new a());
            for (int i11 = 0; i11 < this.f8286j; i11++) {
                this.f8284h[i11] = this.f8285i[i11];
            }
        }
        iVar.f8294a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i6 = 0;
        while (i6 < this.f8286j) {
            if (this.f8284h[i6] == iVar) {
                while (true) {
                    int i7 = this.f8286j;
                    if (i6 >= i7 - 1) {
                        this.f8286j = i7 - 1;
                        iVar.f8294a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f8284h;
                        int i8 = i6 + 1;
                        iVarArr[i6] = iVarArr[i8];
                        i6 = i8;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    @Override // b4.b
    public void B(d dVar, b4.b bVar, boolean z5) {
        i iVar = bVar.f8245a;
        if (iVar == null) {
            return;
        }
        b4.b.a aVar = bVar.f8249e;
        int iG = aVar.g();
        for (int i6 = 0; i6 < iG; i6++) {
            i iVarB = aVar.b(i6);
            float fI = aVar.i(i6);
            this.f8287k.b(iVarB);
            if (this.f8287k.a(iVar, fI)) {
                F(iVarB);
            }
            this.f8246b += bVar.f8246b * fI;
        }
        G(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // b4.b, b4.d.a
    public i a(d dVar, boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f8286j; i7++) {
            i iVar = this.f8284h[i7];
            if (!zArr[iVar.f8296c]) {
                this.f8287k.b(iVar);
                if (i6 == -1) {
                    if (this.f8287k.c()) {
                        i6 = i7;
                    }
                } else if (this.f8287k.d(this.f8284h[i6])) {
                    i6 = i7;
                }
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f8284h[i6];
    }

    @Override // b4.b, b4.d.a
    public void b(i iVar) {
        this.f8287k.b(iVar);
        this.f8287k.e();
        iVar.f8302i[iVar.f8298e] = 1.0f;
        F(iVar);
    }

    @Override // b4.b, b4.d.a
    public void clear() {
        this.f8286j = 0;
        this.f8246b = 0.0f;
    }

    @Override // b4.b, b4.d.a
    public boolean isEmpty() {
        return this.f8286j == 0;
    }

    @Override // b4.b
    public String toString() {
        String str = " goal -> (" + this.f8246b + ") : ";
        for (int i6 = 0; i6 < this.f8286j; i6++) {
            this.f8287k.b(this.f8284h[i6]);
            str = str + this.f8287k + " ";
        }
        return str;
    }
}
