package com.disney.wdpro.dinecheckin.precheckin.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.precheckin.common.model.LocationServicesFlowEntryPoint;
import com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingFragmentDirections;
import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragmentDirections;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.fnb.commons.Activities.FnBFinderDetailsActivity;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import jm.f;
import jm.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.m1;
import u8.n0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0016\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010 R\"\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00040\u00040#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u0004\u0018\u00010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u00020**\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInNavigator;", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;", "activity", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;)V", "", "isLocationPermissionGranted", "()Z", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "", "navigateToReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "navigateToLoading", "()V", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "headerTitle", "navigateToLocationServices", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "navigateToError", "(Ljava/lang/String;)V", "restaurantId", "navigateToRestaurantDetail", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "navigateToCheckInFlow", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "navigateToWalkUpFlow", "navigateToRestaurantDetailsFlow", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "weakActivity", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/c;", "Lu8/n0;", "getMainNavController", "(Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;)Lu8/n0;", "mainNavController", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePreCheckInActivityNavigator implements DinePreCheckInNavigator {
    public static final int $stable = 8;

    @Nullable
    private final c navigator;

    @NotNull
    private final WeakReference<DinePreCheckInActivity> weakActivity;

    @Inject
    public DinePreCheckInActivityNavigator(@NotNull NavigatorProvider navigatorProvider, @NotNull DinePreCheckInActivity dinePreCheckInActivity) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(dinePreCheckInActivity, "activity");
        this.weakActivity = new WeakReference<>(dinePreCheckInActivity);
        this.navigator = navigatorProvider.getNavigator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final n0 getMainNavController(DinePreCheckInActivity dinePreCheckInActivity) {
        return u8.b.a(dinePreCheckInActivity, R.id.pre_check_in_nav_host_fragment);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public /* bridge */ /* synthetic */ void granted(@NotNull f fVar) {
        super.granted(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public boolean isLocationPermissionGranted() {
        c cVar = this.navigator;
        if (cVar == null) {
            return false;
        }
        Activity activityH = cVar.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        return g.e(activityH, f.LOCATION);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToCheckInFlow(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        c cVar = this.navigator;
        if (cVar != null) {
            CheckInActivity.Companion companion = CheckInActivity.INSTANCE;
            Activity activityH = cVar.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            cVar.o(companion.newNavigationEntry(activityH, checkInSession));
            Activity activityH2 = cVar.h();
            if (activityH2 != null) {
                activityH2.finish();
            }
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToError(@Nullable String errorMessage) {
        n0 mainNavController;
        PreCheckInLoadingFragmentDirections.ActionToDinePreCheckInErrorFragment errorMessage2 = PreCheckInLoadingFragmentDirections.actionToDinePreCheckInErrorFragment().setErrorMessage(errorMessage);
        Intrinsics.checkNotNullExpressionValue(errorMessage2, "setErrorMessage(...)");
        DinePreCheckInActivity dinePreCheckInActivity = this.weakActivity.get();
        if (dinePreCheckInActivity == null || (mainNavController = getMainNavController(dinePreCheckInActivity)) == null) {
            return;
        }
        mainNavController.O(errorMessage2);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToLoading() {
        n0 mainNavController;
        DinePreCheckInActivity dinePreCheckInActivity = this.weakActivity.get();
        if (dinePreCheckInActivity == null || (mainNavController = getMainNavController(dinePreCheckInActivity)) == null) {
            return;
        }
        m1 m1VarActionToDinePreCheckInLoadingFragment = PreCheckInLocationServicesFragmentDirections.actionToDinePreCheckInLoadingFragment();
        Intrinsics.checkNotNullExpressionValue(m1VarActionToDinePreCheckInLoadingFragment, "actionToDinePreCheckInLoadingFragment(...)");
        mainNavController.O(m1VarActionToDinePreCheckInLoadingFragment);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToLocationServices(@Nullable DiningItem diningItem, @NotNull String title, @NotNull String subtitle, @NotNull String headerTitle) {
        n0 mainNavController;
        Intrinsics.checkNotNullParameter(title, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        DinePreCheckInActivity dinePreCheckInActivity = this.weakActivity.get();
        if (dinePreCheckInActivity == null || (mainNavController = getMainNavController(dinePreCheckInActivity)) == null) {
            return;
        }
        PreCheckInLoadingFragmentDirections.ActionToDinePreCheckInLocationServicesFragment actionToDinePreCheckInLocationServicesFragment = PreCheckInLoadingFragmentDirections.actionToDinePreCheckInLocationServicesFragment(diningItem, title, subtitle, headerTitle, LocationServicesFlowEntryPoint.DEEP_LINK);
        Intrinsics.checkNotNullExpressionValue(actionToDinePreCheckInLocationServicesFragment, "actionToDinePreCheckInLo…tionServicesFragment(...)");
        mainNavController.O(actionToDinePreCheckInLocationServicesFragment);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToReservation(@NotNull DiningItem diningItem) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        c cVar = this.navigator;
        if (cVar != null) {
            String str = "dining/reservation_detail?confirmationNumber=" + diningItem.getId();
            Activity activityH = cVar.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            cVar.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", o0.a(activityH, str))).m());
            Activity activityH2 = cVar.h();
            if (activityH2 != null) {
                activityH2.finish();
            }
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToRestaurantDetail(@Nullable String restaurantId) {
        c cVar = this.navigator;
        if (cVar != null) {
            FnBFinderDetailsActivity.a aVar = FnBFinderDetailsActivity.Companion;
            Context applicationContext = cVar.h().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            cVar.w(FnBFinderDetailsActivity.a.b(aVar, applicationContext, restaurantId, false, false, (d) null, 28, (Object) null)).navigate();
            Activity activityH = cVar.h();
            if (activityH != null) {
                activityH.finish();
            }
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToRestaurantDetailsFlow(@NotNull CheckInSession checkInSession) {
        Activity activityH;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        com.disney.wdpro.support.activities.f fVar = (DinePreCheckInActivity) this.weakActivity.get();
        Context applicationContext = fVar != null ? fVar.getApplicationContext() : null;
        if (applicationContext != null) {
            Intent intentB = FnBFinderDetailsActivity.a.b(FnBFinderDetailsActivity.Companion, applicationContext, checkInSession.getFacilityId(), false, false, d.FOUNDATION, 12, (Object) null);
            intentB.addFlags(268435456);
            androidx.core.content.a.startActivity(applicationContext, intentB, (Bundle) null);
        }
        c cVar = this.navigator;
        if (cVar == null || (activityH = cVar.h()) == null) {
            return;
        }
        activityH.finish();
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator
    public void navigateToWalkUpFlow(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        c cVar = this.navigator;
        if (cVar != null) {
            WalkUpListActivity.Companion companion = WalkUpListActivity.INSTANCE;
            Activity activityH = cVar.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            String id = checkInSession.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            cVar.o(WalkUpListActivity.Companion.newNavigationEntry$default(companion, activityH, id, null, checkInSession, null, WalkUpListActivity.WaitTimeEntryPoint.DEEP_LINK, 20, null));
            Activity activityH2 = cVar.h();
            if (activityH2 != null) {
                activityH2.finish();
            }
        }
    }
}
