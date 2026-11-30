package qe;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface o {
    void a(s sVar);

    void b(w wVar, pe.a aVar);

    default boolean c(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    void d(Activity activity, w wVar, pe.a aVar);

    boolean e(int i, int i2);

    void f();
}
