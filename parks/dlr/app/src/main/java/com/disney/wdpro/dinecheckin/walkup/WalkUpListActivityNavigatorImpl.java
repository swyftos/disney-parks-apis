package com.disney.wdpro.dinecheckin.walkup;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentDirections;
import com.disney.wdpro.fnb.commons.Activities.FnBFinderDetailsActivity;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import jm.f;
import jm.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.n0;
import u8.v1;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010#\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\u00050\u00050!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u00020(*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigatorImpl;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/walkup/WaiTimeHeaderNavigator;", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity;", "activity", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "", "navigateToWaitTimeScreen", "(Ljava/lang/String;I)V", "restaurantId", "navigateToRestaurantDetailScreen", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "navigateToQuestionnaireScreen", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "", "isLocationPermissionGranted", "()Z", "finishFlow", "()V", "navigateToWalkUpListScreen", "finishWaitTimeScreen", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "waitTimeEntryPoint", "()Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "weakActivity", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/c;", "Lu8/n0;", "getMainNavController", "(Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity;)Lu8/n0;", "mainNavController", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class WalkUpListActivityNavigatorImpl implements WalkUpListActivityNavigator, WaiTimeHeaderNavigator {
    public static final int REQUEST_CODE_QUESTIONNAIRE_WALK_UP = 3000;

    @Nullable
    private final com.disney.wdpro.aligator.c navigator;

    @NotNull
    private final WeakReference<WalkUpListActivity> weakActivity;
    public static final int $stable = 8;

    @Inject
    public WalkUpListActivityNavigatorImpl(@NotNull NavigatorProvider navigatorProvider, @NotNull WalkUpListActivity walkUpListActivity) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(walkUpListActivity, "activity");
        this.weakActivity = new WeakReference<>(walkUpListActivity);
        this.navigator = navigatorProvider.getNavigator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final n0 getMainNavController(WalkUpListActivity walkUpListActivity) {
        return u8.b.a(walkUpListActivity, R.id.walk_up_activity_nav_host_fragment);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator
    public void finishFlow() {
        WalkUpListActivity walkUpListActivity = this.weakActivity.get();
        if (walkUpListActivity != null) {
            walkUpListActivity.finish();
        }
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator
    public void finishWaitTimeScreen() {
        v1 mainNavController;
        SnowballHeader toolbar;
        Toolbar toolbar2;
        WalkUpListActivity walkUpListActivity = this.weakActivity.get();
        if (walkUpListActivity != null && (toolbar = walkUpListActivity.getToolbar()) != null && (toolbar2 = toolbar.getToolbar()) != null) {
            toolbar2.setNavigationIcon((Drawable) null);
        }
        WalkUpListActivity walkUpListActivity2 = this.weakActivity.get();
        if ((walkUpListActivity2 != null ? walkUpListActivity2.getWaitTimeEntryPoint$dinecheckin_release() : null) != WalkUpListActivity.WaitTimeEntryPoint.WALK_UP_LIST) {
            finishFlow();
            return;
        }
        WalkUpListActivity walkUpListActivity3 = this.weakActivity.get();
        if (walkUpListActivity3 == null || (mainNavController = getMainNavController(walkUpListActivity3)) == null) {
            return;
        }
        if (mainNavController instanceof v1) {
            NavigationController.popBackStack(mainNavController);
        } else {
            mainNavController.R();
        }
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator
    public boolean isLocationPermissionGranted() {
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar == null) {
            return false;
        }
        Context applicationContext = cVar.h().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return g.e(applicationContext, f.LOCATION);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator
    public void navigateToQuestionnaireScreen(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        WalkUpListActivity walkUpListActivity = this.weakActivity.get();
        if (walkUpListActivity != null) {
            checkInSession.setLastUserInteractionMillis(walkUpListActivity.getLastUserInteraction$dinecheckin_release());
            com.disney.wdpro.aligator.c cVar = this.navigator;
            if (cVar != null) {
                CheckInActivity.Companion companion = CheckInActivity.INSTANCE;
                Activity activityH = cVar.h();
                Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
                cVar.o(companion.newNavigationEntry(activityH, checkInSession));
            }
        }
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator
    public void navigateToRestaurantDetailScreen(@NotNull String restaurantId) {
        Intrinsics.checkNotNullParameter(restaurantId, "restaurantId");
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar != null) {
            FnBFinderDetailsActivity.a aVar = FnBFinderDetailsActivity.Companion;
            Context applicationContext = cVar.h().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            cVar.w(FnBFinderDetailsActivity.a.b(aVar, applicationContext, restaurantId, false, false, com.disney.wdpro.aligator.d.STACK, 12, (Object) null)).navigate();
        }
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator
    public void navigateToWaitTimeScreen(@NotNull String facilityId, int partySize) {
        n0 mainNavController;
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        WalkUpListActivity walkUpListActivity = this.weakActivity.get();
        if (walkUpListActivity == null || (mainNavController = getMainNavController(walkUpListActivity)) == null) {
            return;
        }
        WalkUpListFragmentDirections.ActionWalkUpListFragmentToWaitTimeFragment actionWalkUpListFragmentToWaitTimeFragment = WalkUpListFragmentDirections.actionWalkUpListFragmentToWaitTimeFragment(facilityId, partySize);
        Intrinsics.checkNotNullExpressionValue(actionWalkUpListFragmentToWaitTimeFragment, "actionWalkUpListFragmentToWaitTimeFragment(...)");
        mainNavController.O(actionWalkUpListFragmentToWaitTimeFragment);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator, com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator
    public void navigateToWalkUpListScreen() {
        com.disney.wdpro.aligator.c cVar;
        v1 mainNavController;
        WalkUpListActivity walkUpListActivity = this.weakActivity.get();
        if ((walkUpListActivity != null ? walkUpListActivity.getWaitTimeEntryPoint$dinecheckin_release() : null) == WalkUpListActivity.WaitTimeEntryPoint.WALK_UP_LIST) {
            WalkUpListActivity walkUpListActivity2 = this.weakActivity.get();
            if (walkUpListActivity2 == null || (mainNavController = getMainNavController(walkUpListActivity2)) == null) {
                return;
            }
            if (mainNavController instanceof v1) {
                NavigationController.popBackStack(mainNavController);
                return;
            } else {
                mainNavController.R();
                return;
            }
        }
        finishFlow();
        if (this.weakActivity.get() == null || (cVar = this.navigator) == null) {
            return;
        }
        WalkUpListActivity.Companion companion = WalkUpListActivity.INSTANCE;
        Activity activityH = cVar.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        cVar.o(WalkUpListActivity.Companion.newNavigationEntry$default(companion, activityH, new SlidingFromRightAnimation(), null, 4, null));
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator
    @Nullable
    public WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint() {
        WalkUpListActivity walkUpListActivity = this.weakActivity.get();
        if (walkUpListActivity != null) {
            return walkUpListActivity.getWaitTimeEntryPoint$dinecheckin_release();
        }
        return null;
    }
}
