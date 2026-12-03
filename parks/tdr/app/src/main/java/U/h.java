package U;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h extends U.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f4400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f4401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f4403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f4404l;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f4412c - iVar2.f4412c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f4406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f4407b;

        public b(h hVar) {
            this.f4407b = hVar;
        }

        public boolean a(i iVar, float f5) {
            boolean z4 = true;
            if (!this.f4406a.f4410a) {
                for (int i5 = 0; i5 < 9; i5++) {
                    float f6 = iVar.f4418i[i5];
                    if (f6 != 0.0f) {
                        float f7 = f6 * f5;
                        if (Math.abs(f7) < 1.0E-4f) {
                            f7 = 0.0f;
                        }
                        this.f4406a.f4418i[i5] = f7;
                    } else {
                        this.f4406a.f4418i[i5] = 0.0f;
                    }
                }
                return true;
            }
            for (int i6 = 0; i6 < 9; i6++) {
                float[] fArr = this.f4406a.f4418i;
                float f8 = fArr[i6] + (iVar.f4418i[i6] * f5);
                fArr[i6] = f8;
                if (Math.abs(f8) < 1.0E-4f) {
                    this.f4406a.f4418i[i6] = 0.0f;
                } else {
                    z4 = false;
                }
            }
            if (z4) {
                h.this.G(this.f4406a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f4406a = iVar;
        }

        public final boolean c() {
            for (int i5 = 8; i5 >= 0; i5--) {
                float f5 = this.f4406a.f4418i[i5];
                if (f5 > 0.0f) {
                    return false;
                }
                if (f5 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            for (int i5 = 8; i5 >= 0; i5--) {
                float f5 = iVar.f4418i[i5];
                float f6 = this.f4406a.f4418i[i5];
                if (f6 != f5) {
                    if (f6 < f5) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f4406a.f4418i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f4406a != null) {
                for (int i5 = 0; i5 < 9; i5++) {
                    str = str + this.f4406a.f4418i[i5] + " ";
                }
            }
            return str + "] " + this.f4406a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f4399g = 128;
        this.f4400h = new i[128];
        this.f4401i = new i[128];
        this.f4402j = 0;
        this.f4403k = new b(this);
        this.f4404l = cVar;
    }

    private final void F(i iVar) {
        int i5;
        int i6 = this.f4402j + 1;
        i[] iVarArr = this.f4400h;
        if (i6 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f4400h = iVarArr2;
            this.f4401i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f4400h;
        int i7 = this.f4402j;
        iVarArr3[i7] = iVar;
        int i8 = i7 + 1;
        this.f4402j = i8;
        if (i8 > 1 && iVarArr3[i7].f4412c > iVar.f4412c) {
            int i9 = 0;
            while (true) {
                i5 = this.f4402j;
                if (i9 >= i5) {
                    break;
                }
                this.f4401i[i9] = this.f4400h[i9];
                i9++;
            }
            Arrays.sort(this.f4401i, 0, i5, new a());
            for (int i10 = 0; i10 < this.f4402j; i10++) {
                this.f4400h[i10] = this.f4401i[i10];
            }
        }
        iVar.f4410a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i5 = 0;
        while (i5 < this.f4402j) {
            if (this.f4400h[i5] == iVar) {
                while (true) {
                    int i6 = this.f4402j;
                    if (i5 >= i6 - 1) {
                        this.f4402j = i6 - 1;
                        iVar.f4410a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f4400h;
                        int i7 = i5 + 1;
                        iVarArr[i5] = iVarArr[i7];
                        i5 = i7;
                    }
                }
            } else {
                i5++;
            }
        }
    }

    @Override // U.b
    public void B(d dVar, U.b bVar, boolean z4) {
        i iVar = bVar.f4361a;
        if (iVar == null) {
            return;
        }
        U.b.a aVar = bVar.f4365e;
        int iF = aVar.f();
        for (int i5 = 0; i5 < iF; i5++) {
            i iVarB = aVar.b(i5);
            float fI = aVar.i(i5);
            this.f4403k.b(iVarB);
            if (this.f4403k.a(iVar, fI)) {
                F(iVarB);
            }
            this.f4362b += bVar.f4362b * fI;
        }
        G(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // U.b, U.d.a
    public i a(d dVar, boolean[] zArr) {
        int i5 = -1;
        for (int i6 = 0; i6 < this.f4402j; i6++) {
            i iVar = this.f4400h[i6];
            if (!zArr[iVar.f4412c]) {
                this.f4403k.b(iVar);
                if (i5 == -1) {
                    if (this.f4403k.c()) {
                        i5 = i6;
                    }
                } else if (this.f4403k.d(this.f4400h[i5])) {
                    i5 = i6;
                }
            }
        }
        if (i5 == -1) {
            return null;
        }
        return this.f4400h[i5];
    }

    @Override // U.b, U.d.a
    public void b(i iVar) {
        this.f4403k.b(iVar);
        this.f4403k.e();
        iVar.f4418i[iVar.f4414e] = 1.0f;
        F(iVar);
    }

    @Override // U.b, U.d.a
    public void clear() {
        this.f4402j = 0;
        this.f4362b = 0.0f;
    }

    @Override // U.b, U.d.a
    public boolean isEmpty() {
        return this.f4402j == 0;
    }

    @Override // U.b
    public String toString() {
        String str = " goal -> (" + this.f4362b + ") : ";
        for (int i5 = 0; i5 < this.f4402j; i5++) {
            this.f4403k.b(this.f4400h[i5]);
            str = str + this.f4403k + " ";
        }
        return str;
    }
}
