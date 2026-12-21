package J5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KeysMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f4225a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4227c;

    public b(int i10, int i11) {
        this.f4226b = i10;
        this.f4227c = i11;
    }

    private String b(String str) {
        if (str != null) {
            return c(str, this.f4227c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String c(String str, int i10) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i10 ? strTrim.substring(0, i10) : strTrim;
    }

    public synchronized Map<String, String> a() {
        return Collections.unmodifiableMap(new HashMap(this.f4225a));
    }

    public synchronized void d(Map<String, String> map) {
        try {
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strB = b(entry.getKey());
                if (this.f4225a.size() < this.f4226b || this.f4225a.containsKey(strB)) {
                    String value = entry.getValue();
                    this.f4225a.put(strB, value == null ? "" : c(value, this.f4227c));
                } else {
                    i10++;
                }
            }
            if (i10 > 0) {
                F5.f.f().k("Ignored " + i10 + " entries when adding custom keys. Maximum allowable: " + this.f4226b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
