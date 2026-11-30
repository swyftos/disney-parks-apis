package uq;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.y;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c implements y {
    private final HashMap arguments;

    public static final class a {
        private final HashMap arguments;

        public a(DiningItem diningItem, String str, String str2, String str3, rq.a aVar) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("diningItem", diningItem);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put("title", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
            }
            map.put("subtitle", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
            }
            map.put(ResortConfigurationModel.HEADER_TITLE_KEY, str3);
            if (aVar == null) {
                throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
            }
            map.put("locationServicesFlowEntryPoint", aVar);
        }

        public c a() {
            return new c(this.arguments);
        }
    }

    public static c fromBundle(Bundle bundle) {
        c cVar = new c();
        bundle.setClassLoader(c.class.getClassLoader());
        if (!bundle.containsKey("diningItem")) {
            throw new IllegalArgumentException("Required argument \"diningItem\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(DiningItem.class) && !Serializable.class.isAssignableFrom(DiningItem.class)) {
            throw new UnsupportedOperationException(DiningItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        cVar.arguments.put("diningItem", (DiningItem) bundle.get("diningItem"));
        if (!bundle.containsKey("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("title");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        cVar.arguments.put("title", string);
        if (!bundle.containsKey("subtitle")) {
            throw new IllegalArgumentException("Required argument \"subtitle\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("subtitle");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
        }
        cVar.arguments.put("subtitle", string2);
        if (!bundle.containsKey(ResortConfigurationModel.HEADER_TITLE_KEY)) {
            throw new IllegalArgumentException("Required argument \"headerTitle\" is missing and does not have an android:defaultValue");
        }
        String string3 = bundle.getString(ResortConfigurationModel.HEADER_TITLE_KEY);
        if (string3 == null) {
            throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
        }
        cVar.arguments.put(ResortConfigurationModel.HEADER_TITLE_KEY, string3);
        if (!bundle.containsKey("locationServicesFlowEntryPoint")) {
            throw new IllegalArgumentException("Required argument \"locationServicesFlowEntryPoint\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(rq.a.class) && !Serializable.class.isAssignableFrom(rq.a.class)) {
            throw new UnsupportedOperationException(rq.a.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        rq.a aVar = (rq.a) bundle.get("locationServicesFlowEntryPoint");
        if (aVar == null) {
            throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
        }
        cVar.arguments.put("locationServicesFlowEntryPoint", aVar);
        return cVar;
    }

    public DiningItem a() {
        return (DiningItem) this.arguments.get("diningItem");
    }

    public String b() {
        return (String) this.arguments.get(ResortConfigurationModel.HEADER_TITLE_KEY);
    }

    public rq.a c() {
        return (rq.a) this.arguments.get("locationServicesFlowEntryPoint");
    }

    public String d() {
        return (String) this.arguments.get("subtitle");
    }

    public String e() {
        return (String) this.arguments.get("title");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.arguments.containsKey("diningItem") != cVar.arguments.containsKey("diningItem")) {
            return false;
        }
        if (a() == null ? cVar.a() != null : !a().equals(cVar.a())) {
            return false;
        }
        if (this.arguments.containsKey("title") != cVar.arguments.containsKey("title")) {
            return false;
        }
        if (e() == null ? cVar.e() != null : !e().equals(cVar.e())) {
            return false;
        }
        if (this.arguments.containsKey("subtitle") != cVar.arguments.containsKey("subtitle")) {
            return false;
        }
        if (d() == null ? cVar.d() != null : !d().equals(cVar.d())) {
            return false;
        }
        if (this.arguments.containsKey(ResortConfigurationModel.HEADER_TITLE_KEY) != cVar.arguments.containsKey(ResortConfigurationModel.HEADER_TITLE_KEY)) {
            return false;
        }
        if (b() == null ? cVar.b() != null : !b().equals(cVar.b())) {
            return false;
        }
        if (this.arguments.containsKey("locationServicesFlowEntryPoint") != cVar.arguments.containsKey("locationServicesFlowEntryPoint")) {
            return false;
        }
        return c() == null ? cVar.c() == null : c().equals(cVar.c());
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("diningItem")) {
            DiningItem diningItem = (DiningItem) this.arguments.get("diningItem");
            if (Parcelable.class.isAssignableFrom(DiningItem.class) || diningItem == null) {
                bundle.putParcelable("diningItem", (Parcelable) Parcelable.class.cast(diningItem));
            } else {
                if (!Serializable.class.isAssignableFrom(DiningItem.class)) {
                    throw new UnsupportedOperationException(DiningItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                bundle.putSerializable("diningItem", (Serializable) Serializable.class.cast(diningItem));
            }
        }
        if (this.arguments.containsKey("title")) {
            bundle.putString("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("subtitle")) {
            bundle.putString("subtitle", (String) this.arguments.get("subtitle"));
        }
        if (this.arguments.containsKey(ResortConfigurationModel.HEADER_TITLE_KEY)) {
            bundle.putString(ResortConfigurationModel.HEADER_TITLE_KEY, (String) this.arguments.get(ResortConfigurationModel.HEADER_TITLE_KEY));
        }
        if (this.arguments.containsKey("locationServicesFlowEntryPoint")) {
            rq.a aVar = (rq.a) this.arguments.get("locationServicesFlowEntryPoint");
            if (!Parcelable.class.isAssignableFrom(rq.a.class) && aVar != null) {
                if (Serializable.class.isAssignableFrom(rq.a.class)) {
                    bundle.putSerializable("locationServicesFlowEntryPoint", (Serializable) Serializable.class.cast(aVar));
                    return bundle;
                }
                throw new UnsupportedOperationException(rq.a.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            bundle.putParcelable("locationServicesFlowEntryPoint", (Parcelable) Parcelable.class.cast(aVar));
        }
        return bundle;
    }

    public int hashCode() {
        return (((((((((a() != null ? a().hashCode() : 0) + 31) * 31) + (e() != null ? e().hashCode() : 0)) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + (b() != null ? b().hashCode() : 0)) * 31) + (c() != null ? c().hashCode() : 0);
    }

    public String toString() {
        return "PreCheckInLocationServicesFragmentArgs{diningItem=" + a() + ", title=" + e() + ", subtitle=" + d() + ", headerTitle=" + b() + ", locationServicesFlowEntryPoint=" + c() + "}";
    }

    private c() {
        this.arguments = new HashMap();
    }

    private c(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
