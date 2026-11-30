package y60;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.reservations_linking_ui.model.mapper.i;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class c implements jm0.e<b> {
    private final j<x> clientProvider;
    private final j<com.disney.wdpro.reservations_linking_ui.model.mapper.c> diningReservationMapperProvider;
    private final j<z60.a> environmentProvider;
    private final j<i> resortReservationMapperProvider;

    private c(j<x> jVar, j<z60.a> jVar2, j<com.disney.wdpro.reservations_linking_ui.model.mapper.c> jVar3, j<i> jVar4) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.diningReservationMapperProvider = jVar3;
        this.resortReservationMapperProvider = jVar4;
    }

    public static c a(j<x> jVar, j<z60.a> jVar2, j<com.disney.wdpro.reservations_linking_ui.model.mapper.c> jVar3, j<i> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(x xVar, z60.a aVar, com.disney.wdpro.reservations_linking_ui.model.mapper.c cVar, i iVar) {
        return new b(xVar, aVar, cVar, iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((x) this.clientProvider.get(), (z60.a) this.environmentProvider.get(), (com.disney.wdpro.reservations_linking_ui.model.mapper.c) this.diningReservationMapperProvider.get(), (i) this.resortReservationMapperProvider.get());
    }
}
