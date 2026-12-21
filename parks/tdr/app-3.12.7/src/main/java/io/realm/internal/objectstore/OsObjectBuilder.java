package io.realm.internal.objectstore;

import io.realm.AbstractC3611y;
import io.realm.EnumC3590u;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsObjectBuilder implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Table f34900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f34903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f34904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f34905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static S<? extends Z> f34871g = new C3516k();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static S<String> f34872h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static S<Byte> f34873i = new G();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static S<Short> f34875j = new M();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static S<Integer> f34877k = new N();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static S<Long> f34879l = new O();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static S<Boolean> f34881m = new P();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static S<Float> f34883n = new Q();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static S<Double> f34885o = new R();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static S<Date> f34887p = new C3506a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static S<byte[]> f34889q = new C3507b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static S<AbstractC3611y> f34891r = new C3508c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static S<Decimal128> f34892s = new C3509d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static S<ObjectId> f34893t = new C3510e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static S<UUID> f34894u = new C3511f();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static S<Map.Entry<String, Boolean>> f34895v = new C3512g();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static S<Map.Entry<String, String>> f34896w = new C3513h();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static S<Map.Entry<String, Integer>> f34897x = new C3514i();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static S<Map.Entry<String, Float>> f34898y = new C3515j();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static S<Map.Entry<String, Long>> f34899z = new C3517l();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static S<Map.Entry<String, Short>> f34856A = new C3518m();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static S<Map.Entry<String, Byte>> f34857B = new C3519n();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static S<Map.Entry<String, Double>> f34858C = new C3520o();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static S<Map.Entry<String, byte[]>> f34859D = new C3521p();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static S<Map.Entry<String, Date>> f34860E = new C3522q();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static S<Map.Entry<String, Decimal128>> f34861F = new C3523r();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static S<Map.Entry<String, ObjectId>> f34862G = new C3524s();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static S<Map.Entry<String, UUID>> f34863H = new t();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static S<Map.Entry<String, io.realm.N>> f34864I = new u();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static S<io.realm.N> f34865J = new w();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static S<String> f34866V = new x();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static S<Boolean> f34867W = new y();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static S<Integer> f34868X = new z();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static S<Long> f34869Y = new A();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static S<Short> f34870Z = new B();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static S<Byte> f34874i0 = new C();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static S<Float> f34876j0 = new D();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static S<Double> f34878k0 = new E();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static S<byte[]> f34880l0 = new F();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static S<Date> f34882m0 = new H();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static S<Decimal128> f34884n0 = new I();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static S<ObjectId> f34886o0 = new J();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static S<UUID> f34888p0 = new K();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static S<io.realm.N> f34890q0 = new L();

    class A implements S<Long> {
        A() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Long l10) {
            OsObjectBuilder.nativeAddIntegerSetItem(j10, l10.longValue());
        }
    }

    class B implements S<Short> {
        B() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Short sh) {
            OsObjectBuilder.nativeAddIntegerSetItem(j10, sh.shortValue());
        }
    }

    class C implements S<Byte> {
        C() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Byte b10) {
            OsObjectBuilder.nativeAddIntegerSetItem(j10, b10.byteValue());
        }
    }

    class D implements S<Float> {
        D() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Float f10) {
            OsObjectBuilder.nativeAddFloatSetItem(j10, f10.floatValue());
        }
    }

    class E implements S<Double> {
        E() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Double d10) {
            OsObjectBuilder.nativeAddDoubleSetItem(j10, d10.doubleValue());
        }
    }

    class F implements S<byte[]> {
        F() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, byte[] bArr) {
            OsObjectBuilder.nativeAddByteArraySetItem(j10, bArr);
        }
    }

    class G implements S<Byte> {
        G() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Byte b10) {
            OsObjectBuilder.nativeAddIntegerListItem(j10, b10.longValue());
        }
    }

    class H implements S<Date> {
        H() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Date date) {
            OsObjectBuilder.nativeAddDateSetItem(j10, date.getTime());
        }
    }

    class I implements S<Decimal128> {
        I() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Decimal128 decimal128) {
            OsObjectBuilder.nativeAddDecimal128SetItem(j10, decimal128.k(), decimal128.j());
        }
    }

    class J implements S<ObjectId> {
        J() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, ObjectId objectId) {
            OsObjectBuilder.nativeAddObjectIdSetItem(j10, objectId.toString());
        }
    }

    class K implements S<UUID> {
        K() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, UUID uuid) {
            OsObjectBuilder.nativeAddUUIDSetItem(j10, uuid.toString());
        }
    }

    class L implements S<io.realm.N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f34906a = new io.realm.P();

        L() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, io.realm.N n10) {
            this.f34906a.b(j10, n10);
        }
    }

    class M implements S<Short> {
        M() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Short sh) {
            OsObjectBuilder.nativeAddIntegerListItem(j10, sh.shortValue());
        }
    }

    class N implements S<Integer> {
        N() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Integer num) {
            OsObjectBuilder.nativeAddIntegerListItem(j10, num.intValue());
        }
    }

    class O implements S<Long> {
        O() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Long l10) {
            OsObjectBuilder.nativeAddIntegerListItem(j10, l10.longValue());
        }
    }

    class P implements S<Boolean> {
        P() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Boolean bool) {
            OsObjectBuilder.nativeAddBooleanListItem(j10, bool.booleanValue());
        }
    }

    class Q implements S<Float> {
        Q() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Float f10) {
            OsObjectBuilder.nativeAddFloatListItem(j10, f10.floatValue());
        }
    }

    class R implements S<Double> {
        R() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Double d10) {
            OsObjectBuilder.nativeAddDoubleListItem(j10, d10.doubleValue());
        }
    }

    private interface S<T> {
        void a(long j10, T t10);
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$a, reason: case insensitive filesystem */
    class C3506a implements S<Date> {
        C3506a() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Date date) {
            OsObjectBuilder.nativeAddDateListItem(j10, date.getTime());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$b, reason: case insensitive filesystem */
    class C3507b implements S<byte[]> {
        C3507b() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, byte[] bArr) {
            OsObjectBuilder.nativeAddByteArrayListItem(j10, bArr);
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$c, reason: case insensitive filesystem */
    class C3508c implements S<AbstractC3611y> {
        C3508c() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, AbstractC3611y abstractC3611y) {
            Long lB = abstractC3611y.b();
            if (lB == null) {
                OsObjectBuilder.nativeAddNullListItem(j10);
            } else {
                OsObjectBuilder.nativeAddIntegerListItem(j10, lB.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$d, reason: case insensitive filesystem */
    class C3509d implements S<Decimal128> {
        C3509d() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Decimal128 decimal128) {
            OsObjectBuilder.nativeAddDecimal128ListItem(j10, decimal128.k(), decimal128.j());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$e, reason: case insensitive filesystem */
    class C3510e implements S<ObjectId> {
        C3510e() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, ObjectId objectId) {
            OsObjectBuilder.nativeAddObjectIdListItem(j10, objectId.toString());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$f, reason: case insensitive filesystem */
    class C3511f implements S<UUID> {
        C3511f() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, UUID uuid) {
            OsObjectBuilder.nativeAddUUIDListItem(j10, uuid.toString());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$g, reason: case insensitive filesystem */
    class C3512g implements S<Map.Entry<String, Boolean>> {
        C3512g() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Boolean> entry) {
            OsObjectBuilder.nativeAddBooleanDictionaryEntry(j10, entry.getKey(), entry.getValue().booleanValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$h, reason: case insensitive filesystem */
    class C3513h implements S<Map.Entry<String, String>> {
        C3513h() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, String> entry) {
            OsObjectBuilder.nativeAddStringDictionaryEntry(j10, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$i, reason: case insensitive filesystem */
    class C3514i implements S<Map.Entry<String, Integer>> {
        C3514i() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Integer> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j10, entry.getKey(), entry.getValue().intValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$j, reason: case insensitive filesystem */
    class C3515j implements S<Map.Entry<String, Float>> {
        C3515j() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Float> entry) {
            OsObjectBuilder.nativeAddFloatDictionaryEntry(j10, entry.getKey(), entry.getValue().floatValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$k, reason: case insensitive filesystem */
    class C3516k implements S<Z> {
        C3516k() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Z z10) {
            OsObjectBuilder.nativeAddIntegerListItem(j10, ((UncheckedRow) ((o) z10).Kd().f()).getNativePtr());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$l, reason: case insensitive filesystem */
    class C3517l implements S<Map.Entry<String, Long>> {
        C3517l() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Long> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j10, entry.getKey(), entry.getValue().longValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$m, reason: case insensitive filesystem */
    class C3518m implements S<Map.Entry<String, Short>> {
        C3518m() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Short> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j10, entry.getKey(), entry.getValue().shortValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$n, reason: case insensitive filesystem */
    class C3519n implements S<Map.Entry<String, Byte>> {
        C3519n() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Byte> entry) {
            OsObjectBuilder.nativeAddIntegerDictionaryEntry(j10, entry.getKey(), entry.getValue().byteValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$o, reason: case insensitive filesystem */
    class C3520o implements S<Map.Entry<String, Double>> {
        C3520o() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Double> entry) {
            OsObjectBuilder.nativeAddDoubleDictionaryEntry(j10, entry.getKey(), entry.getValue().doubleValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$p, reason: case insensitive filesystem */
    class C3521p implements S<Map.Entry<String, byte[]>> {
        C3521p() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, byte[]> entry) {
            OsObjectBuilder.nativeAddBinaryDictionaryEntry(j10, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$q, reason: case insensitive filesystem */
    class C3522q implements S<Map.Entry<String, Date>> {
        C3522q() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Date> entry) {
            OsObjectBuilder.nativeAddDateDictionaryEntry(j10, entry.getKey(), entry.getValue().getTime());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$r, reason: case insensitive filesystem */
    class C3523r implements S<Map.Entry<String, Decimal128>> {
        C3523r() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, Decimal128> entry) {
            OsObjectBuilder.nativeAddDecimal128DictionaryEntry(j10, entry.getKey(), entry.getValue().j(), entry.getValue().k());
        }
    }

    /* JADX INFO: renamed from: io.realm.internal.objectstore.OsObjectBuilder$s, reason: case insensitive filesystem */
    class C3524s implements S<Map.Entry<String, ObjectId>> {
        C3524s() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, ObjectId> entry) {
            OsObjectBuilder.nativeAddObjectIdDictionaryEntry(j10, entry.getKey(), entry.getValue().toString());
        }
    }

    class t implements S<Map.Entry<String, UUID>> {
        t() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, UUID> entry) {
            OsObjectBuilder.nativeAddUUIDDictionaryEntry(j10, entry.getKey(), entry.getValue().toString());
        }
    }

    class u implements S<Map.Entry<String, io.realm.N>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f34907a = new io.realm.P();

        u() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Map.Entry<String, io.realm.N> entry) {
            this.f34907a.a(j10, entry);
        }
    }

    class v implements S<String> {
        v() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, String str) {
            OsObjectBuilder.nativeAddStringListItem(j10, str);
        }
    }

    class w implements S<io.realm.N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f34908a = new io.realm.P();

        w() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, io.realm.N n10) {
            this.f34908a.b(j10, n10);
        }
    }

    class x implements S<String> {
        x() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, String str) {
            OsObjectBuilder.nativeAddStringSetItem(j10, str);
        }
    }

    class y implements S<Boolean> {
        y() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Boolean bool) {
            OsObjectBuilder.nativeAddBooleanSetItem(j10, bool.booleanValue());
        }
    }

    class z implements S<Integer> {
        z() {
        }

        @Override // io.realm.internal.objectstore.OsObjectBuilder.S
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long j10, Integer num) {
            OsObjectBuilder.nativeAddIntegerSetItem(j10, num.intValue());
        }
    }

    public OsObjectBuilder(Table table, Set<EnumC3590u> set) {
        OsSharedRealm osSharedRealmT = table.t();
        this.f34901b = osSharedRealmT.getNativePtr();
        this.f34900a = table;
        table.p();
        this.f34903d = table.getNativePtr();
        this.f34902c = nativeCreateBuilder();
        this.f34904e = osSharedRealmT.context;
        this.f34905f = set.contains(EnumC3590u.CHECK_SAME_VALUES_BEFORE_SET);
    }

    private void g1(long j10) {
        nativeStopList(this.f34902c, j10, nativeStartList(0L));
    }

    private <T> void j1(long j10, long j11, List<T> list, S<T> s10) {
        if (list == null) {
            g1(j11);
            return;
        }
        long jNativeStartList = nativeStartList(list.size());
        boolean z10 = j11 == 0 || this.f34900a.y(j11);
        for (int i10 = 0; i10 < list.size(); i10++) {
            T t10 = list.get(i10);
            if (t10 != null) {
                s10.a(jNativeStartList, t10);
            } else {
                if (!z10) {
                    throw new IllegalArgumentException("This 'RealmList' is not nullable. A non-null value is expected.");
                }
                nativeAddNullListItem(jNativeStartList);
            }
        }
        nativeStopList(j10, j11, jNativeStartList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBinaryDictionaryEntry(long j10, String str, byte[] bArr);

    private static native void nativeAddBoolean(long j10, long j11, boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBooleanDictionaryEntry(long j10, String str, boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBooleanListItem(long j10, boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddBooleanSetItem(long j10, boolean z10);

    private static native void nativeAddByteArray(long j10, long j11, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddByteArrayListItem(long j10, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddByteArraySetItem(long j10, byte[] bArr);

    private static native void nativeAddDate(long j10, long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDateDictionaryEntry(long j10, String str, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDateListItem(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDateSetItem(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDecimal128DictionaryEntry(long j10, String str, long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDecimal128ListItem(long j10, long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDecimal128SetItem(long j10, long j11, long j12);

    private static native void nativeAddDouble(long j10, long j11, double d10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDoubleDictionaryEntry(long j10, String str, double d10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDoubleListItem(long j10, double d10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddDoubleSetItem(long j10, double d10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddFloatDictionaryEntry(long j10, String str, float f10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddFloatListItem(long j10, float f10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddFloatSetItem(long j10, float f10);

    private static native void nativeAddInteger(long j10, long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddIntegerDictionaryEntry(long j10, String str, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddIntegerListItem(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddIntegerSetItem(long j10, long j11);

    private static native void nativeAddNull(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddNullListItem(long j10);

    private static native void nativeAddObject(long j10, long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddObjectIdDictionaryEntry(long j10, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddObjectIdListItem(long j10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddObjectIdSetItem(long j10, String str);

    private static native void nativeAddObjectList(long j10, long j11, long[] jArr);

    public static native void nativeAddRealmAnyDictionaryEntry(long j10, String str, long j11);

    public static native void nativeAddRealmAnyListItem(long j10, long j11);

    private static native void nativeAddString(long j10, long j11, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddStringDictionaryEntry(long j10, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddStringListItem(long j10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddStringSetItem(long j10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddUUIDDictionaryEntry(long j10, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddUUIDListItem(long j10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAddUUIDSetItem(long j10, String str);

    private static native long nativeCreateBuilder();

    private static native long nativeCreateOrUpdateTopLevelObject(long j10, long j11, long j12, boolean z10, boolean z11);

    private static native void nativeDestroyBuilder(long j10);

    private static native long nativeStartList(long j10);

    private static native void nativeStopList(long j10, long j11, long j12);

    public void b1(long j10, Boolean bool) {
        if (bool == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddBoolean(this.f34902c, j10, bool.booleanValue());
        }
    }

    public void c1(long j10, byte[] bArr) {
        if (bArr == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddByteArray(this.f34902c, j10, bArr);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        nativeDestroyBuilder(this.f34902c);
    }

    public void d1(long j10, Date date) {
        if (date == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddDate(this.f34902c, j10, date.getTime());
        }
    }

    public void e1(long j10, W<Date> w10) {
        j1(this.f34902c, j10, w10, f34887p);
    }

    public void f1(long j10, Double d10) {
        if (d10 == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddDouble(this.f34902c, j10, d10.doubleValue());
        }
    }

    public void h1(long j10, Integer num) {
        if (num == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddInteger(this.f34902c, j10, num.intValue());
        }
    }

    public void i1(long j10, Long l10) {
        if (l10 == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddInteger(this.f34902c, j10, l10.longValue());
        }
    }

    public void k1(long j10) {
        nativeAddNull(this.f34902c, j10);
    }

    public void l1(long j10, Z z10) {
        if (z10 == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddObject(this.f34902c, j10, ((UncheckedRow) ((o) z10).Kd().f()).getNativePtr());
        }
    }

    public <T extends Z> void m1(long j10, W<T> w10) {
        if (w10 == null) {
            nativeAddObjectList(this.f34902c, j10, new long[0]);
            return;
        }
        long[] jArr = new long[w10.size()];
        for (int i10 = 0; i10 < w10.size(); i10++) {
            o oVar = (o) w10.get(i10);
            if (oVar == null) {
                throw new IllegalArgumentException("Null values are not allowed in RealmLists containing Realm models");
            }
            jArr[i10] = ((UncheckedRow) oVar.Kd().f()).getNativePtr();
        }
        nativeAddObjectList(this.f34902c, j10, jArr);
    }

    public void n1(long j10, String str) {
        if (str == null) {
            nativeAddNull(this.f34902c, j10);
        } else {
            nativeAddString(this.f34902c, j10, str);
        }
    }

    public UncheckedRow o1() {
        try {
            return new UncheckedRow(this.f34904e, this.f34900a, nativeCreateOrUpdateTopLevelObject(this.f34901b, this.f34903d, this.f34902c, false, false));
        } finally {
            close();
        }
    }

    public void p1() {
        try {
            nativeCreateOrUpdateTopLevelObject(this.f34901b, this.f34903d, this.f34902c, true, this.f34905f);
        } finally {
            close();
        }
    }
}
