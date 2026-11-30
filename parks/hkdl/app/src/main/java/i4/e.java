package i4;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f17352e = new e(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17356d;

    static class a {
        static Insets a(int i6, int i7, int i8, int i9) {
            return Insets.of(i6, i7, i8, i9);
        }
    }

    private e(int i6, int i7, int i8, int i9) {
        this.f17353a = i6;
        this.f17354b = i7;
        this.f17355c = i8;
        this.f17356d = i9;
    }

    public static e a(e eVar, e eVar2) {
        return c(Math.max(eVar.f17353a, eVar2.f17353a), Math.max(eVar.f17354b, eVar2.f17354b), Math.max(eVar.f17355c, eVar2.f17355c), Math.max(eVar.f17356d, eVar2.f17356d));
    }

    public static e b(e eVar, e eVar2) {
        return c(Math.min(eVar.f17353a, eVar2.f17353a), Math.min(eVar.f17354b, eVar2.f17354b), Math.min(eVar.f17355c, eVar2.f17355c), Math.min(eVar.f17356d, eVar2.f17356d));
    }

    public static e c(int i6, int i7, int i8, int i9) {
        return (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) ? f17352e : new e(i6, i7, i8, i9);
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
        return this.f17356d == eVar.f17356d && this.f17353a == eVar.f17353a && this.f17355c == eVar.f17355c && this.f17354b == eVar.f17354b;
    }

    public Insets f() {
        return a.a(this.f17353a, this.f17354b, this.f17355c, this.f17356d);
    }

    public int hashCode() {
        return (((((this.f17353a * 31) + this.f17354b) * 31) + this.f17355c) * 31) + this.f17356d;
    }

    public String toString() {
        return "Insets{left=" + this.f17353a + ", top=" + this.f17354b + ", right=" + this.f17355c + ", bottom=" + this.f17356d + '}';
    }
}
