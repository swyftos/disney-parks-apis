package com.disney.wdpro.reservation_mods.cta;

import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.j;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;", "Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTA$ExternalRequestCodePlugin;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/util/List;", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CancelReservationCTAProvider extends CancelReservationCTA.ExternalRequestCodePlugin {
    @NotNull
    List<j> getCTAs(@Nullable ResortItem resortItem);
}
