package io.realm;

import io.realm.internal.OsObjectStore;
import io.realm.internal.Table;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: renamed from: io.realm.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmObjectSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1502e0 {
    static final Map<Class<?>, b> e;
    static final Map<Class<?>, b> f;
    static final Map<Class<?>, b> g;
    static final Map<Class<?>, b> h;
    final AbstractC1514g0 a;
    final AbstractC1477a b;
    final Table c;
    final io.realm.internal.c d;

    /* JADX INFO: renamed from: io.realm.e0$a */
    /* JADX INFO: compiled from: RealmObjectSchema.java */
    static final class a extends io.realm.internal.c {
        private final Table e;

        a(Table table) {
            super((io.realm.internal.c) null, false);
            this.e = table;
        }

        @Override // io.realm.internal.c
        protected void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            throw new UnsupportedOperationException("DynamicColumnIndices cannot copy");
        }

        @Override // io.realm.internal.c
        public void c(io.realm.internal.c cVar) {
            throw new UnsupportedOperationException("DynamicColumnIndices cannot be copied");
        }
    }

    /* JADX INFO: renamed from: io.realm.e0$b */
    /* JADX INFO: compiled from: RealmObjectSchema.java */
    static final class b {
        final RealmFieldType a;
        final RealmFieldType b;
        final boolean c;

        b(RealmFieldType realmFieldType, RealmFieldType realmFieldType2, boolean z) {
            this.a = realmFieldType;
            this.b = realmFieldType2;
            this.c = z;
        }
    }

    /* JADX INFO: renamed from: io.realm.e0$c */
    /* JADX INFO: compiled from: RealmObjectSchema.java */
    public interface c {
        void a(DynamicRealmObject dynamicRealmObject);
    }

    static {
        HashMap map = new HashMap();
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        map.put(String.class, new b(realmFieldType, RealmFieldType.STRING_LIST, true));
        RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
        RealmFieldType realmFieldType3 = RealmFieldType.INTEGER_LIST;
        b bVar = new b(realmFieldType2, realmFieldType3, false);
        Class cls = Short.TYPE;
        map.put(cls, bVar);
        map.put(Short.class, new b(realmFieldType2, realmFieldType3, true));
        b bVar2 = new b(realmFieldType2, realmFieldType3, false);
        Class cls2 = Integer.TYPE;
        map.put(cls2, bVar2);
        map.put(Integer.class, new b(realmFieldType2, realmFieldType3, true));
        b bVar3 = new b(realmFieldType2, realmFieldType3, false);
        Class cls3 = Long.TYPE;
        map.put(cls3, bVar3);
        map.put(Long.class, new b(realmFieldType2, realmFieldType3, true));
        RealmFieldType realmFieldType4 = RealmFieldType.FLOAT;
        RealmFieldType realmFieldType5 = RealmFieldType.FLOAT_LIST;
        b bVar4 = new b(realmFieldType4, realmFieldType5, false);
        Class cls4 = Float.TYPE;
        map.put(cls4, bVar4);
        map.put(Float.class, new b(realmFieldType4, realmFieldType5, true));
        RealmFieldType realmFieldType6 = RealmFieldType.DOUBLE;
        RealmFieldType realmFieldType7 = RealmFieldType.DOUBLE_LIST;
        b bVar5 = new b(realmFieldType6, realmFieldType7, false);
        Class cls5 = Double.TYPE;
        map.put(cls5, bVar5);
        map.put(Double.class, new b(realmFieldType6, realmFieldType7, true));
        RealmFieldType realmFieldType8 = RealmFieldType.BOOLEAN;
        RealmFieldType realmFieldType9 = RealmFieldType.BOOLEAN_LIST;
        b bVar6 = new b(realmFieldType8, realmFieldType9, false);
        Class cls6 = Boolean.TYPE;
        map.put(cls6, bVar6);
        map.put(Boolean.class, new b(realmFieldType8, realmFieldType9, true));
        b bVar7 = new b(realmFieldType2, realmFieldType3, false);
        Class cls7 = Byte.TYPE;
        map.put(cls7, bVar7);
        map.put(Byte.class, new b(realmFieldType2, realmFieldType3, true));
        RealmFieldType realmFieldType10 = RealmFieldType.BINARY;
        map.put(byte[].class, new b(realmFieldType10, RealmFieldType.BINARY_LIST, true));
        RealmFieldType realmFieldType11 = RealmFieldType.DATE;
        map.put(Date.class, new b(realmFieldType11, RealmFieldType.DATE_LIST, true));
        RealmFieldType realmFieldType12 = RealmFieldType.OBJECT_ID;
        map.put(ObjectId.class, new b(realmFieldType12, RealmFieldType.OBJECT_ID_LIST, true));
        RealmFieldType realmFieldType13 = RealmFieldType.DECIMAL128;
        map.put(Decimal128.class, new b(realmFieldType13, RealmFieldType.DECIMAL128_LIST, true));
        RealmFieldType realmFieldType14 = RealmFieldType.UUID;
        map.put(UUID.class, new b(realmFieldType14, RealmFieldType.UUID_LIST, true));
        RealmFieldType realmFieldType15 = RealmFieldType.MIXED;
        map.put(N.class, new b(realmFieldType15, RealmFieldType.MIXED_LIST, true));
        e = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put(String.class, new b(realmFieldType, RealmFieldType.STRING_TO_STRING_MAP, true));
        RealmFieldType realmFieldType16 = RealmFieldType.STRING_TO_INTEGER_MAP;
        map2.put(cls, new b(realmFieldType2, realmFieldType16, false));
        map2.put(Short.class, new b(realmFieldType2, realmFieldType16, true));
        map2.put(cls2, new b(realmFieldType2, realmFieldType16, false));
        map2.put(Integer.class, new b(realmFieldType2, realmFieldType16, true));
        map2.put(cls3, new b(realmFieldType2, realmFieldType16, false));
        map2.put(Long.class, new b(realmFieldType2, realmFieldType16, true));
        RealmFieldType realmFieldType17 = RealmFieldType.STRING_TO_FLOAT_MAP;
        map2.put(cls4, new b(realmFieldType4, realmFieldType17, false));
        map2.put(Float.class, new b(realmFieldType4, realmFieldType17, true));
        RealmFieldType realmFieldType18 = RealmFieldType.STRING_TO_DOUBLE_MAP;
        map2.put(cls5, new b(realmFieldType6, realmFieldType18, false));
        map2.put(Double.class, new b(realmFieldType6, realmFieldType18, true));
        RealmFieldType realmFieldType19 = RealmFieldType.STRING_TO_BOOLEAN_MAP;
        map2.put(cls6, new b(realmFieldType8, realmFieldType19, false));
        map2.put(Boolean.class, new b(realmFieldType8, realmFieldType19, true));
        map2.put(cls7, new b(realmFieldType2, realmFieldType16, false));
        map2.put(Byte.class, new b(realmFieldType2, realmFieldType16, true));
        map2.put(byte[].class, new b(realmFieldType10, RealmFieldType.STRING_TO_BINARY_MAP, true));
        map2.put(Date.class, new b(realmFieldType11, RealmFieldType.STRING_TO_DATE_MAP, true));
        map2.put(ObjectId.class, new b(realmFieldType12, RealmFieldType.STRING_TO_OBJECT_ID_MAP, true));
        map2.put(Decimal128.class, new b(realmFieldType13, RealmFieldType.STRING_TO_DECIMAL128_MAP, true));
        map2.put(UUID.class, new b(realmFieldType14, RealmFieldType.STRING_TO_UUID_MAP, true));
        map2.put(N.class, new b(realmFieldType15, RealmFieldType.STRING_TO_MIXED_MAP, true));
        f = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        map3.put(String.class, new b(realmFieldType, RealmFieldType.STRING_SET, true));
        RealmFieldType realmFieldType20 = RealmFieldType.INTEGER_SET;
        map3.put(cls, new b(realmFieldType2, realmFieldType20, false));
        map3.put(Short.class, new b(realmFieldType2, realmFieldType20, true));
        map3.put(cls2, new b(realmFieldType2, realmFieldType20, false));
        map3.put(Integer.class, new b(realmFieldType2, realmFieldType20, true));
        map3.put(cls3, new b(realmFieldType2, realmFieldType20, false));
        map3.put(Long.class, new b(realmFieldType2, realmFieldType20, true));
        RealmFieldType realmFieldType21 = RealmFieldType.FLOAT_SET;
        map3.put(cls4, new b(realmFieldType4, realmFieldType21, false));
        map3.put(Float.class, new b(realmFieldType4, realmFieldType21, true));
        RealmFieldType realmFieldType22 = RealmFieldType.DOUBLE_SET;
        map3.put(cls5, new b(realmFieldType6, realmFieldType22, false));
        map3.put(Double.class, new b(realmFieldType6, realmFieldType22, true));
        RealmFieldType realmFieldType23 = RealmFieldType.BOOLEAN_SET;
        map3.put(cls6, new b(realmFieldType8, realmFieldType23, false));
        map3.put(Boolean.class, new b(realmFieldType8, realmFieldType23, true));
        map3.put(cls7, new b(realmFieldType2, realmFieldType20, false));
        map3.put(Byte.class, new b(realmFieldType2, realmFieldType20, true));
        map3.put(byte[].class, new b(realmFieldType10, RealmFieldType.BINARY_SET, true));
        map3.put(Date.class, new b(realmFieldType11, RealmFieldType.DATE_SET, true));
        map3.put(ObjectId.class, new b(realmFieldType12, RealmFieldType.OBJECT_ID_SET, true));
        map3.put(Decimal128.class, new b(realmFieldType13, RealmFieldType.DECIMAL128_SET, true));
        map3.put(UUID.class, new b(realmFieldType14, RealmFieldType.UUID_SET, true));
        map3.put(N.class, new b(realmFieldType15, RealmFieldType.MIXED_SET, true));
        g = Collections.unmodifiableMap(map3);
        HashMap map4 = new HashMap();
        map4.put(AbstractC1490c0.class, new b(RealmFieldType.OBJECT, null, false));
        map4.put(W.class, new b(RealmFieldType.LIST, null, false));
        map4.put(V.class, new b(RealmFieldType.STRING_TO_LINK_MAP, null, false));
        map4.put(C1520h0.class, new b(RealmFieldType.LINK_SET, null, false));
        h = Collections.unmodifiableMap(map4);
    }

    AbstractC1502e0(AbstractC1477a abstractC1477a, AbstractC1514g0 abstractC1514g0, Table table, io.realm.internal.c cVar) {
        this.a = abstractC1514g0;
        this.b = abstractC1477a;
        this.c = table;
        this.d = cVar;
    }

    static void g(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Field name can not be null or empty");
        }
        if (str.contains(".")) {
            throw new IllegalArgumentException("Field name can not contain '.'");
        }
        if (str.length() > 63) {
            throw new IllegalArgumentException("Field name is currently limited to max 63 characters.");
        }
    }

    public abstract AbstractC1502e0 a(String str, Class<?> cls, EnumC1586p... enumC1586pArr);

    public abstract AbstractC1502e0 b(String str);

    public abstract AbstractC1502e0 c(String str, AbstractC1502e0 abstractC1502e0);

    public abstract AbstractC1502e0 d(String str, Class<?> cls);

    public abstract AbstractC1502e0 e(String str, AbstractC1502e0 abstractC1502e0);

    void f(String str) {
        if (this.c.n(str) != -1) {
            return;
        }
        throw new IllegalArgumentException("Field name doesn't exist on object '" + h() + "': " + str);
    }

    public String h() {
        return this.c.k();
    }

    long i(String str) {
        long jN = this.c.n(str);
        if (jN != -1) {
            return jN;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field name '%s' does not exist on schema for '%s'", str, h()));
    }

    public Set<String> j() {
        LinkedHashSet linkedHashSet = new LinkedHashSet((int) this.c.m());
        for (String str : this.c.p()) {
            linkedHashSet.add(str);
        }
        return linkedHashSet;
    }

    public RealmFieldType k(String str) {
        return this.c.q(i(str));
    }

    public String l() {
        String strC = OsObjectStore.c(this.b.e, h());
        if (strC != null) {
            return strC;
        }
        throw new IllegalStateException(h() + " doesn't have a primary key.");
    }

    Table m() {
        return this.c;
    }

    public boolean n(String str) {
        return this.c.n(str) != -1;
    }

    public boolean o() {
        return OsObjectStore.c(this.b.e, h()) != null;
    }

    public boolean p() {
        return this.c.z();
    }

    public boolean q(String str) {
        return !this.c.y(i(str));
    }

    public abstract AbstractC1502e0 r(String str);

    public abstract AbstractC1502e0 s();

    public abstract AbstractC1502e0 t(String str, String str2);

    public abstract AbstractC1502e0 u(String str, boolean z);

    public abstract AbstractC1502e0 v(String str, boolean z);

    public abstract AbstractC1502e0 w(c cVar);
}
