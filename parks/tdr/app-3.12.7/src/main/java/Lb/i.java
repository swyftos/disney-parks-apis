package Lb;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: RangingData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection<org.altbeacon.beacon.c> f7340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.altbeacon.beacon.e f7341b;

    public i(Collection<org.altbeacon.beacon.c> collection, org.altbeacon.beacon.e eVar) {
        synchronized (collection) {
            this.f7340a = collection;
        }
        this.f7341b = eVar;
    }

    public static i a(Bundle bundle) {
        bundle.setClassLoader(org.altbeacon.beacon.e.class.getClassLoader());
        return new i(bundle.get("beacons") != null ? (Collection) bundle.getSerializable("beacons") : null, bundle.get("region") != null ? (org.altbeacon.beacon.e) bundle.getSerializable("region") : null);
    }

    public Collection<org.altbeacon.beacon.c> b() {
        return this.f7340a;
    }

    public org.altbeacon.beacon.e c() {
        return this.f7341b;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("region", this.f7341b);
        ArrayList arrayList = new ArrayList();
        Iterator<org.altbeacon.beacon.c> it = this.f7340a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        bundle.putSerializable("beacons", arrayList);
        return bundle;
    }
}
