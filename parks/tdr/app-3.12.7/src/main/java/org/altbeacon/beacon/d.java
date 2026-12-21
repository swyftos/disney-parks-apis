package org.altbeacon.beacon;

import Gb.f;
import Lb.i;
import android.content.Context;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: IntentHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f49727a = "d";

    public void a(Context context, Intent intent) {
        Lb.e eVarA;
        i iVarA = null;
        if (intent == null || intent.getExtras() == null) {
            eVarA = null;
        } else {
            eVarA = intent.getExtras().getBundle("monitoringData") != null ? Lb.e.a(intent.getExtras().getBundle("monitoringData")) : null;
            if (intent.getExtras().getBundle("rangingData") != null) {
                iVarA = i.a(intent.getExtras().getBundle("rangingData"));
            }
        }
        if (iVarA != null) {
            String str = f49727a;
            Jb.d.a(str, "got ranging data", new Object[0]);
            if (iVarA.b() == null) {
                Jb.d.f(str, "Ranging data has a null beacons collection", new Object[0]);
            }
            Set<f> setK = BeaconManager.E(context).K();
            Collection<c> collectionB = iVarA.b();
            if (setK != null) {
                Iterator<f> it = setK.iterator();
                while (it.hasNext()) {
                    it.next().a(collectionB, iVarA.c());
                }
            } else {
                Jb.d.a(str, "but ranging notifier is null, so we're dropping it.", new Object[0]);
            }
            f fVarY = BeaconManager.E(context).y();
            if (fVarY != null) {
                fVarY.a(collectionB, iVarA.c());
            }
            if (BeaconManager.E(context).W(iVarA.c())) {
                BeaconManager.E(context).M(iVarA.c()).w().m(iVarA.b());
            }
        }
        if (eVarA != null) {
            Jb.d.a(f49727a, "got monitoring data", new Object[0]);
            Set<Gb.e> setH = BeaconManager.E(context).H();
            e eVarB = eVarA.b();
            boolean zC = eVarA.c();
            Integer numValueOf = Integer.valueOf(zC ? 1 : 0);
            if (setH != null) {
                for (Gb.e eVar : setH) {
                    Jb.d.a(f49727a, "Calling monitoring notifier: %s", eVar);
                    eVar.c(zC ? 1 : 0, eVarB);
                    Lb.f.d(context).t(eVarB, numValueOf);
                    if (eVarA.c()) {
                        eVar.a(eVarA.b());
                    } else {
                        eVar.b(eVarA.b());
                    }
                }
            }
            if (BeaconManager.E(context).W(eVarA.b())) {
                BeaconManager.E(context).M(eVarA.b()).x().m(numValueOf);
            }
        }
    }
}
