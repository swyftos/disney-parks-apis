package m4;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f19366e = new e(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19370d;

    static class a {
        static Insets a(int i6, int i7, int i8, int i9) {
            return Insets.of(i6, i7, i8, i9);
        }
    }

    private e(int i6, int i7, int i8, int i9) {
        this.f19367a = i6;
        this.f19368b = i7;
        this.f19369c = i8;
        this.f19370d = i9;
    }

    public static e a(e eVar, e eVar2) {
        return c(Math.max(eVar.f19367a, eVar2.f19367a), Math.max(eVar.f19368b, eVar2.f19368b), Math.max(eVar.f19369c, eVar2.f19369c), Math.max(eVar.f19370d, eVar2.f19370d));
    }

    public static e b(e eVar, e eVar2) {
        return c(Math.min(eVar.f19367a, eVar2.f19367a), Math.min(eVar.f19368b, eVar2.f19368b), Math.min(eVar.f19369c, eVar2.f19369c), Math.min(eVar.f19370d, eVar2.f19370d));
    }

    public static e c(int i6, int i7, int i8, int i9) {
        return (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) ? f19366e : new e(i6, i7, i8, i9);
    }

    public static e d(Rect rect) {
        return c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static e e(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f19370d == eVar.f19370d && this.f19367a == eVar.f19367a && this.f19369c == eVar.f19369c && this.f19368b == eVar.f19368b;
    }

    public Insets f() {
        return a.a(this.f19367a, this.f19368b, this.f19369c, this.f19370d);
    }

    public int hashCode() {
        return (((((this.f19367a * 31) + this.f19368b) * 31) + this.f19369c) * 31) + this.f19370d;
    }

    public String toString() {
        return "Insets{left=" + this.f19367a + ", top=" + this.f19368b + ", right=" + this.f19369c + ", bottom=" + this.f19370d + '}';
    }
}
