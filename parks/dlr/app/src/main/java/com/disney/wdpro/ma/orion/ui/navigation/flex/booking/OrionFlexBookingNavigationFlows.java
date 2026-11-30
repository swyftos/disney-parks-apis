package com.disney.wdpro.ma.orion.ui.navigation.flex.booking;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u0001\bB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlows;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowProvider;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlowProvider;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationPathInfixes;", "<init>", "()V", "OrionFlexBookingFlow", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlows$OrionFlexBookingFlow;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFlexBookingNavigationFlows extends MANavigationPathInfixes implements MANavigationFlowProvider<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlows$OrionFlexBookingFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlow;", "createFirstAction", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionFlexBookingFlow extends OrionFlexBookingNavigationFlows {

        @NotNull
        public static final OrionFlexBookingFlow INSTANCE = new OrionFlexBookingFlow();
        public static final int $stable = 8;

        private OrionFlexBookingFlow() {
            super(null);
        }

        @NotNull
        public MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> flow(@NotNull Function0<? extends OrionFlexBookingNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            OrionNavigationScreenType orionNavigationScreenType = OrionNavigationScreenType.FLEX_ROUTING;
            Object objInvoke = createFirstAction.invoke();
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction.RoutingAction");
            OrionNavigationScreenType orionNavigationScreenType2 = OrionNavigationScreenType.CHOOSE_PARTY;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(orionNavigationScreenType, orionNavigationScreenType2);
            OrionNavigationScreenType orionNavigationScreenType3 = OrionNavigationScreenType.REVIEW_SELECTION;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(orionNavigationScreenType, orionNavigationScreenType3);
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(orionNavigationScreenType, OrionNavigationScreenType.JAM);
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(orionNavigationScreenType2, orionNavigationScreenType3);
            OrionNavigationScreenType orionNavigationScreenType4 = OrionNavigationScreenType.SELECTION_CONFIRMED;
            return new MANavigationFlowImpl(orionNavigationScreenType, (OrionFlexBookingNavigationScreenAction.RoutingAction) objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, moveTo(orionNavigationScreenType3, orionNavigationScreenType4), backTo(orionNavigationScreenType2, orionNavigationScreenType), backTo(orionNavigationScreenType3, orionNavigationScreenType2), backTo(orionNavigationScreenType4, orionNavigationScreenType)}));
        }
    }

    public /* synthetic */ OrionFlexBookingNavigationFlows(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionFlexBookingNavigationFlows() {
    }
}
