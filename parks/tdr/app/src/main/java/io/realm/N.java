package io.realm;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: RealmAny.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class N {
    private final Q a;

    /* JADX INFO: compiled from: RealmAny.java */
    public enum a {
        INTEGER(RealmFieldType.INTEGER, Long.class),
        BOOLEAN(RealmFieldType.BOOLEAN, Boolean.class),
        STRING(RealmFieldType.STRING, String.class),
        BINARY(RealmFieldType.BINARY, Byte[].class),
        DATE(RealmFieldType.DATE, Date.class),
        FLOAT(RealmFieldType.FLOAT, Float.class),
        DOUBLE(RealmFieldType.DOUBLE, Double.class),
        DECIMAL128(RealmFieldType.DECIMAL128, Decimal128.class),
        OBJECT_ID(RealmFieldType.OBJECT_ID, ObjectId.class),
        OBJECT(RealmFieldType.TYPED_LINK, Z.class),
        UUID(RealmFieldType.UUID, UUID.class),
        NULL(null, null);

        private static final a[] o = new a[19];
        private final Class<?> a;
        private final RealmFieldType b;

        static {
            for (a aVar : values()) {
                if (aVar != NULL) {
                    o[aVar.b.getNativeValue()] = aVar;
                }
            }
            o[RealmFieldType.OBJECT.getNativeValue()] = OBJECT;
        }

        a(RealmFieldType realmFieldType, Class cls) {
            this.b = realmFieldType;
            this.a = cls;
        }

        public static a a(int i) {
            return i == -1 ? NULL : o[i];
        }

        public Class<?> b() {
            return this.a;
        }
    }

    N(Q q) {
        this.a = q;
    }

    public static N e(Z z) {
        return new N(z == null ? new B() : new C1484b0(z));
    }

    public static N f(Boolean bool) {
        return new N(bool == null ? new B() : new C1501e(bool));
    }

    public static N g(Integer num) {
        return new N(num == null ? new B() : new C1615v(num));
    }

    public static N h(Long l) {
        return new N(l == null ? new B() : new C1615v(l));
    }

    public static N i(String str) {
        return new N(str == null ? new B() : new C1557k0(str));
    }

    public static N j(Date date) {
        return new N(date == null ? new B() : new C1525i(date));
    }

    public <T extends Z> T a(Class<T> cls) {
        return (T) this.a.g(cls);
    }

    final long b() {
        return this.a.c();
    }

    public a c() {
        return this.a.e();
    }

    public Class<?> d() {
        return this.a.f();
    }

    @SuppressFBWarnings({"NP_METHOD_PARAMETER_TIGHTENS_ANNOTATION"})
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N) {
            return this.a.equals(((N) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
