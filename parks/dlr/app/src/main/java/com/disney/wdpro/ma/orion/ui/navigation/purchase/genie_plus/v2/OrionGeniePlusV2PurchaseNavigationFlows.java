package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowProvider;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlowProvider;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationPathInfixes;", "<init>", "()V", "OrionGeniePlusV2PurchaseFlowWithoutIntro", "OrionGeniePlusV2PurchaseFlowWithIntro", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows$OrionGeniePlusV2PurchaseFlowWithIntro;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows$OrionGeniePlusV2PurchaseFlowWithoutIntro;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionGeniePlusV2PurchaseNavigationFlows extends MANavigationPathInfixes implements MANavigationFlowProvider<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows$OrionGeniePlusV2PurchaseFlowWithIntro;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlowImpl;", "createFirstAction", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionGeniePlusV2PurchaseFlowWithIntro extends OrionGeniePlusV2PurchaseNavigationFlows {

        @NotNull
        public static final OrionGeniePlusV2PurchaseFlowWithIntro INSTANCE = new OrionGeniePlusV2PurchaseFlowWithIntro();
        public static final int $stable = 8;

        private OrionGeniePlusV2PurchaseFlowWithIntro() {
            super(null);
        }

        public /* bridge */ /* synthetic */ MANavigationFlow flow(Function0 function0) {
            return m489flow((Function0<? extends OrionGeniePlusV2PurchaseNavigationScreenAction>) function0);
        }

        @NotNull
        /* JADX INFO: renamed from: flow, reason: collision with other method in class */
        public MANavigationFlowImpl<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction> m489flow(@NotNull Function0<? extends OrionGeniePlusV2PurchaseNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.GENIE_PLUS_INTRO_V2;
            Object objInvoke = createFirstAction.invoke();
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction.GeniePlusV2Intro");
            OrionNavigationScreenType orionNavigationScreenType2 = OrionNavigationScreenType.GENIE_PLUS_PURCHASE_ROUTING_V2;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(orionNavigationScreenType, orionNavigationScreenType2);
            OrionNavigationScreenType orionNavigationScreenType3 = OrionNavigationScreenType.DEAD_END_V2;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(orionNavigationScreenType2, orionNavigationScreenType3);
            OrionNavigationScreenType orionNavigationScreenType4 = OrionNavigationScreenType.GENIE_PLUS_PRODUCT_SELECTION_V2;
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(orionNavigationScreenType2, orionNavigationScreenType4);
            OrionNavigationScreenType orionNavigationScreenType5 = OrionNavigationScreenType.GENIE_PLUS_CONFIRM_PARTY_V2;
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(orionNavigationScreenType2, orionNavigationScreenType5);
            MANavigationDirection mANavigationDirectionMoveTo5 = moveTo(orionNavigationScreenType4, orionNavigationScreenType5);
            OrionNavigationScreenType orionNavigationScreenType6 = OrionNavigationScreenType.GENIE_PLUS_REVIEW_DETAILS_V2;
            return new MANavigationFlowImpl<>(orionNavigationScreenType, (OrionGeniePlusV2PurchaseNavigationScreenAction.GeniePlusV2Intro) objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, mANavigationDirectionMoveTo5, moveTo(orionNavigationScreenType5, orionNavigationScreenType6), moveTo(orionNavigationScreenType6, orionNavigationScreenType), moveTo(orionNavigationScreenType6, orionNavigationScreenType2), backTo(orionNavigationScreenType3, orionNavigationScreenType), backTo(orionNavigationScreenType5, orionNavigationScreenType4), backTo(orionNavigationScreenType5, orionNavigationScreenType), backTo(orionNavigationScreenType5, orionNavigationScreenType6), backTo(orionNavigationScreenType4, orionNavigationScreenType), backTo(orionNavigationScreenType4, orionNavigationScreenType6), backTo(orionNavigationScreenType, orionNavigationScreenType6)}));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows$OrionGeniePlusV2PurchaseFlowWithoutIntro;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlowImpl;", "createFirstAction", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionGeniePlusV2PurchaseFlowWithoutIntro extends OrionGeniePlusV2PurchaseNavigationFlows {

        @NotNull
        public static final OrionGeniePlusV2PurchaseFlowWithoutIntro INSTANCE = new OrionGeniePlusV2PurchaseFlowWithoutIntro();
        public static final int $stable = 8;

        private OrionGeniePlusV2PurchaseFlowWithoutIntro() {
            super(null);
        }

        public /* bridge */ /* synthetic */ MANavigationFlow flow(Function0 function0) {
            return m490flow((Function0<? extends OrionGeniePlusV2PurchaseNavigationScreenAction>) function0);
        }

        @NotNull
        /* JADX INFO: renamed from: flow, reason: collision with other method in class */
        public MANavigationFlowImpl<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction> m490flow(@NotNull Function0<? extends OrionGeniePlusV2PurchaseNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.GENIE_PLUS_PURCHASE_ROUTING_V2;
            Object objInvoke = createFirstAction.invoke();
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction.ViewedIntroAction");
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(orionNavigationScreenType, OrionNavigationScreenType.DEAD_END_V2);
            OrionNavigationScreenType orionNavigationScreenType2 = OrionNavigationScreenType.GENIE_PLUS_PRODUCT_SELECTION_V2;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(orionNavigationScreenType, orionNavigationScreenType2);
            OrionNavigationScreenType orionNavigationScreenType3 = OrionNavigationScreenType.GENIE_PLUS_CONFIRM_PARTY_V2;
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(orionNavigationScreenType, orionNavigationScreenType3);
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(orionNavigationScreenType2, orionNavigationScreenType3);
            OrionNavigationScreenType orionNavigationScreenType4 = OrionNavigationScreenType.GENIE_PLUS_REVIEW_DETAILS_V2;
            return new MANavigationFlowImpl<>(orionNavigationScreenType, (OrionGeniePlusV2PurchaseNavigationScreenAction.ViewedIntroAction) objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, moveTo(orionNavigationScreenType3, orionNavigationScreenType4), moveTo(orionNavigationScreenType4, orionNavigationScreenType), backTo(orionNavigationScreenType3, orionNavigationScreenType4), backTo(orionNavigationScreenType2, orionNavigationScreenType4), backTo(orionNavigationScreenType3, orionNavigationScreenType2)}));
        }
    }

    public /* synthetic */ OrionGeniePlusV2PurchaseNavigationFlows(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionGeniePlusV2PurchaseNavigationFlows() {
    }
}
