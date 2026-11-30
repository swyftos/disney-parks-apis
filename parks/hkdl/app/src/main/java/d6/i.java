package d6;

import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f11941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11942f;

    public i(String str, long j6, long j7, long j8, File file) {
        this.f11937a = str;
        this.f11938b = j6;
        this.f11939c = j7;
        this.f11940d = file != null;
        this.f11941e = file;
        this.f11942f = j8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        if (!this.f11937a.equals(iVar.f11937a)) {
            return this.f11937a.compareTo(iVar.f11937a);
        }
        long j6 = this.f11938b - iVar.f11938b;
        if (j6 == 0) {
            return 0;
        }
        return j6 < 0 ? -1 : 1;
    }

    public boolean c() {
        return !this.f11940d;
    }

    public boolean d() {
        return this.f11939c == -1;
    }

    public String toString() {
        return "[" + this.f11938b + ", " + this.f11939c + "]";
    }
}
