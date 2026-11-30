package d6;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet<s> f11955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<a> f11956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o f11957e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11959b;

        public a(long j6, long j7) {
            this.f11958a = j6;
            this.f11959b = j7;
        }

        public boolean a(long j6, long j7) {
            long j8 = this.f11959b;
            if (j8 == -1) {
                return j6 >= this.f11958a;
            }
            if (j7 == -1) {
                return false;
            }
            long j9 = this.f11958a;
            return j9 <= j6 && j6 + j7 <= j9 + j8;
        }

        public boolean b(long j6, long j7) {
            long j8 = this.f11958a;
            if (j8 > j6) {
                return j7 == -1 || j6 + j7 > j8;
            }
            long j9 = this.f11959b;
            return j9 == -1 || j8 + j9 > j6;
        }
    }

    public k(int i6, String str) {
        this(i6, str, o.f11980c);
    }

    public void a(s sVar) {
        this.f11955c.add(sVar);
    }

    public boolean b(n nVar) {
        o oVar = this.f11957e;
        o oVarF = oVar.f(nVar);
        this.f11957e = oVarF;
        return !oVarF.equals(oVar);
    }

    public long c(long j6, long j7) {
        com.google.common.base.p.d(j6 >= 0);
        com.google.common.base.p.d(j7 >= 0);
        s sVarE = e(j6, j7);
        if (sVarE.c()) {
            return -Math.min(sVarE.d() ? Long.MAX_VALUE : sVarE.f11939c, j7);
        }
        long j8 = j6 + j7;
        long j9 = j8 >= 0 ? j8 : Long.MAX_VALUE;
        long jMax = sVarE.f11938b + sVarE.f11939c;
        if (jMax < j9) {
            for (s sVar : this.f11955c.tailSet(sVarE, false)) {
                long j10 = sVar.f11938b;
                if (j10 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j10 + sVar.f11939c);
                if (jMax >= j9) {
                    break;
                }
            }
        }
        return Math.min(jMax - j6, j7);
    }

    public o d() {
        return this.f11957e;
    }

    public s e(long j6, long j7) {
        s sVarJ = s.j(this.f11954b, j6);
        s sVarFloor = this.f11955c.floor(sVarJ);
        if (sVarFloor != null && sVarFloor.f11938b + sVarFloor.f11939c > j6) {
            return sVarFloor;
        }
        s sVarCeiling = this.f11955c.ceiling(sVarJ);
        if (sVarCeiling != null) {
            long j8 = sVarCeiling.f11938b - j6;
            j7 = j7 == -1 ? j8 : Math.min(j8, j7);
        }
        return s.h(this.f11954b, j6, j7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f11953a == kVar.f11953a && this.f11954b.equals(kVar.f11954b) && this.f11955c.equals(kVar.f11955c) && this.f11957e.equals(kVar.f11957e)) {
                return true;
            }
        }
        return false;
    }

    public TreeSet<s> f() {
        return this.f11955c;
    }

    public boolean g() {
        return this.f11955c.isEmpty();
    }

    public boolean h(long j6, long j7) {
        for (int i6 = 0; i6 < this.f11956d.size(); i6++) {
            if (this.f11956d.get(i6).a(j6, j7)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f11953a * 31) + this.f11954b.hashCode()) * 31) + this.f11957e.hashCode();
    }

    public boolean i() {
        return this.f11956d.isEmpty();
    }

    public boolean j(long j6, long j7) {
        for (int i6 = 0; i6 < this.f11956d.size(); i6++) {
            if (this.f11956d.get(i6).b(j6, j7)) {
                return false;
            }
        }
        this.f11956d.add(new a(j6, j7));
        return true;
    }

    public boolean k(i iVar) {
        if (!this.f11955c.remove(iVar)) {
            return false;
        }
        File file = iVar.f11941e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public s l(s sVar, long j6, boolean z6) {
        long j7;
        com.google.common.base.p.y(this.f11955c.remove(sVar));
        File file = (File) com.google.common.base.p.s(sVar.f11941e);
        if (z6) {
            j7 = j6;
            File fileL = s.l((File) com.google.common.base.p.s(file.getParentFile()), this.f11953a, sVar.f11938b, j7);
            if (file.renameTo(fileL)) {
                file = fileL;
            } else {
                v.h("CachedContent", "Failed to rename " + file + " to " + fileL);
            }
        } else {
            j7 = j6;
        }
        s sVarE = sVar.e(file, j7);
        this.f11955c.add(sVarE);
        return sVarE;
    }

    public void m(long j6) {
        for (int i6 = 0; i6 < this.f11956d.size(); i6++) {
            if (this.f11956d.get(i6).f11958a == j6) {
                this.f11956d.remove(i6);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public k(int i6, String str, o oVar) {
        this.f11953a = i6;
        this.f11954b = str;
        this.f11957e = oVar;
        this.f11955c = new TreeSet<>();
        this.f11956d = new ArrayList<>();
    }
}
