package X;

import Y.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f4764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f4765f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    U.i f4768i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f4760a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4766g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f4767h = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4769a;

        static {
            int[] iArr = new int[b.values().length];
            f4769a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4769a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4769a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4769a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4769a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4769a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4769a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4769a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4769a[b.NONE.ordinal()] = 9;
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
        this.f4763d = eVar;
        this.f4764e = bVar;
    }

    public boolean a(d dVar, int i5, int i6, boolean z4) {
        if (dVar == null) {
            p();
            return true;
        }
        if (!z4 && !o(dVar)) {
            return false;
        }
        this.f4765f = dVar;
        if (dVar.f4760a == null) {
            dVar.f4760a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f4765f.f4760a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f4766g = i5;
        this.f4767h = i6;
        return true;
    }

    public void b(int i5, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f4760a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                Y.i.a(it.next().f4763d, i5, arrayList, oVar);
            }
        }
    }

    public HashSet<d> c() {
        return this.f4760a;
    }

    public int d() {
        if (this.f4762c) {
            return this.f4761b;
        }
        return 0;
    }

    public int e() {
        d dVar;
        if (this.f4763d.T() == 8) {
            return 0;
        }
        return (this.f4767h == Integer.MIN_VALUE || (dVar = this.f4765f) == null || dVar.f4763d.T() != 8) ? this.f4766g : this.f4767h;
    }

    public final d f() {
        switch (a.f4769a[this.f4764e.ordinal()]) {
            case 1:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return null;
            case 2:
                return this.f4763d.f4807Q;
            case 3:
                return this.f4763d.f4805O;
            case 4:
                return this.f4763d.f4808R;
            case 5:
                return this.f4763d.f4806P;
            default:
                throw new AssertionError(this.f4764e.name());
        }
    }

    public e g() {
        return this.f4763d;
    }

    public U.i h() {
        return this.f4768i;
    }

    public d i() {
        return this.f4765f;
    }

    public b j() {
        return this.f4764e;
    }

    public boolean k() {
        HashSet<d> hashSet = this.f4760a;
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
        HashSet<d> hashSet = this.f4760a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean m() {
        return this.f4762c;
    }

    public boolean n() {
        return this.f4765f != null;
    }

    public boolean o(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarJ = dVar.j();
        b bVar = this.f4764e;
        if (bVarJ == bVar) {
            return bVar != b.BASELINE || (dVar.g().X() && g().X());
        }
        switch (a.f4769a[bVar.ordinal()]) {
            case 1:
                return (bVarJ == b.BASELINE || bVarJ == b.CENTER_X || bVarJ == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z4 = bVarJ == b.LEFT || bVarJ == b.RIGHT;
                if (dVar.g() instanceof g) {
                    return z4 || bVarJ == b.CENTER_X;
                }
                return z4;
            case 4:
            case 5:
                boolean z5 = bVarJ == b.TOP || bVarJ == b.BOTTOM;
                if (dVar.g() instanceof g) {
                    return z5 || bVarJ == b.CENTER_Y;
                }
                return z5;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return (bVarJ == b.LEFT || bVarJ == b.RIGHT) ? false : true;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f4764e.name());
        }
    }

    public void p() {
        HashSet<d> hashSet;
        d dVar = this.f4765f;
        if (dVar != null && (hashSet = dVar.f4760a) != null) {
            hashSet.remove(this);
            if (this.f4765f.f4760a.size() == 0) {
                this.f4765f.f4760a = null;
            }
        }
        this.f4760a = null;
        this.f4765f = null;
        this.f4766g = 0;
        this.f4767h = Integer.MIN_VALUE;
        this.f4762c = false;
        this.f4761b = 0;
    }

    public void q() {
        this.f4762c = false;
        this.f4761b = 0;
    }

    public void r(U.c cVar) {
        U.i iVar = this.f4768i;
        if (iVar == null) {
            this.f4768i = new U.i(U.i.a.UNRESTRICTED, null);
        } else {
            iVar.j();
        }
    }

    public void s(int i5) {
        this.f4761b = i5;
        this.f4762c = true;
    }

    public String toString() {
        return this.f4763d.r() + ":" + this.f4764e.toString();
    }
}
