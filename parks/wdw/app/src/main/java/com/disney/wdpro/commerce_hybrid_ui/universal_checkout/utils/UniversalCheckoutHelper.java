package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.fragment.app.r;
import com.braintreepayments.popupbridge.PopupBridge;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.CustomHeaderInjectionHelper;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.RememberMeCookie;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.UCAppConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.deeplink.h0;
import com.disney.wdpro.commons.deeplink.l0;
import com.disney.wdpro.commons.deeplink.n0;
import com.disney.wdpro.commons.deeplink.x;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.header.HTTPHeaderPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ÷\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\bø\u0001ù\u0001ú\u0001÷\u0001B}\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0)2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J?\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104032\b\u0010.\u001a\u0004\u0018\u00010$2\b\u0010/\u001a\u0004\u0018\u00010$2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u00020$H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0002082\u0006\u00107\u001a\u00020$H\u0002¢\u0006\u0004\b=\u0010:J\u0019\u0010>\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b>\u0010:J\u0019\u0010?\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b?\u0010:J\u0019\u0010@\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b@\u0010:J\u0017\u0010A\u001a\u0002082\u0006\u00107\u001a\u00020$H\u0002¢\u0006\u0004\bA\u0010:J\u000f\u0010B\u001a\u000208H\u0002¢\u0006\u0004\bB\u0010<J\u000f\u0010C\u001a\u000208H\u0002¢\u0006\u0004\bC\u0010<J\u0017\u0010E\u001a\u0002082\u0006\u0010D\u001a\u00020$H\u0002¢\u0006\u0004\bE\u0010:J\u000f\u0010F\u001a\u000208H\u0002¢\u0006\u0004\bF\u0010<J\u000f\u0010G\u001a\u000208H\u0002¢\u0006\u0004\bG\u0010<J\u000f\u0010H\u001a\u000208H\u0002¢\u0006\u0004\bH\u0010<J\u0019\u0010I\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\bI\u0010:J\u001f\u0010K\u001a\u0002082\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010403H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u0002082\b\u0010M\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\bN\u0010:J\u0017\u0010P\u001a\u0002082\u0006\u0010O\u001a\u00020$H\u0002¢\u0006\u0004\bP\u0010:J\u0017\u0010S\u001a\u0002082\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010$¢\u0006\u0004\bU\u0010:J!\u0010U\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010$2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\bU\u0010VJ+\u0010U\u001a\u0002082\b\u0010W\u001a\u0004\u0018\u00010$2\b\u00107\u001a\u0004\u0018\u00010$2\b\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0004\bU\u0010XJ?\u0010U\u001a\u0002082\b\u0010W\u001a\u0004\u0018\u00010$2\b\u00107\u001a\u0004\u0018\u00010$2\b\u0010.\u001a\u0004\u0018\u00010$2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0004\bU\u0010YJ!\u0010Z\u001a\u0002082\b\u0010M\u001a\u0004\u0018\u00010$2\b\u0010.\u001a\u0004\u0018\u00010$¢\u0006\u0004\bZ\u0010[J+\u0010Z\u001a\u0002082\b\u0010M\u001a\u0004\u0018\u00010$2\b\u0010.\u001a\u0004\u0018\u00010$2\b\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0004\bZ\u0010XJ?\u0010Z\u001a\u0002082\b\u0010M\u001a\u0004\u0018\u00010$2\b\u00107\u001a\u0004\u0018\u00010$2\b\u0010.\u001a\u0004\u0018\u00010$2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0004\bZ\u0010YJ\r\u0010\\\u001a\u000208¢\u0006\u0004\b\\\u0010<J\u0017\u0010]\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$¢\u0006\u0004\b]\u0010:J\r\u0010^\u001a\u000208¢\u0006\u0004\b^\u0010<J\u0017\u0010_\u001a\u0002082\b\u0010W\u001a\u0004\u0018\u00010$¢\u0006\u0004\b_\u0010:J)\u0010c\u001a\u0002082\u001a\u0010b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010a\u0018\u00010`\u0018\u000103¢\u0006\u0004\bc\u0010LJ\u001f\u0010f\u001a\u0002082\u0010\u0010e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010d\u0018\u000103¢\u0006\u0004\bf\u0010LJ3\u0010k\u001a\u0002082\b\u0010h\u001a\u0004\u0018\u00010g2\b\u0010j\u001a\u0004\u0018\u00010i2\b\u0010M\u001a\u0004\u0018\u00010$2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u0002082\b\u0010n\u001a\u0004\u0018\u00010m¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u0002082\b\u0010r\u001a\u0004\u0018\u00010q¢\u0006\u0004\bs\u0010tJ\u0017\u0010w\u001a\u0002082\b\u0010v\u001a\u0004\u0018\u00010u¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u000208¢\u0006\u0004\by\u0010<J\r\u0010z\u001a\u000208¢\u0006\u0004\bz\u0010<J\u000f\u0010{\u001a\u000208H\u0016¢\u0006\u0004\b{\u0010<J\u000f\u0010|\u001a\u000208H\u0016¢\u0006\u0004\b|\u0010<J\u000f\u0010}\u001a\u000208H\u0016¢\u0006\u0004\b}\u0010<J\u001a\u0010\u007f\u001a\u0002082\b\u00102\u001a\u0004\u0018\u00010~H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u000208¢\u0006\u0005\b\u0081\u0001\u0010<J\u0011\u0010\u0082\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u0082\u0001\u0010<J(\u0010\u0085\u0001\u001a\u0002082\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\b\u00107\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u0087\u0001\u0010<J\u0011\u0010\u0088\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u0088\u0001\u0010<J\u0011\u0010\u0089\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u0089\u0001\u0010<J\u0011\u0010\u008a\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u008a\u0001\u0010<J\u0011\u0010\u008b\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u008b\u0001\u0010<J\u0011\u0010\u008c\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u008c\u0001\u0010<J\u0011\u0010\u008d\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u008d\u0001\u0010<J\u0010\u0010\u008e\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001e\u0010\u0092\u0001\u001a\u0002082\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001c\u0010\u0096\u0001\u001a\u0002082\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u000f\u0010\u0098\u0001\u001a\u000208¢\u0006\u0005\b\u0098\u0001\u0010<JC\u0010\u009e\u0001\u001a\u0002082\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010$2\u001a\u0010\u009d\u0001\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0007\u0012\u0005\u0018\u00010\u009c\u0001\u0018\u00010)H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001JC\u0010 \u0001\u001a\u0002082\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010$2\u001a\u0010\u009d\u0001\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0007\u0012\u0005\u0018\u00010\u009c\u0001\u0018\u00010)H\u0016¢\u0006\u0006\b \u0001\u0010\u009f\u0001J&\u0010¥\u0001\u001a\u0002082\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J&\u0010§\u0001\u001a\u0002082\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¦\u0001J%\u0010©\u0001\u001a\u0002082\b\u0010¢\u0001\u001a\u00030¡\u00012\u0007\u0010¨\u0001\u001a\u00020$H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001b\u0010«\u0001\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b«\u0001\u0010:J\u0011\u0010¬\u0001\u001a\u000208H\u0016¢\u0006\u0005\b¬\u0001\u0010<J\u001b\u0010\u00ad\u0001\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b\u00ad\u0001\u0010:J&\u0010°\u0001\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$2\b\u0010¯\u0001\u001a\u00030®\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J%\u0010³\u0001\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$2\u0007\u0010²\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0011\u0010µ\u0001\u001a\u000208H\u0016¢\u0006\u0005\bµ\u0001\u0010<J\u0011\u0010¶\u0001\u001a\u000208H\u0016¢\u0006\u0005\b¶\u0001\u0010<J$\u0010¹\u0001\u001a\u0002082\b\u0010¸\u0001\u001a\u00030·\u00012\u0006\u00107\u001a\u00020$H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001b\u0010»\u0001\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b»\u0001\u0010:J\u001b\u0010½\u0001\u001a\u0002082\u0007\u0010¼\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0010\u0010¼\u0001\u001a\u00020\u0014¢\u0006\u0006\b¼\u0001\u0010\u008f\u0001J$\u0010À\u0001\u001a\u0002082\t\u0010¿\u0001\u001a\u0004\u0018\u00010$2\b\u0010M\u001a\u0004\u0018\u00010$¢\u0006\u0005\bÀ\u0001\u0010[J\u000f\u0010Á\u0001\u001a\u000208¢\u0006\u0005\bÁ\u0001\u0010<J\u001a\u0010Ã\u0001\u001a\u0002082\t\u0010Â\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0005\bÃ\u0001\u0010:J\u000f\u0010Ä\u0001\u001a\u000208¢\u0006\u0005\bÄ\u0001\u0010<J\u000f\u0010Å\u0001\u001a\u000208¢\u0006\u0005\bÅ\u0001\u0010<J\u0019\u0010Ç\u0001\u001a\u0002082\u0007\u0010Æ\u0001\u001a\u00020\u0014¢\u0006\u0006\bÇ\u0001\u0010¾\u0001R\u0017\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010È\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010É\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Ê\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010Ë\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010Ì\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010Í\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010Î\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010Ï\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010Ð\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010Ñ\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010Ò\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010Ó\u0001R\u0019\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010Ô\u0001R\u0019\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bv\u0010Õ\u0001R\u0019\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\br\u0010Ö\u0001R)\u0010h\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bh\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R)\u0010j\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bj\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R+\u0010b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010a\u0018\u00010`\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bb\u0010á\u0001R!\u0010e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010d\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010á\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010â\u0001R\u0019\u0010ã\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Í\u0001R,\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010\u0093\u0001R\u0019\u0010¼\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010Í\u0001R\u0018\u0010é\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R)\u0010ë\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bë\u0001\u0010Í\u0001\u001a\u0006\bë\u0001\u0010\u008f\u0001\"\u0006\bì\u0001\u0010¾\u0001R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u001b\u0010ï\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010î\u0001R\u0019\u0010M\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010î\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010Í\u0001R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001a\u0010ô\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0014\u0010ö\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\bö\u0001\u0010\u008f\u0001¨\u0006û\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$UCNavigationPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$UCUrlManagerPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$UCWebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$NativeBridgeNotificationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$DVICNavigationPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "", "isUCEnabled", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "configuration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "", "customHelpPhoneNumber", "<init>", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;ZLcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;Ljava/lang/String;)V", "addCustomHeaders", "", "getHeaders", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Z)Ljava/util/Map;", "customPaymentSheetOverride", "()Ljava/lang/String;", "ucConfigurationCookie", "currentHybridCookies", "Ljava/util/Calendar;", "systemTime", "rememberMeCookie", "", "Ljava/net/HttpCookie;", "setCookies", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/String;)Ljava/util/List;", "url", "", "navigateToPhoneDialer", "(Ljava/lang/String;)V", "navigateToDownScreen", "()V", "navigateToBrowser", "navigateToMyPlans", "navigateToTicketsAndPasses", "navigateToPhotoPassList", "navigateToDeepLink", "navigateToApSales", "navigateToLinking", "completionDeepLink", "navigateToCompletionDeepLink", "navigateToMyHotelReservation", "navigateToCmeParkReservations", "dismissChaseAndDVICpages", "navigateToDVICScreen", "cookies", "setCookiesForSSO", "(Ljava/util/List;)V", "entryPointId", "notifySuccessToSSOTokenUpdateListeners", "ssoErrorType", "notifyErrorToSSOTokenUpdateListeners", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "initWebHybrid", "(Ljava/lang/String;Ljava/util/Calendar;)V", "entryPoint", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/String;)V", "createConfigAndCoordinator", "(Ljava/lang/String;Ljava/lang/String;)V", "reloadPage", "loadPageByUrl", "loadCheckoutPageByEntryPointId", "loadPageByEntryPointId", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "addPluginClasses", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "plugins", "addPluginConfigs", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "config", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/lang/String;Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;", "universalCheckoutHelperListener", "setUniversalCheckoutHelperListener", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$DVICNativeInterstitialListener;", "dvicNativeInterstitialListener", "setDVICNativeInterstitialListener", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$DVICNativeInterstitialListener;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutNotificationListener;", "universalCheckoutNotificationListener", "setUniversalCheckoutNotificationListener", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutNotificationListener;)V", "fetchJwtToken", "updateScreenFlag", "navigateBack", "navigateToNewLogin", "navigateToLoginNoRefresh", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/RememberMeCookie;", "sendSecondaryLoginResult", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/RememberMeCookie;)V", "navigateToLogin", "hideLoader", "", "alertCopy", "showDialog", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "sendContinueButtonEvent", "sendCancelButtonEvent", "dismiss", HybridUtilities.KEY_NAME_PAYMENT_SHEET_FINISH, "onConfirmationLoaded", "setShouldShowDismissModal", "onReadyForRequestItems", HybridUtilities.KEY_NAME_SHOULD_SHOW_DISMISS_MODAL, "()Z", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "onReadyForSSO", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "onInterceptUrl", "onInterceptUrlStart", "onStartLoadingScreen", "", "progressValue", "onLoadingInProgressScreen", "(Ljava/lang/String;I)V", "onFinishedCalled", "onFinishLoadingScreen", "(Ljava/lang/String;Z)V", "onTimeoutCalled", "onDisabledWebView", "Landroid/webkit/WebView;", "webView", "injectCustomHeadersIntoWebView", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "navigateToChaseScreen", "isModalOpened", "setModalOpened", "(Z)V", "jwt", "setCookiesIfJWTNotNullAndNotifySuccess", "sendMessageToShowDismissModal", HybridUtilities.PARAM_KEY_ITEMS, "sendRequestItems", "initPopUpBridgeForPayPal", "showConnectivityErrorBanner", "exitUC", "showErrorBanner", "Landroidx/fragment/app/r;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Z", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutNotificationListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$DVICNativeInterstitialListener;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "setConfig", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "Ljava/util/List;", "Landroid/webkit/WebView;", "shouldGoBack", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "getRequestTokenReadyForSSOListener", "()Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "setRequestTokenReadyForSSOListener", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "isConfirmationLoaded", "setConfirmationLoaded", "conversationUuid", "Ljava/lang/String;", "correlationUuid", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin;", "ucNavigationPlugin", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/error/UniversalCheckoutErrorBannerHelper;", "universalCheckoutErrorBannerHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/error/UniversalCheckoutErrorBannerHelper;", "isUserLoggedIn", "Companion", "UniversalCheckoutHelperListener", "UniversalCheckoutNotificationListener", "DVICNativeInterstitialListener", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nUniversalCheckoutHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UniversalCheckoutHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1282:1\n29#2:1283\n29#2:1284\n29#2:1285\n29#2:1286\n*S KotlinDebug\n*F\n+ 1 UniversalCheckoutHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper\n*L\n876#1:1283\n949#1:1284\n972#1:1285\n1016#1:1286\n*E\n"})
public final class UniversalCheckoutHelper implements UCNavigationPlugin.UCNavigationPluginListener, SSOPlugin.RequestTokenForSSOListener, UCUrlManagerPlugin.UCUrlManagerPluginListener, UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener, WebAnalyticsPluginListener, SSOPlugin.SSOTokenUpdateListener, NativeBridgeNotificationPlugin.NativeBridgeNotificationPluginListener, DVICNavigationPlugin.DVICNavigationPluginListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    private static final String CONVERSATION_ID_COOKIE = "clientConvId";

    @NotNull
    private static final String CONVERSATION_UUID_COOKIE = "Conversation_UUID";

    @NotNull
    private static final String HYBRID_EMBEDDED_HEADER = "X-Disney-Hybrid-Embedded";

    @NotNull
    public static final String MAGIC_ACCESS_DISPLAY_DATE_PARAMETER = "displayDate";

    @NotNull
    public static final String MY_GENIE_DAY_TAB = "day";

    @NotNull
    public static final String MY_PLANS_URL_START_DATE_PARAMETER = "startDate";

    @NotNull
    private static final String OVERRIDE_UC_PAYMENT_SHEET = "x-disney-internal-uc-override-paymentsheet";

    @NotNull
    private static final String PAYMENT_SHEET_HEADER = "X-Disney-PaySheet-InsecureLoading";

    @NotNull
    private static final String REMEMBER_ME_COOKIE = "rememberme";

    @NotNull
    private static final String SET_SYSTEM_TIME_COOKIE = "setSystemTime";

    @NotNull
    private static final String TAG;

    @NotNull
    private static final String UC_CONFIGURATION_COOKIE = "ucConfiguration";

    @NotNull
    private static final String X_CONVERSATION_ID = "X-Conversation-Id";

    @NotNull
    private static final String X_CORRELATION_ID = "X-Correlation-Id";

    @NotNull
    private static final String X_DISNEY_INTERNAL_CLIENT_CONV_ID = "X-Disney-Internal-Client-Conv-Id";

    @NotNull
    private r activity;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CommerceHybridSecretConfig commerceHybridSecretConfig;

    @Nullable
    private HybridWebConfig config;

    @NotNull
    private final UniversalCheckoutConfiguration configuration;

    @Nullable
    private String conversationUuid;

    @Nullable
    private HybridCoordinator coordinator;

    @Nullable
    private String correlationUuid;

    @NotNull
    private final SimpleDateFormat dateFormat;

    @Nullable
    private DVICNativeInterstitialListener dvicNativeInterstitialListener;

    @Nullable
    private String entryPointId;

    @NotNull
    private final UniversalCheckoutEnvironment environment;
    private boolean isConfirmationLoaded;
    private boolean isModalOpened;
    private final boolean isUCEnabled;

    @NotNull
    private final com.disney.wdpro.aligator.c navigator;

    @Nullable
    private List<Class<? extends Plugin>> pluginClasses;

    @Nullable
    private List<PluginConfig> plugins;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private boolean shouldGoBack;
    private boolean shouldShowDismissModal;

    @Nullable
    private UCNavigationPlugin ucNavigationPlugin;

    @NotNull
    private final UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private final UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper;

    @Nullable
    private UniversalCheckoutHelperListener universalCheckoutHelperListener;

    @Nullable
    private UniversalCheckoutNotificationListener universalCheckoutNotificationListener;

    @Nullable
    private WebView webView;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$DVICNativeInterstitialListener;", "", "onShowDialog", "", "alertMessage", "", "url", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DVICNativeInterstitialListener {
        void onShowDialog(@Nullable CharSequence alertMessage, @Nullable String url);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J*\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;", "", "initWebHybrid", "", "updateWebViewUI", "url", "", "showLoader", "", "progressValue", "", "onFinishedCalled", "finish", "onBackPressed", "onReadyForRequestItems", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UniversalCheckoutHelperListener {
        void finish();

        void initWebHybrid();

        void onBackPressed();

        void onReadyForRequestItems();

        void updateWebViewUI(@Nullable String url, boolean showLoader, int progressValue, boolean onFinishedCalled);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutNotificationListener;", "", "isModalOpen", "", "isOpen", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UniversalCheckoutNotificationListener {
        void isModalOpen(boolean isOpen);
    }

    static {
        String simpleName = UniversalCheckoutHelper.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniversalCheckoutHelper(@NotNull r rVar, @NotNull UniversalCheckoutEnvironment universalCheckoutEnvironment, @NotNull com.disney.wdpro.aligator.c cVar, @NotNull k kVar, @NotNull AuthenticationManager authenticationManager, boolean z, @NotNull ProfileManager profileManager, @NotNull UniversalCheckoutDataManager universalCheckoutDataManager, @NotNull UniversalCheckoutConfiguration universalCheckoutConfiguration, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull CommerceHybridSecretConfig commerceHybridSecretConfig, @NotNull GlobalResourceManager globalResourceManager) {
        this(rVar, universalCheckoutEnvironment, cVar, kVar, authenticationManager, z, profileManager, universalCheckoutDataManager, universalCheckoutConfiguration, remoteConfiguration, aVar, commerceHybridSecretConfig, globalResourceManager, null, 8192, null);
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(universalCheckoutEnvironment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "universalCheckoutDataManager");
        Intrinsics.checkNotNullParameter(universalCheckoutConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "commerceHybridSecretConfig");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
    }

    private final String customPaymentSheetOverride() {
        String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(this.environment.getWebBaseUrl(), "/");
        String str = stringWithoutLastCharacter + "/ps/wdpr-payment-sheet.js?proxy=" + stringWithoutLastCharacter + "/ps";
        String paymentsEnv = this.environment.getPaymentsEnv();
        Intrinsics.checkNotNull(paymentsEnv);
        String lowerCase = paymentsEnv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new UCAppConfig(str, lowerCase, UniversalCheckoutConstants.DOMAIN_OVERRIDE_URL).toString();
    }

    private final void dismissChaseAndDVICpages() {
        this.activity.setResult(ChaseActivity.DISMISS_DVIC_RESULT_CODE);
        this.activity.finish();
    }

    private final Map<String, String> getHeaders(RemoteConfiguration remoteConfiguration, boolean addCustomHeaders) {
        if (y.b(this.configuration.getConversationId())) {
            return new LinkedHashMap();
        }
        Map<String, String> headers = addCustomHeaders ? CustomHeaderInjectionHelper.INSTANCE.getHeaders(this.commerceHybridSecretConfig) : new LinkedHashMap<>();
        String conversationId = this.configuration.getConversationId();
        Intrinsics.checkNotNull(conversationId);
        headers.put(X_DISNEY_INTERNAL_CLIENT_CONV_ID, conversationId);
        if (Intrinsics.areEqual("checkout-landing-page", this.entryPointId) && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false) && !this.universalCheckoutDataManager.isContentBundleSyncing()) {
            String str = this.conversationUuid;
            Intrinsics.checkNotNull(str);
            headers.put("X-Conversation-Id", str);
            String str2 = this.correlationUuid;
            if (str2 != null) {
                headers.put(X_CORRELATION_ID, str2);
            }
            headers.put(HYBRID_EMBEDDED_HEADER, "true");
            headers.put(OVERRIDE_UC_PAYMENT_SHEET, customPaymentSheetOverride());
        }
        return headers;
    }

    static /* synthetic */ Map getHeaders$default(UniversalCheckoutHelper universalCheckoutHelper, RemoteConfiguration remoteConfiguration, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return universalCheckoutHelper.getHeaders(remoteConfiguration, z);
    }

    private final void navigateToApSales() {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s" + com.disney.wdpro.commons.deeplink.d.BUY.getLink(), Arrays.copyOf(new Object[]{Intrinsics.areEqual(CommerceHybridConstants.WDW_DESTINATION_CODE, this.configuration.getDestinationCode()) ? CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL : CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.navigator.o(new DeepLinkNavigationEntry.b(str).k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToBrowser(String url) {
        try {
            this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).m());
            if (this.isConfirmationLoaded) {
                if (StringsKt.startsWith$default(url, CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL, false, 2, (Object) null) || StringsKt.startsWith$default(url, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, false, 2, (Object) null)) {
                    dismiss();
                }
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToCmeParkReservations() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            bVar.j("park-reservation");
            this.navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToCompletionDeepLink(String completionDeepLink) {
        try {
            this.navigator.o(new DeepLinkNavigationEntry.b(completionDeepLink).l().k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToDVICScreen(String url) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        ((UCUrlManagerPlugin) plugin).isDVICScreenActive = true;
        this.navigator.w(DVICActivity.INSTANCE.createIntent(this.activity, url)).w(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    private final void navigateToDeepLink(String url) {
        this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).m());
    }

    private final void navigateToDownScreen() {
        this.navigator.w(UniversalCheckoutActivity.Companion.createIntent$default(UniversalCheckoutActivity.INSTANCE, this.activity, null, null, null, false, null, 0, 0, 224, null)).navigate();
    }

    private final void navigateToLinking() {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s" + com.disney.wdpro.commons.deeplink.d.LINKING.getLink(), Arrays.copyOf(new Object[]{Intrinsics.areEqual(CommerceHybridConstants.WDW_DESTINATION_CODE, this.configuration.getDestinationCode()) ? CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL : CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.navigator.o(new DeepLinkNavigationEntry.b(str).k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToMyHotelReservation() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bVar.j(l0.SUMMARY_LIST.getLink());
            bVar.o(bundle);
            this.navigator.o(bVar.k());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToMyPlans(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.FOUNDATION);
            bVar.j(x.MY_GENIE_DAY.getLink());
            bVar.i("tab", MY_GENIE_DAY_TAB);
            Uri uri = url != null ? Uri.parse(url) : null;
            String queryParameter = uri != null ? uri.getQueryParameter(MY_PLANS_URL_START_DATE_PARAMETER) : null;
            if (!y.b(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                bVar.i(MAGIC_ACCESS_DISPLAY_DATE_PARAMETER, queryParameter);
            }
            bVar.o(bundle);
            this.navigator.o(bVar.k());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToPhoneDialer(String url) {
        PackageManager packageManager = this.activity.getPackageManager();
        if (packageManager == null || !packageManager.hasSystemFeature("android.hardware.telephony")) {
            r rVar = this.activity;
            Toast.makeText((Context) rVar, (CharSequence) m.a(rVar.getString(R.string.common_not_supported)), 1).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse(StringsKt.replace$default(url, "\\\"", "", false, 4, (Object) null)));
        try {
            this.activity.startActivity(intent);
        } catch (Exception unused) {
            r rVar2 = this.activity;
            Toast.makeText((Context) rVar2, (CharSequence) m.a(rVar2.getString(R.string.common_not_supported)), 1).show();
        }
    }

    private final void navigateToPhotoPassList(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            bVar.j(h0.GALLERY.getLink());
            bVar.o(bundle);
            this.navigator.o(bVar.k());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToTicketsAndPasses(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            bVar.j(n0.MY_TICKETS.getLink());
            bVar.o(bundle);
            this.navigator.o(bVar.k());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void notifyErrorToSSOTokenUpdateListeners(final String ssoErrorType) {
        if (this.coordinator != null) {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.b
                @Override // java.lang.Runnable
                public final void run() {
                    UniversalCheckoutHelper.notifyErrorToSSOTokenUpdateListeners$lambda$0(this.a, ssoErrorType);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0(UniversalCheckoutHelper universalCheckoutHelper, String str) {
        HybridCoordinator hybridCoordinator = universalCheckoutHelper.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        SSOPlugin sSOPlugin = hybridCoordinator.getSSOPlugin();
        Intrinsics.checkNotNullExpressionValue(sSOPlugin, "getSSOPlugin(...)");
        universalCheckoutHelper.onTokenUpdateFailure(sSOPlugin, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0072  */
    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPointId) {
        HybridCoordinator hybridCoordinator;
        EntryPointsConfig entryPointsConfig;
        if (this.coordinator != null) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            Intrinsics.checkNotNull(entryPointId);
            HybridWebConfig hybridWebConfig = this.config;
            Intrinsics.checkNotNull(hybridWebConfig);
            List<EntryPointsConfig> entryPoints = hybridWebConfig.getEntryPoints();
            Intrinsics.checkNotNullExpressionValue(entryPoints, "getEntryPoints(...)");
            if (hybridUtilities.findEntryPointsConfig(entryPointId, entryPoints) != null) {
                HybridWebConfig hybridWebConfig2 = this.config;
                Intrinsics.checkNotNull(hybridWebConfig2);
                if (!com.disney.wdpro.commons.utils.d.a(hybridWebConfig2.getEntryPoints())) {
                    HybridWebConfig hybridWebConfig3 = this.config;
                    Intrinsics.checkNotNull(hybridWebConfig3);
                    if (!y.b(((EntryPointsConfig) hybridWebConfig3.getEntryPoints().get(0)).getStartUrl())) {
                        HybridWebConfig hybridWebConfig4 = this.config;
                        Intrinsics.checkNotNull(hybridWebConfig4);
                        String startUrl = ((EntryPointsConfig) hybridWebConfig4.getEntryPoints().get(0)).getStartUrl();
                        Intrinsics.checkNotNullExpressionValue(startUrl, "getStartUrl(...)");
                        if (StringsKt.contains$default(startUrl, UniversalCheckoutConstants.EMBEDDED_CHECKOUT_BOOKING_URL, false, 2, (Object) null)) {
                            if (Intrinsics.areEqual("checkout-landing-page", entryPointId)) {
                                hybridCoordinator = this.coordinator;
                                Intrinsics.checkNotNull(hybridCoordinator);
                                if (hybridCoordinator.getSSOPlugin() != null) {
                                    entryPointsConfig = new EntryPointsConfig();
                                    if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false)) {
                                        entryPointsConfig.setStartUrl("https://embedded.disney.go.com/");
                                    } else {
                                        entryPointsConfig.setStartUrl(this.environment.getCheckoutLandingPageUrl());
                                    }
                                    entryPointsConfig.setReloadStartUrlOnTokenUpdate(false);
                                    entryPointsConfig.setWebViewFinishTimeoutInSec(30);
                                    entryPointsConfig.setReadyMessageTimeoutInSec(35);
                                    entryPointsConfig.setId("checkout-landing-page");
                                    HybridWebConfig hybridWebConfig5 = this.config;
                                    Intrinsics.checkNotNull(hybridWebConfig5);
                                    hybridWebConfig5.setEntryPoints(CollectionsKt.mutableListOf(new EntryPointsConfig[]{entryPointsConfig}));
                                    HybridCoordinator hybridCoordinator2 = this.coordinator;
                                    Intrinsics.checkNotNull(hybridCoordinator2);
                                    hybridCoordinator2.getSSOPlugin().setEntryPointsConfig(entryPointsConfig);
                                }
                            }
                        }
                    }
                }
            } else if (Intrinsics.areEqual("checkout-landing-page", entryPointId)) {
                hybridCoordinator = this.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator);
                if (hybridCoordinator.getSSOPlugin() != null) {
                    entryPointsConfig = new EntryPointsConfig();
                    if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false)) {
                        entryPointsConfig.setStartUrl("https://embedded.disney.go.com/");
                    } else {
                        entryPointsConfig.setStartUrl(this.environment.getCheckoutLandingPageUrl());
                    }
                    entryPointsConfig.setReloadStartUrlOnTokenUpdate(false);
                    entryPointsConfig.setWebViewFinishTimeoutInSec(30);
                    entryPointsConfig.setReadyMessageTimeoutInSec(35);
                    entryPointsConfig.setId("checkout-landing-page");
                    HybridWebConfig hybridWebConfig6 = this.config;
                    Intrinsics.checkNotNull(hybridWebConfig6);
                    hybridWebConfig6.setEntryPoints(CollectionsKt.mutableListOf(new EntryPointsConfig[]{entryPointsConfig}));
                    HybridCoordinator hybridCoordinator3 = this.coordinator;
                    Intrinsics.checkNotNull(hybridCoordinator3);
                    hybridCoordinator3.getSSOPlugin().setEntryPointsConfig(entryPointsConfig);
                }
            }
            initPopUpBridgeForPayPal();
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f
                @Override // java.lang.Runnable
                public final void run() {
                    UniversalCheckoutHelper.notifySuccessToSSOTokenUpdateListeners$lambda$0(this.a, entryPointId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(UniversalCheckoutHelper universalCheckoutHelper, String str) {
        HybridCoordinator hybridCoordinator = universalCheckoutHelper.coordinator;
        if (hybridCoordinator != null) {
            hybridCoordinator.load(str, Collections.EMPTY_MAP);
        }
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    private final List<HttpCookie> setCookies(String ucConfigurationCookie, String currentHybridCookies, Calendar systemTime, String rememberMeCookie) {
        String strReplace$default;
        List<HttpCookie> arrayList = (List) GsonInstrumentation.fromJson(new Gson(), currentHybridCookies, new TypeToken<List<HttpCookie>>() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper$setCookies$cookies$1
        }.getType());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (ucConfigurationCookie != null) {
            arrayList.add(new HttpCookie(UC_CONFIGURATION_COOKIE, ucConfigurationCookie));
        }
        if (systemTime != null) {
            arrayList.add(new HttpCookie(SET_SYSTEM_TIME_COOKIE, new SimpleDateFormat(UniversalCheckoutConstants.TIME_MACHINE_FORMAT).format(systemTime.getTime())));
        }
        if (rememberMeCookie != null) {
            arrayList.add(new HttpCookie(REMEMBER_ME_COOKIE, rememberMeCookie));
        }
        if (!y.b(this.configuration.getConversationId())) {
            arrayList.add(new HttpCookie(CONVERSATION_ID_COOKIE, this.configuration.getConversationId()));
        }
        if (Intrinsics.areEqual("checkout-landing-page", this.entryPointId) && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false) && !y.b(this.conversationUuid) && !this.universalCheckoutDataManager.isContentBundleSyncing()) {
            String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(this.environment.getWebBaseUrl(), "/");
            String strReplace$default2 = (stringWithoutLastCharacter == null || (strReplace$default = StringsKt.replace$default(stringWithoutLastCharacter, CommerceHybridConstants.HTTPS, "", false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default, CommerceHybridConstants.HTTP, "", false, 4, (Object) null);
            HttpCookie httpCookie = new HttpCookie(CONVERSATION_UUID_COOKIE, this.conversationUuid);
            httpCookie.setDomain(strReplace$default2);
            arrayList.add(httpCookie);
        }
        return arrayList;
    }

    private final void setCookiesForSSO(List<HttpCookie> cookies) {
        SSOPlugin sSOPlugin;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            Intrinsics.checkNotNull(hybridCoordinator);
            if (hybridCoordinator.getCookiePlugin() != null) {
                HybridCoordinator hybridCoordinator2 = this.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator2);
                if (hybridCoordinator2.getSSOPlugin() != null) {
                    HybridCoordinator hybridCoordinator3 = this.coordinator;
                    Intrinsics.checkNotNull(hybridCoordinator3);
                    List<HttpCookie> cookies2 = hybridCoordinator3.getCookiePlugin().getCookies();
                    if (cookies2 == null) {
                        cookies2 = new ArrayList<>();
                    }
                    HybridUtilities.INSTANCE.removeDuplicateJwtCookies(cookies2);
                    cookies2.addAll(cookies);
                    HybridCoordinator hybridCoordinator4 = this.coordinator;
                    if (hybridCoordinator4 == null || (sSOPlugin = hybridCoordinator4.getSSOPlugin()) == null) {
                        return;
                    }
                    sSOPlugin.setCookies(cookies2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, UniversalCheckoutHelper universalCheckoutHelper, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, CommerceHybridConstants.TIMEOUT_INTERVAL);
            String str3 = universalCheckoutHelper.dateFormat.format(calendar.getTime());
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpCookie(CommerceHybridConstants.JWT_COOKIE_NAME, str));
            arrayList.add(new HttpCookie(CommerceHybridConstants.TIMEOUT_COOKIE_NAME, str3));
            universalCheckoutHelper.setCookiesForSSO(arrayList);
        }
        universalCheckoutHelper.notifySuccessToSSOTokenUpdateListeners(str2);
    }

    public final void addPluginClasses(@Nullable List<Class<? extends Plugin>> pluginClasses) {
        this.pluginClasses = pluginClasses;
        if (pluginClasses == null) {
            this.pluginClasses = new ArrayList();
        }
        List<Class<? extends Plugin>> list = this.pluginClasses;
        Intrinsics.checkNotNull(list);
        list.add(UCNavigationPlugin.class);
        List<Class<? extends Plugin>> list2 = this.pluginClasses;
        Intrinsics.checkNotNull(list2);
        list2.add(UCUrlManagerPlugin.class);
        List<Class<? extends Plugin>> list3 = this.pluginClasses;
        Intrinsics.checkNotNull(list3);
        list3.add(UCWebViewLifecyclePlugin.class);
        List<Class<? extends Plugin>> list4 = this.pluginClasses;
        Intrinsics.checkNotNull(list4);
        list4.add(NativeBridgeNotificationPlugin.class);
        List<Class<? extends Plugin>> list5 = this.pluginClasses;
        Intrinsics.checkNotNull(list5);
        list5.add(DVICNavigationPlugin.class);
        List<Class<? extends Plugin>> list6 = this.pluginClasses;
        Intrinsics.checkNotNull(list6);
        list6.add(HTTPHeaderPlugin.class);
        List<Class<? extends Plugin>> list7 = this.pluginClasses;
        Intrinsics.checkNotNull(list7);
        list7.add(PrintPlugin.class);
        List<Class<? extends Plugin>> list8 = this.pluginClasses;
        Intrinsics.checkNotNull(list8);
        if (!list8.contains(SSOPlugin.class)) {
            List<Class<? extends Plugin>> list9 = this.pluginClasses;
            Intrinsics.checkNotNull(list9);
            list9.add(SSOPlugin.class);
        }
        List<Class<? extends Plugin>> list10 = this.pluginClasses;
        Intrinsics.checkNotNull(list10);
        if (list10.contains(WebAnalyticsPlugin.class)) {
            return;
        }
        List<Class<? extends Plugin>> list11 = this.pluginClasses;
        Intrinsics.checkNotNull(list11);
        list11.add(WebAnalyticsPlugin.class);
    }

    public final void addPluginConfigs(@Nullable List<PluginConfig> plugins) {
        this.plugins = plugins;
        if (plugins == null) {
            this.plugins = new ArrayList();
        }
        List<PluginConfig> list = this.plugins;
        Intrinsics.checkNotNull(list);
        list.addAll(HybridUtilities.INSTANCE.createPluginConfig(this.environment, plugins, this.remoteConfiguration, this.appVersionUtils, this.entryPointId, this.universalCheckoutDataManager.isContentBundleSyncing()));
    }

    public final void createConfigAndCoordinator(@Nullable String entryPointId, @Nullable String ucConfigurationCookie) {
        createConfigAndCoordinator(entryPointId, null, ucConfigurationCookie, null, null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.UCNavigationPluginListener
    public void dismiss() {
        this.universalCheckoutDataManager.invalidateItineraryServicesCache();
        if (this.isConfirmationLoaded) {
            String completionDeepLink = this.universalCheckoutDataManager.getCompletionDeepLink();
            if (!y.b(completionDeepLink)) {
                Intrinsics.checkNotNull(completionDeepLink);
                if (StringUtils.isDeepLinkValid(completionDeepLink) && StringsKt.contains$default(completionDeepLink, x.MY_GENIE_DAY.getLink(), false, 2, (Object) null)) {
                    navigateToCompletionDeepLink(completionDeepLink);
                    this.universalCheckoutDataManager.setCompletionDeepLink(null);
                    return;
                }
            }
            this.activity.setResult(3);
        }
        UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
        if (universalCheckoutHelperListener == null) {
            this.activity.finish();
        } else if (universalCheckoutHelperListener != null) {
            universalCheckoutHelperListener.finish();
        }
    }

    public final void fetchJwtToken() {
        String str = TAG;
        RAHybridLog.d(str, "fetchJwtToken");
        RAHybridLog.d(str, "fetchJwtToken: isUserLoggedIn: " + isUserLoggedIn());
        RAHybridLog.d(str, "fetchJwtToken: requestTokenReadyForSSOListener: " + this.requestTokenReadyForSSOListener);
        this.universalCheckoutDataManager.fetchJwtToken();
    }

    @Nullable
    public final HybridWebConfig getConfig() {
        return this.config;
    }

    @Nullable
    public final HybridCoordinator getCoordinator() {
        return this.coordinator;
    }

    public void getOneIDAccessTokenForSSO(@NotNull SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @Nullable
    public final SSOPlugin.RequestTokenReadyForSSOListener getRequestTokenReadyForSSOListener() {
        return this.requestTokenReadyForSSOListener;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void hideLoader() {
        onFinishLoadingScreen(null, false);
    }

    public final void initPopUpBridgeForPayPal() {
        try {
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            WebView webView = hybridCoordinator.getHybridFragment().getWebView();
            this.webView = webView;
            if (webView != null) {
                PopupBridge.newInstance(this.activity, webView);
                if (b0.INSTANCE.a()) {
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void initWebHybrid(@Nullable String ucConfigurationCookie) {
        initWebHybrid("checkout-landing-page", null, ucConfigurationCookie, null, null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        CustomHeaderInjectionHelper customHeaderInjectionHelper = CustomHeaderInjectionHelper.INSTANCE;
        customHeaderInjectionHelper.inject(this.commerceHybridSecretConfig.getCustomHeaderEnabled(), webView, customHeaderInjectionHelper.getHeaders(this.commerceHybridSecretConfig), this.environment.getWebBaseUrl());
    }

    /* JADX INFO: renamed from: isConfirmationLoaded, reason: from getter */
    public final boolean getIsConfirmationLoaded() {
        return this.isConfirmationLoaded;
    }

    /* JADX INFO: renamed from: isModalOpened, reason: from getter */
    public final boolean getIsModalOpened() {
        return this.isModalOpened;
    }

    public final boolean isUserLoggedIn() {
        return this.authenticationManager.isUserAuthenticated() && !y.b(this.authenticationManager.getUserSwid());
    }

    public final void loadCheckoutPageByEntryPointId() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            hybridCoordinator.load("checkout-landing-page", new LinkedHashMap());
        }
    }

    public final void loadPageByEntryPointId(@Nullable String entryPoint) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            hybridCoordinator.load(entryPoint, new LinkedHashMap());
        }
    }

    public final void loadPageByUrl(@Nullable String url) {
        WebView webView;
        if (this.webView == null) {
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            this.webView = hybridCoordinator.getHybridFragment().getWebView();
        }
        if (this.webView == null || y.b(url) || (webView = this.webView) == null) {
            return;
        }
        Intrinsics.checkNotNull(url);
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(url);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.UCNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void navigateBack() {
        UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
        if (universalCheckoutHelperListener == null) {
            this.activity.onBackPressed();
        } else if (universalCheckoutHelperListener != null) {
            universalCheckoutHelperListener.onBackPressed();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void navigateToChaseScreen(@Nullable String url) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        ((UCUrlManagerPlugin) plugin).isChaseScreenActive = true;
        this.navigator.w(ChaseActivity.INSTANCE.createIntent(this.activity, url)).v(ChaseActivity.CHASE_REQUEST_CODE).w(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    public final void navigateToLogin() {
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.navigateToLogin.1
            public boolean onCancel() {
                UniversalCheckoutHelper.this.activity.finish();
                return true;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                return false;
            }
        }).build());
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void navigateToLoginNoRefresh() {
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.navigateToLoginNoRefresh.1
            public boolean onCancel() {
                return false;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                UniversalCheckoutHelper.this.universalCheckoutDataManager.setHasRequestedForSecondaryLogin(true);
                return false;
            }
        }).build());
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void navigateToNewLogin() {
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSignIn(this).build());
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.UCNavigationPluginListener
    public void onConfirmationLoaded() {
        this.isConfirmationLoaded = true;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void onDisabledWebView() {
        String strA = m.a(this.activity.getString(R.string.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = this.activity.getString(R.string.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        com.disney.wdpro.support.util.b0 b0VarA = com.disney.wdpro.support.util.b0.Companion.a(strA);
        b0VarA.h0(new com.disney.wdpro.support.util.b0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.onDisabledWebView.1
            public void onCloseDialog() {
                UniversalCheckoutHelper.this.activity.finish();
            }
        });
        b0VarA.show(this.activity.getSupportFragmentManager(), (String) null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void onFinishLoadingScreen(@Nullable String url, boolean onFinishedCalled) {
        UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
        if (universalCheckoutHelperListener == null || universalCheckoutHelperListener == null) {
            return;
        }
        universalCheckoutHelperListener.updateWebViewUI(url, false, 0, onFinishedCalled);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:103:0x0164  */
    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x017d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0188  */
    /* JADX WARN: Code duplicated, block: B:116:0x018b  */
    /* JADX WARN: Code duplicated, block: B:118:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0191  */
    /* JADX WARN: Code duplicated, block: B:121:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0197  */
    /* JADX WARN: Code duplicated, block: B:124:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x019d  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01af  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0201  */
    /* JADX WARN: Code duplicated, block: B:166:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0209  */
    /* JADX WARN: Code duplicated, block: B:169:0x0212  */
    /* JADX WARN: Code duplicated, block: B:170:0x0218  */
    /* JADX WARN: Code duplicated, block: B:173:0x0222 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0224  */
    /* JADX WARN: Code duplicated, block: B:176:0x0228  */
    /* JADX WARN: Code duplicated, block: B:178:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0230  */
    /* JADX WARN: Code duplicated, block: B:181:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0236  */
    /* JADX WARN: Code duplicated, block: B:184:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x023c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0248  */
    /* JADX WARN: Code duplicated, block: B:189:0x024b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0256  */
    /* JADX WARN: Code duplicated, block: B:194:0x025a  */
    /* JADX WARN: Code duplicated, block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    /* JADX WARN: Code duplicated, block: B:96:0x0154  */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin.UCUrlManagerPluginListener
    public void onInterceptUrl(@Nullable String url) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        UniversalCheckoutHelperListener universalCheckoutHelperListener;
        UniversalCheckoutHelperListener universalCheckoutHelperListener2;
        UniversalCheckoutHelperListener universalCheckoutHelperListener3;
        UniversalCheckoutHelperListener universalCheckoutHelperListener4;
        RAHybridLog.d(TAG, "onInterceptUrl() URL : " + url);
        if (this.shouldGoBack) {
            navigateBack();
            this.shouldGoBack = false;
        }
        String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(this.environment.getWebBaseUrl(), "/");
        String stringWithoutLastCharacter2 = StringUtils.getStringWithoutLastCharacter(url, "/");
        if (stringWithoutLastCharacter2 == null) {
            return;
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        UCUrlManagerPlugin uCUrlManagerPlugin = (UCUrlManagerPlugin) plugin;
        boolean z9 = (uCUrlManagerPlugin.isDVICScreenActive || uCUrlManagerPlugin.isChaseScreenActive) ? false : true;
        boolean z10 = this.activity instanceof UniversalCheckoutActivity;
        boolean z11 = !this.isUCEnabled && (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.SECURE_CHECKOUT, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter2, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter2, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null));
        boolean z12 = z9 && !StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.DINING_PLANS_LINK, false, 2, (Object) null) && StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.MY_PLANS_LINK, false, 2, (Object) null);
        boolean z13 = z9 && StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.TICKETS_AND_PASSES_LINK, false, 2, (Object) null);
        boolean z14 = z9 && StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.PHOTOPASS_LIST_LINK, false, 2, (Object) null);
        boolean z15 = z9;
        boolean zEndsWith$default = StringsKt.endsWith$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.AP_SALES_URL, false, 2, (Object) null);
        boolean z16 = StringsKt.contains$default(stringWithoutLastCharacter2, CommerceHybridConstants.WDW_LINK_TNP_URL, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter2, CommerceHybridConstants.DLR_LINK_TNP_URL, false, 2, (Object) null);
        boolean zEndsWith$default2 = StringsKt.endsWith$default(stringWithoutLastCharacter2, "/my-hotel-reservation", false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.ENTRY_RESERVATION_URL, false, 2, (Object) null);
        boolean z17 = z15 && (StringsKt.contains$default(stringWithoutLastCharacter2, TicketOrder.DEFAULT_RETURN_URL, false, 2, (Object) null) || StringsKt.equals(stringWithoutLastCharacter2, stringWithoutLastCharacter, true));
        boolean z18 = z15 && StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.VISA_CARD_PATH, false, 2, (Object) null);
        boolean z19 = uCUrlManagerPlugin.isDVICScreenActive && StringsKt.equals(stringWithoutLastCharacter2, stringWithoutLastCharacter, true);
        boolean z20 = uCUrlManagerPlugin.isChaseScreenActive && (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.SECURE_CHECKOUT, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter2, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter2, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null) || StringsKt.equals(stringWithoutLastCharacter2, stringWithoutLastCharacter, true));
        if (z10) {
            z = false;
            if (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.ERROR_CODE_PARAM, false, 2, (Object) null)) {
                z2 = true;
            }
            if (z15 || !StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.TICKET_SALES_URL, z, 2, (Object) null)) {
                z3 = z;
            } else {
                z3 = true;
            }
            if (z15 || !StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.MODS_URL, z, 2, (Object) null)) {
                z4 = z;
            } else {
                z4 = true;
            }
            if (z15 || !StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.MODS_HUB_URL, z, 2, (Object) null)) {
                z5 = z;
            } else {
                z5 = true;
            }
            if (z15) {
                z6 = z20;
                if (StringsKt.contains$default(stringWithoutLastCharacter2, CommerceHybridConstants.TEL_CONSTANT, z, 2, (Object) null)) {
                    z7 = true;
                }
                if (!StringsKt.startsWith$default(stringWithoutLastCharacter2, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, z, 2, (Object) null) || StringsKt.startsWith$default(stringWithoutLastCharacter2, CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL, z, 2, (Object) null)) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z11) {
                    navigateToDownScreen();
                    return;
                }
                if (z12) {
                    navigateToMyPlans(stringWithoutLastCharacter2);
                    return;
                }
                if (z13) {
                    navigateToTicketsAndPasses(stringWithoutLastCharacter2);
                    return;
                }
                if (z14) {
                    navigateToPhotoPassList(stringWithoutLastCharacter2);
                    return;
                }
                if (zEndsWith$default) {
                    navigateToApSales();
                    return;
                }
                if (z16) {
                    navigateToLinking();
                    return;
                }
                if (zEndsWith$default2) {
                    navigateToMyHotelReservation();
                    return;
                }
                if (zContains$default) {
                    navigateToCmeParkReservations();
                    return;
                }
                if (z7) {
                    navigateToPhoneDialer(stringWithoutLastCharacter2);
                    return;
                }
                if (z3) {
                    this.activity.setResult(4);
                    universalCheckoutHelperListener4 = this.universalCheckoutHelperListener;
                    if (universalCheckoutHelperListener4 != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (universalCheckoutHelperListener4 != null) {
                            universalCheckoutHelperListener4.finish();
                            return;
                        }
                        return;
                    }
                }
                if (z4) {
                    this.activity.setResult(5);
                    universalCheckoutHelperListener3 = this.universalCheckoutHelperListener;
                    if (universalCheckoutHelperListener3 != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (universalCheckoutHelperListener3 != null) {
                            universalCheckoutHelperListener3.finish();
                            return;
                        }
                        return;
                    }
                }
                if (z5) {
                    this.activity.setResult(6);
                    universalCheckoutHelperListener2 = this.universalCheckoutHelperListener;
                    if (universalCheckoutHelperListener2 != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (universalCheckoutHelperListener2 != null) {
                            universalCheckoutHelperListener2.finish();
                            return;
                        }
                        return;
                    }
                }
                if (z2) {
                    if (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.ERROR_CODE_UNDERAGE, false, 2, (Object) null)) {
                        this.activity.setResult(2);
                    } else {
                        this.activity.setResult(1);
                    }
                    universalCheckoutHelperListener = this.universalCheckoutHelperListener;
                    if (universalCheckoutHelperListener != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (universalCheckoutHelperListener != null) {
                            universalCheckoutHelperListener.finish();
                            return;
                        }
                        return;
                    }
                }
                if (z18) {
                    navigateToDVICScreen(stringWithoutLastCharacter2);
                    return;
                }
                if (z17) {
                    navigateBack();
                    return;
                }
                if (z19) {
                    this.universalCheckoutDataManager.setReloadUC(true);
                    this.activity.finish();
                } else if (z6) {
                    this.universalCheckoutDataManager.setReloadUC(true);
                    dismissChaseAndDVICpages();
                } else if (z8) {
                    navigateToDeepLink(stringWithoutLastCharacter2);
                } else {
                    navigateToBrowser(stringWithoutLastCharacter2);
                }
            }
            z6 = z20;
            z7 = z;
            if (StringsKt.startsWith$default(stringWithoutLastCharacter2, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, z, 2, (Object) null)) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (z11) {
                navigateToDownScreen();
                return;
            }
            if (z12) {
                navigateToMyPlans(stringWithoutLastCharacter2);
                return;
            }
            if (z13) {
                navigateToTicketsAndPasses(stringWithoutLastCharacter2);
                return;
            }
            if (z14) {
                navigateToPhotoPassList(stringWithoutLastCharacter2);
                return;
            }
            if (zEndsWith$default) {
                navigateToApSales();
                return;
            }
            if (z16) {
                navigateToLinking();
                return;
            }
            if (zEndsWith$default2) {
                navigateToMyHotelReservation();
                return;
            }
            if (zContains$default) {
                navigateToCmeParkReservations();
                return;
            }
            if (z7) {
                navigateToPhoneDialer(stringWithoutLastCharacter2);
                return;
            }
            if (z3) {
                this.activity.setResult(4);
                universalCheckoutHelperListener4 = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener4 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener4 != null) {
                        universalCheckoutHelperListener4.finish();
                        return;
                    }
                    return;
                }
            }
            if (z4) {
                this.activity.setResult(5);
                universalCheckoutHelperListener3 = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener3 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener3 != null) {
                        universalCheckoutHelperListener3.finish();
                        return;
                    }
                    return;
                }
            }
            if (z5) {
                this.activity.setResult(6);
                universalCheckoutHelperListener2 = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener2 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener2 != null) {
                        universalCheckoutHelperListener2.finish();
                        return;
                    }
                    return;
                }
            }
            if (z2) {
                if (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.ERROR_CODE_UNDERAGE, false, 2, (Object) null)) {
                    this.activity.setResult(2);
                } else {
                    this.activity.setResult(1);
                }
                universalCheckoutHelperListener = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener != null) {
                        universalCheckoutHelperListener.finish();
                        return;
                    }
                    return;
                }
            }
            if (z18) {
                navigateToDVICScreen(stringWithoutLastCharacter2);
                return;
            }
            if (z17) {
                navigateBack();
                return;
            }
            if (z19) {
                this.universalCheckoutDataManager.setReloadUC(true);
                this.activity.finish();
            } else if (z6) {
                this.universalCheckoutDataManager.setReloadUC(true);
                dismissChaseAndDVICpages();
            } else if (z8) {
                navigateToDeepLink(stringWithoutLastCharacter2);
            } else {
                navigateToBrowser(stringWithoutLastCharacter2);
            }
        }
        z = false;
        z2 = z;
        if (z15) {
            z3 = z;
        } else {
            z3 = z;
        }
        if (z15) {
            z4 = z;
        } else {
            z4 = z;
        }
        if (z15) {
            z5 = z;
        } else {
            z5 = z;
        }
        if (z15) {
            z6 = z20;
            if (StringsKt.contains$default(stringWithoutLastCharacter2, CommerceHybridConstants.TEL_CONSTANT, z, 2, (Object) null)) {
                z7 = true;
            }
            if (StringsKt.startsWith$default(stringWithoutLastCharacter2, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, z, 2, (Object) null)) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (z11) {
                navigateToDownScreen();
                return;
            }
            if (z12) {
                navigateToMyPlans(stringWithoutLastCharacter2);
                return;
            }
            if (z13) {
                navigateToTicketsAndPasses(stringWithoutLastCharacter2);
                return;
            }
            if (z14) {
                navigateToPhotoPassList(stringWithoutLastCharacter2);
                return;
            }
            if (zEndsWith$default) {
                navigateToApSales();
                return;
            }
            if (z16) {
                navigateToLinking();
                return;
            }
            if (zEndsWith$default2) {
                navigateToMyHotelReservation();
                return;
            }
            if (zContains$default) {
                navigateToCmeParkReservations();
                return;
            }
            if (z7) {
                navigateToPhoneDialer(stringWithoutLastCharacter2);
                return;
            }
            if (z3) {
                this.activity.setResult(4);
                universalCheckoutHelperListener4 = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener4 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener4 != null) {
                        universalCheckoutHelperListener4.finish();
                        return;
                    }
                    return;
                }
            }
            if (z4) {
                this.activity.setResult(5);
                universalCheckoutHelperListener3 = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener3 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener3 != null) {
                        universalCheckoutHelperListener3.finish();
                        return;
                    }
                    return;
                }
            }
            if (z5) {
                this.activity.setResult(6);
                universalCheckoutHelperListener2 = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener2 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener2 != null) {
                        universalCheckoutHelperListener2.finish();
                        return;
                    }
                    return;
                }
            }
            if (z2) {
                if (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.ERROR_CODE_UNDERAGE, false, 2, (Object) null)) {
                    this.activity.setResult(2);
                } else {
                    this.activity.setResult(1);
                }
                universalCheckoutHelperListener = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (universalCheckoutHelperListener != null) {
                        universalCheckoutHelperListener.finish();
                        return;
                    }
                    return;
                }
            }
            if (z18) {
                navigateToDVICScreen(stringWithoutLastCharacter2);
                return;
            }
            if (z17) {
                navigateBack();
                return;
            }
            if (z19) {
                this.universalCheckoutDataManager.setReloadUC(true);
                this.activity.finish();
            } else if (z6) {
                this.universalCheckoutDataManager.setReloadUC(true);
                dismissChaseAndDVICpages();
            } else if (z8) {
                navigateToDeepLink(stringWithoutLastCharacter2);
            } else {
                navigateToBrowser(stringWithoutLastCharacter2);
            }
        }
        z6 = z20;
        z7 = z;
        if (StringsKt.startsWith$default(stringWithoutLastCharacter2, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, z, 2, (Object) null)) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (z11) {
            navigateToDownScreen();
            return;
        }
        if (z12) {
            navigateToMyPlans(stringWithoutLastCharacter2);
            return;
        }
        if (z13) {
            navigateToTicketsAndPasses(stringWithoutLastCharacter2);
            return;
        }
        if (z14) {
            navigateToPhotoPassList(stringWithoutLastCharacter2);
            return;
        }
        if (zEndsWith$default) {
            navigateToApSales();
            return;
        }
        if (z16) {
            navigateToLinking();
            return;
        }
        if (zEndsWith$default2) {
            navigateToMyHotelReservation();
            return;
        }
        if (zContains$default) {
            navigateToCmeParkReservations();
            return;
        }
        if (z7) {
            navigateToPhoneDialer(stringWithoutLastCharacter2);
            return;
        }
        if (z3) {
            this.activity.setResult(4);
            universalCheckoutHelperListener4 = this.universalCheckoutHelperListener;
            if (universalCheckoutHelperListener4 != null) {
                this.activity.finish();
                return;
            } else {
                if (universalCheckoutHelperListener4 != null) {
                    universalCheckoutHelperListener4.finish();
                    return;
                }
                return;
            }
        }
        if (z4) {
            this.activity.setResult(5);
            universalCheckoutHelperListener3 = this.universalCheckoutHelperListener;
            if (universalCheckoutHelperListener3 != null) {
                this.activity.finish();
                return;
            } else {
                if (universalCheckoutHelperListener3 != null) {
                    universalCheckoutHelperListener3.finish();
                    return;
                }
                return;
            }
        }
        if (z5) {
            this.activity.setResult(6);
            universalCheckoutHelperListener2 = this.universalCheckoutHelperListener;
            if (universalCheckoutHelperListener2 != null) {
                this.activity.finish();
                return;
            } else {
                if (universalCheckoutHelperListener2 != null) {
                    universalCheckoutHelperListener2.finish();
                    return;
                }
                return;
            }
        }
        if (z2) {
            if (StringsKt.contains$default(stringWithoutLastCharacter2, UniversalCheckoutConstants.ERROR_CODE_UNDERAGE, false, 2, (Object) null)) {
                this.activity.setResult(2);
            } else {
                this.activity.setResult(1);
            }
            universalCheckoutHelperListener = this.universalCheckoutHelperListener;
            if (universalCheckoutHelperListener != null) {
                this.activity.finish();
                return;
            } else {
                if (universalCheckoutHelperListener != null) {
                    universalCheckoutHelperListener.finish();
                    return;
                }
                return;
            }
        }
        if (z18) {
            navigateToDVICScreen(stringWithoutLastCharacter2);
            return;
        }
        if (z17) {
            navigateBack();
            return;
        }
        if (z19) {
            this.universalCheckoutDataManager.setReloadUC(true);
            this.activity.finish();
        } else if (z6) {
            this.universalCheckoutDataManager.setReloadUC(true);
            dismissChaseAndDVICpages();
        } else if (z8) {
            navigateToDeepLink(stringWithoutLastCharacter2);
        } else {
            navigateToBrowser(stringWithoutLastCharacter2);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void onInterceptUrlStart() {
        this.shouldGoBack = true;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void onLoadingInProgressScreen(@Nullable String url, int progressValue) {
        UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
        if (universalCheckoutHelperListener == null || universalCheckoutHelperListener == null) {
            return;
        }
        universalCheckoutHelperListener.updateWebViewUI(url, true, progressValue, false);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.UCNavigationPluginListener
    public void onReadyForRequestItems() {
        UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
        if (universalCheckoutHelperListener != null) {
            universalCheckoutHelperListener.onReadyForRequestItems();
        }
    }

    public final void onReadyForSSO() {
        setCookiesIfJWTNotNullAndNotifySuccess(this.universalCheckoutDataManager.getJwt(), this.entryPointId);
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackStateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || contextDataMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(String.valueOf(entry.getValue()));
        }
        this.analyticsHelper.b(trackStateTitle, TypeIntrinsics.asMutableMap((HashMap) contextDataMap));
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackStateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || contextDataMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(String.valueOf(entry.getValue()));
        }
        this.analyticsHelper.d(trackStateTitle, UniversalCheckoutHelper.class.getSimpleName(), TypeIntrinsics.asMutableMap((HashMap) contextDataMap));
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void onStartLoadingScreen(@Nullable String url) {
        UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
        if (universalCheckoutHelperListener == null || universalCheckoutHelperListener == null) {
            return;
        }
        universalCheckoutHelperListener.updateWebViewUI(url, true, 0, false);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.UCWebViewLifecyclePluginListener
    public void onTimeoutCalled() {
        showErrorBanner(false);
    }

    public void onTokenUpdateFailure(@NotNull SSOPlugin ssoPlugin, @NotNull String error) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(error, "error");
        RAHybridLog.d(TAG, "onTokenUpdateFailure(): " + error);
        onFinishLoadingScreen(null, false);
    }

    public void onTokenUpdateReady(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        String str = TAG;
        RAHybridLog.d(str, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
        RAHybridLog.d(str, "Called when url redirects to /login/?returnUrl=");
        initPopUpBridgeForPayPal();
    }

    public void onTokenUpdateSuccess(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        RAHybridLog.d(TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
        initPopUpBridgeForPayPal();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.UCNavigationPluginListener
    public void paymentSheetFinish() {
    }

    public final void reloadPage() {
        if (this.webView == null) {
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            this.webView = hybridCoordinator.getHybridFragment().getWebView();
        }
        WebView webView = this.webView;
        if (webView != null) {
            webView.reload();
        }
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "Called tokenForSSO");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (isUserLoggedIn() && this.authenticationManager.getTrustLevel().isHigh()) {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.navigateToLogin();
                }
            });
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void sendCancelButtonEvent() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        DVICNavigationPlugin dVICNavigationPlugin = (DVICNavigationPlugin) hybridCoordinator.getPlugin("DVICNavigationPlugin");
        if (dVICNavigationPlugin != null) {
            dVICNavigationPlugin.sendMessageToDvic(HybridUtilities.COMMAND_NAME_CANCEL_BUTTON_CLICKED, null);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void sendContinueButtonEvent() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        DVICNavigationPlugin dVICNavigationPlugin = (DVICNavigationPlugin) hybridCoordinator.getPlugin("DVICNavigationPlugin");
        if (dVICNavigationPlugin != null) {
            dVICNavigationPlugin.sendMessageToDvic(HybridUtilities.COMMAND_NAME_CONTINUE_BUTTON_CLICKED, null);
        }
    }

    public final void sendMessageToShowDismissModal() {
        UCNavigationPlugin uCNavigationPlugin = this.ucNavigationPlugin;
        if (uCNavigationPlugin != null) {
            uCNavigationPlugin.sendMessageToShowDismissModal();
        }
    }

    public final void sendRequestItems(@Nullable String items) {
        UCNavigationPlugin uCNavigationPlugin = this.ucNavigationPlugin;
        if (uCNavigationPlugin != null) {
            uCNavigationPlugin.sendRequestItems(items);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void sendSecondaryLoginResult(@Nullable RememberMeCookie rememberMeCookie) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        DVICNavigationPlugin dVICNavigationPlugin = (DVICNavigationPlugin) hybridCoordinator.getPlugin("DVICNavigationPlugin");
        if (dVICNavigationPlugin != null) {
            dVICNavigationPlugin.sendMessageToDvic(HybridUtilities.KEY_NAME_SECONDARY_LOGIN_RESULT, new String[]{"{\"rememberme\": " + rememberMeCookie + "}"});
        }
    }

    public final void setConfig(@Nullable HybridWebConfig hybridWebConfig) {
        this.config = hybridWebConfig;
    }

    public final void setConfirmationLoaded(boolean z) {
        this.isConfirmationLoaded = z;
    }

    public final void setCookiesIfJWTNotNullAndNotifySuccess(@Nullable final String jwt, @Nullable final String entryPointId) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c
            @Override // java.lang.Runnable
            public final void run() {
                UniversalCheckoutHelper.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, this, entryPointId);
            }
        });
    }

    public final void setCoordinator(@Nullable HybridCoordinator hybridCoordinator) {
        this.coordinator = hybridCoordinator;
    }

    public final void setDVICNativeInterstitialListener(@Nullable DVICNativeInterstitialListener dvicNativeInterstitialListener) {
        this.dvicNativeInterstitialListener = dvicNativeInterstitialListener;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin.NativeBridgeNotificationPluginListener
    public void setModalOpened(boolean isModalOpened) {
        this.isModalOpened = isModalOpened;
        UniversalCheckoutNotificationListener universalCheckoutNotificationListener = this.universalCheckoutNotificationListener;
        if (universalCheckoutNotificationListener != null) {
            universalCheckoutNotificationListener.isModalOpen(isModalOpened);
        }
    }

    public final void setPluginListeners(@Nullable HybridCoordinator coordinator, @Nullable HybridWebConfig config, @Nullable String entryPointId, @NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        this.coordinator = coordinator;
        this.config = config;
        this.entryPointId = entryPointId;
        UCNavigationPlugin uCNavigationPlugin = (UCNavigationPlugin) (coordinator != null ? coordinator.getPlugin("UCNavigationPlugin") : null);
        this.ucNavigationPlugin = uCNavigationPlugin;
        Intrinsics.checkNotNull(uCNavigationPlugin);
        uCNavigationPlugin.setListener(this);
        Plugin plugin = coordinator != null ? coordinator.getPlugin("UCUrlManagerPlugin") : null;
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        UCUrlManagerPlugin uCUrlManagerPlugin = (UCUrlManagerPlugin) plugin;
        boolean z = this.isUCEnabled;
        String checkoutLandingPageUrl = this.environment.getCheckoutLandingPageUrl();
        boolean z2 = this.activity instanceof UniversalCheckoutActivity;
        String webBaseUrl = this.environment.getWebBaseUrl();
        HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
        Intrinsics.checkNotNull(entryPointId);
        List<EntryPointsConfig> entryPoints = config != null ? config.getEntryPoints() : null;
        Intrinsics.checkNotNull(entryPoints);
        uCUrlManagerPlugin.init(this, z, checkoutLandingPageUrl, z2, webBaseUrl, hybridUtilities.findStartUrl(entryPointId, entryPoints));
        UCWebViewLifecyclePlugin plugin2 = coordinator.getPlugin("UCWebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin");
        plugin2.init(this, this.isUCEnabled);
        Plugin plugin3 = coordinator.getPlugin("nativeBridgeNotification");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin");
        ((NativeBridgeNotificationPlugin) plugin3).setListener(this);
        Plugin plugin4 = coordinator.getPlugin("DVICNavigationPlugin");
        Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin");
        ((DVICNavigationPlugin) plugin4).setListener(this);
        if (Intrinsics.areEqual("checkout-landing-page", entryPointId) || Intrinsics.areEqual(UniversalCheckoutConstants.DVIC_LANDING_PAGE_ENTRYPOINT, entryPointId) || Intrinsics.areEqual(UniversalCheckoutConstants.CHASE_LANDING_PAGE_ENTRYPOINT, entryPointId)) {
            SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
            if (config.getEntryPoints() != null) {
                List<EntryPointsConfig> entryPoints2 = config.getEntryPoints();
                Intrinsics.checkNotNullExpressionValue(entryPoints2, "getEntryPoints(...)");
                sSOPlugin.setEntryPointsConfig(hybridUtilities.findEntryPointsConfig(entryPointId, entryPoints2));
            }
            sSOPlugin.setRequestTokenForSSOListener(this);
            sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
            sSOPlugin.addSSOTokenUpdateListener(this);
            sSOPlugin.setHTTPHeaders(getHeaders$default(this, remoteConfiguration, false, 2, null));
            coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        }
    }

    public final void setRequestTokenReadyForSSOListener(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.UCNavigationPluginListener
    public void setShouldShowDismissModal() {
        this.shouldShowDismissModal = true;
    }

    public final void setUniversalCheckoutHelperListener(@Nullable UniversalCheckoutHelperListener universalCheckoutHelperListener) {
        this.universalCheckoutHelperListener = universalCheckoutHelperListener;
    }

    public final void setUniversalCheckoutNotificationListener(@Nullable UniversalCheckoutNotificationListener universalCheckoutNotificationListener) {
        this.universalCheckoutNotificationListener = universalCheckoutNotificationListener;
    }

    /* JADX INFO: renamed from: shouldShowDismissModal, reason: from getter */
    public final boolean getShouldShowDismissModal() {
        return this.shouldShowDismissModal;
    }

    public final void showConnectivityErrorBanner() {
        UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper = this.universalCheckoutErrorBannerHelper;
        if (universalCheckoutErrorBannerHelper != null) {
            universalCheckoutErrorBannerHelper.showConnectivityErrorBanner();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.DVICNavigationPluginListener
    public void showDialog(@Nullable CharSequence alertCopy, @Nullable String url) {
        DVICNativeInterstitialListener dVICNativeInterstitialListener = this.dvicNativeInterstitialListener;
        if (dVICNativeInterstitialListener != null) {
            Intrinsics.checkNotNull(dVICNativeInterstitialListener);
            dVICNativeInterstitialListener.onShowDialog(alertCopy, url);
        }
    }

    public final void showErrorBanner(boolean exitUC) {
        try {
            UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper = this.universalCheckoutErrorBannerHelper;
            if (universalCheckoutErrorBannerHelper != null) {
                if (exitUC) {
                    universalCheckoutErrorBannerHelper.showErrorBannerExitUC();
                } else {
                    universalCheckoutErrorBannerHelper.showCreateOrderErrorBanner();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void updateScreenFlag() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            return;
        }
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        UCUrlManagerPlugin uCUrlManagerPlugin = (UCUrlManagerPlugin) plugin;
        r rVar = this.activity;
        if (rVar instanceof DVICActivity) {
            uCUrlManagerPlugin.isDVICScreenActive = true;
            uCUrlManagerPlugin.isChaseScreenActive = false;
            return;
        }
        if (rVar instanceof ChaseActivity) {
            uCUrlManagerPlugin.isDVICScreenActive = false;
            uCUrlManagerPlugin.isChaseScreenActive = true;
            return;
        }
        if (this.universalCheckoutDataManager.isReloadUC()) {
            if (this.activity instanceof UniversalCheckoutActivity) {
                UniversalCheckoutHelperListener universalCheckoutHelperListener = this.universalCheckoutHelperListener;
                if (universalCheckoutHelperListener != null) {
                    if (universalCheckoutHelperListener != null) {
                        universalCheckoutHelperListener.updateWebViewUI(this.environment.getCheckoutLandingPageUrl(), true, 0, false);
                    }
                    UniversalCheckoutHelperListener universalCheckoutHelperListener2 = this.universalCheckoutHelperListener;
                    if (universalCheckoutHelperListener2 != null) {
                        universalCheckoutHelperListener2.initWebHybrid();
                    }
                }
                if (this.authenticationManager.isUserAuthenticated() && !y.b(this.authenticationManager.getUserSwid()) && (this.authenticationManager.getTrustLevel().isHigh() || this.universalCheckoutDataManager.isLowTrustAllowed())) {
                    fetchJwtToken();
                } else {
                    navigateToLogin();
                }
            } else {
                reloadPage();
            }
        }
        this.universalCheckoutDataManager.setReloadUC(false);
        uCUrlManagerPlugin.isDVICScreenActive = false;
        uCUrlManagerPlugin.isChaseScreenActive = false;
    }

    @JvmOverloads
    public UniversalCheckoutHelper(@NotNull r rVar, @NotNull UniversalCheckoutEnvironment universalCheckoutEnvironment, @NotNull com.disney.wdpro.aligator.c cVar, @NotNull k kVar, @NotNull AuthenticationManager authenticationManager, boolean z, @NotNull ProfileManager profileManager, @NotNull UniversalCheckoutDataManager universalCheckoutDataManager, @NotNull UniversalCheckoutConfiguration universalCheckoutConfiguration, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull CommerceHybridSecretConfig commerceHybridSecretConfig, @NotNull GlobalResourceManager globalResourceManager, @Nullable String str) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(universalCheckoutEnvironment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "universalCheckoutDataManager");
        Intrinsics.checkNotNullParameter(universalCheckoutConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "commerceHybridSecretConfig");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        this.activity = rVar;
        this.environment = universalCheckoutEnvironment;
        this.navigator = cVar;
        this.analyticsHelper = kVar;
        this.authenticationManager = authenticationManager;
        this.isUCEnabled = z;
        this.profileManager = profileManager;
        this.universalCheckoutDataManager = universalCheckoutDataManager;
        this.configuration = universalCheckoutConfiguration;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
        this.dateFormat = new SimpleDateFormat(CommerceHybridConstants.DATE_TIME_ISO_FORMAT, Locale.getDefault());
        if (y.b(this.conversationUuid)) {
            this.conversationUuid = UUID.randomUUID().toString();
        }
        if (y.b(this.correlationUuid)) {
            this.correlationUuid = UUID.randomUUID().toString();
        }
        r rVar2 = this.activity;
        if (!(rVar2 instanceof DVICActivity) && !(rVar2 instanceof ChaseActivity)) {
            universalCheckoutDataManager.setMainActivity(rVar2);
        }
        this.universalCheckoutErrorBannerHelper = new UniversalCheckoutErrorBannerHelper(this.activity, universalCheckoutConfiguration, globalResourceManager, str);
    }

    public final void createConfigAndCoordinator(@Nullable String entryPointId, @Nullable String ucConfigurationCookie, @Nullable String rememberMeCookie) {
        createConfigAndCoordinator(entryPointId, null, ucConfigurationCookie, null, rememberMeCookie);
    }

    public final void initWebHybrid(@Nullable String ucConfigurationCookie, @Nullable Calendar systemTime) {
        initWebHybrid("checkout-landing-page", null, ucConfigurationCookie, systemTime, null);
    }

    public final void createConfigAndCoordinator(@Nullable String entryPointId, @Nullable String url, @Nullable String ucConfigurationCookie, @Nullable Calendar systemTime, @Nullable String rememberMeCookie) {
        this.entryPointId = entryPointId;
        HybridWebConfig hybridWebConfigCreateHybridWebConfig = HybridUtilities.INSTANCE.createHybridWebConfig(entryPointId, this.environment, isUserLoggedIn(), null, url, this.remoteConfiguration, this.appVersionUtils, this.universalCheckoutDataManager.isContentBundleSyncing());
        this.config = hybridWebConfigCreateHybridWebConfig;
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this.activity, hybridWebConfigCreateHybridWebConfig, this.pluginClasses, setCookies(ucConfigurationCookie, null, systemTime, rememberMeCookie), getHeaders(this.remoteConfiguration, true));
        this.coordinator = hybridCoordinatorMakeCoordinator;
        Intrinsics.checkNotNull(hybridCoordinatorMakeCoordinator);
        AccessControlPlugin accessControlPlugin = hybridCoordinatorMakeCoordinator.getAccessControlPlugin();
        if (accessControlPlugin != null) {
            accessControlPlugin.setActivity(this.activity);
        }
    }

    public final void initWebHybrid(@Nullable String entryPoint, @Nullable String url, @Nullable String rememberMeCookie) {
        initWebHybrid(entryPoint, url, null, null, rememberMeCookie);
    }

    public final void initWebHybrid(@Nullable String entryPoint, @Nullable String url, @Nullable String ucConfigurationCookie, @Nullable Calendar systemTime, @Nullable String rememberMeCookie) {
        addPluginClasses(this.pluginClasses);
        createConfigAndCoordinator(entryPoint, url, ucConfigurationCookie, systemTime, rememberMeCookie);
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        HybridWebConfig hybridWebConfig = this.config;
        Intrinsics.checkNotNull(hybridWebConfig);
        setPluginListeners(hybridCoordinator, hybridWebConfig, entryPoint, this.remoteConfiguration);
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator2);
        this.webView = hybridCoordinator2.getHybridFragment().getWebView();
    }

    public /* synthetic */ UniversalCheckoutHelper(r rVar, UniversalCheckoutEnvironment universalCheckoutEnvironment, com.disney.wdpro.aligator.c cVar, k kVar, AuthenticationManager authenticationManager, boolean z, ProfileManager profileManager, UniversalCheckoutDataManager universalCheckoutDataManager, UniversalCheckoutConfiguration universalCheckoutConfiguration, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CommerceHybridSecretConfig commerceHybridSecretConfig, GlobalResourceManager globalResourceManager, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rVar, universalCheckoutEnvironment, cVar, kVar, authenticationManager, z, profileManager, universalCheckoutDataManager, universalCheckoutConfiguration, remoteConfiguration, aVar, commerceHybridSecretConfig, globalResourceManager, (i & 8192) != 0 ? null : str);
    }
}
