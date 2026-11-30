package dr;

import android.os.Bundle;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e implements y {
    private final HashMap arguments;

    public static final class a {
        private final HashMap arguments;

        public a(int i) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("partySize", Integer.valueOf(i));
        }

        public e a() {
            return new e(this.arguments);
        }
    }

    public static e fromBundle(Bundle bundle) {
        e eVar = new e();
        bundle.setClassLoader(e.class.getClassLoader());
        if (!bundle.containsKey("partySize")) {
            throw new IllegalArgumentException("Required argument \"partySize\" is missing and does not have an android:defaultValue");
        }
        eVar.arguments.put("partySize", Integer.valueOf(bundle.getInt("partySize")));
        return eVar;
    }

    public int a() {
        return ((Integer) this.arguments.get("partySize")).intValue();
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("partySize")) {
            bundle.putInt("partySize", ((Integer) this.arguments.get("partySize")).intValue());
        }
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
        return this.arguments.containsKey("partySize") == eVar.arguments.containsKey("partySize") && a() == eVar.a();
    }

    public int hashCode() {
        return 31 + a();
    }

    public String toString() {
        return "WalkUpListFragmentArgs{partySize=" + a() + "}";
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
