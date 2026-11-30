package com.disney.id.android;

import android.content.Context;
import android.content.Intent;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.bumptech.glide.load.Key;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.bridge.FlowResult;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.consenttoken.ConsentToken;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.scalp.SiteConfigResult;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.IntegerExtensionsKt;
import com.disney.id.android.dependencyinjection.DIComponent;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.GuestResult;
import com.disney.id.android.model.InlineNewsletterDetail;
import com.disney.id.android.model.NewsletterCampaign;
import com.disney.id.android.network.MarketingStatus;
import com.disney.id.android.network.UpdateGuestRequestBody;
import com.disney.id.android.session.ConsentTokenResult;
import com.disney.id.android.session.MarketingResult;
import com.disney.id.android.session.ServiceGuestResult;
import com.disney.id.android.session.TokenResult;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.disney.id.android.ui.IdentityActivity;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: Identity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 º\u00012\u00020\u0001:\u0002º\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020+2\u0006\u0010\\\u001a\u00020]H\u0082@¢\u0006\u0002\u0010^J\b\u0010_\u001a\u00020`H\u0002J@\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020]2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i0h2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0002J$\u0010k\u001a\u00020i2\u0006\u0010d\u001a\u00020e2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i0hH\u0002J\u0006\u0010w\u001a\u00020iJ\u0006\u0010x\u001a\u00020yJ\u0012\u0010z\u001a\u00020`2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XJ(\u0010{\u001a\b\u0012\u0004\u0012\u00020}0|2\u0006\u0010b\u001a\u00020c2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0002\u0010~J(\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020}0|2\u0006\u0010b\u001a\u00020c2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0002\u0010~J4\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010|2\u0006\u0010b\u001a\u00020c2\u0007\u0010\u0082\u0001\u001a\u00020i2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0003\u0010\u0083\u0001J)\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020}0|2\u0006\u0010b\u001a\u00020c2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0002\u0010~J)\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020}0|2\u0006\u0010b\u001a\u00020c2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0002\u0010~JQ\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u0003H\u0087\u00010|\"\u0007\b\u0000\u0010\u0087\u0001\u0018\u00012\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020e2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\n\b\u0002\u0010j\u001a\u0004\u0018\u00010X2\t\b\u0002\u0010\u008a\u0001\u001a\u00020iH\u0082H¢\u0006\u0003\u0010\u008b\u0001J\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0007\u0010\u008e\u0001\u001a\u00020e2\u000b\b\u0002\u0010\u008f\u0001\u001a\u0004\u0018\u00010]H\u0002J-\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u0003H\u0087\u00010|\"\u0007\b\u0000\u0010\u0087\u0001\u0018\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u008f\u0001\u001a\u00020]H\u0082\bJ.\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010|2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010X2\t\b\u0002\u0010\u0095\u0001\u001a\u00020yH\u0087@¢\u0006\u0003\u0010\u0096\u0001J\u000e\u0010\u0097\u0001\u001a\u00020y*\u00030\u0094\u0001H\u0002J.\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010|2\t\b\u0002\u0010\u009a\u0001\u001a\u00020y2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0003\u0010\u009b\u0001J4\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010|2\u0007\u0010\u009a\u0001\u001a\u00020y2\u0006\u0010\\\u001a\u00020]2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0082@¢\u0006\u0003\u0010\u009d\u0001J\u001f\u0010\u009e\u0001\u001a\u00030\u008d\u00012\b\u0010\\\u001a\u0004\u0018\u00010]2\t\b\u0002\u0010\u009f\u0001\u001a\u00020yH\u0002J#\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010|2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0003\u0010¢\u0001J,\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030¤\u00010|2\u0007\u0010¥\u0001\u001a\u00020i2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0003\u0010¦\u0001J-\u0010§\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010|2\b\u0010¨\u0001\u001a\u00030¤\u00012\n\b\u0002\u0010j\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0003\u0010©\u0001J+\u0010ª\u0001\u001a\u00020y2\u000f\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¬\u00012\u000f\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010¬\u0001H\u0002J>\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010¬\u00012\u000f\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010¬\u00012\u0007\u0010²\u0001\u001a\u00020y2\u0011\u0010«\u0001\u001a\f\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010¬\u0001H\u0002J%\u0010³\u0001\u001a\u00020y2\u000f\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¬\u00012\t\u0010´\u0001\u001a\u0004\u0018\u00010iH\u0002J(\u0010µ\u0001\u001a\u00030¶\u00012\b\u0010·\u0001\u001a\u00030¤\u00012\u0007\u0010¸\u0001\u001a\u00020i2\t\u0010¹\u0001\u001a\u0004\u0018\u00010XH\u0002R\u001e\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u00020C8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010N\u001a\u00020O8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0016\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020n0m8F¢\u0006\u0006\u001a\u0004\bo\u0010pR(\u0010r\u001a\u0004\u0018\u00010X2\b\u0010q\u001a\u0004\u0018\u00010X8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010v¨\u0006»\u0001"}, d2 = {"Lcom/disney/id/android/Identity;", "", "diComponent", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "<init>", "(Lcom/disney/id/android/dependencyinjection/DIComponent;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "guestHolder", "Lcom/disney/id/android/core/guest/GuestHolder;", "getGuestHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/guest/GuestHolder;", "setGuestHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/guest/GuestHolder;)V", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "getSiteConfigController$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigController;", "setSiteConfigController$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigController;)V", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/CoroutineScope;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "telemetryHolder", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "getTelemetryHolder$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/TelemetryHolder;", "setTelemetryHolder$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryHolder;)V", "migrationHandler", "Lcom/disney/id/android/core/migration/MigrationHandler;", "getMigrationHandler$IdentitySDK_release", "()Lcom/disney/id/android/core/migration/MigrationHandler;", "setMigrationHandler$IdentitySDK_release", "(Lcom/disney/id/android/core/migration/MigrationHandler;)V", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release$annotations", "()V", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "_defaultOptions", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getConfigAndLoadGuest", "Lcom/disney/id/android/InitializationResult;", "coroutineScope", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "", "launchIdentity", "context", "Landroid/content/Context;", LightboxActivity.PAGE_EXTRA, "Lcom/disney/id/android/IdentityPage;", "apiEventKey", "queryParameters", "", "", "identityOptions", "buildPageUrl", "eventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/disney/id/android/core/state/IdentityEvent;", "getEventFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "value", "defaultOptions", "getDefaultOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "setDefaultOptions", "(Lcom/disney/id/android/core/configuration/IdentityOptions;)V", "getSWID", "isLoggedIn", "", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "launchIdentityFlow", "Lcom/disney/id/android/APIResult;", "Lcom/disney/id/android/model/GuestResult;", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "launchNewsletters", "Lcom/disney/id/android/model/NewslettersResult;", "promotionId", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchReauth", "launchEmailVerification", "launchInnerFlow", "T", "apiActionName", "Lcom/disney/id/android/telemetry/EventAction;", "errorLogMsg", "(Landroid/content/Context;Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/EventAction;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkLoginState", "Lcom/disney/id/android/error/IdentitySDKError;", "flow", "eventKey", "handleFlowResult", "flowResult", "Lcom/disney/id/android/bridge/FlowResult;", "getToken", "Lcom/disney/id/android/core/token/Token;", "serverUpdate", "(Lcom/disney/id/android/core/configuration/IdentityOptions;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsRefresh", "getGuest", "Lcom/disney/id/android/core/guest/Guest;", "forceRefresh", "(ZLcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestInternal", "(ZLcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAndLogMissingGuestError", "disableThrottling", "getConsentToken", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInlineNewsletters", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "campaignId", "(Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInlineNewsletters", "newsletterDetails", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAllOptedIn", "guestMarketingArray", "", "Lcom/disney/id/android/core/guest/Marketing;", "newslettersList", "Lcom/disney/id/android/model/NewsletterCampaign;", "getMarketingDetails", "Lcom/disney/id/android/model/MarketingDetail;", "loggedIn", "isOptedIn", "newsletterName", "getGuestUpdateBody", "Lcom/disney/id/android/network/UpdateGuestRequestBody;", "newsletter", "eTag", "options", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Identity {
    public static final String MAJOR_VERSION = "V5";
    public static final String SDK_VERSION = "5.0.1";
    private static final String TAG = "Identity";
    private static final MutableStateFlow<LogLevel> _logLevel;
    private static final MutableStateFlow<IdentityState> _state;
    private static final MutableSharedFlow<FlowResult> flowResult;
    private static Identity instance;
    private static LogLevel logLevel;
    private static final StateFlow<IdentityState> state;
    private final AtomicReference<IdentityOptions> _defaultOptions;

    @Inject
    public CoroutineScope defaultScope;

    @Inject
    public RegisteredDeviceHolder deviceHolder;

    @Inject
    public GuestHolder guestHolder;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public com.disney.id.android.core.migration.MigrationHandler migrationHandler;

    @Inject
    public com.disney.id.android.session.Session session;

    @Inject
    public SiteConfigController siteConfigController;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public com.disney.id.android.core.swid.SWID swid;

    @Inject
    public Telemetry telemetry;

    @Inject
    public TelemetryHolder telemetryHolder;

    @Inject
    public LocalStorage unsecureStorage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getConfigAndLoadGuest$1, reason: invalid class name */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {291}, m = "getConfigAndLoadGuest", n = {"coroutineScope", "telemetryEventKey", "deferredSiteConfigResult", "hasGuest"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getConfigAndLoadGuest(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getConsentToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0}, l = {1061}, m = "getConsentToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey"}, s = {"L$0", "L$1", "L$2"})
    static final class C00791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00791(Continuation<? super C00791> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getConsentToken(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getGuestInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0}, l = {982}, m = "getGuestInternal", n = {"telemetryEventKey", "identityOptions", "forceRefresh"}, s = {"L$0", "L$1", "Z$0"})
    static final class C00801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00801(Continuation<? super C00801> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getGuestInternal(false, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getInlineNewsletters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {1091}, m = "getInlineNewsletters", n = {"campaignId", "identityOptions", "mergedIdentityOptions", "apiEventKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C00811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00811(Continuation<? super C00811> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getInlineNewsletters(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {904}, m = "getToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey", "serverUpdate"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C00821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00821(Continuation<? super C00821> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getToken(null, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchEmailVerification$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1418}, m = "launchEmailVerification", n = {"context", "identityOptions", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "$i$f$launchInnerFlow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
    static final class C00831 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00831(Continuation<? super C00831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchEmailVerification(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchIdentityFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1418}, m = "launchIdentityFlow", n = {"context", "identityOptions", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "$i$f$launchInnerFlow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
    static final class C00841 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00841(Continuation<? super C00841> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchIdentityFlow(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchNewsletters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1418}, m = "launchNewsletters", n = {"context", "promotionId", "identityOptions", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "$i$f$launchInnerFlow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0"})
    static final class C00851 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00851(Continuation<? super C00851> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchNewsletters(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1418}, m = "launchProfile", n = {"context", "identityOptions", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "$i$f$launchInnerFlow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
    static final class C00861 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00861(Continuation<? super C00861> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchProfile(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchReauth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1418}, m = "launchReauth", n = {"context", "identityOptions", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "$i$f$launchInnerFlow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
    static final class C00871 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00871(Continuation<? super C00871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchReauth(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setInlineNewsletters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {1192, 1202}, m = "setInlineNewsletters", n = {"newsletterDetails", "identityOptions", "mergedIdentityOptions", "apiEventKey", "guestEmail", "eTag", "requestBody", "newsletterDetails", "identityOptions", "mergedIdentityOptions", "apiEventKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3"})
    static final class C00881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setInlineNewsletters(null, null, (Continuation) this);
        }
    }

    public /* synthetic */ Identity(DIComponent dIComponent, DefaultConstructorMarker defaultConstructorMarker) {
        this(dIComponent);
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    @JvmStatic
    public static final Identity shared() {
        return INSTANCE.shared();
    }

    public final Object getToken(IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        return getToken$default(this, identityOptions, false, continuation, 2, null);
    }

    public final Object getToken(Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        return getToken$default(this, null, false, continuation, 3, null);
    }

    private Identity(DIComponent dIComponent) {
        dIComponent.inject(this);
        this._defaultOptions = new AtomicReference<>(null);
    }

    public final com.disney.id.android.core.swid.SWID getSwid$IdentitySDK_release() {
        com.disney.id.android.core.swid.SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$IdentitySDK_release(com.disney.id.android.core.swid.SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final GuestHolder getGuestHolder$IdentitySDK_release() {
        GuestHolder guestHolder = this.guestHolder;
        if (guestHolder != null) {
            return guestHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHolder");
        return null;
    }

    public final void setGuestHolder$IdentitySDK_release(GuestHolder guestHolder) {
        Intrinsics.checkNotNullParameter(guestHolder, "<set-?>");
        this.guestHolder = guestHolder;
    }

    public final SiteConfigController getSiteConfigController$IdentitySDK_release() {
        SiteConfigController siteConfigController = this.siteConfigController;
        if (siteConfigController != null) {
            return siteConfigController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigController");
        return null;
    }

    public final void setSiteConfigController$IdentitySDK_release(SiteConfigController siteConfigController) {
        Intrinsics.checkNotNullParameter(siteConfigController, "<set-?>");
        this.siteConfigController = siteConfigController;
    }

    public final com.disney.id.android.session.Session getSession$IdentitySDK_release() {
        com.disney.id.android.session.Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    public final void setSession$IdentitySDK_release(com.disney.id.android.session.Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final CoroutineScope getDefaultScope$IdentitySDK_release() {
        CoroutineScope coroutineScope = this.defaultScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
        return null;
    }

    public final void setDefaultScope$IdentitySDK_release(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.defaultScope = coroutineScope;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final TelemetryHolder getTelemetryHolder$IdentitySDK_release() {
        TelemetryHolder telemetryHolder = this.telemetryHolder;
        if (telemetryHolder != null) {
            return telemetryHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetryHolder");
        return null;
    }

    public final void setTelemetryHolder$IdentitySDK_release(TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(telemetryHolder, "<set-?>");
        this.telemetryHolder = telemetryHolder;
    }

    public final com.disney.id.android.core.migration.MigrationHandler getMigrationHandler$IdentitySDK_release() {
        com.disney.id.android.core.migration.MigrationHandler migrationHandler = this.migrationHandler;
        if (migrationHandler != null) {
            return migrationHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("migrationHandler");
        return null;
    }

    public final void setMigrationHandler$IdentitySDK_release(com.disney.id.android.core.migration.MigrationHandler migrationHandler) {
        Intrinsics.checkNotNullParameter(migrationHandler, "<set-?>");
        this.migrationHandler = migrationHandler;
    }

    public final RegisteredDeviceHolder getDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.deviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceHolder");
        return null;
    }

    public final void setDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.deviceHolder = registeredDeviceHolder;
    }

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    /* JADX INFO: compiled from: Identity.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001dH\u0080@¢\u0006\u0004\b!\u0010\"J(\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/id/android/Identity$Companion;", "", "<init>", "()V", "TAG", "", "MAJOR_VERSION", "instance", "Lcom/disney/id/android/Identity;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/id/android/core/state/IdentityState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "SDK_VERSION", "value", "Lcom/disney/id/android/core/logging/LogLevel;", "logLevel", "getLogLevel", "()Lcom/disney/id/android/core/logging/LogLevel;", "setLogLevel", "(Lcom/disney/id/android/core/logging/LogLevel;)V", "_logLevel", "logLevelFlow", "getLogLevelFlow$IdentitySDK_release", "flowResult", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/id/android/bridge/FlowResult;", "setFlowResult", "", "result", "setFlowResult$IdentitySDK_release", "(Lcom/disney/id/android/bridge/FlowResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialize", "context", "Landroid/content/Context;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityConfig;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shared", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StateFlow<IdentityState> getState() {
            return Identity.state;
        }

        public final LogLevel getLogLevel() {
            return Identity.logLevel;
        }

        public final void setLogLevel(LogLevel logLevel) {
            Intrinsics.checkNotNullParameter(logLevel, "value");
            Identity.logLevel = logLevel;
            Identity._logLevel.setValue(logLevel);
        }

        public final StateFlow<LogLevel> getLogLevelFlow$IdentitySDK_release() {
            return FlowKt.asStateFlow(Identity._logLevel);
        }

        public final Object setFlowResult$IdentitySDK_release(FlowResult flowResult, Continuation<? super Unit> continuation) {
            Object objEmit = Identity.flowResult.emit(flowResult, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0258  */
        /* JADX WARN: Code duplicated, block: B:42:0x0261  */
        /* JADX WARN: Code duplicated, block: B:43:0x027e  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final Object initialize(Context context, IdentityConfig identityConfig, CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            Identity$Companion$initialize$1 identity$Companion$initialize$1;
            Context applicationContext;
            Context context2;
            CoroutineScope coroutineScope2;
            Identity identity;
            int i;
            IdentityConfig identityConfig2;
            TelemetryEventKey telemetryEventKey;
            Identity identity2;
            String str;
            String string;
            String str2;
            Context context3;
            IdentityConfig identityConfig3;
            CoroutineScope coroutineScope3;
            Context context4;
            InitializationResult initializationResult;
            com.disney.id.android.session.Session session$IdentitySDK_release;
            InitializationResult initializationResult2;
            TelemetryEventKey telemetryEventKey2;
            Identity identity3;
            if (continuation instanceof Identity$Companion$initialize$1) {
                identity$Companion$initialize$1 = (Identity$Companion$initialize$1) continuation;
                if ((identity$Companion$initialize$1.label & Integer.MIN_VALUE) != 0) {
                    identity$Companion$initialize$1.label -= Integer.MIN_VALUE;
                } else {
                    identity$Companion$initialize$1 = new Identity$Companion$initialize$1(this, continuation);
                }
            } else {
                identity$Companion$initialize$1 = new Identity$Companion$initialize$1(this, continuation);
            }
            Object obj = identity$Companion$initialize$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = identity$Companion$initialize$1.label;
            Identity identity4 = null;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                applicationContext = context.getApplicationContext();
                DIDagger dIDagger = DIDagger.INSTANCE;
                Intrinsics.checkNotNull(applicationContext);
                dIDagger.resetComponent$IdentitySDK_release(applicationContext, identityConfig, coroutineScope);
                Identity identity5 = new Identity(DIDagger.INSTANCE.getComponent$IdentitySDK_release(), identity4);
                Identity._state.setValue(IdentityState.NOT_INITIALIZED);
                Identity identity6 = Identity.instance;
                if (identity6 != null) {
                    identity6.close();
                }
                Companion companion = Identity.INSTANCE;
                Identity.instance = null;
                Identity._state.setValue(IdentityState.INITIALIZING);
                identity5.getTelemetryHolder$IdentitySDK_release().set(identity5.getTelemetry$IdentitySDK_release());
                TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity5.getTelemetry$IdentitySDK_release(), null, EventAction.API_INITIALIZE, null, null, null, false, null, 125, null);
                identity5.getSession$IdentitySDK_release().loadRegisteredDeviceFromStorage(telemetryEventKeyStartEvent$default);
                com.disney.id.android.core.migration.MigrationHandler migrationHandler$IdentitySDK_release = identity5.getMigrationHandler$IdentitySDK_release();
                identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig);
                identity$Companion$initialize$1.L$2 = coroutineScope;
                identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(applicationContext);
                identity$Companion$initialize$1.L$4 = identity5;
                identity$Companion$initialize$1.L$5 = identity5;
                identity$Companion$initialize$1.L$6 = telemetryEventKeyStartEvent$default;
                identity$Companion$initialize$1.I$0 = 0;
                identity$Companion$initialize$1.label = 1;
                if (migrationHandler$IdentitySDK_release.migrate(identity$Companion$initialize$1) != coroutine_suspended) {
                    context2 = context;
                    coroutineScope2 = coroutineScope;
                    identity = identity5;
                    i = 0;
                    identityConfig2 = identityConfig;
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    identity2 = identity;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                i = identity$Companion$initialize$1.I$0;
                telemetryEventKey = (TelemetryEventKey) identity$Companion$initialize$1.L$6;
                identity = (Identity) identity$Companion$initialize$1.L$5;
                Identity identity7 = (Identity) identity$Companion$initialize$1.L$4;
                Context context5 = (Context) identity$Companion$initialize$1.L$3;
                coroutineScope2 = (CoroutineScope) identity$Companion$initialize$1.L$2;
                identityConfig2 = (IdentityConfig) identity$Companion$initialize$1.L$1;
                context2 = (Context) identity$Companion$initialize$1.L$0;
                ResultKt.throwOnFailure(obj);
                applicationContext = context5;
                identity2 = identity7;
            } else {
                if (i2 == 2) {
                    i = identity$Companion$initialize$1.I$0;
                    String str3 = (String) identity$Companion$initialize$1.L$8;
                    str2 = (String) identity$Companion$initialize$1.L$7;
                    TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) identity$Companion$initialize$1.L$6;
                    Identity identity8 = (Identity) identity$Companion$initialize$1.L$5;
                    identity2 = (Identity) identity$Companion$initialize$1.L$4;
                    context4 = (Context) identity$Companion$initialize$1.L$3;
                    coroutineScope3 = (CoroutineScope) identity$Companion$initialize$1.L$2;
                    identityConfig3 = (IdentityConfig) identity$Companion$initialize$1.L$1;
                    context3 = (Context) identity$Companion$initialize$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str3;
                    telemetryEventKey = telemetryEventKey3;
                    identity = identity8;
                    identity4 = null;
                    initializationResult = (InitializationResult) obj;
                    session$IdentitySDK_release = identity.getSession$IdentitySDK_release();
                    identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig3);
                    identity$Companion$initialize$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope3);
                    identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(context4);
                    identity$Companion$initialize$1.L$4 = identity2;
                    identity$Companion$initialize$1.L$5 = identity;
                    identity$Companion$initialize$1.L$6 = telemetryEventKey;
                    identity$Companion$initialize$1.L$7 = SpillingKt.nullOutSpilledVariable(str2);
                    identity$Companion$initialize$1.L$8 = initializationResult;
                    identity$Companion$initialize$1.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    identity$Companion$initialize$1.I$0 = i;
                    identity$Companion$initialize$1.label = 3;
                    if (session$IdentitySDK_release.registerDevice(identity$Companion$initialize$1) != coroutine_suspended) {
                        initializationResult2 = initializationResult;
                        telemetryEventKey2 = telemetryEventKey;
                        identity3 = identity;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = identity$Companion$initialize$1.I$0;
                initializationResult2 = (InitializationResult) identity$Companion$initialize$1.L$8;
                TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) identity$Companion$initialize$1.L$6;
                identity3 = (Identity) identity$Companion$initialize$1.L$5;
                ResultKt.throwOnFailure(obj);
                telemetryEventKey2 = telemetryEventKey4;
                identity4 = null;
            }
            if (initializationResult2.getSiteConfig() != null) {
                Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                identity3.getTelemetry$IdentitySDK_release().finishEvent(telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + initializationResult2.getError() + ")", false);
                Companion companion2 = Identity.INSTANCE;
                Identity.instance = identity4;
            } else {
                Companion companion3 = Identity.INSTANCE;
                Identity.instance = identity3;
                Identity._state.setValue(IdentityState.READY);
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
            }
            return Unit.INSTANCE;
            str = (String) identity.getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.INSTALL_ID_KEY, null, String.class, telemetryEventKey);
            if (str == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = str;
            }
            identity.getTelemetry$IdentitySDK_release().getSdkInstallId().set(string);
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), Identity.TAG, "SDK Install ID: " + string, null, null, 12, null);
            if (str == null) {
                identity.getUnsecureStorage$IdentitySDK_release().put(IdentityTelemetry.INSTALL_ID_KEY, identity.getTelemetry$IdentitySDK_release().getSdkInstallId().get(), String.class, telemetryEventKey);
                Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, EventAction.LOG_INSTALL, null, null, null, true, null, 93, null);
            }
            identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig2);
            identity$Companion$initialize$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
            identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(applicationContext);
            identity$Companion$initialize$1.L$4 = identity2;
            identity$Companion$initialize$1.L$5 = identity;
            identity$Companion$initialize$1.L$6 = telemetryEventKey;
            identity$Companion$initialize$1.L$7 = SpillingKt.nullOutSpilledVariable(string);
            identity$Companion$initialize$1.L$8 = SpillingKt.nullOutSpilledVariable(str);
            identity$Companion$initialize$1.I$0 = i;
            identity$Companion$initialize$1.label = 2;
            Object configAndLoadGuest = identity.getConfigAndLoadGuest(coroutineScope2, telemetryEventKey, identity$Companion$initialize$1);
            if (configAndLoadGuest != coroutine_suspended) {
                str2 = string;
                context3 = context2;
                identityConfig3 = identityConfig2;
                coroutineScope3 = coroutineScope2;
                context4 = applicationContext;
                obj = configAndLoadGuest;
                initializationResult = (InitializationResult) obj;
                session$IdentitySDK_release = identity.getSession$IdentitySDK_release();
                identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig3);
                identity$Companion$initialize$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope3);
                identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(context4);
                identity$Companion$initialize$1.L$4 = identity2;
                identity$Companion$initialize$1.L$5 = identity;
                identity$Companion$initialize$1.L$6 = telemetryEventKey;
                identity$Companion$initialize$1.L$7 = SpillingKt.nullOutSpilledVariable(str2);
                identity$Companion$initialize$1.L$8 = initializationResult;
                identity$Companion$initialize$1.L$9 = SpillingKt.nullOutSpilledVariable(str);
                identity$Companion$initialize$1.I$0 = i;
                identity$Companion$initialize$1.label = 3;
                if (session$IdentitySDK_release.registerDevice(identity$Companion$initialize$1) != coroutine_suspended) {
                    initializationResult2 = initializationResult;
                    telemetryEventKey2 = telemetryEventKey;
                    identity3 = identity;
                    if (initializationResult2.getSiteConfig() != null) {
                        Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                        identity3.getTelemetry$IdentitySDK_release().finishEvent(telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + initializationResult2.getError() + ")", false);
                        Companion companion4 = Identity.INSTANCE;
                        Identity.instance = identity4;
                    } else {
                        Companion companion5 = Identity.INSTANCE;
                        Identity.instance = identity3;
                        Identity._state.setValue(IdentityState.READY);
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        public static /* synthetic */ Object initialize$default(Companion companion, Context context, IdentityConfig identityConfig, CoroutineScope coroutineScope, Continuation continuation, int i, Object obj) {
            if ((i & 4) != 0) {
                coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(JobKt.Job$default((Job) null, 1, (Object) null)));
            }
            return companion.initialize(context, identityConfig, coroutineScope, continuation);
        }

        @JvmStatic
        public final Identity shared() throws com.disney.id.android.model.NotInitialized {
            if (getState().getValue() == IdentityState.READY) {
                Identity identity = Identity.instance;
                if (identity != null) {
                    return identity;
                }
                throw new com.disney.id.android.model.NotInitialized("SDK has not been initialized yet. No Instance");
            }
            throw new com.disney.id.android.model.NotInitialized("SDK has not been initialized yet. No Instance");
        }
    }

    static {
        MutableStateFlow<IdentityState> MutableStateFlow = StateFlowKt.MutableStateFlow(IdentityState.NOT_INITIALIZED);
        _state = MutableStateFlow;
        state = FlowKt.asStateFlow(MutableStateFlow);
        LogLevel default_log_level = Stumper.INSTANCE.getDEFAULT_LOG_LEVEL();
        logLevel = default_log_level;
        _logLevel = StateFlowKt.MutableStateFlow(default_log_level);
        flowResult = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getConfigAndLoadGuest(CoroutineScope coroutineScope, TelemetryEventKey telemetryEventKey, Continuation<? super InitializationResult> continuation) {
        AnonymousClass1 anonymousClass1;
        CoroutineScope coroutineScope2;
        boolean z;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.token.Token token;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope2 = coroutineScope;
            Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1(this, telemetryEventKey, null), 3, (Object) null);
            boolean zLoadGuestFromStorage = getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey);
            anonymousClass1.L$0 = coroutineScope2;
            anonymousClass1.L$1 = telemetryEventKey;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            anonymousClass1.Z$0 = zLoadGuestFromStorage;
            anonymousClass1.label = 1;
            Object objAwait = deferredAsync$default.await(anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objAwait;
            z = zLoadGuestFromStorage;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass1.Z$0;
            telemetryEventKey = (TelemetryEventKey) anonymousClass1.L$1;
            CoroutineScope coroutineScope3 = (CoroutineScope) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            coroutineScope2 = coroutineScope3;
        }
        SiteConfigResult siteConfigResult = (SiteConfigResult) obj;
        if (z && (guest = getGuestHolder$IdentitySDK_release().get()) != null && (token = guest.getToken()) != null && needsRefresh(token)) {
            BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new Identity$getConfigAndLoadGuest$2$1(this, telemetryEventKey, null), 3, (Object) null);
        }
        return siteConfigResult.getSiteConfig() != null ? new InitializationResult(siteConfigResult.getSiteConfig(), null) : new InitializationResult(null, siteConfigResult.getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close() {
        Job.DefaultImpls.cancel$default(getStumper$IdentitySDK_release().getLogObserver(), (CancellationException) null, 1, (Object) null);
        getTelemetry$IdentitySDK_release().close();
        getSession$IdentitySDK_release().close();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void launchIdentity$default(Identity identity, Context context, IdentityPage identityPage, TelemetryEventKey telemetryEventKey, Map map, IdentityOptions identityOptions, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 16) != 0) {
            identityOptions = null;
        }
        identity.launchIdentity(context, identityPage, telemetryEventKey, map, identityOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void launchIdentity(Context context, IdentityPage page, TelemetryEventKey apiEventKey, Map<String, String> queryParameters, IdentityOptions identityOptions) throws NoWhenBranchMatchedException {
        EventAction eventAction;
        String str;
        int iIntValue;
        Integer overrideActivityFlagValue;
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        if (page instanceof IdentityPage.EmailVerification) {
            eventAction = EventAction.EVENT_LAUNCH_EMAIL_VERIFICATION;
            str = "email-verification";
        } else if (page instanceof IdentityPage.IdentityFlow) {
            eventAction = EventAction.EVENT_LAUNCH_IDENTITYFLOW;
            str = BridgeResult.LOGIN;
        } else if (page instanceof IdentityPage.Newsletters) {
            eventAction = EventAction.EVENT_LAUNCH_NEWSLETTERS;
            str = BridgeResult.NEWSLETTERS;
        } else if (page instanceof IdentityPage.Profile) {
            eventAction = EventAction.EVENT_LAUNCH_PROFILE;
            str = "profile";
        } else {
            if (!(page instanceof IdentityPage.Reauth)) {
                throw new NoWhenBranchMatchedException();
            }
            eventAction = EventAction.EVENT_LAUNCH_REAUTH;
            str = BridgeResult.REAUTH;
        }
        String str2 = str;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), apiEventKey.getConversationId(), eventAction, null, null, null, false, identityOptions, 60, null);
        boolean z = gsonCreateStandardGson$default instanceof Gson;
        String json = !z ? gsonCreateStandardGson$default.toJson(apiEventKey) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, apiEventKey);
        String json2 = !z ? gsonCreateStandardGson$default.toJson(telemetryEventKeyStartEvent$default) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, telemetryEventKeyStartEvent$default);
        String strBuildPageUrl = buildPageUrl(page, queryParameters);
        if (identityOptions != null && (overrideActivityFlagValue = identityOptions.getOverrideActivityFlagValue()) != null) {
            Integer num = overrideActivityFlagValue;
            int iIntValue2 = num.intValue();
            String activityFlags = IntegerExtensionsKt.toActivityFlags(iIntValue2);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "added activity flags " + activityFlags, null, null, 12, null);
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey, null, null, "overrideActivityFlags(" + iIntValue2 + "), flagNames(" + activityFlags + ")", 6, null);
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "overrideActivityFlags(" + iIntValue2 + "), flagNames(" + activityFlags + ")", 6, null);
            iIntValue = num.intValue();
        } else {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "activity flag new task", null, null, 12, null);
            iIntValue = 268435456;
        }
        Intent intent = new Intent(context, (Class<?>) IdentityActivity.class);
        intent.setFlags(iIntValue);
        intent.setPackage(context.getPackageName());
        if (identityOptions != null) {
            Gson gsonCreateStandardGson$default2 = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            intent.putExtra(IdentityActivity.OPTIONAL_CONFIGS, !(gsonCreateStandardGson$default2 instanceof Gson) ? gsonCreateStandardGson$default2.toJson(identityOptions) : GsonInstrumentation.toJson(gsonCreateStandardGson$default2, identityOptions));
        }
        intent.putExtra(IdentityActivity.PAGE_URL, strBuildPageUrl);
        intent.putExtra(IdentityActivity.API_EVENT_KEY_EXTRA, json);
        intent.putExtra(IdentityActivity.LAUNCH_EVENT_KEY_EXTRA, json2);
        intent.putExtra(IdentityActivity.FLOW_KEY, str2);
        RegisteredDevice registeredDevice = getDeviceHolder$IdentitySDK_release().get();
        if (registeredDevice != null) {
            intent.putExtra(IdentityActivity.DEVICE_ID_KEY, registeredDevice.getDeviceId());
            intent.putExtra(IdentityActivity.DEVICE_GRANT_KEY, registeredDevice.getAssertion());
        }
        context.startActivity(intent);
    }

    private final String buildPageUrl(IdentityPage page, Map<String, String> queryParameters) {
        String detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        if (detectedCountry == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing detected country", null, null, 12, null);
            detectedCountry = "US";
        }
        if (page instanceof IdentityPage.IdentityFlow) {
            detectedCountry = detectedCountry.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(detectedCountry, "toLowerCase(...)");
        }
        String strUiURL$default = com.disney.id.android.core.configuration.EnvironmentConfiguration.Companion.uiURL$default(com.disney.id.android.core.configuration.EnvironmentConfiguration.INSTANCE, getIdentityConfig$IdentitySDK_release().getEnvironment(), getIdentityConfig$IdentitySDK_release().getLanguage(), detectedCountry, getIdentityConfig$IdentitySDK_release().getClientId(), null, 16, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("flow", page.getFlow());
        linkedHashMap.putAll(queryParameters);
        String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap.entrySet(), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.Identity$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Identity.buildPageUrl$lambda$7((Map.Entry) obj);
            }
        }, 30, (Object) null);
        return strJoinToString$default.length() > 0 ? strUiURL$default + "?" + strJoinToString$default : strUiURL$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildPageUrl$lambda$7(Map.Entry entry) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(entry, "it");
        return URLEncoder.encode((String) entry.getKey(), Key.STRING_CHARSET_NAME) + "=" + URLEncoder.encode((String) entry.getValue(), Key.STRING_CHARSET_NAME);
    }

    public final SharedFlow<IdentityEvent> getEventFlow() {
        return getSession$IdentitySDK_release().getEventFlow();
    }

    public final IdentityOptions getDefaultOptions() {
        return this._defaultOptions.get();
    }

    public final void setDefaultOptions(IdentityOptions identityOptions) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "defaultOptions: " + identityOptions, LogCategory.DEFAULT, null, 8, null);
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        EventAction eventAction = EventAction.API_SET_DEFAULT_OPTIONS;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("isNull(%s)", Arrays.copyOf(new Object[]{identityOptions != null ? "false" : "true"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, str, null, null, true, null, 89, null);
        this._defaultOptions.set(identityOptions);
    }

    public final String getSWID() {
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_SWID, null, null, null, true, null, 93, null);
        String str = getSwid$IdentitySDK_release().get();
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SWID: " + str, LogCategory.UI, null, 8, null);
        return str;
    }

    public final boolean isLoggedIn() {
        boolean zIsLoggedIn = getSession$IdentitySDK_release().isLoggedIn();
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_IS_LOGGED_IN, "loggedin(" + zIsLoggedIn + ")", null, null, true, null, 89, null);
        return zIsLoggedIn;
    }

    public static /* synthetic */ void logout$default(Identity identity, IdentityOptions identityOptions, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        identity.logout(identityOptions);
    }

    public final void logout(IdentityOptions identityOptions) {
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptionsMerge$IdentitySDK_release = defaultOptions != null ? defaultOptions.merge$IdentitySDK_release(identityOptions) : null;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_LOGOUT, null, null, null, false, identityOptionsMerge$IdentitySDK_release == null ? identityOptions : identityOptionsMerge$IdentitySDK_release, 61, null);
        com.disney.id.android.session.Session.logout$default(getSession$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, 2, null);
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
    }

    public static /* synthetic */ Object launchIdentityFlow$default(Identity identity, Context context, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.launchIdentityFlow(context, identityOptions, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object launchIdentityFlow(Context context, IdentityOptions identityOptions, Continuation<? super APIResult<GuestResult>> continuation) throws NoWhenBranchMatchedException {
        C00841 c00841;
        TelemetryEventKey telemetryEventKey;
        com.disney.id.android.core.guest.Profile profile;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str;
        Identity identity = this;
        if (continuation instanceof C00841) {
            c00841 = (C00841) continuation;
            if ((c00841.label & Integer.MIN_VALUE) != 0) {
                c00841.label -= Integer.MIN_VALUE;
            } else {
                c00841 = identity.new C00841(continuation);
            }
        } else {
            c00841 = identity.new C00841(continuation);
        }
        C00841 c00842 = c00841;
        Object objFirst = c00842.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00842.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            IdentityPage identityPage = IdentityPage.IdentityFlow.INSTANCE;
            EventAction eventAction = EventAction.API_LAUNCH_IDENTITYFLOW;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Launching Identity Flow", null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions2, 61, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            if (identityPage instanceof IdentityPage.Newsletters) {
                com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
                com.disney.id.android.core.guest.Guest guest = identity.getGuestHolder$IdentitySDK_release().get();
                com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile2 = guest.getProfile()) == null) ? null : profile2.getAgeBand());
                IdentityPage.Newsletters newsletters = (IdentityPage.Newsletters) identityPage;
                if (newsletters.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters.getPromotionId())) {
                    System.out.println((Object) ("newsletters: " + ageBandFromString));
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                    String str2 = newsletters.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str2, false, 16, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str2));
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                linkedHashMap.put("promotionId", newsletters.getPromotionId());
            } else {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                if (identityPage instanceof IdentityPage.EmailVerification) {
                    com.disney.id.android.core.guest.Guest guest2 = identity.getGuestHolder$IdentitySDK_release().get();
                    if (guest2 == null || (profile = guest2.getProfile()) == null) {
                        Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, 16, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                    }
                    if (Intrinsics.areEqual(profile.getEmailVerified(), Boxing.boxBoolean(true))) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                        return new APIResult(new GuestResult(guest2.exposedCopy$IdentitySDK_release(), false), null);
                    }
                    if (Intrinsics.areEqual(profile.getAgeBand(), "CHILD")) {
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, 24, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                    }
                }
            }
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            }
            IdentityOptions identityOptions3 = identityOptions2;
            TelemetryEventKey telemetryEventKey3 = telemetryEventKey;
            identity.launchIdentity(context, identityPage, telemetryEventKey3, linkedHashMap, identityOptions3);
            Flow flow = flowResult;
            c00842.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c00842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00842.L$2 = SpillingKt.nullOutSpilledVariable(identity);
            c00842.L$3 = SpillingKt.nullOutSpilledVariable(context);
            c00842.L$4 = SpillingKt.nullOutSpilledVariable(identityPage);
            c00842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00842.L$7 = SpillingKt.nullOutSpilledVariable("Launching Identity Flow");
            c00842.L$8 = telemetryEventKey3;
            c00842.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00842.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00842.L$11 = identity;
            c00842.I$0 = 0;
            c00842.label = 1;
            objFirst = FlowKt.first(flow, c00842);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKey3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c00842.I$0;
            identity = (Identity) c00842.L$11;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00842.L$8;
            ResultKt.throwOnFailure(objFirst);
            telemetryEventKey2 = telemetryEventKey4;
        }
        FlowResult flowResult2 = (FlowResult) objFirst;
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
            com.disney.id.android.core.guest.Guest guest3 = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str = BridgeResult.REGISTER_FAILURE;
            } else {
                str = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
            Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            if (newsletters2 != null) {
                return new APIResult((GuestResult) newsletters2, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.GuestResult");
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    public static /* synthetic */ Object launchProfile$default(Identity identity, Context context, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.launchProfile(context, identityOptions, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object launchProfile(Context context, IdentityOptions identityOptions, Continuation<? super APIResult<GuestResult>> continuation) throws NoWhenBranchMatchedException {
        C00861 c00861;
        TelemetryEventKey telemetryEventKey;
        com.disney.id.android.core.guest.Profile profile;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str;
        Identity identity = this;
        if (continuation instanceof C00861) {
            c00861 = (C00861) continuation;
            if ((c00861.label & Integer.MIN_VALUE) != 0) {
                c00861.label -= Integer.MIN_VALUE;
            } else {
                c00861 = identity.new C00861(continuation);
            }
        } else {
            c00861 = identity.new C00861(continuation);
        }
        C00861 c00862 = c00861;
        Object objFirst = c00862.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00862.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            IdentityPage identityPage = IdentityPage.Profile.INSTANCE;
            EventAction eventAction = EventAction.API_LAUNCH_PROFILE;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Launching Profile", null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions2, 61, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            if (identityPage instanceof IdentityPage.Newsletters) {
                com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
                com.disney.id.android.core.guest.Guest guest = identity.getGuestHolder$IdentitySDK_release().get();
                com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile2 = guest.getProfile()) == null) ? null : profile2.getAgeBand());
                IdentityPage.Newsletters newsletters = (IdentityPage.Newsletters) identityPage;
                if (newsletters.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters.getPromotionId())) {
                    System.out.println((Object) ("newsletters: " + ageBandFromString));
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                    String str2 = newsletters.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str2, false, 16, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str2));
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                linkedHashMap.put("promotionId", newsletters.getPromotionId());
            } else {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                if (identityPage instanceof IdentityPage.EmailVerification) {
                    com.disney.id.android.core.guest.Guest guest2 = identity.getGuestHolder$IdentitySDK_release().get();
                    if (guest2 == null || (profile = guest2.getProfile()) == null) {
                        Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, 16, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                    }
                    if (Intrinsics.areEqual(profile.getEmailVerified(), Boxing.boxBoolean(true))) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                        return new APIResult(new GuestResult(guest2.exposedCopy$IdentitySDK_release(), false), null);
                    }
                    if (Intrinsics.areEqual(profile.getAgeBand(), "CHILD")) {
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, 24, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                    }
                }
            }
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            }
            IdentityOptions identityOptions3 = identityOptions2;
            TelemetryEventKey telemetryEventKey3 = telemetryEventKey;
            identity.launchIdentity(context, identityPage, telemetryEventKey3, linkedHashMap, identityOptions3);
            Flow flow = flowResult;
            c00862.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c00862.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00862.L$2 = SpillingKt.nullOutSpilledVariable(identity);
            c00862.L$3 = SpillingKt.nullOutSpilledVariable(context);
            c00862.L$4 = SpillingKt.nullOutSpilledVariable(identityPage);
            c00862.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00862.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00862.L$7 = SpillingKt.nullOutSpilledVariable("Launching Profile");
            c00862.L$8 = telemetryEventKey3;
            c00862.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00862.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00862.L$11 = identity;
            c00862.I$0 = 0;
            c00862.label = 1;
            objFirst = FlowKt.first(flow, c00862);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKey3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c00862.I$0;
            identity = (Identity) c00862.L$11;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00862.L$8;
            ResultKt.throwOnFailure(objFirst);
            telemetryEventKey2 = telemetryEventKey4;
        }
        FlowResult flowResult2 = (FlowResult) objFirst;
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
            com.disney.id.android.core.guest.Guest guest3 = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str = BridgeResult.REGISTER_FAILURE;
            } else {
                str = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
            Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            if (newsletters2 != null) {
                return new APIResult((GuestResult) newsletters2, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.GuestResult");
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    public static /* synthetic */ Object launchNewsletters$default(Identity identity, Context context, String str, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return identity.launchNewsletters(context, str, identityOptions, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object launchNewsletters(Context context, String str, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.model.NewslettersResult>> continuation) throws NoWhenBranchMatchedException {
        C00851 c00851;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str2;
        Identity identity = this;
        if (continuation instanceof C00851) {
            c00851 = (C00851) continuation;
            if ((c00851.label & Integer.MIN_VALUE) != 0) {
                c00851.label -= Integer.MIN_VALUE;
            } else {
                c00851 = identity.new C00851(continuation);
            }
        } else {
            c00851 = identity.new C00851(continuation);
        }
        C00851 c00852 = c00851;
        Object objFirst = c00852.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00852.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            IdentityPage.Newsletters newsletters = new IdentityPage.Newsletters(str);
            EventAction eventAction = EventAction.API_LAUNCH_NEWSLETTERS;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Launching Newsletters", null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions2, 61, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(newsletters, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
            com.disney.id.android.core.guest.Guest guest = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand());
            IdentityPage.Newsletters newsletters2 = newsletters;
            if (newsletters2.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters2.getPromotionId())) {
                System.out.println((Object) ("newsletters: " + ageBandFromString));
                Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                String str3 = newsletters2.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str3, false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str3));
            }
            linkedHashMap.put("promotionId", newsletters2.getPromotionId());
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            }
            IdentityOptions identityOptions3 = identityOptions2;
            identity.launchIdentity(context, newsletters, telemetryEventKeyStartEvent$default, linkedHashMap, identityOptions3);
            Flow flow = flowResult;
            c00852.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c00852.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c00852.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00852.L$3 = SpillingKt.nullOutSpilledVariable(identity);
            c00852.L$4 = SpillingKt.nullOutSpilledVariable(context);
            c00852.L$5 = SpillingKt.nullOutSpilledVariable(newsletters);
            c00852.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00852.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00852.L$8 = SpillingKt.nullOutSpilledVariable("Launching Newsletters");
            c00852.L$9 = telemetryEventKeyStartEvent$default;
            c00852.L$10 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00852.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00852.L$12 = identity;
            c00852.I$0 = 0;
            c00852.label = 1;
            objFirst = FlowKt.first(flow, c00852);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c00852.I$0;
            identity = (Identity) c00852.L$12;
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00852.L$9;
            ResultKt.throwOnFailure(objFirst);
            telemetryEventKey = telemetryEventKey2;
        }
        FlowResult flowResult2 = (FlowResult) objFirst;
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey);
            com.disney.id.android.core.guest.Guest guest2 = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest2 != null ? guest2.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str2 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str2 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str2 = BridgeResult.REGISTER_FAILURE;
            } else {
                str2 = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
            com.disney.id.android.model.NewslettersResult newsletters3 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            if (newsletters3 != null) {
                return new APIResult(newsletters3, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.NewslettersResult");
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    public static /* synthetic */ Object launchReauth$default(Identity identity, Context context, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.launchReauth(context, identityOptions, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object launchReauth(Context context, IdentityOptions identityOptions, Continuation<? super APIResult<GuestResult>> continuation) throws NoWhenBranchMatchedException {
        C00871 c00871;
        TelemetryEventKey telemetryEventKey;
        com.disney.id.android.core.guest.Profile profile;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str;
        Identity identity = this;
        if (continuation instanceof C00871) {
            c00871 = (C00871) continuation;
            if ((c00871.label & Integer.MIN_VALUE) != 0) {
                c00871.label -= Integer.MIN_VALUE;
            } else {
                c00871 = identity.new C00871(continuation);
            }
        } else {
            c00871 = identity.new C00871(continuation);
        }
        C00871 c00872 = c00871;
        Object objFirst = c00872.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00872.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            IdentityPage identityPage = IdentityPage.Reauth.INSTANCE;
            EventAction eventAction = EventAction.API_LAUNCH_REAUTH;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Launching Reauth", null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions2, 61, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            if (identityPage instanceof IdentityPage.Newsletters) {
                com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
                com.disney.id.android.core.guest.Guest guest = identity.getGuestHolder$IdentitySDK_release().get();
                com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile2 = guest.getProfile()) == null) ? null : profile2.getAgeBand());
                IdentityPage.Newsletters newsletters = (IdentityPage.Newsletters) identityPage;
                if (newsletters.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters.getPromotionId())) {
                    System.out.println((Object) ("newsletters: " + ageBandFromString));
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                    String str2 = newsletters.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str2, false, 16, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str2));
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                linkedHashMap.put("promotionId", newsletters.getPromotionId());
            } else {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                if (identityPage instanceof IdentityPage.EmailVerification) {
                    com.disney.id.android.core.guest.Guest guest2 = identity.getGuestHolder$IdentitySDK_release().get();
                    if (guest2 == null || (profile = guest2.getProfile()) == null) {
                        Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, 16, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                    }
                    if (Intrinsics.areEqual(profile.getEmailVerified(), Boxing.boxBoolean(true))) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                        return new APIResult(new GuestResult(guest2.exposedCopy$IdentitySDK_release(), false), null);
                    }
                    if (Intrinsics.areEqual(profile.getAgeBand(), "CHILD")) {
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, 24, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                    }
                }
            }
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            }
            IdentityOptions identityOptions3 = identityOptions2;
            TelemetryEventKey telemetryEventKey3 = telemetryEventKey;
            identity.launchIdentity(context, identityPage, telemetryEventKey3, linkedHashMap, identityOptions3);
            Flow flow = flowResult;
            c00872.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c00872.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00872.L$2 = SpillingKt.nullOutSpilledVariable(identity);
            c00872.L$3 = SpillingKt.nullOutSpilledVariable(context);
            c00872.L$4 = SpillingKt.nullOutSpilledVariable(identityPage);
            c00872.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00872.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00872.L$7 = SpillingKt.nullOutSpilledVariable("Launching Reauth");
            c00872.L$8 = telemetryEventKey3;
            c00872.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00872.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00872.L$11 = identity;
            c00872.I$0 = 0;
            c00872.label = 1;
            objFirst = FlowKt.first(flow, c00872);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKey3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c00872.I$0;
            identity = (Identity) c00872.L$11;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00872.L$8;
            ResultKt.throwOnFailure(objFirst);
            telemetryEventKey2 = telemetryEventKey4;
        }
        FlowResult flowResult2 = (FlowResult) objFirst;
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
            com.disney.id.android.core.guest.Guest guest3 = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str = BridgeResult.REGISTER_FAILURE;
            } else {
                str = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
            Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            if (newsletters2 != null) {
                return new APIResult((GuestResult) newsletters2, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.GuestResult");
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    public static /* synthetic */ Object launchEmailVerification$default(Identity identity, Context context, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.launchEmailVerification(context, identityOptions, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object launchEmailVerification(Context context, IdentityOptions identityOptions, Continuation<? super APIResult<GuestResult>> continuation) throws NoWhenBranchMatchedException {
        C00831 c00831;
        TelemetryEventKey telemetryEventKey;
        com.disney.id.android.core.guest.Profile profile;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str;
        Identity identity = this;
        if (continuation instanceof C00831) {
            c00831 = (C00831) continuation;
            if ((c00831.label & Integer.MIN_VALUE) != 0) {
                c00831.label -= Integer.MIN_VALUE;
            } else {
                c00831 = identity.new C00831(continuation);
            }
        } else {
            c00831 = identity.new C00831(continuation);
        }
        C00831 c00832 = c00831;
        Object objFirst = c00832.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00832.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            IdentityPage identityPage = IdentityPage.EmailVerification.INSTANCE;
            EventAction eventAction = EventAction.API_LAUNCH_EMAIL_VERIFICATION;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Launching Email Verification", null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions2, 61, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            if (identityPage instanceof IdentityPage.Newsletters) {
                com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
                com.disney.id.android.core.guest.Guest guest = identity.getGuestHolder$IdentitySDK_release().get();
                com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile2 = guest.getProfile()) == null) ? null : profile2.getAgeBand());
                IdentityPage.Newsletters newsletters = (IdentityPage.Newsletters) identityPage;
                if (newsletters.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters.getPromotionId())) {
                    System.out.println((Object) ("newsletters: " + ageBandFromString));
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                    String str2 = newsletters.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str2, false, 16, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str2));
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                linkedHashMap.put("promotionId", newsletters.getPromotionId());
            } else {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                if (identityPage instanceof IdentityPage.EmailVerification) {
                    com.disney.id.android.core.guest.Guest guest2 = identity.getGuestHolder$IdentitySDK_release().get();
                    if (guest2 == null || (profile = guest2.getProfile()) == null) {
                        Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, 16, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                    }
                    if (Intrinsics.areEqual(profile.getEmailVerified(), Boxing.boxBoolean(true))) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                        return new APIResult(new GuestResult(guest2.exposedCopy$IdentitySDK_release(), false), null);
                    }
                    if (Intrinsics.areEqual(profile.getAgeBand(), "CHILD")) {
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, 24, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                    }
                }
            }
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            }
            IdentityOptions identityOptions3 = identityOptions2;
            TelemetryEventKey telemetryEventKey3 = telemetryEventKey;
            identity.launchIdentity(context, identityPage, telemetryEventKey3, linkedHashMap, identityOptions3);
            Flow flow = flowResult;
            c00832.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c00832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00832.L$2 = SpillingKt.nullOutSpilledVariable(identity);
            c00832.L$3 = SpillingKt.nullOutSpilledVariable(context);
            c00832.L$4 = SpillingKt.nullOutSpilledVariable(identityPage);
            c00832.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00832.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00832.L$7 = SpillingKt.nullOutSpilledVariable("Launching Email Verification");
            c00832.L$8 = telemetryEventKey3;
            c00832.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00832.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00832.L$11 = identity;
            c00832.I$0 = 0;
            c00832.label = 1;
            objFirst = FlowKt.first(flow, c00832);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKey3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c00832.I$0;
            identity = (Identity) c00832.L$11;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00832.L$8;
            ResultKt.throwOnFailure(objFirst);
            telemetryEventKey2 = telemetryEventKey4;
        }
        FlowResult flowResult2 = (FlowResult) objFirst;
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
            com.disney.id.android.core.guest.Guest guest3 = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str = BridgeResult.REGISTER_FAILURE;
            } else {
                str = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
            Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            if (newsletters2 != null) {
                return new APIResult((GuestResult) newsletters2, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.GuestResult");
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey2, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ Object launchInnerFlow$default(Identity identity, Context context, IdentityPage identityPage, EventAction eventAction, IdentityOptions identityOptions, String str, Continuation continuation, int i, Object obj) throws NoWhenBranchMatchedException {
        com.disney.id.android.core.guest.Profile profile;
        String str2;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        IdentityOptions identityOptions2 = (i & 8) != 0 ? null : identityOptions;
        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, (i & 16) != 0 ? "" : str, null, null, 12, null);
        IdentityOptions defaultOptions = identity.getDefaultOptions();
        IdentityOptions identityOptions3 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions2)) == null) ? identityOptions2 : identityOptionsMerge$IdentitySDK_release;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions3, 61, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
        if (identitySDKErrorCheckLoginState != null) {
            return new APIResult(null, identitySDKErrorCheckLoginState);
        }
        if (identityPage instanceof IdentityPage.Newsletters) {
            com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
            com.disney.id.android.core.guest.Guest guest = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile2 = guest.getProfile()) == null) ? null : profile2.getAgeBand());
            IdentityPage.Newsletters newsletters = (IdentityPage.Newsletters) identityPage;
            if (newsletters.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters.getPromotionId())) {
                System.out.println((Object) ("newsletters: " + ageBandFromString));
                Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                String str3 = newsletters.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str3, false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str3));
            }
            linkedHashMap.put("promotionId", newsletters.getPromotionId());
        } else if (identityPage instanceof IdentityPage.EmailVerification) {
            com.disney.id.android.core.guest.Guest guest2 = identity.getGuestHolder$IdentitySDK_release().get();
            if (guest2 == null || (profile = guest2.getProfile()) == null) {
                Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
            }
            if (Intrinsics.areEqual(profile.getEmailVerified(), true)) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
                GuestResult guestResult = new GuestResult(guest2.exposedCopy$IdentitySDK_release(), false);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult, null);
            }
            if (Intrinsics.areEqual(profile.getAgeBand(), "CHILD")) {
                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, 24, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
            }
        }
        if (identityOptions3 != null && (displayOptions = identityOptions3.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
            linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        identity.launchIdentity(context, identityPage, telemetryEventKeyStartEvent$default, linkedHashMap, identityOptions3);
        FlowResult flowResult2 = (FlowResult) FlowKt.first(flowResult, continuation);
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKeyStartEvent$default);
            com.disney.id.android.core.guest.Guest guest3 = identity.getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
                GuestResult guestResult2 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult2, null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str2 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str2 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str2 = BridgeResult.REGISTER_FAILURE;
            } else {
                str2 = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
            com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            Intrinsics.reifiedOperationMarker(1, "T");
            return new APIResult(newsletters2, null);
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final /* synthetic */ <T> Object launchInnerFlow(Context context, IdentityPage identityPage, EventAction eventAction, IdentityOptions identityOptions, String str, Continuation<? super APIResult<T>> continuation) throws NoWhenBranchMatchedException {
        com.disney.id.android.core.guest.Profile profile;
        String str2;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, str, null, null, 12, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, eventAction, null, null, null, false, identityOptions2, 61, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
        if (identitySDKErrorCheckLoginState != null) {
            return new APIResult(null, identitySDKErrorCheckLoginState);
        }
        if (identityPage instanceof IdentityPage.Newsletters) {
            com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
            com.disney.id.android.core.guest.Guest guest = getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.model.AgeBand ageBandFromString = companion.fromString((guest == null || (profile2 = guest.getProfile()) == null) ? null : profile2.getAgeBand());
            IdentityPage.Newsletters newsletters = (IdentityPage.Newsletters) identityPage;
            if (newsletters.getPromotionId().length() == 0 || !getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBandFromString, newsletters.getPromotionId())) {
                System.out.println((Object) ("newsletters: " + ageBandFromString));
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
                String str3 = newsletters.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str3, false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str3));
            }
            linkedHashMap.put("promotionId", newsletters.getPromotionId());
        } else if (identityPage instanceof IdentityPage.EmailVerification) {
            com.disney.id.android.core.guest.Guest guest2 = getGuestHolder$IdentitySDK_release().get();
            if (guest2 == null || (profile = guest2.getProfile()) == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
            }
            if (Intrinsics.areEqual(profile.getEmailVerified(), true)) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
                GuestResult guestResult = new GuestResult(guest2.exposedCopy$IdentitySDK_release(), false);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult, null);
            }
            if (Intrinsics.areEqual(profile.getAgeBand(), "CHILD")) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, 24, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
            }
        }
        if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
            linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        launchIdentity(context, identityPage, telemetryEventKeyStartEvent$default, linkedHashMap, identityOptions2);
        FlowResult flowResult2 = (FlowResult) FlowKt.first(flowResult, continuation);
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKeyStartEvent$default);
            com.disney.id.android.core.guest.Guest guest3 = getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
                GuestResult guestResult2 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult2, null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str2 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str2 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str2 = BridgeResult.REGISTER_FAILURE;
            } else {
                str2 = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
            com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            Intrinsics.reifiedOperationMarker(1, "T");
            return new APIResult(newsletters2, null);
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    static /* synthetic */ IdentitySDKError checkLoginState$default(Identity identity, IdentityPage identityPage, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return identity.checkLoginState(identityPage, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdentitySDKError checkLoginState(IdentityPage flow, TelemetryEventKey eventKey) {
        boolean zIsLoggedIn = getSession$IdentitySDK_release().isLoggedIn();
        if (zIsLoggedIn && flow.getLoggedInRequirement() == LoggedInRequirement.NOT_LOGGED_IN) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, flow.getFlow() + " already logged in", null, null, 12, null);
            if (eventKey != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_ALREADY_LOGGED_IN, null, false, 24, null);
            }
            return new IdentitySDKError(IdentitySDKErrorCode.ALREADY_LOGGED_IN, "Attempted " + flow.getFlow() + " while already logged in.");
        }
        if (zIsLoggedIn || flow.getLoggedInRequirement() != LoggedInRequirement.LOGGED_IN) {
            return null;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, flow.getFlow() + " not logged in", null, null, 12, null);
        if (eventKey != null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, 24, null);
        }
        return new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Attempted " + flow.getFlow() + " while not logged in.");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final /* synthetic */ <T> APIResult<T> handleFlowResult(FlowResult flowResult2, TelemetryEventKey eventKey) throws NoWhenBranchMatchedException {
        String str;
        if ((flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            getSession$IdentitySDK_release().loadGuestFromStorage(eventKey);
            com.disney.id.android.core.guest.Guest guest = getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest != null ? guest.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, null, null, null, false, 30, null);
                GuestResult guestResult = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult<>(guestResult, null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str = BridgeResult.REGISTER_FAILURE;
            } else {
                str = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str + ")", false, 16, null);
            return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, null, null, null, false, 30, null);
            com.disney.id.android.model.NewslettersResult newsletters = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
            Intrinsics.reifiedOperationMarker(1, "T");
            return new APIResult<>(newsletters, null);
        }
        if (flowResult2 instanceof FlowResult.UserCancelled) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, 16, null);
            return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
        }
        if (flowResult2 instanceof FlowResult.Timeout) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, 24, null);
            return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
        }
        if (!(flowResult2 instanceof FlowResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        FlowResult.Error error = (FlowResult.Error) flowResult2;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, error.getCategory(), error.getCode(), error.getData(), false, 16, null);
        return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
    }

    public static /* synthetic */ Object getToken$default(Identity identity, IdentityOptions identityOptions, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return identity.getToken(identityOptions, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object getToken(IdentityOptions identityOptions, boolean z, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        C00821 c00821;
        TelemetryEventKey telemetryEventKey;
        boolean z2;
        com.disney.id.android.core.token.Token token;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C00821) {
            c00821 = (C00821) continuation;
            if ((c00821.label & Integer.MIN_VALUE) != 0) {
                c00821.label -= Integer.MIN_VALUE;
            } else {
                c00821 = new C00821(continuation);
            }
        } else {
            c00821 = new C00821(continuation);
        }
        Object obj = c00821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00821.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getToken // serverUpdate = " + z, null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_TOKEN, null, null, null, false, identityOptions2, 61, null);
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("serverUpdate(%b)", Arrays.copyOf(new Object[]{Boxing.boxBoolean(z)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKeyStartEvent$default, null, null, str, 6, null);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getToken failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, z, 8, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Called getToken while not logged in"));
            }
            if (!z) {
                com.disney.id.android.core.guest.Guest guest = getGuestHolder$IdentitySDK_release().get();
                if (guest != null && (token = guest.getToken()) != null) {
                    if (!needsRefresh(token)) {
                        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getToken complete with local token", null, null, 12, null);
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, 30, null);
                        return new APIResult(token.exposedCopy$IdentitySDK_release(), null, 2, null);
                    }
                    Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getToken going to server", null, null, 12, null);
                } else {
                    Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "error getting token", null, null, 12, null);
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN, null, true, 8, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "Guest was missing token"));
                }
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
            c00821.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00821.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00821.L$2 = telemetryEventKeyStartEvent$default;
            c00821.Z$0 = z;
            c00821.label = 1;
            Object objRefreshToken = session$IdentitySDK_release.refreshToken(telemetryEventKeyStartEvent$default, "source(getToken)", c00821);
            if (objRefreshToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            obj = objRefreshToken;
            z2 = z;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c00821.Z$0;
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00821.L$2;
            ResultKt.throwOnFailure(obj);
            z2 = z3;
            telemetryEventKey = telemetryEventKey2;
        }
        com.disney.id.android.core.token.Token token2 = ((TokenResult) obj).getToken();
        if (token2 != null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, z2, 14, null);
            return new APIResult(token2.exposedCopy$IdentitySDK_release(), null, 2, null);
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN, "missing(token)", false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "Refresh Token Result was missing actual token"));
    }

    private final boolean needsRefresh(com.disney.id.android.core.token.Token token) {
        return (((token.getCreatedAt() + token.getExpiresIn()) * ((long) 1000)) - System.currentTimeMillis()) / 1000 <= ((long) 600);
    }

    public static /* synthetic */ Object getGuest$default(Identity identity, boolean z, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.getGuest(z, identityOptions, continuation);
    }

    public final Object getGuest(boolean z, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getGuest // forceRefresh = " + z, LogCategory.GUEST, null, 8, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        return getGuestInternal(z, Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_GUEST, null, null, null, false, identityOptions2, 61, null), identityOptions2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object getGuestInternal(boolean z, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C00801 c00801;
        boolean z2;
        TelemetryEventKey telemetryEventKey2;
        if (continuation instanceof C00801) {
            c00801 = (C00801) continuation;
            if ((c00801.label & Integer.MIN_VALUE) != 0) {
                c00801.label -= Integer.MIN_VALUE;
            } else {
                c00801 = new C00801(continuation);
            }
        } else {
            c00801 = new C00801(continuation);
        }
        Object objRefreshGuest = c00801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00801.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRefreshGuest);
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "forceRefreshRequested(" + z + ")", 6, null);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getGuest failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, 24, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            }
            if (z) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c00801.L$0 = telemetryEventKey;
                c00801.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00801.Z$0 = z;
                c00801.label = 1;
                objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions, telemetryEventKey, c00801);
                if (objRefreshGuest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z2 = z;
                telemetryEventKey2 = telemetryEventKey;
            } else {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "localCopyReturned(true)", z, 6, null);
                com.disney.id.android.core.guest.Guest guest = getGuestHolder$IdentitySDK_release().get();
                return guest != null ? new APIResult(guest.exposedCopy$IdentitySDK_release(), null) : new APIResult(null, createAndLogMissingGuestError(telemetryEventKey, z));
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c00801.Z$0;
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c00801.L$0;
            ResultKt.throwOnFailure(objRefreshGuest);
            telemetryEventKey2 = telemetryEventKey3;
            z2 = z3;
        }
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) objRefreshGuest;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "localCopyReturned(false)", z2, 6, null);
        if (serviceGuestResult.getError() != null) {
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "An unknown error happened"));
        }
        com.disney.id.android.core.guest.Guest guest2 = serviceGuestResult.getGuest();
        return guest2 != null ? new APIResult(guest2.exposedCopy$IdentitySDK_release(), null, 2, null) : new APIResult(null, createAndLogMissingGuestError(telemetryEventKey2, z2));
    }

    static /* synthetic */ Object getGuestInternal$default(Identity identity, boolean z, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return identity.getGuestInternal(z, telemetryEventKey, identityOptions, continuation);
    }

    static /* synthetic */ IdentitySDKError createAndLogMissingGuestError$default(Identity identity, TelemetryEventKey telemetryEventKey, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return identity.createAndLogMissingGuestError(telemetryEventKey, z);
    }

    private final IdentitySDKError createAndLogMissingGuestError(TelemetryEventKey telemetryEventKey, boolean disableThrottling) {
        getStumper$IdentitySDK_release().e(TAG, "Guest Handler not populated with Guest object", LogCategory.GUEST, new Throwable());
        if (telemetryEventKey != null) {
            getTelemetry$IdentitySDK_release().finishEvent(telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", disableThrottling);
        }
        return new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "GUEST_MISSING");
    }

    public static /* synthetic */ Object getConsentToken$default(Identity identity, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        return identity.getConsentToken(identityOptions, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getConsentToken(IdentityOptions identityOptions, Continuation<? super APIResult<ConsentToken>> continuation) {
        C00791 c00791;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C00791) {
            c00791 = (C00791) continuation;
            if ((c00791.label & Integer.MIN_VALUE) != 0) {
                c00791.label -= Integer.MIN_VALUE;
            } else {
                c00791 = new C00791(continuation);
            }
        } else {
            c00791 = new C00791(continuation);
        }
        Object obj = c00791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00791.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getConsentToken", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_CONSENT_TOKEN, null, null, null, false, identityOptions2, 61, null);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getConsentToken failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, 24, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Called getConsentToken while not logged in"));
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
            c00791.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00791.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00791.L$2 = telemetryEventKeyStartEvent$default;
            c00791.label = 1;
            Object consentToken = session$IdentitySDK_release.getConsentToken(telemetryEventKeyStartEvent$default, identityOptions2, c00791);
            if (consentToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            obj = consentToken;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00791.L$2;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey = telemetryEventKey2;
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
        ConsentToken consentToken2 = ((ConsentTokenResult) obj).getConsentToken();
        if (consentToken2 != null) {
            return new APIResult(consentToken2, null, 2, null);
        }
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "Failed to fetch consent token"));
    }

    public static /* synthetic */ Object getInlineNewsletters$default(Identity identity, String str, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.getInlineNewsletters(str, identityOptions, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
    /* JADX WARN: Code duplicated, block: B:43:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getInlineNewsletters(String str, IdentityOptions identityOptions, Continuation<? super APIResult<InlineNewsletterDetail>> continuation) {
        C00811 c00811;
        String str2;
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        com.disney.id.android.core.guest.Guest guest;
        String ageBand;
        com.disney.id.android.model.AgeBand ageBandFromString;
        List<NewsletterCampaign> newslettersByCampaignId;
        String detectedCountry;
        com.disney.id.android.core.guest.Profile profile;
        List<com.disney.id.android.core.guest.Marketing> marketing;
        com.disney.id.android.core.guest.Profile profile2;
        if (continuation instanceof C00811) {
            c00811 = (C00811) continuation;
            if ((c00811.label & Integer.MIN_VALUE) != 0) {
                c00811.label -= Integer.MIN_VALUE;
            } else {
                c00811 = new C00811(continuation);
            }
        } else {
            c00811 = new C00811(continuation);
        }
        Object obj = c00811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00811.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getInlineNewsletters", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_INLINE_NEWSLETTERS, null, null, null, false, identityOptions2, 61, null);
            if (getSession$IdentitySDK_release().isLoggedIn()) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c00811.L$0 = str;
                c00811.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00811.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c00811.L$3 = telemetryEventKeyStartEvent$default;
                c00811.label = 1;
                Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions2, telemetryEventKeyStartEvent$default, c00811);
                if (objRefreshGuest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                obj = objRefreshGuest;
                str2 = str;
            } else {
                str2 = str;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
            }
            guest = getGuestHolder$IdentitySDK_release().get();
            com.disney.id.android.model.AgeBand.Companion companion = com.disney.id.android.model.AgeBand.INSTANCE;
            if (guest != null || (profile2 = guest.getProfile()) == null) {
                ageBand = null;
            } else {
                ageBand = profile2.getAgeBand();
            }
            ageBandFromString = companion.fromString(ageBand);
            if (ageBandFromString == com.disney.id.android.model.AgeBand.CHILD) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Guest was a CHILD in getInlineNewsletters", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, "ageband(" + ageBandFromString + ")", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(" + ageBandFromString + ")"));
            }
            newslettersByCampaignId = getSiteConfigHolder$IdentitySDK_release().getNewslettersByCampaignId(str2, ageBandFromString);
            if (newslettersByCampaignId == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No campaign found for " + str2, null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_VALID_CAMPAIGN, "campaignId(" + str2 + ")", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NO_VALID_CAMPAIGN, "No campaign found for: " + str2));
            }
            detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
            if (detectedCountry != null || !detectedCountry.equals(Locale.US.getCountry())) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Country was not US in getInlineNewsletters", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")"));
            }
            if (guest != null && (marketing = guest.getMarketing()) != null && getSession$IdentitySDK_release().isLoggedIn() && isAllOptedIn(marketing, newslettersByCampaignId)) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "User was opted in to all in getInlineNewsletters", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_ALREADY_OPTED_IN, "campaignId(" + str2 + ")", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.ALREADY_OPTED_IN, "All marketing opted in for campaignId " + str2));
            }
            InlineNewsletterDetail inlineNewsletterDetail = new InlineNewsletterDetail(str2, (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getEmail(), !getSession$IdentitySDK_release().isLoggedIn() ? getSiteConfigHolder$IdentitySDK_release().getLegalDisclosures(ageBandFromString) : null, getMarketingDetails(newslettersByCampaignId, getSession$IdentitySDK_release().isLoggedIn(), guest != null ? guest.getMarketing() : null));
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
            return new APIResult(inlineNewsletterDetail, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        telemetryEventKey2 = (TelemetryEventKey) c00811.L$3;
        str2 = (String) c00811.L$0;
        ResultKt.throwOnFailure(obj);
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "refresh guest " + ((ServiceGuestResult) obj), null, null, 12, null);
        telemetryEventKey = telemetryEventKey2;
        guest = getGuestHolder$IdentitySDK_release().get();
        com.disney.id.android.model.AgeBand.Companion companion2 = com.disney.id.android.model.AgeBand.INSTANCE;
        if (guest != null) {
            ageBand = null;
        } else {
            ageBand = null;
        }
        ageBandFromString = companion2.fromString(ageBand);
        if (ageBandFromString == com.disney.id.android.model.AgeBand.CHILD) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Guest was a CHILD in getInlineNewsletters", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, "ageband(" + ageBandFromString + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(" + ageBandFromString + ")"));
        }
        newslettersByCampaignId = getSiteConfigHolder$IdentitySDK_release().getNewslettersByCampaignId(str2, ageBandFromString);
        if (newslettersByCampaignId == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No campaign found for " + str2, null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_VALID_CAMPAIGN, "campaignId(" + str2 + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NO_VALID_CAMPAIGN, "No campaign found for: " + str2));
        }
        detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        if (detectedCountry != null) {
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Country was not US in getInlineNewsletters", null, null, 12, null);
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")", false, 16, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")"));
    }

    public static /* synthetic */ Object setInlineNewsletters$default(Identity identity, InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.setInlineNewsletters(inlineNewsletterDetail, identityOptions, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:71:0x026a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0288  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object setInlineNewsletters(InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C00881 c00881;
        TelemetryEventKey telemetryEventKey;
        String etag;
        TelemetryEventKey telemetryEventKey2;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        ServiceGuestResult serviceGuestResult;
        com.disney.id.android.core.guest.Guest guest;
        MarketingResult marketingResult;
        if (continuation instanceof C00881) {
            c00881 = (C00881) continuation;
            if ((c00881.label & Integer.MIN_VALUE) != 0) {
                c00881.label -= Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(continuation);
            }
        } else {
            c00881 = new C00881(continuation);
        }
        Object objUpdateMarketing = c00881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00881.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c00881.L$3;
                ResultKt.throwOnFailure(objUpdateMarketing);
                telemetryEventKey = telemetryEventKey3;
                marketingResult = (MarketingResult) objUpdateMarketing;
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                if (marketingResult.getError() != null) {
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "An error happened " + marketingResult.getError()));
                }
                return new APIResult(null, null, 2, null);
            }
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00881.L$3;
            ResultKt.throwOnFailure(objUpdateMarketing);
            telemetryEventKey2 = telemetryEventKey4;
            serviceGuestResult = (ServiceGuestResult) objUpdateMarketing;
            if (serviceGuestResult.getError() != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "An error happened " + serviceGuestResult.getError()));
            }
            guest = serviceGuestResult.getGuest();
            if (guest != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                return new APIResult(guest.exposedCopy$IdentitySDK_release(), null, 2, null);
            }
            return new APIResult(null, createAndLogMissingGuestError$default(this, telemetryEventKey2, false, 2, null));
        }
        ResultKt.throwOnFailure(objUpdateMarketing);
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setInlineNewsletters", null, null, 12, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_SET_INLINE_NEWSLETTERS, null, null, null, false, identityOptions2, 61, null);
        IdentityOptions identityOptions3 = identityOptions2;
        String email = inlineNewsletterDetail.getEmail();
        if (email == null || StringsKt.isBlank(email)) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "newsletter details email was missing", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_EMAIL, "missing(email)", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_EMAIL, "missing(email)"));
        }
        String detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        if (detectedCountry == null || !detectedCountry.equals(Locale.US.getCountry())) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Country was not US in getInlineNewsletters", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")", false, 16, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")"));
        }
        if (getSession$IdentitySDK_release().isLoggedIn()) {
            com.disney.id.android.core.guest.Guest guest2 = getGuestHolder$IdentitySDK_release().get();
            String email2 = (guest2 == null || (profile = guest2.getProfile()) == null) ? null : profile.getEmail();
            com.disney.id.android.core.guest.Guest guest3 = getGuestHolder$IdentitySDK_release().get();
            if (guest3 == null || (etag = guest3.getEtag()) == null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(eTagNotFound)", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_VALUE, "eTag not found"));
            }
            if (!StringsKt.equals(inlineNewsletterDetail.getEmail(), email2, true)) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Email mismatch", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_EMAIL_MISMATCH, "email(mismatch)", false, 16, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.EMAIL_MISMATCH, "Email: " + inlineNewsletterDetail.getEmail() + " does not match guest email: " + email2));
            }
            UpdateGuestRequestBody guestUpdateBody = getGuestUpdateBody(inlineNewsletterDetail, etag, identityOptions3);
            com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
            c00881.L$0 = SpillingKt.nullOutSpilledVariable(inlineNewsletterDetail);
            c00881.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00881.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00881.L$3 = telemetryEventKeyStartEvent$default;
            c00881.L$4 = SpillingKt.nullOutSpilledVariable(email2);
            c00881.L$5 = SpillingKt.nullOutSpilledVariable(etag);
            c00881.L$6 = SpillingKt.nullOutSpilledVariable(guestUpdateBody);
            c00881.label = 1;
            objUpdateMarketing = session$IdentitySDK_release.updateGuest(guestUpdateBody, identityOptions3, telemetryEventKeyStartEvent$default, c00881);
            if (objUpdateMarketing != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                serviceGuestResult = (ServiceGuestResult) objUpdateMarketing;
                if (serviceGuestResult.getError() != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "An error happened " + serviceGuestResult.getError()));
                }
                guest = serviceGuestResult.getGuest();
                if (guest != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, 30, null);
                    return new APIResult(guest.exposedCopy$IdentitySDK_release(), null, 2, null);
                }
                return new APIResult(null, createAndLogMissingGuestError$default(this, telemetryEventKey2, false, 2, null));
            }
        } else {
            com.disney.id.android.session.Session session$IdentitySDK_release2 = getSession$IdentitySDK_release();
            c00881.L$0 = SpillingKt.nullOutSpilledVariable(inlineNewsletterDetail);
            c00881.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00881.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00881.L$3 = telemetryEventKeyStartEvent$default;
            c00881.label = 2;
            objUpdateMarketing = session$IdentitySDK_release2.updateMarketing(inlineNewsletterDetail, identityOptions3, telemetryEventKeyStartEvent$default, c00881);
            if (objUpdateMarketing != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                marketingResult = (MarketingResult) objUpdateMarketing;
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                if (marketingResult.getError() != null) {
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "An error happened " + marketingResult.getError()));
                }
                return new APIResult(null, null, 2, null);
            }
        }
        return coroutine_suspended;
    }

    private final boolean isAllOptedIn(List<com.disney.id.android.core.guest.Marketing> guestMarketingArray, List<NewsletterCampaign> newslettersList) {
        Iterator<NewsletterCampaign> it = newslettersList.iterator();
        while (it.hasNext()) {
            if (!isOptedIn(guestMarketingArray, it.next().getName())) {
                return false;
            }
        }
        return true;
    }

    private final List<com.disney.id.android.model.MarketingDetail> getMarketingDetails(List<NewsletterCampaign> newslettersList, boolean loggedIn, List<com.disney.id.android.core.guest.Marketing> guestMarketingArray) {
        ArrayList arrayList = new ArrayList();
        for (NewsletterCampaign newsletterCampaign : newslettersList) {
            String name = newsletterCampaign.getName();
            arrayList.add(new com.disney.id.android.model.MarketingDetail(name, true, newsletterCampaign.getChecked(), Boolean.valueOf((!loggedIn || guestMarketingArray == null) ? false : isOptedIn(guestMarketingArray, name)), newsletterCampaign.getText(), newsletterCampaign.getTextId(), newsletterCampaign.getLinks()));
        }
        return arrayList;
    }

    private final boolean isOptedIn(List<com.disney.id.android.core.guest.Marketing> guestMarketingArray, String newsletterName) {
        for (com.disney.id.android.core.guest.Marketing marketing : guestMarketingArray) {
            if (Intrinsics.areEqual(marketing.getCode(), newsletterName)) {
                Boolean subscribed = marketing.getSubscribed();
                if (subscribed == null) {
                    break;
                }
                return subscribed.booleanValue();
            }
        }
        return false;
    }

    private final UpdateGuestRequestBody getGuestUpdateBody(InlineNewsletterDetail newsletter, String eTag, IdentityOptions options) {
        ArrayList arrayList;
        List<com.disney.id.android.model.MarketingDetail> marketing = newsletter.getMarketing();
        if (marketing != null) {
            List<com.disney.id.android.model.MarketingDetail> list = marketing;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.disney.id.android.model.MarketingDetail marketingDetail : list) {
                arrayList2.add(new MarketingStatus(marketingDetail.getCode(), marketingDetail.getChecked()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new UpdateGuestRequestBody(arrayList, eTag, options != null ? options.getReportingSource() : null, null, 8, null);
    }
}
