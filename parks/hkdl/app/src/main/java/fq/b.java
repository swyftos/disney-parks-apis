package fq;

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
        if (!bundle.containsKey("errorSubtitle")) {
            throw new IllegalArgumentException("Required argument \"errorSubtitle\" is missing and does not have an android:defaultValue");
        }
        bVar.arguments.put("errorSubtitle", bundle.getString("errorSubtitle"));
        if (!bundle.containsKey("errorTitle")) {
            throw new IllegalArgumentException("Required argument \"errorTitle\" is missing and does not have an android:defaultValue");
        }
        bVar.arguments.put("errorTitle", bundle.getString("errorTitle"));
        return bVar;
    }

    public String a() {
        return (String) this.arguments.get("errorSubtitle");
    }

    public String b() {
        return (String) this.arguments.get("errorTitle");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.arguments.containsKey("errorSubtitle") != bVar.arguments.containsKey("errorSubtitle")) {
            return false;
        }
        if (a() == null ? bVar.a() != null : !a().equals(bVar.a())) {
            return false;
        }
        if (this.arguments.containsKey("errorTitle") != bVar.arguments.containsKey("errorTitle")) {
            return false;
        }
        return b() == null ? bVar.b() == null : b().equals(bVar.b());
    }

    public int hashCode() {
        return (((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() != null ? b().hashCode() : 0);
    }

    public String toString() {
        return "CheckInErrorFragmentArgs{errorSubtitle=" + a() + ", errorTitle=" + b() + "}";
    }
}
