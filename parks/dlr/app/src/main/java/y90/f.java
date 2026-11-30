package y90;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class f extends e {
    float a = -1.0f;

    @Override // y90.e
    public void a(p pVar, float f, float f2, float f3) {
        float f4 = f3 * f2;
        pVar.o(BitmapDescriptorFactory.HUE_RED, f4, 180.0f, 180.0f - f);
        double d = f4;
        pVar.m((float) (Math.sin(Math.toRadians(f)) * d), (float) (Math.sin(Math.toRadians(90.0f - f)) * d));
    }
}
