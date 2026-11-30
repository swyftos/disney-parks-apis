package com.disney.wdpro.ticketsandpasses.ui.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.d;
import com.disney.wdpro.commons.deeplink.m0;
import com.disney.wdpro.commons.deeplink.n0;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsByPlans;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesIntentsLauncher;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Policy;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.adapters.PassportInfoAdapter;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.APRenewalDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.APUpgradeDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.AdmissionDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.BlockedEntitlementDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.CalendarDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.EntitlementOptionsDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.MagicMobileBannerDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.MediaReadinessModuleDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ModifiableExpiredTicketBannerDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.NoBlockOutDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.NoReservationDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ParkReservationDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.PassReminderDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ReservationDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketUsageDelegate;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate;
import com.disney.wdpro.ticketsandpasses.ui.listeners.ExpandableListViewOnScrollDownListener;
import com.disney.wdpro.ticketsandpasses.ui.listeners.OnGroupExpandedListener;
import com.disney.wdpro.ticketsandpasses.ui.listeners.OnScrollDownListener;
import com.disney.wdpro.ticketsandpasses.ui.listeners.ScrollFragmentNotifier;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesProfileManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesViewDelegateManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesViewDelegateManagerImpl;
import com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager;
import com.disney.wdpro.ticketsandpasses.utils.PtrDisplayMessageHeader;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDeepLinkUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class TicketsAndPassesViewFragment extends TicketsAndPassesViewBaseFragment implements TicketsAndPassesDelegateCallbackListener, ScrollFragmentNotifier {
    private static final int ACCESSIBILITY_SCANNER_DELAY = 1000;
    private static final float BARCODE_BRIGHTNESS = 0.8f;
    private static final int FIRST_POSITION_TO_DISPLAY = 0;
    private static final String FORMAT_CMS_KEY = "%@";
    private static final String FORMAT_KEY = "%s";
    private static final int LEGAL_CONTENT_EXPANDABLE_POSITION = 0;
    private AdmissionDelegate admissionDelegate;
    private APRenewalDelegate apRenewalDelegate;
    private APUpgradeDelegate apUpgradeDelegate;

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    private BlockedEntitlementDelegate blockedEntitlementDelegate;
    private Map<Entitlement.Type, TicketsAndPassesIntentsLauncher.CalendarType> calendarConfig;
    private CalendarData calendarData;
    private CalendarDelegate calendarDelegate;
    private String cmsContentEmptyState;
    private String cmsDeleteContactNumber;
    private String cmsDeleteErrorMessage;

    @Inject
    protected j commonsEnvironment;

    @Inject
    protected CouchbaseResourceManager couchbaseResourceManager;
    private String deeplinkVisualId;
    private TicketsAndPassesViewDelegateManager delegateManager;
    private ViewGroup emptyView;
    private EntitlementOptionsDelegate entitlementOptionsDelegate;
    private EntitlementViewPager entitlementViewPager;
    private View entitlementViewPagerOpacityLayer;
    private List<Entitlement> entitlements;

    @Inject
    protected TicketsAndPassesEnvironment environment;
    private List<String> expandableItemsContent;
    private List<String> expandableItemsTitle;
    private TextView finePrint;
    private LinearLayout finePrintLayout;
    private ViewGroup footerView;

    @Inject
    protected FriendManager friendManager;
    private String generalFinePrint;
    private TextView grayTickets;
    private ViewGroup headerView;
    private boolean isAPRenewalAvailable;
    private boolean isAPUpgradeAvailable;
    private boolean isDeleteAvailable;
    private boolean isFastPassEnabled;
    private boolean isLinkingSuccess;
    private boolean isOfflineCopy;
    private boolean isPassReminderAvailable;
    private boolean isTicketCountAvailable;
    private boolean isTicketModificationAvailable;
    private boolean isTicketTransferAvailable;
    private boolean isTouchingEntitlementPager;
    private long lastEvasRequestTime;
    private String lastLinkedEntitlementId;
    private KLinkManager linkManager;
    private ListOfEntitlementsResponse listOfEntitlementsResponse;
    private OnTicketsAndPassesViewListener listener;
    private OnScrollDownListener listenerOnScrollDown;
    private MagicMobileBannerDelegate magicMobileBannerDelegate;
    private MediaReadinessModuleDelegate mediaReadinessModuleDelegate;
    private ViewTreeObserver.OnScrollChangedListener mediaReadinessScrollChangedListener;
    private ModifiableExpiredTicketBannerDelegate modifiableExpiredTicketBannerDelegate;
    private NoBlockOutDelegate noBlockOutDelegate;
    private NoReservationDelegate noReservationDelegate;
    private float originalBrightness;
    private FrameLayout pagerFrameLayout;

    @Inject
    protected ParkHoursScheduleRepository parkHoursScheduleRepository;
    private ParkReservationDelegate parkReservationDelegate;
    private PassReminderDelegate passReminderDelegate;
    private ExpandableListView passportInfoExpListView;
    private PassportInfoAdapter passportInfoListAdapter;
    private TextView passportInfoTitle;
    private View passportInfoTitleView;
    private View policyBottomSeparator;
    private Map<Entitlement.Type, TicketsAndPassesIntentsLauncher.PolicyType> policyConfig;
    private TextView policyContent;
    private LinearLayout policyInfoLayout;
    private TextView policyTitle;
    private View policyTopSeparator;
    private PtrDisneyContainer ptrContainer;
    private PtrDisplayMessageHeader ptrDisplayMessageHeader;

    @Inject
    protected RemoteConfiguration remoteConfiguration;
    private ReservationDelegate reservationDelegate;
    private View rootView;
    private int settledPageUpdateCount;
    private TextView ticketCount;
    private TicketUsageDelegate ticketUsageDelegate;
    private TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private TextView ticketsNotFoundText;
    p ticketsSellableOnDate;

    @Inject
    protected TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper;
    private RelativeLayout vistaLoaderContainer;
    private boolean isListScrollable = true;
    private AtomicBoolean hasPendingFetch = new AtomicBoolean(false);
    private String errorMessageFromResult = "";
    private final OnGroupExpandedListener onGroupExpandedListener = new OnGroupExpandedListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.1
        @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.OnGroupExpandedListener
        public void onGroupExpanded(String str) {
            if (y.b(str)) {
                str = "";
            }
            if (str.equals(TicketsAndPassesViewFragment.this.couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle1")) && TicketsAndPassesViewFragment.this.ticketsAndPassesConfiguration.getThemePark() != DisneyThemePark.WDW) {
                ((f) TicketsAndPassesViewFragment.this).analyticsHelper.e("DontForgetPass_Expand", new Map.Entry[]{TicketsAndPassesConstants.ANALYTICS_CONTEXT_ENTRY_CATEGORY_TICKET_AND_PASS});
            } else {
                if (!str.equals(TicketsAndPassesViewFragment.this.couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle2")) || TicketsAndPassesViewFragment.this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) {
                    return;
                }
                ((f) TicketsAndPassesViewFragment.this).analyticsHelper.e("RenewPassport_Expand", new Map.Entry[]{TicketsAndPassesConstants.ANALYTICS_CONTEXT_ENTRY_CATEGORY_TICKET_AND_PASS});
            }
        }
    };
    private final ViewPager.j EntitlementViewPagerOnPageListener = new ViewPager.j() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.2
        int previousSettledPosition = 0;

        public void onPageScrollStateChanged(int i) {
            int currentItem;
            TicketsAndPassesViewFragment.this.setPullToRefreshEnabled(i == 0);
            if (i == 0 && (currentItem = TicketsAndPassesViewFragment.this.entitlementViewPager.getCurrentItem()) != this.previousSettledPosition) {
                TicketsAndPassesViewFragment.this.updateForSelectedEntitlement(currentItem);
                this.previousSettledPosition = currentItem;
            }
            if (TicketsAndPassesViewFragment.this.mediaReadinessModuleDelegate != null) {
                TicketsAndPassesViewFragment.this.mediaReadinessModuleDelegate.onPagerInteractionChanged(i != 0);
            }
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            TicketsAndPassesViewFragment.this.setViewPagerContentDescription();
        }
    };
    private final com.disney.wdpro.support.dialog.p.d errorFetchingTicketsAndPassesListener = new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.3
        public void onErrorBannerDismiss(String str) {
            if (TicketsAndPassesViewFragment.this.isAdded()) {
                TicketsAndPassesAccessibilityUtil.sendPostDelayForFocus(TicketsAndPassesViewFragment.this.getActivity(), TicketsAndPassesViewFragment.this.getActivity().getActionBarTitle(), 1000);
            }
            TicketsAndPassesViewFragment.this.errorMessageFromResult = "";
        }

        public void onErrorBannerRetry(String str) {
            TicketsAndPassesViewFragment.this.fetchTicketsAndPasses();
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$TicketsAndPassesIntentsLauncher$PolicyType;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.SHDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[TicketsAndPassesIntentsLauncher.PolicyType.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$TicketsAndPassesIntentsLauncher$PolicyType = iArr2;
            try {
                iArr2[TicketsAndPassesIntentsLauncher.PolicyType.NORMAL_POLICY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$TicketsAndPassesIntentsLauncher$PolicyType[TicketsAndPassesIntentsLauncher.PolicyType.EXPANDABLE_LIST_POLICY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$TicketsAndPassesIntentsLauncher$PolicyType[TicketsAndPassesIntentsLauncher.PolicyType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public interface OnTicketsAndPassesViewListener {
        void onMEPAccessCalendarClicked();

        void onMagicMobileClicked();

        void onMagicMobileClicked(String str);

        void onMakeParkReservationClicked(String str);

        void onTicketsAndPassesAdmissionCalendarClicked(String str);

        void onTicketsAndPassesEmpty();

        void onTicketsAndPassesModificationClick(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, String str2);

        void onTicketsAndPassesRenewAnnualPassClick(ListOfEntitlementsResponse listOfEntitlementsResponse, String str);

        void onTicketsAndPassesReserveDaysClicked(String str);

        void onTicketsAndPassesTransferClick(Entitlement entitlement);

        void onTicketsAndPassesUpgradeAnnualPassClick(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment);

        void onTicketsAndPassesViewClickable(boolean z);

        void onTicketsAndPassesViewOrCancelReservationClicked(String str, String str2);

        void onUpgradePassClicked();
    }

    private void cmsStaticStrings() {
        this.cmsContentEmptyState = this.couchbaseResourceManager.getEmptyStateString("emptyTicketsAndPassesMessage");
        this.cmsDeleteErrorMessage = this.couchbaseResourceManager.getErrorMessageString("deleteErrorMessage").replace("{{number}}", FORMAT_KEY);
        this.cmsDeleteContactNumber = this.couchbaseResourceManager.getErrorMessageString("deleteErrorMessageNumber");
    }

    private boolean copyHasContent(EntitlementsDataEvent entitlementsDataEvent) {
        List entitlements = entitlementsDataEvent.getEntitlements();
        return (entitlements == null || entitlements.isEmpty()) ? false : true;
    }

    private void disablePolicyView(Entitlement entitlement) {
        refreshAdapter(false);
        this.passportInfoTitle.setVisibility(8);
        LinearLayout linearLayout = this.policyInfoLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        showFinePrintFromCouchbase(entitlement);
    }

    private void displayDetailFromEntitlementsPosition(int i) {
        displayOptionalFeature(i);
        displayPolicyInfo(i);
    }

    private void displayOptionalFeature(int i) {
        TextView textView = this.ticketCount;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        this.ticketCount.setText(this.couchbaseResourceManager.getEntitlementCarouselString("paginationFormatter").replace("{{currentEntitlement}}", String.valueOf(i + 1)).replace("{{totalEntitlement}}", String.valueOf(this.entitlements.size())));
    }

    private void displayPolicyInfo(int i) {
        TicketsAndPassesIntentsLauncher.PolicyType policyType = this.policyConfig.get(this.entitlements.get(i).getType());
        if (policyType == null) {
            policyType = this.entitlements.get(i) instanceof MainEntrancePassEntitlement ? TicketsAndPassesIntentsLauncher.PolicyType.NORMAL_POLICY : TicketsAndPassesIntentsLauncher.PolicyType.NONE;
        }
        int i2 = AnonymousClass6.$SwitchMap$com$disney$wdpro$ticketsandpasses$TicketsAndPassesIntentsLauncher$PolicyType[policyType.ordinal()];
        if (i2 == 1) {
            showNormalPolicy(i);
        } else if (i2 != 2) {
            disablePolicyView(this.entitlements.get(i));
        } else {
            showExpandableList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchTicketsAndPasses() {
        String userSwid = getUserSwid();
        DisneyThemePark themePark = this.ticketsAndPassesConfiguration.getThemePark();
        if (y.b(userSwid)) {
            return;
        }
        MediaReadinessModuleDelegate mediaReadinessModuleDelegate = this.mediaReadinessModuleDelegate;
        if (mediaReadinessModuleDelegate != null) {
            mediaReadinessModuleDelegate.clearEntitlementModuleCache();
        }
        if (!this.offlineContentManager.isServiceReachable()) {
            this.hasPendingFetch.set(true);
        }
        if (!this.ptrContainer.isRefreshing() && this.offlineContentManager.hasOfflineCopyExpired()) {
            showProgress(this.couchbaseResourceManager.getGeneralLabelsString("loadingLabel"));
        }
        this.offlineContentManager.fetchTicketsAndPasses(userSwid, this.ticketsSellableOnDate, themePark);
    }

    private void focusEntitlementViewPagerOnVisualId(String str) {
        for (Entitlement entitlement : this.entitlements) {
            String entitlementId = entitlement.getEntitlementId();
            if (entitlementId != null && TicketsAndPassesStringUtils.visualIdsMatch(entitlementId, str)) {
                this.entitlementViewPager.setCurrentItem(this.entitlements.indexOf(entitlement));
                if (TextUtils.isEmpty(this.lastLinkedEntitlementId)) {
                    this.deeplinkVisualId = null;
                    return;
                } else {
                    this.lastLinkedEntitlementId = null;
                    return;
                }
            }
        }
    }

    private List<Entitlement> getRenewableEntitlements() {
        ArrayList arrayListI = q1.i();
        Iterator<Entitlement> it = this.entitlements.iterator();
        while (it.hasNext()) {
            AnnualPass annualPass = (Entitlement) it.next();
            if (annualPass.getType() == Entitlement.Type.ANNUAL_PASS) {
                AnnualPass annualPass2 = annualPass;
                if (annualPass2.isRenewable() && !annualPass2.isSkipRenewal() && !"BLOCKED".equals(annualPass.getStatus())) {
                    arrayListI.add(annualPass);
                }
            }
        }
        return arrayListI;
    }

    private List<Entitlement> getUpgradeableEntitlements() {
        ArrayList arrayListI = q1.i();
        Iterator<Entitlement> it = this.entitlements.iterator();
        while (it.hasNext()) {
            TicketEntitlement ticketEntitlement = (Entitlement) it.next();
            if ((ticketEntitlement instanceof TicketEntitlement) && ticketEntitlement.isUpgradable()) {
                arrayListI.add(ticketEntitlement);
            }
        }
        return arrayListI;
    }

    private void hideTicketsAndPassesContent() {
        this.passportInfoExpListView.setVisibility(8);
    }

    private ViewGroup initFooterView(LayoutInflater layoutInflater) {
        if (!this.policyConfig.containsValue(TicketsAndPassesIntentsLauncher.PolicyType.NORMAL_POLICY) && !this.policyConfig.containsValue(TicketsAndPassesIntentsLauncher.PolicyType.NONE)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) layoutInflater.inflate(R.layout.include_tickets_and_passes_footer_view, (ViewGroup) this.passportInfoExpListView, false);
        this.footerView = viewGroup;
        this.policyInfoLayout = (LinearLayout) viewGroup.findViewById(R.id.tickets_and_passes_policy_info_layout);
        this.finePrintLayout = (LinearLayout) this.footerView.findViewById(R.id.tickets_and_passes_fine_print_layout);
        this.policyTopSeparator = this.footerView.findViewById(R.id.txt_policy_top_separator);
        this.policyBottomSeparator = this.footerView.findViewById(R.id.txt_policy_bottom_separator);
        this.policyTitle = (TextView) this.footerView.findViewById(R.id.txt_policy_title);
        this.policyContent = (TextView) this.footerView.findViewById(R.id.txt_policy_content);
        this.finePrint = (TextView) this.footerView.findViewById(R.id.txt_fine_print);
        return this.footerView;
    }

    private void initHeaderView() {
        this.entitlementViewPager = (EntitlementViewPager) this.headerView.findViewById(R.id.view_pager);
        this.pagerFrameLayout = (FrameLayout) this.headerView.findViewById(R.id.pagerFrameLayout);
        String str = (String) this.remoteConfiguration.getAsType("minAppVersionForTicketsAndPassesBarcode", String.class);
        String str2 = (String) this.remoteConfiguration.getAsType("minAppVersionForEntitlementDaysClassification", String.class);
        String str3 = (String) this.remoteConfiguration.getAsType("minAppVersionForBlockedPassesBarcode", String.class);
        String str4 = (String) this.remoteConfiguration.getAsType("minAppVersionForTEP3", String.class);
        this.entitlementViewPager.setData(this.couchbaseResourceManager, this.entitlements, this.ticketsAndPassesConfiguration.getThemePark(), this.isFastPassEnabled, this.appVersionUtils.b(str, false), new EntitlementViewPager.OnSeeImportantDetailsClickedListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.a
            @Override // com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager.OnSeeImportantDetailsClickedListener
            public final void onClick() {
                this.a.lambda$initHeaderView$0();
            }
        }, this.appVersionUtils.b(str2, false), this.appVersionUtils.b(str3, false), this.parkHoursScheduleRepository, this.appVersionUtils.b(str4, false));
        final int scaledTouchSlop = ViewConfiguration.get(requireContext()).getScaledTouchSlop();
        final float[] fArr = new float[1];
        final float[] fArr2 = new float[1];
        this.entitlementViewPager.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.lambda$initHeaderView$1(fArr, fArr2, scaledTouchSlop, view, motionEvent);
            }
        });
        this.entitlementViewPager.addOnPageChangeListener(this.EntitlementViewPagerOnPageListener);
        int currentPosition = this.offlineContentManager.getCurrentPosition();
        if (currentPosition < this.entitlements.size()) {
            this.entitlementViewPager.setCurrentItem(currentPosition);
        }
        this.entitlementViewPagerOpacityLayer = this.headerView.findViewById(R.id.view_pager_opacity_layer);
        initTicketCountFeature(this.isTicketCountAvailable);
    }

    private void initTicketCountFeature(boolean z) {
        if (z) {
            TextView textView = (TextView) this.headerView.findViewById(R.id.tickets_and_passes_ticket_count);
            this.ticketCount = textView;
            textView.setVisibility(0);
        }
    }

    private void initializeScrollListener() {
        this.passportInfoExpListView.setOnScrollListener(new ExpandableListViewOnScrollDownListener(this.listenerOnScrollDown));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initHeaderView$0() {
        this.passportInfoExpListView.smoothScrollBy(this.entitlementViewPager.getHeight() + this.entitlementOptionsDelegate.getEntitlementOptionsHeight(), GuestParkingDetailRepositoryImpl.OK_STATUS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    public /* synthetic */ boolean lambda$initHeaderView$1(float[] fArr, float[] fArr2, int i, View view, MotionEvent motionEvent) {
        ViewParent parent = view.getParent();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            fArr[0] = motionEvent.getX();
            fArr2[0] = motionEvent.getY();
            this.isTouchingEntitlementPager = true;
            setPullToRefreshEnabled(false);
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked == 1) {
            this.isTouchingEntitlementPager = false;
            setPullToRefreshEnabled(true);
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr2[0];
            float f = i;
            if (Math.abs(x) > f && Math.abs(x) > Math.abs(y)) {
                setPullToRefreshEnabled(false);
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if (Math.abs(y) > f && Math.abs(y) > Math.abs(x)) {
                if (y > 0.0f) {
                    setPullToRefreshEnabled(false);
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else {
                    setPullToRefreshEnabled(true);
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        } else if (actionMasked == 3) {
            this.isTouchingEntitlementPager = false;
            setPullToRefreshEnabled(true);
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }
        return false;
    }

    public static TicketsAndPassesViewFragment newInstance(Bundle bundle) {
        TicketsAndPassesViewFragment ticketsAndPassesViewFragment = new TicketsAndPassesViewFragment();
        ticketsAndPassesViewFragment.setArguments(bundle);
        return ticketsAndPassesViewFragment;
    }

    private void preparePassportInfo() {
        this.passportInfoExpListView.setChildIndicator(null);
        this.passportInfoExpListView.setDivider(null);
        this.expandableItemsTitle = new ArrayList();
        this.expandableItemsContent = new ArrayList();
        this.expandableItemsTitle.add(this.couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle1"));
        this.expandableItemsTitle.add(this.couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle2"));
        if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR) {
            this.expandableItemsContent.add(this.couchbaseResourceManager.getPassportdetailString("passportDetailItemDescription1"));
        }
        this.expandableItemsContent.add(this.couchbaseResourceManager.getPassportdetailString("passportDetailItemDescription2"));
        this.expandableItemsContent.add(this.couchbaseResourceManager.getPassportdetailString("passportDetailItemDescription3"));
        this.expandableItemsTitle.add(this.couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle3"));
    }

    private void refreshAdapter(boolean z) {
        if (this.passportInfoExpListView.getAdapter() != null) {
            ((PassportInfoAdapter) this.passportInfoExpListView.getExpandableListAdapter()).showPassportInfoContent(z);
            return;
        }
        PassportInfoAdapter passportInfoAdapter = new PassportInfoAdapter(getActivity(), this.expandableItemsTitle, this.expandableItemsContent, this.couchbaseResourceManager);
        this.passportInfoListAdapter = passportInfoAdapter;
        this.passportInfoExpListView.setAdapter(passportInfoAdapter);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    private void setMyTicketsAndPassesScreenBrightness(boolean z) {
        float f;
        if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR) {
            WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
            if (z) {
                f = this.originalBrightness;
            } else {
                float f2 = this.originalBrightness;
                f = BARCODE_BRIGHTNESS;
                if (f2 >= BARCODE_BRIGHTNESS) {
                    f = this.originalBrightness;
                }
            }
            attributes.screenBrightness = f;
            getActivity().getWindow().setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPullToRefreshEnabled(boolean z) {
        PtrDisneyContainer ptrDisneyContainer = this.ptrContainer;
        if (ptrDisneyContainer != null) {
            ptrDisneyContainer.setEnablePtr(z && !this.isTouchingEntitlementPager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setViewPagerContentDescription() {
        if (TicketsAndPassesAccessibilityUtil.isAccessibilityEnabled((Activity) requireActivity())) {
            this.pagerFrameLayout.setContentDescription(TicketsAndPassesAccessibilityUtil.getContentDescription(this.entitlementViewPager.getCurrentItem()));
            this.pagerFrameLayout.requestFocus();
            this.pagerFrameLayout.sendAccessibilityEvent(32768);
        }
    }

    private void showExpandableList() {
        this.policyBottomSeparator.setVisibility(0);
        this.passportInfoTitle.setVisibility(0);
        refreshAdapter(true);
        LinearLayout linearLayout = this.policyInfoLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.finePrintLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    private void showFinePrintFromCouchbase(Entitlement entitlement) {
        if (this.finePrintLayout == null) {
            return;
        }
        String id = entitlement.getCategory().getId();
        id.getClass();
        switch (id) {
            case "SpecialEvent":
                this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerSpecialEvent");
                break;
            case "NBAExperience":
                this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerNBAExperience");
                break;
            case "CastAdmissions":
                this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerMainEntrancePass");
                break;
            case "Parking":
                this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerParking");
                break;
            case "AnnualPass":
                this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerAnnualPass");
                break;
            case "WaterPark":
                this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerWaterPark");
                break;
            case "ThemePark":
                if (!(entitlement instanceof TicketEntitlement) || !((TicketEntitlement) entitlement).isMainEntrancePass()) {
                    this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerThemePark");
                    break;
                } else {
                    this.generalFinePrint = this.couchbaseResourceManager.getBottomDisclaimerString("disclaimerMainEntrancePass");
                    break;
                }
                break;
        }
        this.finePrint.setText(this.generalFinePrint);
        this.finePrint.setMovementMethod(LinkMovementMethod.getInstance());
        this.finePrintLayout.setVisibility(0);
    }

    private void showNormalPolicy(int i) {
        this.passportInfoTitle.setVisibility(8);
        refreshAdapter(false);
        if (this.policyTitle == null) {
            return;
        }
        Policy policy = (Entitlement) this.entitlements.get(i);
        if (policy instanceof Policy) {
            Policy policy2 = policy;
            this.policyTitle.setText(y.e(policy2.getPolicyTitle()));
            this.policyContent.setText(TicketsAndPassesStringUtils.getTextforHtml(y.e(policy2.getPolicyContent())));
            if (y.b(policy2.getPolicyContent()) || (policy instanceof AnnualPassEntitlement)) {
                if (policy instanceof MainEntrancePassEntitlement) {
                    this.policyBottomSeparator.setVisibility(0);
                } else {
                    this.policyBottomSeparator.setVisibility(8);
                }
                this.policyTopSeparator.setVisibility(8);
                this.policyTitle.setVisibility(8);
                this.policyContent.setVisibility(8);
            } else {
                if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) {
                    this.policyTopSeparator.setVisibility(0);
                } else {
                    this.policyTopSeparator.setVisibility(8);
                }
                this.policyBottomSeparator.setVisibility(0);
                this.policyTitle.setVisibility(0);
                this.policyContent.setVisibility(0);
            }
            if (policy2.getFinePrint() != null) {
                this.finePrint.setText(TicketsAndPassesStringUtils.getTextforHtml(policy2.getFinePrint()));
                this.finePrint.setMovementMethod(LinkMovementMethod.getInstance());
                this.finePrintLayout.setVisibility(0);
            } else {
                showFinePrintFromCouchbase(policy);
            }
            this.policyInfoLayout.setVisibility(0);
        }
    }

    private void showTicketsAndPassesContent() {
        this.passportInfoExpListView.setVisibility(0);
    }

    private void syncAndUpdateDelegates(Entitlement entitlement) {
        syncEntitlementOptionsFooterSeparator();
        this.delegateManager.update(entitlement);
    }

    private void syncEntitlementOptionsFooterSeparator() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (this.entitlementOptionsDelegate == null) {
            return;
        }
        this.entitlementOptionsDelegate.setFooterFinePrintSeparatorVisible((this.policyTopSeparator != null && (linearLayout2 = this.policyInfoLayout) != null && linearLayout2.getVisibility() == 0 && this.policyTopSeparator.getVisibility() == 0) || (this.policyBottomSeparator != null && (linearLayout = this.finePrintLayout) != null && linearLayout.getVisibility() == 0 && this.policyBottomSeparator.getVisibility() == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateForSelectedEntitlement(int i) {
        synchronized (this.entitlements) {
            if (i >= 0) {
                if (i < this.entitlements.size()) {
                    try {
                        displayDetailFromEntitlementsPosition(i);
                        Entitlement entitlement = this.entitlements.get(i);
                        syncAndUpdateDelegates(entitlement);
                        this.settledPageUpdateCount++;
                        Boolean boolIsTodayBlockout = TicketsAndPassesDateUtils.isTodayBlockout(this.listOfEntitlementsResponse, entitlement, this.time);
                        boolIsTodayBlockout.booleanValue();
                        ((f) this).analyticsHelper.b("ViewedTicket", TicketsAndPassesAnalyticsUtils.getAnalyticsContextData(((f) this).analyticsHelper, entitlement, this.time, boolIsTodayBlockout));
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }
        }
    }

    private void updateTicketsAndPassesNotFoundText() {
        this.isFastPassEnabled = getActivity().isFastPassEnabled();
        int i = AnonymousClass6.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.ticketsAndPassesConfiguration.getThemePark().ordinal()];
        if (i == 1) {
            this.ticketsNotFoundText.setText(R.string.shdr_tickets_and_passes_not_found);
            this.ticketsNotFoundText.setContentDescription(getString(R.string.shdr_tickets_and_passes_not_found));
        } else if (i != 2) {
            Spanned textforHtml = TicketsAndPassesStringUtils.getTextforHtml(this.cmsContentEmptyState);
            this.ticketsNotFoundText.setText(textforHtml);
            this.ticketsNotFoundText.setContentDescription(textforHtml);
        } else {
            Spanned textforHtml2 = TicketsAndPassesStringUtils.getTextforHtml(String.format(this.cmsContentEmptyState, this.isFastPassEnabled ? getString(R.string.tickets_and_passes_not_found_text) : getString(R.string.tickets_and_passes_not_found_passes_text)));
            this.ticketsNotFoundText.setText(textforHtml2);
            this.ticketsNotFoundText.setContentDescription(textforHtml2);
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void hideDeleteConfirmation() {
        setListContentState(true);
        this.entitlementOptionsDelegate.hideDeleteConfirmation();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    protected void hideProgress() {
        super.hideProgress();
        this.vistaLoaderContainer.setVisibility(8);
    }

    public void initPtrContainer() {
        final String config = this.couchbaseResourceManager.getConfig("minSecondsBetweenEntitlementRefresh");
        this.ptrDisplayMessageHeader = new PtrDisplayMessageHeader(getContext());
        PtrDisneyContainer ptrDisneyContainerFindViewById = this.rootView.findViewById(R.id.ptr_container);
        this.ptrContainer = ptrDisneyContainerFindViewById;
        ptrDisneyContainerFindViewById.addPtrUIHandler(this.ptrDisplayMessageHeader);
        this.ptrContainer.setEnablePtr(true);
        this.ptrContainer.setHeaderView(this.ptrDisplayMessageHeader);
        this.ptrContainer.disableWhenHorizontalMove(true);
        this.ptrContainer.setPtrHandler(new d90.b() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.5
            public boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
                int iIntValue;
                try {
                    iIntValue = y.b(config) ? 0 : Integer.valueOf(config).intValue();
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                return (TicketsAndPassesViewFragment.this.lastEvasRequestTime == 0 || (System.currentTimeMillis() - TicketsAndPassesViewFragment.this.lastEvasRequestTime) / 1000 >= ((long) iIntValue)) && TicketsAndPassesViewFragment.this.getActivity().getAllowPullToRefresh() && d90.a.b(ptrBaseContainer, view, view2);
            }

            public void onRefreshBegin(PtrBaseContainer ptrBaseContainer) {
                TicketsAndPassesAccessibilityUtil.sendAccessibilityEvent((AccessibilityManager) TicketsAndPassesViewFragment.this.getActivity().getSystemService("accessibility"), TicketsAndPassesViewFragment.this.couchbaseResourceManager.getAccessibilityLabelsString("refreshProgressAccessibilityLabel"), 16384);
                TicketsAndPassesViewFragment.this.fetchTicketsAndPasses();
                TicketsAndPassesViewFragment.this.lastEvasRequestTime = System.currentTimeMillis();
            }

            public /* bridge */ /* synthetic */ void onRefreshFinish() {
                super.onRefreshFinish();
            }
        });
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public boolean isOfflineCopy() {
        return this.isOfflineCopy;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onAPUpgradeListener(String str) {
        this.listener.onTicketsAndPassesUpgradeAnnualPassClick(this.listOfEntitlementsResponse, str, this);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.ticketsSellableOnDate = getActivity().getIntent().getExtras().getSerializable(TicketAndPassesServiceConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY);
        updateTicketsAndPassesNotFoundText();
        super.showProgress(this.couchbaseResourceManager.getGeneralLabelsString("loadingLabel"));
        this.offlineContentManager.fetchProfile();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 2) {
            super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        } else if (i2 == 1234) {
            this.errorMessageFromResult = getString(R.string.tickets_and_passes_tickets_passes_no_longer_upgradable);
        } else {
            if (i2 != 1235) {
                return;
            }
            this.errorMessageFromResult = getString(R.string.tickets_and_passes_tickets_passes_missing_entitlement_id);
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onAdmissionCalendarClicked(String str) {
        this.listener.onTicketsAndPassesAdmissionCalendarClicked(str);
    }

    public void onAttach(Activity activity) {
        super/*androidx.fragment.app.Fragment*/.onAttach(activity);
        getActivity().getApplicationContext().getTicketsAndPassesComponent().inject(this);
        try {
            this.listener = (OnTicketsAndPassesViewListener) OnTicketsAndPassesViewListener.class.cast(activity);
            try {
                this.listenerOnScrollDown = (OnScrollDownListener) OnScrollDownListener.class.cast(activity);
            } catch (ClassCastException unused) {
                throw new ClassCastException(activity.toString() + " must implement OnScrollDownListener");
            }
        } catch (ClassCastException unused2) {
            throw new ClassCastException(activity.toString() + " must implement OnTicketsAndPassesViewListener");
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onCancelDeleteClickedListener(Entitlement entitlement) {
        setListContentState(true);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.entitlements = this.offlineContentManager.getEntitlements();
        this.calendarData = new CalendarData();
        Bundle arguments = getArguments();
        this.calendarConfig = (Map) arguments.getSerializable("calendarConfig");
        this.policyConfig = (Map) arguments.getSerializable("policyConfig");
        this.isDeleteAvailable = arguments.getBoolean("isDeleteAvailable");
        this.isTicketCountAvailable = arguments.getBoolean("isTicketCountAvailable");
        this.isTicketTransferAvailable = arguments.getBoolean("isTicketTransferAvailable");
        this.isTicketModificationAvailable = arguments.getBoolean("isTicketModificationAvailable");
        this.isPassReminderAvailable = arguments.getBoolean("isPassReminderAvailable");
        this.isAPRenewalAvailable = arguments.getBoolean("isAPRenewalAvailable");
        this.isFastPassEnabled = arguments.getBoolean("isFastPassAvailable", false);
        this.isAPUpgradeAvailable = arguments.getBoolean("isAPUpgradeAvailable");
        this.deeplinkVisualId = arguments.getString("deeplinkVisualId");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TicketsAndPassesViewFragment ticketsAndPassesViewFragment;
        LayoutInflater layoutInflater2;
        TicketsAndPassesViewFragment ticketsAndPassesViewFragment2;
        TicketsAndPassesViewFragment ticketsAndPassesViewFragment3 = this;
        ticketsAndPassesViewFragment3.ticketsAndPassesConfiguration = ticketsAndPassesViewFragment3.getActivity().getTicketsAndPassesConfiguration();
        ticketsAndPassesViewFragment3.linkManager = ticketsAndPassesViewFragment3.getActivity().getLinkManager();
        ArrayList arrayListI = q1.i();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_view, viewGroup, false);
        ticketsAndPassesViewFragment3.rootView = viewInflate;
        ExpandableListView expandableListView = (ExpandableListView) viewInflate.findViewById(R.id.expandable_passport_info);
        ticketsAndPassesViewFragment3.passportInfoExpListView = expandableListView;
        expandableListView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TicketsAndPassesViewFragment.this.isListScrollable) {
                    return false;
                }
                return motionEvent.getAction() == 2 || motionEvent.getAction() == 8;
            }
        });
        ticketsAndPassesViewFragment3.preparePassportInfo();
        ticketsAndPassesViewFragment3.cmsStaticStrings();
        ticketsAndPassesViewFragment3.passportInfoListAdapter = new PassportInfoAdapter(ticketsAndPassesViewFragment3.getActivity(), ticketsAndPassesViewFragment3.expandableItemsTitle, ticketsAndPassesViewFragment3.expandableItemsContent, ticketsAndPassesViewFragment3.couchbaseResourceManager);
        ticketsAndPassesViewFragment3.emptyView = (ViewGroup) ticketsAndPassesViewFragment3.rootView.findViewById(R.id.empty_container);
        ticketsAndPassesViewFragment3.ticketsNotFoundText = (TextView) ticketsAndPassesViewFragment3.rootView.findViewById(R.id.txt_tickets_and_passes_not_found);
        ticketsAndPassesViewFragment3.grayTickets = (TextView) ticketsAndPassesViewFragment3.rootView.findViewById(R.id.img_gray_tickets);
        ticketsAndPassesViewFragment3.headerView = (ViewGroup) layoutInflater.inflate(R.layout.include_tickets_and_passes_header_view, (ViewGroup) ticketsAndPassesViewFragment3.passportInfoExpListView, false);
        ticketsAndPassesViewFragment3.initHeaderView();
        ParkReservationDelegate parkReservationDelegate = new ParkReservationDelegate(layoutInflater, ticketsAndPassesViewFragment3.headerView, ticketsAndPassesViewFragment3.time, ticketsAndPassesViewFragment3.couchbaseResourceManager, ticketsAndPassesViewFragment3.remoteConfiguration, ticketsAndPassesViewFragment3.appVersionUtils, ((f) ticketsAndPassesViewFragment3).analyticsHelper, ticketsAndPassesViewFragment3.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment3.getUserSwid());
        ticketsAndPassesViewFragment3.parkReservationDelegate = parkReservationDelegate;
        arrayListI.add(parkReservationDelegate);
        ViewGroup viewGroup2 = ticketsAndPassesViewFragment3.headerView;
        x xVar = ticketsAndPassesViewFragment3.time;
        CouchbaseResourceManager couchbaseResourceManager = ticketsAndPassesViewFragment3.couchbaseResourceManager;
        RemoteConfiguration remoteConfiguration = ticketsAndPassesViewFragment3.remoteConfiguration;
        com.disney.wdpro.commons.utils.a aVar = ticketsAndPassesViewFragment3.appVersionUtils;
        k kVar = ((f) ticketsAndPassesViewFragment3).analyticsHelper;
        DisneyThemePark themePark = ticketsAndPassesViewFragment3.ticketsAndPassesConfiguration.getThemePark();
        DisneyThemePark disneyThemePark = DisneyThemePark.WDW;
        AdmissionDelegate admissionDelegate = new AdmissionDelegate(layoutInflater, viewGroup2, xVar, couchbaseResourceManager, remoteConfiguration, aVar, kVar, themePark == disneyThemePark);
        ticketsAndPassesViewFragment3.admissionDelegate = admissionDelegate;
        arrayListI.add(admissionDelegate);
        if (ticketsAndPassesViewFragment3.couchbaseResourceManager.isMediaReadinessModuleEnabled()) {
            MediaReadinessModuleDelegate mediaReadinessModuleDelegate = new MediaReadinessModuleDelegate(layoutInflater, ticketsAndPassesViewFragment3.headerView, ticketsAndPassesViewFragment3.getChildFragmentManager(), ticketsAndPassesViewFragment3.time, ticketsAndPassesViewFragment3.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment3.couchbaseResourceManager, ticketsAndPassesViewFragment3.getUserSwid());
            ticketsAndPassesViewFragment3.mediaReadinessModuleDelegate = mediaReadinessModuleDelegate;
            arrayListI.add(mediaReadinessModuleDelegate);
        } else {
            MagicMobileBannerDelegate magicMobileBannerDelegate = new MagicMobileBannerDelegate(layoutInflater, ticketsAndPassesViewFragment3.headerView, ticketsAndPassesViewFragment3.time, ticketsAndPassesViewFragment3, ((f) ticketsAndPassesViewFragment3).analyticsHelper, ticketsAndPassesViewFragment3.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment3.couchbaseResourceManager, ticketsAndPassesViewFragment3.getUserSwid());
            ticketsAndPassesViewFragment3 = ticketsAndPassesViewFragment3;
            ticketsAndPassesViewFragment3.magicMobileBannerDelegate = magicMobileBannerDelegate;
            arrayListI.add(magicMobileBannerDelegate);
        }
        if (ticketsAndPassesViewFragment3.isAPRenewalAvailable) {
            APRenewalDelegate aPRenewalDelegate = new APRenewalDelegate(layoutInflater, ticketsAndPassesViewFragment3.headerView, ticketsAndPassesViewFragment3, ((f) ticketsAndPassesViewFragment3).analyticsHelper, ticketsAndPassesViewFragment3.entitlements, ticketsAndPassesViewFragment3.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment3.couchbaseResourceManager);
            ticketsAndPassesViewFragment = ticketsAndPassesViewFragment3;
            ticketsAndPassesViewFragment.apRenewalDelegate = aPRenewalDelegate;
            arrayListI.add(aPRenewalDelegate);
        } else {
            ticketsAndPassesViewFragment = ticketsAndPassesViewFragment3;
        }
        if (ticketsAndPassesViewFragment.isPassReminderAvailable) {
            PassReminderDelegate passReminderDelegate = new PassReminderDelegate(layoutInflater, ticketsAndPassesViewFragment.headerView, ticketsAndPassesViewFragment.getUserSwid(), ticketsAndPassesViewFragment.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment.couchbaseResourceManager);
            ticketsAndPassesViewFragment.passReminderDelegate = passReminderDelegate;
            arrayListI.add(passReminderDelegate);
        }
        String str = (String) ticketsAndPassesViewFragment.remoteConfiguration.getAsType("minAppVersionForCombinedApAndTicketUpgrades", String.class);
        String str2 = (String) ticketsAndPassesViewFragment.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class);
        boolean zB = ticketsAndPassesViewFragment.appVersionUtils.b(str, false);
        boolean zEquals = Boolean.TRUE.equals(ticketsAndPassesViewFragment.remoteConfiguration.getAsType("enableTicketUpgrades", Boolean.class));
        boolean zB2 = ticketsAndPassesViewFragment.appVersionUtils.b(str2, false);
        if (ticketsAndPassesViewFragment.isAPUpgradeAvailable || (zB && zEquals && zB2)) {
            TicketsAndPassesViewFragment ticketsAndPassesViewFragment4 = ticketsAndPassesViewFragment;
            layoutInflater2 = layoutInflater;
            APUpgradeDelegate aPUpgradeDelegate = new APUpgradeDelegate(layoutInflater2, ticketsAndPassesViewFragment.headerView, ticketsAndPassesViewFragment4, ((f) ticketsAndPassesViewFragment).analyticsHelper, ticketsAndPassesViewFragment.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment.couchbaseResourceManager, ticketsAndPassesViewFragment.remoteConfiguration, ticketsAndPassesViewFragment.appVersionUtils);
            ticketsAndPassesViewFragment2 = ticketsAndPassesViewFragment4;
            ticketsAndPassesViewFragment2.apUpgradeDelegate = aPUpgradeDelegate;
            arrayListI.add(aPUpgradeDelegate);
        } else {
            layoutInflater2 = layoutInflater;
            ticketsAndPassesViewFragment2 = ticketsAndPassesViewFragment;
        }
        View viewInflate2 = layoutInflater2.inflate(R.layout.include_passport_info_title_view, (ViewGroup) ticketsAndPassesViewFragment2.passportInfoExpListView, false);
        ticketsAndPassesViewFragment2.passportInfoTitleView = viewInflate2;
        ticketsAndPassesViewFragment2.passportInfoTitle = (TextView) viewInflate2.findViewById(R.id.txt_my_passport_info);
        DisneyThemePark themePark2 = ticketsAndPassesViewFragment2.ticketsAndPassesConfiguration.getThemePark();
        DisneyThemePark disneyThemePark2 = DisneyThemePark.DLR;
        if (themePark2.equals(disneyThemePark2)) {
            ticketsAndPassesViewFragment2.passportInfoTitle.setText(ticketsAndPassesViewFragment2.couchbaseResourceManager.getPassportdetailString("passportDetailTitle"));
        }
        ticketsAndPassesViewFragment2.footerView = initFooterView(layoutInflater);
        ticketsAndPassesViewFragment2.vistaLoaderContainer = (RelativeLayout) ticketsAndPassesViewFragment2.getActivity().findViewById(R.id.tickets_and_passes_view_loader);
        ticketsAndPassesViewFragment2.passportInfoExpListView.addHeaderView(ticketsAndPassesViewFragment2.headerView);
        ticketsAndPassesViewFragment2.passportInfoExpListView.addHeaderView(ticketsAndPassesViewFragment2.passportInfoTitleView);
        BlockedEntitlementDelegate blockedEntitlementDelegate = new BlockedEntitlementDelegate(layoutInflater2, ticketsAndPassesViewFragment2.headerView, ticketsAndPassesViewFragment2.couchbaseResourceManager, ticketsAndPassesViewFragment2.ticketsAndPassesConfiguration.getThemePark() == disneyThemePark);
        ticketsAndPassesViewFragment2.blockedEntitlementDelegate = blockedEntitlementDelegate;
        arrayListI.add(blockedEntitlementDelegate);
        NoBlockOutDelegate noBlockOutDelegate = new NoBlockOutDelegate(layoutInflater2, ticketsAndPassesViewFragment2.headerView, ticketsAndPassesViewFragment2.calendarData, ((f) ticketsAndPassesViewFragment2).analyticsHelper, ticketsAndPassesViewFragment2.remoteConfiguration, ticketsAndPassesViewFragment2.appVersionUtils, ticketsAndPassesViewFragment2.couchbaseResourceManager);
        ticketsAndPassesViewFragment2.noBlockOutDelegate = noBlockOutDelegate;
        arrayListI.add(noBlockOutDelegate);
        TicketsAndPassesViewFragment ticketsAndPassesViewFragment5 = ticketsAndPassesViewFragment2;
        ModifiableExpiredTicketBannerDelegate modifiableExpiredTicketBannerDelegate = new ModifiableExpiredTicketBannerDelegate(layoutInflater, ticketsAndPassesViewFragment2.headerView, ticketsAndPassesViewFragment5, ((f) ticketsAndPassesViewFragment2).analyticsHelper, ticketsAndPassesViewFragment2.ticketsAndPassesConfiguration.getThemePark(), ticketsAndPassesViewFragment2.couchbaseResourceManager, ticketsAndPassesViewFragment2.remoteConfiguration, ticketsAndPassesViewFragment2.appVersionUtils, ticketsAndPassesViewFragment2.time);
        ticketsAndPassesViewFragment5.modifiableExpiredTicketBannerDelegate = modifiableExpiredTicketBannerDelegate;
        arrayListI.add(modifiableExpiredTicketBannerDelegate);
        EntitlementOptionsDelegate entitlementOptionsDelegate = new EntitlementOptionsDelegate(layoutInflater, ticketsAndPassesViewFragment5.headerView, ticketsAndPassesViewFragment5, ((f) ticketsAndPassesViewFragment5).analyticsHelper, ticketsAndPassesViewFragment5.remoteConfiguration, ticketsAndPassesViewFragment5.appVersionUtils, arrayListI, ticketsAndPassesViewFragment5.isTicketModificationAvailable, ticketsAndPassesViewFragment5.isTicketTransferAvailable, ticketsAndPassesViewFragment5.isDeleteAvailable, ticketsAndPassesViewFragment5.couchbaseResourceManager, ticketsAndPassesViewFragment5.ticketsAndPassesConfiguration, ticketsAndPassesViewFragment5.getUserSwid(), ticketsAndPassesViewFragment5.time, ticketsAndPassesViewFragment5.calendarData, ticketsAndPassesViewFragment5.commonsEnvironment.getWebBaseUrl());
        ticketsAndPassesViewFragment5.entitlementOptionsDelegate = entitlementOptionsDelegate;
        arrayListI.add(entitlementOptionsDelegate);
        TicketUsageDelegate ticketUsageDelegate = new TicketUsageDelegate(layoutInflater, ticketsAndPassesViewFragment5.headerView, ticketsAndPassesViewFragment5.time, ticketsAndPassesViewFragment5.couchbaseResourceManager, ticketsAndPassesViewFragment5.ticketsAndPassesConfiguration.getThemePark() == disneyThemePark, ticketsAndPassesViewFragment5.ticketsAndPassesConfiguration.getThemePark() == disneyThemePark2 && ticketsAndPassesViewFragment5.couchbaseResourceManager.isStandardizedPolicyFormatEnabled(), ticketsAndPassesViewFragment5.commonsEnvironment.getWebBaseUrl());
        ticketsAndPassesViewFragment5.ticketUsageDelegate = ticketUsageDelegate;
        arrayListI.add(ticketUsageDelegate);
        boolean z = ticketsAndPassesViewFragment5.ticketsAndPassesConfiguration.getThemePark() == disneyThemePark2;
        ViewGroup viewGroup3 = (ViewGroup) layoutInflater.inflate(R.layout.include_post_policy_section, z ? ticketsAndPassesViewFragment5.passportInfoExpListView : ticketsAndPassesViewFragment5.headerView, false);
        if (!z) {
            ticketsAndPassesViewFragment5.headerView.addView(viewGroup3);
        }
        MediaReadinessModuleDelegate mediaReadinessModuleDelegate2 = ticketsAndPassesViewFragment5.mediaReadinessModuleDelegate;
        if (mediaReadinessModuleDelegate2 != null) {
            mediaReadinessModuleDelegate2.setPostPolicyContainer((ViewGroup) viewGroup3.findViewById(R.id.media_readiness_post_policy_container));
            ticketsAndPassesViewFragment5.mediaReadinessModuleDelegate.setPostPolicyTopSeparator(viewGroup3.findViewById(R.id.txt_mrm_post_policy_top_separator));
        }
        Map<Entitlement.Type, TicketsAndPassesIntentsLauncher.CalendarType> map = ticketsAndPassesViewFragment5.calendarConfig;
        if (map != null && map.containsValue(TicketsAndPassesIntentsLauncher.CalendarType.MONTH_CALENDAR)) {
            CalendarDelegate calendarDelegate = new CalendarDelegate(layoutInflater, ticketsAndPassesViewFragment5.headerView, ticketsAndPassesViewFragment5.time, ticketsAndPassesViewFragment5.calendarData, ticketsAndPassesViewFragment5.remoteConfiguration, ticketsAndPassesViewFragment5.appVersionUtils, ticketsAndPassesViewFragment5.ticketsAndPassesConfiguration, ticketsAndPassesViewFragment5.couchbaseResourceManager);
            ticketsAndPassesViewFragment5.calendarDelegate = calendarDelegate;
            arrayListI.add(calendarDelegate);
        }
        NoReservationDelegate noReservationDelegate = new NoReservationDelegate(layoutInflater, ticketsAndPassesViewFragment5.headerView, ticketsAndPassesViewFragment5.couchbaseResourceManager, ticketsAndPassesViewFragment5.remoteConfiguration);
        ticketsAndPassesViewFragment5.noReservationDelegate = noReservationDelegate;
        arrayListI.add(noReservationDelegate);
        ReservationDelegate reservationDelegate = new ReservationDelegate(layoutInflater, ticketsAndPassesViewFragment5.headerView, ticketsAndPassesViewFragment5.time, ticketsAndPassesViewFragment5, ((f) ticketsAndPassesViewFragment5).analyticsHelper, ticketsAndPassesViewFragment5.remoteConfiguration, ticketsAndPassesViewFragment5.couchbaseResourceManager);
        ticketsAndPassesViewFragment5.reservationDelegate = reservationDelegate;
        arrayListI.add(reservationDelegate);
        ViewGroup viewGroup4 = ticketsAndPassesViewFragment5.footerView;
        if (viewGroup4 != null) {
            if (z) {
                viewGroup4.addView(viewGroup3, viewGroup4.indexOfChild(ticketsAndPassesViewFragment5.finePrintLayout));
            }
            ticketsAndPassesViewFragment5.passportInfoExpListView.addFooterView(ticketsAndPassesViewFragment5.footerView);
        } else if (z) {
            ticketsAndPassesViewFragment5.passportInfoExpListView.addFooterView(viewGroup3);
        }
        ticketsAndPassesViewFragment5.passportInfoExpListView.setAdapter(ticketsAndPassesViewFragment5.passportInfoListAdapter);
        ticketsAndPassesViewFragment5.passportInfoExpListView.expandGroup(0);
        ticketsAndPassesViewFragment5.passportInfoListAdapter.setOnGroupExpandedListener(ticketsAndPassesViewFragment5.onGroupExpandedListener);
        ticketsAndPassesViewFragment5.hideTicketsAndPassesContent();
        ticketsAndPassesViewFragment5.initPtrContainer();
        ticketsAndPassesViewFragment5.initializeScrollListener();
        final MediaReadinessModuleDelegate mediaReadinessModuleDelegate3 = ticketsAndPassesViewFragment5.mediaReadinessModuleDelegate;
        if (mediaReadinessModuleDelegate3 != null) {
            Objects.requireNonNull(mediaReadinessModuleDelegate3);
            ticketsAndPassesViewFragment5.mediaReadinessScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.c
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    mediaReadinessModuleDelegate3.onContainerScrolled();
                }
            };
            ticketsAndPassesViewFragment5.passportInfoExpListView.getViewTreeObserver().addOnScrollChangedListener(ticketsAndPassesViewFragment5.mediaReadinessScrollChangedListener);
        }
        ticketsAndPassesViewFragment5.delegateManager = new TicketsAndPassesViewDelegateManagerImpl(arrayListI);
        return ticketsAndPassesViewFragment5.rootView;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onDeleteClickedListener(Entitlement entitlement) {
        this.passportInfoExpListView.smoothScrollToPosition(1);
        this.passportInfoExpListView.scrollListBy(this.entitlementOptionsDelegate.getDeleteConfirmationHeight());
        setListContentState(false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onDeleteConfirmationListener(Entitlement entitlement) {
        setListContentState(true);
        if (entitlement.getType() == Entitlement.Type.ANNUAL_PASS) {
            showProgress(getString(R.string.tickets_and_passes_delete_pass_spinner));
        } else {
            showProgress(getString(R.string.tickets_and_passes_delete_ticket_spinner));
        }
        this.linkManager.unlinkEntitlement(entitlement.getEntitlementId(), getUserSwid());
    }

    public void onDestroyView() {
        this.isTouchingEntitlementPager = false;
        setPullToRefreshEnabled(true);
        this.entitlementViewPager.removeOnPageChangeListener(this.EntitlementViewPagerOnPageListener);
        MediaReadinessModuleDelegate mediaReadinessModuleDelegate = this.mediaReadinessModuleDelegate;
        if (mediaReadinessModuleDelegate != null) {
            mediaReadinessModuleDelegate.onDestroyView();
        }
        if (this.mediaReadinessScrollChangedListener != null) {
            this.passportInfoExpListView.getViewTreeObserver().removeOnScrollChangedListener(this.mediaReadinessScrollChangedListener);
            this.mediaReadinessScrollChangedListener = null;
        }
        super.onDestroyView();
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.listener = null;
        this.listenerOnScrollDown = null;
    }

    @Subscribe
    public void onFetchFriendsByPlans(FriendManager.FriendsByPlansEvent friendsByPlansEvent) {
        if (friendsByPlansEvent.isSuccess()) {
            ArrayList arrayListI = q1.i();
            arrayListI.addAll(((UIFriendsByPlans) friendsByPlansEvent.getPayload()).getFriendsWithoutPlans());
            arrayListI.addAll(((UIFriendsByPlans) friendsByPlansEvent.getPayload()).getFriendsWithPlans());
            this.entitlementOptionsDelegate.setFriendsList(arrayListI);
            MagicMobileBannerDelegate magicMobileBannerDelegate = this.magicMobileBannerDelegate;
            if (magicMobileBannerDelegate != null) {
                magicMobileBannerDelegate.setFriendsList(arrayListI);
            }
            MediaReadinessModuleDelegate mediaReadinessModuleDelegate = this.mediaReadinessModuleDelegate;
            if (mediaReadinessModuleDelegate != null) {
                mediaReadinessModuleDelegate.setFriendsList(arrayListI);
            }
            if (this.entitlements.size() > 0) {
                this.delegateManager.update(this.entitlements.get(this.entitlementViewPager.getCurrentItem()));
            }
        }
    }

    @Subscribe
    public void onFetchProfile(TicketsAndPassesProfileManager.ProfileDataEvent profileDataEvent) {
        if (profileDataEvent.isSuccess()) {
            this.entitlementOptionsDelegate.setProfile((Profile) profileDataEvent.getPayload());
            MagicMobileBannerDelegate magicMobileBannerDelegate = this.magicMobileBannerDelegate;
            if (magicMobileBannerDelegate != null) {
                magicMobileBannerDelegate.setProfile((Profile) profileDataEvent.getPayload());
            }
            if (this.entitlements.size() > 0) {
                this.delegateManager.update(this.entitlements.get(this.entitlementViewPager.getCurrentItem()));
            }
        }
    }

    @Subscribe
    public void onFetchTicketsAndPasses(EntitlementsDataEvent entitlementsDataEvent) {
        String errorMessageString;
        s.d(entitlementsDataEvent != null);
        hideProgress();
        boolean zBooleanValue = TicketsAndPassesViewBaseFragment.ENABLE_REFRESH_OPTION.booleanValue();
        if (entitlementsDataEvent != null) {
            this.isOfflineCopy = entitlementsDataEvent.isOfflineCopy();
        }
        if (entitlementsDataEvent.isSuccess()) {
            if (entitlementsDataEvent.isEmptyAccount() || entitlementsDataEvent.getEntitlements().isEmpty()) {
                if (this.isLinkingSuccess) {
                    getActivity().setLinkingSuccess(false);
                    this.isLinkingSuccess = false;
                } else {
                    dismissErrorBanner();
                }
                hideTicketsAndPassesContent();
                this.listener.onTicketsAndPassesEmpty();
                this.emptyView.setVisibility(0);
            } else {
                this.emptyView.setVisibility(8);
                List entitlements = entitlementsDataEvent.getEntitlements();
                this.calendarData.updateCalendarData(entitlementsDataEvent.getCalendarData());
                showTicketsAndPassesContent();
                synchronized (this.entitlements) {
                    try {
                        this.entitlements.clear();
                        this.entitlements.addAll(entitlements);
                        this.listOfEntitlementsResponse = entitlementsDataEvent.getListOfEntitlementsResponse();
                        this.entitlementViewPager.notifyDataSetChanged();
                        this.delegateManager.updateDelegateByType(TicketsAndPassesViewDelegate.DelegateType.PASS_RENEWAL);
                        String str = !TextUtils.isEmpty(this.lastLinkedEntitlementId) ? this.lastLinkedEntitlementId : this.deeplinkVisualId;
                        if (!TextUtils.isEmpty(str)) {
                            focusEntitlementViewPagerOnVisualId(str);
                        }
                        int currentItem = this.entitlementViewPager.getCurrentItem();
                        if (currentItem < this.entitlements.size()) {
                            Entitlement entitlement = this.entitlements.get(currentItem);
                            displayDetailFromEntitlementsPosition(currentItem);
                            syncAndUpdateDelegates(entitlement);
                            Boolean boolIsTodayBlockout = TicketsAndPassesDateUtils.isTodayBlockout(this.listOfEntitlementsResponse, entitlement, this.time);
                            boolIsTodayBlockout.booleanValue();
                            this.analyticsManager.feedAnalytics(((f) this).analyticsHelper, this.entitlements, entitlement, this.time, boolIsTodayBlockout, getRenewableEntitlements().size(), getUpgradeableEntitlements().size(), this.isAPRenewalAvailable, this.isAPUpgradeAvailable);
                        } else {
                            this.entitlementViewPager.setCurrentItem(0);
                            this.hasPendingFetch.set(true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.entitlementOptionsDelegate.setChangeTicketDelegateEnable(this.listOfEntitlementsResponse != null);
            APUpgradeDelegate aPUpgradeDelegate = this.apUpgradeDelegate;
            if (aPUpgradeDelegate != null) {
                aPUpgradeDelegate.setButtonEnable(this.listOfEntitlementsResponse != null);
            }
            if (!this.isOfflineCopy) {
                if (this.isLinkingSuccess) {
                    getActivity().setLinkingSuccess(false);
                    this.isLinkingSuccess = false;
                } else {
                    dismissErrorBanner();
                }
                this.ptrContainer.refreshComplete();
            } else if (!entitlementsDataEvent.isHideErrorBanner()) {
                this.ptrContainer.refreshComplete();
                errorMessageString = this.couchbaseResourceManager.getErrorMessageString("noInternetErrorMessage");
            }
            errorMessageString = null;
        } else {
            boolean zCopyHasContent = copyHasContent(entitlementsDataEvent);
            this.emptyView.setVisibility(zCopyHasContent ? 8 : 0);
            if (!zCopyHasContent) {
                hideTicketsAndPassesContent();
            }
            errorMessageString = this.couchbaseResourceManager.getErrorMessageString("noInternetErrorMessage");
            this.ptrContainer.refreshComplete();
        }
        if (!this.errorMessageFromResult.isEmpty()) {
            errorMessageString = this.errorMessageFromResult;
            zBooleanValue = TicketsAndPassesViewBaseFragment.DISABLE_REFRESH_OPTION.booleanValue();
        }
        if (y.b(errorMessageString)) {
            return;
        }
        showErrorBanner(errorMessageString, this.errorFetchingTicketsAndPassesListener, Boolean.valueOf(zBooleanValue));
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onMEPAccessCalendarClicked() {
        this.listener.onMEPAccessCalendarClicked();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onMagicMobileClicked() {
        this.listener.onMagicMobileClicked();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onMakeParkReservationClicked(String str) {
        this.listener.onMakeParkReservationClicked(str);
    }

    @Subscribe
    public void onNetworkReachabilityEvent(v.c cVar) {
        dismissErrorBanner();
        if (cVar.b()) {
            if (this.hasPendingFetch.getAndSet(false)) {
                fetchTicketsAndPasses();
            }
        } else {
            hideProgress();
            this.ptrContainer.refreshComplete();
            showErrorBanner(this.couchbaseResourceManager.getErrorMessageString("noInternetErrorMessage"), this.errorFetchingTicketsAndPassesListener, TicketsAndPassesViewBaseFragment.ENABLE_REFRESH_OPTION);
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onPassRenewalListener(String str) {
        this.listener.onTicketsAndPassesRenewAnnualPassClick(this.listOfEntitlementsResponse, str);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    public void onPause() {
        super.onPause();
        setMyTicketsAndPassesScreenBrightness(true);
        this.offlineContentManager.setCurrentPosition(this.entitlementViewPager.getCurrentItem());
        this.offlineContentManager.setEntitlements(this.entitlements);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onReserveDaysClicked(String str) {
        this.listener.onTicketsAndPassesReserveDaysClicked(str);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    public void onResume() {
        super.onResume();
        setListContentState(true);
        this.lastLinkedEntitlementId = getActivity().getLastLinkedEntitlementId();
        if (y.b(this.deeplinkVisualId)) {
            this.deeplinkVisualId = TicketsAndPassesDeepLinkUtils.extractVisualIdFromIntent(requireActivity().getIntent());
        }
        boolean zIsLinkingSuccess = getActivity().isLinkingSuccess();
        this.isLinkingSuccess = zIsLinkingSuccess;
        if (zIsLinkingSuccess) {
            showBannerSuccess("", this.linkResourceManager.getAssignmentText("successMessage"));
        }
        if ((this.offlineContentManager.getLastEvasRequestTimeOnResume() == 0 || (System.currentTimeMillis() - this.offlineContentManager.getLastEvasRequestTimeOnResume()) / 1000 >= 2) && (requireActivity().getIntent() == null || requireActivity().getIntent().getData() == null || requireActivity().getIntent().getData().toString().contains(n0.VIEW.getLink()) || requireActivity().getIntent().getData().toString().contains(d.VIEW.getLink()) || requireActivity().getIntent().getData().toString().contains(m0.VIEW.getLink()) || !y.b(this.deeplinkVisualId))) {
            this.friendManager.fetchFriendsByPlans((AgeBand) null);
            fetchTicketsAndPasses();
            this.offlineContentManager.setLastEvasRequestTimeOnResume(System.currentTimeMillis());
        }
        this.originalBrightness = getActivity().getWindow().getAttributes().screenBrightness;
        setMyTicketsAndPassesScreenBrightness(false);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onTicketCommerceListener(String str, String str2) {
        this.listener.onTicketsAndPassesModificationClick(this.listOfEntitlementsResponse, str, str2);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onTicketsAndPassesTransferClick(Entitlement entitlement) {
        this.listener.onTicketsAndPassesTransferClick(entitlement);
    }

    @Subscribe
    public void onUnlinkingEvent(KLinkManager.UnlinkingEvent unlinkingEvent) {
        hideProgress();
        if (unlinkingEvent.isSuccess()) {
            fetchTicketsAndPasses();
        } else {
            showTicketsAndPassesContent();
            showErrorBanner(getString(R.string.tickets_and_passes_delete_error_banner_title), (y.b(this.cmsDeleteErrorMessage) || y.b(this.cmsDeleteContactNumber)) ? null : String.format(this.cmsDeleteErrorMessage, this.cmsDeleteContactNumber), null, Boolean.FALSE);
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onUpgradePassClicked() {
        this.listener.onUpgradePassClicked();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onViewOrCancelReservationClicked(String str, String str2) {
        this.listener.onTicketsAndPassesViewOrCancelReservationClicked(str, str2);
    }

    public String replaceCmsKeyFormat(String str) {
        return str.contains(FORMAT_CMS_KEY) ? str.replace(FORMAT_CMS_KEY, FORMAT_KEY) : str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.ScrollFragmentNotifier
    public void scrollExpandableListViewToTop() {
        this.passportInfoExpListView.smoothScrollToPositionFromTop(0, 0);
        this.passportInfoExpListView.setSelection(0);
    }

    public void setListContentState(boolean z) {
        this.listener.onTicketsAndPassesViewClickable(z);
        this.entitlementViewPager.setSwipeEnabled(z);
        this.isListScrollable = z;
        this.passportInfoExpListView.setEnabled(z);
        this.entitlementOptionsDelegate.setViewEnable(z);
        this.reservationDelegate.setViewState(z);
        this.noBlockOutDelegate.setViewState(z);
        this.noReservationDelegate.setViewState(z);
        setViewAlpha(this.entitlementViewPager, z);
        setViewAlpha(this.passportInfoTitleView, z);
        setViewAlpha(this.policyInfoLayout, z);
        setViewAlpha(this.ticketCount, z);
        APRenewalDelegate aPRenewalDelegate = this.apRenewalDelegate;
        if (aPRenewalDelegate != null) {
            aPRenewalDelegate.setViewEnable(z);
        }
        PassReminderDelegate passReminderDelegate = this.passReminderDelegate;
        if (passReminderDelegate != null) {
            passReminderDelegate.setViewEnable(z);
        }
        APUpgradeDelegate aPUpgradeDelegate = this.apUpgradeDelegate;
        if (aPUpgradeDelegate != null) {
            aPUpgradeDelegate.setViewEnable(z);
        }
        TicketUsageDelegate ticketUsageDelegate = this.ticketUsageDelegate;
        if (ticketUsageDelegate != null) {
            ticketUsageDelegate.setViewEnable(z);
        }
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        if (calendarDelegate != null) {
            calendarDelegate.setViewEnable(z);
        }
        MagicMobileBannerDelegate magicMobileBannerDelegate = this.magicMobileBannerDelegate;
        if (magicMobileBannerDelegate != null) {
            magicMobileBannerDelegate.setViewEnable(z);
        }
    }

    public void setViewAlpha(View view, boolean z) {
        if (view != null) {
            view.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewBaseFragment
    protected void showProgress(String str) {
        super.showProgress(str);
        this.vistaLoaderContainer.setVisibility(0);
        this.passportInfoExpListView.setVisibility(4);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener
    public void onMagicMobileClicked(String str) {
        this.listener.onMagicMobileClicked(str);
    }
}
