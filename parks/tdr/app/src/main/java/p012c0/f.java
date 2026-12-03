package p012c0;

import android.graphics.Insets;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f13597e = new f(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13601d;

    /* JADX INFO: compiled from: Insets.java */
    static class a {
        static Insets a(int i5, int i6, int i7, int i8) {
            return Insets.of(i5, i6, i7, i8);
        }
    }

    private f(int i5, int i6, int i7, int i8) {
        this.f13598a = i5;
        this.f13599b = i6;
        this.f13600c = i7;
        this.f13601d = i8;
    }

    public static f a(f fVar, f fVar2) {
        return b(Math.max(fVar.f13598a, fVar2.f13598a), Math.max(fVar.f13599b, fVar2.f13599b), Math.max(fVar.f13600c, fVar2.f13600c), Math.max(fVar.f13601d, fVar2.f13601d));
    }

    public static f b(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f13597e : new f(i5, i6, i7, i8);
    }

    public static f c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets d() {
        return a.a(this.f13598a, this.f13599b, this.f13600c, this.f13601d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13601d == fVar.f13601d && this.f13598a == fVar.f13598a && this.f13600c == fVar.f13600c && this.f13599b == fVar.f13599b;
    }

    public int hashCode() {
        return (((((this.f13598a * 31) + this.f13599b) * 31) + this.f13600c) * 31) + this.f13601d;
    }

    public String toString() {
        return "Insets{left=" + this.f13598a + ", top=" + this.f13599b + ", right=" + this.f13600c + ", bottom=" + this.f13601d + '}';
    }
}
