package com.disney.cruise.disneycruise.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.utils.MenuIndexUtils;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsActivity extends DclActivity implements FinderDetailsOverviewFragment.onInteractionDiningMenuListener, NavigationExecutor, FinderDetailsFragment.FinderDetailListener {
    private String finderTabName;
    private GtmConfig gtmConfig;
    private NetworkConnectionHelper networkConnectionHelper;

    /* JADX WARN: Type inference failed for: r2v6, types: [com.disney.wdpro.aligator.IntentNavigationEntry] */
    public static IntentNavigationEntry getNavigationEntry(Context context, FinderListItemInfo finderListItemInfo, String presentation, String source) {
        Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("source", source);
        bundle.putString("presentation", presentation);
        bundle.putSerializable("finderListItemInfo", finderListItemInfo);
        bundle.putBoolean("level2Flag", "stack".equals(presentation));
        intent.putExtras(bundle);
        NavigationEntry.CustomAnimations slidingUpAnimation = new SlidingUpAnimation();
        if (presentation.equals("stepToRight")) {
            slidingUpAnimation = new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left);
        }
        return new IntentNavigationEntry.Builder(intent).clearTop().withAnimations(slidingUpAnimation).build2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.networkConnectionHelper = getApplication().getDclCommonsComponent().provideNetworkConnectionHelper();
        validateState();
        getHeaderView().setVisibility(8);
        applyWhiteStatusBar();
        this.gtmConfig = getApplication().getDclOnBoardCommonsComponent().provideGtmConfig();
        Bundle extras = getIntent().getExtras();
        this.finderTabName = ((FinderListItemInfo) extras.getSerializable("finderListItemInfo")).getTabName();
        addFragment(FinderDetailsFragment.newInstance(extras));
    }

    protected void onNewIntent(Intent intent) {
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
    }

    @Override // com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment.onInteractionDiningMenuListener
    public void onDiningMenuCtaClicked(String scheduleId, boolean isRoomService, List<String> menus, String title, String mealPeriodType, String mealPeriod) {
        Fragment fragmentNewInstance;
        Bundle bundle = new Bundle();
        bundle.putString("scheduleId", scheduleId);
        bundle.putBoolean("isRoomService", isRoomService);
        bundle.putStringArrayList("menuType", new ArrayList<>(menus));
        bundle.putString("mealPeriodType", mealPeriodType);
        bundle.putString("title", title);
        if (MenuIndexUtils.shouldLoadMenuIndex(menus, mealPeriodType)) {
            bundle.putString("mealPeriodType", mealPeriodType);
            bundle.putBoolean("finder", true);
            bundle.putString("selectedDate", "");
            bundle.putString("day", "");
            bundle.putString("mealPeriod", mealPeriod);
            fragmentNewInstance = DiningMenuListFragment.newInstance(bundle);
        } else {
            fragmentNewInstance = DiningMenuDetailsFragment.newInstance(bundle);
        }
        replaceFragment(fragmentNewInstance);
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String id, NavigationEntry entry) {
        ((DclBaseActivity) this).navigator.navigateTo((NavigationEntry<?>) entry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 0 && "stack".equals(getIntent().getExtras().getString("presentation"))) {
            upNavigateClearStack();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.fragments.FinderDetailsFragment.FinderDetailListener
    public void upNavigateClearStack() {
        if (AppStateManager.getInstance().calculateState().equals(AppVoyageState.IN_VOYAGE)) {
            startActivity(new Intent((Context) this, (Class<?>) DclFoundationParentActivity.class));
        }
        finish();
    }

    public void setTitleSectionVisibility(Boolean visibility) {
        FinderDetailsFragment finderDetailsFragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        if (finderDetailsFragmentFindFragmentById instanceof FinderDetailsFragment) {
            finderDetailsFragmentFindFragmentById.setTitleSectionVisibility(visibility);
        }
    }

    private void validateState() {
        if (AppStateManager.getInstance().calculateState().equals(AppVoyageState.IN_VOYAGE) || this.networkConnectionHelper.isConnectedToShipNetwork()) {
            return;
        }
        finish();
    }
}
