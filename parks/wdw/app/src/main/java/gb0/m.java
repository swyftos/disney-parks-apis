package gb0;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: classes30.dex */
public class m extends e {
    float a = -1.0f;

    @Override // gb0.e
    public void a(p pVar, float f, float f2, float f3) {
        float f4 = f3 * f2;
        pVar.o(BitmapDescriptorFactory.HUE_RED, f4, 180.0f, 180.0f - f);
        float f5 = f4 * 2.0f;
        pVar.a(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f5, f5, 180.0f, f);
    }
}
