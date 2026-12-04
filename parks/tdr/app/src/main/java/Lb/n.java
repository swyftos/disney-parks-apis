package Lb;

import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.service.BeaconService;

/* JADX INFO: compiled from: SettingsData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class n implements Serializable {
    private static final String g = "n";
    ArrayList<BeaconParser> a;
    Boolean b;
    Boolean c;
    Long d;
    Boolean e;
    Boolean f;

    public static n c(Bundle bundle) {
        bundle.setClassLoader(org.altbeacon.beacon.e.class.getClassLoader());
        if (bundle.get("SettingsData") != null) {
            return (n) bundle.getSerializable("SettingsData");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8  */
    public void a(BeaconService beaconService) {
        f fVarD;
        String str = g;
        Jb.d.a(str, "Applying settings changes to scanner in other process", new Object[0]);
        BeaconManager beaconManagerE = BeaconManager.E(beaconService);
        List<BeaconParser> listV = beaconManagerE.v();
        if (listV.size() == this.a.size()) {
            int i = 0;
            while (true) {
                if (i >= listV.size()) {
                    Jb.d.a(g, "Beacon parsers unchanged.", new Object[0]);
                    break;
                } else if (listV.get(i).equals(this.a.get(i))) {
                    i++;
                } else {
                    Jb.d.a(g, "Beacon parsers have changed to: " + this.a.get(i).k(), new Object[0]);
                }
            }
            fVarD = f.d(beaconService);
            if (!fVarD.h() && !this.b.booleanValue()) {
                fVarD.s();
            } else if (!fVarD.h() && this.b.booleanValue()) {
                fVarD.q();
            }
            BeaconManager.a0(this.c.booleanValue());
            BeaconManager.d0(this.d.longValue());
            g.e(this.e.booleanValue());
            org.altbeacon.beacon.c.X(this.f.booleanValue());
        }
        Jb.d.a(str, "Beacon parsers have been added or removed.", new Object[0]);
        Jb.d.a(g, "Updating beacon parsers", new Object[0]);
        beaconManagerE.v().clear();
        beaconManagerE.v().addAll(this.a);
        beaconService.d();
        fVarD = f.d(beaconService);
        if (!fVarD.h()) {
            if (!fVarD.h()) {
                fVarD.q();
            }
        } else if (!fVarD.h()) {
            fVarD.q();
        }
        BeaconManager.a0(this.c.booleanValue());
        BeaconManager.d0(this.d.longValue());
        g.e(this.e.booleanValue());
        org.altbeacon.beacon.c.X(this.f.booleanValue());
    }

    public n b(Context context) {
        BeaconManager beaconManagerE = BeaconManager.E(context);
        this.a = new ArrayList<>(beaconManagerE.v());
        this.b = Boolean.valueOf(beaconManagerE.V());
        this.c = Boolean.valueOf(BeaconManager.Q());
        this.d = Long.valueOf(BeaconManager.L());
        this.e = Boolean.valueOf(g.d());
        this.f = Boolean.valueOf(org.altbeacon.beacon.c.l());
        return this;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("SettingsData", this);
        return bundle;
    }
}
