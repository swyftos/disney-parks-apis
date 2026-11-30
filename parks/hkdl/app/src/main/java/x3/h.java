package x3;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h extends x3.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f22847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f22848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f22850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f22851l;

    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f22859c - iVar2.f22859c;
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f22853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f22854b;

        public b(h hVar) {
            this.f22854b = hVar;
        }

        public boolean a(i iVar, float f6) {
            boolean z6 = true;
            if (!this.f22853a.f22857a) {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f7 = iVar.f22865i[i6];
                    if (f7 != 0.0f) {
                        float f8 = f7 * f6;
                        if (Math.abs(f8) < 1.0E-4f) {
                            f8 = 0.0f;
                        }
                        this.f22853a.f22865i[i6] = f8;
                    } else {
                        this.f22853a.f22865i[i6] = 0.0f;
                    }
                }
                return true;
            }
            for (int i7 = 0; i7 < 9; i7++) {
                float[] fArr = this.f22853a.f22865i;
                float f9 = fArr[i7] + (iVar.f22865i[i7] * f6);
                fArr[i7] = f9;
                if (Math.abs(f9) < 1.0E-4f) {
                    this.f22853a.f22865i[i7] = 0.0f;
                } else {
                    z6 = false;
                }
            }
            if (z6) {
                h.this.G(this.f22853a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f22853a = iVar;
        }

        public final boolean c() {
            for (int i6 = 8; i6 >= 0; i6--) {
                float f6 = this.f22853a.f22865i[i6];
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
                float f6 = iVar.f22865i[i6];
                float f7 = this.f22853a.f22865i[i6];
                if (f7 != f6) {
                    if (f7 < f6) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f22853a.f22865i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f22853a != null) {
                for (int i6 = 0; i6 < 9; i6++) {
                    str = str + this.f22853a.f22865i[i6] + " ";
                }
            }
            return str + "] " + this.f22853a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f22846g = 128;
        this.f22847h = new i[128];
        this.f22848i = new i[128];
        this.f22849j = 0;
        this.f22850k = new b(this);
        this.f22851l = cVar;
    }

    private final void F(i iVar) {
        int i6;
        int i7 = this.f22849j + 1;
        i[] iVarArr = this.f22847h;
        if (i7 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f22847h = iVarArr2;
            this.f22848i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f22847h;
        int i8 = this.f22849j;
        iVarArr3[i8] = iVar;
        int i9 = i8 + 1;
        this.f22849j = i9;
        if (i9 > 1 && iVarArr3[i8].f22859c > iVar.f22859c) {
            int i10 = 0;
            while (true) {
                i6 = this.f22849j;
                if (i10 >= i6) {
                    break;
                }
                this.f22848i[i10] = this.f22847h[i10];
                i10++;
            }
            Arrays.sort(this.f22848i, 0, i6, new a());
            for (int i11 = 0; i11 < this.f22849j; i11++) {
                this.f22847h[i11] = this.f22848i[i11];
            }
        }
        iVar.f22857a = true;
        iVar.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i6 = 0;
        while (i6 < this.f22849j) {
            if (this.f22847h[i6] == iVar) {
                while (true) {
                    int i7 = this.f22849j;
                    if (i6 >= i7 - 1) {
                        this.f22849j = i7 - 1;
                        iVar.f22857a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f22847h;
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

    @Override // x3.b
    public void B(d dVar, x3.b bVar, boolean z6) {
        i iVar = bVar.f22808a;
        if (iVar == null) {
            return;
        }
        x3.b.a aVar = bVar.f22812e;
        int iH = aVar.h();
        for (int i6 = 0; i6 < iH; i6++) {
            i iVarA = aVar.a(i6);
            float fJ = aVar.j(i6);
            this.f22850k.b(iVarA);
            if (this.f22850k.a(iVar, fJ)) {
                F(iVarA);
            }
            this.f22809b += bVar.f22809b * fJ;
        }
        G(iVar);
    }

    @Override // x3.b, x3.d.a
    public void b(i iVar) {
        this.f22850k.b(iVar);
        this.f22850k.e();
        iVar.f22865i[iVar.f22861e] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // x3.b, x3.d.a
    public i c(d dVar, boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f22849j; i7++) {
            i iVar = this.f22847h[i7];
            if (!zArr[iVar.f22859c]) {
                this.f22850k.b(iVar);
                if (i6 == -1) {
                    if (this.f22850k.c()) {
                        i6 = i7;
                    }
                } else if (this.f22850k.d(this.f22847h[i6])) {
                    i6 = i7;
                }
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f22847h[i6];
    }

    @Override // x3.b, x3.d.a
    public void clear() {
        this.f22849j = 0;
        this.f22809b = 0.0f;
    }

    @Override // x3.b, x3.d.a
    public boolean isEmpty() {
        return this.f22849j == 0;
    }

    @Override // x3.b
    public String toString() {
        String str = " goal -> (" + this.f22809b + ") : ";
        for (int i6 = 0; i6 < this.f22849j; i6++) {
            this.f22850k.b(this.f22847h[i6]);
            str = str + this.f22850k + " ";
        }
        return str;
    }
}
