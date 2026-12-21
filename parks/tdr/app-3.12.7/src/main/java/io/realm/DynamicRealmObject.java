package io.realm;

import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class DynamicRealmObject extends AbstractC3465c0 implements io.realm.internal.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J<DynamicRealmObject> f34518a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f34520b;

        static {
            int[] iArr = new int[b.values().length];
            f34520b = iArr;
            try {
                iArr[b.SET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34520b[b.DICTIONARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34520b[b.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RealmFieldType.values().length];
            f34519a = iArr2;
            try {
                iArr2[RealmFieldType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34519a[RealmFieldType.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34519a[RealmFieldType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34519a[RealmFieldType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34519a[RealmFieldType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34519a[RealmFieldType.BINARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f34519a[RealmFieldType.DATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f34519a[RealmFieldType.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f34519a[RealmFieldType.OBJECT_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f34519a[RealmFieldType.MIXED.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f34519a[RealmFieldType.UUID.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f34519a[RealmFieldType.OBJECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f34519a[RealmFieldType.LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_INTEGER_MAP.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_BOOLEAN_MAP.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_STRING_MAP.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_BINARY_MAP.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_DATE_MAP.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_FLOAT_MAP.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_DOUBLE_MAP.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_DECIMAL128_MAP.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_OBJECT_ID_MAP.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_UUID_MAP.ordinal()] = 23;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_MIXED_MAP.ordinal()] = 24;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f34519a[RealmFieldType.STRING_TO_LINK_MAP.ordinal()] = 25;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f34519a[RealmFieldType.INTEGER_SET.ordinal()] = 26;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f34519a[RealmFieldType.BOOLEAN_SET.ordinal()] = 27;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f34519a[RealmFieldType.STRING_SET.ordinal()] = 28;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f34519a[RealmFieldType.BINARY_SET.ordinal()] = 29;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f34519a[RealmFieldType.DATE_SET.ordinal()] = 30;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f34519a[RealmFieldType.FLOAT_SET.ordinal()] = 31;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f34519a[RealmFieldType.DOUBLE_SET.ordinal()] = 32;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f34519a[RealmFieldType.DECIMAL128_SET.ordinal()] = 33;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f34519a[RealmFieldType.OBJECT_ID_SET.ordinal()] = 34;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f34519a[RealmFieldType.UUID_SET.ordinal()] = 35;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f34519a[RealmFieldType.LINK_SET.ordinal()] = 36;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f34519a[RealmFieldType.MIXED_SET.ordinal()] = 37;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f34519a[RealmFieldType.LINKING_OBJECTS.ordinal()] = 38;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f34519a[RealmFieldType.INTEGER_LIST.ordinal()] = 39;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f34519a[RealmFieldType.BOOLEAN_LIST.ordinal()] = 40;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f34519a[RealmFieldType.STRING_LIST.ordinal()] = 41;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f34519a[RealmFieldType.BINARY_LIST.ordinal()] = 42;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f34519a[RealmFieldType.DATE_LIST.ordinal()] = 43;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f34519a[RealmFieldType.FLOAT_LIST.ordinal()] = 44;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f34519a[RealmFieldType.DOUBLE_LIST.ordinal()] = 45;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f34519a[RealmFieldType.DECIMAL128_LIST.ordinal()] = 46;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f34519a[RealmFieldType.OBJECT_ID_LIST.ordinal()] = 47;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f34519a[RealmFieldType.UUID_LIST.ordinal()] = 48;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f34519a[RealmFieldType.MIXED_LIST.ordinal()] = 49;
            } catch (NoSuchFieldError unused52) {
            }
        }
    }

    private enum b {
        LIST,
        DICTIONARY,
        SET
    }

    DynamicRealmObject(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        J<DynamicRealmObject> j10 = new J<>(this);
        this.f34518a = j10;
        j10.m(abstractC3452a);
        j10.n(qVar);
        j10.k();
    }

    private void Fn(String str, long j10, RealmFieldType realmFieldType) {
        RealmFieldType realmFieldTypeQ = this.f34518a.f().Q(j10);
        if (realmFieldTypeQ != realmFieldType) {
            RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
            String str2 = "n";
            Object obj = (realmFieldType == realmFieldType2 || realmFieldType == RealmFieldType.OBJECT) ? "n" : "";
            if (realmFieldTypeQ != realmFieldType2 && realmFieldTypeQ != RealmFieldType.OBJECT) {
                str2 = "";
            }
            throw new IllegalArgumentException(String.format(Locale.US, "'%s' is not a%s '%s', but a%s '%s'.", str, obj, realmFieldType, str2, realmFieldTypeQ));
        }
    }

    private void Gn(String str) {
        AbstractC3477e0 abstractC3477e0L = this.f34518a.e().W().l(Mn());
        if (abstractC3477e0L.o() && abstractC3477e0L.l().equals(str)) {
            throw new IllegalArgumentException(String.format(Locale.US, "Primary key field '%s' cannot be changed after object was created.", str));
        }
    }

    private N Kn(long j10) {
        return new N(Q.b(this.f34518a.e(), this.f34518a.f().m(j10)));
    }

    public boolean Hn(String str) {
        this.f34518a.e().i();
        long J10 = this.f34518a.f().J(str);
        try {
            return this.f34518a.f().D(J10);
        } catch (IllegalArgumentException e10) {
            Fn(str, J10, RealmFieldType.BOOLEAN);
            throw e10;
        }
    }

    public Date In(String str) {
        this.f34518a.e().i();
        long J10 = this.f34518a.f().J(str);
        Fn(str, J10, RealmFieldType.DATE);
        if (this.f34518a.f().k(J10)) {
            return null;
        }
        return this.f34518a.f().H(J10);
    }

    public String[] Jn() {
        this.f34518a.e().i();
        return this.f34518a.f().C();
    }

    @Override // io.realm.internal.o
    public J Kd() {
        return this.f34518a;
    }

    public String Ln(String str) {
        this.f34518a.e().i();
        long J10 = this.f34518a.f().J(str);
        try {
            return this.f34518a.f().O(J10);
        } catch (IllegalArgumentException e10) {
            Fn(str, J10, RealmFieldType.STRING);
            throw e10;
        }
    }

    public String Mn() {
        this.f34518a.e().i();
        return this.f34518a.f().b().k();
    }

    public void Nn(String str, boolean z10) {
        this.f34518a.e().i();
        this.f34518a.f().x(this.f34518a.f().J(str), z10);
    }

    public void On(String str, Date date) {
        this.f34518a.e().i();
        long J10 = this.f34518a.f().J(str);
        if (date == null) {
            this.f34518a.f().n(J10);
        } else {
            this.f34518a.f().t(J10, date);
        }
    }

    public void Pn(String str, int i10) {
        this.f34518a.e().i();
        Gn(str);
        this.f34518a.f().j(this.f34518a.f().J(str), i10);
    }

    public void Qn(String str, String str2) {
        this.f34518a.e().i();
        Gn(str);
        this.f34518a.f().a(this.f34518a.f().J(str), str2);
    }

    public boolean equals(Object obj) {
        this.f34518a.e().i();
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DynamicRealmObject dynamicRealmObject = (DynamicRealmObject) obj;
            String path = this.f34518a.e().getPath();
            String path2 = dynamicRealmObject.f34518a.e().getPath();
            if (path == null ? path2 != null : !path.equals(path2)) {
                return false;
            }
            String strS = this.f34518a.f().b().s();
            String strS2 = dynamicRealmObject.f34518a.f().b().s();
            if (strS == null ? strS2 != null : !strS.equals(strS2)) {
                return false;
            }
            if (this.f34518a.f().S() == dynamicRealmObject.f34518a.f().S()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        this.f34518a.e().i();
        String path = this.f34518a.e().getPath();
        String strS = this.f34518a.f().b().s();
        long jS = this.f34518a.f().S();
        return ((((527 + (path != null ? path.hashCode() : 0)) * 31) + (strS != null ? strS.hashCode() : 0)) * 31) + ((int) ((jS >>> 32) ^ jS));
    }

    public String toString() {
        this.f34518a.e().i();
        if (!this.f34518a.f().v()) {
            return "Invalid object";
        }
        StringBuilder sb2 = new StringBuilder(this.f34518a.f().b().k() + " = dynamic[");
        for (String str : Jn()) {
            long J10 = this.f34518a.f().J(str);
            RealmFieldType realmFieldTypeQ = this.f34518a.f().Q(J10);
            sb2.append("{");
            sb2.append(str);
            sb2.append(":");
            String str2 = "null";
            switch (a.f34519a[realmFieldTypeQ.ordinal()]) {
                case 1:
                    Object objValueOf = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objValueOf = Boolean.valueOf(this.f34518a.f().D(J10));
                    }
                    sb2.append(objValueOf);
                    break;
                case 2:
                    Object objValueOf2 = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objValueOf2 = Long.valueOf(this.f34518a.f().F(J10));
                    }
                    sb2.append(objValueOf2);
                    break;
                case 3:
                    Object objValueOf3 = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objValueOf3 = Float.valueOf(this.f34518a.f().r(J10));
                    }
                    sb2.append(objValueOf3);
                    break;
                case 4:
                    Object objValueOf4 = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objValueOf4 = Double.valueOf(this.f34518a.f().p(J10));
                    }
                    sb2.append(objValueOf4);
                    break;
                case 5:
                    sb2.append(this.f34518a.f().O(J10));
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    sb2.append(Arrays.toString(this.f34518a.f().o(J10)));
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    Object objH = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objH = this.f34518a.f().H(J10);
                    }
                    sb2.append(objH);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    Object objW = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objW = this.f34518a.f().w(J10);
                    }
                    sb2.append(objW);
                    break;
                case 9:
                    Object objB = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objB = this.f34518a.f().B(J10);
                    }
                    sb2.append(objB);
                    break;
                case 10:
                    Object objKn = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objKn = Kn(J10);
                    }
                    sb2.append(objKn);
                    break;
                case 11:
                    Object objG = str2;
                    if (!this.f34518a.f().k(J10)) {
                        objG = this.f34518a.f().g(J10);
                    }
                    sb2.append(objG);
                    break;
                case 12:
                    String strK = str2;
                    if (!this.f34518a.f().M(J10)) {
                        strK = this.f34518a.f().b().r(J10).k();
                    }
                    sb2.append(strK);
                    break;
                case 13:
                    sb2.append(String.format(Locale.US, "RealmList<%s>[%s]", this.f34518a.f().b().r(J10).k(), Long.valueOf(this.f34518a.f().G(J10).Y())));
                    break;
                case 14:
                    sb2.append(String.format(Locale.US, "RealmDictionary<Long>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 15:
                    sb2.append(String.format(Locale.US, "RealmDictionary<Boolean>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 16:
                    sb2.append(String.format(Locale.US, "RealmDictionary<String>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 17:
                    sb2.append(String.format(Locale.US, "RealmDictionary<byte[]>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 18:
                    sb2.append(String.format(Locale.US, "RealmDictionary<Date>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 19:
                    sb2.append(String.format(Locale.US, "RealmDictionary<Float>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 20:
                    sb2.append(String.format(Locale.US, "RealmDictionary<Double>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 21:
                    sb2.append(String.format(Locale.US, "RealmDictionary<Decimal128>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 22:
                    sb2.append(String.format(Locale.US, "RealmDictionary<ObjectId>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 23:
                    sb2.append(String.format(Locale.US, "RealmDictionary<UUID>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 24:
                    sb2.append(String.format(Locale.US, "RealmDictionary<RealmAny>[%s]", Long.valueOf(this.f34518a.f().P(J10, realmFieldTypeQ).a())));
                    break;
                case 25:
                    sb2.append(String.format(Locale.US, "RealmDictionary<%s>[%s]", this.f34518a.f().b().r(J10).k(), Long.valueOf(this.f34518a.f().K(J10).a())));
                    break;
                case 26:
                    sb2.append(String.format(Locale.US, "RealmSet<Long>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 27:
                    sb2.append(String.format(Locale.US, "RealmSet<Boolean>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 28:
                    sb2.append(String.format(Locale.US, "RealmSet<String>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 29:
                    sb2.append(String.format(Locale.US, "RealmSet<byte[]>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 30:
                    sb2.append(String.format(Locale.US, "RealmSet<Date>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 31:
                    sb2.append(String.format(Locale.US, "RealmSet<Float>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 32:
                    sb2.append(String.format(Locale.US, "RealmSet<Double>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 33:
                    sb2.append(String.format(Locale.US, "RealmSet<Decimal128>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 34:
                    sb2.append(String.format(Locale.US, "RealmSet<ObjectId>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 35:
                    sb2.append(String.format(Locale.US, "RealmSet<UUID>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 36:
                    sb2.append(String.format(Locale.US, "RealmSet<%s>[%s]", this.f34518a.f().b().r(J10).k(), Long.valueOf(this.f34518a.f().y(J10).a())));
                    break;
                case 37:
                    sb2.append(String.format(Locale.US, "RealmSet<RealmAny>[%s]", Long.valueOf(this.f34518a.f().l(J10, realmFieldTypeQ).a())));
                    break;
                case 38:
                default:
                    sb2.append("?");
                    break;
                case 39:
                    sb2.append(String.format(Locale.US, "RealmList<Long>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 40:
                    sb2.append(String.format(Locale.US, "RealmList<Boolean>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 41:
                    sb2.append(String.format(Locale.US, "RealmList<String>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 42:
                    sb2.append(String.format(Locale.US, "RealmList<byte[]>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 43:
                    sb2.append(String.format(Locale.US, "RealmList<Date>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 44:
                    sb2.append(String.format(Locale.US, "RealmList<Float>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 45:
                    sb2.append(String.format(Locale.US, "RealmList<Double>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 46:
                    sb2.append(String.format(Locale.US, "RealmList<Decimal128>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 47:
                    sb2.append(String.format(Locale.US, "RealmList<ObjectId>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 48:
                    sb2.append(String.format(Locale.US, "RealmList<UUID>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
                case 49:
                    sb2.append(String.format(Locale.US, "RealmList<RealmAny>[%s]", Long.valueOf(this.f34518a.f().s(J10, realmFieldTypeQ).Y())));
                    break;
            }
            sb2.append("},");
        }
        sb2.replace(sb2.length() - 1, sb2.length(), "");
        sb2.append("]");
        return sb2.toString();
    }

    @Override // io.realm.internal.o
    public void jj() {
    }
}
