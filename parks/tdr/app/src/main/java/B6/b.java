package B6;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: SphericalMercatorProjection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b {
    final double a;

    public b(double d) {
        this.a = d;
    }

    public LatLng a(A6.b bVar) {
        double d = bVar.a;
        double d2 = this.a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (bVar.b / d2))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d / d2) - 0.5d) * 360.0d);
    }

    public a b(LatLng latLng) {
        double d = (latLng.b / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.a));
        double dLog = ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d2 = this.a;
        return new a(d * d2, dLog * d2);
    }
}
