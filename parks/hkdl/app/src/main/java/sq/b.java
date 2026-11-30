package sq;

import android.os.Bundle;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b implements y {
    private final HashMap arguments = new HashMap();

    private b() {
    }

    public static b fromBundle(Bundle bundle) {
        b bVar = new b();
        bundle.setClassLoader(b.class.getClassLoader());
        if (!bundle.containsKey("errorMessage")) {
            bVar.arguments.put("errorMessage", null);
            return bVar;
        }
        bVar.arguments.put("errorMessage", bundle.getString("errorMessage"));
        return bVar;
    }

    public String a() {
        return (String) this.arguments.get("errorMessage");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.arguments.containsKey("errorMessage") != bVar.arguments.containsKey("errorMessage")) {
            return false;
        }
        return a() == null ? bVar.a() == null : a().equals(bVar.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "PreCheckInErrorFragmentArgs{errorMessage=" + a() + "}";
    }
}
