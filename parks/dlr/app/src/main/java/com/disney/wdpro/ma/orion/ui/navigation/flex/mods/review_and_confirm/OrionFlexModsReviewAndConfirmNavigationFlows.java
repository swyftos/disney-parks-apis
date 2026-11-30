package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.support.navigation.MANavigationDirection;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationFlowImpl;
import com.disney.wdpro.ma.support.navigation.MANavigationFlowProvider;
import com.disney.wdpro.ma.support.navigation.MANavigationPathInfixes;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u0001\bB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlows;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowProvider;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlowProvider;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationPathInfixes;", "<init>", "()V", "OrionFlexModsReviewAndConfirmFlow", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlows$OrionFlexModsReviewAndConfirmFlow;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFlexModsReviewAndConfirmNavigationFlows extends MANavigationPathInfixes implements MANavigationFlowProvider<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlows$OrionFlexModsReviewAndConfirmFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlow;", "createFirstAction", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionFlexModsReviewAndConfirmFlow extends OrionFlexModsReviewAndConfirmNavigationFlows {

        @NotNull
        public static final OrionFlexModsReviewAndConfirmFlow INSTANCE = new OrionFlexModsReviewAndConfirmFlow();
        public static final int $stable = 8;

        private OrionFlexModsReviewAndConfirmFlow() {
            super(null);
        }

        @NotNull
        public MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction> flow(@NotNull Function0<? extends OrionFlexModsReviewAndConfirmNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.FLEX_MODS_REVIEW_DETAILS;
            Object objInvoke = createFirstAction.invoke();
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction.GuestReadyToReview");
            OrionNavigationScreenType orionNavigationScreenType2 = OrionNavigationScreenType.FLEX_MODS_SELECTION_CONFIRMED;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(orionNavigationScreenType, orionNavigationScreenType2);
            OrionNavigationScreenType orionNavigationScreenType3 = OrionNavigationScreenType.FLEX_MODS_MODIFY_EXPERIENCE;
            return new MANavigationFlowImpl(orionNavigationScreenType, (OrionFlexModsReviewAndConfirmNavigationScreenAction.GuestReadyToReview) objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, backTo(orionNavigationScreenType, orionNavigationScreenType3), backTo(orionNavigationScreenType2, orionNavigationScreenType3)}));
        }
    }

    public /* synthetic */ OrionFlexModsReviewAndConfirmNavigationFlows(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionFlexModsReviewAndConfirmNavigationFlows() {
    }
}
