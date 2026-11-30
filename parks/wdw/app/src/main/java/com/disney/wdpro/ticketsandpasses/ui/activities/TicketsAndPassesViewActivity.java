package com.disney.wdpro.ticketsandpasses.ui.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.k;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.util.e;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.RotatingView;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesIntentsLauncher;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.utils.AdjustFontScaleUtils;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.ModelConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementResponse;
import com.disney.wdpro.ticketsandpasses.ui.HeaderMenuCtaProvider;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment;
import com.disney.wdpro.ticketsandpasses.ui.listeners.OnScrollDownListener;
import com.disney.wdpro.ticketsandpasses.ui.listeners.ScrollFragmentNotifier;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager;
import com.disney.wdpro.ticketsandpasses.ui.views.HybridCalendarView;
import com.disney.wdpro.ticketsandpasses.ui.views.ReservationPenaltyMessage;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDeepLinkUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.google.common.base.y;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class TicketsAndPassesViewActivity extends f implements TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener, OnScrollDownListener, HybridCalendarView.HybridCalendarListener, ReservationPenaltyMessage.ReservationPenaltyMessageListener {
    public static final int ALPHA_DISABLE_PERCENT = 70;
    public static final String PREFIX_PHONE_NUMBER = "tel:";
    private static final String TAG_NO_TELEPHONY = "NO_TELEPHONY";
    private static final String VIEW_FRAGMENT_TAG = TicketsAndPassesViewFragment.class.getSimpleName();
    private boolean allowPullToRefresh;
    private boolean animationOnGoing;

    @Inject
    com.disney.wdpro.commons.utils.a appVersionUtils;
    private RotatingView buttonAddMore;

    @Inject
    CommerceHybridEnvironment commerceHybridEnvironment;

    @Inject
    CouchbaseResourceManager couchbaseResourceManager;

    @Inject
    TicketsAndPassesEnvironment environment;
    private FrameLayout fragmentContainer;
    private LinearLayout headerMenuContainer;
    private CTASection headerMenuCtaSection;
    private boolean isLinkingSuccess;
    private Boolean isNotFoundViewDisplayed;
    private String lastLinkedEntitlementId;

    @Inject
    protected KLinkManager linkManager;

    @Inject
    OfflineContentManager offlineContentManager;
    private AnimatorListenerAdapter onGoingAnimationListener;

    @Inject
    RemoteConfiguration remoteConfiguration;
    private d screenType;
    private SnowballHeader snowballHeader;

    @Inject
    protected TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private Bundle ticketsAndPassesConfigurationBundle;
    private TicketsAndPassesViewFragment ticketsAndPassesViewFragment;
    private String title;
    private boolean isTicketsAndPassesViewClickable = true;
    private boolean ctaEnabled = true;
    private final View.OnClickListener headerMenuClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.lambda$new$0(view);
        }
    };

    private void animateTopNavigationTray() {
        if (this.animationOnGoing) {
            return;
        }
        if (this.headerMenuContainer.getVisibility() == 0) {
            hideTopNavigationTray();
        } else {
            showTopNavigationTray();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createAddMoreButton(RelativeLayout relativeLayout) {
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(this).f(this.couchbaseResourceManager.getAccessibilityLabelsString("openMenuAccessibilityLabel")).m(getString(R.string.tickets_and_passes_state_collapsed));
        com.disney.wdpro.support.accessibility.d dVarM2 = new com.disney.wdpro.support.accessibility.d(this).f(this.couchbaseResourceManager.getAccessibilityLabelsString("closeMenuAccessibilityLabel")).m(getString(R.string.tickets_and_passes_state_expanded));
        RotatingView rotatingView = new RotatingView(this);
        this.buttonAddMore = rotatingView;
        rotatingView.setId(R.id.btn_add_more);
        this.buttonAddMore.setImageResource(R.drawable.icon_plus);
        this.buttonAddMore.setDefaultContentDescription(dVarM.toString());
        this.buttonAddMore.setRotatedContentDescription(dVarM2.toString());
        this.buttonAddMore.setContentDescription(dVarM.toString());
        this.buttonAddMore.setImportantForAccessibility(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        this.buttonAddMore.setLayoutParams(layoutParams);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_normal);
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop() - dimensionPixelSize, relativeLayout.getPaddingRight() - dimensionPixelSize, relativeLayout.getPaddingBottom() - dimensionPixelSize);
        this.buttonAddMore.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        this.buttonAddMore.setOnClickListener(this.headerMenuClickListener);
        relativeLayout.addView(this.buttonAddMore);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d fetchScreenType() {
        d serializableExtra = getIntent().getSerializableExtra("aligator_extra_activity_type");
        return serializableExtra != null ? serializableExtra : d.FOUNDATION;
    }

    private AnimatorListenerAdapter getAnimationOnGoingListener() {
        if (this.onGoingAnimationListener == null) {
            this.onGoingAnimationListener = new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    TicketsAndPassesViewActivity.this.animationOnGoing = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    TicketsAndPassesViewActivity.this.animationOnGoing = true;
                    super.onAnimationStart(animator);
                }
            };
        }
        return this.onGoingAnimationListener;
    }

    private AnimatorSet getHideBuyLinkButtonsAnimation() {
        return e.c(this.headerMenuContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                TicketsAndPassesViewActivity.this.headerMenuContainer.setVisibility(8);
                ((com.disney.wdpro.commons.d) TicketsAndPassesViewActivity.this).analyticsHelper.e("CloseTktandPassMenu", new Map.Entry[]{TicketsAndPassesConstants.ANALYTICS_CONTEXT_ENTRY_CATEGORY_TICKET_AND_PASS});
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                TicketsAndPassesViewActivity.this.buttonAddMore.c();
            }
        }, new View[]{this.fragmentContainer});
    }

    private AnimatorSet getShowBuyLinkButtonsAnimation() {
        return e.d(this.headerMenuContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ((com.disney.wdpro.commons.d) TicketsAndPassesViewActivity.this).analyticsHelper.e("OpenTktAndPassMenu", new Map.Entry[]{TicketsAndPassesConstants.ANALYTICS_CONTEXT_ENTRY_CATEGORY_TICKET_AND_PASS});
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                TicketsAndPassesViewActivity.this.buttonAddMore.d();
            }
        }, new View[]{this.fragmentContainer});
    }

    private void hideTopNavigationTray(AnimatorListenerAdapter animatorListenerAdapter) {
        if (this.animationOnGoing || this.headerMenuContainer.getVisibility() != 0) {
            return;
        }
        AnimatorSet hideBuyLinkButtonsAnimation = getHideBuyLinkButtonsAnimation();
        hideBuyLinkButtonsAnimation.addListener(getAnimationOnGoingListener());
        if (animatorListenerAdapter != null) {
            hideBuyLinkButtonsAnimation.addListener(animatorListenerAdapter);
        }
        hideBuyLinkButtonsAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                TicketsAndPassesViewActivity.this.buttonAddMore.sendAccessibilityEvent(16384);
            }
        });
        hideBuyLinkButtonsAnimation.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        animateTopNavigationTray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(j jVar) {
        if (this.ctaEnabled) {
            this.ctaEnabled = false;
            if (jVar instanceof HeaderMenuCtaProvider.CtaWithAnalytics) {
                ((com.disney.wdpro.commons.d) this).analyticsHelper.e(((HeaderMenuCtaProvider.CtaWithAnalytics) jVar).getAnalyticsTrackAction(), new Map.Entry[]{TicketsAndPassesConstants.ANALYTICS_CONTEXT_ENTRY_CATEGORY_TICKET_AND_PASS});
            }
            ((com.disney.wdpro.commons.d) this).navigator.o(jVar.getNavigationEntry());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void openTicketsAndPassesMainView(Bundle bundle) {
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        String strExtractVisualIdFromIntent = TicketsAndPassesDeepLinkUtils.extractVisualIdFromIntent(getIntent());
        if (!y.b(strExtractVisualIdFromIntent)) {
            bundle2.putString("deeplinkVisualId", strExtractVisualIdFromIntent);
        }
        TicketsAndPassesViewFragment ticketsAndPassesViewFragmentNewInstance = TicketsAndPassesViewFragment.newInstance(bundle2);
        this.ticketsAndPassesViewFragment = ticketsAndPassesViewFragmentNewInstance;
        ((com.disney.wdpro.commons.d) this).navigator.v(ticketsAndPassesViewFragmentNewInstance).m().navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToTop() {
        for (ScrollFragmentNotifier scrollFragmentNotifier : getSupportFragmentManager().F0()) {
            if ((scrollFragmentNotifier instanceof ScrollFragmentNotifier) && scrollFragmentNotifier.getTag().equals(VIEW_FRAGMENT_TAG)) {
                scrollFragmentNotifier.scrollExpandableListViewToTop();
                return;
            }
        }
    }

    private void setHeaderTitleAccessibilityFocusable(SnowballHeader snowballHeader) {
        if (snowballHeader == null) {
            return;
        }
        TextSwitcher headerViewTitle = snowballHeader.getHeaderViewTitle();
        headerViewTitle.setImportantForAccessibility(1);
        headerViewTitle.setFocusable(true);
        headerViewTitle.setFocusableInTouchMode(true);
    }

    private void setNoInternetConnectionFound() {
        this.buttonAddMore.getDrawable().mutate().setAlpha(70);
        this.buttonAddMore.setOnClickListener(null);
    }

    private void showTopNavigationTray() {
        if (!this.isTicketsAndPassesViewClickable) {
            this.ticketsAndPassesViewFragment.hideDeleteConfirmation();
        }
        if (this.animationOnGoing || this.headerMenuContainer.getVisibility() != 8) {
            return;
        }
        AnimatorSet showBuyLinkButtonsAnimation = getShowBuyLinkButtonsAnimation();
        showBuyLinkButtonsAnimation.addListener(getAnimationOnGoingListener());
        if (!this.isNotFoundViewDisplayed.booleanValue()) {
            showBuyLinkButtonsAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    TicketsAndPassesViewActivity.this.buttonAddMore.sendAccessibilityEvent(16384);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    TicketsAndPassesViewActivity.this.scrollToTop();
                }
            });
        }
        showBuyLinkButtonsAnimation.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        if (this.screenType == d.STACK) {
            overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        }
    }

    public View getActionBarTitle() {
        return this.snowballHeader;
    }

    public boolean getAllowPullToRefresh() {
        return this.allowPullToRefresh;
    }

    protected int getContentContainerId() {
        return R.id.main_content_container_id;
    }

    public String getLastLinkedEntitlementId() {
        return this.lastLinkedEntitlementId;
    }

    public int getLayoutResourceId() {
        return R.layout.activity_tickets_and_passes_view;
    }

    public KLinkManager getLinkManager() {
        return this.linkManager;
    }

    public TicketsAndPassesConfiguration getTicketsAndPassesConfiguration() {
        return this.ticketsAndPassesConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isFastPassEnabled() {
        return getIntent().getBooleanExtra("isFastPassAvailable", false);
    }

    public boolean isLinkingSuccess() {
        return this.isLinkingSuccess;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        this.isLinkingSuccess = false;
        this.lastLinkedEntitlementId = null;
        if (i == 1 && i2 == -1 && intent != null) {
            this.isLinkingSuccess = intent.getBooleanExtra("success", false);
            if (intent.getSerializableExtra(ModelConstants.ENTITLEMENT_RESPONSE) instanceof EntitlementResponse) {
                this.lastLinkedEntitlementId = ((EntitlementResponse) intent.getSerializableExtra(ModelConstants.ENTITLEMENT_RESPONSE)).getEntitlement().getVisualId();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.views.ReservationPenaltyMessage.ReservationPenaltyMessageListener
    public void onCallReservationHotline(String str) {
        if (!getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Banner.from(getString(com.disney.wdpro.ticketsandpasses.linking.R.string.common_not_supported), TAG_NO_TELEPHONY, this).g().y();
            return;
        }
        startActivity(new Intent("android.intent.action.DIAL", Uri.parse(PREFIX_PHONE_NUMBER + str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AdjustFontScaleUtils.adjustFontScale(this, getResources().getConfiguration());
        getApplication().getTicketsAndPassesComponent().inject(this);
        this.fragmentContainer = (FrameLayout) findViewById(R.id.fragment_container);
        this.headerMenuCtaSection = findViewById(R.id.cta_header_menu);
        this.headerMenuContainer = (LinearLayout) findViewById(R.id.header_menu_container);
        this.snowballHeader = findViewById(R.id.toolbar);
        d dVarFetchScreenType = fetchScreenType();
        this.screenType = dVarFetchScreenType;
        if (dVarFetchScreenType == d.STACK) {
            findViewById(R.id.tabContainer).setVisibility(8);
        }
        this.isNotFoundViewDisplayed = Boolean.FALSE;
        this.title = this.couchbaseResourceManager.getTopNavigationString("navigationTitle");
        this.ticketsAndPassesConfigurationBundle = getIntent().getExtras();
        this.isLinkingSuccess = getIntent().getBooleanExtra("success", false);
        openTicketsAndPassesMainView(this.ticketsAndPassesConfigurationBundle);
        this.snowballHeader.setHeaderTitle(this.title);
        this.headerMenuCtaSection.setUpCTAs(HeaderMenuCtaProvider.builder().buyTicketsNavigationEntry(this.ticketsAndPassesConfiguration.getAdmissionsOverviewNavigationEntry()).annualPassesNavigationEntry(this.ticketsAndPassesConfiguration.getAPSalesNavigationEntry()).linkPassNavigationEntry(this.ticketsAndPassesConfiguration.getLinkingNavigationEntry()).disneyThemePark(this.ticketsAndPassesConfiguration.getThemePark()).couchbaseResourceManager(this.couchbaseResourceManager).linkPassesEnabled(this.ticketsAndPassesConfiguration.isLinkPassesAvailable()).buyTicketsEnabled(getIntent().getBooleanExtra("isTicketSalesAvailable", true)).apSalesAvailable(getIntent().getBooleanExtra("isAPSalesAvailable", false)).fastPassEnabled(isFastPassEnabled()).build());
        this.headerMenuCtaSection.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.ticketsandpasses.ui.activities.b
            public final void onCallToActionClicked(j jVar) {
                this.a.lambda$onCreate$1(jVar);
            }
        });
        createAddMoreButton(this.snowballHeader.getRightViewContainer());
        this.allowPullToRefresh = true;
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.offlineContentManager.clearRequests();
        this.offlineContentManager.setCurrentPosition(0);
        this.offlineContentManager.setEntitlements(null);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.OnScrollDownListener
    public void onExpandableListViewOnTop() {
        this.allowPullToRefresh = true;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.OnScrollDownListener
    public void onExpandableListViewScrollDown() {
        hideTopNavigationTray();
        this.allowPullToRefresh = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onMEPAccessCalendarClicked() {
        String calendarPath = this.couchbaseResourceManager.getCalendarPath("main-entrance-pass");
        if (!y.b(calendarPath)) {
            calendarPath = StringUtils.formatUrlForEnvironment(this.commerceHybridEnvironment.getHybridAdmissionCalendarUrl(), calendarPath, "passes/");
        }
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForHybridAdmissionCalendarAndroid", String.class), false)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(calendarPath)));
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(CommerceCalendarHybridActivity.createIntent(this, "mepAccessCalendar", calendarPath)).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).m());
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onMagicMobileClicked() {
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
        bVar.j(k.FOUNDATION.getLink());
        ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onMakeParkReservationClicked(String str) {
        if (y.b(str)) {
            return;
        }
        if (URLUtil.isValidUrl(str) || StringUtils.isDeepLinkValid(str)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    protected void onNewIntent(Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        d dVar = this.screenType;
        d dVar2 = d.FOUNDATION;
        if (dVar == dVar2) {
            intent.putExtra("aligator_extra_activity_type", (Serializable) dVar2);
            findViewById(R.id.tabContainer).setVisibility(0);
        }
        this.ticketsAndPassesConfigurationBundle = intent.getExtras();
        this.isLinkingSuccess = intent.getBooleanExtra("success", false);
        openTicketsAndPassesMainView(this.ticketsAndPassesConfigurationBundle);
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        if (this.isNotFoundViewDisplayed.booleanValue()) {
            return;
        }
        hideTopNavigationTray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        this.ctaEnabled = true;
        this.snowballHeader.setTitleContentDescription(this.title);
        setHeaderTitleAccessibilityFocusable(this.snowballHeader);
        if (this.isNotFoundViewDisplayed.booleanValue()) {
            openTicketsAndPassesMainView(this.ticketsAndPassesConfigurationBundle);
        }
        TicketsAndPassesAccessibilityUtil.setTitleAndAnnounceScreen(this, this.title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.views.HybridCalendarView.HybridCalendarListener
    public void onShowHybridCalendarClicked(String str, String str2) {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.e("ViewBlockoutCal", new Map.Entry[]{TicketsAndPassesConstants.ANALYTICS_CONTEXT_ENTRY_CATEGORY_TICKET_AND_PASS});
        ((com.disney.wdpro.commons.d) this).navigator.w(new TicketsAndPassesIntentsLauncher.HybridCalendarViewIntentBuilder(this, str, str2).build()).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).o().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesAdmissionCalendarClicked(String str) {
        String calendarPath = this.couchbaseResourceManager.getCalendarPath(str);
        if (y.b(calendarPath)) {
            calendarPath = this.couchbaseResourceManager.getCalendarPath("default");
            if (y.b(calendarPath)) {
                return;
            }
        }
        if (!y.b(calendarPath)) {
            calendarPath = StringUtils.formatUrlForEnvironment(this.commerceHybridEnvironment.getHybridAdmissionCalendarUrl(), calendarPath, "passes/");
        }
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForHybridAdmissionCalendarAndroid", String.class), false)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(calendarPath)));
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(CommerceCalendarHybridActivity.createIntent(this, "admissionCalendar", calendarPath)).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).m());
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesEmpty() {
        showTopNavigationTray();
        this.isNotFoundViewDisplayed = Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesModificationClick(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, String str2) {
        if (!y.b(str2) && (TicketsAndPassesStringUtils.isDeepLinkValid(str2) || URLUtil.isValidUrl(str2))) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
        } else {
            if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) {
                ((com.disney.wdpro.commons.d) this).navigator.o(this.ticketsAndPassesConfiguration.getTicketModificationNavigationEntry(listOfEntitlementsResponse, str));
                return;
            }
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            bVar.j("tickets/mods");
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesRenewAnnualPassClick(ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        if (y.b(str) || !(TicketsAndPassesStringUtils.isDeepLinkValid(str) || URLUtil.isValidUrl(str))) {
            ((com.disney.wdpro.commons.d) this).navigator.o(this.ticketsAndPassesConfiguration.getAPRenewalNavigationEntry((ListOfEntitlementsResponse) null));
        } else {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesReserveDaysClicked(String str) {
        String str2 = (String) this.remoteConfiguration.getAsType("minAppVersionFlexPassReservationsAndroid", String.class);
        if (this.ticketsAndPassesConfiguration.getThemePark().equals(DisneyThemePark.DLR) && this.appVersionUtils.b(str2, false)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.environment.getCMEReservationsUrl())));
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(CommerceCalendarHybridActivity.createIntent(this, "addReservation", str, (String) null)).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).m());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesTransferClick(Entitlement entitlement) {
        ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(new TicketsAndPassesIntentsLauncher.ReassignActivityBuilder(getApplicationContext(), entitlement).build()).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).o().m());
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesUpgradeAnnualPassClick(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment) {
        ((com.disney.wdpro.commons.d) this).navigator.o(this.ticketsAndPassesConfiguration.getAPUpgradeNavigationEntry(listOfEntitlementsResponse, str, fragment));
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesViewClickable(boolean z) {
        this.isTicketsAndPassesViewClickable = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onTicketsAndPassesViewOrCancelReservationClicked(String str, String str2) {
        String str3 = (String) this.remoteConfiguration.getAsType("minAppVersionFlexPassReservationsAndroid", String.class);
        if (this.ticketsAndPassesConfiguration.getThemePark().equals(DisneyThemePark.DLR) && this.appVersionUtils.b(str3, false)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.environment.getCMEReservationsUrl())));
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(CommerceCalendarHybridActivity.createIntent(this, "viewReservation", str, str2)).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).m());
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onUpgradePassClicked() {
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
        bVar.j("passes/my-passes");
        ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
    }

    public void setLinkingSuccess(boolean z) {
        this.isLinkingSuccess = z;
    }

    public boolean useThirdLevelAnimation() {
        return false;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.OnTicketsAndPassesViewListener
    public void onMagicMobileClicked(String str) {
        ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b(str).l().k());
    }

    private void hideTopNavigationTray() {
        hideTopNavigationTray(null);
    }
}
