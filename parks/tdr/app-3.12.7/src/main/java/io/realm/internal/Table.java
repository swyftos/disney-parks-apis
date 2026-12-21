package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.exceptions.RealmPrimaryKeyConstraintException;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Table implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f34799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f34800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f34801f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f34803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OsSharedRealm f34804c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34805a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            f34805a = iArr;
            try {
                iArr[RealmFieldType.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34805a[RealmFieldType.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34805a[RealmFieldType.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34805a[RealmFieldType.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34805a[RealmFieldType.DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34805a[RealmFieldType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34805a[RealmFieldType.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34805a[RealmFieldType.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34805a[RealmFieldType.OBJECT_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f34805a[RealmFieldType.MIXED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f34805a[RealmFieldType.UUID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f34805a[RealmFieldType.INTEGER_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f34805a[RealmFieldType.BOOLEAN_LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f34805a[RealmFieldType.STRING_LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f34805a[RealmFieldType.BINARY_LIST.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f34805a[RealmFieldType.DATE_LIST.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f34805a[RealmFieldType.FLOAT_LIST.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f34805a[RealmFieldType.DOUBLE_LIST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f34805a[RealmFieldType.DECIMAL128_LIST.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f34805a[RealmFieldType.OBJECT_ID_LIST.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f34805a[RealmFieldType.UUID_LIST.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f34805a[RealmFieldType.MIXED_LIST.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_INTEGER_MAP.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_BOOLEAN_MAP.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_STRING_MAP.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_BINARY_MAP.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_DATE_MAP.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_FLOAT_MAP.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_DOUBLE_MAP.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_DECIMAL128_MAP.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_OBJECT_ID_MAP.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_UUID_MAP.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f34805a[RealmFieldType.STRING_TO_MIXED_MAP.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f34805a[RealmFieldType.INTEGER_SET.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f34805a[RealmFieldType.BOOLEAN_SET.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f34805a[RealmFieldType.STRING_SET.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f34805a[RealmFieldType.BINARY_SET.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f34805a[RealmFieldType.DATE_SET.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f34805a[RealmFieldType.FLOAT_SET.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f34805a[RealmFieldType.DOUBLE_SET.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f34805a[RealmFieldType.DECIMAL128_SET.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f34805a[RealmFieldType.OBJECT_ID_SET.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f34805a[RealmFieldType.UUID_SET.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f34805a[RealmFieldType.MIXED_SET.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
        }
    }

    static {
        String strD = Util.d();
        f34799d = strD;
        f34800e = 63 - strD.length();
        f34801f = nativeGetFinalizerPtr();
    }

    Table(OsSharedRealm osSharedRealm, long j10) {
        g gVar = osSharedRealm.context;
        this.f34803b = gVar;
        this.f34804c = osSharedRealm;
        this.f34802a = j10;
        gVar.a(this);
    }

    private boolean B(long j10) {
        return o(j10).equals(OsObjectStore.c(this.f34804c, k()));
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
        String str2 = f34799d;
        return !str.startsWith(str2) ? str : str.substring(str2.length());
    }

    private native long nativeAddColumn(long j10, int i10, String str, boolean z10);

    private native long nativeAddColumnLink(long j10, int i10, String str, long j11);

    private native long nativeAddPrimitiveDictionaryColumn(long j10, int i10, String str, boolean z10);

    private native long nativeAddPrimitiveListColumn(long j10, int i10, String str, boolean z10);

    private native long nativeAddPrimitiveSetColumn(long j10, int i10, String str, boolean z10);

    private native void nativeAddSearchIndex(long j10, long j11);

    private native void nativeConvertColumnToNotNullable(long j10, long j11, boolean z10);

    private native void nativeConvertColumnToNullable(long j10, long j11, boolean z10);

    public static native long nativeFindFirstInt(long j10, long j11, long j12);

    public static native long nativeFindFirstNull(long j10, long j11);

    public static native long nativeFindFirstString(long j10, long j11, String str);

    private native long nativeGetColumnCount(long j10);

    private native long nativeGetColumnKey(long j10, String str);

    private native String nativeGetColumnName(long j10, long j11);

    private native String[] nativeGetColumnNames(long j10);

    private native int nativeGetColumnType(long j10, long j11);

    private static native long nativeGetFinalizerPtr();

    private native long nativeGetLinkTarget(long j10, long j11);

    private native String nativeGetName(long j10);

    private native boolean nativeHasSearchIndex(long j10, long j11);

    private native boolean nativeIsColumnNullable(long j10, long j11);

    private static native boolean nativeIsEmbedded(long j10);

    private native boolean nativeIsValid(long j10);

    private native void nativeMoveLastOver(long j10, long j11);

    public static native void nativeNullifyLink(long j10, long j11, long j12);

    private native void nativeRemoveColumn(long j10, long j11);

    private native void nativeRemoveSearchIndex(long j10, long j11);

    private native void nativeRenameColumn(long j10, long j11, String str);

    public static native void nativeSetBoolean(long j10, long j11, long j12, boolean z10, boolean z11);

    public static native void nativeSetByteArray(long j10, long j11, long j12, byte[] bArr, boolean z10);

    public static native void nativeSetDouble(long j10, long j11, long j12, double d10, boolean z10);

    public static native void nativeSetLink(long j10, long j11, long j12, long j13, boolean z10);

    public static native void nativeSetLong(long j10, long j11, long j12, long j13, boolean z10);

    public static native void nativeSetNull(long j10, long j11, long j12, boolean z10);

    public static native void nativeSetString(long j10, long j11, long j12, String str, boolean z10);

    public static native void nativeSetTimestamp(long j10, long j11, long j12, long j13, boolean z10);

    private native long nativeSize(long j10);

    private native long nativeWhere(long j10);

    public static String u(String str) {
        if (str == null) {
            return null;
        }
        return f34799d + str;
    }

    boolean A() {
        OsSharedRealm osSharedRealm = this.f34804c;
        return (osSharedRealm == null || osSharedRealm.isInTransaction()) ? false : true;
    }

    public boolean C() {
        long j10 = this.f34802a;
        return j10 != 0 && nativeIsValid(j10);
    }

    public void D(long j10) {
        d();
        nativeMoveLastOver(this.f34802a, j10);
    }

    public void E(long j10) {
        String strK = k();
        String strO = o(j10);
        String strC = OsObjectStore.c(this.f34804c, k());
        nativeRemoveColumn(this.f34802a, j10);
        if (strO.equals(strC)) {
            OsObjectStore.e(this.f34804c, strK, null);
        }
    }

    public void F(long j10) {
        d();
        nativeRemoveSearchIndex(this.f34802a, j10);
    }

    public void G(long j10, String str) {
        S(str);
        String strNativeGetColumnName = nativeGetColumnName(this.f34802a, j10);
        String strC = OsObjectStore.c(this.f34804c, k());
        nativeRenameColumn(this.f34802a, j10, str);
        if (strNativeGetColumnName.equals(strC)) {
            try {
                OsObjectStore.e(this.f34804c, k(), str);
            } catch (Exception e10) {
                nativeRenameColumn(this.f34802a, j10, strNativeGetColumnName);
                throw new RuntimeException(e10);
            }
        }
    }

    public void H(long j10, long j11, byte[] bArr, boolean z10) {
        d();
        nativeSetByteArray(this.f34802a, j10, j11, bArr, z10);
    }

    public void I(long j10, long j11, boolean z10, boolean z11) {
        d();
        nativeSetBoolean(this.f34802a, j10, j11, z10, z11);
    }

    public void J(long j10, long j11, Date date, boolean z10) {
        if (date == null) {
            throw new IllegalArgumentException("Null Date is not allowed.");
        }
        d();
        nativeSetTimestamp(this.f34802a, j10, j11, date.getTime(), z10);
    }

    public void K(long j10, long j11, double d10, boolean z10) {
        d();
        nativeSetDouble(this.f34802a, j10, j11, d10, z10);
    }

    public void L(long j10, long j11, long j12, boolean z10) {
        d();
        nativeSetLink(this.f34802a, j10, j11, j12, z10);
    }

    public void M(long j10, long j11, long j12, boolean z10) {
        d();
        nativeSetLong(this.f34802a, j10, j11, j12, z10);
    }

    public void N(long j10, long j11, boolean z10) {
        d();
        nativeSetNull(this.f34802a, j10, j11, z10);
    }

    public void O(long j10, long j11, String str, boolean z10) {
        d();
        if (str == null) {
            nativeSetNull(this.f34802a, j10, j11, z10);
        } else {
            nativeSetString(this.f34802a, j10, j11, str, z10);
        }
    }

    public long P() {
        return nativeSize(this.f34802a);
    }

    public TableQuery T() {
        return new TableQuery(this.f34803b, this, nativeWhere(this.f34802a));
    }

    public long a(RealmFieldType realmFieldType, String str, boolean z10) {
        S(str);
        switch (a.f34805a[realmFieldType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                return nativeAddColumn(this.f34802a, realmFieldType.getNativeValue(), str, z10);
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
                return nativeAddPrimitiveListColumn(this.f34802a, realmFieldType.getNativeValue() - 128, str, z10);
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
                return nativeAddPrimitiveDictionaryColumn(this.f34802a, realmFieldType.getNativeValue() - 512, str, z10);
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
                return nativeAddPrimitiveSetColumn(this.f34802a, realmFieldType.getNativeValue() - 256, str, z10);
            default:
                throw new IllegalArgumentException("Unsupported type: " + realmFieldType);
        }
    }

    public long b(RealmFieldType realmFieldType, String str, Table table) {
        S(str);
        return nativeAddColumnLink(this.f34802a, realmFieldType.getNativeValue(), str, table.f34802a);
    }

    public void c(long j10) {
        d();
        nativeAddSearchIndex(this.f34802a, j10);
    }

    void d() {
        if (A()) {
            R();
        }
    }

    public void e(long j10) {
        if (this.f34804c.isSyncRealm()) {
            throw new IllegalStateException("This method is only available for non-synchronized Realms");
        }
        nativeConvertColumnToNotNullable(this.f34802a, j10, B(j10));
    }

    public void f(long j10) {
        if (this.f34804c.isSyncRealm()) {
            throw new IllegalStateException("This method is only available for non-synchronized Realms");
        }
        nativeConvertColumnToNullable(this.f34802a, j10, B(j10));
    }

    public long g(long j10, long j11) {
        return nativeFindFirstInt(this.f34802a, j10, j11);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34801f;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34802a;
    }

    public long h(long j10) {
        return nativeFindFirstNull(this.f34802a, j10);
    }

    public long i(long j10, String str) {
        if (str != null) {
            return nativeFindFirstString(this.f34802a, j10, str);
        }
        throw new IllegalArgumentException("null is not supported");
    }

    public CheckedRow j(long j10) {
        return CheckedRow.f(this.f34803b, this, j10);
    }

    public String k() {
        String strL = l(s());
        if (Util.f(strL)) {
            throw new IllegalStateException("This object class is no longer part of the schema for the Realm file. It is therefor not possible to access the schema name.");
        }
        return strL;
    }

    public long m() {
        return nativeGetColumnCount(this.f34802a);
    }

    public long n(String str) {
        if (str != null) {
            return nativeGetColumnKey(this.f34802a, str);
        }
        throw new IllegalArgumentException("Column name can not be null.");
    }

    native long nativeGetRowPtr(long j10, long j11);

    public String o(long j10) {
        return nativeGetColumnName(this.f34802a, j10);
    }

    public String[] p() {
        return nativeGetColumnNames(this.f34802a);
    }

    public RealmFieldType q(long j10) {
        return RealmFieldType.fromNativeValue(nativeGetColumnType(this.f34802a, j10));
    }

    public Table r(long j10) {
        return new Table(this.f34804c, nativeGetLinkTarget(this.f34802a, j10));
    }

    public String s() {
        return nativeGetName(this.f34802a);
    }

    public OsSharedRealm t() {
        return this.f34804c;
    }

    public String toString() {
        long jM = m();
        String strS = s();
        StringBuilder sb2 = new StringBuilder("The Table ");
        if (strS != null && !strS.isEmpty()) {
            sb2.append(s());
            sb2.append(" ");
        }
        sb2.append("contains ");
        sb2.append(jM);
        sb2.append(" columns: ");
        String[] strArrP = p();
        int length = strArrP.length;
        boolean z10 = true;
        int i10 = 0;
        while (i10 < length) {
            String str = strArrP[i10];
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(str);
            i10++;
            z10 = false;
        }
        sb2.append(".");
        sb2.append(" And ");
        sb2.append(P());
        sb2.append(" rows.");
        return sb2.toString();
    }

    public UncheckedRow v(long j10) {
        return UncheckedRow.c(this.f34803b, this, j10);
    }

    public UncheckedRow w(long j10) {
        return UncheckedRow.d(this.f34803b, this, j10);
    }

    public boolean x(long j10) {
        return nativeHasSearchIndex(this.f34802a, j10);
    }

    public boolean y(long j10) {
        return nativeIsColumnNullable(this.f34802a, j10);
    }

    public boolean z() {
        return nativeIsEmbedded(this.f34802a);
    }
}
