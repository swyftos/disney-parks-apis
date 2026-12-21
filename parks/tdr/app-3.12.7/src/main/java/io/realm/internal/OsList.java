package io.realm.internal;

import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsList implements h, ObservableCollection, k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f34718e = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f34720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Table f34721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j<ObservableCollection.b> f34722d = new j<>();

    public OsList(UncheckedRow uncheckedRow, long j10) {
        OsSharedRealm osSharedRealmT = uncheckedRow.b().t();
        long[] jArrNativeCreate = nativeCreate(osSharedRealmT.getNativePtr(), uncheckedRow.getNativePtr(), j10);
        this.f34719a = jArrNativeCreate[0];
        g gVar = osSharedRealmT.context;
        this.f34720b = gVar;
        gVar.a(this);
        if (jArrNativeCreate[1] != 0) {
            this.f34721c = new Table(osSharedRealmT, jArrNativeCreate[1]);
        } else {
            this.f34721c = null;
        }
    }

    private static native void nativeAddBinary(long j10, byte[] bArr);

    private static native void nativeAddBoolean(long j10, boolean z10);

    private static native void nativeAddDate(long j10, long j11);

    private static native void nativeAddDecimal128(long j10, long j11, long j12);

    private static native void nativeAddDouble(long j10, double d10);

    private static native void nativeAddFloat(long j10, float f10);

    private static native void nativeAddLong(long j10, long j11);

    private static native void nativeAddNull(long j10);

    private static native void nativeAddObjectId(long j10, String str);

    private static native void nativeAddRealmAny(long j10, long j11);

    private static native void nativeAddRow(long j10, long j11);

    private static native void nativeAddString(long j10, String str);

    private static native void nativeAddUUID(long j10, String str);

    private static native long[] nativeCreate(long j10, long j11, long j12);

    private static native long nativeCreateAndAddEmbeddedObject(long j10, long j11);

    private static native long nativeCreateAndSetEmbeddedObject(long j10, long j11);

    private static native void nativeDeleteAll(long j10);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeGetQuery(long j10);

    private static native long nativeGetRow(long j10, long j11);

    private static native Object nativeGetValue(long j10, long j11);

    private static native void nativeInsertBinary(long j10, long j11, byte[] bArr);

    private static native void nativeInsertBoolean(long j10, long j11, boolean z10);

    private static native void nativeInsertDate(long j10, long j11, long j12);

    private static native void nativeInsertDecimal128(long j10, long j11, long j12, long j13);

    private static native void nativeInsertDouble(long j10, long j11, double d10);

    private static native void nativeInsertFloat(long j10, long j11, float f10);

    private static native void nativeInsertLong(long j10, long j11, long j12);

    private static native void nativeInsertNull(long j10, long j11);

    private static native void nativeInsertObjectId(long j10, long j11, String str);

    private static native void nativeInsertRealmAny(long j10, long j11, long j12);

    private static native void nativeInsertRow(long j10, long j11, long j12);

    private static native void nativeInsertString(long j10, long j11, String str);

    private static native void nativeInsertUUID(long j10, long j11, String str);

    private static native boolean nativeIsValid(long j10);

    private static native void nativeRemove(long j10, long j11);

    private static native void nativeRemoveAll(long j10);

    private static native void nativeSetBinary(long j10, long j11, byte[] bArr);

    private static native void nativeSetBoolean(long j10, long j11, boolean z10);

    private static native void nativeSetDate(long j10, long j11, long j12);

    private static native void nativeSetDecimal128(long j10, long j11, long j12, long j13);

    private static native void nativeSetDouble(long j10, long j11, double d10);

    private static native void nativeSetFloat(long j10, long j11, float f10);

    private static native void nativeSetLong(long j10, long j11, long j12);

    private static native void nativeSetNull(long j10, long j11);

    private static native void nativeSetObjectId(long j10, long j11, String str);

    private static native void nativeSetRealmAny(long j10, long j11, long j12);

    private static native void nativeSetRow(long j10, long j11, long j12);

    private static native void nativeSetString(long j10, long j11, String str);

    private static native void nativeSetUUID(long j10, long j11, String str);

    private static native long nativeSize(long j10);

    public void A(long j10, long j11) {
        nativeInsertLong(this.f34719a, j10, j11);
    }

    public void B(long j10) {
        nativeInsertNull(this.f34719a, j10);
    }

    public void C(long j10, ObjectId objectId) {
        if (objectId == null) {
            nativeInsertNull(this.f34719a, j10);
        } else {
            nativeInsertObjectId(this.f34719a, j10, objectId.toString());
        }
    }

    public void D(long j10, long j11) {
        nativeInsertRealmAny(this.f34719a, j10, j11);
    }

    public void E(long j10, long j11) {
        nativeInsertRow(this.f34719a, j10, j11);
    }

    public void F(long j10, String str) {
        nativeInsertString(this.f34719a, j10, str);
    }

    public void G(long j10, UUID uuid) {
        if (uuid == null) {
            nativeInsertNull(this.f34719a, j10);
        } else {
            nativeInsertUUID(this.f34719a, j10, uuid.toString());
        }
    }

    public boolean H() {
        return nativeSize(this.f34719a) <= 0;
    }

    public boolean I() {
        return nativeIsValid(this.f34719a);
    }

    public void J(long j10) {
        nativeRemove(this.f34719a, j10);
    }

    public void K() {
        nativeRemoveAll(this.f34719a);
    }

    public void L(long j10, byte[] bArr) {
        nativeSetBinary(this.f34719a, j10, bArr);
    }

    public void M(long j10, boolean z10) {
        nativeSetBoolean(this.f34719a, j10, z10);
    }

    public void N(long j10, Date date) {
        if (date == null) {
            nativeSetNull(this.f34719a, j10);
        } else {
            nativeSetDate(this.f34719a, j10, date.getTime());
        }
    }

    public void O(long j10, Decimal128 decimal128) {
        if (decimal128 == null) {
            nativeSetNull(this.f34719a, j10);
        } else {
            nativeSetDecimal128(this.f34719a, j10, decimal128.k(), decimal128.j());
        }
    }

    public void P(long j10, double d10) {
        nativeSetDouble(this.f34719a, j10, d10);
    }

    public void Q(long j10, float f10) {
        nativeSetFloat(this.f34719a, j10, f10);
    }

    public void R(long j10, long j11) {
        nativeSetLong(this.f34719a, j10, j11);
    }

    public void S(long j10) {
        nativeSetNull(this.f34719a, j10);
    }

    public void T(long j10, ObjectId objectId) {
        if (objectId == null) {
            nativeSetNull(this.f34719a, j10);
        } else {
            nativeSetObjectId(this.f34719a, j10, objectId.toString());
        }
    }

    public void U(long j10, long j11) {
        nativeSetRealmAny(this.f34719a, j10, j11);
    }

    public void V(long j10, long j11) {
        nativeSetRow(this.f34719a, j10, j11);
    }

    public void W(long j10, String str) {
        nativeSetString(this.f34719a, j10, str);
    }

    public void X(long j10, UUID uuid) {
        if (uuid == null) {
            nativeSetNull(this.f34719a, j10);
        } else {
            nativeSetUUID(this.f34719a, j10, uuid.toString());
        }
    }

    public long Y() {
        return nativeSize(this.f34719a);
    }

    public void a(byte[] bArr) {
        nativeAddBinary(this.f34719a, bArr);
    }

    public void b(boolean z10) {
        nativeAddBoolean(this.f34719a, z10);
    }

    public void c(Date date) {
        if (date == null) {
            nativeAddNull(this.f34719a);
        } else {
            nativeAddDate(this.f34719a, date.getTime());
        }
    }

    public void d(Decimal128 decimal128) {
        if (decimal128 == null) {
            nativeAddNull(this.f34719a);
        } else {
            nativeAddDecimal128(this.f34719a, decimal128.k(), decimal128.j());
        }
    }

    public void e(double d10) {
        nativeAddDouble(this.f34719a, d10);
    }

    public void f(float f10) {
        nativeAddFloat(this.f34719a, f10);
    }

    public void g(long j10) {
        nativeAddLong(this.f34719a, j10);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34718e;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34719a;
    }

    public void h() {
        nativeAddNull(this.f34719a);
    }

    public void i(ObjectId objectId) {
        if (objectId == null) {
            nativeAddNull(this.f34719a);
        } else {
            nativeAddObjectId(this.f34719a, objectId.toString());
        }
    }

    public void j(long j10) {
        nativeAddRealmAny(this.f34719a, j10);
    }

    public void k(long j10) {
        nativeAddRow(this.f34719a, j10);
    }

    public void l(String str) {
        nativeAddString(this.f34719a, str);
    }

    public void m(UUID uuid) {
        if (uuid == null) {
            nativeAddNull(this.f34719a);
        } else {
            nativeAddUUID(this.f34719a, uuid.toString());
        }
    }

    public long n() {
        return nativeCreateAndAddEmbeddedObject(this.f34719a, Y());
    }

    @Override // io.realm.internal.ObservableCollection
    public void notifyChangeListeners(long j10) {
        OsCollectionChangeSet osCollectionChangeSet = new OsCollectionChangeSet(j10, false);
        if (osCollectionChangeSet.e()) {
            return;
        }
        this.f34722d.c(new ObservableCollection.a(osCollectionChangeSet));
    }

    public long o(long j10) {
        return nativeCreateAndAddEmbeddedObject(this.f34719a, j10);
    }

    public long p(long j10) {
        return nativeCreateAndSetEmbeddedObject(this.f34719a, j10);
    }

    public void q() {
        nativeDeleteAll(this.f34719a);
    }

    public TableQuery r() {
        return new TableQuery(this.f34720b, this.f34721c, nativeGetQuery(this.f34719a));
    }

    public UncheckedRow s(long j10) {
        return this.f34721c.w(nativeGetRow(this.f34719a, j10));
    }

    public Object t(long j10) {
        return nativeGetValue(this.f34719a, j10);
    }

    public void u(long j10, byte[] bArr) {
        nativeInsertBinary(this.f34719a, j10, bArr);
    }

    public void v(long j10, boolean z10) {
        nativeInsertBoolean(this.f34719a, j10, z10);
    }

    public void w(long j10, Date date) {
        if (date == null) {
            nativeInsertNull(this.f34719a, j10);
        } else {
            nativeInsertDate(this.f34719a, j10, date.getTime());
        }
    }

    public void x(long j10, Decimal128 decimal128) {
        if (decimal128 == null) {
            nativeInsertNull(this.f34719a, j10);
        } else {
            nativeInsertDecimal128(this.f34719a, j10, decimal128.k(), decimal128.j());
        }
    }

    public void y(long j10, double d10) {
        nativeInsertDouble(this.f34719a, j10, d10);
    }

    public void z(long j10, float f10) {
        nativeInsertFloat(this.f34719a, j10, f10);
    }
}
