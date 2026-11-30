package qe;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.NodeType;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class p implements o, m4.b {
    private final LocationManager a;
    private final v b;
    private final r c;
    public Context d;
    private boolean e = false;
    private Location f;
    private String g;
    private w h;
    private pe.a i;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            a = iArr;
            try {
                iArr[l.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[l.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[l.high.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[l.best.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[l.bestForNavigation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[l.medium.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public p(Context context, r rVar) {
        this.a = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
        this.c = rVar;
        this.d = context;
        this.b = new v(context, rVar);
    }

    private static int g(l lVar) {
        int i = a.a[lVar.ordinal()];
        if (i == 1 || i == 2) {
            return NodeType.POI_ICON_ITEM;
        }
        return (i == 3 || i == 4 || i == 5) ? 100 : 102;
    }

    private static String h(LocationManager locationManager, l lVar) {
        List<String> providers = locationManager.getProviders(true);
        if (lVar == l.lowest) {
            return "passive";
        }
        if (providers.contains("fused") && Build.VERSION.SDK_INT >= 31) {
            return "fused";
        }
        if (providers.contains("gps")) {
            return "gps";
        }
        if (providers.contains("network")) {
            return "network";
        }
        if (providers.isEmpty()) {
            return null;
        }
        return providers.get(0);
    }

    static boolean i(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0.0f;
        boolean z5 = accuracy < 0.0f;
        boolean z10 = accuracy > 200.0f;
        boolean zEquals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z10 && zEquals;
        }
        return true;
    }

    @Override // qe.o
    public void a(s sVar) {
        if (this.a == null) {
            sVar.a(false);
        } else {
            sVar.a(c(this.d));
        }
    }

    @Override // qe.o
    public void b(w wVar, pe.a aVar) {
        Iterator<String> it = this.a.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = this.a.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && i(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        wVar.a(location);
    }

    @Override // qe.o
    @SuppressLint({"MissingPermission"})
    public void d(Activity activity, w wVar, pe.a aVar) {
        long jC;
        float f;
        int iG;
        if (!c(this.d)) {
            aVar.a(pe.b.locationServicesDisabled);
            return;
        }
        this.h = wVar;
        this.i = aVar;
        l lVar = l.best;
        r rVar = this.c;
        if (rVar != null) {
            float fB = rVar.b();
            l lVarA = this.c.a();
            jC = lVarA == l.lowest ? Long.MAX_VALUE : this.c.c();
            iG = g(lVarA);
            f = fB;
            lVar = lVarA;
        } else {
            jC = 0;
            f = 0.0f;
            iG = 102;
        }
        String strH = h(this.a, lVar);
        this.g = strH;
        if (strH == null) {
            aVar.a(pe.b.locationServicesDisabled);
            return;
        }
        m4.e eVarA = new m4.e.c(jC).c(f).d(jC).e(iG).a();
        this.e = true;
        this.b.g();
        m4.c.a(this.a, this.g, eVarA, this, Looper.getMainLooper());
    }

    @Override // qe.o
    public boolean e(int i, int i2) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qe.o
    @SuppressLint({"MissingPermission"})
    public void f() {
        this.e = false;
        this.b.h();
        this.a.removeUpdates((LocationListener) this);
    }

    public synchronized void onLocationChanged(Location location) {
        if (i(location, this.f)) {
            this.f = location;
            if (this.h != null) {
                this.b.f(location);
                this.h.a(this.f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"MissingPermission"})
    public void onProviderDisabled(String str) {
        if (str.equals(this.g)) {
            if (this.e) {
                this.a.removeUpdates((LocationListener) this);
            }
            pe.a aVar = this.i;
            if (aVar != null) {
                aVar.a(pe.b.locationServicesDisabled);
            }
            this.g = null;
        }
    }

    public void onProviderEnabled(String str) {
    }

    @TargetApi(MapBundleKey.MapLayerType.EMAP_COMPPOI)
    public void onStatusChanged(String str, int i, Bundle bundle) {
        if (i == 2) {
            onProviderEnabled(str);
        } else if (i == 0) {
            onProviderDisabled(str);
        }
    }
}
