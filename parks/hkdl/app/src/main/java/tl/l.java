package tl;

import android.os.Bundle;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class l implements y {
    private final HashMap a = new HashMap();

    private l() {
    }

    public static l fromBundle(Bundle bundle) {
        l lVar = new l();
        bundle.setClassLoader(l.class.getClassLoader());
        if (!bundle.containsKey("displayAmount")) {
            throw new IllegalArgumentException("Required argument \"displayAmount\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("displayAmount");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"displayAmount\" is marked as non-null but was passed a null value.");
        }
        lVar.a.put("displayAmount", string);
        if (!bundle.containsKey("transactionId")) {
            throw new IllegalArgumentException("Required argument \"transactionId\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("transactionId");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"transactionId\" is marked as non-null but was passed a null value.");
        }
        lVar.a.put("transactionId", string2);
        return lVar;
    }

    public String a() {
        return (String) this.a.get("displayAmount");
    }

    public String b() {
        return (String) this.a.get("transactionId");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.a.containsKey("displayAmount") != lVar.a.containsKey("displayAmount")) {
            return false;
        }
        if (a() == null ? lVar.a() != null : !a().equals(lVar.a())) {
            return false;
        }
        if (this.a.containsKey("transactionId") != lVar.a.containsKey("transactionId")) {
            return false;
        }
        return b() == null ? lVar.b() == null : b().equals(lVar.b());
    }

    public int hashCode() {
        return (((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() != null ? b().hashCode() : 0);
    }

    public String toString() {
        return "PaymentSuccessFragmentArgs{displayAmount=" + a() + ", transactionId=" + b() + "}";
    }
}
