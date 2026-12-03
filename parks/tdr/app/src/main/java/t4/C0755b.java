package T4;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: renamed from: T4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0755b {
    public static final C0755b b = new C0755b(null, null);
    private final EnumMap a;

    public C0755b(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(EnumC0754a.class);
        this.a = enumMap;
        enumMap.put(EnumC0754a.AD_STORAGE, bool);
        enumMap.put(EnumC0754a.ANALYTICS_STORAGE, bool2);
    }

    public static C0755b a(Bundle bundle) {
        if (bundle == null) {
            return b;
        }
        EnumMap enumMap = new EnumMap(EnumC0754a.class);
        for (EnumC0754a enumC0754a : EnumC0754a.values()) {
            enumMap.put(enumC0754a, n(bundle.getString(enumC0754a.a)));
        }
        return new C0755b(enumMap);
    }

    public static C0755b b(String str) {
        EnumMap enumMap = new EnumMap(EnumC0754a.class);
        if (str != null) {
            int i = 0;
            while (true) {
                EnumC0754a[] enumC0754aArr = EnumC0754a.d;
                int length = enumC0754aArr.length;
                if (i >= 2) {
                    break;
                }
                EnumC0754a enumC0754a = enumC0754aArr[i];
                int i2 = i + 2;
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(enumC0754a, bool);
                }
                i++;
            }
        }
        return new C0755b(enumMap);
    }

    public static String g(Bundle bundle) {
        String string;
        for (EnumC0754a enumC0754a : EnumC0754a.values()) {
            if (bundle.containsKey(enumC0754a.a) && (string = bundle.getString(enumC0754a.a)) != null && n(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean j(int i, int i2) {
        return i <= i2;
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

    public final C0755b c(C0755b c0755b) {
        EnumMap enumMap = new EnumMap(EnumC0754a.class);
        for (EnumC0754a enumC0754a : EnumC0754a.values()) {
            Boolean boolValueOf = (Boolean) this.a.get(enumC0754a);
            Boolean bool = (Boolean) c0755b.a.get(enumC0754a);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(enumC0754a, boolValueOf);
        }
        return new C0755b(enumMap);
    }

    public final C0755b d(C0755b c0755b) {
        EnumMap enumMap = new EnumMap(EnumC0754a.class);
        for (EnumC0754a enumC0754a : EnumC0754a.values()) {
            Boolean bool = (Boolean) this.a.get(enumC0754a);
            if (bool == null) {
                bool = (Boolean) c0755b.a.get(enumC0754a);
            }
            enumMap.put(enumC0754a, bool);
        }
        return new C0755b(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.a.get(EnumC0754a.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0755b)) {
            return false;
        }
        C0755b c0755b = (C0755b) obj;
        for (EnumC0754a enumC0754a : EnumC0754a.values()) {
            if (m((Boolean) this.a.get(enumC0754a)) != m((Boolean) c0755b.a.get(enumC0754a))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.a.get(EnumC0754a.ANALYTICS_STORAGE);
    }

    public final String h() {
        StringBuilder sb = new StringBuilder("G1");
        EnumC0754a[] enumC0754aArr = EnumC0754a.d;
        int length = enumC0754aArr.length;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.a.get(enumC0754aArr[i]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int iM = 17;
        while (it.hasNext()) {
            iM = (iM * 31) + m((Boolean) it.next());
        }
        return iM;
    }

    public final boolean i(EnumC0754a enumC0754a) {
        Boolean bool = (Boolean) this.a.get(enumC0754a);
        return bool == null || bool.booleanValue();
    }

    public final boolean k(C0755b c0755b) {
        return l(c0755b, (EnumC0754a[]) this.a.keySet().toArray(new EnumC0754a[0]));
    }

    public final boolean l(C0755b c0755b, EnumC0754a... enumC0754aArr) {
        for (EnumC0754a enumC0754a : enumC0754aArr) {
            Boolean bool = (Boolean) this.a.get(enumC0754a);
            Boolean bool2 = (Boolean) c0755b.a.get(enumC0754a);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: ");
        EnumC0754a[] enumC0754aArrValues = EnumC0754a.values();
        int length = enumC0754aArrValues.length;
        for (int i = 0; i < length; i++) {
            EnumC0754a enumC0754a = enumC0754aArrValues[i];
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(enumC0754a.name());
            sb.append("=");
            Boolean bool = (Boolean) this.a.get(enumC0754a);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public C0755b(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(EnumC0754a.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
