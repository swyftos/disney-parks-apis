package io.realm;

import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class DynamicRealmObject extends AbstractC1490c0 implements io.realm.internal.o {
    private final J<DynamicRealmObject> a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.SET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.DICTIONARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RealmFieldType.values().length];
            a = iArr2;
            try {
                iArr2[RealmFieldType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RealmFieldType.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RealmFieldType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RealmFieldType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RealmFieldType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RealmFieldType.BINARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RealmFieldType.DATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RealmFieldType.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RealmFieldType.OBJECT_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[RealmFieldType.MIXED.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[RealmFieldType.UUID.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[RealmFieldType.OBJECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[RealmFieldType.LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[RealmFieldType.STRING_TO_INTEGER_MAP.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[RealmFieldType.STRING_TO_BOOLEAN_MAP.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[RealmFieldType.STRING_TO_STRING_MAP.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[RealmFieldType.STRING_TO_BINARY_MAP.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[RealmFieldType.STRING_TO_DATE_MAP.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[RealmFieldType.STRING_TO_FLOAT_MAP.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[RealmFieldType.STRING_TO_DOUBLE_MAP.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[RealmFieldType.STRING_TO_DECIMAL128_MAP.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[RealmFieldType.STRING_TO_OBJECT_ID_MAP.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[RealmFieldType.STRING_TO_UUID_MAP.ordinal()] = 23;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[RealmFieldType.STRING_TO_MIXED_MAP.ordinal()] = 24;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[RealmFieldType.STRING_TO_LINK_MAP.ordinal()] = 25;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[RealmFieldType.INTEGER_SET.ordinal()] = 26;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[RealmFieldType.BOOLEAN_SET.ordinal()] = 27;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                a[RealmFieldType.STRING_SET.ordinal()] = 28;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                a[RealmFieldType.BINARY_SET.ordinal()] = 29;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                a[RealmFieldType.DATE_SET.ordinal()] = 30;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                a[RealmFieldType.FLOAT_SET.ordinal()] = 31;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                a[RealmFieldType.DOUBLE_SET.ordinal()] = 32;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                a[RealmFieldType.DECIMAL128_SET.ordinal()] = 33;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                a[RealmFieldType.OBJECT_ID_SET.ordinal()] = 34;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                a[RealmFieldType.UUID_SET.ordinal()] = 35;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                a[RealmFieldType.LINK_SET.ordinal()] = 36;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                a[RealmFieldType.MIXED_SET.ordinal()] = 37;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                a[RealmFieldType.LINKING_OBJECTS.ordinal()] = 38;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                a[RealmFieldType.INTEGER_LIST.ordinal()] = 39;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                a[RealmFieldType.BOOLEAN_LIST.ordinal()] = 40;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                a[RealmFieldType.STRING_LIST.ordinal()] = 41;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                a[RealmFieldType.BINARY_LIST.ordinal()] = 42;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                a[RealmFieldType.DATE_LIST.ordinal()] = 43;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                a[RealmFieldType.FLOAT_LIST.ordinal()] = 44;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                a[RealmFieldType.DOUBLE_LIST.ordinal()] = 45;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                a[RealmFieldType.DECIMAL128_LIST.ordinal()] = 46;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                a[RealmFieldType.OBJECT_ID_LIST.ordinal()] = 47;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                a[RealmFieldType.UUID_LIST.ordinal()] = 48;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                a[RealmFieldType.MIXED_LIST.ordinal()] = 49;
            } catch (NoSuchFieldError unused52) {
            }
        }
    }

    private enum b {
        LIST,
        DICTIONARY,
        SET
    }

    DynamicRealmObject(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        J<DynamicRealmObject> j = new J<>(this);
        this.a = j;
        j.m(abstractC1477a);
        j.n(qVar);
        j.k();
    }

    private void Zm(String str, long j, RealmFieldType realmFieldType) {
        RealmFieldType realmFieldTypeQ = this.a.f().Q(j);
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

    private void an(String str) {
        AbstractC1502e0 abstractC1502e0L = this.a.e().Y().l(gn());
        if (abstractC1502e0L.o() && abstractC1502e0L.l().equals(str)) {
            throw new IllegalArgumentException(String.format(Locale.US, "Primary key field '%s' cannot be changed after object was created.", str));
        }
    }

    private N en(long j) {
        return new N(Q.b(this.a.e(), this.a.f().m(j)));
    }

    public boolean bn(String str) {
        this.a.e().i();
        long jK = this.a.f().K(str);
        try {
            return this.a.f().D(jK);
        } catch (IllegalArgumentException e) {
            Zm(str, jK, RealmFieldType.BOOLEAN);
            throw e;
        }
    }

    public Date cn(String str) {
        this.a.e().i();
        long jK = this.a.f().K(str);
        Zm(str, jK, RealmFieldType.DATE);
        if (this.a.f().k(jK)) {
            return null;
        }
        return this.a.f().H(jK);
    }

    public String[] dn() {
        this.a.e().i();
        return this.a.f().C();
    }

    public boolean equals(Object obj) {
        this.a.e().i();
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DynamicRealmObject dynamicRealmObject = (DynamicRealmObject) obj;
            String path = this.a.e().getPath();
            String path2 = dynamicRealmObject.a.e().getPath();
            if (path == null ? path2 != null : !path.equals(path2)) {
                return false;
            }
            String strS = this.a.f().b().s();
            String strS2 = dynamicRealmObject.a.f().b().s();
            if (strS == null ? strS2 != null : !strS.equals(strS2)) {
                return false;
            }
            if (this.a.f().T() == dynamicRealmObject.a.f().T()) {
                return true;
            }
        }
        return false;
    }

    public String fn(String str) {
        this.a.e().i();
        long jK = this.a.f().K(str);
        try {
            return this.a.f().O(jK);
        } catch (IllegalArgumentException e) {
            Zm(str, jK, RealmFieldType.STRING);
            throw e;
        }
    }

    public String gn() {
        this.a.e().i();
        return this.a.f().b().k();
    }

    public int hashCode() {
        this.a.e().i();
        String path = this.a.e().getPath();
        String strS = this.a.f().b().s();
        long jT = this.a.f().T();
        return ((((527 + (path != null ? path.hashCode() : 0)) * 31) + (strS != null ? strS.hashCode() : 0)) * 31) + ((int) ((jT >>> 32) ^ jT));
    }

    public void hn(String str, boolean z) {
        this.a.e().i();
        this.a.f().x(this.a.f().K(str), z);
    }

    public void in(String str, Date date) {
        this.a.e().i();
        long jK = this.a.f().K(str);
        if (date == null) {
            this.a.f().n(jK);
        } else {
            this.a.f().t(jK, date);
        }
    }

    public void jn(String str, int i) {
        this.a.e().i();
        an(str);
        this.a.f().j(this.a.f().K(str), i);
    }

    public void kn(String str, String str2) {
        this.a.e().i();
        an(str);
        this.a.f().a(this.a.f().K(str), str2);
    }

    public String toString() {
        this.a.e().i();
        if (!this.a.f().v()) {
            return "Invalid object";
        }
        StringBuilder sb = new StringBuilder(this.a.f().b().k() + " = dynamic[");
        for (String str : dn()) {
            long jK = this.a.f().K(str);
            RealmFieldType realmFieldTypeQ = this.a.f().Q(jK);
            sb.append("{");
            sb.append(str);
            sb.append(":");
            switch (a.a[realmFieldTypeQ.ordinal()]) {
                case 1:
                    sb.append(this.a.f().k(jK) ? "null" : Boolean.valueOf(this.a.f().D(jK)));
                    break;
                case 2:
                    sb.append(this.a.f().k(jK) ? "null" : Long.valueOf(this.a.f().E(jK)));
                    break;
                case 3:
                    sb.append(this.a.f().k(jK) ? "null" : Float.valueOf(this.a.f().r(jK)));
                    break;
                case 4:
                    sb.append(this.a.f().k(jK) ? "null" : Double.valueOf(this.a.f().p(jK)));
                    break;
                case 5:
                    sb.append(this.a.f().O(jK));
                    break;
                case 6:
                    sb.append(Arrays.toString(this.a.f().o(jK)));
                    break;
                case 7:
                    sb.append(this.a.f().k(jK) ? "null" : this.a.f().H(jK));
                    break;
                case 8:
                    sb.append(this.a.f().k(jK) ? "null" : this.a.f().w(jK));
                    break;
                case 9:
                    sb.append(this.a.f().k(jK) ? "null" : this.a.f().z(jK));
                    break;
                case 10:
                    sb.append(this.a.f().k(jK) ? "null" : en(jK));
                    break;
                case 11:
                    sb.append(this.a.f().k(jK) ? "null" : this.a.f().g(jK));
                    break;
                case 12:
                    sb.append((String) (this.a.f().N(jK) ? "null" : this.a.f().b().r(jK).k()));
                    break;
                case 13:
                    sb.append(String.format(Locale.US, "RealmList<%s>[%s]", this.a.f().b().r(jK).k(), Long.valueOf(this.a.f().G(jK).Y())));
                    break;
                case 14:
                    sb.append(String.format(Locale.US, "RealmDictionary<Long>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 15:
                    sb.append(String.format(Locale.US, "RealmDictionary<Boolean>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 16:
                    sb.append(String.format(Locale.US, "RealmDictionary<String>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 17:
                    sb.append(String.format(Locale.US, "RealmDictionary<byte[]>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 18:
                    sb.append(String.format(Locale.US, "RealmDictionary<Date>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 19:
                    sb.append(String.format(Locale.US, "RealmDictionary<Float>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 20:
                    sb.append(String.format(Locale.US, "RealmDictionary<Double>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 21:
                    sb.append(String.format(Locale.US, "RealmDictionary<Decimal128>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 22:
                    sb.append(String.format(Locale.US, "RealmDictionary<ObjectId>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 23:
                    sb.append(String.format(Locale.US, "RealmDictionary<UUID>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 24:
                    sb.append(String.format(Locale.US, "RealmDictionary<RealmAny>[%s]", Long.valueOf(this.a.f().P(jK, realmFieldTypeQ).a())));
                    break;
                case 25:
                    sb.append(String.format(Locale.US, "RealmDictionary<%s>[%s]", this.a.f().b().r(jK).k(), Long.valueOf(this.a.f().L(jK).a())));
                    break;
                case 26:
                    sb.append(String.format(Locale.US, "RealmSet<Long>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 27:
                    sb.append(String.format(Locale.US, "RealmSet<Boolean>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 28:
                    sb.append(String.format(Locale.US, "RealmSet<String>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 29:
                    sb.append(String.format(Locale.US, "RealmSet<byte[]>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 30:
                    sb.append(String.format(Locale.US, "RealmSet<Date>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 31:
                    sb.append(String.format(Locale.US, "RealmSet<Float>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 32:
                    sb.append(String.format(Locale.US, "RealmSet<Double>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 33:
                    sb.append(String.format(Locale.US, "RealmSet<Decimal128>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 34:
                    sb.append(String.format(Locale.US, "RealmSet<ObjectId>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 35:
                    sb.append(String.format(Locale.US, "RealmSet<UUID>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 36:
                    sb.append(String.format(Locale.US, "RealmSet<%s>[%s]", this.a.f().b().r(jK).k(), Long.valueOf(this.a.f().y(jK).a())));
                    break;
                case 37:
                    sb.append(String.format(Locale.US, "RealmSet<RealmAny>[%s]", Long.valueOf(this.a.f().l(jK, realmFieldTypeQ).a())));
                    break;
                case 38:
                default:
                    sb.append("?");
                    break;
                case 39:
                    sb.append(String.format(Locale.US, "RealmList<Long>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 40:
                    sb.append(String.format(Locale.US, "RealmList<Boolean>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 41:
                    sb.append(String.format(Locale.US, "RealmList<String>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 42:
                    sb.append(String.format(Locale.US, "RealmList<byte[]>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 43:
                    sb.append(String.format(Locale.US, "RealmList<Date>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 44:
                    sb.append(String.format(Locale.US, "RealmList<Float>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 45:
                    sb.append(String.format(Locale.US, "RealmList<Double>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 46:
                    sb.append(String.format(Locale.US, "RealmList<Decimal128>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 47:
                    sb.append(String.format(Locale.US, "RealmList<ObjectId>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 48:
                    sb.append(String.format(Locale.US, "RealmList<UUID>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
                case 49:
                    sb.append(String.format(Locale.US, "RealmList<RealmAny>[%s]", Long.valueOf(this.a.f().s(jK, realmFieldTypeQ).Y())));
                    break;
            }
            sb.append("},");
        }
        sb.replace(sb.length() - 1, sb.length(), "");
        sb.append("]");
        return sb.toString();
    }

    @Override // io.realm.internal.o
    public J wd() {
        return this.a;
    }

    @Override // io.realm.internal.o
    public void Ki() {
    }
}
