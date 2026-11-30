package a4;

import b4.o;
import com.baidu.location.LocationClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f415f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    x3.i f418i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f410a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f416g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f417h = Integer.MIN_VALUE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f419a;

        static {
            int[] iArr = new int[b.values().length];
            f419a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f419a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f419a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f419a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f419a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f419a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f419a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f419a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f419a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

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
        this.f413d = eVar;
        this.f414e = bVar;
    }

    public boolean a(d dVar, int i6) {
        return b(dVar, i6, Integer.MIN_VALUE, false);
    }

    public boolean b(d dVar, int i6, int i7, boolean z6) {
        if (dVar == null) {
            q();
            return true;
        }
        if (!z6 && !p(dVar)) {
            return false;
        }
        this.f415f = dVar;
        if (dVar.f410a == null) {
            dVar.f410a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f415f.f410a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f416g = i6;
        this.f417h = i7;
        return true;
    }

    public void c(int i6, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f410a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                b4.i.a(it.next().f413d, i6, arrayList, oVar);
            }
        }
    }

    public HashSet<d> d() {
        return this.f410a;
    }

    public int e() {
        if (this.f412c) {
            return this.f411b;
        }
        return 0;
    }

    public int f() {
        d dVar;
        if (this.f413d.X() == 8) {
            return 0;
        }
        return (this.f417h == Integer.MIN_VALUE || (dVar = this.f415f) == null || dVar.f413d.X() != 8) ? this.f416g : this.f417h;
    }

    public final d g() {
        switch (a.f419a[this.f414e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return null;
            case 2:
                return this.f413d.S;
            case 3:
                return this.f413d.Q;
            case 4:
                return this.f413d.T;
            case 5:
                return this.f413d.R;
            default:
                throw new AssertionError(this.f414e.name());
        }
    }

    public e h() {
        return this.f413d;
    }

    public x3.i i() {
        return this.f418i;
    }

    public d j() {
        return this.f415f;
    }

    public b k() {
        return this.f414e;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f410a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet<d> hashSet = this.f410a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f412c;
    }

    public boolean o() {
        return this.f415f != null;
    }

    public boolean p(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarK = dVar.k();
        b bVar = this.f414e;
        if (bVarK == bVar) {
            return bVar != b.BASELINE || (dVar.h().b0() && h().b0());
        }
        switch (a.f419a[bVar.ordinal()]) {
            case 1:
                return (bVarK == b.BASELINE || bVarK == b.CENTER_X || bVarK == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z6 = bVarK == b.LEFT || bVarK == b.RIGHT;
                if (dVar.h() instanceof h) {
                    return z6 || bVarK == b.CENTER_X;
                }
                return z6;
            case 4:
            case 5:
                boolean z7 = bVarK == b.TOP || bVarK == b.BOTTOM;
                if (dVar.h() instanceof h) {
                    return z7 || bVarK == b.CENTER_Y;
                }
                return z7;
            case 6:
                return (bVarK == b.LEFT || bVarK == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return false;
            default:
                throw new AssertionError(this.f414e.name());
        }
    }

    public void q() {
        HashSet<d> hashSet;
        d dVar = this.f415f;
        if (dVar != null && (hashSet = dVar.f410a) != null) {
            hashSet.remove(this);
            if (this.f415f.f410a.size() == 0) {
                this.f415f.f410a = null;
            }
        }
        this.f410a = null;
        this.f415f = null;
        this.f416g = 0;
        this.f417h = Integer.MIN_VALUE;
        this.f412c = false;
        this.f411b = 0;
    }

    public void r() {
        this.f412c = false;
        this.f411b = 0;
    }

    public void s(x3.c cVar) {
        x3.i iVar = this.f418i;
        if (iVar == null) {
            this.f418i = new x3.i(x3.i.a.UNRESTRICTED, null);
        } else {
            iVar.f();
        }
    }

    public void t(int i6) {
        this.f411b = i6;
        this.f412c = true;
    }

    public String toString() {
        return this.f413d.v() + ":" + this.f414e.toString();
    }

    public void u(int i6) {
        if (o()) {
            this.f417h = i6;
        }
    }
}
