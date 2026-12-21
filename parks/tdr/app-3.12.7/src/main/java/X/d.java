package X;

import Y.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f12845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f12846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f12847f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    U.i f12850i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f12842a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12848g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f12849h = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12851a;

        static {
            int[] iArr = new int[b.values().length];
            f12851a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12851a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12851a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12851a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12851a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12851a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12851a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12851a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12851a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f12845d = eVar;
        this.f12846e = bVar;
    }

    public boolean a(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            p();
            return true;
        }
        if (!z10 && !o(dVar)) {
            return false;
        }
        this.f12847f = dVar;
        if (dVar.f12842a == null) {
            dVar.f12842a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f12847f.f12842a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f12848g = i10;
        this.f12849h = i11;
        return true;
    }

    public void b(int i10, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f12842a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                Y.i.a(it.next().f12845d, i10, arrayList, oVar);
            }
        }
    }

    public HashSet<d> c() {
        return this.f12842a;
    }

    public int d() {
        if (this.f12844c) {
            return this.f12843b;
        }
        return 0;
    }

    public int e() {
        d dVar;
        if (this.f12845d.T() == 8) {
            return 0;
        }
        return (this.f12849h == Integer.MIN_VALUE || (dVar = this.f12847f) == null || dVar.f12845d.T() != 8) ? this.f12848g : this.f12849h;
    }

    public final d f() {
        switch (a.f12851a[this.f12846e.ordinal()]) {
            case 1:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return null;
            case 2:
                return this.f12845d.f12889Q;
            case 3:
                return this.f12845d.f12887O;
            case 4:
                return this.f12845d.f12890R;
            case 5:
                return this.f12845d.f12888P;
            default:
                throw new AssertionError(this.f12846e.name());
        }
    }

    public e g() {
        return this.f12845d;
    }

    public U.i h() {
        return this.f12850i;
    }

    public d i() {
        return this.f12847f;
    }

    public b j() {
        return this.f12846e;
    }

    public boolean k() {
        HashSet<d> hashSet = this.f12842a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().n()) {
                return true;
            }
        }
        return false;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f12842a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean m() {
        return this.f12844c;
    }

    public boolean n() {
        return this.f12847f != null;
    }

    public boolean o(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarJ = dVar.j();
        b bVar = this.f12846e;
        if (bVarJ == bVar) {
            return bVar != b.BASELINE || (dVar.g().X() && g().X());
        }
        switch (a.f12851a[bVar.ordinal()]) {
            case 1:
                return (bVarJ == b.BASELINE || bVarJ == b.CENTER_X || bVarJ == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = bVarJ == b.LEFT || bVarJ == b.RIGHT;
                if (dVar.g() instanceof g) {
                    return z10 || bVarJ == b.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = bVarJ == b.TOP || bVarJ == b.BOTTOM;
                if (dVar.g() instanceof g) {
                    return z11 || bVarJ == b.CENTER_Y;
                }
                return z11;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return (bVarJ == b.LEFT || bVarJ == b.RIGHT) ? false : true;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f12846e.name());
        }
    }

    public void p() {
        HashSet<d> hashSet;
        d dVar = this.f12847f;
        if (dVar != null && (hashSet = dVar.f12842a) != null) {
            hashSet.remove(this);
            if (this.f12847f.f12842a.size() == 0) {
                this.f12847f.f12842a = null;
            }
        }
        this.f12842a = null;
        this.f12847f = null;
        this.f12848g = 0;
        this.f12849h = Integer.MIN_VALUE;
        this.f12844c = false;
        this.f12843b = 0;
    }

    public void q() {
        this.f12844c = false;
        this.f12843b = 0;
    }

    public void r(U.c cVar) {
        U.i iVar = this.f12850i;
        if (iVar == null) {
            this.f12850i = new U.i(U.i.a.UNRESTRICTED, null);
        } else {
            iVar.j();
        }
    }

    public void s(int i10) {
        this.f12843b = i10;
        this.f12844c = true;
    }

    public String toString() {
        return this.f12845d.r() + ":" + this.f12846e.toString();
    }
}
