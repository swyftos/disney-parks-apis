package m4;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f18720e = new e(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18724d;

    static class a {
        static Insets a(int i6, int i7, int i8, int i9) {
            return Insets.of(i6, i7, i8, i9);
        }
    }

    private e(int i6, int i7, int i8, int i9) {
        this.f18721a = i6;
        this.f18722b = i7;
        this.f18723c = i8;
        this.f18724d = i9;
    }

    public static e a(e eVar, e eVar2) {
        return c(Math.max(eVar.f18721a, eVar2.f18721a), Math.max(eVar.f18722b, eVar2.f18722b), Math.max(eVar.f18723c, eVar2.f18723c), Math.max(eVar.f18724d, eVar2.f18724d));
    }

    public static e b(e eVar, e eVar2) {
        return c(Math.min(eVar.f18721a, eVar2.f18721a), Math.min(eVar.f18722b, eVar2.f18722b), Math.min(eVar.f18723c, eVar2.f18723c), Math.min(eVar.f18724d, eVar2.f18724d));
    }

    public static e c(int i6, int i7, int i8, int i9) {
        return (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) ? f18720e : new e(i6, i7, i8, i9);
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
        return this.f18724d == eVar.f18724d && this.f18721a == eVar.f18721a && this.f18723c == eVar.f18723c && this.f18722b == eVar.f18722b;
    }

    public Insets f() {
        return a.a(this.f18721a, this.f18722b, this.f18723c, this.f18724d);
    }

    public int hashCode() {
        return (((((this.f18721a * 31) + this.f18722b) * 31) + this.f18723c) * 31) + this.f18724d;
    }

    public String toString() {
        return "Insets{left=" + this.f18721a + ", top=" + this.f18722b + ", right=" + this.f18723c + ", bottom=" + this.f18724d + '}';
    }
}
