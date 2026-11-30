package qe;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import com.baidu.platform.comapi.map.MapController;
import java.util.Calendar;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class v {
    private final Context a;
    private final LocationManager b;
    private final r c;
    private String f;
    private double g;
    private double h;
    private Calendar i;
    private boolean j = false;

    @TargetApi(24)
    private OnNmeaMessageListener d = new OnNmeaMessageListener() { // from class: qe.u
        @Override // android.location.OnNmeaMessageListener
        public final void onNmeaMessage(String str, long j) {
            v.a(this.a, str, j);
        }
    };

    @TargetApi(24)
    private GnssStatus.Callback e = new a();

    class a extends GnssStatus.Callback {
        a() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            v.this.g = gnssStatus.getSatelliteCount();
            v.this.h = 0.0d;
            for (int i = 0; i < v.this.g; i++) {
                if (gnssStatus.usedInFix(i)) {
                    v.e(v.this);
                }
            }
        }
    }

    public v(Context context, r rVar) {
        this.a = context;
        this.c = rVar;
        this.b = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
    }

    public static /* synthetic */ void a(v vVar, String str, long j) {
        vVar.getClass();
        if (str.trim().matches("^\\$..GGA.*$")) {
            vVar.f = str;
            vVar.i = Calendar.getInstance();
        }
    }

    static /* synthetic */ double e(v vVar) {
        double d = vVar.h + 1.0d;
        vVar.h = d;
        return d;
    }

    public void f(Location location) {
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        location.getExtras().putDouble("geolocator_mslSatelliteCount", this.g);
        location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.h);
        if (this.f == null || this.c == null || !this.j) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.i;
        if ((calendar2 == null || !calendar2.before(calendar)) && this.c.d()) {
            String[] strArrSplit = this.f.split(",");
            String str = strArrSplit[0];
            if (!this.f.trim().matches("^\\$..GGA.*$") || strArrSplit.length <= 9 || strArrSplit[9].isEmpty()) {
                return;
            }
            double d = Double.parseDouble(strArrSplit[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", d);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void g() {
        if (this.j || this.c == null || this.b == null || this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        this.b.addNmeaListener(this.d, (Handler) null);
        this.b.registerGnssStatusCallback(this.e, (Handler) null);
        this.j = true;
    }

    public void h() {
        LocationManager locationManager;
        if (this.c == null || (locationManager = this.b) == null) {
            return;
        }
        locationManager.removeNmeaListener(this.d);
        this.b.unregisterGnssStatusCallback(this.e);
        this.j = false;
    }
}
