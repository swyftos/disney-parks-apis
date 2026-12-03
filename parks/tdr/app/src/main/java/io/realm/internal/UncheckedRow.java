package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.internal.core.NativeRealmAny;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class UncheckedRow implements h, q {
    private static final long d = nativeGetFinalizerPtr();
    protected final g a;
    protected final Table b;
    private final long c;

    public UncheckedRow(g gVar, Table table, long j) {
        this.a = gVar;
        this.b = table;
        this.c = j;
        gVar.a(this);
    }

    static UncheckedRow c(g gVar, Table table, long j) {
        return new UncheckedRow(gVar, table, table.nativeGetRowPtr(table.getNativePtr(), j));
    }

    static UncheckedRow d(g gVar, Table table, long j) {
        return new UncheckedRow(gVar, table, j);
    }

    private static native long nativeGetFinalizerPtr();

    @Override // io.realm.internal.q
    public String[] C() {
        return nativeGetColumnNames(this.c);
    }

    @Override // io.realm.internal.q
    public boolean D(long j) {
        return nativeGetBoolean(this.c, j);
    }

    @Override // io.realm.internal.q
    public long E(long j) {
        return nativeGetLong(this.c, j);
    }

    public OsList G(long j) {
        return new OsList(this, j);
    }

    @Override // io.realm.internal.q
    public Date H(long j) {
        return new Date(nativeGetTimestamp(this.c, j));
    }

    @Override // io.realm.internal.q
    public void J(long j) {
        this.b.d();
        nativeNullifyLink(this.c, j);
    }

    @Override // io.realm.internal.q
    public long K(String str) {
        if (str != null) {
            return nativeGetColumnKey(this.c, str);
        }
        throw new IllegalArgumentException("Column name can not be null.");
    }

    public OsMap L(long j) {
        return new OsMap(this, j);
    }

    public boolean N(long j) {
        return nativeIsNullLink(this.c, j);
    }

    @Override // io.realm.internal.q
    public String O(long j) {
        return nativeGetString(this.c, j);
    }

    public OsMap P(long j, RealmFieldType realmFieldType) {
        return new OsMap(this, j);
    }

    @Override // io.realm.internal.q
    public RealmFieldType Q(long j) {
        return RealmFieldType.fromNativeValue(nativeGetColumnType(this.c, j));
    }

    @Override // io.realm.internal.q
    public void R(long j, double d2) {
        this.b.d();
        nativeSetDouble(this.c, j, d2);
    }

    @Override // io.realm.internal.q
    public long T() {
        return nativeGetObjectKey(this.c);
    }

    @Override // io.realm.internal.q
    public void a(long j, String str) {
        this.b.d();
        if (str == null) {
            nativeSetNull(this.c, j);
        } else {
            nativeSetString(this.c, j, str);
        }
    }

    @Override // io.realm.internal.q
    public Table b() {
        return this.b;
    }

    public OsMap e(long j) {
        return new OsMap(this, j);
    }

    @Override // io.realm.internal.q
    public UUID g(long j) {
        return UUID.fromString(nativeGetUUID(this.c, j));
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return d;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.c;
    }

    @Override // io.realm.internal.q
    public void i(long j, long j2) {
        this.b.d();
        nativeSetLink(this.c, j, j2);
    }

    @Override // io.realm.internal.q
    public void j(long j, long j2) {
        this.b.d();
        nativeSetLong(this.c, j, j2);
    }

    public boolean k(long j) {
        return nativeIsNull(this.c, j);
    }

    public OsSet l(long j, RealmFieldType realmFieldType) {
        return new OsSet(this, j);
    }

    @Override // io.realm.internal.q
    public NativeRealmAny m(long j) {
        return new NativeRealmAny(nativeGetRealmAny(this.c, j));
    }

    public void n(long j) {
        this.b.d();
        nativeSetNull(this.c, j);
    }

    protected native boolean nativeGetBoolean(long j, long j2);

    protected native byte[] nativeGetByteArray(long j, long j2);

    protected native long nativeGetColumnKey(long j, String str);

    protected native String[] nativeGetColumnNames(long j);

    protected native int nativeGetColumnType(long j, long j2);

    protected native long[] nativeGetDecimal128(long j, long j2);

    protected native double nativeGetDouble(long j, long j2);

    protected native float nativeGetFloat(long j, long j2);

    protected native long nativeGetLink(long j, long j2);

    protected native long nativeGetLong(long j, long j2);

    protected native String nativeGetObjectId(long j, long j2);

    protected native long nativeGetObjectKey(long j);

    protected native long nativeGetRealmAny(long j, long j2);

    protected native String nativeGetString(long j, long j2);

    protected native long nativeGetTimestamp(long j, long j2);

    protected native String nativeGetUUID(long j, long j2);

    protected native boolean nativeIsNull(long j, long j2);

    protected native boolean nativeIsNullLink(long j, long j2);

    protected native boolean nativeIsValid(long j);

    protected native void nativeNullifyLink(long j, long j2);

    protected native void nativeSetBoolean(long j, long j2, boolean z);

    protected native void nativeSetByteArray(long j, long j2, byte[] bArr);

    protected native void nativeSetDouble(long j, long j2, double d2);

    protected native void nativeSetLink(long j, long j2, long j3);

    protected native void nativeSetLong(long j, long j2, long j3);

    protected native void nativeSetNull(long j, long j2);

    protected native void nativeSetString(long j, long j2, String str);

    protected native void nativeSetTimestamp(long j, long j2, long j3);

    @Override // io.realm.internal.q
    public byte[] o(long j) {
        return nativeGetByteArray(this.c, j);
    }

    @Override // io.realm.internal.q
    public double p(long j) {
        return nativeGetDouble(this.c, j);
    }

    @Override // io.realm.internal.q
    public long q(long j) {
        return nativeGetLink(this.c, j);
    }

    @Override // io.realm.internal.q
    public float r(long j) {
        return nativeGetFloat(this.c, j);
    }

    public OsList s(long j, RealmFieldType realmFieldType) {
        return new OsList(this, j);
    }

    @Override // io.realm.internal.q
    public void t(long j, Date date) {
        this.b.d();
        if (date == null) {
            throw new IllegalArgumentException("Null Date is not allowed.");
        }
        nativeSetTimestamp(this.c, j, date.getTime());
    }

    @Override // io.realm.internal.q
    public void u(long j, byte[] bArr) {
        this.b.d();
        nativeSetByteArray(this.c, j, bArr);
    }

    @Override // io.realm.internal.q
    public boolean v() {
        long j = this.c;
        return j != 0 && nativeIsValid(j);
    }

    @Override // io.realm.internal.q
    public Decimal128 w(long j) {
        long[] jArrNativeGetDecimal128 = nativeGetDecimal128(this.c, j);
        if (jArrNativeGetDecimal128 != null) {
            return Decimal128.fromIEEE754BIDEncoding(jArrNativeGetDecimal128[1], jArrNativeGetDecimal128[0]);
        }
        return null;
    }

    @Override // io.realm.internal.q
    public void x(long j, boolean z) {
        this.b.d();
        nativeSetBoolean(this.c, j, z);
    }

    public OsSet y(long j) {
        return new OsSet(this, j);
    }

    @Override // io.realm.internal.q
    public ObjectId z(long j) {
        return new ObjectId(nativeGetObjectId(this.c, j));
    }

    UncheckedRow(UncheckedRow uncheckedRow) {
        this.a = uncheckedRow.a;
        this.b = uncheckedRow.b;
        this.c = uncheckedRow.c;
    }
}
