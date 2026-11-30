package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.widget.Toast;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.analytics.TicketSalesAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.ActivityResultUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.disney.wdpro.queueit.e;
import com.disney.wdpro.queueit.h;
import com.disney.wdpro.queueit.i;
import com.disney.wdpro.queueit.m;
import com.disney.wdpro.queueit.n;
import com.disney.wdpro.support.activities.f;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0001]B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010P\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0017R\u0014\u0010U\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010W\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bW\u0010VR\u0014\u0010X\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010\u0011R\u0011\u0010\\\u001a\u00020Y8F¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/activities/TicketSalesHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$TicketSalesAndroidHybridFragmentListener;", "<init>", "()V", "", "initializeQueueIt", "startFlow", "loadTicketSalesHybrid", "Landroid/os/Bundle;", "generateSalesChatSharedInformation", "()Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "needsToQueue", "()Z", "onBackPressed", "finish", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onDismissPressed", "onBackNavigation", "onLoginPressed", "navigateToSalesChatScreen", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "ticketSalesAndroidHybridEnvironment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getTicketSalesAndroidHybridEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setTicketSalesAndroidHybridEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "", "entryPointId", "Ljava/lang/String;", "shouldLoadPage", "Z", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "setOriginalContext", "finishExitAnimation", "I", "finishEnterAnimation", "isTicketSalesScreenEnabled", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/analytics/TicketSalesAnalyticsConfiguration;", "getTicketSalesAnalyticsConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/analytics/TicketSalesAnalyticsConfiguration;", "ticketSalesAnalyticsConfiguration", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridActivity extends f implements TicketSalesHybridFragment.TicketSalesAndroidHybridFragmentListener {

    @NotNull
    private static final String BUNDLE_ENTRY_POINT_KEY = "entryPoint";

    @NotNull
    private static final String BUNDLE_URL_FRIENDLY_ID = "urlFriendlyId";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public a appVersionUtils;
    public Context originalContext;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private boolean shouldLoadPage;

    @Inject
    public CommerceHybridEnvironment ticketSalesAndroidHybridEnvironment;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private String entryPointId = TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT;
    private final int finishExitAnimation = R.anim.slide_out_to_right;
    private final int finishEnterAnimation = R.anim.do_nothing;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/activities/TicketSalesHybridActivity$Companion;", "", "<init>", "()V", "BUNDLE_ENTRY_POINT_KEY", "", "BUNDLE_URL_FRIENDLY_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entryPointId", TicketSalesHybridActivity.BUNDLE_URL_FRIENDLY_ID, "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPointId) {
            return createIntent(context, entryPointId, null);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPointId, @Nullable String urlFriendlyId) {
            Intent intent = new Intent(context, (Class<?>) TicketSalesHybridActivity.class);
            intent.putExtra("entryPoint", entryPointId);
            intent.putExtra(TicketSalesHybridActivity.BUNDLE_URL_FRIENDLY_ID, urlFriendlyId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }
    }

    @JvmStatic
    @Nullable
    public static final Intent createIntent(@Nullable Context context, @Nullable String str) {
        return INSTANCE.createIntent(context, str);
    }

    private final Bundle generateSalesChatSharedInformation() {
        Bundle bundle = new Bundle();
        TicketSalesHybridFragment ticketSalesHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (ticketSalesHybridFragmentN0 != null) {
            TicketSalesHybridFragment ticketSalesHybridFragment = ticketSalesHybridFragmentN0;
            if (ticketSalesHybridFragment.getSalesChatErrorInformation() != null) {
                String str = getTicketSalesAnalyticsConfiguration().getTrackStateStem() + ticketSalesHybridFragment.getAnalyticsPageName();
                Error salesChatErrorInformation = ticketSalesHybridFragment.getSalesChatErrorInformation();
                Intrinsics.checkNotNull(salesChatErrorInformation);
                bundle.putString(SalesChatSharedInformationUtil.SALES_CHAT_JSON_INFORMATION_KEY, SalesChatSharedInformationUtil.getPageIdInfo(str, salesChatErrorInformation));
            } else {
                bundle.putString(SalesChatSharedInformationUtil.SALES_CHAT_JSON_INFORMATION_KEY, SalesChatSharedInformationUtil.getPageIdInfo(getTicketSalesAnalyticsConfiguration().getTrackStateStem() + ticketSalesHybridFragment.getAnalyticsPageName()));
            }
        }
        bundle.putBoolean(SalesChatSharedInformationUtil.SALES_CHAT_PERMISSIONS_EXTENSION_KEY, true);
        bundle.putBoolean(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_TILE_EXTENSION_KEY, true);
        CommerceHybridEnvironment ticketSalesAndroidHybridEnvironment = getTicketSalesAndroidHybridEnvironment();
        Intrinsics.checkNotNull(ticketSalesAndroidHybridEnvironment);
        bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY, ticketSalesAndroidHybridEnvironment.getSalesChatCampaignId());
        CommerceHybridEnvironment ticketSalesAndroidHybridEnvironment2 = getTicketSalesAndroidHybridEnvironment();
        Intrinsics.checkNotNull(ticketSalesAndroidHybridEnvironment2);
        bundle.putLong(SalesChatSharedInformationUtil.SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY, ticketSalesAndroidHybridEnvironment2.getSalesChatTicketSalesEngagementId());
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializeQueueIt() {
        this.shouldLoadPage = false;
        QueueItEngineOptions queueItEngineOptions = new QueueItEngineOptions();
        queueItEngineOptions.d(false);
        try {
            new h(this, RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "waitingRoomCustomerId"), RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "ticketSalesWaitingRoomId"), (String) null, (String) null, new m() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity$initializeQueueIt$queueItEngine$1
                protected void onError(com.disney.wdpro.queueit.a error, String errorMessage) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    this.this$0.shouldLoadPage = true;
                    this.this$0.loadTicketSalesHybrid();
                }

                protected void onQueueActivityClosed() {
                    if (this.this$0.shouldLoadPage) {
                        return;
                    }
                    this.this$0.finish();
                }

                protected void onQueueDisabled(e queueDisabledInfo) {
                    if (queueDisabledInfo != null) {
                        queueDisabledInfo.a();
                    }
                    this.this$0.shouldLoadPage = true;
                    this.this$0.loadTicketSalesHybrid();
                }

                public void onQueueItUnavailable() {
                    this.this$0.shouldLoadPage = true;
                    this.this$0.loadTicketSalesHybrid();
                }

                public void onQueuePassed(n queuePassedInfo) {
                    Intrinsics.checkNotNullParameter(queuePassedInfo, "queuePassedInfo");
                    this.this$0.shouldLoadPage = true;
                    this.this$0.loadTicketSalesHybrid();
                }

                public void onQueueViewWillOpen() {
                }

                protected void onSessionRestart(h queueITEngine) {
                    Intrinsics.checkNotNullParameter(queueITEngine, "queueITEngine");
                    f fVar = this.this$0;
                    if (fVar != null) {
                        try {
                            queueITEngine.e(fVar);
                        } catch (i unused) {
                            Toast.makeText((Context) this.this$0, (CharSequence) "Please try again.", 1).show();
                        }
                    }
                }

                public void onUserExited() {
                }

                public void onWebViewClosed() {
                }
            }, queueItEngineOptions).e(this);
        } catch (i e) {
            e.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) "Please try again.", 1).show();
        }
    }

    private final boolean isTicketSalesScreenEnabled() {
        return Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(getRemoteConfiguration(), "enableTicketSales"), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadTicketSalesHybrid() {
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        TicketSalesHybridFragment.Companion companion = TicketSalesHybridFragment.INSTANCE;
        String str = this.entryPointId;
        Intrinsics.checkNotNull(str);
        FragmentNavigationEntry.b bVarM = cVar.v(companion.newInstance(str)).m();
        if (StringsKt.equals(TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT, this.entryPointId, true) || StringsKt.equals(TicketSalesHybridConstants.TICKET_MODS_ENTRYPOINT, this.entryPointId, true)) {
            bVarM.withAnimations(new com.disney.wdpro.support.anim.e());
        }
        bVarM.navigate();
    }

    private final void startFlow() {
        if ((StringsKt.equals(TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT, this.entryPointId, true) && isTicketSalesScreenEnabled()) || (StringsKt.equals(TicketSalesHybridConstants.TICKET_MODS_ENTRYPOINT, this.entryPointId, true) && getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForTicketModsAndroid"), false))) {
            getStackComponent().hideHeaderNoAnimation();
            if (needsToQueue()) {
                initializeQueueIt();
                return;
            } else {
                loadTicketSalesHybrid();
                return;
            }
        }
        getStackComponent().showHeader();
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        TicketSalesDownScreenFragment.Companion companion = TicketSalesDownScreenFragment.INSTANCE;
        String str = this.entryPointId;
        Intrinsics.checkNotNull(str);
        cVar.v(companion.newInstance(str)).m().navigate();
    }

    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        setOriginalContext(base);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
    }

    @NotNull
    public final a getAppVersionUtils() {
        a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final Context getOriginalContext() {
        Context context = this.originalContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("originalContext");
        return null;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final TicketSalesAnalyticsConfiguration getTicketSalesAnalyticsConfiguration() {
        String string = getString(R.string.ticket_sales_link_category);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.ticket_sales_analytics_stem);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new TicketSalesAnalyticsConfiguration(string, string2, false);
    }

    @NotNull
    public final CommerceHybridEnvironment getTicketSalesAndroidHybridEnvironment() {
        CommerceHybridEnvironment commerceHybridEnvironment = this.ticketSalesAndroidHybridEnvironment;
        if (commerceHybridEnvironment != null) {
            return commerceHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ticketSalesAndroidHybridEnvironment");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.TicketSalesAndroidHybridFragmentListener
    public void navigateToSalesChatScreen() {
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b().j(com.disney.wdpro.commons.deeplink.e.ASYNC_MESSAGING.getLink()).o(generateSalesChatSharedInformation()).k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    public final boolean needsToQueue() {
        return getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForTicketSalesWaitingRoom"), false) && !y.b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "ticketSalesWaitingRoomId"));
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        TicketSalesHybridFragment ticketSalesHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        TicketSalesHybridFragment ticketSalesHybridFragment = ticketSalesHybridFragmentN0 instanceof TicketSalesHybridFragment ? ticketSalesHybridFragmentN0 : null;
        if (ticketSalesHybridFragment != null) {
            ticketSalesHybridFragment.onActivityResult(ActivityResultUtils.INSTANCE.internalAndroidRequestCodeToFragment(requestCode), resultCode, data);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.TicketSalesAndroidHybridFragmentListener
    public void onBackNavigation() {
        onBackPressed();
    }

    public void onBackPressed() {
        TicketSalesHybridFragment ticketSalesHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (!(ticketSalesHybridFragmentN0 instanceof TicketSalesHybridFragment)) {
            super.onBackPressed();
            return;
        }
        TicketSalesHybridFragment ticketSalesHybridFragment = ticketSalesHybridFragmentN0;
        String webViewUrl = ticketSalesHybridFragment.getWebViewUrl();
        if (ticketSalesHybridFragment.isModalOpened()) {
            ticketSalesHybridFragment.sendBackButtonEvent();
            return;
        }
        if (ticketSalesHybridFragment.isConfirmationLoaded()) {
            ticketSalesHybridFragment.dismiss();
            return;
        }
        if (!ticketSalesHybridFragment.canWebViewGoBack()) {
            super.onBackPressed();
            return;
        }
        if (StringsKt.contains$default(webViewUrl, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(webViewUrl, TicketSalesHybridConstants.CHANGE_TICKETS_URL, false, 2, (Object) null)) {
            ticketSalesHybridFragment.webViewGoBack();
        } else if (StringsKt.contains$default(webViewUrl, TicketSalesHybridConstants.ADMISSIONS_TICKETS_DATES_URL, false, 2, (Object) null) || StringsKt.contains$default(webViewUrl, TicketSalesHybridConstants.ADMISSIONS_TICKETS_ADDONS_URL, false, 2, (Object) null)) {
            ticketSalesHybridFragment.sendWebBackButtonWasClickedEvent();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.entryPointId = extras.getString("entryPoint");
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ticket_sales_android_hybrid_main_activity);
        startFlow();
    }

    protected void onDestroy() {
        if (b0.INSTANCE.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.TicketSalesAndroidHybridFragmentListener
    public void onDismissPressed() {
        finish();
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        TicketSalesHybridFragment ticketSalesHybridFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (ticketSalesHybridFragmentN0 instanceof TicketSalesHybridFragment) {
            ticketSalesHybridFragmentN0.onLoginEvent(loginDataEvent.isSuccess());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.TicketSalesAndroidHybridFragmentListener
    public void onLoginPressed() {
        ProfileConfiguration profileConfiguration = getProfileConfiguration();
        Intrinsics.checkNotNull(profileConfiguration);
        navigate((String) null, profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity.onLoginPressed.1
            public boolean onCancel() {
                TicketSalesHybridFragment ticketSalesHybridFragmentN0 = TicketSalesHybridActivity.this.getSupportFragmentManager().n0(R.id.fragment_container);
                if (ticketSalesHybridFragmentN0 instanceof TicketSalesHybridFragment) {
                    TicketSalesHybridFragment ticketSalesHybridFragment = ticketSalesHybridFragmentN0;
                    ticketSalesHybridFragment.loginFailed();
                    ticketSalesHybridFragment.onFinishLoadingScreen();
                    String webViewUrl = ticketSalesHybridFragment.getWebViewUrl();
                    if (webViewUrl != null && StringsKt.contains$default(webViewUrl, "checkout-booking", false, 2, (Object) null)) {
                        ticketSalesHybridFragment.webViewGoBack();
                    }
                    if (StringsKt.equals(TicketSalesHybridConstants.TICKET_MODS_ENTRYPOINT, TicketSalesHybridActivity.this.entryPointId, true)) {
                        TicketSalesHybridActivity.this.finish();
                    }
                }
                return true;
            }

            public boolean onError() {
                TicketSalesHybridFragment ticketSalesHybridFragmentN0 = TicketSalesHybridActivity.this.getSupportFragmentManager().n0(R.id.fragment_container);
                if (!(ticketSalesHybridFragmentN0 instanceof TicketSalesHybridFragment)) {
                    return false;
                }
                ticketSalesHybridFragmentN0.loginFailed();
                return false;
            }

            public boolean onSuccess() {
                return false;
            }
        }).build());
    }

    public final void setAppVersionUtils(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setOriginalContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.originalContext = context;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setTicketSalesAndroidHybridEnvironment(@NotNull CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "<set-?>");
        this.ticketSalesAndroidHybridEnvironment = commerceHybridEnvironment;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }
}
