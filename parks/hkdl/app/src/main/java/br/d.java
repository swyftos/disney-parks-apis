package br;

import android.os.Bundle;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d implements y {
    private final HashMap arguments;

    public static final class a {
        private final HashMap arguments;

        public a(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
            }
            map.put("facilityId", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"confirmationNumber\" is marked as non-null but was passed a null value.");
            }
            map.put("confirmationNumber", str2);
        }

        public d a() {
            return new d(this.arguments);
        }
    }

    public static d fromBundle(Bundle bundle) {
        d dVar = new d();
        bundle.setClassLoader(d.class.getClassLoader());
        if (!bundle.containsKey("facilityId")) {
            throw new IllegalArgumentException("Required argument \"facilityId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("facilityId");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
        dVar.arguments.put("facilityId", string);
        if (!bundle.containsKey("confirmationNumber")) {
            throw new IllegalArgumentException("Required argument \"confirmationNumber\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("confirmationNumber");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"confirmationNumber\" is marked as non-null but was passed a null value.");
        }
        dVar.arguments.put("confirmationNumber", string2);
        return dVar;
    }

    public String a() {
        return (String) this.arguments.get("confirmationNumber");
    }

    public String b() {
        return (String) this.arguments.get("facilityId");
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("facilityId")) {
            bundle.putString("facilityId", (String) this.arguments.get("facilityId"));
        }
        if (this.arguments.containsKey("confirmationNumber")) {
            bundle.putString("confirmationNumber", (String) this.arguments.get("confirmationNumber"));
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
        d dVar = (d) obj;
        if (this.arguments.containsKey("facilityId") != dVar.arguments.containsKey("facilityId")) {
            return false;
        }
        if (b() == null ? dVar.b() != null : !b().equals(dVar.b())) {
            return false;
        }
        if (this.arguments.containsKey("confirmationNumber") != dVar.arguments.containsKey("confirmationNumber")) {
            return false;
        }
        return a() == null ? dVar.a() == null : a().equals(dVar.a());
    }

    public int hashCode() {
        return (((b() != null ? b().hashCode() : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "WalkUpListCancelFragmentArgs{facilityId=" + b() + ", confirmationNumber=" + a() + "}";
    }

    private d() {
        this.arguments = new HashMap();
    }

    private d(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
