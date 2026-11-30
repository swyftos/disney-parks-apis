package xe;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface o {
    void a(Activity activity, w wVar, we.a aVar);

    void b(s sVar);

    void c(w wVar, we.a aVar);

    default boolean d(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    boolean e(int i, int i2);

    void f();
}
