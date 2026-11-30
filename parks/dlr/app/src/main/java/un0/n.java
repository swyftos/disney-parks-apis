package un0;

import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.service.BeaconService;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class n implements Serializable {
    private static final String g = "n";
    ArrayList<org.altbeacon.beacon.b> a;
    Boolean b;
    Boolean c;
    Long d;
    Boolean e;
    Boolean f;

    public static n c(Bundle bundle) {
        bundle.setClassLoader(Region.class.getClassLoader());
        if (bundle.get("SettingsData") != null) {
            return (n) bundle.getSerializable("SettingsData");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bb  */
    public void a(BeaconService beaconService) {
        f fVarE;
        pn0.c cVarD = pn0.c.D(beaconService);
        if (cVarD.V()) {
            sn0.e.a(g, "API Applying settings changes to scanner service", new Object[0]);
            beaconService.d();
            return;
        }
        String str = g;
        sn0.e.a(str, "API Applying settings changes to scanner in other process", new Object[0]);
        List<org.altbeacon.beacon.b> listU = cVarD.u();
        if (listU.size() == this.a.size()) {
            int i = 0;
            while (true) {
                if (i >= listU.size()) {
                    sn0.e.a(g, "Beacon parsers unchanged.", new Object[0]);
                    break;
                } else if (listU.get(i).equals(this.a.get(i))) {
                    i++;
                } else {
                    sn0.e.a(g, "Beacon parsers have changed to: " + this.a.get(i).n(), new Object[0]);
                }
            }
            fVarE = f.e(beaconService);
            if (!fVarE.i() && !this.b.booleanValue()) {
                fVarE.u();
            } else if (!fVarE.i() && this.b.booleanValue()) {
                fVarE.s();
            }
            pn0.c.b0(this.c.booleanValue());
            pn0.c.j0(this.d.longValue());
            g.e(this.e.booleanValue());
            Beacon.z(this.f.booleanValue());
        }
        sn0.e.a(str, "Beacon parsers have been added or removed.", new Object[0]);
        sn0.e.a(g, "Updating beacon parsers", new Object[0]);
        cVarD.u().clear();
        cVarD.u().addAll(this.a);
        beaconService.d();
        fVarE = f.e(beaconService);
        if (!fVarE.i()) {
            if (!fVarE.i()) {
                fVarE.s();
            }
        } else if (!fVarE.i()) {
            fVarE.s();
        }
        pn0.c.b0(this.c.booleanValue());
        pn0.c.j0(this.d.longValue());
        g.e(this.e.booleanValue());
        Beacon.z(this.f.booleanValue());
    }

    public n b(Context context) {
        pn0.c cVarD = pn0.c.D(context);
        this.a = new ArrayList<>(cVarD.u());
        this.b = Boolean.valueOf(cVarD.W());
        this.c = Boolean.valueOf(pn0.c.Q());
        this.d = Long.valueOf(pn0.c.K());
        this.e = Boolean.valueOf(g.d());
        this.f = Boolean.valueOf(Beacon.h());
        return this;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("SettingsData", this);
        return bundle;
    }
}
