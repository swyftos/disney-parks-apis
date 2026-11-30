package e6;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.y0;
import h6.q0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class u {
    private final a[] a;
    public final long b;

    public interface a {
        default void a(t.b bVar) {
        }

        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default androidx.media3.common.a getWrappedMetadataFormat() {
            return null;
        }
    }

    public u(a... aVarArr) {
        this(-9223372036854775807L, aVarArr);
    }

    private <T extends a> T d(a aVar, Class<T> cls, com.google.common.base.t<T> tVar) {
        if (!cls.isAssignableFrom(aVar.getClass())) {
            return null;
        }
        T tCast = cls.cast(aVar);
        if (tVar.apply(tCast)) {
            return tCast;
        }
        return null;
    }

    public u a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new u(this.b, (a[]) q0.Z0(this.a, aVarArr));
    }

    public u b(u uVar) {
        return uVar == null ? this : a(uVar.a);
    }

    public u c(long j) {
        return this.b == j ? this : new u(j, this.a);
    }

    public a e(int i) {
        return this.a[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (Arrays.equals(this.a, uVar.a) && this.b == uVar.b) {
                return true;
            }
        }
        return false;
    }

    public <T extends a> y0<T> f(Class<T> cls) {
        y0.a aVarO = y0.o();
        for (a aVar : this.a) {
            if (cls.isAssignableFrom(aVar.getClass())) {
                aVarO.i(cls.cast(aVar));
            }
        }
        return aVarO.m();
    }

    public <T extends a> T g(Class<T> cls) {
        return (T) h(cls, com.google.common.base.u.b());
    }

    public <T extends a> T h(Class<T> cls, com.google.common.base.t<T> tVar) {
        for (a aVar : this.a) {
            T t = (T) d(aVar, cls, tVar);
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + com.google.common.primitives.i.c(this.b);
    }

    public <T extends a> y0<T> i(Class<T> cls, com.google.common.base.t<T> tVar) {
        y0.a aVarO = y0.o();
        for (a aVar : this.a) {
            a aVarD = d(aVar, cls, tVar);
            if (aVarD != null) {
                aVarO.i(aVarD);
            }
        }
        return aVarO.m();
    }

    public int j() {
        return this.a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.a));
        if (this.b == -9223372036854775807L) {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            str = ", presentationTimeUs=" + this.b;
        }
        sb.append(str);
        return sb.toString();
    }

    public u(long j, a... aVarArr) {
        this.b = j;
        this.a = aVarArr;
    }

    public u(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    public u(long j, List<? extends a> list) {
        this(j, (a[]) list.toArray(new a[0]));
    }
}
