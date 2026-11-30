package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment;
import com.disney.wdpro.eservices_ui.resort.detail.ResortReservationDetailFragment;
import com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListFragment;
import com.disney.wdpro.eservices_ui.resort.pdf.PdfRenderActivity;
import com.disney.wdpro.eservices_ui.resort.player.DTRFullScreenPlayerActivity;
import com.disney.wdpro.eservices_ui.resort.ui.activities.LearnMoreActivity;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortDetailsAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidgetExternal;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/component/ResortUIComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/eservices_ui/resort/ui/activities/ResortReservationDetailsActivity;", "fragment", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment;", "facilitiesListFragment", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListFragment;", "resortDetailsAdapter", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortDetailsAdapter;", "olciWidget", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget;", "olciWidgetExternal", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidgetExternal;", "learnMoreActivity", "Lcom/disney/wdpro/eservices_ui/resort/ui/activities/LearnMoreActivity;", "dtrFullScreenPlayerActivity", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity;", "pdfRenderActivity", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfRenderActivity;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortUIComponent {
    void inject(@NotNull ResortDetailFragment fragment);

    void inject(@NotNull ResortReservationDetailFragment fragment);

    void inject(@NotNull FacilitiesListFragment facilitiesListFragment);

    void inject(@NotNull PdfRenderActivity pdfRenderActivity);

    void inject(@NotNull DTRFullScreenPlayerActivity dtrFullScreenPlayerActivity);

    void inject(@NotNull LearnMoreActivity learnMoreActivity);

    void inject(@NotNull ResortReservationDetailsActivity activity);

    void inject(@NotNull ResortDetailsAdapter resortDetailsAdapter);

    void inject(@NotNull OlciWidget olciWidget);

    void inject(@NotNull OlciWidgetExternal olciWidgetExternal);
}
