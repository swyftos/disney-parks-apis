package io.realm.internal;

import io.realm.RealmFieldType;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class CheckedRow extends UncheckedRow {
    private UncheckedRow e;

    private CheckedRow(g gVar, Table table, long j) {
        super(gVar, table, j);
    }

    public static CheckedRow f(g gVar, Table table, long j) {
        return new CheckedRow(gVar, table, table.nativeGetRowPtr(table.getNativePtr(), j));
    }

    public static CheckedRow h(UncheckedRow uncheckedRow) {
        return new CheckedRow(uncheckedRow);
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsList G(long j) {
        if (b().q(j) == RealmFieldType.LIST) {
            return super.G(j);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s' is not a 'RealmList'.", b().o(j)));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsMap L(long j) {
        if (b().q(j) == RealmFieldType.STRING_TO_LINK_MAP) {
            return super.e(j);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s' is not a 'RealmDictionary'.", b().o(j)));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public boolean N(long j) {
        RealmFieldType realmFieldTypeQ = Q(j);
        if (realmFieldTypeQ == RealmFieldType.OBJECT || realmFieldTypeQ == RealmFieldType.LIST) {
            return super.N(j);
        }
        return false;
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsMap P(long j, RealmFieldType realmFieldType) {
        if (realmFieldType == b().q(j)) {
            return super.P(j, realmFieldType);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", b().o(j), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public boolean k(long j) {
        return super.k(j);
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsSet l(long j, RealmFieldType realmFieldType) {
        if (realmFieldType == b().q(j)) {
            return super.l(j, realmFieldType);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", b().o(j), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public void n(long j) {
        if (Q(j) == RealmFieldType.BINARY) {
            super.u(j, null);
        } else {
            super.n(j);
        }
    }

    @Override // io.realm.internal.UncheckedRow
    protected native boolean nativeGetBoolean(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native byte[] nativeGetByteArray(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetColumnKey(long j, String str);

    @Override // io.realm.internal.UncheckedRow
    protected native int nativeGetColumnType(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native long[] nativeGetDecimal128(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native double nativeGetDouble(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native float nativeGetFloat(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetLink(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetLong(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native String nativeGetObjectId(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native String nativeGetString(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native long nativeGetTimestamp(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native boolean nativeIsNullLink(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeNullifyLink(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetBoolean(long j, long j2, boolean z);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetByteArray(long j, long j2, byte[] bArr);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetDouble(long j, long j2, double d);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetLink(long j, long j2, long j3);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetLong(long j, long j2, long j3);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetString(long j, long j2, String str);

    @Override // io.realm.internal.UncheckedRow
    protected native void nativeSetTimestamp(long j, long j2, long j3);

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsList s(long j, RealmFieldType realmFieldType) {
        if (realmFieldType == b().q(j)) {
            return super.s(j, realmFieldType);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", b().o(j), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, io.realm.internal.q
    public OsSet y(long j) {
        return super.y(j);
    }

    public CheckedRow(UncheckedRow uncheckedRow) {
        super(uncheckedRow);
        this.e = uncheckedRow;
    }
}
