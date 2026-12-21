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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class n implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f7364g = "n";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<BeaconParser> f7365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Boolean f7366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Boolean f7367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Long f7368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f7369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Boolean f7370f;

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
        String str = f7364g;
        Jb.d.a(str, "Applying settings changes to scanner in other process", new Object[0]);
        BeaconManager beaconManagerE = BeaconManager.E(beaconService);
        List<BeaconParser> listV = beaconManagerE.v();
        if (listV.size() == this.f7365a.size()) {
            int i10 = 0;
            while (true) {
                if (i10 >= listV.size()) {
                    Jb.d.a(f7364g, "Beacon parsers unchanged.", new Object[0]);
                    break;
                } else if (listV.get(i10).equals(this.f7365a.get(i10))) {
                    i10++;
                } else {
                    Jb.d.a(f7364g, "Beacon parsers have changed to: " + this.f7365a.get(i10).k(), new Object[0]);
                }
            }
            fVarD = f.d(beaconService);
            if (!fVarD.h() && !this.f7366b.booleanValue()) {
                fVarD.s();
            } else if (!fVarD.h() && this.f7366b.booleanValue()) {
                fVarD.q();
            }
            BeaconManager.a0(this.f7367c.booleanValue());
            BeaconManager.d0(this.f7368d.longValue());
            g.e(this.f7369e.booleanValue());
            org.altbeacon.beacon.c.X(this.f7370f.booleanValue());
        }
        Jb.d.a(str, "Beacon parsers have been added or removed.", new Object[0]);
        Jb.d.a(f7364g, "Updating beacon parsers", new Object[0]);
        beaconManagerE.v().clear();
        beaconManagerE.v().addAll(this.f7365a);
        beaconService.d();
        fVarD = f.d(beaconService);
        if (!fVarD.h()) {
            if (!fVarD.h()) {
                fVarD.q();
            }
        } else if (!fVarD.h()) {
            fVarD.q();
        }
        BeaconManager.a0(this.f7367c.booleanValue());
        BeaconManager.d0(this.f7368d.longValue());
        g.e(this.f7369e.booleanValue());
        org.altbeacon.beacon.c.X(this.f7370f.booleanValue());
    }

    public n b(Context context) {
        BeaconManager beaconManagerE = BeaconManager.E(context);
        this.f7365a = new ArrayList<>(beaconManagerE.v());
        this.f7366b = Boolean.valueOf(beaconManagerE.V());
        this.f7367c = Boolean.valueOf(BeaconManager.Q());
        this.f7368d = Long.valueOf(BeaconManager.L());
        this.f7369e = Boolean.valueOf(g.d());
        this.f7370f = Boolean.valueOf(org.altbeacon.beacon.c.l());
        return this;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("SettingsData", this);
        return bundle;
    }
}
