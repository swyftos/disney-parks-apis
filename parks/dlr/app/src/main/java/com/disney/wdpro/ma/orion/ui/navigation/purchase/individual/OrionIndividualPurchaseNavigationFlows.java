package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowProvider;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlowProvider;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationPathInfixes;", "<init>", "()V", "OrionIndividualPurchaseHasSeenIntroFlow", "OrionIndividualPurchaseHasNotSeenIntroFlow", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows$OrionIndividualPurchaseHasNotSeenIntroFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows$OrionIndividualPurchaseHasSeenIntroFlow;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionIndividualPurchaseNavigationFlows extends MANavigationPathInfixes implements MANavigationFlowProvider<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows$OrionIndividualPurchaseHasNotSeenIntroFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlowImpl;", "createFirstAction", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionIndividualPurchaseHasNotSeenIntroFlow extends OrionIndividualPurchaseNavigationFlows {

        @NotNull
        public static final OrionIndividualPurchaseHasNotSeenIntroFlow INSTANCE = new OrionIndividualPurchaseHasNotSeenIntroFlow();
        public static final int $stable = 8;

        private OrionIndividualPurchaseHasNotSeenIntroFlow() {
            super(null);
        }

        public /* bridge */ /* synthetic */ MANavigationFlow flow(Function0 function0) {
            return m497flow((Function0<? extends OrionIndividualNavigationScreenAction>) function0);
        }

        @NotNull
        /* JADX INFO: renamed from: flow, reason: collision with other method in class */
        public MANavigationFlowImpl<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> m497flow(@NotNull Function0<? extends OrionIndividualNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.INTRO;
            Object objInvoke = createFirstAction.invoke();
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction.IntroAction");
            OrionNavigationScreenType orionNavigationScreenType2 = OrionNavigationScreenType.INDIVIDUAL_ROUTING;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(orionNavigationScreenType, orionNavigationScreenType2);
            OrionNavigationScreenType orionNavigationScreenType3 = OrionNavigationScreenType.DEAD_END;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(orionNavigationScreenType2, orionNavigationScreenType3);
            OrionNavigationScreenType orionNavigationScreenType4 = OrionNavigationScreenType.CHOOSE_PARTY;
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(orionNavigationScreenType2, orionNavigationScreenType4);
            OrionNavigationScreenType orionNavigationScreenType5 = OrionNavigationScreenType.SELECT_TIME;
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(orionNavigationScreenType2, orionNavigationScreenType5);
            OrionNavigationScreenType orionNavigationScreenType6 = OrionNavigationScreenType.REVIEW_SELECTION;
            MANavigationDirection mANavigationDirectionMoveTo5 = moveTo(orionNavigationScreenType2, orionNavigationScreenType6);
            MANavigationDirection mANavigationDirectionMoveTo6 = moveTo(orionNavigationScreenType4, orionNavigationScreenType5);
            MANavigationDirection mANavigationDirectionMoveTo7 = moveTo(orionNavigationScreenType4, orionNavigationScreenType6);
            OrionNavigationScreenType orionNavigationScreenType7 = OrionNavigationScreenType.JAM;
            return new MANavigationFlowImpl<>(orionNavigationScreenType, (OrionIndividualNavigationScreenAction.IntroAction) objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, mANavigationDirectionMoveTo5, mANavigationDirectionMoveTo6, mANavigationDirectionMoveTo7, moveTo(orionNavigationScreenType5, orionNavigationScreenType7), moveTo(orionNavigationScreenType5, orionNavigationScreenType6), moveTo(orionNavigationScreenType7, orionNavigationScreenType6), moveTo(orionNavigationScreenType6, OrionNavigationScreenType.ONE_CLICK_PURCHASE_ORDER_CONFIRMED), backTo(orionNavigationScreenType3, orionNavigationScreenType), backTo(orionNavigationScreenType5, orionNavigationScreenType4), backTo(orionNavigationScreenType5, orionNavigationScreenType), backTo(orionNavigationScreenType4, orionNavigationScreenType), backTo(orionNavigationScreenType6, orionNavigationScreenType5), backTo(orionNavigationScreenType6, orionNavigationScreenType4), backTo(orionNavigationScreenType6, orionNavigationScreenType)}));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows$OrionIndividualPurchaseHasSeenIntroFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlowImpl;", "createFirstAction", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionIndividualPurchaseHasSeenIntroFlow extends OrionIndividualPurchaseNavigationFlows {

        @NotNull
        public static final OrionIndividualPurchaseHasSeenIntroFlow INSTANCE = new OrionIndividualPurchaseHasSeenIntroFlow();
        public static final int $stable = 8;

        private OrionIndividualPurchaseHasSeenIntroFlow() {
            super(null);
        }

        public /* bridge */ /* synthetic */ MANavigationFlow flow(Function0 function0) {
            return m498flow((Function0<? extends OrionIndividualNavigationScreenAction>) function0);
        }

        @NotNull
        /* JADX INFO: renamed from: flow, reason: collision with other method in class */
        public MANavigationFlowImpl<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> m498flow(@NotNull Function0<? extends OrionIndividualNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.INDIVIDUAL_ROUTING;
            Object objInvoke = createFirstAction.invoke();
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction.EligibilityAction");
            OrionNavigationScreenType orionNavigationScreenType2 = OrionNavigationScreenType.DEAD_END;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(orionNavigationScreenType, orionNavigationScreenType2);
            OrionNavigationScreenType orionNavigationScreenType3 = OrionNavigationScreenType.CHOOSE_PARTY;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(orionNavigationScreenType, orionNavigationScreenType3);
            OrionNavigationScreenType orionNavigationScreenType4 = OrionNavigationScreenType.SELECT_TIME;
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(orionNavigationScreenType, orionNavigationScreenType4);
            OrionNavigationScreenType orionNavigationScreenType5 = OrionNavigationScreenType.REVIEW_SELECTION;
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(orionNavigationScreenType, orionNavigationScreenType5);
            OrionNavigationScreenType orionNavigationScreenType6 = OrionNavigationScreenType.JAM;
            MANavigationDirection mANavigationDirectionMoveTo5 = moveTo(orionNavigationScreenType4, orionNavigationScreenType6);
            MANavigationDirection mANavigationDirectionMoveTo6 = moveTo(orionNavigationScreenType6, orionNavigationScreenType5);
            MANavigationDirection mANavigationDirectionMoveTo7 = moveTo(orionNavigationScreenType4, orionNavigationScreenType5);
            OrionNavigationScreenType orionNavigationScreenType7 = OrionNavigationScreenType.ONE_CLICK_PURCHASE_ORDER_CONFIRMED;
            return new MANavigationFlowImpl<>(orionNavigationScreenType, (OrionIndividualNavigationScreenAction.EligibilityAction) objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, mANavigationDirectionMoveTo5, mANavigationDirectionMoveTo6, mANavigationDirectionMoveTo7, moveTo(orionNavigationScreenType5, orionNavigationScreenType7), moveTo(orionNavigationScreenType3, orionNavigationScreenType4), moveTo(orionNavigationScreenType3, orionNavigationScreenType5), backTo(orionNavigationScreenType2, orionNavigationScreenType), backTo(orionNavigationScreenType3, orionNavigationScreenType), backTo(orionNavigationScreenType4, orionNavigationScreenType), backTo(orionNavigationScreenType5, orionNavigationScreenType), backTo(orionNavigationScreenType5, orionNavigationScreenType4), backTo(orionNavigationScreenType5, orionNavigationScreenType3), backTo(orionNavigationScreenType4, orionNavigationScreenType3), backTo(orionNavigationScreenType7, orionNavigationScreenType)}));
        }
    }

    public /* synthetic */ OrionIndividualPurchaseNavigationFlows(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionIndividualPurchaseNavigationFlows() {
    }
}
