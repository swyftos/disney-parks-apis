package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkCtaDelegate;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VacationPlanningDetailsActivity extends DclActivity implements HowDoesItWorkCtaDelegate.HowDoesItWorkCtaListener, HowDoesItWorkFragment.OnHowDoesItWorkListener {
    private HowDoesItWorkAnalytics howDoesItWorkAnalytics;
    private VacationPlanningAnalytics vacationPlanningAnalytics;
    private VoyageStateManager voyageStateManager;

    /* JADX WARN: Type inference failed for: r8v6, types: [com.disney.wdpro.aligator.IntentNavigationEntry] */
    public static IntentNavigationEntry getNavigatorEntry(Context context, Uri uri) {
        String queryParameter;
        NavigationEntry.CustomAnimations customAnimations;
        String queryParameter2;
        if (uri.getQueryParameter("presentation") != null) {
            queryParameter = uri.getQueryParameter("presentation");
        } else {
            queryParameter = "stepToRight";
        }
        if (queryParameter.equalsIgnoreCase("stack")) {
            customAnimations = new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing);
        } else {
            customAnimations = new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right);
        }
        if (uri.getQueryParameter("source") != null) {
            queryParameter2 = uri.getQueryParameter("source");
        } else {
            queryParameter2 = "";
        }
        if (Objects.equals(queryParameter2, "vga")) {
            customAnimations = new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left);
        }
        Intent intent = new Intent(context, (Class<?>) VacationPlanningDetailsActivity.class);
        intent.putExtra("source", queryParameter2);
        intent.putExtra("presentation", queryParameter);
        intent.putExtra("level2Flag", "stack".equals(queryParameter));
        return new IntentNavigationEntry.Builder(intent).withAnimations(customAnimations).clearTop().build2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = getApplication().getDclOnBoardCommonsComponent();
        RemoteConfig remoteConfigProvideRemoteConfig = dclOnBoardCommonsComponent.provideRemoteConfig();
        this.voyageStateManager = dclOnBoardCommonsComponent.provideVoyageStateManager();
        this.vacationPlanningAnalytics = new VacationPlanningAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.howDoesItWorkAnalytics = new HowDoesItWorkAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        findViewById(R.id.header_view).setVisibility(8);
        applyWhiteStatusBar();
        applyTopSystemBarInset();
        Bundle extras = getIntent().getExtras();
        extras.putSerializable("finderListItemInfo", new FinderListItemInfo(remoteConfigProvideRemoteConfig.getFutureCruisePlanningDeskVenueId(), OnBoardDateUtils.formatCurrentLocalDate(), "Dashboard", null));
        addFragment(VacationPlanningFragment.newInstance(extras));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onHowDoesItWorkCtaClicked() {
        getHeaderView().getUpNavigationButton().sendAccessibilityEvent(8);
        addFragment(HowDoesItWorkFragment.newInstance(getIntent().getExtras()));
    }

    public void onBackPressed() {
        if (getCurrentFragment() instanceof HowDoesItWorkFragment) {
            getHeaderView().getUpNavigationButton().sendAccessibilityEvent(8);
            this.howDoesItWorkAnalytics.trackBackButtonAction();
        } else {
            this.vacationPlanningAnalytics.trackBackButtonAction();
        }
        upNavigateClearStack();
        super.onBackPressed();
        enableVacationPlanningAccessibility(getCurrentFragment());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void upNavigateClearStack() {
        if (this.voyageStateManager.isStateInVoyage()) {
            startActivity(new Intent((Context) this, (Class<?>) DclFoundationParentActivity.class));
        }
        finish();
    }

    private void enableVacationPlanningAccessibility(Fragment fragment) {
        if (fragment instanceof VacationPlanningFragment) {
            ((VacationPlanningFragment) fragment).enableAccessibility();
        }
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment.OnHowDoesItWorkListener
    public void onBookingFlowCompleted() {
        onBackPressed();
        VacationPlanningFragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof VacationPlanningFragment) {
            currentFragment.onBookingCompleted();
        }
    }
}
