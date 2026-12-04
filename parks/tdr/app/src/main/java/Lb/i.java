package Lb;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: RangingData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class i {
    private final Collection<org.altbeacon.beacon.c> a;
    private final org.altbeacon.beacon.e b;

    public i(Collection<org.altbeacon.beacon.c> collection, org.altbeacon.beacon.e eVar) {
        synchronized (collection) {
            this.a = collection;
        }
        this.b = eVar;
    }

    public static i a(Bundle bundle) {
        bundle.setClassLoader(org.altbeacon.beacon.e.class.getClassLoader());
        return new i(bundle.get("beacons") != null ? (Collection) bundle.getSerializable("beacons") : null, bundle.get("region") != null ? (org.altbeacon.beacon.e) bundle.getSerializable("region") : null);
    }

    public Collection<org.altbeacon.beacon.c> b() {
        return this.a;
    }

    public org.altbeacon.beacon.e c() {
        return this.b;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("region", this.b);
        ArrayList arrayList = new ArrayList();
        Iterator<org.altbeacon.beacon.c> it = this.a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        bundle.putSerializable("beacons", arrayList);
        return bundle;
    }
}
