package com.disney.wdpro.photopass_plus.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.analytics.parsers.PaywallOutsideBrickAbResponse;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketOptionListAdapter;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesFragmentDataEvent;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCustomizableText;
import com.disney.wdpro.photopass.services.dto.CBCustomizableTextStyle;
import com.disney.wdpro.photopass.services.dto.CBPhotopassProductsScreen;
import com.disney.wdpro.photopass.services.dto.CBStyleableCTA;
import com.disney.wdpro.photopass_plus.PhotoPassPlusConstants;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceActions;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceType;
import com.disney.wdpro.photopass_plus.accessibility.AccessibilityDelegateManager;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsUtil;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.models.PhotoPassProduct;
import com.disney.wdpro.photopass_plus.ui.providers.PhotoPassPlusLayoutProvider;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseSelectionVASFragment;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.collect.d3;
import com.google.common.collect.v0;
import com.squareup.otto.Subscribe;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassPaywallFragment extends BaseSelectionVASFragment {
    private static final int AB_TEST_EXPERIENCE_MM_CONSTANT = 2;
    private static final String ANALYTICS_PHOTO_PASS_SEARCH_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_CART_ADD_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_CART_OPEN_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_CHECKOUT_DEFAULT = "1";
    private LinearLayout abTestExperienceContainer;
    private PayWallActions actionListener;
    private boolean checkoutLocked = false;
    private View footerView;
    private View headerView;
    private PaywallOutsideBrickAbResponse paywallOutsideBrickAbResponse;

    @Inject
    CBPhotoPassDocumentRepository<CBPhotopassProductsScreen> photoPassDAO;

    @Inject
    RemoteConfiguration remoteConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType;

        static {
            int[] iArr = new int[ExperienceType.values().length];
            $SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType = iArr;
            try {
                iArr[ExperienceType.EXPERIENCE_A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType[ExperienceType.EXPERIENCE_B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType[ExperienceType.EXPERIENCE_C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType[ExperienceType.CONTROL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface PayWallActions {
        CapturedMediaInfo getCaptureMediaInfo();

        v0<TicketProductParameters> getTicketProducts();

        void setLinkItToYourPhotosButtonVisibility(View view);

        void showLinkPhotos();

        void showPullDownButtonNavigation();

        void showTicketAndPasses();
    }

    private void addAbTestExperienceView() {
        PaywallOutsideBrickAbResponse paywallOutsideBrickAbResponse;
        if (!isWDW() || (paywallOutsideBrickAbResponse = this.paywallOutsideBrickAbResponse) == null) {
            return;
        }
        p experience = paywallOutsideBrickAbResponse.getExperience();
        if (experience.d()) {
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType[ExperienceType.valueOf((String) experience.c()).ordinal()];
            if (i == 1) {
                createExperienceView(ExperienceType.EXPERIENCE_A);
                return;
            }
            if (i == 2) {
                createExperienceView(ExperienceType.EXPERIENCE_B);
            } else if (i != 3) {
                createExperienceView(ExperienceType.CONTROL);
            } else {
                createExperienceView(ExperienceType.EXPERIENCE_C);
            }
        }
    }

    private void addPayWallAbBullets(LinearLayout linearLayout, PaywallOutsideBrickAbResponse paywallOutsideBrickAbResponse) {
        if (!paywallOutsideBrickAbResponse.getValues().d() || ((List) paywallOutsideBrickAbResponse.getValues().c()).size() == 0 || linearLayout.getChildCount() == ((List) paywallOutsideBrickAbResponse.getValues().c()).size()) {
            return;
        }
        for (String str : (List) paywallOutsideBrickAbResponse.getValues().c()) {
            LinearLayout linearLayout2 = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.paywall_bullets_chid, (ViewGroup) null, false);
            ((TextView) linearLayout2.findViewById(R.id.bullets_text)).setText(str);
            linearLayout.addView(linearLayout2);
        }
    }

    private void addPayWallBullets(LinearLayout linearLayout, String[] strArr) {
        if (strArr.length == 0 || linearLayout.getChildCount() == strArr.length) {
            return;
        }
        for (String str : strArr) {
            LinearLayout linearLayout2 = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.paywall_bullets_chid, (ViewGroup) null, false);
            ((TextView) linearLayout2.findViewById(R.id.bullets_text)).setText(str);
            linearLayout.addView(linearLayout2);
        }
    }

    private void checkLegacyMemoryMakerProduct() {
        Boolean bool = (Boolean) this.remoteConfiguration.getAsType(PhotoPassPlusConstants.ENABLE_PHOTOPASS_PREARRIVAL_1DMM_ANDROID_KEY, Boolean.class);
        if (!(bool != null ? bool.booleanValue() : false) && this.actionListener.getCaptureMediaInfo() == null && WebStoreId.WDW_MOBILE.getId().equals(getWebStoreId().getId())) {
            for (int i = 0; i < getAdapter().getCount(); i++) {
                SelectedTicketProducts selectedTicketProducts = (SelectedTicketProducts) getAdapter().getItem(i);
                if (selectedTicketProducts.getNumberOfSelectedDays().intValue() == 1 && !PhotoPassProduct.LEGACY_MEMORY_MAKER.equals(PhotoPassProduct.getProduct(selectedTicketProducts))) {
                    getAdapter().remove(selectedTicketProducts);
                }
            }
        }
    }

    private void createExperienceView(ExperienceType experienceType) {
        TextView textView = (TextView) this.headerView.findViewById(R.id.paywall_abtest_title);
        ImageView imageView = (ImageView) this.headerView.findViewById(R.id.imageViewPayWall);
        ImageView imageView2 = (ImageView) this.headerView.findViewById(R.id.base_line_header_image);
        LinearLayout linearLayout = (LinearLayout) this.headerView.findViewById(R.id.paywall_bullet_points_container);
        LinearLayout linearLayout2 = (LinearLayout) this.headerView.findViewById(R.id.paywall_ab_test_container);
        setABTastingResultsVisible(8);
        imageView.setVisibility(8);
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$photopass_plus$abtesting$ExperienceType[experienceType.ordinal()];
        if (i == 1) {
            textView.setText((CharSequence) this.paywallOutsideBrickAbResponse.getHeaderSubTitle().c());
            addPayWallAbBullets(linearLayout, this.paywallOutsideBrickAbResponse);
            linearLayout2.setVisibility(0);
            imageView2.setVisibility(0);
            imageView.setVisibility(8);
            return;
        }
        if (i == 2) {
            if (this.paywallOutsideBrickAbResponse.getValues().d() && this.paywallOutsideBrickAbResponse.isEnableBanner()) {
                imageView.setVisibility(0);
                imageView2.setVisibility(8);
                linearLayout2.setVisibility(8);
                return;
            }
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            this.abTestExperienceContainer.setVisibility(8);
        } else {
            if (!this.paywallOutsideBrickAbResponse.getValues().d() || ((List) this.paywallOutsideBrickAbResponse.getValues().c()).size() == 0) {
                return;
            }
            textView.setText((CharSequence) this.paywallOutsideBrickAbResponse.getHeaderSubTitle().c());
            addPayWallAbBullets(linearLayout, this.paywallOutsideBrickAbResponse);
            linearLayout2.setVisibility(0);
            imageView2.setVisibility(0);
            if (this.paywallOutsideBrickAbResponse.isEnableBanner()) {
                imageView.setVisibility(0);
            }
        }
    }

    private void hasMemoryMakerProduct() {
        if (this.paywallOutsideBrickAbResponse == null || !WebStoreId.WDW_MOBILE.getId().equals(getWebStoreId().getId())) {
            return;
        }
        for (int i = 0; i < getAdapter().getCount(); i++) {
            SelectedTicketProducts selectedTicketProducts = (SelectedTicketProducts) getAdapter().getItem(i);
            if (selectedTicketProducts != null) {
                p allAgesCategoryId = selectedTicketProducts.getAllAgesCategoryId();
                if (getAdapter().getCount() == 2 && allAgesCategoryId.d() && allAgesCategoryId.c().equals(ProductCategoryType.MEMORY_MAKER.getId())) {
                    this.abTestExperienceContainer.setVisibility(0);
                    if (this.paywallOutsideBrickAbResponse.getHeaderTitle().d() && this.abTestExperienceContainer.getVisibility() == 0) {
                        setTitle((CharSequence) this.paywallOutsideBrickAbResponse.getHeaderTitle().c());
                    }
                }
            }
        }
    }

    private boolean isWDW() {
        return WebStoreId.isWDW(getWebStoreId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTicketOptionListFooterView$0(View view) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", "PhotoPass");
        ((f) this).analyticsHelper.b(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_LINK_TO_ACCOUNT, mapR);
        this.actionListener.showTicketAndPasses();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTicketOptionListFooterView$1(View view) {
        this.actionListener.showLinkPhotos();
    }

    public static final PhotoPassPaywallFragment newInstance(ProductCategoryDetails productCategoryDetails, WebStoreId webStoreId, DestinationId destinationId, AffiliationType affiliationType, String str, Calendar calendar) {
        s.t(productCategoryDetails, "categoryType == null");
        s.t(webStoreId, "webStoreId == null");
        s.t(destinationId, "destinationId == null");
        s.t(affiliationType, "affiliationType == null");
        PhotoPassPaywallFragment photoPassPaywallFragment = new PhotoPassPaywallFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_product_category_details", productCategoryDetails);
        bundle.putString("key_web_store_id", webStoreId.name());
        bundle.putSerializable("key_sellable_on_date", calendar);
        bundle.putSerializable("key_destination_id", destinationId);
        bundle.putString("key_affiliation_type", affiliationType.name());
        bundle.putString("key_session_id", str);
        photoPassPaywallFragment.setArguments(bundle);
        return photoPassPaywallFragment;
    }

    private void removeAllPayWallBullets(LinearLayout linearLayout) {
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    private void setABTastingResultsVisible(int i) {
        TextView textView = (TextView) this.headerView.findViewById(R.id.paywall_abtest_title);
        TextView textView2 = (TextView) this.headerView.findViewById(R.id.paywall_abtest_header);
        ImageView imageView = (ImageView) this.headerView.findViewById(R.id.base_line_header_image);
        LinearLayout linearLayout = (LinearLayout) this.headerView.findViewById(R.id.paywall_bullet_points_container);
        LinearLayout linearLayout2 = (LinearLayout) this.headerView.findViewById(R.id.paywall_ab_test_container);
        textView.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_ab_testing_header_sub_checklist_title)));
        textView2.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_ab_testing_header_sub_title)));
        textView2.setVisibility(i);
        if (i == 0) {
            String[] stringArray = getResources().getStringArray(R.array.photo_pass_ab_testing_bullets_toggle_on);
            String[] strArr = new String[stringArray.length];
            for (int i2 = 0; i2 < stringArray.length; i2++) {
                strArr[i2] = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(stringArray[i2]);
            }
            addPayWallBullets(linearLayout, strArr);
        } else {
            removeAllPayWallBullets(linearLayout);
        }
        linearLayout.setVisibility(i);
        linearLayout2.setVisibility(i);
        imageView.setVisibility(i);
        this.abTestExperienceContainer.setVisibility(i);
    }

    protected void cleanDateSelection() {
    }

    protected void cleanGuestSelection() {
    }

    protected int getCommonErrorMessageResource() {
        return R.string.photo_pass_plus_common_error_message;
    }

    protected int getDataNotLoadedMessageResource() {
        return R.string.photo_pass_plus_data_not_loaded_message;
    }

    protected TicketSalesLayoutProvider getLayoutProvider(WebStoreId webStoreId) {
        return new PhotoPassPlusLayoutProvider(webStoreId);
    }

    protected TicketOptionListAdapter getNewAdapter(Context context, int i, TicketSalesConfigManager ticketSalesConfigManager, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketOptionListAdapter.CheckoutButtonListener checkoutButtonListener) {
        PhotoPassTicketOptionListAdapter photoPassTicketOptionListAdapter = new PhotoPassTicketOptionListAdapter(getActivity(), i, ticketSalesConfigManager, checkoutButtonListener, new PhotoPassTicketBrickUiHelper(flippedViewVisibilityNotifier, ticketSalesAnalyticsHelper));
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            photoPassTicketOptionListAdapter.withCaptureMediaInfo(captureMediaInfo);
        }
        return photoPassTicketOptionListAdapter;
    }

    protected View getTicketOptionListFooterView(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.ppp_product_list_footer, (ViewGroup) null, false);
        this.footerView = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.text_view_footer_title);
        AccessibilityDelegateManager accessibilityDelegateManager = new AccessibilityDelegateManager();
        accessibilityDelegateManager.setIsFocusable(true);
        r0.n0(textView, accessibilityDelegateManager);
        textView.setImportantForAccessibility(1);
        Button button = (Button) this.footerView.findViewById(R.id.btn_link_your_account);
        Button button2 = (Button) this.footerView.findViewById(R.id.btn_link_your_photos);
        CBPhotopassProductsScreen document = this.photoPassDAO.getDocument();
        try {
            CBCustomizableText footer = document.getFooter();
            textView.setText(footer.getText());
            textView.setTypeface(textView.getTypeface(), CBCustomizableTextStyle.Companion.getStyle(footer.getStyle()));
            textView.setTextSize(2, footer.getSize().floatValue());
        } catch (NullPointerException unused) {
        }
        try {
            CBStyleableCTA linkAccount = document.getCtas().getLinkAccount();
            button.setText(linkAccount.getTitle());
            button.setTypeface(button.getTypeface(), CBCustomizableTextStyle.Companion.getStyle(linkAccount.getStyle()));
            button.setEnabled(linkAccount.getActive().booleanValue());
            button.setTextSize(2, linkAccount.getSize().floatValue());
        } catch (NullPointerException unused2) {
        }
        try {
            CBStyleableCTA linkPhoto = document.getCtas().getLinkPhoto();
            button2.setText(linkPhoto.getTitle());
            button2.setTypeface(button2.getTypeface(), CBCustomizableTextStyle.Companion.getStyle(linkPhoto.getStyle()));
            button2.setEnabled(linkPhoto.getActive().booleanValue());
            button2.setTextSize(2, linkPhoto.getSize().floatValue());
        } catch (NullPointerException unused3) {
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopass_plus.fragments.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$getTicketOptionListFooterView$0(view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopass_plus.fragments.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$getTicketOptionListFooterView$1(view);
            }
        });
        this.actionListener.setLinkItToYourPhotosButtonVisibility(button2);
        this.footerView.setVisibility(8);
        this.footerView.setOnClickListener(null);
        return this.footerView;
    }

    protected View getTicketOptionListHeaderView(LayoutInflater layoutInflater, ListView listView) {
        View viewInflate = layoutInflater.inflate(R.layout.ppp_product_list_header, (ViewGroup) null, false);
        this.headerView = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.paywall_introduction_text_view);
        this.abTestExperienceContainer = (LinearLayout) this.headerView.findViewById(R.id.abTestExperienceContainer);
        textView.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(isWDW() ? R.string.paywall_introduction_wdw : R.string.paywall_introduction_dlr)));
        ((ImageView) this.headerView.findViewById(R.id.imageViewPayWall)).setVisibility(8);
        if (isWDW()) {
            setABTastingResultsVisible(0);
        }
        addAbTestExperienceView();
        this.headerView.setVisibility(8);
        return this.headerView;
    }

    protected CharSequence getTitle() {
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(isWDW() ? getString(R.string.paywall_title_wdw) : getString(R.string.paywall_title_dlr));
    }

    protected void launchCheckoutFlow() {
        if (this.checkoutLocked) {
            return;
        }
        this.checkoutLocked = true;
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.launchCheckoutFlow();
    }

    public void onAttach(Context context) {
        dagger.android.support.a.b(this);
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onAttach(context);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            try {
                this.actionListener = (PayWallActions) activity;
                ((ExperienceActions) activity).trackPaywallAction();
            } catch (ClassCastException unused) {
                throw new ClassCastException(activity.toString() + " must implement PayWallActions, StringsProvider and ExperienceActions");
            }
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.paywallOutsideBrickAbResponse = getActivity().getApplicationContext().getTicketSalesUIComponent().getAdobeTargetUtils().getMemoryMakerOutsideBrickAbtest();
        return super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Subscribe
    public void onFragmentDataCompletedEvent(TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
        super.onFragmentDataCompletedEvent(ticketSalesFragmentDataEvent);
    }

    public void onResume() {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onResume();
        this.checkoutLocked = false;
    }

    protected void restoreGuestSelection() {
    }

    protected void saveGuestDaySelection() {
    }

    protected void saveGuestSelection() {
    }

    protected void sendAnalyticCardCheckout(String str, SelectedTicketProducts selectedTicketProducts) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_CARDTYPE, str);
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRODUCT_STRING, PhotoPassAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        mapR.put("link.category", "PhotoPass");
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_CARTOPEN, "1");
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_CARTADD, "1");
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_CHECKOUT, "1");
        mapR.put("store", PhotoPassAnalyticsUtil.getAnalyticsStoreName());
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_DATE_FORMAT, locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_TIME_FORMAT, locale);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_EXPERIENCE_ID, captureMediaInfo.getExperienceId());
            mapR.put("location", captureMediaInfo.getLocation());
            mapR.put("search.window", String.valueOf(captureMediaInfo.getSearchWindow()));
            mapR.put("assetid", captureMediaInfo.getAssetId());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PHOTO_TYPE, captureMediaInfo.getMediaCategory());
            String str2 = simpleDateFormat.format(captureMediaInfo.getCaptureDate());
            String str3 = simpleDateFormat2.format(captureMediaInfo.getCaptureDate());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_DATE, str2);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_TIME, str3);
        }
        ((f) this).analyticsHelper.b(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_CHECKOUT, mapR);
    }

    protected void sendAnalyticsTrackState() {
        String analyticsProductsString = PhotoPassAnalyticsUtil.getAnalyticsProductsString(getAdapter());
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("store", PhotoPassAnalyticsUtil.getAnalyticsStoreName());
        mapR.put("ticketsales.search", "1");
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRODUCT_STRING, analyticsProductsString);
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_DATE_FORMAT, locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_TIME_FORMAT, locale);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_EXPERIENCE_ID, captureMediaInfo.getExperienceId());
            mapR.put("location", captureMediaInfo.getLocation());
            mapR.put("search.window", String.valueOf(captureMediaInfo.getSearchWindow()));
            mapR.put("assetid", captureMediaInfo.getAssetId());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PHOTO_TYPE, captureMediaInfo.getMediaCategory());
            String str = simpleDateFormat.format(captureMediaInfo.getCaptureDate());
            String str2 = simpleDateFormat2.format(captureMediaInfo.getCaptureDate());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_DATE, str);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_TIME, str2);
        }
        ((f) this).analyticsHelper.d(PhotoPassAnalyticsConstants.PHOTO_PASS_STATE_SELECTION, getClass().getSimpleName(), mapR);
    }

    protected void setupDateOptionsSelection() {
    }

    protected void trackReportServiceError(String str, String str2, TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_FAILED_SERVICE, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_ON_LOAD_TICKETS_DATA);
        PhotoPassAnalyticsUtil.addEventDataToContext(mapR, ticketSalesFragmentDataEvent);
        mapR.put(PaymentsAnalyticsEventKt.ALERT_TITLE, str);
        mapR.put(PaymentsAnalyticsEventKt.ALERT_MESSAGE, str2);
        ((f) this).analyticsHelper.b("Service Error", mapR);
    }

    protected void updateUI() {
        if (isVisible()) {
            getAdapter().clear();
            if (getServiceResponse() == null) {
                return;
            }
            d3 d3VarJ = this.actionListener.getTicketProducts().j();
            while (d3VarJ.hasNext()) {
                addTicketProductsIfPresent((TicketProductParameters) d3VarJ.next());
            }
            checkLegacyMemoryMakerProduct();
            if (getAdapter().isEmpty()) {
                displayErrorLoadingMessage(getString(getDataNotLoadedMessageResource()));
                return;
            }
            hasMemoryMakerProduct();
            if (this.headerView.getVisibility() != 0) {
                this.headerView.setVisibility(0);
            }
            if (this.footerView.getVisibility() != 0) {
                this.footerView.setVisibility(0);
            }
            getAdapter().notifyDataSetChanged();
        }
    }
}
