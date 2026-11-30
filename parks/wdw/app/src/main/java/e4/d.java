package e4;

import androidx.core.app.NotificationCompat;
import f4.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f10963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f10964f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b4.i f10967i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f10959a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10965g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f10966h = androidx.customview.widget.a.INVALID_ID;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10968a;

        static {
            int[] iArr = new int[b.values().length];
            f10968a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10968a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10968a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10968a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10968a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10968a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10968a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10968a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10968a[b.NONE.ordinal()] = 9;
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
        this.f10962d = eVar;
        this.f10963e = bVar;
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
        this.f10964f = dVar;
        if (dVar.f10959a == null) {
            dVar.f10959a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f10964f.f10959a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f10965g = i6;
        this.f10966h = i7;
        return true;
    }

    public void c(int i6, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f10959a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                f4.i.a(it.next().f10962d, i6, arrayList, oVar);
            }
        }
    }

    public HashSet<d> d() {
        return this.f10959a;
    }

    public int e() {
        if (this.f10961c) {
            return this.f10960b;
        }
        return 0;
    }

    public int f() {
        d dVar;
        if (this.f10962d.X() == 8) {
            return 0;
        }
        return (this.f10966h == Integer.MIN_VALUE || (dVar = this.f10964f) == null || dVar.f10962d.X() != 8) ? this.f10965g : this.f10966h;
    }

    public final d g() {
        switch (a.f10968a[this.f10963e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return null;
            case 2:
                return this.f10962d.S;
            case 3:
                return this.f10962d.Q;
            case 4:
                return this.f10962d.T;
            case 5:
                return this.f10962d.R;
            default:
                throw new AssertionError(this.f10963e.name());
        }
    }

    public e h() {
        return this.f10962d;
    }

    public b4.i i() {
        return this.f10967i;
    }

    public d j() {
        return this.f10964f;
    }

    public b k() {
        return this.f10963e;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f10959a;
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
        HashSet<d> hashSet = this.f10959a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f10961c;
    }

    public boolean o() {
        return this.f10964f != null;
    }

    public boolean p(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarK = dVar.k();
        b bVar = this.f10963e;
        if (bVarK == bVar) {
            return bVar != b.BASELINE || (dVar.h().b0() && h().b0());
        }
        switch (a.f10968a[bVar.ordinal()]) {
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
                throw new AssertionError(this.f10963e.name());
        }
    }

    public void q() {
        HashSet<d> hashSet;
        d dVar = this.f10964f;
        if (dVar != null && (hashSet = dVar.f10959a) != null) {
            hashSet.remove(this);
            if (this.f10964f.f10959a.size() == 0) {
                this.f10964f.f10959a = null;
            }
        }
        this.f10959a = null;
        this.f10964f = null;
        this.f10965g = 0;
        this.f10966h = androidx.customview.widget.a.INVALID_ID;
        this.f10961c = false;
        this.f10960b = 0;
    }

    public void r() {
        this.f10961c = false;
        this.f10960b = 0;
    }

    public void s(b4.c cVar) {
        b4.i iVar = this.f10967i;
        if (iVar == null) {
            this.f10967i = new b4.i(b4.i.a.UNRESTRICTED, null);
        } else {
            iVar.f();
        }
    }

    public void t(int i6) {
        this.f10960b = i6;
        this.f10961c = true;
    }

    public String toString() {
        return this.f10962d.v() + ":" + this.f10963e.toString();
    }

    public void u(int i6) {
        if (o()) {
            this.f10966h = i6;
        }
    }
}
