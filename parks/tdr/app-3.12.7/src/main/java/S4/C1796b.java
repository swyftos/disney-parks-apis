package S4;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: renamed from: S4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1796b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1796b f11109b = new C1796b(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f11110a;

    public C1796b(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(EnumC1795a.class);
        this.f11110a = enumMap;
        enumMap.put(EnumC1795a.AD_STORAGE, bool);
        enumMap.put(EnumC1795a.ANALYTICS_STORAGE, bool2);
    }

    public static C1796b a(Bundle bundle) {
        if (bundle == null) {
            return f11109b;
        }
        EnumMap enumMap = new EnumMap(EnumC1795a.class);
        for (EnumC1795a enumC1795a : EnumC1795a.values()) {
            enumMap.put(enumC1795a, n(bundle.getString(enumC1795a.f11108a)));
        }
        return new C1796b(enumMap);
    }

    public static C1796b b(String str) {
        EnumMap enumMap = new EnumMap(EnumC1795a.class);
        if (str != null) {
            int i10 = 0;
            while (true) {
                EnumC1795a[] enumC1795aArr = EnumC1795a.f11106d;
                int length = enumC1795aArr.length;
                if (i10 >= 2) {
                    break;
                }
                EnumC1795a enumC1795a = enumC1795aArr[i10];
                int i11 = i10 + 2;
                if (i11 < str.length()) {
                    char cCharAt = str.charAt(i11);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(enumC1795a, bool);
                }
                i10++;
            }
        }
        return new C1796b(enumMap);
    }

    public static String g(Bundle bundle) {
        String string;
        for (EnumC1795a enumC1795a : EnumC1795a.values()) {
            if (bundle.containsKey(enumC1795a.f11108a) && (string = bundle.getString(enumC1795a.f11108a)) != null && n(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean j(int i10, int i11) {
        return i10 <= i11;
    }

    static final int m(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    private static Boolean n(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final C1796b c(C1796b c1796b) {
        EnumMap enumMap = new EnumMap(EnumC1795a.class);
        for (EnumC1795a enumC1795a : EnumC1795a.values()) {
            Boolean boolValueOf = (Boolean) this.f11110a.get(enumC1795a);
            Boolean bool = (Boolean) c1796b.f11110a.get(enumC1795a);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(enumC1795a, boolValueOf);
        }
        return new C1796b(enumMap);
    }

    public final C1796b d(C1796b c1796b) {
        EnumMap enumMap = new EnumMap(EnumC1795a.class);
        for (EnumC1795a enumC1795a : EnumC1795a.values()) {
            Boolean bool = (Boolean) this.f11110a.get(enumC1795a);
            if (bool == null) {
                bool = (Boolean) c1796b.f11110a.get(enumC1795a);
            }
            enumMap.put(enumC1795a, bool);
        }
        return new C1796b(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.f11110a.get(EnumC1795a.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1796b)) {
            return false;
        }
        C1796b c1796b = (C1796b) obj;
        for (EnumC1795a enumC1795a : EnumC1795a.values()) {
            if (m((Boolean) this.f11110a.get(enumC1795a)) != m((Boolean) c1796b.f11110a.get(enumC1795a))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.f11110a.get(EnumC1795a.ANALYTICS_STORAGE);
    }

    public final String h() {
        StringBuilder sb2 = new StringBuilder("G1");
        EnumC1795a[] enumC1795aArr = EnumC1795a.f11106d;
        int length = enumC1795aArr.length;
        for (int i10 = 0; i10 < 2; i10++) {
            Boolean bool = (Boolean) this.f11110a.get(enumC1795aArr[i10]);
            sb2.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb2.toString();
    }

    public final int hashCode() {
        Iterator it = this.f11110a.values().iterator();
        int iM = 17;
        while (it.hasNext()) {
            iM = (iM * 31) + m((Boolean) it.next());
        }
        return iM;
    }

    public final boolean i(EnumC1795a enumC1795a) {
        Boolean bool = (Boolean) this.f11110a.get(enumC1795a);
        return bool == null || bool.booleanValue();
    }

    public final boolean k(C1796b c1796b) {
        return l(c1796b, (EnumC1795a[]) this.f11110a.keySet().toArray(new EnumC1795a[0]));
    }

    public final boolean l(C1796b c1796b, EnumC1795a... enumC1795aArr) {
        for (EnumC1795a enumC1795a : enumC1795aArr) {
            Boolean bool = (Boolean) this.f11110a.get(enumC1795a);
            Boolean bool2 = (Boolean) c1796b.f11110a.get(enumC1795a);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("settings: ");
        EnumC1795a[] enumC1795aArrValues = EnumC1795a.values();
        int length = enumC1795aArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            EnumC1795a enumC1795a = enumC1795aArrValues[i10];
            if (i10 != 0) {
                sb2.append(", ");
            }
            sb2.append(enumC1795a.name());
            sb2.append("=");
            Boolean bool = (Boolean) this.f11110a.get(enumC1795a);
            if (bool == null) {
                sb2.append("uninitialized");
            } else {
                sb2.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb2.toString();
    }

    public C1796b(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(EnumC1795a.class);
        this.f11110a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
