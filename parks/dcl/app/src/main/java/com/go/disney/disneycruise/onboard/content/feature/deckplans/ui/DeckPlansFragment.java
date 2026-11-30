package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.adapter.DeckPlansPagerAdapter;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel.DeckPlansViewModel;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel.DeckPlansViewModelFactory;
import com.go.disney.disneycruise.onboard.content.widget.photoview.DclPhotoViewPager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DeckPlansFragment extends DclFragment {
    private static final String FROM_DEEP_LINK = "from_deep_link";
    private static final String KEY_CMP = "cmp";

    @Inject
    DeckPlansAnalytics deckPlansAnalytics;
    private DeckPlansPagerAdapter deckPlansPagerAdapter;

    @Inject
    DeckPlansViewModelFactory deckPlansViewModelFactory;
    protected Integer initialIndex;
    private LinearLayout loader;

    @Inject
    RemoteConfig remoteConfig;
    private TabLayout tabLayout;
    private DclPhotoViewPager viewPager;
    private boolean shouldCallTrackAction = false;
    private boolean hasDataOnDatabase = true;
    private int count = 0;
    private boolean fromDeepLink = false;
    private String cmp = "";

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static DeckPlansFragment newInstance() {
        return new DeckPlansFragment();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardDeckPlansComponent().inject(this);
        this.deckPlansPagerAdapter = new DeckPlansPagerAdapter(getChildFragmentManager());
        DeckPlansViewModel deckPlansViewModel = (DeckPlansViewModel) ViewModelProviders.of(this, this.deckPlansViewModelFactory).get(DeckPlansViewModel.class);
        deckPlansViewModel.getDeckPlansLiveData().removeObservers(this);
        deckPlansViewModel.getDeckPlansLiveData().observe(this, new Observer<List<ShipDeck>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment.1
            @Override // androidx.lifecycle.Observer
            public void onChanged(List<ShipDeck> shipDecks) {
                DeckPlansFragment.this.count++;
                if (shipDecks != null && shipDecks.size() > 0) {
                    DeckPlansFragment.this.hideLoader();
                    if (!(DeckPlansFragment.this.count == 1 && DeckPlansFragment.this.hasDataOnDatabase) && (DeckPlansFragment.this.count <= 1 || DeckPlansFragment.this.hasDataOnDatabase)) {
                        return;
                    }
                    DeckPlansFragment.this.deckPlansPagerAdapter.setShipDeckList(shipDecks);
                    DclPhotoViewPager dclPhotoViewPager = DeckPlansFragment.this.viewPager;
                    DeckPlansFragment deckPlansFragment = DeckPlansFragment.this;
                    Integer num = deckPlansFragment.initialIndex;
                    dclPhotoViewPager.setCurrentItem(num != null ? num.intValue() - 1 : deckPlansFragment.getDefaultDeckPlanIndex());
                    DeckPlansFragment deckPlansFragment2 = DeckPlansFragment.this;
                    deckPlansFragment2.setAccessibilityTabContent(deckPlansFragment2.tabLayout);
                    return;
                }
                DeckPlansFragment.this.hasDataOnDatabase = false;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_deck_plans, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.viewPager = (DclPhotoViewPager) view.findViewById(R.id.viewPager);
        this.loader = (LinearLayout) view.findViewById(R.id.spinner_layout);
        this.tabLayout = (TabLayout) view.findViewById(R.id.tabLayout);
        this.viewPager.setAdapter(this.deckPlansPagerAdapter);
        showLoader();
        this.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                if (DeckPlansFragment.this.shouldCallTrackAction) {
                    DeckPlansFragment.this.deckPlansAnalytics.trackDeckPlansSelectionAction(position + 1);
                }
                DeckPlansFragment.this.shouldCallTrackAction = true;
            }
        });
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getArguments() != null) {
            this.fromDeepLink = getArguments().getBoolean(FROM_DEEP_LINK);
            this.cmp = getArguments().getString("cmp");
        }
        if (this.fromDeepLink) {
            trackCampaignAppLaunchAction();
        }
        trackState();
    }

    protected void trackState() {
        this.deckPlansAnalytics.trackDeckPlansState(this.cmp);
    }

    protected void trackCampaignAppLaunchAction() {
        this.deckPlansAnalytics.trackDeckPlansCampaignAppLaunchAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAccessibilityTabContent(TabLayout tabLayout) {
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i);
            tabAt.setContentDescription(getString(R$string.accessibility_deck_tab_item_description, tabAt.getText()));
        }
    }

    public void showLoader() {
        this.loader.setVisibility(0);
        this.viewPager.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoader() {
        this.loader.setVisibility(8);
        this.viewPager.setVisibility(0);
    }

    public void setCurrentItem(Integer index) {
        DclPhotoViewPager dclPhotoViewPager = this.viewPager;
        if (dclPhotoViewPager != null) {
            dclPhotoViewPager.setCurrentItem(index.intValue());
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshFailure() {
        super.onDataRefreshFailure();
        if (this.fromDeepLink) {
            hideLoader();
            showGeneralServiceErrorBanner();
        }
    }

    public int getDefaultDeckPlanIndex() {
        return this.remoteConfig.getDefaultDeckPlanNumber() - 1;
    }
}
