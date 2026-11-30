package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment;
import com.disney.wdpro.eservices_ui.resort.detail.ResortReservationDetailFragment;
import com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListFragment;
import com.disney.wdpro.eservices_ui.resort.pdf.PdfRenderActivity;
import com.disney.wdpro.eservices_ui.resort.player.DTRFullScreenPlayerActivity;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseActivity;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseFragment;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeActivity;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeHalfStackFragment;
import com.disney.wdpro.eservices_ui.resort.ui.activities.LearnMoreActivity;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/component/ResortUIDetailModule;", "", "<init>", "()V", "contributeLearnMoreActivity", "Lcom/disney/wdpro/eservices_ui/resort/ui/activities/LearnMoreActivity;", "contributeResortReservationDetailsActivity", "Lcom/disney/wdpro/eservices_ui/resort/ui/activities/ResortReservationDetailsActivity;", "contributeSelfEncodeBaseActivity", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseActivity;", "contributeSelfEncodeBaseFragment", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseFragment;", "contributeReservationDetailFragment", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortReservationDetailFragment;", "contributeResortDetailFragment", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment;", "contributeSelfEncodeActivity", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeActivity;", "contributeSelfEncodeHalfStackFragment", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeHalfStackFragment;", "contributeFacilitiesListFragment", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListFragment;", "contributePdfRenderActivity", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfRenderActivity;", "contributeDTRFullScreenPlayerActivity", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity;", "contributeCallDialogFragment", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResortUIDetailModule {
    @NotNull
    public abstract CallDialogFragment contributeCallDialogFragment();

    @NotNull
    public abstract DTRFullScreenPlayerActivity contributeDTRFullScreenPlayerActivity();

    @NotNull
    public abstract FacilitiesListFragment contributeFacilitiesListFragment();

    @NotNull
    public abstract LearnMoreActivity contributeLearnMoreActivity();

    @NotNull
    public abstract PdfRenderActivity contributePdfRenderActivity();

    @NotNull
    public abstract ResortReservationDetailFragment contributeReservationDetailFragment();

    @NotNull
    public abstract ResortDetailFragment contributeResortDetailFragment();

    @NotNull
    public abstract ResortReservationDetailsActivity contributeResortReservationDetailsActivity();

    @NotNull
    public abstract SelfEncodeActivity contributeSelfEncodeActivity();

    @NotNull
    public abstract SelfEncodeBaseActivity contributeSelfEncodeBaseActivity();

    @NotNull
    public abstract SelfEncodeBaseFragment contributeSelfEncodeBaseFragment();

    @NotNull
    public abstract SelfEncodeHalfStackFragment contributeSelfEncodeHalfStackFragment();
}
