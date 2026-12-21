package io.realm;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: RealmAny.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q f34555a;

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


        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final a[] f34568o = new a[19];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f34570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RealmFieldType f34571b;

        static {
            for (a aVar : values()) {
                if (aVar != NULL) {
                    f34568o[aVar.f34571b.getNativeValue()] = aVar;
                }
            }
            f34568o[RealmFieldType.OBJECT.getNativeValue()] = OBJECT;
        }

        a(RealmFieldType realmFieldType, Class cls) {
            this.f34571b = realmFieldType;
            this.f34570a = cls;
        }

        public static a a(int i10) {
            return i10 == -1 ? NULL : f34568o[i10];
        }

        public Class<?> b() {
            return this.f34570a;
        }
    }

    N(Q q10) {
        this.f34555a = q10;
    }

    public static N e(Z z10) {
        return new N(z10 == null ? new B() : new C3459b0(z10));
    }

    public static N f(Boolean bool) {
        return new N(bool == null ? new B() : new C3476e(bool));
    }

    public static N g(Integer num) {
        return new N(num == null ? new B() : new C3596v(num));
    }

    public static N h(Long l10) {
        return new N(l10 == null ? new B() : new C3596v(l10));
    }

    public static N i(String str) {
        return new N(str == null ? new B() : new C3532k0(str));
    }

    public static N j(Date date) {
        return new N(date == null ? new B() : new C3500i(date));
    }

    public <T extends Z> T a(Class<T> cls) {
        return (T) this.f34555a.g(cls);
    }

    final long b() {
        return this.f34555a.c();
    }

    public a c() {
        return this.f34555a.e();
    }

    public Class<?> d() {
        return this.f34555a.f();
    }

    @SuppressFBWarnings({"NP_METHOD_PARAMETER_TIGHTENS_ANNOTATION"})
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N) {
            return this.f34555a.equals(((N) obj).f34555a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34555a.hashCode();
    }

    public String toString() {
        return this.f34555a.toString();
    }
}
