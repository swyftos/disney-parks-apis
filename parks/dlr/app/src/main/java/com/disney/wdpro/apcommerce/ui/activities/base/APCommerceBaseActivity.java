package com.disney.wdpro.apcommerce.ui.activities.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ap_commerce_checkout.fragments.SalesLegalCopyBaseFragment;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment;
import com.disney.wdpro.apcommerce.ui.fragments.StaticBlockoutCalendarFragment;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider;
import com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ContractResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.google.common.base.y;
import com.google.common.collect.t2;
import java.util.AbstractMap;
import java.util.Calendar;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceBaseActivity extends SalesActivity implements APCommerceDataManagerProvider, SalesLegalCopyBaseFragment.LegalCopyNavigationListener {
    public static int AP_FLOW_REQUEST_CODE = 80;
    protected static final String KEY_SELECTED_ANNUAL_PASS_ITEM = "key_selected_annual_pass_item";
    private static final String KEY_SESSION_ID = "key_session_id";
    protected AbstractMap.SimpleImmutableEntry<String, String> addOnAnalyticsCategory;
    protected String analyticsProductString;

    @Inject
    APCommerceConfiguration apCommerceConfiguration;
    protected APCommerceBaseDataManager apCommerceDataManager;

    @Inject
    protected a appVersionUtils;

    @Inject
    protected CheckoutResourceManager checkoutResourceManager;

    @Inject
    protected CommerceGlobalRepository commerceGlobalRepository;
    protected ContractResponse contractResponse;

    @Inject
    CommerceHybridEnvironment environment;

    @Inject
    protected GlobalResourceManager globalResourceManager;
    protected boolean initialLoad;
    protected boolean isOnConfirmationScreen;
    protected boolean isOnLegalScreen;
    private boolean navigatesBackFromCommerceCheckoutFailure;

    @Inject
    protected PassesResourceManager passesResourceManager;

    @Inject
    protected RemoteConfiguration remoteConfiguration;
    protected AnnualPassItem selectedAnnualPassItem;
    protected Calendar sellableOnDate;
    protected String sessionId;

    @Inject
    protected h ticketSalesAvailability;
    protected VistaRadialLoader vistaRadialLoader;

    private String formatUrlForEnvironment(String str) {
        return this.environment.getHybridAdmissionCalendarUrl().split("passes/")[0] + str;
    }

    private boolean isComingBackFromCommerceCheckoutFailure() {
        if (!this.navigatesBackFromCommerceCheckoutFailure) {
            return false;
        }
        this.navigatesBackFromCommerceCheckoutFailure = false;
        return true;
    }

    private void navigateToBlockoutCalendar(String str, String str2) {
        ((d) this).navigator.v(BlockoutCalendarFragment.newInstance(str2, getTrackState(), str)).withAnimations(new e()).navigate();
    }

    private void navigateToStaticBlockoutCalendar(String str, String str2) {
        ((d) this).navigator.v(StaticBlockoutCalendarFragment.newInstance((Feature) this.apCommerceDataManager.getStaticCalendarFeature(str2).c(), str)).withAnimations(new e()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    public void announceScreenName(String str) {
        if (y.b(str)) {
            return;
        }
        setTitle(str);
        setScreenTitleContentDescription(str);
        super.announceScreenName(str);
        if (getWindow() == null || getWindow().getDecorView() == null) {
            return;
        }
        getWindow().getDecorView().sendAccessibilityEvent(32);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected GuestGroup getGuestGroup() {
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.activity_ap_commerce_base;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected Set<TicketProductType.ProductId> getProductIds(ProductCategoryType productCategoryType) {
        return t2.g();
    }

    protected abstract String getTrackState();

    public void inLegalScreen(boolean z) {
        this.isOnLegalScreen = z;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected boolean isInOrderSummaryScreen() {
        return getSupportFragmentManager().n0(R.id.fragment_container) instanceof BaseOrderSummaryFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void navigateToAPHybridAdmissionCalendar(String str) {
        ((d) this).navigator.w(CommerceCalendarHybridActivity.createIntent(this, "admissionCalendar", str)).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void navigateToExternalWebAdmissionCalendar(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (AP_FLOW_REQUEST_CODE == i && i2 == 100 && intent != null && !"FINISHED_FROM_BACK_BUTTON".equals(intent.getStringExtra("FINISH_FLOW_INFORMATION"))) {
            this.navigatesBackFromCommerceCheckoutFailure = true;
        } else if (AP_FLOW_REQUEST_CODE == i && i2 == 101) {
            setResult(-1);
            finish();
        }
    }

    public void onBlockoutCalendar(String str, String str2) {
        String calendarPath = this.globalResourceManager.getCalendarPath(str2);
        if (y.b(calendarPath)) {
            calendarPath = this.globalResourceManager.getCalendarPath("default");
            if (y.b(calendarPath)) {
                return;
            }
        }
        String urlForEnvironment = formatUrlForEnvironment(calendarPath);
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForHybridAdmissionCalendarAndroid", String.class), false)) {
            navigateToExternalWebAdmissionCalendar(urlForEnvironment);
            return;
        }
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAdmissionCalendar", Boolean.class)) || this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPHybridBlockoutCalendar", String.class), false)) {
            navigateToAPHybridAdmissionCalendar(urlForEnvironment);
        } else if (this.apCommerceDataManager != null && this.apCommerceDataManager.getStaticCalendarFeature(str2).d() && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForStaticAPBlockoutCalendar", String.class), false)) {
            navigateToStaticBlockoutCalendar(str, str2);
        } else {
            navigateToBlockoutCalendar(str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onCreate(Bundle bundle) {
        ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().inject(this);
        super.onCreate(bundle);
        this.initialLoad = bundle == null;
        this.sellableOnDate = (Calendar) getIntent().getSerializableExtra("key_sellable_on_date");
        if (bundle != null) {
            this.sessionId = bundle.getString("key_session_id");
            this.selectedAnnualPassItem = (AnnualPassItem) bundle.getSerializable(KEY_SELECTED_ANNUAL_PASS_ITEM);
        }
        setupVistaRadialLoader();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onPause() {
        super.onPause();
        this.initialLoad = false;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("key_session_id", this.sessionId);
        bundle.putSerializable(KEY_SELECTED_ANNUAL_PASS_ITEM, this.selectedAnnualPassItem);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public void resetFlow() {
        this.apCommerceDataManager.initialize(null);
        ((d) this).navigator.d();
        this.isOnConfirmationScreen = false;
    }

    protected void setupVistaRadialLoader() {
        this.vistaRadialLoader = findViewById(R.id.vista_radial_loader);
        this.vistaRadialLoader.i(new g("genie_loader.json", new i(this.passesResourceManager.getSalesLanding("loadingMessage"), "", (Integer) null), com.disney.wdpro.support.radial_spinner.h.LARGE, f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("LoadingView", getClass().getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
        this.vistaRadialLoader.u();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected boolean shouldBackPressResultInResetFlow() {
        return this.isOnConfirmationScreen;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    public final boolean shouldResetFlow() {
        if (this.initialLoad) {
            this.vistaRadialLoader.stop();
        }
        if (this.initialLoad || this.isOnLegalScreen) {
            return false;
        }
        return isComingBackFromCommerceCheckoutFailure() || super.shouldResetFlow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showErrorBannerMessage() {
        c.b bVar = new c.b(String.format(getString(R.string.ap_guest_selection_server_error), this.apCommerceConfiguration.getAPCommerceHelpDeskPhoneNumber()), getClass().getSimpleName(), this);
        bVar.g().w(c.a.MESSAGE);
        bVar.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity.1
            public void onErrorBannerDismiss(String str) {
                APCommerceBaseActivity.this.finish();
            }

            public void onErrorBannerRetry(String str) {
            }
        });
        c.n(bVar, getSupportFragmentManager(), getClass().getSimpleName());
    }
}
