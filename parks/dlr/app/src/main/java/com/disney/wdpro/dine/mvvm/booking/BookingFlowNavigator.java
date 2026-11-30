package com.disney.wdpro.dine.mvvm.booking;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.assistance.KCallForAssistanceFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivity;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSession;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.ViewMenuModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001RB1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u0012JC\u0010*\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\u00192\b\u0010)\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b*\u0010+J/\u0010,\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010\u0012J\u0017\u00101\u001a\u00020\u00102\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J)\u0010>\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092\b\u0010$\u001a\u0004\u0018\u00010;2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00102\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00192\u0006\u0010B\u001a\u00020\u0019H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00102\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00102\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010PR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010Q¨\u0006S"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/BookingFlowNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchNavigateActions;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "confirmSessionProvider", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "", "exitFlow", "()V", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "toAddOns", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "toPartyMix", "toConfirm", "", "isFromSeatingArea", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;Z)V", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "toConflictResolution", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "navigateBackToBeginning", "toLogIn", "", "facilityId", "partySize", "selectedCalendar", "Lcom/disney/wdpro/dine/model/DineTime;", "selectedSearchTime", "isSignLanguageRequested", "isWheelchairRequested", "toAvailableTimes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toDinnerShowLanding", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;)V", "toCallForAssistance", "Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "viewMenuModel", "toViewMenu", "(Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;)V", "toWayFinding", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "restaurantDetailModel", "toRestaurantDetail", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;)V", "Lro/x;", "finderItem", "", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "entryPoint", "toWaitTime", "(Lro/x;Ljava/lang/Integer;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;)V", "toFindOnMap", "(Lro/x;)V", "isBackPressed", "enableDoubleConfirm", "(Z)Z", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "conflictExperienceModel", "toExperienceTypeConflict", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;)V", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderModel", "toNotSoFastScreen", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BookingFlowNavigator implements SearchNavigateActions, ConflictResolutionNavigator, RestaurantDetailNavigator {
    public static final int BACK_TO_SEARCH_REQUEST_CODE = 1110;
    public static final int REQUEST_CODE_LOCATION_PERMISSION = 1000;

    @NotNull
    private final ConfirmSessionProvider confirmSessionProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @NotNull
    private final ProfileConfiguration profileConfiguration;

    @Inject
    public BookingFlowNavigator(@NotNull Context context, @NotNull NavigatorProvider navigatorProvider, @NotNull ConfirmSessionProvider confirmSessionProvider, @NotNull DineConfiguration dineConfiguration, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(confirmSessionProvider, "confirmSessionProvider");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
        this.confirmSessionProvider = confirmSessionProvider;
        this.dineConfiguration = dineConfiguration;
        this.profileConfiguration = profileConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableDoubleConfirm$lambda$0(BookingFlowNavigator bookingFlowNavigator) {
        bookingFlowNavigator.navigateBackToBeginning();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit enableDoubleConfirm$lambda$1(Activity activity) {
        ((BookingConfirmActivity) activity).finishNavigatorActivity();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public boolean enableDoubleConfirm(boolean isBackPressed) {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        final Activity activityH = navigator != null ? navigator.h() : 0;
        if (activityH instanceof DineSearchActivity) {
            ((DineSearchActivity) activityH).displayCustomConfirmPanel(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.a
                public final Object invoke() {
                    return BookingFlowNavigator.enableDoubleConfirm$lambda$0(this.a);
                }
            });
            return true;
        }
        if (isBackPressed || !(activityH instanceof BookingConfirmActivity)) {
            return false;
        }
        ((BookingConfirmActivity) activityH).displayCustomConfirmPanel(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.b
            public final Object invoke() {
                return BookingFlowNavigator.enableDoubleConfirm$lambda$1(activityH);
            }
        });
        return true;
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void exitFlow() {
        this.navigatorProvider.finishNavigatorActivity();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions
    public void navigateBackToBeginning() {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.d();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void toAddOns(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.d();
        }
        ConfirmSession confirmSession = this.confirmSessionProvider.getConfirmSession();
        confirmSession.setDineConfirmModel(dineConfirmModel);
        confirmSession.initAvailableAddOnMapAndProductPriceMap();
        com.disney.wdpro.aligator.c navigator2 = this.navigatorProvider.getNavigator();
        if (navigator2 != null) {
            navigator2.o(AddOnFragment.INSTANCE.createNavigationEntry(true, false, true));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toAvailableTimes(@NotNull String facilityId, @NotNull String partySize, @NotNull String selectedCalendar, @NotNull DineTime selectedSearchTime, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        Intrinsics.checkNotNullParameter(selectedCalendar, "selectedCalendar");
        Intrinsics.checkNotNullParameter(selectedSearchTime, "selectedSearchTime");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            DineSearchActivity.Companion companion = DineSearchActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            Boolean bool = Boolean.TRUE;
            navigator.o(new IntentNavigationEntry.b(DineSearchActivity.Companion.createIntent$default(companion, activityH, facilityId, partySize, selectedCalendar, null, selectedSearchTime, bool, bool, bool, isSignLanguageRequested, isWheelchairRequested, 16, null)).v(BACK_TO_SEARCH_REQUEST_CODE).m());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toCallForAssistance() {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new FragmentNavigationEntry.b(KCallForAssistanceFragment.INSTANCE.newInstance(2)).m().l().k());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void toConfirm(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.d();
        }
        ConfirmSession confirmSession = this.confirmSessionProvider.getConfirmSession();
        confirmSession.setDineConfirmModel(dineConfirmModel);
        confirmSession.initAvailableAddOnMapAndProductPriceMap();
        com.disney.wdpro.aligator.c navigator2 = this.navigatorProvider.getNavigator();
        if (navigator2 != null) {
            navigator2.o(BookingConfirmFragment.INSTANCE.createNavigationEntry(true, false));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "conflictResolutionModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new FragmentNavigationEntry.b(ConflictResolutionFragment.Companion.newInstance$default(ConflictResolutionFragment.INSTANCE, conflictResolutionModel, false, 2, null)).withAnimations(new com.disney.wdpro.support.anim.e()).k());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toDinnerShowLanding(@NotNull String facilityId, @NotNull String partySize, @NotNull String selectedCalendar, @NotNull DineTime selectedSearchTime) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        Intrinsics.checkNotNullParameter(selectedCalendar, "selectedCalendar");
        Intrinsics.checkNotNullParameter(selectedSearchTime, "selectedSearchTime");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            DineSearchActivity.Companion companion = DineSearchActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            Boolean bool = Boolean.TRUE;
            navigator.o(new IntentNavigationEntry.b(DineSearchActivity.Companion.createIntent$default(companion, activityH, facilityId, partySize, selectedCalendar, null, selectedSearchTime, bool, Boolean.FALSE, bool, null, null, 1552, null)).v(BACK_TO_SEARCH_REQUEST_CODE).m());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toExperienceTypeConflict(@NotNull ConflictExperienceModel conflictExperienceModel) {
        Intrinsics.checkNotNullParameter(conflictExperienceModel, "conflictExperienceModel");
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toFindOnMap(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(v0.newInstance(finderItem, false)).withTitle(finderItem.getName()).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toLogIn() {
        final com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this.context).withAnimations(new com.disney.wdpro.support.anim.d()).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.dine.mvvm.booking.BookingFlowNavigator$toLogIn$1$navigationEntry$1
                public boolean onCancel() {
                    Activity activityH = navigator.h();
                    if (activityH == null) {
                        return true;
                    }
                    activityH.finish();
                    return true;
                }

                public boolean onError() {
                    Activity activityH = navigator.h();
                    if (activityH == null) {
                        return true;
                    }
                    activityH.finish();
                    return true;
                }

                public /* bridge */ boolean onSuccess() {
                    return super.onSuccess();
                }
            }).build());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toNotSoFastScreen(@NotNull CreateDineOrderModel createDineOrderModel) {
        Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator
    public void toPartyMix(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.d();
        }
        ConfirmSession confirmSession = this.confirmSessionProvider.getConfirmSession();
        confirmSession.setDineConfirmModel(dineConfirmModel);
        confirmSession.initAvailableAddOnMapAndProductPriceMap();
        com.disney.wdpro.aligator.c navigator2 = this.navigatorProvider.getNavigator();
        if (navigator2 != null) {
            navigator2.o(PartyMixFragment.INSTANCE.createNavigationEntry(true, false, true));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions
    public void toRestaurantDetail(@NotNull RestaurantDetailModel restaurantDetailModel) {
        Intrinsics.checkNotNullParameter(restaurantDetailModel, "restaurantDetailModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(RestaurantDetailFragment.INSTANCE.createNavigationEntry(restaurantDetailModel));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toViewMenu(@NotNull ViewMenuModel viewMenuModel) {
        Intrinsics.checkNotNullParameter(viewMenuModel, "viewMenuModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(ContextUtils.getDeeplinkToMenuList(this.context, viewMenuModel.getFacilityId()));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toWaitTime(@NotNull x finderItem, @Nullable Integer partySize, @NotNull WalkUpListActivity.WaitTimeEntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            WalkUpListActivity.Companion companion = WalkUpListActivity.Companion;
            Context context = this.context;
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            navigator.o(WalkUpListActivity.Companion.newNavigationEntry$default(companion, context, id, (Integer) null, (CheckInSession) null, (String) null, WalkUpListActivity.WaitTimeEntryPoint.SEARCH, 28, (Object) null));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toWayFinding(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        DineConfiguration.Navigation navigation = this.dineConfiguration.getNavigation();
        Intent wayFindingIntent = navigation != null ? navigation.getWayFindingIntent(this.context, facilityId) : null;
        if (navigator == null || wayFindingIntent == null) {
            return;
        }
        navigator.w(wayFindingIntent).withAnimations(new com.disney.wdpro.support.anim.d()).navigate();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions, com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator, com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator
    public void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            BookingConfirmActivity.Companion companion = BookingConfirmActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            navigator.o(new IntentNavigationEntry.b(companion.createIntent(activityH, dineConfirmModel, isFromSeatingArea)).v(BACK_TO_SEARCH_REQUEST_CODE).m());
        }
    }
}
