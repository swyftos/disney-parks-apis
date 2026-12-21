package p307x6;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: SphericalMercatorProjection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final double f60393a;

    public b(double d10) {
        this.f60393a = d10;
    }

    public LatLng a(p294w6.b bVar) {
        double d10 = bVar.f57996a;
        double d11 = this.f60393a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (bVar.f57997b / d11))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d10 / d11) - 0.5d) * 360.0d);
    }

    public a b(LatLng latLng) {
        double d10 = (latLng.f29390b / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.f29389a));
        double dLog = ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d11 = this.f60393a;
        return new a(d10 * d11, dLog * d11);
    }
}
