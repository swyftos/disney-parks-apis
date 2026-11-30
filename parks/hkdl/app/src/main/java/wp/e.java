package wp;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.y;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e implements y {
    private final HashMap arguments = new HashMap();

    private e() {
    }

    public static e fromBundle(Bundle bundle) {
        e eVar = new e();
        bundle.setClassLoader(e.class.getClassLoader());
        if (!bundle.containsKey("addWalkUpResponse")) {
            throw new IllegalArgumentException("Required argument \"addWalkUpResponse\" is missing and does not have an android:defaultValue");
        }
        if (Parcelable.class.isAssignableFrom(yq.a.class) || Serializable.class.isAssignableFrom(yq.a.class)) {
            eVar.arguments.put("addWalkUpResponse", (yq.a) bundle.get("addWalkUpResponse"));
            return eVar;
        }
        throw new UnsupportedOperationException(yq.a.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
    }

    public yq.a a() {
        return (yq.a) this.arguments.get("addWalkUpResponse");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.arguments.containsKey("addWalkUpResponse") != eVar.arguments.containsKey("addWalkUpResponse")) {
            return false;
        }
        return a() == null ? eVar.a() == null : a().equals(eVar.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "CheckInConfirmationFragmentArgs{addWalkUpResponse=" + a() + "}";
    }
}
