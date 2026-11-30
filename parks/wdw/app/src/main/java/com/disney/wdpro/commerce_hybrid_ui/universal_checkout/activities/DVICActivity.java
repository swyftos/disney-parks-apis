package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.RememberMeCookie;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.views.SuperscriptSpanAdjuster;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u009e\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u009e\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0014¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\bH\u0014¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J#\u00105\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0005J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u0011¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\b¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0005J1\u0010A\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u00062\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u000bH\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010CH\u0007¢\u0006\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010|\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$DVICNativeInterstitialListener;", "<init>", "()V", "", "encodedRememberMeCookie", "", "initWebHybrid", "(Ljava/lang/String;)V", "", "canWebViewGoBack", "()Z", "webViewGoBack", "Landroid/text/SpannableString;", "spannableString", "", "index", "path", "adjustSuperScriptAppearance", "(Landroid/text/SpannableString;ILjava/lang/String;)V", "loadDVIC", "hideNavigationHeader", "Landroid/graphics/drawable/Drawable;", "drawable", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$ProfileEvent;", "event", "onProfileLoaded", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$ProfileEvent;)V", "onStart", "onResume", "onBackPressed", "onReadyForRequestItems", "", "alertMessage", "url", "onShowDialog", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "onDestroy", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "progressValue", "showLoader", "(I)V", "hideLoader", "onFinishedCalled", "updateWebViewUI", "(Ljava/lang/String;ZIZ)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "startUrl", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "webViewHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "originalContext", "Landroid/content/Context;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DVICActivity extends com.disney.wdpro.support.activities.f implements UniversalCheckoutHelper.UniversalCheckoutHelperListener, UniversalCheckoutHelper.DVICNativeInterstitialListener {

    @NotNull
    private static final String BUNDLE_URL = "BUNDLE_URL";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public CommerceHybridConfiguration commerceHybridConfiguration;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;

    @Nullable
    private HybridCoordinator coordinator;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;

    @Nullable
    private Context originalContext;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;

    @Nullable
    private ProgressBar progressBar;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private String startUrl;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private UniversalCheckoutHelper universalCheckoutHelper;

    @Nullable
    private WebView webView;

    @Nullable
    private SnowballHeader webViewHeader;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity$Companion;", "", "<init>", "()V", DVICActivity.BUNDLE_URL, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String url) {
            Intent intent = new Intent(context, (Class<?>) DVICActivity.class);
            intent.putExtra(DVICActivity.BUNDLE_URL, url);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    private final void adjustSuperScriptAppearance(SpannableString spannableString, int index, String path) {
        if (index != -1) {
            spannableString.setSpan(new SuperscriptSpanAdjuster(), index, path.length() + index, 33);
        }
    }

    private final boolean canWebViewGoBack() {
        String url;
        WebView webView;
        WebView webView2 = this.webView;
        if (webView2 != null && (url = webView2.getUrl()) != null) {
            String str = this.startUrl;
            Intrinsics.checkNotNull(str);
            if (!StringsKt.contains$default(url, str, false, 2, (Object) null) && (webView = this.webView) != null && webView.canGoBack()) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str) {
        return INSTANCE.createIntent(context, str);
    }

    private final void hideNavigationHeader() {
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null) {
            snowballHeader.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDVIC() {
        HybridFragment hybridFragment;
        if (this.webView == null) {
            HybridCoordinator hybridCoordinator = this.coordinator;
            this.webView = (hybridCoordinator == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) ? null : hybridFragment.webView;
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper != null) {
                universalCheckoutHelper.fetchJwtToken();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onShowDialog$lambda$0(String str, DVICActivity dVICActivity, DialogInterface dialogInterface, int i) {
        if (str != null && StringsKt.contains$default(str, UniversalCheckoutConstants.CHASE_GATEWAY_PATH, false, 2, (Object) null)) {
            UniversalCheckoutHelper universalCheckoutHelper = dVICActivity.universalCheckoutHelper;
            Intrinsics.checkNotNull(universalCheckoutHelper);
            universalCheckoutHelper.sendContinueButtonEvent();
        }
        UniversalCheckoutHelper universalCheckoutHelper2 = dVICActivity.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper2);
        universalCheckoutHelper2.navigateToChaseScreen(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onShowDialog$lambda$1(DVICActivity dVICActivity, DialogInterface dialogInterface, int i) {
        UniversalCheckoutHelper universalCheckoutHelper = dVICActivity.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper);
        universalCheckoutHelper.sendCancelButtonEvent();
        Intrinsics.checkNotNull(dialogInterface);
        dialogInterface.dismiss();
    }

    private final void setNavigationDrawable(Drawable drawable) {
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null) {
            snowballHeader.setNavigationIcon(drawable);
        }
    }

    private final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(@Nullable Context base) {
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final CommerceHybridConfiguration getCommerceHybridConfiguration() {
        CommerceHybridConfiguration commerceHybridConfiguration = this.commerceHybridConfiguration;
        if (commerceHybridConfiguration != null) {
            return commerceHybridConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    @NotNull
    public final CommerceHybridSecretConfig getCommerceHybridSecretConfig() {
        CommerceHybridSecretConfig commerceHybridSecretConfig = this.commerceHybridSecretConfig;
        if (commerceHybridSecretConfig != null) {
            return commerceHybridSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }

    @NotNull
    public final CommerceHybridEnvironment getEnvironment() {
        CommerceHybridEnvironment commerceHybridEnvironment = this.environment;
        if (commerceHybridEnvironment != null) {
            return commerceHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException(UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        return null;
    }

    @NotNull
    public final GlobalResourceManager getGlobalResourceManager() {
        GlobalResourceManager globalResourceManager = this.globalResourceManager;
        if (globalResourceManager != null) {
            return globalResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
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
    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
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

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    public final void hideLoader() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void initWebHybrid() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10000 && resultCode == 20000) {
            finish();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void onBackPressed() {
        UniversalCheckoutHelper universalCheckoutHelper;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            Intrinsics.checkNotNull(hybridCoordinator);
            if (hybridCoordinator.getHybridFragment() != null && (universalCheckoutHelper = this.universalCheckoutHelper) != null && universalCheckoutHelper.getIsModalOpened()) {
                HybridCoordinator hybridCoordinator2 = this.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator2);
                hybridCoordinator2.getHybridFragment().sendBackButtonEvent();
                return;
            }
        }
        if (canWebViewGoBack()) {
            webViewGoBack();
        } else {
            getUniversalCheckoutDataManager().setReloadUC(true);
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.startUrl = extras.getString(BUNDLE_URL);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.universal_checkout_hybrid_view_with_header_activity);
        try {
            getStackComponent().getToolbar().hide();
        } catch (UnsupportedOperationException e) {
            e.getMessage();
        }
        this.progressBar = (ProgressBar) findViewById(R.id.progress);
        this.webViewHeader = findViewById(R.id.toolbar);
        this.loaderContainer = findViewById(R.id.commerce_hybrid_loader_container);
        this.loader = findViewById(R.id.commerce_hybrid_loader);
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.h
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.i
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("HybridPageLoad", DVICActivity.class.getSimpleName(), t.c.COMMERCE, t.b.FULL, MapsKt.emptyMap());
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(gVar, aVar);
        }
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        CoordinatorLayout.f layoutParams = ((FrameLayout) findViewById(R.id.container)).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        layoutParams.o(new AppBarLayout.ScrollingViewBehavior());
        showLoader(0);
        hideNavigationHeader();
    }

    public void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        WebView webView = this.webView;
        if (webView != null) {
            Intrinsics.checkNotNull(webView);
            webView.stopLoading();
        }
    }

    @Subscribe
    public final void onFetchJwtToken(@Nullable UniversalCheckoutDataManager.JwtTokenResponseEvent event) {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.onReadyForSSO();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            getUniversalCheckoutDataManager().setJwt(null);
            getUniversalCheckoutDataManager().fetchProfile();
            return;
        }
        hideLoader();
        if (this.universalCheckoutHelper == null) {
            CommerceHybridEnvironment environment = getEnvironment();
            com.disney.wdpro.aligator.c cVar = this.navigator;
            Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
            com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            AuthenticationManager authenticationManager = this.authenticationManager;
            Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
            this.universalCheckoutHelper = new UniversalCheckoutHelper(this, environment, cVar, kVar, authenticationManager, true, getProfileManager(), getUniversalCheckoutDataManager(), getCommerceHybridConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), null, 8192, null);
        }
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper);
        universalCheckoutHelper.showErrorBanner(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onProfileLoaded(@NotNull UniversalCheckoutDataManager.ProfileEvent event) {
        RememberMeCookie rememberMeCookie;
        Profile payload;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || (payload = event.getPayload()) == null || payload.getName() == null || y.b(this.authenticationManager.getUserSwid())) {
            rememberMeCookie = new RememberMeCookie(null, null, null, this.authenticationManager.getUserSwid(), null, null, 32, null);
        } else {
            String id = null;
            this.webView = null;
            PersonName name = payload.getName();
            Intrinsics.checkNotNull(name);
            String str = (String) name.getFirstName().h();
            PersonName name2 = payload.getName();
            Intrinsics.checkNotNull(name2);
            String str2 = (String) name2.getLastName().h();
            if (payload.getAvatar() != null) {
                Avatar avatar = payload.getAvatar();
                Intrinsics.checkNotNull(avatar);
                id = avatar.getId();
            }
            rememberMeCookie = new RememberMeCookie(str, str2, id, this.authenticationManager.getUserSwid(), payload.getEmail(), null, 32, null);
        }
        if (!getUniversalCheckoutDataManager().hasRequestedForSecondaryLogin()) {
            initWebHybrid(rememberMeCookie.encode());
            return;
        }
        getUniversalCheckoutDataManager().setHasRequestedForSecondaryLogin(false);
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.sendSecondaryLoginResult(rememberMeCookie);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void onReadyForRequestItems() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.updateScreenFlag();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.DVICNativeInterstitialListener
    public void onShowDialog(@Nullable CharSequence alertMessage, @Nullable final String url) {
        SpannableString spannableString = new SpannableString(StringsKt.replace$default(String.valueOf(alertMessage), "®", "®", false, 4, (Object) null));
        String string = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default(string, "®", 0, false, 6, (Object) null);
        String string2 = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(string2, "®", 0, false, 6, (Object) null);
        adjustSuperScriptAppearance(spannableString, iIndexOf$default, "®");
        adjustSuperScriptAppearance(spannableString, iLastIndexOf$default, "®");
        new com.disney.wdpro.support.dialog.g.a(this).f(spannableString).e(false).i(R.string.universal_checkout_common_continue, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DVICActivity.onShowDialog$lambda$0(url, this, dialogInterface, i);
            }
        }).g(getString(android.R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DVICActivity.onShowDialog$lambda$1(this.a, dialogInterface, i);
            }
        }).l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
        if (this.webView == null) {
            if (this.authenticationManager.isUserAuthenticated()) {
                getUniversalCheckoutDataManager().fetchProfile();
            } else {
                initWebHybrid(null);
            }
        }
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setCommerceHybridConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public final void setCommerceHybridSecretConfig(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "<set-?>");
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public final void setEnvironment(@NotNull CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "<set-?>");
        this.environment = commerceHybridEnvironment;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void showLoader(int progressValue) {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.u();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void updateWebViewUI(@Nullable String url, boolean showLoader, int progressValue, boolean onFinishedCalled) {
        View view;
        if (!showLoader || ((view = this.loaderContainer) != null && view.getVisibility() == 8)) {
            hideLoader();
        } else {
            showLoader(progressValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initWebHybrid(String encodedRememberMeCookie) {
        CommerceHybridEnvironment environment = getEnvironment();
        com.disney.wdpro.aligator.c cVar = this.navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        UniversalCheckoutHelper universalCheckoutHelper = new UniversalCheckoutHelper(this, environment, cVar, kVar, authenticationManager, true, getProfileManager(), getUniversalCheckoutDataManager(), getCommerceHybridConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), null, 8192, null);
        this.universalCheckoutHelper = universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper);
        universalCheckoutHelper.setUniversalCheckoutHelperListener(this);
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper2);
        universalCheckoutHelper2.setDVICNativeInterstitialListener(this);
        UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper3);
        universalCheckoutHelper3.initWebHybrid(UniversalCheckoutConstants.DVIC_LANDING_PAGE_ENTRYPOINT, this.startUrl, encodedRememberMeCookie);
        UniversalCheckoutHelper universalCheckoutHelper4 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper4);
        HybridCoordinator coordinator = universalCheckoutHelper4.getCoordinator();
        this.coordinator = coordinator;
        Intrinsics.checkNotNull(coordinator);
        PrintPlugin plugin = coordinator.getPlugin("PrintPlugin");
        if (plugin != null) {
            plugin.setPrintContext(this.originalContext);
        }
        com.disney.wdpro.aligator.c cVar2 = this.navigator;
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        cVar2.v(hybridCoordinator.getHybridFragment()).o(R.id.hybridfragment).m().navigate();
        getSupportFragmentManager().u1(new FragmentManager.m() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity.initWebHybrid.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (f instanceof HybridFragment) {
                    UniversalCheckoutHelper universalCheckoutHelper5 = DVICActivity.this.universalCheckoutHelper;
                    if (universalCheckoutHelper5 != null) {
                        universalCheckoutHelper5.updateScreenFlag();
                    }
                    DVICActivity.this.showLoader(0);
                    DVICActivity.this.loadDVIC();
                }
            }
        }, false);
        if (b0.INSTANCE.a()) {
            return;
        }
        UniversalCheckoutHelper universalCheckoutHelper5 = this.universalCheckoutHelper;
        if (universalCheckoutHelper5 != null) {
            universalCheckoutHelper5.onFinishLoadingScreen(null, false);
        }
        UniversalCheckoutHelper universalCheckoutHelper6 = this.universalCheckoutHelper;
        if (universalCheckoutHelper6 != null) {
            universalCheckoutHelper6.onDisabledWebView();
        }
    }
}
