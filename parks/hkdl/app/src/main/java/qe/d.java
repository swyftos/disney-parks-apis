package qe;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d {
    private final String a;
    private final String b;
    private final String c;
    private final a d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final Integer h;

    private d(String str, String str2, String str3, a aVar, boolean z, boolean z2, boolean z3, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = aVar;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = num;
    }

    public static d i(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        a aVarC = a.c((Map) map.get("notificationIcon"));
        String str = (String) map.get("notificationTitle");
        String str2 = (String) map.get("notificationChannelName");
        String str3 = (String) map.get("notificationText");
        Boolean bool = (Boolean) map.get("enableWifiLock");
        Boolean bool2 = (Boolean) map.get("enableWakeLock");
        Boolean bool3 = (Boolean) map.get("setOngoing");
        Object obj = map.get("color");
        return new d(str, str3, str2, aVarC, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), obj != null ? Integer.valueOf(((Number) obj).intValue()) : null);
    }

    public Integer a() {
        return this.h;
    }

    public String b() {
        return this.c;
    }

    public a c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public boolean f() {
        return this.f;
    }

    public boolean g() {
        return this.e;
    }

    public boolean h() {
        return this.g;
    }
}
