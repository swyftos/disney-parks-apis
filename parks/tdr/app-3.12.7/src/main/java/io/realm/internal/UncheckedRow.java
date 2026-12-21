package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.internal.core.NativeRealmAny;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class UncheckedRow implements h, q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f34811d = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final g f34812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Table f34813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34814c;

    public UncheckedRow(g gVar, Table table, long j10) {
        this.f34812a = gVar;
        this.f34813b = table;
        this.f34814c = j10;
        gVar.a(this);
    }

    static UncheckedRow c(g gVar, Table table, long j10) {
        return new UncheckedRow(gVar, table, table.nativeGetRowPtr(table.getNativePtr(), j10));
    }

    static UncheckedRow d(g gVar, Table table, long j10) {
        return new UncheckedRow(gVar, table, j10);
    }

    private static native long nativeGetFinalizerPtr();

    @Override // io.realm.internal.q
    public ObjectId B(long j10) {
        return new ObjectId(nativeGetObjectId(this.f34814c, j10));
    }

    @Override // io.realm.internal.q
    public String[] C() {
        return nativeGetColumnNames(this.f34814c);
    }

    @Override // io.realm.internal.q
    public boolean D(long j10) {
        return nativeGetBoolean(this.f34814c, j10);
    }

    @Override // io.realm.internal.q
    public long F(long j10) {
        return nativeGetLong(this.f34814c, j10);
    }

    public OsList G(long j10) {
        return new OsList(this, j10);
    }

    @Override // io.realm.internal.q
    public Date H(long j10) {
        return new Date(nativeGetTimestamp(this.f34814c, j10));
    }

    @Override // io.realm.internal.q
    public void I(long j10) {
        this.f34813b.d();
        nativeNullifyLink(this.f34814c, j10);
    }

    @Override // io.realm.internal.q
    public long J(String str) {
        if (str != null) {
            return nativeGetColumnKey(this.f34814c, str);
        }
        throw new IllegalArgumentException("Column name can not be null.");
    }

    public OsMap K(long j10) {
        return new OsMap(this, j10);
    }

    public boolean M(long j10) {
        return nativeIsNullLink(this.f34814c, j10);
    }

    @Override // io.realm.internal.q
    public String O(long j10) {
        return nativeGetString(this.f34814c, j10);
    }

    public OsMap P(long j10, RealmFieldType realmFieldType) {
        return new OsMap(this, j10);
    }

    @Override // io.realm.internal.q
    public RealmFieldType Q(long j10) {
        return RealmFieldType.fromNativeValue(nativeGetColumnType(this.f34814c, j10));
    }

    @Override // io.realm.internal.q
    public void R(long j10, double d10) {
        this.f34813b.d();
        nativeSetDouble(this.f34814c, j10, d10);
    }

    @Override // io.realm.internal.q
    public long S() {
        return nativeGetObjectKey(this.f34814c);
    }

    @Override // io.realm.internal.q
    public void a(long j10, String str) {
        this.f34813b.d();
        if (str == null) {
            nativeSetNull(this.f34814c, j10);
        } else {
            nativeSetString(this.f34814c, j10, str);
        }
    }

    @Override // io.realm.internal.q
    public Table b() {
        return this.f34813b;
    }

    public OsMap e(long j10) {
        return new OsMap(this, j10);
    }

    @Override // io.realm.internal.q
    public UUID g(long j10) {
        return UUID.fromString(nativeGetUUID(this.f34814c, j10));
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34811d;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34814c;
    }

    @Override // io.realm.internal.q
    public void i(long j10, long j11) {
        this.f34813b.d();
        nativeSetLink(this.f34814c, j10, j11);
    }

    @Override // io.realm.internal.q
    public void j(long j10, long j11) {
        this.f34813b.d();
        nativeSetLong(this.f34814c, j10, j11);
    }

    public boolean k(long j10) {
        return nativeIsNull(this.f34814c, j10);
    }

    public OsSet l(long j10, RealmFieldType realmFieldType) {
        return new OsSet(this, j10);
    }

    @Override // io.realm.internal.q
    public NativeRealmAny m(long j10) {
        return new NativeRealmAny(nativeGetRealmAny(this.f34814c, j10));
    }

    public void n(long j10) {
        this.f34813b.d();
        nativeSetNull(this.f34814c, j10);
    }

    protected native boolean nativeGetBoolean(long j10, long j11);

    protected native byte[] nativeGetByteArray(long j10, long j11);

    protected native long nativeGetColumnKey(long j10, String str);

    protected native String[] nativeGetColumnNames(long j10);

    protected native int nativeGetColumnType(long j10, long j11);

    protected native long[] nativeGetDecimal128(long j10, long j11);

    protected native double nativeGetDouble(long j10, long j11);

    protected native float nativeGetFloat(long j10, long j11);

    protected native long nativeGetLink(long j10, long j11);

    protected native long nativeGetLong(long j10, long j11);

    protected native String nativeGetObjectId(long j10, long j11);

    protected native long nativeGetObjectKey(long j10);

    protected native long nativeGetRealmAny(long j10, long j11);

    protected native String nativeGetString(long j10, long j11);

    protected native long nativeGetTimestamp(long j10, long j11);

    protected native String nativeGetUUID(long j10, long j11);

    protected native boolean nativeIsNull(long j10, long j11);

    protected native boolean nativeIsNullLink(long j10, long j11);

    protected native boolean nativeIsValid(long j10);

    protected native void nativeNullifyLink(long j10, long j11);

    protected native void nativeSetBoolean(long j10, long j11, boolean z10);

    protected native void nativeSetByteArray(long j10, long j11, byte[] bArr);

    protected native void nativeSetDouble(long j10, long j11, double d10);

    protected native void nativeSetLink(long j10, long j11, long j12);

    protected native void nativeSetLong(long j10, long j11, long j12);

    protected native void nativeSetNull(long j10, long j11);

    protected native void nativeSetString(long j10, long j11, String str);

    protected native void nativeSetTimestamp(long j10, long j11, long j12);

    @Override // io.realm.internal.q
    public byte[] o(long j10) {
        return nativeGetByteArray(this.f34814c, j10);
    }

    @Override // io.realm.internal.q
    public double p(long j10) {
        return nativeGetDouble(this.f34814c, j10);
    }

    @Override // io.realm.internal.q
    public long q(long j10) {
        return nativeGetLink(this.f34814c, j10);
    }

    @Override // io.realm.internal.q
    public float r(long j10) {
        return nativeGetFloat(this.f34814c, j10);
    }

    public OsList s(long j10, RealmFieldType realmFieldType) {
        return new OsList(this, j10);
    }

    @Override // io.realm.internal.q
    public void t(long j10, Date date) {
        this.f34813b.d();
        if (date == null) {
            throw new IllegalArgumentException("Null Date is not allowed.");
        }
        nativeSetTimestamp(this.f34814c, j10, date.getTime());
    }

    @Override // io.realm.internal.q
    public void u(long j10, byte[] bArr) {
        this.f34813b.d();
        nativeSetByteArray(this.f34814c, j10, bArr);
    }

    @Override // io.realm.internal.q
    public boolean v() {
        long j10 = this.f34814c;
        return j10 != 0 && nativeIsValid(j10);
    }

    @Override // io.realm.internal.q
    public Decimal128 w(long j10) {
        long[] jArrNativeGetDecimal128 = nativeGetDecimal128(this.f34814c, j10);
        if (jArrNativeGetDecimal128 != null) {
            return Decimal128.fromIEEE754BIDEncoding(jArrNativeGetDecimal128[1], jArrNativeGetDecimal128[0]);
        }
        return null;
    }

    @Override // io.realm.internal.q
    public void x(long j10, boolean z10) {
        this.f34813b.d();
        nativeSetBoolean(this.f34814c, j10, z10);
    }

    public OsSet y(long j10) {
        return new OsSet(this, j10);
    }

    UncheckedRow(UncheckedRow uncheckedRow) {
        this.f34812a = uncheckedRow.f34812a;
        this.f34813b = uncheckedRow.f34813b;
        this.f34814c = uncheckedRow.f34814c;
    }
}
