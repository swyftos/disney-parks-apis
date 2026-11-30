package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.FindResortOnMapCTA;
import com.disney.wdpro.support.views.j;
import com.squareup.otto.Bus;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qo.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/FindResortOnMapProvider;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Lqo/c;", "actionLocationTracker", "Lcom/squareup/otto/Bus;", "bus", "<init>", "(Lqo/c;Lcom/squareup/otto/Bus;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "Lqo/c;", "Lcom/squareup/otto/Bus;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FindResortOnMapProvider implements ResortCTAProvider {

    @NotNull
    private final c actionLocationTracker;

    @NotNull
    private final Bus bus;

    @Inject
    public FindResortOnMapProvider(@NotNull c cVar, @NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(cVar, "actionLocationTracker");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.actionLocationTracker = cVar;
        this.bus = bus;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        return CollectionsKt.listOf(new FindResortOnMapCTA(resortReservationModel != null ? resortReservationModel.getFinderItem() : null, this.actionLocationTracker, this.bus));
    }
}
