package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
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
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid.HybridUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid.JSWebViewBridge;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid.JSWebViewBridgeMapping;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid.PdfViewerHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.views.SuperscriptSpanAdjuster;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.y;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¥\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J9\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016\"\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0005J\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001d¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\t¢\u0006\u0004\b6\u0010\u0005J\u0017\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b8\u00109J1\u0010;\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u00122\u0006\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0012H\u0007¢\u0006\u0004\bA\u00109J\u0017\u0010B\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0012H\u0007¢\u0006\u0004\bB\u00109J#\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u00107\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010|\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001¨\u0006¦\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$DVICNativeInterstitialListener;", "<init>", "()V", "", "canWebViewGoBack", "()Z", "", "webViewGoBack", "loadChase", "showBackNavigation", "Landroid/graphics/drawable/Drawable;", "drawable", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "handlePdfDisplayError", "", "initialScriptToEvaluate", "Landroid/webkit/ValueCallback;", "callback", "", "", "params", "performEvaluation", "(Ljava/lang/String;Landroid/webkit/ValueCallback;[Ljava/lang/Object;)Z", "Landroid/text/SpannableString;", "spannableString", "", "index", "path", "adjustSuperScriptAppearance", "(Landroid/text/SpannableString;ILjava/lang/String;)V", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initWebHybrid", "onResume", "onBackPressed", "onReadyForRequestItems", "onDestroy", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "progressValue", "showLoader", "(I)V", "hideLoader", "url", "updateHeaderUrl", "(Ljava/lang/String;)V", "onFinishedCalled", "updateWebViewUI", "(Ljava/lang/String;ZIZ)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "getPDFDocument", "onFinish", "", "alertMessage", "onShowDialog", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "startUrl", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "Landroid/widget/FrameLayout;", "contentContainer", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "webViewHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/JSWebViewBridge;", "jsWebViewBridge", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/JSWebViewBridge;", "originalContext", "Landroid/content/Context;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nChaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChaseActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,552:1\n1#2:553\n29#3:554\n29#3:555\n*S KotlinDebug\n*F\n+ 1 ChaseActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity\n*L\n426#1:554\n435#1:555\n*E\n"})
public final class ChaseActivity extends com.disney.wdpro.support.activities.f implements UniversalCheckoutHelper.UniversalCheckoutHelperListener, UniversalCheckoutHelper.DVICNativeInterstitialListener {

    @NotNull
    private static final String BUNDLE_URL = "BUNDLE_URL";
    public static final int CHASE_REQUEST_CODE = 10000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int DISMISS_DVIC_RESULT_CODE = 20000;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public CommerceHybridConfiguration commerceHybridConfiguration;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;

    @Nullable
    private FrameLayout contentContainer;

    @Nullable
    private HybridCoordinator coordinator;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Nullable
    private JSWebViewBridge jsWebViewBridge;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;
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

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity$Companion;", "", "<init>", "()V", "CHASE_REQUEST_CODE", "", "DISMISS_DVIC_RESULT_CODE", ChaseActivity.BUNDLE_URL, "", "createIntent", "Landroid/content/Intent;", "currentActivity", "Landroid/app/Activity;", "url", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Activity currentActivity, @Nullable String url) {
            Intent intent = new Intent(currentActivity, (Class<?>) ChaseActivity.class);
            intent.putExtra(ChaseActivity.BUNDLE_URL, url);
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
        boolean zAreEqual;
        String url;
        WebView webView = this.webView;
        Boolean boolValueOf = null;
        if ((webView != null ? webView.getUrl() : null) != null) {
            String str = this.startUrl;
            if (str != null) {
                WebView webView2 = this.webView;
                if (webView2 != null && (url = webView2.getUrl()) != null) {
                    boolValueOf = Boolean.valueOf(StringsKt.contains$default(url, str, false, 2, (Object) null));
                }
                zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                WebView webView3 = this.webView;
                if (webView3 != null && webView3.canGoBack()) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Activity activity, @Nullable String str) {
        return INSTANCE.createIntent(activity, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handlePdfDisplayError() {
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.a
            @Override // java.lang.Runnable
            public final void run() {
                ChaseActivity.handlePdfDisplayError$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePdfDisplayError$lambda$0(ChaseActivity chaseActivity) {
        try {
            chaseActivity.performEvaluation(HybridUtils.SCRIPT_CALL_SHOULD_NATIVE_HANDLE_BUTTON_PRESSED, new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ChaseActivity.handlePdfDisplayError$lambda$0$0((String) obj);
                }
            }, HybridUtils.PDF_DISPLAY_ERROR_JS_BRIDGE_STATUS);
        } catch (Exception e) {
            ExceptionsKt.stackTraceToString(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePdfDisplayError$lambda$0$0(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadChase() {
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        HybridFragment hybridFragment;
        if (this.webView == null) {
            HybridCoordinator hybridCoordinator = this.coordinator;
            WebView webView = (hybridCoordinator == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) ? null : hybridFragment.webView;
            this.webView = webView;
            if (webView != null && (settings3 = webView.getSettings()) != null) {
                settings3.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
            }
            WebView webView2 = this.webView;
            if (webView2 != null && (settings2 = webView2.getSettings()) != null) {
                settings2.setLoadWithOverviewMode(true);
            }
            WebView webView3 = this.webView;
            if (webView3 != null && (settings = webView3.getSettings()) != null) {
                settings.setUseWideViewPort(true);
            }
            if (getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForChaseDAO"), false)) {
                JSWebViewBridge jSWebViewBridge = new JSWebViewBridge();
                this.jsWebViewBridge = jSWebViewBridge;
                Intrinsics.checkNotNull(jSWebViewBridge);
                jSWebViewBridge.buildJSBridge(this);
                WebView webView4 = this.webView;
                if (webView4 != null) {
                    webView4.addJavascriptInterface(this, JSWebViewBridge.INSTANCE.getAPP_JS_BRIDGE());
                }
            }
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper != null) {
                universalCheckoutHelper.fetchJwtToken();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onShowDialog$lambda$0(String str, ChaseActivity chaseActivity, DialogInterface dialogInterface, int i) {
        UniversalCheckoutHelper universalCheckoutHelper;
        Intrinsics.checkNotNull(str);
        if (StringsKt.contains$default(str, UniversalCheckoutConstants.CHASE_GATEWAY_PATH, false, 2, (Object) null) && (universalCheckoutHelper = chaseActivity.universalCheckoutHelper) != null) {
            universalCheckoutHelper.sendContinueButtonEvent();
        }
        UniversalCheckoutHelper universalCheckoutHelper2 = chaseActivity.universalCheckoutHelper;
        if (universalCheckoutHelper2 != null) {
            universalCheckoutHelper2.navigateToChaseScreen(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onShowDialog$lambda$1(ChaseActivity chaseActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        UniversalCheckoutHelper universalCheckoutHelper = chaseActivity.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.sendCancelButtonEvent();
        }
        dialogInterface.dismiss();
    }

    private final boolean performEvaluation(String initialScriptToEvaluate, ValueCallback<String> callback, Object... params) {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(params, params.length);
            String str = String.format(initialScriptToEvaluate, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            WebView webView = this.webView;
            if (webView == null) {
                return true;
            }
            webView.evaluateJavascript(str, callback);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final void setNavigationDrawable(Drawable drawable) {
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null) {
            snowballHeader.setNavigationIcon(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showBackNavigation() {
        setNavigationDrawable(new r80.a(this, R.font.peptasia, R.string.icon_previous, 17.0f, (Integer) null));
    }

    private final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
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

    /* JADX WARN: Multi-variable type inference failed */
    @JSWebViewBridgeMapping("getPDFDocument")
    @JavascriptInterface
    public final void getPDFDocument(@NotNull String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HybridUtils hybridUtils = HybridUtils.INSTANCE;
        Map<String, String> mapConvertJavaScriptParamsToMap = hybridUtils.convertJavaScriptParamsToMap(params);
        if (mapConvertJavaScriptParamsToMap == null) {
            LogInstrumentation.e(ChaseActivity.class.getSimpleName(), "paramsMap is null");
            handlePdfDisplayError();
            return;
        }
        String str = mapConvertJavaScriptParamsToMap.get("contentType");
        String str2 = mapConvertJavaScriptParamsToMap.get("url");
        String str3 = mapConvertJavaScriptParamsToMap.get("data");
        if (str3 != null && str3.length() != 0) {
            try {
                String strDecode = URLDecoder.decode(str3, StandardCharsets.UTF_8.name());
                PdfViewerHelper pdfViewerHelper = PdfViewerHelper.INSTANCE;
                pdfViewerHelper.viewPdfFile(pdfViewerHelper.writeBytesAsFile(this, Base64.decode(strDecode, 0)), this, hybridUtils.getPdfAuthority(this));
                return;
            } catch (Exception e) {
                ExceptionsKt.stackTraceToString(e);
                handlePdfDisplayError();
                return;
            }
        }
        if (str2 == null || str2.length() == 0) {
            handlePdfDisplayError();
            return;
        }
        try {
            if (StringsKt.equals(str, "pdf", true)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                String strDecode2 = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
                Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
                intent.setDataAndType(Uri.parse(strDecode2), "application/pdf");
                intent.addFlags(1);
                startActivity(intent);
                return;
            }
            if (!StringsKt.equals(str, "html", true)) {
                handlePdfDisplayError();
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            String strDecode3 = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strDecode3, "decode(...)");
            intent2.setData(Uri.parse(strDecode3));
            intent2.addFlags(1);
            startActivity(intent2);
        } catch (Exception e2) {
            ExceptionsKt.stackTraceToString(e2);
            handlePdfDisplayError();
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void initWebHybrid() {
        CommerceHybridEnvironment environment = getEnvironment();
        com.disney.wdpro.aligator.c cVar = this.navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        UniversalCheckoutHelper universalCheckoutHelper = new UniversalCheckoutHelper(this, environment, cVar, kVar, authenticationManager, true, getProfileManager(), getUniversalCheckoutDataManager(), getCommerceHybridConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), null, 8192, null);
        this.universalCheckoutHelper = universalCheckoutHelper;
        universalCheckoutHelper.initWebHybrid(UniversalCheckoutConstants.CHASE_LANDING_PAGE_ENTRYPOINT, this.startUrl, null);
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 != null) {
            universalCheckoutHelper2.setUniversalCheckoutHelperListener(this);
        }
        UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
        if (universalCheckoutHelper3 != null) {
            universalCheckoutHelper3.setDVICNativeInterstitialListener(this);
        }
        UniversalCheckoutHelper universalCheckoutHelper4 = this.universalCheckoutHelper;
        HybridCoordinator coordinator = universalCheckoutHelper4 != null ? universalCheckoutHelper4.getCoordinator() : null;
        this.coordinator = coordinator;
        Plugin plugin = coordinator != null ? coordinator.getPlugin("PrintPlugin") : null;
        PrintPlugin printPlugin = plugin instanceof PrintPlugin ? (PrintPlugin) plugin : null;
        if (printPlugin != null) {
            Context context = this.originalContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalContext");
                context = null;
            }
            printPlugin.setPrintContext(context);
        }
        com.disney.wdpro.aligator.c cVar2 = this.navigator;
        HybridCoordinator hybridCoordinator = this.coordinator;
        cVar2.v(hybridCoordinator != null ? hybridCoordinator.getHybridFragment() : null).o(R.id.hybridfragment).m().navigate();
        getSupportFragmentManager().u1(new FragmentManager.m() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity.initWebHybrid.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (f instanceof HybridFragment) {
                    ChaseActivity.this.loadChase();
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

    /* JADX WARN: Multi-variable type inference failed */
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
            return;
        }
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null && snowballHeader.getVisibility() == 8) {
            getUniversalCheckoutDataManager().setReloadUC(true);
            setResult(DISMISS_DVIC_RESULT_CODE);
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Toolbar toolbar;
        Toolbar toolbar2;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.startUrl = extras.getString(BUNDLE_URL);
        }
        super.onCreate(savedInstanceState);
        if (Intrinsics.areEqual(getCommerceHybridConfiguration().getIsScreenRecordingEnabled(), Boolean.FALSE)) {
            getWindow().setFlags(8192, 8192);
        }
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
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.e
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.f
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("HybridPageLoad", ChaseActivity.class.getSimpleName(), t.c.COMMERCE, t.b.FULL, MapsKt.emptyMap());
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(gVar, aVar);
        }
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.container);
        this.contentContainer = frameLayout;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
        if (fVar != null) {
            fVar.o(new AppBarLayout.ScrollingViewBehavior());
        }
        showBackNavigation();
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null && (toolbar2 = snowballHeader.getToolbar()) != null) {
            toolbar2.setNavigationContentDescription(R.string.back_button);
        }
        SnowballHeader snowballHeader2 = this.webViewHeader;
        if (snowballHeader2 != null && (toolbar = snowballHeader2.getToolbar()) != null) {
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.onBackPressed();
                }
            });
        }
        initWebHybrid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        PdfViewerHelper pdfViewerHelper = PdfViewerHelper.INSTANCE;
        pdfViewerHelper.deletePdfAgreementsDir(pdfViewerHelper.getPdfAgreementsDir(this));
        WebView webView = this.webView;
        if (webView != null) {
            webView.clearCache(true);
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.stopLoading();
        }
    }

    @Subscribe
    public final void onFetchJwtToken(@NotNull UniversalCheckoutDataManager.JwtTokenResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.onReadyForSSO();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JSWebViewBridgeMapping("onFinish")
    @JavascriptInterface
    public final void onFinish(@NotNull String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        getUniversalCheckoutDataManager().setReloadUC(true);
        setResult(DISMISS_DVIC_RESULT_CODE);
        finish();
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            getUniversalCheckoutDataManager().setJwt(null);
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper != null) {
                universalCheckoutHelper.fetchJwtToken();
                return;
            }
            return;
        }
        hideLoader();
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 != null) {
            universalCheckoutHelper2.showErrorBanner(true);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void onReadyForRequestItems() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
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
        new com.disney.wdpro.support.dialog.g.a(this).f(spannableString).e(false).i(R.string.universal_checkout_common_continue, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChaseActivity.onShowDialog$lambda$0(url, this, dialogInterface, i);
            }
        }).g(getString(android.R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChaseActivity.onShowDialog$lambda$1(this.a, dialogInterface, i);
            }
        }).l();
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
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 != null) {
            progressBar2.setProgress(progressValue);
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void updateHeaderUrl(@Nullable String url) {
        String host;
        if (y.b(url)) {
            host = null;
        } else {
            try {
                host = new URI(url).getHost();
            } catch (URISyntaxException e) {
                e.printStackTrace();
                host = null;
            }
        }
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(host);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void updateWebViewUI(@Nullable String url, boolean showLoader, int progressValue, boolean onFinishedCalled) {
        WebView webView;
        if (url == null || !StringsKt.contains$default(url, UniversalCheckoutConstants.VISA_CARD_PATH, false, 2, (Object) null)) {
            SnowballHeader snowballHeader = this.webViewHeader;
            if (snowballHeader != null) {
                snowballHeader.setVisibility(0);
            }
        } else {
            SnowballHeader snowballHeader2 = this.webViewHeader;
            if (snowballHeader2 != null) {
                snowballHeader2.setVisibility(8);
            }
        }
        if (showLoader) {
            showLoader(progressValue);
        } else {
            hideLoader();
            if (getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForChaseDAO"), false) && onFinishedCalled && (webView = this.webView) != null) {
                JSWebViewBridge jSWebViewBridge = this.jsWebViewBridge;
                String str = "javascript:" + (jSWebViewBridge != null ? jSWebViewBridge.generateApiFromRegisteredMethods() : null);
                WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                webView.loadUrl(str);
            }
        }
        if (url != null) {
            updateHeaderUrl(url);
        }
    }
}
