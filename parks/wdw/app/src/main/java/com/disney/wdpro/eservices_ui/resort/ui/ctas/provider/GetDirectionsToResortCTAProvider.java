package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.facilityui.fragments.u3;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.wayfindingui.ui.ctas.a;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/GetDirectionsToResortCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/fragments/y0;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/facilityui/manager/k;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/facilityui/manager/k;", "Lcom/disney/wdpro/facilityui/fragments/u3;", "wayfindingConfig", "Lcom/disney/wdpro/facilityui/fragments/u3;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetDirectionsToResortCTAProvider implements ResortCTAProvider {

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.k facetCategoryConfig;

    @NotNull
    private u3 wayfindingConfig;

    @Inject
    public GetDirectionsToResortCTAProvider(@NotNull Context context, @NotNull y0 y0Var, @NotNull k kVar, @NotNull com.disney.wdpro.facilityui.manager.k kVar2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(kVar2, "facetCategoryConfig");
        this.context = context;
        this.analyticsHelper = kVar;
        this.facetCategoryConfig = kVar2;
        u3 u3VarF = y0Var.f();
        Intrinsics.checkNotNullExpressionValue(u3VarF, "getWayfindingFacilityConfig(...)");
        this.wayfindingConfig = u3VarF;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        if ((resortReservationModel == null || !resortReservationModel.isFacetPresent(gp.j.a.HIDE_GET_DIRECTION, this.facetCategoryConfig)) && this.wayfindingConfig.b()) {
            return CollectionsKt.listOf(new a(this.context, this.wayfindingConfig, false, this.analyticsHelper, resortReservationModel != null ? resortReservationModel.getFinderItem() : null));
        }
        return CollectionsKt.emptyList();
    }
}
