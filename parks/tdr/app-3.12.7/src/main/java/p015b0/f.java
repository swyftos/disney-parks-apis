package p015b0;

import android.graphics.Insets;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f22480e = new f(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22484d;

    /* JADX INFO: compiled from: Insets.java */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private f(int i10, int i11, int i12, int i13) {
        this.f22481a = i10;
        this.f22482b = i11;
        this.f22483c = i12;
        this.f22484d = i13;
    }

    public static f a(f fVar, f fVar2) {
        return b(Math.max(fVar.f22481a, fVar2.f22481a), Math.max(fVar.f22482b, fVar2.f22482b), Math.max(fVar.f22483c, fVar2.f22483c), Math.max(fVar.f22484d, fVar2.f22484d));
    }

    public static f b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f22480e : new f(i10, i11, i12, i13);
    }

    public static f c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets d() {
        return a.a(this.f22481a, this.f22482b, this.f22483c, this.f22484d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f22484d == fVar.f22484d && this.f22481a == fVar.f22481a && this.f22483c == fVar.f22483c && this.f22482b == fVar.f22482b;
    }

    public int hashCode() {
        return (((((this.f22481a * 31) + this.f22482b) * 31) + this.f22483c) * 31) + this.f22484d;
    }

    public String toString() {
        return "Insets{left=" + this.f22481a + ", top=" + this.f22482b + ", right=" + this.f22483c + ", bottom=" + this.f22484d + '}';
    }
}
