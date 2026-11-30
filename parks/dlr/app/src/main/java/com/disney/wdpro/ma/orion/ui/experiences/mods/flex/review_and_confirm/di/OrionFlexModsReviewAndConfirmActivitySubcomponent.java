package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsSubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmActivity;", "flexModsReviewBookingSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/di/OrionFlexModsReviewDetailsSubcomponent$Builder;", "getFlexModsReviewBookingSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/di/OrionFlexModsReviewDetailsSubcomponent$Builder;", "flexModsSelectionConfirmedSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/di/OrionFlexModsSelectionConfirmedSubcomponent$Builder;", "getFlexModsSelectionConfirmedSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/di/OrionFlexModsSelectionConfirmedSubcomponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlexModsReviewAndConfirmActivitySubcomponent {
    @NotNull
    OrionFlexModsReviewDetailsSubcomponent.Builder getFlexModsReviewBookingSubcomponentBuilder();

    @NotNull
    OrionFlexModsSelectionConfirmedSubcomponent.Builder getFlexModsSelectionConfirmedSubcomponentBuilder();

    void inject(@NotNull OrionFlexModsReviewAndConfirmActivity activity);
}
