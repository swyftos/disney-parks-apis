package t90;

import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import com.disney.wdpro.facilityui.maps.provider.h;
import com.disney.wdpro.wayfinding.model.d;
import com.google.android.gms.maps.GoogleMap;

/* JADX INFO: loaded from: classes30.dex */
public interface c extends h {

    public interface a {
        void onMapLoaded();
    }

    void a(q qVar, int i, int i2, boolean z);

    void c(d dVar, int i, int i2, boolean z);

    void d(com.disney.wdpro.wayfindingui.maps.provider.google.c.q qVar, float f);

    void e(com.disney.wdpro.wayfindingui.maps.provider.google.c.q qVar);

    void f(a aVar);

    void h(boolean z);

    void i(p pVar, int i);

    void j();

    void l(GoogleMap.InfoWindowAdapter infoWindowAdapter);

    com.google.common.base.p<com.disney.wdpro.wayfindingui.maps.provider.google.c.q> m();

    void n(boolean z);

    void o(boolean z);

    void p(com.disney.wdpro.wayfindingui.maps.provider.google.c.q qVar, p pVar);
}
