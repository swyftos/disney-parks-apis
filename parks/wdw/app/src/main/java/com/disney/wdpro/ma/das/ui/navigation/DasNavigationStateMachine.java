package com.disney.wdpro.ma.das.ui.navigation;

import com.disney.wdpro.ma.das.ui.booking.jam.DasJamFragment;
import com.disney.wdpro.ma.das.ui.booking.legal.DasLegalFragment;
import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import com.disney.wdpro.ma.das.ui.navigation.states.DasCreatePartyFragmentState;
import com.disney.wdpro.ma.das.ui.navigation.states.DasImportantDetailsState;
import com.disney.wdpro.ma.das.ui.navigation.states.DasJamFragmentState;
import com.disney.wdpro.ma.das.ui.navigation.states.DasReviewConfirmFragmentState;
import com.disney.wdpro.ma.das.ui.navigation.states.DasSelectPrimaryFragmentState;
import com.disney.wdpro.ma.support.navigation.MANavigationDirection;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\bj\u0002`\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\bj\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "listener", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "navFlow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "<init>", "(Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "classToScreenTypeMap", _UrlKt.FRAGMENT_ENCODE_SET, "Ljava/lang/Class;", "getClassToScreenTypeMap", "()Ljava/util/Map;", "navigationPath", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "getNavigationPath", "()Ljava/util/Set;", "reduceAction", "action", "actionModifiers", _UrlKt.FRAGMENT_ENCODE_SET, "transformActionToState", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasNavigationStateMachine extends MANavigationStateMachine<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<?>, DasNavigationScreenType> classToScreenTypeMap;

    @NotNull
    private final MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> navFlow;

    @NotNull
    private final Set<MANavigationDirection<DasNavigationScreenType, DasNavigationScreenType>> navigationPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DasNavigationStateMachine(@NotNull MANavigationStateMachine.MANavigationListener<DasNavigationScreenType> mANavigationListener, @NotNull MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> mANavigationFlow) {
        super(mANavigationListener);
        Intrinsics.checkNotNullParameter(mANavigationListener, "listener");
        Intrinsics.checkNotNullParameter(mANavigationFlow, "navFlow");
        this.navFlow = mANavigationFlow;
        this.classToScreenTypeMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(DasPrimarySelectionFragment.class, DasNavigationScreenType.SELECT_PRIMARY), TuplesKt.to(DasBookingPartyFragment.class, DasNavigationScreenType.CREATE_PARTY), TuplesKt.to(DasJamFragment.class, DasNavigationScreenType.JAM), TuplesKt.to(DasReviewConfirmFragment.class, DasNavigationScreenType.REVIEW_AND_CONFIRM), TuplesKt.to(DasLegalFragment.class, DasNavigationScreenType.IMPORTANT_DETAILS)});
        this.navigationPath = mANavigationFlow.getPath();
    }

    @NotNull
    public Map<Class<?>, DasNavigationScreenType> getClassToScreenTypeMap() {
        return this.classToScreenTypeMap;
    }

    @NotNull
    public Set<MANavigationDirection<DasNavigationScreenType, DasNavigationScreenType>> getNavigationPath() {
        return this.navigationPath;
    }

    @NotNull
    public DasNavigationScreenAction reduceAction(@NotNull DasNavigationScreenAction action, @NotNull List<? extends DasScreenActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        return action;
    }

    public /* bridge */ /* synthetic */ Object reduceAction(Object obj, List list) {
        return reduceAction((DasNavigationScreenAction) obj, (List<? extends DasScreenActionModifier>) list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public MANavigationState<DasNavigationScreenType> transformActionToState(@NotNull DasNavigationScreenAction action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof DasNavigationScreenAction.SelectPrimaryGuestAction) {
            DasNavigationScreenAction.SelectPrimaryGuestAction selectPrimaryGuestAction = (DasNavigationScreenAction.SelectPrimaryGuestAction) action;
            return new DasSelectPrimaryFragmentState(selectPrimaryGuestAction.getNavData(), selectPrimaryGuestAction.getWithAnimation());
        }
        if (action instanceof DasNavigationScreenAction.CreatePartyAction) {
            DasNavigationScreenAction.CreatePartyAction createPartyAction = (DasNavigationScreenAction.CreatePartyAction) action;
            return new DasCreatePartyFragmentState(createPartyAction.getNavData(), createPartyAction.getWithAnimation());
        }
        if (action instanceof DasNavigationScreenAction.JamAction) {
            return new DasJamFragmentState(((DasNavigationScreenAction.JamAction) action).getNavData());
        }
        if (action instanceof DasNavigationScreenAction.ReviewAndConfirmAction) {
            return new DasReviewConfirmFragmentState(((DasNavigationScreenAction.ReviewAndConfirmAction) action).getNavData());
        }
        if (action instanceof DasNavigationScreenAction.ImportantDetailsAction) {
            return new DasImportantDetailsState();
        }
        throw new NoWhenBranchMatchedException();
    }
}
