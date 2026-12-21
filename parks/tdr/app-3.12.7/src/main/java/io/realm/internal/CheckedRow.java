package io.realm.internal;

import io.realm.RealmFieldType;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class CheckedRow extends UncheckedRow {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UncheckedRow f34705e;

    private CheckedRow(g gVar, Table table, long j10) {
        super(gVar, table, j10);
    }

    public static CheckedRow f(g gVar, Table table, long j10) {
        return new CheckedRow(gVar, table, table.nativeGetRowPtr(table.getNativePtr(), j10));
    }

    public static CheckedRow h(UncheckedRow uncheckedRow) {
        return new CheckedRow(uncheckedRow);
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsList G(long j10) {
        if (b().q(j10) == RealmFieldType.LIST) {
            return super.G(j10);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s' is not a 'RealmList'.", b().o(j10)));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsMap K(long j10) {
        if (b().q(j10) == RealmFieldType.STRING_TO_LINK_MAP) {
            return super.e(j10);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s' is not a 'RealmDictionary'.", b().o(j10)));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public boolean M(long j10) {
        RealmFieldType realmFieldTypeQ = Q(j10);
        if (realmFieldTypeQ == RealmFieldType.OBJECT || realmFieldTypeQ == RealmFieldType.LIST) {
            return super.M(j10);
        }
        return false;
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsMap P(long j10, RealmFieldType realmFieldType) {
        if (realmFieldType == b().q(j10)) {
            return super.P(j10, realmFieldType);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", b().o(j10), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public boolean k(long j10) {
        return super.k(j10);
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsSet l(long j10, RealmFieldType realmFieldType) {
        if (realmFieldType == b().q(j10)) {
            return super.l(j10, realmFieldType);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", b().o(j10), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public void n(long j10) {
        if (Q(j10) == RealmFieldType.BINARY) {
            super.u(j10, null);
        } else {
            super.n(j10);
        }
    }

    @Override // io.realm.internal.UncheckedRow
    protected native boolean nativeGetBoolean(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native byte[] nativeGetByteArray(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetColumnKey(long j10, String str);

    @Override // io.realm.internal.UncheckedRow
    protected native int nativeGetColumnType(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native long[] nativeGetDecimal128(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native double nativeGetDouble(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native float nativeGetFloat(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetLink(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetLong(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native String nativeGetObjectId(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native String nativeGetString(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetTimestamp(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native boolean nativeIsNullLink(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeNullifyLink(long j10, long j11);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetBoolean(long j10, long j11, boolean z10);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetByteArray(long j10, long j11, byte[] bArr);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetDouble(long j10, long j11, double d10);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetLink(long j10, long j11, long j12);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetLong(long j10, long j11, long j12);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetString(long j10, long j11, String str);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetTimestamp(long j10, long j11, long j12);

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsList s(long j10, RealmFieldType realmFieldType) {
        if (realmFieldType == b().q(j10)) {
            return super.s(j10, realmFieldType);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", b().o(j10), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsSet y(long j10) {
        return super.y(j10);
    }

    public CheckedRow(UncheckedRow uncheckedRow) {
        super(uncheckedRow);
        this.f34705e = uncheckedRow;
    }
}
