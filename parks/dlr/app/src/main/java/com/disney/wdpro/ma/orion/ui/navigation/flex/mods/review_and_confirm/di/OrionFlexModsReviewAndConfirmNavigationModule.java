package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.navigation.OrionFlexModsReviewAndConfirmNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J6\u0010\u0006\u001a\u00020\u00072,\u0010\b\u001a(\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\tj\u0002`\u0010H\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/di/OrionFlexModsReviewAndConfirmNavigationModule;", "", "<init>", "()V", "providesOrionNavigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/di/OrionFlexModsReviewAndConfirmNavigationMachineProvider;", "providesOrionModifyExperienceNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/navigation/OrionFlexModsReviewAndConfirmNavOutputs;", "orionGraphActionController", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmGraphActionController;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsReviewAndConfirmNavigationModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionFlexModsReviewAndConfirmNavOutputs providesOrionModifyExperienceNavOutputs(@NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>> orionGraphActionController) {
        Intrinsics.checkNotNullParameter(orionGraphActionController, "orionGraphActionController");
        return new OrionFlexModsReviewAndConfirmNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.di.OrionFlexModsReviewAndConfirmNavigationModule.providesOrionModifyExperienceNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.navigation.OrionFlexModsReviewAndConfirmNavOutputs
            public void navigateToConfirmation(OrionFlexModsReviewAndConfirmNavigationScreenAction.SelectionIsConfirmed config) {
                Intrinsics.checkNotNullParameter(config, "config");
                MAGraphActionController.handleAction$default(orionGraphActionController, AnonymousClass1.class, config, (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionFlexModsReviewAndConfirmNavigationMachineProvider providesOrionNavigationMachineProvider() {
        return new OrionFlexModsReviewAndConfirmNavigationMachineProvider();
    }
}
