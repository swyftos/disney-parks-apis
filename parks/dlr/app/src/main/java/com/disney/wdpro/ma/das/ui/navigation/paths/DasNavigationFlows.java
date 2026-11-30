package com.disney.wdpro.ma.das.ui.navigation.paths;

import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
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
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowProvider;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlowProvider;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationPathInfixes;", "<init>", "()V", "DasNavigationSelectPrimaryGuestFlow", "DasNavigationHasPrimaryGuestFlow", "Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows$DasNavigationHasPrimaryGuestFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows$DasNavigationSelectPrimaryGuestFlow;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class DasNavigationFlows extends MANavigationPathInfixes implements MANavigationFlowProvider<DasNavigationScreenType, DasNavigationScreenAction> {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows$DasNavigationHasPrimaryGuestFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlowImpl;", "createFirstAction", "Lkotlin/Function0;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class DasNavigationHasPrimaryGuestFlow extends DasNavigationFlows {

        @NotNull
        public static final DasNavigationHasPrimaryGuestFlow INSTANCE = new DasNavigationHasPrimaryGuestFlow();
        public static final int $stable = 8;

        private DasNavigationHasPrimaryGuestFlow() {
            super(null);
        }

        public /* bridge */ /* synthetic */ MANavigationFlow flow(Function0 function0) {
            return m187flow((Function0<? extends DasNavigationScreenAction>) function0);
        }

        @NotNull
        /* JADX INFO: renamed from: flow, reason: collision with other method in class */
        public MANavigationFlowImpl<DasNavigationScreenType, DasNavigationScreenAction> m187flow(@NotNull Function0<? extends DasNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            DasNavigationScreenType dasNavigationScreenType = DasNavigationScreenType.CREATE_PARTY;
            Object objInvoke = createFirstAction.invoke();
            DasNavigationScreenType dasNavigationScreenType2 = DasNavigationScreenType.REVIEW_AND_CONFIRM;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(dasNavigationScreenType, dasNavigationScreenType2);
            DasNavigationScreenType dasNavigationScreenType3 = DasNavigationScreenType.JAM;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(dasNavigationScreenType, dasNavigationScreenType3);
            DasNavigationScreenType dasNavigationScreenType4 = DasNavigationScreenType.SELECT_PRIMARY;
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(dasNavigationScreenType, dasNavigationScreenType4);
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(dasNavigationScreenType4, dasNavigationScreenType);
            MANavigationDirection mANavigationDirectionMoveTo5 = moveTo(dasNavigationScreenType3, dasNavigationScreenType2);
            DasNavigationScreenType dasNavigationScreenType5 = DasNavigationScreenType.IMPORTANT_DETAILS;
            return new MANavigationFlowImpl<>(dasNavigationScreenType, objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, mANavigationDirectionMoveTo5, moveTo(dasNavigationScreenType2, dasNavigationScreenType5), backTo(dasNavigationScreenType5, dasNavigationScreenType2), backTo(dasNavigationScreenType2, dasNavigationScreenType), backTo(dasNavigationScreenType3, dasNavigationScreenType)}));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows$DasNavigationSelectPrimaryGuestFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/paths/DasNavigationFlows;", "<init>", "()V", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlowImpl;", "createFirstAction", "Lkotlin/Function0;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class DasNavigationSelectPrimaryGuestFlow extends DasNavigationFlows {

        @NotNull
        public static final DasNavigationSelectPrimaryGuestFlow INSTANCE = new DasNavigationSelectPrimaryGuestFlow();
        public static final int $stable = 8;

        private DasNavigationSelectPrimaryGuestFlow() {
            super(null);
        }

        public /* bridge */ /* synthetic */ MANavigationFlow flow(Function0 function0) {
            return m188flow((Function0<? extends DasNavigationScreenAction>) function0);
        }

        @NotNull
        /* JADX INFO: renamed from: flow, reason: collision with other method in class */
        public MANavigationFlowImpl<DasNavigationScreenType, DasNavigationScreenAction> m188flow(@NotNull Function0<? extends DasNavigationScreenAction> createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            DasNavigationScreenType dasNavigationScreenType = DasNavigationScreenType.SELECT_PRIMARY;
            Object objInvoke = createFirstAction.invoke();
            DasNavigationScreenType dasNavigationScreenType2 = DasNavigationScreenType.CREATE_PARTY;
            MANavigationDirection mANavigationDirectionMoveTo = moveTo(dasNavigationScreenType, dasNavigationScreenType2);
            DasNavigationScreenType dasNavigationScreenType3 = DasNavigationScreenType.REVIEW_AND_CONFIRM;
            MANavigationDirection mANavigationDirectionMoveTo2 = moveTo(dasNavigationScreenType2, dasNavigationScreenType3);
            DasNavigationScreenType dasNavigationScreenType4 = DasNavigationScreenType.JAM;
            MANavigationDirection mANavigationDirectionMoveTo3 = moveTo(dasNavigationScreenType2, dasNavigationScreenType4);
            MANavigationDirection mANavigationDirectionMoveTo4 = moveTo(dasNavigationScreenType4, dasNavigationScreenType3);
            DasNavigationScreenType dasNavigationScreenType5 = DasNavigationScreenType.IMPORTANT_DETAILS;
            return new MANavigationFlowImpl<>(dasNavigationScreenType, objInvoke, SetsKt.setOf(new MANavigationDirection[]{mANavigationDirectionMoveTo, mANavigationDirectionMoveTo2, mANavigationDirectionMoveTo3, mANavigationDirectionMoveTo4, moveTo(dasNavigationScreenType3, dasNavigationScreenType5), backTo(dasNavigationScreenType5, dasNavigationScreenType3), backTo(dasNavigationScreenType3, dasNavigationScreenType2), backTo(dasNavigationScreenType2, dasNavigationScreenType), backTo(dasNavigationScreenType4, dasNavigationScreenType2)}));
        }
    }

    public /* synthetic */ DasNavigationFlows(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DasNavigationFlows() {
    }
}
