package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.google.common.collect.q1;
import com.wdpr.ee.ra.rahybrid.model.Bundle;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebContentSyncConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.model.ProxyConfig;
import com.wdpr.ee.ra.rahybrid.model.WebServerConfig;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J[\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010-JQ\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b/\u00100JQ\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0014\u00101J%\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u00102\u001a\u00020\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00020.0\u0012¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u0002062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b7\u00108J%\u00109\u001a\u0004\u0018\u00010.2\u0006\u00102\u001a\u00020\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00020.0\u0012¢\u0006\u0004\b9\u0010:J%\u0010>\u001a\u00020\b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00122\b\u0010=\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020)2\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0\u0012¢\u0006\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010CR\u0014\u0010E\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010CR\u0014\u0010F\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010CR\u0014\u0010G\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010CR\u0014\u0010H\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010CR\u0014\u0010I\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010CR\u0014\u0010J\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010CR\u0014\u0010K\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010CR\u0014\u0010L\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010CR\u0014\u0010M\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010CR\u0014\u0010N\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010CR\u0014\u0010O\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010CR\u0014\u0010P\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010CR\u0014\u0010Q\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010CR\u0014\u0010R\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010CR\u0014\u0010S\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010CR\u0014\u0010T\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010CR\u0014\u0010U\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010CR\u0014\u0010V\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010CR\u0014\u0010W\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010CR\u0014\u0010X\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u0010CR\u0014\u0010Y\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bY\u0010CR\u0014\u0010Z\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bZ\u0010CR\u0014\u0010[\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u0010CR\u0014\u0010\\\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\\\u0010CR\u0014\u0010]\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010CR\u0014\u0010^\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b^\u0010CR\u0014\u0010_\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010CR\u0014\u0010`\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u0010CR\u0014\u0010a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010CR\u0014\u0010b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010CR\u0014\u0010c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010CR\u0014\u0010d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010CR\u0014\u0010e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010CR\u0014\u0010f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010CR\u0014\u0010g\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u0010CR\u0014\u0010h\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u0010CR\u0014\u0010i\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bi\u0010CR\u0014\u0010j\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bj\u0010CR\u0014\u0010k\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bk\u0010CR\u0014\u0010l\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bl\u0010CR\u0014\u0010n\u001a\u00020m8\u0006X\u0086T¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020m8\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010oR\u0014\u0010q\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010CR\u0014\u0010r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010CR\u0014\u0010s\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bs\u0010CR\u0014\u0010t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bt\u0010CR\u0014\u0010u\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bu\u0010CR\u0014\u0010v\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bv\u0010CR\u0014\u0010w\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bw\u0010CR\u0014\u0010x\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bx\u0010CR\u0014\u0010y\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\by\u0010C¨\u0006z"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/HybridUtilities;", "", "<init>", "()V", "", "targetEntryPoint", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "", "isUserLoggedIn", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "isContentBundleSyncing", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "createHybridWebConfig", "(Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;ZLcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Z)Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "createPluginConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Ljava/lang/String;Z)Ljava/util/List;", "pluginId", "plugins", "findPluginConfig", "(Ljava/lang/String;Ljava/util/List;)Z", "createHybridWebConfigBundle", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;)Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "unifiedCheckoutRemoteManifestUrl", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebContentSyncConfig;", "createWebContentSyncConfig", "(Ljava/lang/String;)Lcom/wdpr/ee/ra/rahybrid/model/HybridWebContentSyncConfig;", "baseWebUrl", "Lcom/wdpr/ee/ra/rahybrid/model/WebServerConfig;", "createWebServerConfig", "(Ljava/lang/String;)Lcom/wdpr/ee/ra/rahybrid/model/WebServerConfig;", "Lcom/wdpr/ee/ra/rahybrid/model/ProxyConfig;", "createProxyConfigs", "(Ljava/lang/String;)Ljava/util/List;", "Landroid/webkit/CookieManager;", "cookieManager", "", "clearCookies", "(Landroid/webkit/CookieManager;)V", "url", "(Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;ZLjava/util/List;Ljava/lang/String;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Z)Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "createEntryPointsConfig", "(Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;ZLjava/lang/String;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Z)Ljava/util/List;", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;Ljava/util/List;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Ljava/lang/String;Z)Ljava/util/List;", "entryPointId", "entryPointsConfigs", "findStartUrl", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "Lcom/wdpr/ee/ra/rahybrid/model/Bundle;", "createBundle", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;)Lcom/wdpr/ee/ra/rahybrid/model/Bundle;", "findEntryPointsConfig", "(Ljava/lang/String;Ljava/util/List;)Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "Ljava/net/HttpCookie;", "cookieList", "cookieName", "isCookieInjected", "(Ljava/util/List;Ljava/lang/String;)Z", "removeDuplicateJwtCookies", "(Ljava/util/List;)V", "UCNAVIGATION_PLUGIN", "Ljava/lang/String;", "UCURL_MANAGER_PLUGIN", "UCWEBVIEW_LIFECYCLE_PLUGIN", "SSO_PLUGIN", "NATIVE_BRIDGE_NOTIFICATION_PLUGIN", "DVIC_NAVIGATION_PLUGIN", "KEY_NAME_BACK_BUTTON", "KEY_NAME_DISMISS_BUTTON", "KEY_NAME_PAYMENT_SHEET_FINISH", "KEY_NAME_CONFIRMATION_LOADED", "KEY_NAME_READY_FOR_REQUEST_ITEMS", "KEY_CALL_BACK_UC", "PARAM_KEY_CALL_BACK_TYPE", "PARAM_KEY_ITEMS", "PARAM_VALUE_CHECKOUT_REQUEST_ITEMS", "PARAM_VALUE_SHOW_DISMISS_MODAL", "COMMAND_NAME_BACK_BUTTON", "COMMAND_NAME_DISMISS_BUTTON", "COMMAND_PAYMENT_SHEET_FINISH", "COMMAND_CONFIRMATION_LOADED", "COMMAND_READY_FOR_REQUEST_ITEMS", "KEY_NAME_OPEN_CHASE", "KEY_NAME_SHOW_DVIC_CONTENT", "KEY_NAME_SHOW_DVIC_LOGIN", "KEY_NAME_OPEN_INTERSTITIAL", "KEY_NAME_REQUEST_SECONDARY_LOGIN", "KEY_NAME_SECONDARY_LOGIN_RESULT", "COMMAND_OPEN_CHASE", "COMMAND_CLOSE_CLP", "COMMAND_SHOW_DVIC_CONTENT", "COMMAND_SHOW_DVIC_LOGIN", "COMMAND_OPEN_INTERSTITIAL", "COMMAND_REQUEST_SECONDARY_LOGIN", "COMMAND_NAME_CONTINUE_BUTTON_CLICKED", "COMMAND_NAME_CANCEL_BUTTON_CLICKED", "KEY_NAME_WEB_MODAL_OPENED", "KEY_NAME_WEB_MODAL_CLOSED", "COMMAND_NAME_WEB_MODAL_OPENED", "COMMAND_NAME_WEB_MODAL_CLOSED", "KEY_NAME_SHOULD_SHOW_DISMISS_MODAL", "COMMAND_NAME_SHOULD_SHOW_DISMISS_MODAL", "KEY_NAME_SHOW_DISMISS_MODAL", "", "TIMEOUT_SEC", "I", "READY_MESSAGE_TIMEOUT_SEC", "REQUIRE_PRINT_CONTEXT_NAME", "BUNDLE_HOST_NAME", "BUNDLE_ID", "BUNDLE_MANIFEST_NAME", "BUNDLE_SCHEME", "BUNDLE_PROXY_RESIZE", "BUNDLE_PROXY_UC_API", "BUNDLE_PROXY_UC", "BUNDLE_PROXY_COM_SHARED", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtilities {

    @NotNull
    public static final String BUNDLE_HOST_NAME = "embedded.disney.go.com";

    @NotNull
    private static final String BUNDLE_ID = "unified-checkout";

    @NotNull
    private static final String BUNDLE_MANIFEST_NAME = "bundle-manifest.json";

    @NotNull
    private static final String BUNDLE_PROXY_COM_SHARED = "/com-shared/";

    @NotNull
    private static final String BUNDLE_PROXY_RESIZE = "/resize/";

    @NotNull
    private static final String BUNDLE_PROXY_UC = "/uc/";

    @NotNull
    private static final String BUNDLE_PROXY_UC_API = "/uc/api/";

    @NotNull
    public static final String BUNDLE_SCHEME = "https";

    @NotNull
    public static final String COMMAND_CLOSE_CLP = "DVICNavigationPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_CONFIRMATION_LOADED = "UCNavigationPlugin.ucConfirmationLoaded";

    @NotNull
    public static final String COMMAND_NAME_BACK_BUTTON = "UCNavigationPlugin.backButton";

    @NotNull
    public static final String COMMAND_NAME_CANCEL_BUTTON_CLICKED = "cancelButtonClicked";

    @NotNull
    public static final String COMMAND_NAME_CONTINUE_BUTTON_CLICKED = "continueButtonClicked";

    @NotNull
    public static final String COMMAND_NAME_DISMISS_BUTTON = "UCNavigationPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_NAME_SHOULD_SHOW_DISMISS_MODAL = "UCNavigationPlugin.shouldShowDismissModal";

    @NotNull
    public static final String COMMAND_NAME_WEB_MODAL_CLOSED = "nativeBridgeNotification.webModalClosed";

    @NotNull
    public static final String COMMAND_NAME_WEB_MODAL_OPENED = "nativeBridgeNotification.webModalOpened";

    @NotNull
    public static final String COMMAND_OPEN_CHASE = "DVICNavigationPlugin.openChase";

    @NotNull
    public static final String COMMAND_OPEN_INTERSTITIAL = "DVICNavigationPlugin.openInterstitial";

    @NotNull
    public static final String COMMAND_PAYMENT_SHEET_FINISH = "UCNavigationPlugin.paymentSheetFinish";

    @NotNull
    public static final String COMMAND_READY_FOR_REQUEST_ITEMS = "UCNavigationPlugin.readyForRequestItems";

    @NotNull
    public static final String COMMAND_REQUEST_SECONDARY_LOGIN = "DVICNavigationPlugin.requestSecondaryLogin";

    @NotNull
    public static final String COMMAND_SHOW_DVIC_CONTENT = "DVICNavigationPlugin.showDvicContent";

    @NotNull
    public static final String COMMAND_SHOW_DVIC_LOGIN = "DVICNavigationPlugin.showLoginModal";

    @NotNull
    public static final String DVIC_NAVIGATION_PLUGIN = "DVICNavigationPlugin";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_CALL_BACK_UC = "callbackUC";

    @NotNull
    public static final String KEY_NAME_BACK_BUTTON = "backButton";

    @NotNull
    public static final String KEY_NAME_CONFIRMATION_LOADED = "ucConfirmationLoaded";

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";

    @NotNull
    public static final String KEY_NAME_OPEN_CHASE = "openChase";

    @NotNull
    public static final String KEY_NAME_OPEN_INTERSTITIAL = "openInterstitial";

    @NotNull
    public static final String KEY_NAME_PAYMENT_SHEET_FINISH = "paymentSheetFinish";

    @NotNull
    public static final String KEY_NAME_READY_FOR_REQUEST_ITEMS = "readyForRequestItems";

    @NotNull
    public static final String KEY_NAME_REQUEST_SECONDARY_LOGIN = "requestSecondaryLogin";

    @NotNull
    public static final String KEY_NAME_SECONDARY_LOGIN_RESULT = "secondaryLoginResult";

    @NotNull
    public static final String KEY_NAME_SHOULD_SHOW_DISMISS_MODAL = "shouldShowDismissModal";

    @NotNull
    public static final String KEY_NAME_SHOW_DISMISS_MODAL = "showDismissModal";

    @NotNull
    public static final String KEY_NAME_SHOW_DVIC_CONTENT = "showDvicContent";

    @NotNull
    public static final String KEY_NAME_SHOW_DVIC_LOGIN = "showLoginModal";

    @NotNull
    public static final String KEY_NAME_WEB_MODAL_CLOSED = "webModalClosed";

    @NotNull
    public static final String KEY_NAME_WEB_MODAL_OPENED = "webModalOpened";

    @NotNull
    public static final String NATIVE_BRIDGE_NOTIFICATION_PLUGIN = "nativeBridgeNotification";

    @NotNull
    public static final String PARAM_KEY_CALL_BACK_TYPE = "callbackType";

    @NotNull
    public static final String PARAM_KEY_ITEMS = "items";

    @NotNull
    public static final String PARAM_VALUE_CHECKOUT_REQUEST_ITEMS = "checkoutRequestItems";

    @NotNull
    public static final String PARAM_VALUE_SHOW_DISMISS_MODAL = "showDismissModal";
    public static final int READY_MESSAGE_TIMEOUT_SEC = 35;

    @NotNull
    public static final String REQUIRE_PRINT_CONTEXT_NAME = "requirePrintContext";

    @NotNull
    public static final String SSO_PLUGIN = "SSOPlugin";
    public static final int TIMEOUT_SEC = 30;

    @NotNull
    public static final String UCNAVIGATION_PLUGIN = "UCNavigationPlugin";

    @NotNull
    public static final String UCURL_MANAGER_PLUGIN = "UCUrlManagerPlugin";

    @NotNull
    public static final String UCWEBVIEW_LIFECYCLE_PLUGIN = "UCWebViewLifecyclePlugin";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    @JvmStatic
    @NotNull
    public static final HybridWebConfig createHybridWebConfigBundle(@NotNull UniversalCheckoutEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setBundle(INSTANCE.createBundle(environment));
        hybridWebConfig.setId(BUNDLE_ID);
        return hybridWebConfig;
    }

    @JvmStatic
    @NotNull
    public static final List<PluginConfig> createPluginConfig(@NotNull UniversalCheckoutEnvironment environment, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @Nullable String targetEntryPoint, boolean isContentBundleSyncing) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return INSTANCE.createPluginConfig(environment, null, remoteConfiguration, appVersionUtils, targetEntryPoint, isContentBundleSyncing);
    }

    private final List<ProxyConfig> createProxyConfigs(String baseWebUrl) {
        String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(baseWebUrl, "/");
        ArrayList arrayListI = q1.i();
        ProxyConfig proxyConfig = new ProxyConfig();
        proxyConfig.setPrefix(BUNDLE_PROXY_UC_API);
        proxyConfig.setUrl(stringWithoutLastCharacter + BUNDLE_PROXY_UC_API);
        arrayListI.add(proxyConfig);
        ProxyConfig proxyConfig2 = new ProxyConfig();
        proxyConfig2.setPrefix(BUNDLE_PROXY_UC);
        proxyConfig2.setUrl(stringWithoutLastCharacter + BUNDLE_PROXY_UC);
        arrayListI.add(proxyConfig2);
        ProxyConfig proxyConfig3 = new ProxyConfig();
        proxyConfig3.setPrefix(BUNDLE_PROXY_COM_SHARED);
        proxyConfig3.setUrl(stringWithoutLastCharacter + BUNDLE_PROXY_COM_SHARED);
        arrayListI.add(proxyConfig3);
        Intrinsics.checkNotNull(arrayListI);
        return arrayListI;
    }

    private final HybridWebContentSyncConfig createWebContentSyncConfig(String unifiedCheckoutRemoteManifestUrl) {
        HybridWebContentSyncConfig hybridWebContentSyncConfig = new HybridWebContentSyncConfig();
        hybridWebContentSyncConfig.setRemoteContentUrl(unifiedCheckoutRemoteManifestUrl);
        hybridWebContentSyncConfig.setLocalManifestName(BUNDLE_MANIFEST_NAME);
        return hybridWebContentSyncConfig;
    }

    private final WebServerConfig createWebServerConfig(String baseWebUrl) {
        WebServerConfig webServerConfig = new WebServerConfig();
        webServerConfig.setEnableDeepLinking(Boolean.TRUE);
        webServerConfig.setScheme(BUNDLE_SCHEME);
        webServerConfig.setHostName(BUNDLE_HOST_NAME);
        webServerConfig.setProxyConfigs(createProxyConfigs(baseWebUrl));
        webServerConfig.setPreloadUrl(baseWebUrl + "/uc/api/v1/healthcheck/");
        return webServerConfig;
    }

    private final boolean findPluginConfig(String pluginId, List<PluginConfig> plugins) {
        Iterator<PluginConfig> it = plugins.iterator();
        while (it.hasNext()) {
            PluginConfig next = it.next();
            if (Intrinsics.areEqual(next != null ? next.getId() : null, pluginId)) {
                return true;
            }
        }
        return false;
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final Bundle createBundle(@NotNull UniversalCheckoutEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Bundle bundle = new Bundle();
        bundle.setWebServerConfig(createWebServerConfig(environment.getWebBaseUrl()));
        bundle.setWebContentSyncConfig(createWebContentSyncConfig(environment.getUnifiedCheckoutRemoteManifestUrl()));
        return bundle;
    }

    @NotNull
    public final List<EntryPointsConfig> createEntryPointsConfig(@Nullable String targetEntryPoint, @NotNull UniversalCheckoutEnvironment environment, boolean isUserLoggedIn, @Nullable String url, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils, boolean isContentBundleSyncing) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        if (Intrinsics.areEqual("checkout-landing-page", targetEntryPoint)) {
            if (appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false)) {
                createHybridWebConfigBundle(environment);
                if (isContentBundleSyncing) {
                    entryPointsConfig.setStartUrl(environment.getCheckoutLandingPageUrl());
                } else {
                    entryPointsConfig.setStartUrl("https://embedded.disney.go.com/");
                }
            } else {
                entryPointsConfig.setStartUrl(environment.getCheckoutLandingPageUrl());
            }
            entryPointsConfig.setReloadStartUrlOnTokenUpdate(false);
            entryPointsConfig.setWebViewFinishTimeoutInSec(30);
            entryPointsConfig.setReadyMessageTimeoutInSec(35);
        } else if (Intrinsics.areEqual(UniversalCheckoutConstants.DVIC_LANDING_PAGE_ENTRYPOINT, targetEntryPoint) || Intrinsics.areEqual(UniversalCheckoutConstants.CHASE_LANDING_PAGE_ENTRYPOINT, targetEntryPoint)) {
            entryPointsConfig.setStartUrl(url);
        }
        entryPointsConfig.setId(targetEntryPoint);
        arrayList.add(entryPointsConfig);
        return arrayList;
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @NotNull UniversalCheckoutEnvironment environment, boolean isUserLoggedIn, @Nullable List<PluginConfig> plugins, @Nullable String url, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils, boolean isContentBundleSyncing) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, environment, isUserLoggedIn, url, remoteConfiguration, appVersionUtils, isContentBundleSyncing));
        if (plugins == null) {
            plugins = createPluginConfig(environment, remoteConfiguration, appVersionUtils, targetEntryPoint, isContentBundleSyncing);
        }
        hybridWebConfig.setPlugins(plugins);
        if (Intrinsics.areEqual("checkout-landing-page", targetEntryPoint) && appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false) && !isContentBundleSyncing) {
            hybridWebConfig.setBundle(createBundle(environment));
            hybridWebConfig.setId(BUNDLE_ID);
        }
        return hybridWebConfig;
    }

    @Nullable
    public final EntryPointsConfig findEntryPointsConfig(@NotNull String entryPointId, @NotNull List<EntryPointsConfig> entryPointsConfigs) {
        Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
        Intrinsics.checkNotNullParameter(entryPointsConfigs, "entryPointsConfigs");
        for (EntryPointsConfig entryPointsConfig : entryPointsConfigs) {
            if (Intrinsics.areEqual(entryPointId, entryPointsConfig.getId())) {
                return entryPointsConfig;
            }
        }
        return null;
    }

    @Nullable
    public final String findStartUrl(@NotNull String entryPointId, @NotNull List<EntryPointsConfig> entryPointsConfigs) {
        Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
        Intrinsics.checkNotNullParameter(entryPointsConfigs, "entryPointsConfigs");
        for (EntryPointsConfig entryPointsConfig : entryPointsConfigs) {
            if (Intrinsics.areEqual(entryPointId, entryPointsConfig.getId())) {
                return entryPointsConfig.getStartUrl();
            }
        }
        return "";
    }

    public final boolean isCookieInjected(@NotNull List<HttpCookie> cookieList, @Nullable String cookieName) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Iterator<HttpCookie> it = cookieList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getName(), cookieName)) {
                return true;
            }
        }
        return false;
    }

    public final void removeDuplicateJwtCookies(@NotNull List<HttpCookie> cookieList) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Iterator<HttpCookie> it = cookieList.iterator();
        Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.collections.MutableIterator<java.net.HttpCookie>");
        Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it);
        while (itAsMutableIterator.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) itAsMutableIterator.next();
            if (Intrinsics.areEqual(httpCookie.getName(), CommerceHybridConstants.JWT_COOKIE_NAME) || Intrinsics.areEqual(httpCookie.getName(), CommerceHybridConstants.TIMEOUT_COOKIE_NAME)) {
                itAsMutableIterator.remove();
            }
        }
    }

    @NotNull
    public final List<PluginConfig> createPluginConfig(@NotNull UniversalCheckoutEnvironment environment, @Nullable List<PluginConfig> plugins, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @Nullable String targetEntryPoint, boolean isContentBundleSyncing) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        arrayListI.add(new PluginConfig("UCNavigationPlugin", (Map) null));
        arrayListI.add(new PluginConfig("UCUrlManagerPlugin", (Map) null));
        arrayListI.add(new PluginConfig("UCWebViewLifecyclePlugin", (Map) null));
        arrayListI.add(new PluginConfig("nativeBridgeNotification", (Map) null));
        arrayListI.add(new PluginConfig("DVICNavigationPlugin", (Map) null));
        arrayListI.add(new PluginConfig("HTTPHeaderPlugin", (Map) null));
        if (plugins == null || !findPluginConfig("SSOPlugin", plugins)) {
            HashMap map = new HashMap();
            if (Intrinsics.areEqual("checkout-landing-page", targetEntryPoint) && appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false)) {
                createHybridWebConfigBundle(environment);
                if (isContentBundleSyncing) {
                    map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
                } else {
                    map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, "(^http.?://embedded.disney.go.com/login/(.*))");
                }
            } else {
                map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
            }
            map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_RETURN_URL, CommerceHybridConstants.RETURN_URL);
            arrayListI.add(new PluginConfig("SSOPlugin", map));
        }
        if (plugins == null || !findPluginConfig("AnalyticsPlugin", plugins)) {
            arrayListI.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        }
        HashMap map2 = new HashMap();
        map2.put(REQUIRE_PRINT_CONTEXT_NAME, Boolean.TRUE);
        arrayListI.add(new PluginConfig("PrintPlugin", map2));
        return arrayListI;
    }

    @JvmStatic
    @NotNull
    public static final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @NotNull UniversalCheckoutEnvironment environment, boolean isUserLoggedIn, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils, boolean isContentBundleSyncing) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return INSTANCE.createHybridWebConfig(targetEntryPoint, environment, isUserLoggedIn, null, "", remoteConfiguration, appVersionUtils, isContentBundleSyncing);
    }
}
