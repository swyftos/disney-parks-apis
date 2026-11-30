package gr;

import android.os.Bundle;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e implements y {
    private final HashMap arguments;

    public static final class a {
        private final HashMap arguments;

        public a(String str, int i) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
            }
            map.put("facilityId", str);
            map.put("partySize", Integer.valueOf(i));
        }

        public e a() {
            return new e(this.arguments);
        }

        public a b(String str) {
            this.arguments.put("completionDeepLink", str);
            return this;
        }
    }

    public static e fromBundle(Bundle bundle) {
        e eVar = new e();
        bundle.setClassLoader(e.class.getClassLoader());
        if (!bundle.containsKey("facilityId")) {
            throw new IllegalArgumentException("Required argument \"facilityId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("facilityId");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
        eVar.arguments.put("facilityId", string);
        if (!bundle.containsKey("partySize")) {
            throw new IllegalArgumentException("Required argument \"partySize\" is missing and does not have an android:defaultValue");
        }
        eVar.arguments.put("partySize", Integer.valueOf(bundle.getInt("partySize")));
        if (!bundle.containsKey("completionDeepLink")) {
            eVar.arguments.put("completionDeepLink", null);
            return eVar;
        }
        eVar.arguments.put("completionDeepLink", bundle.getString("completionDeepLink"));
        return eVar;
    }

    public String a() {
        return (String) this.arguments.get("completionDeepLink");
    }

    public String b() {
        return (String) this.arguments.get("facilityId");
    }

    public int c() {
        return ((Integer) this.arguments.get("partySize")).intValue();
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("facilityId")) {
            bundle.putString("facilityId", (String) this.arguments.get("facilityId"));
        }
        if (this.arguments.containsKey("partySize")) {
            bundle.putInt("partySize", ((Integer) this.arguments.get("partySize")).intValue());
        }
        if (this.arguments.containsKey("completionDeepLink")) {
            bundle.putString("completionDeepLink", (String) this.arguments.get("completionDeepLink"));
            return bundle;
        }
        bundle.putString("completionDeepLink", null);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.arguments.containsKey("facilityId") != eVar.arguments.containsKey("facilityId")) {
            return false;
        }
        if (b() == null ? eVar.b() != null : !b().equals(eVar.b())) {
            return false;
        }
        if (this.arguments.containsKey("partySize") == eVar.arguments.containsKey("partySize") && c() == eVar.c() && this.arguments.containsKey("completionDeepLink") == eVar.arguments.containsKey("completionDeepLink")) {
            return a() == null ? eVar.a() == null : a().equals(eVar.a());
        }
        return false;
    }

    public int hashCode() {
        return (((((b() != null ? b().hashCode() : 0) + 31) * 31) + c()) * 31) + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "WaitTimeFragmentArgs{facilityId=" + b() + ", partySize=" + c() + ", completionDeepLink=" + a() + "}";
    }

    private e() {
        this.arguments = new HashMap();
    }

    private e(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
