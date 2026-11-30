package zt;

import com.disney.wdpro.facilityui.maps.r;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<r> mapConfigurationProvider;

    private b(j<r> jVar) {
        this.mapConfigurationProvider = jVar;
    }

    public static b a(j<r> jVar) {
        return new b(jVar);
    }

    public static a c(r rVar) {
        return new a(rVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((r) this.mapConfigurationProvider.get());
    }
}
