package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.dine.mvvm.common.adapter.CTAProviderRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.cta.PlaceOrModifyCTA;
import com.disney.wdpro.dine.mvvm.common.cta.ViewMenuCTA;
import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderRecyclerModel;", "", "isPreOrderEligible", "", "viewMenuLabel", "placeOrModifyOrderLabel", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "()Ljava/util/List;", "Z", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationFacilityMoreActionsRecyclerModel implements CTAProviderRecyclerModel {
    private final boolean isPreOrderEligible;

    @NotNull
    private final String placeOrModifyOrderLabel;

    @NotNull
    private final String viewMenuLabel;

    public ReservationFacilityMoreActionsRecyclerModel(boolean z, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "viewMenuLabel");
        Intrinsics.checkNotNullParameter(str2, "placeOrModifyOrderLabel");
        this.isPreOrderEligible = z;
        this.viewMenuLabel = str;
        this.placeOrModifyOrderLabel = str2;
    }

    @NotNull
    public final List<j> getCTAs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ViewMenuCTA(this.viewMenuLabel));
        if (this.isPreOrderEligible) {
            arrayList.add(new PlaceOrModifyCTA(this.placeOrModifyOrderLabel));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.CTAProviderRecyclerModel, com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 502;
    }
}
