package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.exceptions.RealmPrimaryKeyConstraintException;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Table implements h {
    private static final String d;
    public static final int e;
    private static final long f;
    private final long a;
    private final g b;
    private final OsSharedRealm c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            a = iArr;
            try {
                iArr[RealmFieldType.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RealmFieldType.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RealmFieldType.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RealmFieldType.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RealmFieldType.DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RealmFieldType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RealmFieldType.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RealmFieldType.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RealmFieldType.OBJECT_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RealmFieldType.MIXED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RealmFieldType.UUID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RealmFieldType.INTEGER_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[RealmFieldType.BOOLEAN_LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[RealmFieldType.STRING_LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[RealmFieldType.BINARY_LIST.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[RealmFieldType.DATE_LIST.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[RealmFieldType.FLOAT_LIST.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[RealmFieldType.DOUBLE_LIST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[RealmFieldType.DECIMAL128_LIST.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[RealmFieldType.OBJECT_ID_LIST.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[RealmFieldType.UUID_LIST.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[RealmFieldType.MIXED_LIST.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[RealmFieldType.STRING_TO_INTEGER_MAP.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[RealmFieldType.STRING_TO_BOOLEAN_MAP.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[RealmFieldType.STRING_TO_STRING_MAP.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[RealmFieldType.STRING_TO_BINARY_MAP.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[RealmFieldType.STRING_TO_DATE_MAP.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[RealmFieldType.STRING_TO_FLOAT_MAP.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[RealmFieldType.STRING_TO_DOUBLE_MAP.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[RealmFieldType.STRING_TO_DECIMAL128_MAP.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                a[RealmFieldType.STRING_TO_OBJECT_ID_MAP.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                a[RealmFieldType.STRING_TO_UUID_MAP.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                a[RealmFieldType.STRING_TO_MIXED_MAP.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                a[RealmFieldType.INTEGER_SET.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                a[RealmFieldType.BOOLEAN_SET.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                a[RealmFieldType.STRING_SET.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                a[RealmFieldType.BINARY_SET.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                a[RealmFieldType.DATE_SET.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                a[RealmFieldType.FLOAT_SET.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                a[RealmFieldType.DOUBLE_SET.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                a[RealmFieldType.DECIMAL128_SET.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                a[RealmFieldType.OBJECT_ID_SET.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                a[RealmFieldType.UUID_SET.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                a[RealmFieldType.MIXED_SET.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
        }
    }

    static {
        String strD = Util.d();
        d = strD;
        e = 63 - strD.length();
        f = nativeGetFinalizerPtr();
    }

    Table(OsSharedRealm osSharedRealm, long j) {
        g gVar = osSharedRealm.context;
        this.b = gVar;
        this.c = osSharedRealm;
        this.a = j;
        gVar.a(this);
    }

    private boolean B(long j) {
        return o(j).equals(OsObjectStore.c(this.c, k()));
    }

    public static void Q(Object obj) {
        throw new RealmPrimaryKeyConstraintException("Value already exists: " + obj);
    }

    private static void R() {
        throw new IllegalStateException("Cannot modify managed objects outside of a write transaction.");
    }

    private void S(String str) {
        if (str.length() > 63) {
            throw new IllegalArgumentException("Column names are currently limited to max 63 characters.");
        }
    }

    public static String l(String str) {
        if (str == null) {
            return null;
        }
        String str2 = d;
        return !str.startsWith(str2) ? str : str.substring(str2.length());
    }

    private native long nativeAddColumn(long j, int i, String str, boolean z);

    private native long nativeAddColumnLink(long j, int i, String str, long j2);

    private native long nativeAddPrimitiveDictionaryColumn(long j, int i, String str, boolean z);

    private native long nativeAddPrimitiveListColumn(long j, int i, String str, boolean z);

    private native long nativeAddPrimitiveSetColumn(long j, int i, String str, boolean z);

    private native void nativeAddSearchIndex(long j, long j2);

    private native void nativeConvertColumnToNotNullable(long j, long j2, boolean z);

    private native void nativeConvertColumnToNullable(long j, long j2, boolean z);

    public static native long nativeFindFirstInt(long j, long j2, long j3);

    public static native long nativeFindFirstNull(long j, long j2);

    public static native long nativeFindFirstString(long j, long j2, String str);

    private native long nativeGetColumnCount(long j);

    private native long nativeGetColumnKey(long j, String str);

    private native String nativeGetColumnName(long j, long j2);

    private native String[] nativeGetColumnNames(long j);

    private native int nativeGetColumnType(long j, long j2);

    private static native long nativeGetFinalizerPtr();

    private native long nativeGetLinkTarget(long j, long j2);

    private native String nativeGetName(long j);

    private native boolean nativeHasSearchIndex(long j, long j2);

    private native boolean nativeIsColumnNullable(long j, long j2);

    private static native boolean nativeIsEmbedded(long j);

    private native boolean nativeIsValid(long j);

    private native void nativeMoveLastOver(long j, long j2);

    public static native void nativeNullifyLink(long j, long j2, long j3);

    private native void nativeRemoveColumn(long j, long j2);

    private native void nativeRemoveSearchIndex(long j, long j2);

    private native void nativeRenameColumn(long j, long j2, String str);

    public static native void nativeSetBoolean(long j, long j2, long j3, boolean z, boolean z2);

    public static native void nativeSetByteArray(long j, long j2, long j3, byte[] bArr, boolean z);

    public static native void nativeSetDouble(long j, long j2, long j3, double d2, boolean z);

    public static native void nativeSetLink(long j, long j2, long j3, long j4, boolean z);

    public static native void nativeSetLong(long j, long j2, long j3, long j4, boolean z);

    public static native void nativeSetNull(long j, long j2, long j3, boolean z);

    public static native void nativeSetString(long j, long j2, long j3, String str, boolean z);

    public static native void nativeSetTimestamp(long j, long j2, long j3, long j4, boolean z);

    private native long nativeSize(long j);

    private native long nativeWhere(long j);

    public static String u(String str) {
        if (str == null) {
            return null;
        }
        return d + str;
    }

    boolean A() {
        OsSharedRealm osSharedRealm = this.c;
        return (osSharedRealm == null || osSharedRealm.isInTransaction()) ? false : true;
    }

    public boolean C() {
        long j = this.a;
        return j != 0 && nativeIsValid(j);
    }

    public void D(long j) {
        d();
        nativeMoveLastOver(this.a, j);
    }

    public void E(long j) {
        String strK = k();
        String strO = o(j);
        String strC = OsObjectStore.c(this.c, k());
        nativeRemoveColumn(this.a, j);
        if (strO.equals(strC)) {
            OsObjectStore.e(this.c, strK, null);
        }
    }

    public void F(long j) {
        d();
        nativeRemoveSearchIndex(this.a, j);
    }

    public void G(long j, String str) {
        S(str);
        String strNativeGetColumnName = nativeGetColumnName(this.a, j);
        String strC = OsObjectStore.c(this.c, k());
        nativeRenameColumn(this.a, j, str);
        if (strNativeGetColumnName.equals(strC)) {
            try {
                OsObjectStore.e(this.c, k(), str);
            } catch (Exception e2) {
                nativeRenameColumn(this.a, j, strNativeGetColumnName);
                throw new RuntimeException(e2);
            }
        }
    }

    public void H(long j, long j2, byte[] bArr, boolean z) {
        d();
        nativeSetByteArray(this.a, j, j2, bArr, z);
    }

    public void I(long j, long j2, boolean z, boolean z2) {
        d();
        nativeSetBoolean(this.a, j, j2, z, z2);
    }

    public void J(long j, long j2, Date date, boolean z) {
        if (date == null) {
            throw new IllegalArgumentException("Null Date is not allowed.");
        }
        d();
        nativeSetTimestamp(this.a, j, j2, date.getTime(), z);
    }

    public void K(long j, long j2, double d2, boolean z) {
        d();
        nativeSetDouble(this.a, j, j2, d2, z);
    }

    public void L(long j, long j2, long j3, boolean z) {
        d();
        nativeSetLink(this.a, j, j2, j3, z);
    }

    public void M(long j, long j2, long j3, boolean z) {
        d();
        nativeSetLong(this.a, j, j2, j3, z);
    }

    public void N(long j, long j2, boolean z) {
        d();
        nativeSetNull(this.a, j, j2, z);
    }

    public void O(long j, long j2, String str, boolean z) {
        d();
        if (str == null) {
            nativeSetNull(this.a, j, j2, z);
        } else {
            nativeSetString(this.a, j, j2, str, z);
        }
    }

    public long P() {
        return nativeSize(this.a);
    }

    public TableQuery T() {
        return new TableQuery(this.b, this, nativeWhere(this.a));
    }

    public long a(RealmFieldType realmFieldType, String str, boolean z) {
        S(str);
        switch (a.a[realmFieldType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return nativeAddColumn(this.a, realmFieldType.getNativeValue(), str, z);
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return nativeAddPrimitiveListColumn(this.a, realmFieldType.getNativeValue() - 128, str, z);
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                return nativeAddPrimitiveDictionaryColumn(this.a, realmFieldType.getNativeValue() - 512, str, z);
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
                return nativeAddPrimitiveSetColumn(this.a, realmFieldType.getNativeValue() - 256, str, z);
            default:
                throw new IllegalArgumentException("Unsupported type: " + realmFieldType);
        }
    }

    public long b(RealmFieldType realmFieldType, String str, Table table) {
        S(str);
        return nativeAddColumnLink(this.a, realmFieldType.getNativeValue(), str, table.a);
    }

    public void c(long j) {
        d();
        nativeAddSearchIndex(this.a, j);
    }

    void d() {
        if (A()) {
            R();
        }
    }

    public void e(long j) {
        if (this.c.isSyncRealm()) {
            throw new IllegalStateException("This method is only available for non-synchronized Realms");
        }
        nativeConvertColumnToNotNullable(this.a, j, B(j));
    }

    public void f(long j) {
        if (this.c.isSyncRealm()) {
            throw new IllegalStateException("This method is only available for non-synchronized Realms");
        }
        nativeConvertColumnToNullable(this.a, j, B(j));
    }

    public long g(long j, long j2) {
        return nativeFindFirstInt(this.a, j, j2);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.a;
    }

    public long h(long j) {
        return nativeFindFirstNull(this.a, j);
    }

    public long i(long j, String str) {
        if (str != null) {
            return nativeFindFirstString(this.a, j, str);
        }
        throw new IllegalArgumentException("null is not supported");
    }

    public CheckedRow j(long j) {
        return CheckedRow.f(this.b, this, j);
    }

    public String k() {
        String strL = l(s());
        if (Util.f(strL)) {
            throw new IllegalStateException("This object class is no longer part of the schema for the Realm file. It is therefor not possible to access the schema name.");
        }
        return strL;
    }

    public long m() {
        return nativeGetColumnCount(this.a);
    }

    public long n(String str) {
        if (str != null) {
            return nativeGetColumnKey(this.a, str);
        }
        throw new IllegalArgumentException("Column name can not be null.");
    }

    native long nativeGetRowPtr(long j, long j2);

    public String o(long j) {
        return nativeGetColumnName(this.a, j);
    }

    public String[] p() {
        return nativeGetColumnNames(this.a);
    }

    public RealmFieldType q(long j) {
        return RealmFieldType.fromNativeValue(nativeGetColumnType(this.a, j));
    }

    public Table r(long j) {
        return new Table(this.c, nativeGetLinkTarget(this.a, j));
    }

    public String s() {
        return nativeGetName(this.a);
    }

    public OsSharedRealm t() {
        return this.c;
    }

    public String toString() {
        long jM = m();
        String strS = s();
        StringBuilder sb = new StringBuilder("The Table ");
        if (strS != null && !strS.isEmpty()) {
            sb.append(s());
            sb.append(" ");
        }
        sb.append("contains ");
        sb.append(jM);
        sb.append(" columns: ");
        String[] strArrP = p();
        int length = strArrP.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            String str = strArrP[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append(str);
            i++;
            z = false;
        }
        sb.append(".");
        sb.append(" And ");
        sb.append(P());
        sb.append(" rows.");
        return sb.toString();
    }

    public UncheckedRow v(long j) {
        return UncheckedRow.c(this.b, this, j);
    }

    public UncheckedRow w(long j) {
        return UncheckedRow.d(this.b, this, j);
    }

    public boolean x(long j) {
        return nativeHasSearchIndex(this.a, j);
    }

    public boolean y(long j) {
        return nativeIsColumnNullable(this.a, j);
    }

    public boolean z() {
        return nativeIsEmbedded(this.a);
    }
}
