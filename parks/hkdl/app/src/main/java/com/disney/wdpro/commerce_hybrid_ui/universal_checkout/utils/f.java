package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.fragment.app.r;
import bp.m;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.deeplink.b0;
import com.disney.wdpro.commons.deeplink.e0;
import com.disney.wdpro.commons.deeplink.f0;
import com.disney.wdpro.commons.deeplink.u;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.common.base.v;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.header.HTTPHeaderPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import qm.j;
import v80.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Ý\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0005 \u0001djeB}\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0)2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020-2\u0006\u0010,\u001a\u00020$H\u0002¢\u0006\u0004\b2\u0010/J\u0019\u00103\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b3\u0010/J\u0019\u00104\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b4\u0010/J\u0019\u00105\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b5\u0010/J\u0017\u00106\u001a\u00020-2\u0006\u0010,\u001a\u00020$H\u0002¢\u0006\u0004\b6\u0010/J\u000f\u00107\u001a\u00020-H\u0002¢\u0006\u0004\b7\u00101J\u000f\u00108\u001a\u00020-H\u0002¢\u0006\u0004\b8\u00101J\u000f\u00109\u001a\u00020-H\u0002¢\u0006\u0004\b9\u00101J\u000f\u0010:\u001a\u00020-H\u0002¢\u0006\u0004\b:\u00101J\u0019\u0010;\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b;\u0010/J\u0017\u0010>\u001a\u00020-2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J!\u0010C\u001a\u00020-2\b\u0010@\u001a\u0004\u0018\u00010$2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bC\u0010DJ+\u0010G\u001a\u00020-2\b\u0010E\u001a\u0004\u0018\u00010$2\b\u0010,\u001a\u0004\u0018\u00010$2\b\u0010F\u001a\u0004\u0018\u00010$¢\u0006\u0004\bG\u0010HJ?\u0010I\u001a\u00020-2\b\u0010E\u001a\u0004\u0018\u00010$2\b\u0010,\u001a\u0004\u0018\u00010$2\b\u0010@\u001a\u0004\u0018\u00010$2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010F\u001a\u0004\u0018\u00010$¢\u0006\u0004\bI\u0010JJ?\u0010L\u001a\u00020-2\b\u0010K\u001a\u0004\u0018\u00010$2\b\u0010,\u001a\u0004\u0018\u00010$2\b\u0010@\u001a\u0004\u0018\u00010$2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010F\u001a\u0004\u0018\u00010$¢\u0006\u0004\bL\u0010JJ)\u0010Q\u001a\u00020-2\u001a\u0010P\u001a\u0016\u0012\u0010\u0012\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010O\u0018\u00010N\u0018\u00010M¢\u0006\u0004\bQ\u0010RJ3\u0010W\u001a\u00020-2\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010K\u001a\u0004\u0018\u00010$2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020-2\b\u0010Z\u001a\u0004\u0018\u00010Y¢\u0006\u0004\b[\u0010\\J\u0017\u0010_\u001a\u00020-2\b\u0010^\u001a\u0004\u0018\u00010]¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020-¢\u0006\u0004\ba\u00101J\r\u0010b\u001a\u00020-¢\u0006\u0004\bb\u00101J\u000f\u0010c\u001a\u00020-H\u0016¢\u0006\u0004\bc\u00101J\u000f\u0010d\u001a\u00020-H\u0016¢\u0006\u0004\bd\u00101J\u000f\u0010e\u001a\u00020-H\u0016¢\u0006\u0004\be\u00101J\r\u0010f\u001a\u00020-¢\u0006\u0004\bf\u00101J\u000f\u0010g\u001a\u00020-H\u0016¢\u0006\u0004\bg\u00101J#\u0010j\u001a\u00020-2\b\u0010i\u001a\u0004\u0018\u00010h2\b\u0010,\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020-H\u0016¢\u0006\u0004\bl\u00101J\u000f\u0010m\u001a\u00020-H\u0016¢\u0006\u0004\bm\u00101J\u000f\u0010n\u001a\u00020-H\u0016¢\u0006\u0004\bn\u00101J\u000f\u0010o\u001a\u00020-H\u0016¢\u0006\u0004\bo\u00101J\u000f\u0010p\u001a\u00020-H\u0016¢\u0006\u0004\bp\u00101J\u000f\u0010q\u001a\u00020-H\u0016¢\u0006\u0004\bq\u00101J\u000f\u0010r\u001a\u00020-H\u0016¢\u0006\u0004\br\u00101J\r\u0010s\u001a\u00020\u0014¢\u0006\u0004\bs\u0010tJ\u0019\u0010w\u001a\u00020-2\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010{\u001a\u00020-2\u0006\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020-¢\u0006\u0004\b}\u00101JA\u0010\u0083\u0001\u001a\u00020-2\u0006\u0010\u007f\u001a\u00020~2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010$2\u001a\u0010\u0082\u0001\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u0001\u0018\u00010)H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JA\u0010\u0085\u0001\u001a\u00020-2\u0006\u0010\u007f\u001a\u00020~2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010$2\u001a\u0010\u0082\u0001\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u0001\u0018\u00010)H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J&\u0010\u008a\u0001\u001a\u00020-2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J&\u0010\u008c\u0001\u001a\u00020-2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001J%\u0010\u008e\u0001\u001a\u00020-2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u008d\u0001\u001a\u00020$H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0090\u0001\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b\u0090\u0001\u0010/J\u0011\u0010\u0091\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b\u0091\u0001\u00101J\u001b\u0010\u0092\u0001\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b\u0092\u0001\u0010/J&\u0010\u0095\u0001\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$2\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J%\u0010\u0098\u0001\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$2\u0007\u0010\u0097\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b\u009a\u0001\u00101J\u0011\u0010\u009b\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b\u009b\u0001\u00101J$\u0010\u009e\u0001\u001a\u00020-2\b\u0010\u009d\u0001\u001a\u00030\u009c\u00012\u0006\u0010,\u001a\u00020$H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001b\u0010 \u0001\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0005\b \u0001\u0010/J\u001b\u0010¢\u0001\u001a\u00020-2\u0007\u0010¡\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u000f\u0010¤\u0001\u001a\u00020\u0014¢\u0006\u0005\b¤\u0001\u0010tJ\u000f\u0010¥\u0001\u001a\u00020-¢\u0006\u0005\b¥\u0001\u00101J\u001a\u0010§\u0001\u001a\u00020-2\t\u0010¦\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0005\b§\u0001\u0010/J\u000f\u0010¨\u0001\u001a\u00020-¢\u0006\u0005\b¨\u0001\u00101J\u000f\u0010©\u0001\u001a\u00020-¢\u0006\u0005\b©\u0001\u00101J\u0019\u0010«\u0001\u001a\u00020-2\u0007\u0010ª\u0001\u001a\u00020\u0014¢\u0006\u0006\b«\u0001\u0010£\u0001R\u0017\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010¬\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u00ad\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010®\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¯\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010°\u0001R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010>R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010±\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010²\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010³\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010´\u0001R\u0019\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010µ\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010¹\u0001R)\u0010T\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bT\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R)\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bV\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R+\u0010P\u001a\u0016\u0012\u0010\u0012\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010O\u0018\u00010N\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010Ä\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010Å\u0001R\u0018\u0010Æ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÆ\u0001\u0010>R(\u0010v\u001a\u0004\u0018\u00010u8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bv\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0005\bÊ\u0001\u0010xR\u0018\u0010¡\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010>R\u0018\u0010Ì\u0001\u001a\u00030Ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R'\u0010Î\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÎ\u0001\u0010>\u001a\u0005\bÏ\u0001\u0010t\"\u0006\bÐ\u0001\u0010£\u0001R\u001b\u0010Ñ\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ò\u0001R\u0019\u0010K\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bK\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÔ\u0001\u0010>R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010Ù\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0013\u0010Ü\u0001\u001a\u00020\u00148F¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010t¨\u0006Þ\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$c;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCWebViewLifecyclePlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$b;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$c;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "Landroidx/fragment/app/r;", "activity", "Lco/b;", "environment", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lqm/j;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "", "isUCEnabled", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lgo/a;", "universalCheckoutDataManager", "Lco/a;", "configuration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lbp/a;", "appVersionUtils", "Lin/e;", "commerceHybridSecretConfig", "Lkn/a;", "globalResourceManager", "", "customHelpPhoneNumber", "<init>", "(Landroidx/fragment/app/r;Lco/b;Lcom/disney/wdpro/aligator/c;Lqm/j;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;ZLcom/disney/wdpro/profile_ui/manager/ProfileManager;Lgo/a;Lco/a;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lbp/a;Lin/e;Lkn/a;Ljava/lang/String;)V", "addCustomHeaders", "", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Z)Ljava/util/Map;", "url", "", "T", "(Ljava/lang/String;)V", "O", "()V", "G", "S", "V", "U", "J", "F", "P", "R", "H", "I", "Ljava/lang/Runnable;", "runnable", "Z", "(Ljava/lang/Runnable;)V", "ucConfigurationCookie", "Ljava/util/Calendar;", "systemTime", "A", "(Ljava/lang/String;Ljava/util/Calendar;)V", "entryPoint", "rememberMeCookie", "y", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/String;)V", "entryPointId", "r", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "q", "(Ljava/util/List;)V", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "config", "g0", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/lang/String;Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;", "universalCheckoutHelperListener", "h0", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$b;", "dvicNativeInterstitialListener", "f0", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$b;)V", "s", "l0", "navigateBack", "d", "a", "Q", "hideLoader", "", "alertCopy", "b", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "b0", "a0", "dismiss", "L", "N", "M", "K", "i0", "()Z", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "W", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "k", "e", "g", "", "progressValue", "h", "(Ljava/lang/String;I)V", "onFinishedCalled", "f", "(Ljava/lang/String;Z)V", "C", "m", "Landroid/webkit/WebView;", "webView", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "c", "isModalOpened", "i", "(Z)V", "D", "c0", "items", "d0", "x", "j0", "exitUC", "k0", "Landroidx/fragment/app/r;", "Lco/b;", "Lcom/disney/wdpro/aligator/c;", "Lqm/j;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lco/a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lbp/a;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$d;", "universalCheckoutNotificationListener", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$d;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$b;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "u", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "t", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "setConfig", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "Ljava/util/List;", "Landroid/webkit/WebView;", "shouldGoBack", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "getRequestTokenReadyForSSOListener", "()Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "setRequestTokenReadyForSSOListener", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "isConfirmationLoaded", "B", "e0", "conversationUuid", "Ljava/lang/String;", "correlationUuid", "shouldShowDismissModal", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin;", "ucNavigationPlugin", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin;", "Lfo/a;", "universalCheckoutErrorBannerHelper", "Lfo/a;", "E", "isUserLoggedIn", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nUniversalCheckoutHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UniversalCheckoutHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1282:1\n29#2:1283\n29#2:1284\n29#2:1285\n29#2:1286\n*S KotlinDebug\n*F\n+ 1 UniversalCheckoutHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper\n*L\n876#1:1283\n949#1:1284\n972#1:1285\n1016#1:1286\n*E\n"})
public final class f implements UCNavigationPlugin.c, SSOPlugin.RequestTokenForSSOListener, UCUrlManagerPlugin.b, UCWebViewLifecyclePlugin.b, WebAnalyticsPluginListener, SSOPlugin.SSOTokenUpdateListener, NativeBridgeNotificationPlugin.b, DVICNavigationPlugin.c, SSOPlugin.GetOneIDAccessTokenForSSOListener {
    private static final String TAG;
    private r activity;
    private final j analyticsHelper;
    private final bp.a appVersionUtils;
    private final AuthenticationManager authenticationManager;
    private HybridWebConfig config;
    private final co.a configuration;
    private String conversationUuid;
    private HybridCoordinator coordinator;
    private String correlationUuid;
    private final SimpleDateFormat dateFormat;
    private b dvicNativeInterstitialListener;
    private String entryPointId;
    private final co.b environment;
    private boolean isConfirmationLoaded;
    private boolean isModalOpened;
    private final boolean isUCEnabled;
    private final com.disney.wdpro.aligator.c navigator;
    private List<Class<? extends Plugin>> pluginClasses;
    private final ProfileManager profileManager;
    private final RemoteConfiguration remoteConfiguration;
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private boolean shouldGoBack;
    private boolean shouldShowDismissModal;
    private UCNavigationPlugin ucNavigationPlugin;
    private final fo.a universalCheckoutErrorBannerHelper;
    private c universalCheckoutHelperListener;
    private d universalCheckoutNotificationListener;
    private WebView webView;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$b;", "", "", "alertMessage", "", "url", "", "a1", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a1(CharSequence alertMessage, String url);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;", "", "", "url", "", "showLoader", "", "progressValue", "onFinishedCalled", "", "k2", "(Ljava/lang/String;ZIZ)V", "finish", "()V", "onBackPressed", "K", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void K();

        void finish();

        void k2(String url, boolean showLoader, int progressValue, boolean onFinishedCalled);

        void onBackPressed();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$d;", "", "", "isOpen", "", "z0", "(Z)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {
        void z0(boolean isOpen);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$e", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements LightBoxCallbacks {
        e() {
        }

        public boolean onCancel() {
            f.this.activity.finish();
            return true;
        }

        public boolean onError() {
            return false;
        }

        public boolean onSuccess() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$f", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0033f implements LightBoxCallbacks {
        C0033f() {
        }

        public boolean onCancel() {
            return false;
        }

        public boolean onError() {
            return false;
        }

        public boolean onSuccess() {
            f.p(f.this);
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$g", "Lv80/x$a;", "", "a", "()V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements x.a {
        g() {
        }

        public void a() {
            f.this.activity.finish();
        }
    }

    static {
        String simpleName = f.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    @JvmOverloads
    public f(r rVar, co.b bVar, com.disney.wdpro.aligator.c cVar, j jVar, AuthenticationManager authenticationManager, boolean z, ProfileManager profileManager, go.a aVar, co.a aVar2, RemoteConfiguration remoteConfiguration, bp.a aVar3, in.e eVar, kn.a aVar4, String str) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(bVar, "environment");
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(aVar, "universalCheckoutDataManager");
        Intrinsics.checkNotNullParameter(aVar2, "configuration");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar3, "appVersionUtils");
        Intrinsics.checkNotNullParameter(eVar, "commerceHybridSecretConfig");
        Intrinsics.checkNotNullParameter(aVar4, "globalResourceManager");
        this.activity = rVar;
        this.environment = bVar;
        this.navigator = cVar;
        this.analyticsHelper = jVar;
        this.authenticationManager = authenticationManager;
        this.isUCEnabled = z;
        this.profileManager = profileManager;
        this.configuration = aVar2;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar3;
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());
        if (v.b(this.conversationUuid)) {
            this.conversationUuid = UUID.randomUUID().toString();
        }
        if (v.b(this.correlationUuid)) {
            this.correlationUuid = UUID.randomUUID().toString();
        }
        r rVar2 = this.activity;
        if (!(rVar2 instanceof DVICActivity) && !(rVar2 instanceof ChaseActivity)) {
            throw null;
        }
        this.universalCheckoutErrorBannerHelper = new fo.a(rVar2, aVar2, aVar4, str);
    }

    private final void F() {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s" + com.disney.wdpro.commons.deeplink.d.BUY.getLink(), Arrays.copyOf(new Object[]{Intrinsics.areEqual("WDW", this.configuration.a()) ? "mdx://" : "dlr://"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.navigator.o(new DeepLinkNavigationEntry.b(str).build2());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void G(String url) {
        try {
            this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).build());
            if (this.isConfirmationLoaded) {
                if (StringsKt.startsWith$default(url, "dlr://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "mdx://", false, 2, (Object) null)) {
                    dismiss();
                }
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void H() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            bVar.j("park-reservation");
            this.navigator.o(bVar.build2());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void I(String url) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        ((UCUrlManagerPlugin) plugin).isDVICScreenActive = true;
        this.navigator.w(DVICActivity.Companion.a(this.activity, url)).u(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    private final void J(String url) {
        this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).build());
    }

    private final void O() {
        this.navigator.w(UniversalCheckoutActivity.INSTANCE.a(this.activity, null, null, null, false, (224 & 32) != 0 ? null : null, (224 & 64) != 0 ? 0 : 0, (224 & Barcode.ITF) != 0 ? 0 : 0)).navigate();
    }

    private final void P() {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s" + com.disney.wdpro.commons.deeplink.d.LINKING.getLink(), Arrays.copyOf(new Object[]{Intrinsics.areEqual("WDW", this.configuration.a()) ? "mdx://" : "dlr://"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.navigator.o(new DeepLinkNavigationEntry.b(str).build2());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void R() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bVar.j(e0.SUMMARY_LIST.getLink());
            bVar.o(bundle);
            this.navigator.o(bVar.build2());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void S(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.FOUNDATION);
            bVar.j(u.MY_GENIE_DAY.getLink());
            bVar.i("tab", "day");
            Uri uri = url != null ? Uri.parse(url) : null;
            String queryParameter = uri != null ? uri.getQueryParameter("startDate") : null;
            if (!v.b(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                bVar.i("displayDate", queryParameter);
            }
            bVar.o(bundle);
            this.navigator.o(bVar.build2());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void T(String url) {
        PackageManager packageManager = this.activity.getPackageManager();
        if (packageManager == null || !packageManager.hasSystemFeature("android.hardware.telephony")) {
            r rVar = this.activity;
            Toast.makeText((Context) rVar, (CharSequence) m.a(rVar.getString(zm.f.common_not_supported)), 1).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse(StringsKt.replace$default(url, "\\\"", "", false, 4, (Object) null)));
        try {
            this.activity.startActivity(intent);
        } catch (Exception unused) {
            r rVar2 = this.activity;
            Toast.makeText((Context) rVar2, (CharSequence) m.a(rVar2.getString(zm.f.common_not_supported)), 1).show();
        }
    }

    private final void U(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            bVar.j(b0.GALLERY.getLink());
            bVar.o(bundle);
            this.navigator.o(bVar.build2());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void V(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            bVar.j(f0.MY_TICKETS.getLink());
            bVar.o(bundle);
            this.navigator.o(bVar.build2());
            dismiss();
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(f fVar) {
        fVar.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(f fVar) {
        fVar.Q();
    }

    private final void Z(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public static final /* synthetic */ go.a p(f fVar) {
        fVar.getClass();
        return null;
    }

    private final Map<String, String> v(RemoteConfiguration remoteConfiguration, boolean addCustomHeaders) {
        if (v.b(this.configuration.getConversationId())) {
            return new LinkedHashMap();
        }
        Map<String, String> mapA = addCustomHeaders ? mn.a.INSTANCE.a(null) : new LinkedHashMap<>();
        String conversationId = this.configuration.getConversationId();
        Intrinsics.checkNotNull(conversationId);
        mapA.put("X-Disney-Internal-Client-Conv-Id", conversationId);
        if (Intrinsics.areEqual("checkout-landing-page", this.entryPointId) && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false)) {
            throw null;
        }
        return mapA;
    }

    static /* synthetic */ Map w(f fVar, RemoteConfiguration remoteConfiguration, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return fVar.v(remoteConfiguration, z);
    }

    public final void A(String ucConfigurationCookie, Calendar systemTime) {
        z("checkout-landing-page", null, ucConfigurationCookie, systemTime, null);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getIsConfirmationLoaded() {
        return this.isConfirmationLoaded;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void C() {
        k0(false);
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getIsModalOpened() {
        return this.isModalOpened;
    }

    public final boolean E() {
        return this.authenticationManager.isUserAuthenticated() && !v.b(this.authenticationManager.getUserSwid());
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.c
    public void K() {
        c cVar = this.universalCheckoutHelperListener;
        if (cVar != null) {
            cVar.K();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.c
    public void L() {
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.c
    public void M() {
        this.shouldShowDismissModal = true;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.c
    public void N() {
        this.isConfirmationLoaded = true;
    }

    public final void Q() {
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).withCallbacks(new e()).build());
    }

    public final void W() {
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.c
    public void a() {
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).withCallbacks(new C0033f()).build());
    }

    public void a0() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        DVICNavigationPlugin dVICNavigationPlugin = (DVICNavigationPlugin) hybridCoordinator.getPlugin("DVICNavigationPlugin");
        if (dVICNavigationPlugin != null) {
            dVICNavigationPlugin.w("cancelButtonClicked", null);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.c
    public void b(CharSequence alertCopy, String url) {
        b bVar = this.dvicNativeInterstitialListener;
        if (bVar != null) {
            Intrinsics.checkNotNull(bVar);
            bVar.a1(alertCopy, url);
        }
    }

    public void b0() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        DVICNavigationPlugin dVICNavigationPlugin = (DVICNavigationPlugin) hybridCoordinator.getPlugin("DVICNavigationPlugin");
        if (dVICNavigationPlugin != null) {
            dVICNavigationPlugin.w("continueButtonClicked", null);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.c
    public void c(String url) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        ((UCUrlManagerPlugin) plugin).isChaseScreenActive = true;
        this.navigator.w(ChaseActivity.INSTANCE.a(this.activity, url)).t(10000).u(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    public final void c0() {
        UCNavigationPlugin uCNavigationPlugin = this.ucNavigationPlugin;
        if (uCNavigationPlugin != null) {
            uCNavigationPlugin.w();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.c
    public void d() {
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForSignIn(this).build());
    }

    public final void d0(String items) {
        UCNavigationPlugin uCNavigationPlugin = this.ucNavigationPlugin;
        if (uCNavigationPlugin != null) {
            uCNavigationPlugin.x(items);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.c
    public void dismiss() {
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void e() {
        this.shouldGoBack = true;
    }

    public final void e0(boolean z) {
        this.isConfirmationLoaded = z;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void f(String url, boolean onFinishedCalled) {
        c cVar = this.universalCheckoutHelperListener;
        if (cVar == null || cVar == null) {
            return;
        }
        cVar.k2(url, false, 0, onFinishedCalled);
    }

    public final void f0(b dvicNativeInterstitialListener) {
        this.dvicNativeInterstitialListener = dvicNativeInterstitialListener;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void g(String url) {
        c cVar = this.universalCheckoutHelperListener;
        if (cVar == null || cVar == null) {
            return;
        }
        cVar.k2(url, true, 0, false);
    }

    public final void g0(HybridCoordinator coordinator, HybridWebConfig config, String entryPointId, RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        this.coordinator = coordinator;
        this.config = config;
        this.entryPointId = entryPointId;
        UCNavigationPlugin uCNavigationPlugin = (UCNavigationPlugin) (coordinator != null ? coordinator.getPlugin("UCNavigationPlugin") : null);
        this.ucNavigationPlugin = uCNavigationPlugin;
        Intrinsics.checkNotNull(uCNavigationPlugin);
        uCNavigationPlugin.y(this);
        Plugin plugin = coordinator != null ? coordinator.getPlugin("UCUrlManagerPlugin") : null;
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        UCUrlManagerPlugin uCUrlManagerPlugin = (UCUrlManagerPlugin) plugin;
        boolean z = this.isUCEnabled;
        String strA = this.environment.a();
        boolean z2 = this.activity instanceof UniversalCheckoutActivity;
        String webBaseUrl = this.environment.getWebBaseUrl();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c cVar = com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c.INSTANCE;
        Intrinsics.checkNotNull(entryPointId);
        List<EntryPointsConfig> entryPoints = config != null ? config.getEntryPoints() : null;
        Intrinsics.checkNotNull(entryPoints);
        uCUrlManagerPlugin.b(this, z, strA, z2, webBaseUrl, cVar.e(entryPointId, entryPoints));
        UCWebViewLifecyclePlugin plugin2 = coordinator.getPlugin("UCWebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin");
        plugin2.a(this, this.isUCEnabled);
        Plugin plugin3 = coordinator.getPlugin("nativeBridgeNotification");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin");
        ((NativeBridgeNotificationPlugin) plugin3).b(this);
        Plugin plugin4 = coordinator.getPlugin("DVICNavigationPlugin");
        Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin");
        ((DVICNavigationPlugin) plugin4).x(this);
        if (Intrinsics.areEqual("checkout-landing-page", entryPointId) || Intrinsics.areEqual("dvic-landing-page", entryPointId) || Intrinsics.areEqual("chase-landing-page", entryPointId)) {
            SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
            if (config.getEntryPoints() != null) {
                List<EntryPointsConfig> entryPoints2 = config.getEntryPoints();
                Intrinsics.checkNotNullExpressionValue(entryPoints2, "getEntryPoints(...)");
                sSOPlugin.setEntryPointsConfig(cVar.d(entryPointId, entryPoints2));
            }
            sSOPlugin.setRequestTokenForSSOListener(this);
            sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
            sSOPlugin.addSSOTokenUpdateListener(this);
            sSOPlugin.setHTTPHeaders(w(this, remoteConfiguration, false, 2, null));
            coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        }
    }

    public void getOneIDAccessTokenForSSO(SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void h(String url, int progressValue) {
        c cVar = this.universalCheckoutHelperListener;
        if (cVar == null || cVar == null) {
            return;
        }
        cVar.k2(url, true, progressValue, false);
    }

    public final void h0(c universalCheckoutHelperListener) {
        this.universalCheckoutHelperListener = universalCheckoutHelperListener;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.c
    public void hideLoader() {
        f(null, false);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin.b
    public void i(boolean isModalOpened) {
        this.isModalOpened = isModalOpened;
        d dVar = this.universalCheckoutNotificationListener;
        if (dVar != null) {
            dVar.z0(isModalOpened);
        }
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final boolean getShouldShowDismissModal() {
        return this.shouldShowDismissModal;
    }

    public final void j0() {
        fo.a aVar = this.universalCheckoutErrorBannerHelper;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0162  */
    /* JADX WARN: Code duplicated, block: B:103:0x0165  */
    /* JADX WARN: Code duplicated, block: B:105:0x016f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0172  */
    /* JADX WARN: Code duplicated, block: B:110:0x017e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0189  */
    /* JADX WARN: Code duplicated, block: B:116:0x018c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:121:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0198  */
    /* JADX WARN: Code duplicated, block: B:124:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x019e  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01da  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:164:0x0202  */
    /* JADX WARN: Code duplicated, block: B:166:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x020a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0213  */
    /* JADX WARN: Code duplicated, block: B:170:0x0219  */
    /* JADX WARN: Code duplicated, block: B:173:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0225  */
    /* JADX WARN: Code duplicated, block: B:176:0x0229  */
    /* JADX WARN: Code duplicated, block: B:178:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0231  */
    /* JADX WARN: Code duplicated, block: B:181:0x0235 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0237  */
    /* JADX WARN: Code duplicated, block: B:184:0x023b  */
    /* JADX WARN: Code duplicated, block: B:185:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x024a A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0148  */
    /* JADX WARN: Code duplicated, block: B:96:0x0155  */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin.b
    public void k(String url) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        RAHybridLog.d(TAG, "onInterceptUrl() URL : " + url);
        if (this.shouldGoBack) {
            navigateBack();
            this.shouldGoBack = false;
        }
        String strB = mn.b.b(this.environment.getWebBaseUrl(), "/");
        String strB2 = mn.b.b(url, "/");
        if (strB2 == null) {
            return;
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        Plugin plugin = hybridCoordinator.getPlugin("UCUrlManagerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCUrlManagerPlugin");
        UCUrlManagerPlugin uCUrlManagerPlugin = (UCUrlManagerPlugin) plugin;
        boolean z9 = (uCUrlManagerPlugin.isDVICScreenActive || uCUrlManagerPlugin.isChaseScreenActive) ? false : true;
        boolean z10 = this.activity instanceof UniversalCheckoutActivity;
        boolean z11 = !this.isUCEnabled && (StringsKt.contains$default(strB2, "secure-checkout", false, 2, (Object) null) || StringsKt.contains$default(strB2, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strB2, "embedded.disney.go.com", false, 2, (Object) null));
        boolean z12 = z9 && !StringsKt.contains$default(strB2, "/dining/plans", false, 2, (Object) null) && StringsKt.contains$default(strB2, "/plan", false, 2, (Object) null);
        boolean z13 = z9 && StringsKt.contains$default(strB2, "tickets/my-ticket-list", false, 2, (Object) null);
        boolean z14 = z9 && StringsKt.contains$default(strB2, "tickets/photopass-list", false, 2, (Object) null);
        boolean z15 = z9;
        boolean zEndsWith$default = StringsKt.endsWith$default(strB2, "/passes", false, 2, (Object) null);
        boolean z16 = StringsKt.contains$default(strB2, "/link/tickets-passes", false, 2, (Object) null) || StringsKt.contains$default(strB2, "/links/tickets-passes", false, 2, (Object) null);
        boolean zEndsWith$default2 = StringsKt.endsWith$default(strB2, "/my-hotel-reservation", false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(strB2, "/entry-reservation", false, 2, (Object) null);
        boolean z17 = z15 && (StringsKt.contains$default(strB2, "/cart", false, 2, (Object) null) || StringsKt.equals(strB2, strB, true));
        boolean z18 = z15 && StringsKt.contains$default(strB2, "visa-card", false, 2, (Object) null);
        boolean z19 = uCUrlManagerPlugin.isDVICScreenActive && StringsKt.equals(strB2, strB, true);
        boolean z20 = uCUrlManagerPlugin.isChaseScreenActive && (StringsKt.contains$default(strB2, "secure-checkout", false, 2, (Object) null) || StringsKt.contains$default(strB2, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strB2, "embedded.disney.go.com", false, 2, (Object) null) || StringsKt.equals(strB2, strB, true));
        if (z10) {
            z = false;
            if (StringsKt.contains$default(strB2, "error_code=", false, 2, (Object) null)) {
                z2 = true;
            }
            if (z15 || !StringsKt.contains$default(strB2, "admission/tickets/theme-parks", z, 2, (Object) null)) {
                z3 = z;
            } else {
                z3 = true;
            }
            if (z15 || !StringsKt.contains$default(strB2, "trip/my-vacation/modify-tickets/change-guests", z, 2, (Object) null)) {
                z4 = z;
            } else {
                z4 = true;
            }
            if (z15 || !StringsKt.contains$default(strB2, "mods-start-over", z, 2, (Object) null)) {
                z5 = z;
            } else {
                z5 = true;
            }
            if (z15) {
                z6 = z20;
                if (StringsKt.contains$default(strB2, "tel:", z, 2, (Object) null)) {
                    z7 = true;
                }
                if (!StringsKt.startsWith$default(strB2, "mdx://", z, 2, (Object) null) || StringsKt.startsWith$default(strB2, "dlr://", z, 2, (Object) null)) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z11) {
                    O();
                    return;
                }
                if (z12) {
                    S(strB2);
                    return;
                }
                if (z13) {
                    V(strB2);
                    return;
                }
                if (z14) {
                    U(strB2);
                    return;
                }
                if (zEndsWith$default) {
                    F();
                    return;
                }
                if (z16) {
                    P();
                    return;
                }
                if (zEndsWith$default2) {
                    R();
                    return;
                }
                if (zContains$default) {
                    H();
                    return;
                }
                if (z7) {
                    T(strB2);
                    return;
                }
                if (z3) {
                    this.activity.setResult(4);
                    cVar4 = this.universalCheckoutHelperListener;
                    if (cVar4 != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (cVar4 != null) {
                            cVar4.finish();
                            return;
                        }
                        return;
                    }
                }
                if (z4) {
                    this.activity.setResult(5);
                    cVar3 = this.universalCheckoutHelperListener;
                    if (cVar3 != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (cVar3 != null) {
                            cVar3.finish();
                            return;
                        }
                        return;
                    }
                }
                if (z5) {
                    this.activity.setResult(6);
                    cVar2 = this.universalCheckoutHelperListener;
                    if (cVar2 != null) {
                        this.activity.finish();
                        return;
                    } else {
                        if (cVar2 != null) {
                            cVar2.finish();
                            return;
                        }
                        return;
                    }
                }
                if (!z2) {
                    if (StringsKt.contains$default(strB2, "129", false, 2, (Object) null)) {
                        this.activity.setResult(2);
                    } else {
                        this.activity.setResult(1);
                    }
                    cVar = this.universalCheckoutHelperListener;
                    if (cVar != null) {
                        this.activity.finish();
                    } else if (cVar != null) {
                        cVar.finish();
                    }
                }
                if (z18) {
                    I(strB2);
                    return;
                }
                if (z17) {
                    navigateBack();
                    return;
                }
                if (!!z19 || z6) {
                    throw null;
                }
                if (z8) {
                    J(strB2);
                    return;
                } else {
                    G(strB2);
                    return;
                }
            }
            z6 = z20;
            z7 = z;
            if (StringsKt.startsWith$default(strB2, "mdx://", z, 2, (Object) null)) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (z11) {
                O();
                return;
            }
            if (z12) {
                S(strB2);
                return;
            }
            if (z13) {
                V(strB2);
                return;
            }
            if (z14) {
                U(strB2);
                return;
            }
            if (zEndsWith$default) {
                F();
                return;
            }
            if (z16) {
                P();
                return;
            }
            if (zEndsWith$default2) {
                R();
                return;
            }
            if (zContains$default) {
                H();
                return;
            }
            if (z7) {
                T(strB2);
                return;
            }
            if (z3) {
                this.activity.setResult(4);
                cVar4 = this.universalCheckoutHelperListener;
                if (cVar4 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (cVar4 != null) {
                        cVar4.finish();
                        return;
                    }
                    return;
                }
            }
            if (z4) {
                this.activity.setResult(5);
                cVar3 = this.universalCheckoutHelperListener;
                if (cVar3 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (cVar3 != null) {
                        cVar3.finish();
                        return;
                    }
                    return;
                }
            }
            if (z5) {
                this.activity.setResult(6);
                cVar2 = this.universalCheckoutHelperListener;
                if (cVar2 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (cVar2 != null) {
                        cVar2.finish();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (z18) {
                    I(strB2);
                    return;
                } else if (z17) {
                    navigateBack();
                    return;
                } else {
                    if (!z19) {
                        throw null;
                    }
                    throw null;
                }
            }
            if (StringsKt.contains$default(strB2, "129", false, 2, (Object) null)) {
                this.activity.setResult(2);
            } else {
                this.activity.setResult(1);
            }
            cVar = this.universalCheckoutHelperListener;
            if (cVar != null) {
                this.activity.finish();
            } else if (cVar != null) {
                cVar.finish();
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
            if (StringsKt.contains$default(strB2, "tel:", z, 2, (Object) null)) {
                z7 = true;
            }
            if (StringsKt.startsWith$default(strB2, "mdx://", z, 2, (Object) null)) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (z11) {
                O();
                return;
            }
            if (z12) {
                S(strB2);
                return;
            }
            if (z13) {
                V(strB2);
                return;
            }
            if (z14) {
                U(strB2);
                return;
            }
            if (zEndsWith$default) {
                F();
                return;
            }
            if (z16) {
                P();
                return;
            }
            if (zEndsWith$default2) {
                R();
                return;
            }
            if (zContains$default) {
                H();
                return;
            }
            if (z7) {
                T(strB2);
                return;
            }
            if (z3) {
                this.activity.setResult(4);
                cVar4 = this.universalCheckoutHelperListener;
                if (cVar4 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (cVar4 != null) {
                        cVar4.finish();
                        return;
                    }
                    return;
                }
            }
            if (z4) {
                this.activity.setResult(5);
                cVar3 = this.universalCheckoutHelperListener;
                if (cVar3 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (cVar3 != null) {
                        cVar3.finish();
                        return;
                    }
                    return;
                }
            }
            if (z5) {
                this.activity.setResult(6);
                cVar2 = this.universalCheckoutHelperListener;
                if (cVar2 != null) {
                    this.activity.finish();
                    return;
                } else {
                    if (cVar2 != null) {
                        cVar2.finish();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (z18) {
                    I(strB2);
                    return;
                } else if (z17) {
                    navigateBack();
                    return;
                } else {
                    if (!z19) {
                        throw null;
                    }
                    throw null;
                }
            }
            if (StringsKt.contains$default(strB2, "129", false, 2, (Object) null)) {
                this.activity.setResult(2);
            } else {
                this.activity.setResult(1);
            }
            cVar = this.universalCheckoutHelperListener;
            if (cVar != null) {
                this.activity.finish();
            } else if (cVar != null) {
                cVar.finish();
            }
        }
        z6 = z20;
        z7 = z;
        if (StringsKt.startsWith$default(strB2, "mdx://", z, 2, (Object) null)) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (z11) {
            O();
            return;
        }
        if (z12) {
            S(strB2);
            return;
        }
        if (z13) {
            V(strB2);
            return;
        }
        if (z14) {
            U(strB2);
            return;
        }
        if (zEndsWith$default) {
            F();
            return;
        }
        if (z16) {
            P();
            return;
        }
        if (zEndsWith$default2) {
            R();
            return;
        }
        if (zContains$default) {
            H();
            return;
        }
        if (z7) {
            T(strB2);
            return;
        }
        if (z3) {
            this.activity.setResult(4);
            cVar4 = this.universalCheckoutHelperListener;
            if (cVar4 != null) {
                this.activity.finish();
                return;
            } else {
                if (cVar4 != null) {
                    cVar4.finish();
                    return;
                }
                return;
            }
        }
        if (z4) {
            this.activity.setResult(5);
            cVar3 = this.universalCheckoutHelperListener;
            if (cVar3 != null) {
                this.activity.finish();
                return;
            } else {
                if (cVar3 != null) {
                    cVar3.finish();
                    return;
                }
                return;
            }
        }
        if (z5) {
            this.activity.setResult(6);
            cVar2 = this.universalCheckoutHelperListener;
            if (cVar2 != null) {
                this.activity.finish();
                return;
            } else {
                if (cVar2 != null) {
                    cVar2.finish();
                    return;
                }
                return;
            }
        }
        if (!z2) {
            if (z18) {
                I(strB2);
                return;
            } else if (z17) {
                navigateBack();
                return;
            } else {
                if (!z19) {
                    throw null;
                }
                throw null;
            }
        }
        if (StringsKt.contains$default(strB2, "129", false, 2, (Object) null)) {
            this.activity.setResult(2);
        } else {
            this.activity.setResult(1);
        }
        cVar = this.universalCheckoutHelperListener;
        if (cVar != null) {
            this.activity.finish();
        } else if (cVar != null) {
            cVar.finish();
        }
    }

    public final void k0(boolean exitUC) {
        try {
            fo.a aVar = this.universalCheckoutErrorBannerHelper;
            if (aVar != null) {
                if (exitUC) {
                    aVar.f();
                } else {
                    aVar.e();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void l(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        mn.a aVar = mn.a.INSTANCE;
        throw null;
    }

    public final void l0() {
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
        } else {
            if (!(rVar instanceof ChaseActivity)) {
                throw null;
            }
            uCUrlManagerPlugin.isDVICScreenActive = false;
            uCUrlManagerPlugin.isChaseScreenActive = true;
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCWebViewLifecyclePlugin.b
    public void m() {
        String strA = m.a(this.activity.getString(zm.f.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = this.activity.getString(zm.f.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        x xVarA = x.Companion.a(strA);
        xVarA.p2(new g());
        xVarA.show(this.activity.getSupportFragmentManager(), (String) null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.c, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.c
    public void navigateBack() {
        c cVar = this.universalCheckoutHelperListener;
        if (cVar == null) {
            this.activity.onBackPressed();
        } else if (cVar != null) {
            cVar.onBackPressed();
        }
    }

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String trackStateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || contextDataMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(String.valueOf(entry.getValue()));
        }
        this.analyticsHelper.b(trackStateTitle, TypeIntrinsics.asMutableMap((HashMap) contextDataMap));
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String trackStateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || contextDataMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(String.valueOf(entry.getValue()));
        }
        this.analyticsHelper.d(trackStateTitle, f.class.getSimpleName(), TypeIntrinsics.asMutableMap((HashMap) contextDataMap));
    }

    public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(error, "error");
        RAHybridLog.d(TAG, "onTokenUpdateFailure(): " + error);
        f(null, false);
    }

    public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        String str = TAG;
        RAHybridLog.d(str, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
        RAHybridLog.d(str, "Called when url redirects to /login/?returnUrl=");
        x();
    }

    public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        RAHybridLog.d(TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
        x();
    }

    public final void q(List<Class<? extends Plugin>> pluginClasses) {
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

    public final void r(String entryPointId, String url, String ucConfigurationCookie, Calendar systemTime, String rememberMeCookie) {
        this.entryPointId = entryPointId;
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c cVar = com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c.INSTANCE;
        E();
        throw null;
    }

    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "Called tokenForSSO");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (E() && this.authenticationManager.getTrustLevel().isHigh()) {
            Z(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.X(this.a);
                }
            });
        } else {
            Z(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.Y(this.a);
                }
            });
        }
    }

    public final void s() {
        String str = TAG;
        RAHybridLog.d(str, "fetchJwtToken");
        RAHybridLog.d(str, "fetchJwtToken: isUserLoggedIn: " + E());
        RAHybridLog.d(str, "fetchJwtToken: requestTokenReadyForSSOListener: " + this.requestTokenReadyForSSOListener);
        throw null;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final HybridWebConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final HybridCoordinator getCoordinator() {
        return this.coordinator;
    }

    public final void x() {
        try {
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            WebView webView = hybridCoordinator.getHybridFragment().getWebView();
            this.webView = webView;
            if (webView != null) {
                ve.a.newInstance(this.activity, webView);
                if (bp.b0.INSTANCE.a()) {
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public final void y(String entryPoint, String url, String rememberMeCookie) {
        z(entryPoint, url, null, null, rememberMeCookie);
    }

    public final void z(String entryPoint, String url, String ucConfigurationCookie, Calendar systemTime, String rememberMeCookie) {
        q(this.pluginClasses);
        r(entryPoint, url, ucConfigurationCookie, systemTime, rememberMeCookie);
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        HybridWebConfig hybridWebConfig = this.config;
        Intrinsics.checkNotNull(hybridWebConfig);
        g0(hybridCoordinator, hybridWebConfig, entryPoint, this.remoteConfiguration);
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator2);
        this.webView = hybridCoordinator2.getHybridFragment().getWebView();
    }

    public /* synthetic */ f(r rVar, co.b bVar, com.disney.wdpro.aligator.c cVar, j jVar, AuthenticationManager authenticationManager, boolean z, ProfileManager profileManager, go.a aVar, co.a aVar2, RemoteConfiguration remoteConfiguration, bp.a aVar3, in.e eVar, kn.a aVar4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rVar, bVar, cVar, jVar, authenticationManager, z, profileManager, aVar, aVar2, remoteConfiguration, aVar3, eVar, aVar4, (i & 8192) != 0 ? null : str);
    }
}
