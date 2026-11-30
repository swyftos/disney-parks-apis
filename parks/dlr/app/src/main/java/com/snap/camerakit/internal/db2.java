package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class db2 implements Comparable {
    public final long a;
    public final boolean b;

    public db2(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(db2 db2Var) {
        vc0.j(db2Var, "other");
        if (c() != db2Var.c()) {
            if (c() < db2Var.c()) {
                return -1;
            }
            return c() > db2Var.c() ? 1 : 0;
        }
        if (!d() || db2Var.d()) {
            return (d() || !db2Var.d()) ? 0 : -1;
        }
        return 1;
    }

    public long c() {
        return this.a;
    }

    public boolean d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db2) || ((this instanceof f12) ^ (obj instanceof f12))) {
            return false;
        }
        db2 db2Var = (db2) obj;
        return c() == db2Var.c() && d() == db2Var.d();
    }

    public final int hashCode() {
        return Boolean.hashCode(d()) + (Long.hashCode(c()) * 31);
    }

    public String toString() {
        return "Priority(importance=" + c() + ", userVisible=" + d() + ')';
    }
}
