package io.realm.internal.objectstore;

import io.realm.AbstractC1630y;
import io.realm.EnumC1610u;
import io.realm.W;
import io.realm.Z;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.Table;
import io.realm.internal.UncheckedRow;
import io.realm.internal.g;
import io.realm.internal.m;
import io.realm.internal.o;
import java.io.Closeable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class OsObjectBuilder implements Closeable {
    private final Table a;
    private final long b;
    private final long c;
    private final long d;
    private final g e;
    private final boolean f;
    private static S<? extends Z> g = new C1541k();
    private static S<String> h = new v();
    private static S<Byte> i = new G();
    private static S<Short> j = new M();
    private static S<Integer> k = new N();
    private static S<Long> l = new O();
    private static S<Boolean> m = new P();
    private static S<Float> n = new Q();
    private static S<Double> o = new R();
    private static S<Date> p = new C1531a();
    private static S<byte[]> q = new C1532b();
    private static S<AbstractC1630y> r = new C1533c();
    private static S<Decimal128> s = new C1534d();
    private static S<ObjectId> t = new C1535e();
    private static S<UUID> u = new C1536f();
    private static S<Map.Entry<String, Boolean>> v = new C1537g();
    private static S<Map.Entry<String, String>> w = new C1538h();
    private static S<Map.Entry<String, Integer>> x = new C1539i();
    private static S<Map.Entry<String, Float>> y = new C1540j();
    private static S<Map.Entry<String, Long>> z = new C1542l();
    private static S<Map.Entry<String, Short>> A = new C1543m();
    private static S<Map.Entry<String, Byte>> B = new C1544n();
    private static S<Map.Entry<String, Double>> C = new C1545o();
    private static S<Map.Entry<String, byte[]>> D = new C1546p();
    private static S<Map.Entry<String, Date>> E = new C1547q();
    private static S<Map.Entry<String, Decimal128>> F = new C1548r();
    private static S<Map.Entry<String, ObjectId>> G = new C1549s();
    private static S<Map.Entry<String, UUID>> H = new t();
    private static S<Map.Entry<String, io.realm.N>> I = new u();
    private static S<io.realm.N> J = new w();
    private static S<String> V = new x();
    private static S<Boolean> W = new y();
    private static S<Integer> X = new z();
    private static S<Long> Y = new A();
    private static S<Short> Z = new B();
    private static S<Byte> i0 = new C();
    private static S<Float> j0 = new D();
    private static S<Double> k0 = new E();
    private static S<byte[]> l0 = new F();
    private static S<Date> m0 = new H();
    private static S<Decimal128> n0 = new I();
    private static S<ObjectId> o0 = new J();
    private static S<UUID> p0 = new K();
    private static S<io.realm.N> q0 = new L();

    class A implements S<Long> {
        A() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Long l) {
            OsObjectBuilder.nativeAddIntegerSetItem(j, l.longValue());
        }
    }

    class B implements S<Short> {
        B() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Short sh) {
            OsObjectBuilder.nativeAddIntegerSetItem(j, sh.shortValue());
        }
    }

    class C implements S<Byte> {
        C() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Byte b) {
            OsObjectBuilder.nativeAddIntegerSetItem(j, b.byteValue());
        }
    }

    class D implements S<Float> {
        D() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Float f) {
            OsObjectBuilder.nativeAddFloatSetItem(j, f.floatValue());
        }
    }

    class E implements S<Double> {
        E() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Double d) {
            OsObjectBuilder.nativeAddDoubleSetItem(j, d.doubleValue());
        }
    }

    class F implements S<byte[]> {
        F() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, byte[] bArr) {
            OsObjectBuilder.nativeAddByteArraySetItem(j, bArr);
        }
    }

    class G implements S<Byte> {
        G() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Byte b) {
            OsObjectBuilder.nativeAddIntegerListItem(j, b.longValue());
        }
    }

    class H implements S<Date> {
        H() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Date date) {
            OsObjectBuilder.nativeAddDateSetItem(j, date.getTime());
        }
    }

    class I implements S<Decimal128> {
        I() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Decimal128 decimal128) {
            OsObjectBuilder.nativeAddDecimal128SetItem(j, decimal128.k(), decimal128.j());
        }
    }

    class J implements S<ObjectId> {
        J() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, ObjectId objectId) {
            OsObjectBuilder.nativeAddObjectIdSetItem(j, objectId.toString());
        }
    }

    class K implements S<UUID> {
        K() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, UUID uuid) {
            OsObjectBuilder.nativeAddUUIDSetItem(j, uuid.toString());
        }
    }

    class L implements S<io.realm.N> {
        private final m a = new io.realm.P();

        L() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, io.realm.N n) {
            this.a.b(j, n);
        }
    }

    class M implements S<Short> {
        M() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Short sh) {
            OsObjectBuilder.nativeAddIntegerListItem(j, sh.shortValue());
        }
    }

    class N implements S<Integer> {
        N() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Integer num) {
            OsObjectBuilder.nativeAddIntegerListItem(j, num.intValue());
        }
    }

    class O implements S<Long> {
        O() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Long l) {
            OsObjectBuilder.nativeAddIntegerListItem(j, l.longValue());
        }
    }

    class P implements S<Boolean> {
        P() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Boolean bool) {
            OsObjectBuilder.nativeAddBooleanListItem(j, bool.booleanValue());
        }
    }

    class Q implements S<Float> {
        Q() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Float f) {
            OsObjectBuilder.nativeAddFloatListItem(j, f.floatValue());
        }
    }

    class R implements S<Double> {
        R() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Double d) {
            OsObjectBuilder.nativeAddDoubleListItem(j, d.doubleValue());
        }
    }

    private interface S<T> {
        void a(long j, T t);
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$a, reason: case insensitive filesystem */
    class C1531a implements S<Date> {
        C1531a() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Date date) {
            OsObjectBuilder.nativeAddDateListItem(j, date.getTime());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$b, reason: case insensitive filesystem */
    class C1532b implements S<byte[]> {
        C1532b() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, byte[] bArr) {
            OsObjectBuilder.nativeAddByteArrayListItem(j, bArr);
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$c, reason: case insensitive filesystem */
    class C1533c implements S<AbstractC1630y> {
        C1533c() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, AbstractC1630y abstractC1630y) {
            Long lB = abstractC1630y.b();
            if (lB == null) {
                OsObjectBuilder.nativeAddNullListItem(j);
            } else {
                OsObjectBuilder.nativeAddIntegerListItem(j, lB.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$d, reason: case insensitive filesystem */
    class C1534d implements S<Decimal128> {
        C1534d() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Decimal128 decimal128) {
            OsObjectBuilder.nativeAddDecimal128ListItem(j, decimal128.k(), decimal128.j());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$e, reason: case insensitive filesystem */
    class C1535e implements S<ObjectId> {
        C1535e() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, ObjectId objectId) {
            OsObjectBuilder.nativeAddObjectIdListItem(j, objectId.toString());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$f, reason: case insensitive filesystem */
    class C1536f implements S<UUID> {
        C1536f() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, UUID uuid) {
            OsObjectBuilder.nativeAddUUIDListItem(j, uuid.toString());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$g, reason: case insensitive filesystem */
    class C1537g implements S<Map.Entry<String, Boolean>> {
        C1537g() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Boolean> entry) {
            OsObjectBuilder.nativeAddBooleanDictionaryEntry(j, entry.getKey(), entry.getValue().booleanValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$h, reason: case insensitive filesystem */
    class C1538h implements S<Map.Entry<String, String>> {
        C1538h() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, String> entry) {
            OsObjectBuilder.nativeAddStringDictionaryEntry(j, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$i, reason: case insensitive filesystem */
    class C1539i implements S<Map.Entry<String, Integer>> {
        C1539i() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Integer> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j, entry.getKey(), entry.getValue().intValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$j, reason: case insensitive filesystem */
    class C1540j implements S<Map.Entry<String, Float>> {
        C1540j() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Float> entry) {
            OsObjectBuilder.nativeAddFloatDictionaryEntry(j, entry.getKey(), entry.getValue().floatValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$k, reason: case insensitive filesystem */
    class C1541k implements S<Z> {
        C1541k() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Z z) {
            OsObjectBuilder.nativeAddIntegerListItem(j, ((UncheckedRow) ((o) z).wd().f()).getNativePtr());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$l, reason: case insensitive filesystem */
    class C1542l implements S<Map.Entry<String, Long>> {
        C1542l() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Long> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j, entry.getKey(), entry.getValue().longValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$m, reason: case insensitive filesystem */
    class C1543m implements S<Map.Entry<String, Short>> {
        C1543m() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Short> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j, entry.getKey(), entry.getValue().shortValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$n, reason: case insensitive filesystem */
    class C1544n implements S<Map.Entry<String, Byte>> {
        C1544n() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Byte> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j, entry.getKey(), entry.getValue().byteValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$o, reason: case insensitive filesystem */
    class C1545o implements S<Map.Entry<String, Double>> {
        C1545o() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Double> entry) {
            OsObjectBuilder.nativeAddDoubleDictionaryEntry(j, entry.getKey(), entry.getValue().doubleValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$p, reason: case insensitive filesystem */
    class C1546p implements S<Map.Entry<String, byte[]>> {
        C1546p() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, byte[]> entry) {
            OsObjectBuilder.nativeAddBinaryDictionaryEntry(j, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$q, reason: case insensitive filesystem */
    class C1547q implements S<Map.Entry<String, Date>> {
        C1547q() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Date> entry) {
            OsObjectBuilder.nativeAddDateDictionaryEntry(j, entry.getKey(), entry.getValue().getTime());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$r, reason: case insensitive filesystem */
    class C1548r implements S<Map.Entry<String, Decimal128>> {
        C1548r() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, Decimal128> entry) {
            OsObjectBuilder.nativeAddDecimal128DictionaryEntry(j, entry.getKey(), entry.getValue().j(), entry.getValue().k());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$s, reason: case insensitive filesystem */
    class C1549s implements S<Map.Entry<String, ObjectId>> {
        C1549s() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, ObjectId> entry) {
            OsObjectBuilder.nativeAddObjectIdDictionaryEntry(j, entry.getKey(), entry.getValue().toString());
        }
    }

    class t implements S<Map.Entry<String, UUID>> {
        t() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, UUID> entry) {
            OsObjectBuilder.nativeAddUUIDDictionaryEntry(j, entry.getKey(), entry.getValue().toString());
        }
    }

    class u implements S<Map.Entry<String, io.realm.N>> {
        private final m a = new io.realm.P();

        u() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Map.Entry<String, io.realm.N> entry) {
            this.a.a(j, entry);
        }
    }

    class v implements S<String> {
        v() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, String str) {
            OsObjectBuilder.nativeAddStringListItem(j, str);
        }
    }

    class w implements S<io.realm.N> {
        private final m a = new io.realm.P();

        w() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, io.realm.N n) {
            this.a.b(j, n);
        }
    }

    class x implements S<String> {
        x() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, String str) {
            OsObjectBuilder.nativeAddStringSetItem(j, str);
        }
    }

    class y implements S<Boolean> {
        y() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Boolean bool) {
            OsObjectBuilder.nativeAddBooleanSetItem(j, bool.booleanValue());
        }
    }

    class z implements S<Integer> {
        z() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j, Integer num) {
            OsObjectBuilder.nativeAddIntegerSetItem(j, num.intValue());
        }
    }

    public OsObjectBuilder(Table table, Set<EnumC1610u> set) {
        OsSharedRealm osSharedRealmT = table.t();
        this.b = osSharedRealmT.getNativePtr();
        this.a = table;
        table.p();
        this.d = table.getNativePtr();
        this.c = nativeCreateBuilder();
        this.e = osSharedRealmT.context;
        this.f = set.contains(EnumC1610u.CHECK_SAME_VALUES_BEFORE_SET);
    }

    private void g1(long j2) {
        nativeStopList(this.c, j2, nativeStartList(0L));
    }

    private <T> void j1(long j2, long j3, List<T> list, S<T> s2) {
        if (list == null) {
            g1(j3);
            return;
        }
        long jNativeStartList = nativeStartList(list.size());
        boolean z2 = j3 == 0 || this.a.y(j3);
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t2 = list.get(i2);
            if (t2 != null) {
                s2.a(jNativeStartList, t2);
            } else {
                if (!z2) {
                    throw new IllegalArgumentException("This 'RealmList' is not nullable. A non-null value is expected.");
                }
                nativeAddNullListItem(jNativeStartList);
            }
        }
        nativeStopList(j2, j3, jNativeStartList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBinaryDictionaryEntry(long j2, String str, byte[] bArr);

    private static native void nativeAddBoolean(long j2, long j3, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBooleanDictionaryEntry(long j2, String str, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBooleanListItem(long j2, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBooleanSetItem(long j2, boolean z2);

    private static native void nativeAddByteArray(long j2, long j3, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddByteArrayListItem(long j2, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddByteArraySetItem(long j2, byte[] bArr);

    private static native void nativeAddDate(long j2, long j3, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDateDictionaryEntry(long j2, String str, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDateListItem(long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDateSetItem(long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDecimal128DictionaryEntry(long j2, String str, long j3, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDecimal128ListItem(long j2, long j3, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDecimal128SetItem(long j2, long j3, long j4);

    private static native void nativeAddDouble(long j2, long j3, double d);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDoubleDictionaryEntry(long j2, String str, double d);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDoubleListItem(long j2, double d);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDoubleSetItem(long j2, double d);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddFloatDictionaryEntry(long j2, String str, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddFloatListItem(long j2, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddFloatSetItem(long j2, float f);

    private static native void nativeAddInteger(long j2, long j3, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddIntegerDictionaryEntry(long j2, String str, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddIntegerListItem(long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddIntegerSetItem(long j2, long j3);

    private static native void nativeAddNull(long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddNullListItem(long j2);

    private static native void nativeAddObject(long j2, long j3, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddObjectIdDictionaryEntry(long j2, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddObjectIdListItem(long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddObjectIdSetItem(long j2, String str);

    private static native void nativeAddObjectList(long j2, long j3, long[] jArr);

    public static native void nativeAddRealmAnyDictionaryEntry(long j2, String str, long j3);

    public static native void nativeAddRealmAnyListItem(long j2, long j3);

    private static native void nativeAddString(long j2, long j3, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddStringDictionaryEntry(long j2, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddStringListItem(long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddStringSetItem(long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddUUIDDictionaryEntry(long j2, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddUUIDListItem(long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddUUIDSetItem(long j2, String str);

    private static native long nativeCreateBuilder();

    private static native long nativeCreateOrUpdateTopLevelObject(long j2, long j3, long j4, boolean z2, boolean z3);

    private static native void nativeDestroyBuilder(long j2);

    private static native long nativeStartList(long j2);

    private static native void nativeStopList(long j2, long j3, long j4);

    public void b1(long j2, Boolean bool) {
        if (bool == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddBoolean(this.c, j2, bool.booleanValue());
        }
    }

    public void c1(long j2, byte[] bArr) {
        if (bArr == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddByteArray(this.c, j2, bArr);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        nativeDestroyBuilder(this.c);
    }

    public void d1(long j2, Date date) {
        if (date == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddDate(this.c, j2, date.getTime());
        }
    }

    public void e1(long j2, W<Date> w2) {
        j1(this.c, j2, w2, p);
    }

    public void f1(long j2, Double d) {
        if (d == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddDouble(this.c, j2, d.doubleValue());
        }
    }

    public void h1(long j2, Integer num) {
        if (num == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddInteger(this.c, j2, num.intValue());
        }
    }

    public void i1(long j2, Long l2) {
        if (l2 == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddInteger(this.c, j2, l2.longValue());
        }
    }

    public void k1(long j2) {
        nativeAddNull(this.c, j2);
    }

    public void l1(long j2, Z z2) {
        if (z2 == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddObject(this.c, j2, ((UncheckedRow) ((o) z2).wd().f()).getNativePtr());
        }
    }

    public <T extends Z> void m1(long j2, W<T> w2) {
        if (w2 == null) {
            nativeAddObjectList(this.c, j2, new long[0]);
            return;
        }
        long[] jArr = new long[w2.size()];
        for (int i2 = 0; i2 < w2.size(); i2++) {
            o oVar = (o) w2.get(i2);
            if (oVar == null) {
                throw new IllegalArgumentException("Null values are not allowed in RealmLists containing Realm models");
            }
            jArr[i2] = ((UncheckedRow) oVar.wd().f()).getNativePtr();
        }
        nativeAddObjectList(this.c, j2, jArr);
    }

    public void n1(long j2, String str) {
        if (str == null) {
            nativeAddNull(this.c, j2);
        } else {
            nativeAddString(this.c, j2, str);
        }
    }

    public UncheckedRow o1() {
        try {
            return new UncheckedRow(this.e, this.a, nativeCreateOrUpdateTopLevelObject(this.b, this.d, this.c, false, false));
        } finally {
            close();
        }
    }

    public void p1() {
        try {
            nativeCreateOrUpdateTopLevelObject(this.b, this.d, this.c, true, this.f);
        } finally {
            close();
        }
    }
}
