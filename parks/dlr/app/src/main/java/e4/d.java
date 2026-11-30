package e4;

import androidx.core.app.NotificationCompat;
import f4.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f11195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f11196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f11197f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b4.i f11200i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f11192a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11198g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f11199h = androidx.customview.widget.a.INVALID_ID;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11201a;

        static {
            int[] iArr = new int[b.values().length];
            f11201a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11201a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11201a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11201a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11201a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11201a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11201a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11201a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11201a[b.NONE.ordinal()] = 9;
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
        this.f11195d = eVar;
        this.f11196e = bVar;
    }

    public boolean a(d dVar, int i6) {
        return b(dVar, i6, androidx.customview.widget.a.INVALID_ID, false);
    }

    public boolean b(d dVar, int i6, int i7, boolean z5) {
        if (dVar == null) {
            q();
            return true;
        }
        if (!z5 && !p(dVar)) {
            return false;
        }
        this.f11197f = dVar;
        if (dVar.f11192a == null) {
            dVar.f11192a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f11197f.f11192a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f11198g = i6;
        this.f11199h = i7;
        return true;
    }

    public void c(int i6, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f11192a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                f4.i.a(it.next().f11195d, i6, arrayList, oVar);
            }
        }
    }

    public HashSet<d> d() {
        return this.f11192a;
    }

    public int e() {
        if (this.f11194c) {
            return this.f11193b;
        }
        return 0;
    }

    public int f() {
        d dVar;
        if (this.f11195d.X() == 8) {
            return 0;
        }
        return (this.f11199h == Integer.MIN_VALUE || (dVar = this.f11197f) == null || dVar.f11195d.X() != 8) ? this.f11198g : this.f11199h;
    }

    public final d g() {
        switch (a.f11201a[this.f11196e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return null;
            case 2:
                return this.f11195d.S;
            case 3:
                return this.f11195d.Q;
            case 4:
                return this.f11195d.T;
            case 5:
                return this.f11195d.R;
            default:
                throw new AssertionError(this.f11196e.name());
        }
    }

    public e h() {
        return this.f11195d;
    }

    public b4.i i() {
        return this.f11200i;
    }

    public d j() {
        return this.f11197f;
    }

    public b k() {
        return this.f11196e;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f11192a;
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
        HashSet<d> hashSet = this.f11192a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f11194c;
    }

    public boolean o() {
        return this.f11197f != null;
    }

    public boolean p(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarK = dVar.k();
        b bVar = this.f11196e;
        if (bVarK == bVar) {
            return bVar != b.BASELINE || (dVar.h().b0() && h().b0());
        }
        switch (a.f11201a[bVar.ordinal()]) {
            case 1:
                return (bVarK == b.BASELINE || bVarK == b.CENTER_X || bVarK == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z5 = bVarK == b.LEFT || bVarK == b.RIGHT;
                if (dVar.h() instanceof h) {
                    return z5 || bVarK == b.CENTER_X;
                }
                return z5;
            case 4:
            case 5:
                boolean z6 = bVarK == b.TOP || bVarK == b.BOTTOM;
                if (dVar.h() instanceof h) {
                    return z6 || bVarK == b.CENTER_Y;
                }
                return z6;
            case 6:
                return (bVarK == b.LEFT || bVarK == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return false;
            default:
                throw new AssertionError(this.f11196e.name());
        }
    }

    public void q() {
        HashSet<d> hashSet;
        d dVar = this.f11197f;
        if (dVar != null && (hashSet = dVar.f11192a) != null) {
            hashSet.remove(this);
            if (this.f11197f.f11192a.size() == 0) {
                this.f11197f.f11192a = null;
            }
        }
        this.f11192a = null;
        this.f11197f = null;
        this.f11198g = 0;
        this.f11199h = androidx.customview.widget.a.INVALID_ID;
        this.f11194c = false;
        this.f11193b = 0;
    }

    public void r() {
        this.f11194c = false;
        this.f11193b = 0;
    }

    public void s(b4.c cVar) {
        b4.i iVar = this.f11200i;
        if (iVar == null) {
            this.f11200i = new b4.i(b4.i.a.UNRESTRICTED, null);
        } else {
            iVar.f();
        }
    }

    public void t(int i6) {
        this.f11193b = i6;
        this.f11194c = true;
    }

    public String toString() {
        return this.f11195d.v() + ":" + this.f11196e.toString();
    }

    public void u(int i6) {
        if (o()) {
            this.f11199h = i6;
        }
    }
}
