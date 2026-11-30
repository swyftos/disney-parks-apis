package pn0;

import android.content.Context;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class f {
    private static final String a = "f";

    public void a(Context context, Intent intent) {
        un0.e eVarA;
        un0.i iVarA = null;
        if (intent == null || intent.getExtras() == null) {
            eVarA = null;
        } else {
            eVarA = intent.getExtras().getBundle("monitoringData") != null ? un0.e.a(intent.getExtras().getBundle("monitoringData")) : null;
            if (intent.getExtras().getBundle("rangingData") != null) {
                iVarA = un0.i.a(intent.getExtras().getBundle("rangingData"));
            }
        }
        if (iVarA != null) {
            String str = a;
            sn0.e.a(str, "got ranging data", new Object[0]);
            if (iVarA.b() == null) {
                sn0.e.h(str, "Ranging data has a null beacons collection", new Object[0]);
            }
            Set<i> setJ = c.D(context).J();
            Collection<Beacon> collectionB = iVarA.b();
            if (setJ != null) {
                Iterator<i> it = setJ.iterator();
                while (it.hasNext()) {
                    it.next().didRangeBeaconsInRegion(collectionB, iVarA.c());
                }
            } else {
                sn0.e.a(str, "but ranging notifier is null, so we're dropping it.", new Object[0]);
            }
            i iVarX = c.D(context).x();
            if (iVarX != null) {
                iVarX.didRangeBeaconsInRegion(collectionB, iVarA.c());
            }
            if (c.D(context).X(iVarA.c())) {
                c.D(context).L(iVarA.c()).r().postValue(iVarA.b());
            }
        }
        if (eVarA != null) {
            sn0.e.a(a, "got monitoring data", new Object[0]);
            Set<h> setG = c.D(context).G();
            Region regionB = eVarA.b();
            boolean zC = eVarA.c();
            Integer numValueOf = Integer.valueOf(zC ? 1 : 0);
            if (setG != null) {
                for (h hVar : setG) {
                    sn0.e.a(a, "Calling monitoring notifier: %s", hVar);
                    hVar.didDetermineStateForRegion(zC ? 1 : 0, regionB);
                    un0.f.e(context).v(regionB, numValueOf);
                    if (eVarA.c()) {
                        hVar.didEnterRegion(eVarA.b());
                    } else {
                        hVar.didExitRegion(eVarA.b());
                    }
                }
            }
            if (c.D(context).X(eVarA.b())) {
                c.D(context).L(eVarA.b()).s().postValue(numValueOf);
            }
        }
    }
}
