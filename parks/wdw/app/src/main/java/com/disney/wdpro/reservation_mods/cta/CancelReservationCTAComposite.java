package com.disney.wdpro.reservation_mods.cta;

import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.j;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAComposite;", "Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;", "", "ctaProviders", "<init>", "([Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/util/List;", "[Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;", "getCtaProviders", "()[Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelReservationCTAComposite implements CancelReservationCTAProvider {

    @NotNull
    private final CancelReservationCTAProvider[] ctaProviders;

    public CancelReservationCTAComposite(@NotNull CancelReservationCTAProvider... cancelReservationCTAProviderArr) {
        Intrinsics.checkNotNullParameter(cancelReservationCTAProviderArr, "ctaProviders");
        this.ctaProviders = cancelReservationCTAProviderArr;
    }

    @Override // com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortItem resortItem) {
        if (resortItem != null) {
            ArrayList arrayListI = q1.i();
            for (CancelReservationCTAProvider cancelReservationCTAProvider : this.ctaProviders) {
                arrayListI.addAll(cancelReservationCTAProvider.getCTAs(resortItem));
            }
            if (arrayListI != null) {
                return arrayListI;
            }
        }
        return CollectionsKt.emptyList();
    }

    @NotNull
    public final CancelReservationCTAProvider[] getCtaProviders() {
        return this.ctaProviders;
    }
}
