package x5;

import java.util.Arrays;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a[] f23397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23398b;

    public interface a {
        default byte[] a() {
            return null;
        }

        default androidx.media3.common.a b() {
            return null;
        }

        default void c(t.b bVar) {
        }
    }

    public u(a... aVarArr) {
        this(-9223372036854775807L, aVarArr);
    }

    private <T extends a> T d(a aVar, Class<T> cls, com.google.common.base.q<T> qVar) {
        if (!cls.isAssignableFrom(aVar.getClass())) {
            return null;
        }
        T tCast = cls.cast(aVar);
        if (qVar.apply(tCast)) {
            return tCast;
        }
        return null;
    }

    public u a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new u(this.f23398b, (a[]) t0.Z0(this.f23397a, aVarArr));
    }

    public u b(u uVar) {
        return uVar == null ? this : a(uVar.f23397a);
    }

    public u c(long j6) {
        return this.f23398b == j6 ? this : new u(j6, this.f23397a);
    }

    public a e(int i6) {
        return this.f23397a[i6];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (Arrays.equals(this.f23397a, uVar.f23397a) && this.f23398b == uVar.f23398b) {
                return true;
            }
        }
        return false;
    }

    public <T extends a> com.google.common.collect.j0<T> f(Class<T> cls) {
        com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
        for (a aVar : this.f23397a) {
            if (cls.isAssignableFrom(aVar.getClass())) {
                aVarM.i(cls.cast(aVar));
            }
        }
        return aVarM.m();
    }

    public <T extends a> T g(Class<T> cls) {
        return (T) h(cls, com.google.common.base.r.b());
    }

    public <T extends a> T h(Class<T> cls, com.google.common.base.q<T> qVar) {
        for (a aVar : this.f23397a) {
            T t6 = (T) d(aVar, cls, qVar);
            if (t6 != null) {
                return t6;
            }
        }
        return null;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f23397a) * 31) + com.google.common.primitives.i.c(this.f23398b);
    }

    public <T extends a> com.google.common.collect.j0<T> i(Class<T> cls, com.google.common.base.q<T> qVar) {
        com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
        for (a aVar : this.f23397a) {
            a aVarD = d(aVar, cls, qVar);
            if (aVarD != null) {
                aVarM.i(aVarD);
            }
        }
        return aVarM.m();
    }

    public int j() {
        return this.f23397a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f23397a));
        if (this.f23398b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f23398b;
        }
        sb.append(str);
        return sb.toString();
    }

    public u(long j6, a... aVarArr) {
        this.f23398b = j6;
        this.f23397a = aVarArr;
    }

    public u(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    public u(long j6, List<? extends a> list) {
        this(j6, (a[]) list.toArray(new a[0]));
    }
}
