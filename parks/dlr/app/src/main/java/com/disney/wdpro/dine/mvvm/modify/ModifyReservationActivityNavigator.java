package com.disney.wdpro.dine.mvvm.modify;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation;
import com.disney.wdpro.dine.mvvm.assistance.KCallForAssistanceFragment;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastFragment;
import com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastNavigator;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceNavigator;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceTypeFragment;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.ViewMenuModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.support.anim.d;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B!\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u0017\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00102\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J)\u0010B\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0010H\u0016¢\u0006\u0004\bD\u0010\u001aJC\u0010J\u001a\u00020\u00102\u0006\u00103\u001a\u0002022\u0006\u0010?\u001a\u0002022\u0006\u0010E\u001a\u0002022\u0006\u0010G\u001a\u00020F2\b\u0010H\u001a\u0004\u0018\u00010\u00152\b\u0010I\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bJ\u0010KJ/\u0010N\u001a\u00020\u00102\u0006\u00103\u001a\u0002022\u0006\u0010?\u001a\u0002022\u0006\u0010L\u001a\u0002022\u0006\u0010M\u001a\u00020FH\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010QR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010R¨\u0006S"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityNavigator;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFlowNavigator;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceNavigator;", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastNavigator;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "callForAssistanceDineReservation", "", "toTimeHasPassedScreen", "(Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;)V", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "", "isFromSeatingArea", "toConfirm", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;Z)V", "exitFlow", "()V", "toAddOns", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "toPartyMix", "isBackPressed", "enableDoubleConfirm", "(Z)Z", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "toConflictResolution", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "conflictExperienceModel", "toExperienceTypeConflict", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "model", "toRestaurantDetail", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;)V", "toCallForAssistance", "Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "viewMenuModel", "toViewMenu", "(Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;)V", "", "facilityId", "toWayFinding", "(Ljava/lang/String;)V", "Lro/x;", "finderItem", "toFindOnMap", "(Lro/x;)V", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderModel", "toNotSoFastScreen", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)V", "", "partySize", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "entryPoint", "toWaitTime", "(Lro/x;Ljava/lang/Integer;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;)V", "toLogIn", "selectedCalendar", "Lcom/disney/wdpro/dine/model/DineTime;", "selectedSearchTime", "isSignLanguageRequested", "isWheelchairRequested", "toAvailableTimes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "calendarString", DineCrashHelper.DINE_RESERVATION_TIME, "toDinnerShowLanding", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyReservationActivityNavigator implements ModifyReservationFlowNavigator, RestaurantDetailNavigator, ConflictResolutionNavigator, ConflictExperienceNavigator, AddOnNotSoFastNavigator {

    @NotNull
    private final Context context;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @Inject
    public ModifyReservationActivityNavigator(@NotNull Context context, @NotNull NavigatorProvider navigatorProvider, @NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
        this.dineConfiguration = dineConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableDoubleConfirm$lambda$0(ModifyReservationActivityNavigator modifyReservationActivityNavigator) {
        c navigator = modifyReservationActivityNavigator.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.d();
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public boolean enableDoubleConfirm(boolean isBackPressed) {
        c navigator = this.navigatorProvider.getNavigator();
        Activity activityH = navigator != null ? navigator.h() : null;
        ModifyReservationFlowActivity modifyReservationFlowActivity = activityH instanceof ModifyReservationFlowActivity ? (ModifyReservationFlowActivity) activityH : null;
        if (modifyReservationFlowActivity == null) {
            return true;
        }
        modifyReservationFlowActivity.displayCustomConfirmPanel(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.a
            public final Object invoke() {
                return ModifyReservationActivityNavigator.enableDoubleConfirm$lambda$0(this.a);
            }
        });
        return true;
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void exitFlow() {
        this.navigatorProvider.finishNavigatorActivity();
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void toAddOns(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toAvailableTimes(@NotNull String facilityId, @NotNull String partySize, @NotNull String selectedCalendar, @NotNull DineTime selectedSearchTime, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        Intrinsics.checkNotNullParameter(selectedCalendar, "selectedCalendar");
        Intrinsics.checkNotNullParameter(selectedSearchTime, "selectedSearchTime");
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toCallForAssistance() {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new FragmentNavigationEntry.b(KCallForAssistanceFragment.INSTANCE.newInstance(2)).m().l().k());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void toConfirm(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "conflictResolutionModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new FragmentNavigationEntry.b(ConflictResolutionFragment.Companion.newInstance$default(ConflictResolutionFragment.INSTANCE, conflictResolutionModel, false, 2, null)).withAnimations(new e()).k());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toDinnerShowLanding(@NotNull String facilityId, @NotNull String partySize, @NotNull String calendarString, @NotNull DineTime time) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        Intrinsics.checkNotNullParameter(calendarString, "calendarString");
        Intrinsics.checkNotNullParameter(time, DineCrashHelper.DINE_RESERVATION_TIME);
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toExperienceTypeConflict(@NotNull ConflictExperienceModel conflictExperienceModel) {
        Intrinsics.checkNotNullParameter(conflictExperienceModel, "conflictExperienceModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(ConflictExperienceTypeFragment.INSTANCE.newInstance(conflictExperienceModel)).withAnimations(new e()).navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toFindOnMap(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(v0.newInstance(finderItem, false)).withTitle(finderItem.getName()).withAnimations(new e()).navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toLogIn() {
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toNotSoFastScreen(@NotNull CreateDineOrderModel createDineOrderModel) {
        Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(AddOnNotSoFastFragment.INSTANCE.createInstance(createDineOrderModel)).withAnimations(new e()).navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void toPartyMix(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator
    public void toRestaurantDetail(@NotNull RestaurantDetailModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(RestaurantDetailFragment.INSTANCE.createNavigationEntry(model));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator
    public void toTimeHasPassedScreen(@NotNull CallForAssistanceDineReservation callForAssistanceDineReservation) {
        Intrinsics.checkNotNullParameter(callForAssistanceDineReservation, "callForAssistanceDineReservation");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(KCallForAssistanceFragment.INSTANCE.newInstance(0, callForAssistanceDineReservation)).l().withAnimations(new e()).m().navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toViewMenu(@NotNull ViewMenuModel viewMenuModel) {
        Intrinsics.checkNotNullParameter(viewMenuModel, "viewMenuModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(ContextUtils.getDeeplinkToMenuList(this.context, viewMenuModel.getFacilityId()));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toWaitTime(@NotNull x finderItem, @Nullable Integer partySize, @NotNull WalkUpListActivity.WaitTimeEntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toWayFinding(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        c navigator = this.navigatorProvider.getNavigator();
        DineConfiguration.Navigation navigation = this.dineConfiguration.getNavigation();
        Intent wayFindingIntent = navigation != null ? navigation.getWayFindingIntent(this.context, facilityId) : null;
        if (navigator == null || wayFindingIntent == null) {
            return;
        }
        navigator.w(wayFindingIntent).withAnimations(new d()).navigate();
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(ModifyConfirmFragment.INSTANCE.createInstance(dineConfirmModel)).withAnimations(new e()).navigate();
        }
    }
}
