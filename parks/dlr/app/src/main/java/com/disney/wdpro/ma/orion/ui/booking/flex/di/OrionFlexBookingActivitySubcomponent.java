package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowActivity;
import com.disney.wdpro.ma.orion.ui.confirm.di.OrionSelectionConfirmedSubcomponent;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponent;
import com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsFragmentSubcomponent;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponent;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.di.OrionFlexReviewBookingSubcomponent;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.di.OrionFlexBookingRoutingSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowActivity;", "getOrionFlexBookingRoutingSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/di/OrionFlexBookingRoutingSubcomponent$Builder;", "getPartySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "getJAMSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "getFlexReviewBookingSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/di/OrionFlexReviewBookingSubcomponent$Builder;", "getLegalDetailsSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/legal/di/OrionLegalDetailsFragmentSubcomponent$Builder;", "getSelectionConfirmedSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/confirm/di/OrionSelectionConfirmedSubcomponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlexBookingActivitySubcomponent {
    @NotNull
    OrionFlexReviewBookingSubcomponent.Builder getFlexReviewBookingSubComponentBuilder();

    @NotNull
    OrionJamSubcomponent.Builder getJAMSubComponentBuilder();

    @NotNull
    OrionLegalDetailsFragmentSubcomponent.Builder getLegalDetailsSubComponentBuilder();

    @NotNull
    OrionFlexBookingRoutingSubcomponent.Builder getOrionFlexBookingRoutingSubcomponentBuilder();

    @NotNull
    OrionPartySelectionSubcomponent.Builder getPartySubComponentBuilder();

    @NotNull
    OrionSelectionConfirmedSubcomponent.Builder getSelectionConfirmedSubComponentBuilder();

    void inject(@NotNull OrionFlexBookingFlowActivity activity);
}
