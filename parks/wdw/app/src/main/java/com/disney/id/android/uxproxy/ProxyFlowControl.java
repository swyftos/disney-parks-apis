package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.FlowResult;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.model.DSLResponse;
import com.disney.id.android.model.DSLResponseType;
import com.disney.id.android.model.DataBag;
import com.disney.id.android.model.DataBagStack;
import com.disney.id.android.model.JSONValue;
import com.disney.id.android.model.Navigation;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.telemetry.TelemetryUtilsKt;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.g;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 ¢\u00012\u00020\u0001:\u0004¢\u0001£\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010&\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J'\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b/\u00100J+\u00107\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000206052\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b7\u00108J+\u0010=\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020;05H\u0002¢\u0006\u0004\b=\u0010>J\u001e\u0010A\u001a\u00020,2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020 0?H\u0082@¢\u0006\u0004\bA\u0010BJ0\u0010D\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000206052\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020605H\u0082@¢\u0006\u0004\bD\u0010EJ\u001a\u0010H\u001a\u00020,2\b\u0010F\u001a\u0004\u0018\u00010(H\u0080@¢\u0006\u0004\bG\u00100J0\u0010K\u001a\u00020\u001d2\u0014\u0010I\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000206\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0004\bK\u0010LJT\u0010Q\u001a\u00020\u001d2\u0014\u0010I\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000206\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010M\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u0001052\n\b\u0002\u0010N\u001a\u0004\u0018\u00010 H\u0081@¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020\u001dH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020,H\u0016¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010[R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010]R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010^R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010_R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010`R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010gR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR(\u0010p\u001a\u00020o8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bp\u0010q\u0012\u0004\bv\u0010U\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR0\u0010w\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000206\u0018\u0001058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u0016\u0010}\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R/\u0010\u007f\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\u001d\n\u0004\b\u007f\u0010~\u0012\u0005\b\u0084\u0001\u0010U\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R1\u0010\u0085\u0001\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0005\b\u0085\u0001\u0010~\u0012\u0005\b\u0088\u0001\u0010U\u001a\u0006\b\u0086\u0001\u0010\u0081\u0001\"\u0006\b\u0087\u0001\u0010\u0083\u0001R'\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u0012\u0005\b\u008e\u0001\u0010U\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0091\u0001\u001a\n\u0012\u0005\u0012\u00030\u0090\u00010\u008f\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u0012\u0005\b\u0095\u0001\u0010U\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R-\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020 0\u0096\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u0012\u0005\b\u009b\u0001\u0010U\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/disney/id/android/uxproxy/ProxyFlowControl;", "Lcom/disney/id/android/uxproxy/FlowControl;", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/uxproxy/DSLProvider;", "dslProvider", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "oidcHandler", "Lcom/disney/id/android/session/Session;", "session", "Lkotlinx/coroutines/p0;", "defaultScope", "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "flowType", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "passedInTelemetryEventKey", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "siteConfigController", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "recaptchaProvider", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "sessionProviderHolder", "<init>", "(Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/uxproxy/DSLProvider;Lcom/disney/id/android/core/oidc/OIDCHandler;Lcom/disney/id/android/session/Session;Lkotlinx/coroutines/p0;Lcom/disney/id/android/uxproxy/LaunchDSLFlow;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/core/scalp/SiteConfigController;Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;Lcom/disney/id/android/core/session/SessionProviderHolder;)V", "telemetryEventKey", "Lcom/disney/id/android/uxproxy/StepResult;", "performBack", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/uxproxy/StepResult;", C4Constants.LogDomain.DEFAULT, "operation", "Lcom/disney/id/android/telemetry/EventAction;", "action", "Lcom/disney/id/android/uxproxy/ProxyFlowControl$ClosedFlowCaller;", "caller", "closedFlowResult", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/EventAction;Lcom/disney/id/android/uxproxy/ProxyFlowControl$ClosedFlowCaller;)Lcom/disney/id/android/uxproxy/StepResult;", "Lcom/disney/id/android/model/DSLResponse;", "dslResponse", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.DEPTH_KEY, C4Constants.LogDomain.DEFAULT, "validateDSLResponse", "(Lcom/disney/id/android/model/DSLResponse;ILcom/disney/id/android/telemetry/TelemetryEventKey;)V", "handleSemanticAction", "(Lcom/disney/id/android/model/DSLResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "semanticAction", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Success;", UXProxyConstants.Telemetry.RESULT_KEY, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "buildDataBagUpdates", "(Lcom/disney/id/android/uxproxy/SemanticAction;Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Success;)Ljava/util/Map;", "Lcom/google/gson/JsonObject;", "actionObject", "Lcom/disney/id/android/model/JSONValue;", "userData", "resolveParamWrappers", "(Lcom/google/gson/JsonObject;Ljava/util/Map;)Lcom/google/gson/JsonObject;", C4Constants.LogDomain.DEFAULT, "newKeys", "accumulateClientOnlyKeys", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "obfuscateClientOnlyKeys", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "initializeWithFirstScreen$IdentitySDK_release", "initializeWithFirstScreen", "completedData", "selectedAction", UXProxyConstants.FlowControl.NEXT_KEY, "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProxyFlowControl.ERRORS_KEY, "overrideReferrer", "internalNext$IdentitySDK_release", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "internalNext", UXProxyConstants.Telemetry.DIRECTION_BACK, "()Lcom/disney/id/android/uxproxy/StepResult;", "done", "()V", "Lcom/disney/id/android/core/logging/Stumper;", "Lcom/disney/id/android/telemetry/Telemetry;", "Lcom/disney/id/android/uxproxy/DSLProvider;", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "Lcom/disney/id/android/session/Session;", "Lkotlinx/coroutines/p0;", "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "Lcom/disney/id/android/core/session/SessionProviderHolder;", C4Constants.LogDomain.DEFAULT, "flowStartTime", "J", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isProcessing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isClosed", "Ljava/util/concurrent/locks/ReentrantLock;", "stateLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lwo0/a;", "clientOnlyKeysMutex", "Lwo0/a;", C4Constants.LogDomain.DEFAULT, "canGoBack", "Z", "getCanGoBack$IdentitySDK_release", "()Z", "setCanGoBack$IdentitySDK_release", "(Z)V", "getCanGoBack$IdentitySDK_release$annotations", "finalSuccessData", "Ljava/util/Map;", "getFinalSuccessData$IdentitySDK_release", "()Ljava/util/Map;", "setFinalSuccessData$IdentitySDK_release", "(Ljava/util/Map;)V", "currentStep", "Ljava/lang/String;", "pendingSecurityChallenge", "getPendingSecurityChallenge$IdentitySDK_release", "()Ljava/lang/String;", "setPendingSecurityChallenge$IdentitySDK_release", "(Ljava/lang/String;)V", "getPendingSecurityChallenge$IdentitySDK_release$annotations", "pendingRecaptchaToken", "getPendingRecaptchaToken$IdentitySDK_release", "setPendingRecaptchaToken$IdentitySDK_release", "getPendingRecaptchaToken$IdentitySDK_release$annotations", "Lcom/disney/id/android/model/DataBagStack;", "dataBagStack", "Lcom/disney/id/android/model/DataBagStack;", "getDataBagStack$IdentitySDK_release", "()Lcom/disney/id/android/model/DataBagStack;", "getDataBagStack$IdentitySDK_release$annotations", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/uxproxy/DSLFrame;", "dslStack", "Ljava/util/List;", "getDslStack$IdentitySDK_release", "()Ljava/util/List;", "getDslStack$IdentitySDK_release$annotations", C4Constants.LogDomain.DEFAULT, "clientOnlyKeys", "Ljava/util/Set;", "getClientOnlyKeys$IdentitySDK_release", "()Ljava/util/Set;", "getClientOnlyKeys$IdentitySDK_release$annotations", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler;", "actionHandler", "Lcom/disney/id/android/uxproxy/SemanticActionHandler;", "Companion", "ClosedFlowCaller", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nProxyFlowControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProxyFlowControl.kt\ncom/disney/id/android/uxproxy/ProxyFlowControl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,1192:1\n1#2:1193\n1#2:1204\n136#3,9:1194\n216#3:1203\n217#3:1205\n145#3:1206\n1193#4,2:1207\n1267#4,4:1209\n1252#4,4:1219\n37#5:1213\n36#5,3:1214\n37#5:1223\n36#5,3:1224\n37#5:1227\n36#5,3:1228\n463#6:1217\n413#6:1218\n116#7,11:1231\n116#7,11:1242\n*S KotlinDebug\n*F\n+ 1 ProxyFlowControl.kt\ncom/disney/id/android/uxproxy/ProxyFlowControl\n*L\n387#1:1204\n387#1:1194,9\n387#1:1203\n387#1:1205\n387#1:1206\n486#1:1207,2\n486#1:1209,4\n892#1:1219,4\n532#1:1213\n532#1:1214,3\n1005#1:1223\n1005#1:1224,3\n1131#1:1227\n1131#1:1228,3\n892#1:1217\n892#1:1218\n1158#1:1231,11\n1178#1:1242,11\n*E\n"})
public final class ProxyFlowControl implements FlowControl {

    @NotNull
    private static final String ERRORS_KEY = "errors";

    @NotNull
    public static final String TAG = "ProxyFlowControl";

    @NotNull
    private final SemanticActionHandler actionHandler;
    private boolean canGoBack;

    @NotNull
    private final Set<String> clientOnlyKeys;

    @NotNull
    private final wo0.a clientOnlyKeysMutex;

    @NotNull
    private String currentStep;

    @NotNull
    private final DataBagStack dataBagStack;

    @NotNull
    private final p0 defaultScope;

    @NotNull
    private final DSLProvider dslProvider;

    @NotNull
    private final List<DSLFrame> dslStack;

    @Nullable
    private Map<String, ? extends Object> finalSuccessData;
    private final long flowStartTime;

    @NotNull
    private final LaunchDSLFlow flowType;

    @NotNull
    private final Gson gson;

    @NotNull
    private final IdentityOptions identityOptions;

    @NotNull
    private final AtomicBoolean isClosed;

    @NotNull
    private final AtomicBoolean isProcessing;

    @NotNull
    private final OIDCHandler oidcHandler;

    @NotNull
    private final TelemetryEventKey passedInTelemetryEventKey;

    @Nullable
    private String pendingRecaptchaToken;

    @Nullable
    private String pendingSecurityChallenge;

    @NotNull
    private final RecaptchaProvider recaptchaProvider;

    @NotNull
    private final Session session;

    @NotNull
    private final SessionProviderHolder sessionProviderHolder;

    @NotNull
    private final SiteConfigController siteConfigController;

    @NotNull
    private final ReentrantLock stateLock;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;
    public static final int $stable = 8;

    @NotNull
    private static final UXProxyConstants.FlowControl FCKeys = UXProxyConstants.FlowControl.INSTANCE;

    @NotNull
    private static final UXProxyConstants.Telemetry TKeys = UXProxyConstants.Telemetry.INSTANCE;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/uxproxy/ProxyFlowControl$ClosedFlowCaller;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "IN_FLIGHT_WORK", "INTEGRATOR", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private enum ClosedFlowCaller {
        IN_FLIGHT_WORK,
        INTEGRATOR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ClosedFlowCaller> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DSLResponseType.values().length];
            try {
                iArr[DSLResponseType.SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DSLResponseType.FORM_SUBMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DSLResponseType.SEMANTIC_ACTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DSLResponseType.FINAL_STATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.ProxyFlowControl$accumulateClientOnlyKeys$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl", f = "ProxyFlowControl.kt", i = {0, 0, 0}, l = {1198}, m = "accumulateClientOnlyKeys", n = {"newKeys", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProxyFlowControl.this.accumulateClientOnlyKeys(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.ProxyFlowControl$done$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl$done$1", f = "ProxyFlowControl.kt", i = {}, l = {742}, m = "invokeSuspend", n = {}, s = {})
    static final class C01691 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowResult $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01691(FlowResult flowResult, Continuation<? super C01691> continuation) {
            super(2, continuation);
            this.$result = flowResult;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01691(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Identity.Companion companion = Identity.INSTANCE;
                FlowResult flowResult = this.$result;
                this.label = 1;
                if (companion.setFlowResult$IdentitySDK_release(flowResult, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.ProxyFlowControl$handleSemanticAction$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl", f = "ProxyFlowControl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {918, 957, 1013}, m = "handleSemanticAction", n = {"dslResponse", "semanticActionTelemetryEventKey", "actionObject", "actionType", "actionVersion", "flattenedUserData", "resolvedActionObject", "dslSemanticAction", "semanticAction", "actionReferrer", "dslResponse", "semanticActionTelemetryEventKey", "actionObject", "actionType", "actionVersion", "flattenedUserData", "resolvedActionObject", "dslSemanticAction", "semanticAction", "actionReferrer", UXProxyConstants.Telemetry.RESULT_KEY, UXProxyConstants.FlowControl.ACCOUNT_CREATED_KEY, "dslResponse", "semanticActionTelemetryEventKey", "actionObject", "actionType", "actionVersion", "flattenedUserData", "resolvedActionObject", "dslSemanticAction", "semanticAction", "actionReferrer", UXProxyConstants.Telemetry.RESULT_KEY, UXProxyConstants.Telemetry.ERROR_CODE_KEY, "telemetryCategory", "failureTokens", "errorMap"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14"})
    static final class C01701 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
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

        C01701(Continuation<? super C01701> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProxyFlowControl.this.handleSemanticAction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.ProxyFlowControl$next$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl", f = "ProxyFlowControl.kt", i = {0, 0}, l = {240}, m = UXProxyConstants.FlowControl.NEXT_KEY, n = {"completedData", "selectedAction"}, s = {"L$0", "L$1"})
    static final class C01711 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01711(Continuation<? super C01711> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProxyFlowControl.this.next(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.ProxyFlowControl$obfuscateClientOnlyKeys$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl", f = "ProxyFlowControl.kt", i = {0, 0, 0}, l = {1198}, m = "obfuscateClientOnlyKeys", n = {"data", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"})
    static final class C01721 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01721(Continuation<? super C01721> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProxyFlowControl.this.obfuscateClientOnlyKeys(null, this);
        }
    }

    public ProxyFlowControl(@NotNull Stumper stumper, @NotNull Telemetry telemetry, @NotNull DSLProvider dSLProvider, @NotNull OIDCHandler oIDCHandler, @NotNull Session session, @NotNull p0 p0Var, @NotNull LaunchDSLFlow launchDSLFlow, @NotNull TelemetryEventKey telemetryEventKey, @NotNull IdentityOptions identityOptions, @NotNull SiteConfigController siteConfigController, @NotNull RecaptchaProvider recaptchaProvider, @NotNull SessionProviderHolder sessionProviderHolder) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(dSLProvider, "dslProvider");
        Intrinsics.checkNotNullParameter(oIDCHandler, "oidcHandler");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(p0Var, "defaultScope");
        Intrinsics.checkNotNullParameter(launchDSLFlow, "flowType");
        Intrinsics.checkNotNullParameter(telemetryEventKey, "passedInTelemetryEventKey");
        Intrinsics.checkNotNullParameter(identityOptions, "identityOptions");
        Intrinsics.checkNotNullParameter(siteConfigController, "siteConfigController");
        Intrinsics.checkNotNullParameter(recaptchaProvider, "recaptchaProvider");
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "sessionProviderHolder");
        this.stumper = stumper;
        this.telemetry = telemetry;
        this.dslProvider = dSLProvider;
        this.oidcHandler = oIDCHandler;
        this.session = session;
        this.defaultScope = p0Var;
        this.flowType = launchDSLFlow;
        this.passedInTelemetryEventKey = telemetryEventKey;
        this.identityOptions = identityOptions;
        this.siteConfigController = siteConfigController;
        this.recaptchaProvider = recaptchaProvider;
        this.sessionProviderHolder = sessionProviderHolder;
        this.flowStartTime = System.currentTimeMillis();
        this.isProcessing = new AtomicBoolean(false);
        this.isClosed = new AtomicBoolean(false);
        this.stateLock = new ReentrantLock();
        this.clientOnlyKeysMutex = g.b(false, 1, (Object) null);
        this.currentStep = "start";
        this.dataBagStack = new DataBagStack(0, 1, null);
        this.dslStack = new ArrayList();
        this.clientOnlyKeys = new LinkedHashSet();
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        this.actionHandler = new SemanticActionHandler(stumper, telemetry, telemetryEventKey, oIDCHandler, session, identityOptions, siteConfigController, recaptchaProvider, sessionProviderHolder, null, new Function0() { // from class: com.disney.id.android.uxproxy.b
            public final Object invoke() {
                return Boolean.valueOf(ProxyFlowControl.actionHandler$lambda$0(this.a));
            }
        }, 512, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object accumulateClientOnlyKeys(List<String> list, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        wo0.a aVar;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            aVar = this.clientOnlyKeysMutex;
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = aVar;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (aVar.q((Object) null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar2 = (wo0.a) anonymousClass1.L$1;
            List<String> list2 = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            list = list2;
        }
        try {
            int size = this.clientOnlyKeys.size();
            this.clientOnlyKeys.addAll(list);
            if (this.clientOnlyKeys.size() > size) {
                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Accumulated clientOnlyKeys: " + CollectionsKt.sorted(this.clientOnlyKeys), LogCategory.DSL, null, 8, null);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.E((Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean actionHandler$lambda$0(ProxyFlowControl proxyFlowControl) {
        return proxyFlowControl.isClosed.get();
    }

    private final Map<String, Object> buildDataBagUpdates(SemanticAction semanticAction, SemanticActionHandler.SemanticActionResult.Success result) {
        if (semanticAction instanceof SemanticAction.ExchangeCredentialsForToken) {
            return MapsKt.mapOf(TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_SSO_ID_TOKEN, Boolean.TRUE));
        }
        if (semanticAction instanceof SemanticAction.FinishAuthorize) {
            Map<String, String> data = result.getData();
            return data.isEmpty() ? MapsKt.mapOf(TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_COMPLETED_AUTH_FLOW, Boolean.TRUE)) : data;
        }
        if (semanticAction instanceof SemanticAction.ExecuteInvisibleChallenge) {
            return MapsKt.mapOf(TuplesKt.to(UXProxyConstants.DataBag.INVISIBLE_CHALLENGE_COMPLETED, Boolean.TRUE));
        }
        if (semanticAction instanceof SemanticAction.PerformRecaptchaChallenge) {
            return result.getData().containsKey(UXProxyConstants.RecaptchaChallenge.RECAPTCHA_TOKEN_FAILURE_RESPONSE_KEY) ? MapsKt.mapOf(TuplesKt.to(UXProxyConstants.DataBag.RECAPTCHA_HAS_TOKEN_FAILURE, Boolean.TRUE)) : MapsKt.emptyMap();
        }
        if (!(semanticAction instanceof SemanticAction.RedeemAuthenticatedOtp) && !(semanticAction instanceof SemanticAction.RedeemSmsOtpForVerifyMobile)) {
            if (semanticAction instanceof SemanticAction.RedeemUnauthenticatedOtp) {
                Boolean bool = Boolean.TRUE;
                return MapsKt.mapOf(new Pair[]{TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_SSO_ID_TOKEN, bool), TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_AAL2, bool)});
            }
            if (!(semanticAction instanceof SemanticAction.Register)) {
                return semanticAction instanceof SemanticAction.UpdatePassword ? result.getData() : MapsKt.emptyMap();
            }
            Boolean bool2 = Boolean.TRUE;
            return MapsKt.mapOf(new Pair[]{TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_SSO_ID_TOKEN, bool2), TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_REGISTERED_ACCOUNT, bool2)});
        }
        return MapsKt.mapOf(TuplesKt.to(UXProxyConstants.DataBag.AUTH_HAS_AAL2, Boolean.TRUE));
    }

    private final StepResult closedFlowResult(String operation, EventAction action, ClosedFlowCaller caller) {
        Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: " + operation + " rejected - flow already closed by done()", LogCategory.DSL, null, 8, null);
        boolean z = caller == ClosedFlowCaller.INTEGRATOR;
        Telemetry.startEvent$default(this.telemetry, this.passedInTelemetryEventKey.getConversationId(), action, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.REASON_KEY, UXProxyConstants.Telemetry.REASON_FLOW_CLOSED)), z ? TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE : TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, z ? TelemetryErrorCode.ERROR_CODE_INVALID_ACTION : null, true, null, null, 192, null);
        return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.FLOW_CLOSED)), null, null, false, 8, null);
    }

    public static /* synthetic */ void getCanGoBack$IdentitySDK_release$annotations() {
    }

    public static /* synthetic */ void getClientOnlyKeys$IdentitySDK_release$annotations() {
    }

    public static /* synthetic */ void getDataBagStack$IdentitySDK_release$annotations() {
    }

    public static /* synthetic */ void getDslStack$IdentitySDK_release$annotations() {
    }

    public static /* synthetic */ void getPendingRecaptchaToken$IdentitySDK_release$annotations() {
    }

    public static /* synthetic */ void getPendingSecurityChallenge$IdentitySDK_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:81:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object handleSemanticAction(DSLResponse dSLResponse, Continuation<? super StepResult> continuation) throws NoWhenBranchMatchedException {
        C01701 c01701;
        JsonObject asJsonObject;
        String asString;
        String asString2;
        JsonObject jsonObjectResolveParamWrappers;
        DSLSemanticAction dSLSemanticAction;
        JsonObject asJsonObject2;
        TelemetryEventKey telemetryEventKey;
        String str;
        SemanticAction semanticAction;
        DSLResponse dSLResponse2;
        Map<String, JSONValue> map;
        String string;
        if (continuation instanceof C01701) {
            c01701 = (C01701) continuation;
            int i = c01701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01701.label = i - Integer.MIN_VALUE;
            } else {
                c01701 = new C01701(continuation);
            }
        } else {
            c01701 = new C01701(continuation);
        }
        C01701 c01702 = c01701;
        Object obj = c01702.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01702.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper stumper = this.stumper;
            JsonObject data = dSLResponse.getData();
            String str2 = "UXProxy FlowControl: handleSemanticAction - data keys: " + (data != null ? data.keySet() : null);
            LogCategory logCategory = LogCategory.DSL;
            Stumper.d$default(stumper, TAG, str2, logCategory, null, 8, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, this.passedInTelemetryEventKey.getConversationId(), EventAction.UX_PROXY_SEMANTIC_ACTION, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.DEPTH_KEY, String.valueOf(this.dataBagStack.count()))), null, null, false, null, null, 248, null);
            JsonObject data2 = dSLResponse.getData();
            asJsonObject = data2 != null ? data2.getAsJsonObject("action") : null;
            if (asJsonObject == null) {
                Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Invalid semantic action - missing 'action' object", logCategory, null, 8, null);
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "missing(semanticAction)", false, null, 48, null);
                return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.INVALID_SEMANTIC_ACTION)), null, null, false, 8, null);
            }
            JsonElement jsonElement = asJsonObject.get("type");
            asString = jsonElement != null ? jsonElement.getAsString() : null;
            JsonElement jsonElement2 = asJsonObject.get("version");
            asString2 = jsonElement2 != null ? jsonElement2.getAsString() : null;
            if (asString == null || asString2 == null) {
                Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Invalid semantic action - missing type or version", logCategory, null, 8, null);
                ArrayList arrayList = new ArrayList();
                if (asString == null) {
                    arrayList.add("type");
                }
                if (asString2 == null) {
                    arrayList.add("version");
                }
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.uxproxy.a
                    public final Object invoke(Object obj2) {
                        return ProxyFlowControl.handleSemanticAction$lambda$19((String) obj2);
                    }
                }, 30, (Object) null), false, null, 48, null);
                return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.INVALID_SEMANTIC_ACTION)), null, null, false, 8, null);
            }
            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Action type: " + asString + ", version: " + asString2, logCategory, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to("action", asString), TuplesKt.to("version", asString2)), null, null, 54, null);
            Map<String, JSONValue> mapFlatten = this.dataBagStack.flatten();
            jsonObjectResolveParamWrappers = resolveParamWrappers(asJsonObject, mapFlatten);
            try {
                Gson gson = this.gson;
                dSLSemanticAction = (DSLSemanticAction) (gson == null ? gson.fromJson(jsonObjectResolveParamWrappers, DSLSemanticAction.class) : GsonInstrumentation.fromJson(gson, jsonObjectResolveParamWrappers, DSLSemanticAction.class));
                if (!dSLSemanticAction.isVersionSupported()) {
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, "unsupportedVersion(" + dSLSemanticAction.getVersion() + ")", null, null, 54, null);
                }
                SemanticActionHandler.Companion companion = SemanticActionHandler.INSTANCE;
                Intrinsics.checkNotNull(dSLSemanticAction);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapFlatten.size()));
                Iterator it = mapFlatten.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Iterator it2 = it;
                    Object key = entry.getKey();
                    JSONValue jSONValue = (JSONValue) entry.getValue();
                    Map<String, JSONValue> map2 = mapFlatten;
                    if (jSONValue instanceof JSONValue.StringValue) {
                        string = ((JSONValue.StringValue) jSONValue).getValue();
                    } else if (jSONValue instanceof JSONValue.BooleanValue) {
                        string = String.valueOf(((JSONValue.BooleanValue) jSONValue).getValue());
                    } else if (jSONValue instanceof JSONValue.ObjectValue) {
                        string = ((JSONValue.ObjectValue) jSONValue).toString();
                    } else {
                        if (!(jSONValue instanceof JSONValue.ArrayValue)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        string = ((JSONValue.ArrayValue) jSONValue).toString();
                    }
                    linkedHashMap.put(key, string);
                    it = it2;
                    mapFlatten = map2;
                }
                Map<String, JSONValue> map3 = mapFlatten;
                JsonElement jsonElement3 = jsonObjectResolveParamWrappers.get(UXProxyConstants.FlowControl.PARAMS_KEY);
                if (jsonElement3 == null) {
                    asJsonObject2 = null;
                } else {
                    if (!jsonElement3.isJsonObject()) {
                        jsonElement3 = null;
                    }
                    if (jsonElement3 != null) {
                        asJsonObject2 = jsonElement3.getAsJsonObject();
                    } else {
                        asJsonObject2 = null;
                    }
                }
                SemanticAction semanticAction2 = companion.parse$IdentitySDK_release(dSLSemanticAction, linkedHashMap, asJsonObject2);
                if (semanticAction2 == null) {
                    Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Failed to parse semantic action to SemanticAction", LogCategory.DSL, null, 8, null);
                    Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(actionValidation),type(" + asString + ")", false, null, 48, null);
                    return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.FAILED_TO_PARSE_ACTION_PREFIX + asString)), null, null, false, 8, null);
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                str = UXProxyConstants.SemanticAction.ACTION_REFERRER_PREFIX + asString;
                SemanticActionHandler semanticActionHandler = this.actionHandler;
                c01702.L$0 = SpillingKt.nullOutSpilledVariable(dSLResponse);
                c01702.L$1 = telemetryEventKey;
                c01702.L$2 = SpillingKt.nullOutSpilledVariable(asJsonObject);
                c01702.L$3 = SpillingKt.nullOutSpilledVariable(asString);
                c01702.L$4 = SpillingKt.nullOutSpilledVariable(asString2);
                c01702.L$5 = SpillingKt.nullOutSpilledVariable(map3);
                c01702.L$6 = SpillingKt.nullOutSpilledVariable(jsonObjectResolveParamWrappers);
                c01702.L$7 = dSLSemanticAction;
                c01702.L$8 = semanticAction2;
                c01702.L$9 = str;
                c01702.label = 1;
                Object objExecute$IdentitySDK_release = semanticActionHandler.execute$IdentitySDK_release(semanticAction2, c01702);
                if (objExecute$IdentitySDK_release != coroutine_suspended) {
                    semanticAction = semanticAction2;
                    obj = objExecute$IdentitySDK_release;
                    dSLResponse2 = dSLResponse;
                    map = map3;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Failed to parse semantic action: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(parseSemanticAction),type(" + asString + ")", false, null, 48, null);
                return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.FAILED_TO_PARSE_ACTION_PREFIX + e.getMessage())), null, null, false, 8, null);
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        str = (String) c01702.L$9;
        semanticAction = (SemanticAction) c01702.L$8;
        dSLSemanticAction = (DSLSemanticAction) c01702.L$7;
        jsonObjectResolveParamWrappers = (JsonObject) c01702.L$6;
        map = (Map) c01702.L$5;
        asString2 = (String) c01702.L$4;
        asString = (String) c01702.L$3;
        asJsonObject = (JsonObject) c01702.L$2;
        telemetryEventKey = (TelemetryEventKey) c01702.L$1;
        dSLResponse2 = (DSLResponse) c01702.L$0;
        ResultKt.throwOnFailure(obj);
        TelemetryEventKey telemetryEventKey2 = telemetryEventKey;
        String str3 = str;
        SemanticActionHandler.SemanticActionResult semanticActionResult = (SemanticActionHandler.SemanticActionResult) obj;
        if (semanticActionResult instanceof SemanticActionHandler.SemanticActionResult.Success) {
            Stumper stumper2 = this.stumper;
            LogCategory logCategory2 = LogCategory.DSL;
            Stumper.d$default(stumper2, TAG, "UXProxy FlowControl: Semantic action succeeded with status=success, completing flow locally", logCategory2, null, 8, null);
            boolean z = semanticAction instanceof SemanticAction.Register;
            if (z) {
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, "accountCreated(true)", null, null, 54, null);
                ReentrantLock reentrantLock = this.stateLock;
                reentrantLock.lock();
                try {
                    Map<String, ? extends Object> mapEmptyMap = this.finalSuccessData;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    this.finalSuccessData = MapsKt.plus(mapEmptyMap, TuplesKt.to(UXProxyConstants.FlowControl.ACCOUNT_CREATED_KEY, Boxing.boxBoolean(true)));
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (semanticAction instanceof SemanticAction.ExecuteInvisibleChallenge) {
                this.pendingSecurityChallenge = ((SemanticActionHandler.SemanticActionResult.Success) semanticActionResult).getData().get(UXProxyConstants.InvisibleChallenge.SOLVED_CHALLENGE_RESPONSE_KEY);
            }
            if (semanticAction instanceof SemanticAction.PerformRecaptchaChallenge) {
                this.pendingRecaptchaToken = ((SemanticActionHandler.SemanticActionResult.Success) semanticActionResult).getData().get(UXProxyConstants.RecaptchaChallenge.RECAPTCHA_TOKEN_RESPONSE_KEY);
            }
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.RESULT_KEY, "success")), false, null, 54, null);
            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Semantic action completed flow, calling back to next()", logCategory2, null, 8, null);
            Map<String, Object> mapBuildDataBagUpdates = buildDataBagUpdates(semanticAction, (SemanticActionHandler.SemanticActionResult.Success) semanticActionResult);
            c01702.L$0 = SpillingKt.nullOutSpilledVariable(dSLResponse2);
            c01702.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c01702.L$2 = SpillingKt.nullOutSpilledVariable(asJsonObject);
            c01702.L$3 = SpillingKt.nullOutSpilledVariable(asString);
            c01702.L$4 = SpillingKt.nullOutSpilledVariable(asString2);
            c01702.L$5 = SpillingKt.nullOutSpilledVariable(map);
            c01702.L$6 = SpillingKt.nullOutSpilledVariable(jsonObjectResolveParamWrappers);
            c01702.L$7 = SpillingKt.nullOutSpilledVariable(dSLSemanticAction);
            c01702.L$8 = SpillingKt.nullOutSpilledVariable(semanticAction);
            c01702.L$9 = SpillingKt.nullOutSpilledVariable(str3);
            c01702.L$10 = SpillingKt.nullOutSpilledVariable(semanticActionResult);
            c01702.I$0 = z ? 1 : 0;
            c01702.label = 2;
            Object objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, mapBuildDataBagUpdates, null, null, str3, c01702, 4, null);
            if (objInternalNext$IdentitySDK_release$default != coroutine_suspended) {
                return objInternalNext$IdentitySDK_release$default;
            }
        } else {
            DSLSemanticAction dSLSemanticAction2 = dSLSemanticAction;
            if (!(semanticActionResult instanceof SemanticActionHandler.SemanticActionResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.isClosed.get()) {
                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: Action failure follow-up rejected - flow already closed by done()", LogCategory.DSL, null, 8, null);
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.REASON_KEY, UXProxyConstants.Telemetry.REASON_FLOW_CLOSED)), false, null, 52, null);
                return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.FLOW_CLOSED)), null, null, false, 8, null);
            }
            SemanticActionHandler.SemanticActionResult.Failure failure = (SemanticActionHandler.SemanticActionResult.Failure) semanticActionResult;
            String responseErrorCode = failure.getResponseErrorCode();
            if (responseErrorCode == null) {
                responseErrorCode = UXProxyConstants.SemanticAction.GENERIC_ERROR_CODE;
            }
            Stumper stumper3 = this.stumper;
            SemanticAction semanticAction3 = semanticAction;
            String str4 = "UXProxy FlowControl: Semantic action failed — errorCode: " + responseErrorCode + ", rawBackend: " + failure.getResponseErrorCode() + ", developerMessage: " + failure.getDeveloperMessage();
            LogCategory logCategory3 = LogCategory.DSL;
            Stumper.e$default(stumper3, TAG, str4, logCategory3, null, 8, null);
            TelemetryErrorCategory telemetryErrorCategory = Intrinsics.areEqual(responseErrorCode, TelemetryErrorCode.ERROR_CODE_AUTHORIZATION_CREDENTIALS.getDescription()) ? TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN : TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            Pair pair = TuplesKt.to(UXProxyConstants.Telemetry.RESULT_KEY, "failure");
            Pair pair2 = TuplesKt.to(UXProxyConstants.Telemetry.ERROR_CODE_KEY, responseErrorCode);
            String responseErrorCode2 = failure.getResponseErrorCode();
            if (responseErrorCode2 == null) {
                responseErrorCode2 = UXProxyConstants.Telemetry.UNKNOWN_VALUE;
            }
            List listMutableListOf = CollectionsKt.mutableListOf(new Pair[]{pair, pair2, TuplesKt.to(UXProxyConstants.Telemetry.INTERNAL_CODE_KEY, responseErrorCode2)});
            String developerMessage = failure.getDeveloperMessage();
            if (developerMessage != null) {
                Boxing.boxBoolean(listMutableListOf.add(TuplesKt.to(UXProxyConstants.Telemetry.DETAIL_KEY, StringsKt.trim(new Regex("[(),]").replace(developerMessage, " ")).toString())));
            }
            listMutableListOf.addAll(this.session.telemetryStateSnapshot());
            Telemetry telemetry = this.telemetry;
            TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE;
            Pair[] pairArr = (Pair[]) listMutableListOf.toArray(new Pair[0]);
            Telemetry.finishEvent$default(telemetry, telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, TelemetryUtilsKt.telemetryInfoOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length)), false, null, 48, null);
            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Posting back to DSL after action failure", logCategory3, null, 8, null);
            Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to(dSLSemanticAction2.getType(), responseErrorCode));
            c01702.L$0 = SpillingKt.nullOutSpilledVariable(dSLResponse2);
            c01702.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c01702.L$2 = SpillingKt.nullOutSpilledVariable(asJsonObject);
            c01702.L$3 = SpillingKt.nullOutSpilledVariable(asString);
            c01702.L$4 = SpillingKt.nullOutSpilledVariable(asString2);
            c01702.L$5 = SpillingKt.nullOutSpilledVariable(map);
            c01702.L$6 = SpillingKt.nullOutSpilledVariable(jsonObjectResolveParamWrappers);
            c01702.L$7 = SpillingKt.nullOutSpilledVariable(dSLSemanticAction2);
            c01702.L$8 = SpillingKt.nullOutSpilledVariable(semanticAction3);
            c01702.L$9 = SpillingKt.nullOutSpilledVariable(str3);
            c01702.L$10 = SpillingKt.nullOutSpilledVariable(semanticActionResult);
            c01702.L$11 = SpillingKt.nullOutSpilledVariable(responseErrorCode);
            c01702.L$12 = SpillingKt.nullOutSpilledVariable(telemetryErrorCategory);
            c01702.L$13 = SpillingKt.nullOutSpilledVariable(listMutableListOf);
            c01702.L$14 = SpillingKt.nullOutSpilledVariable(mapMapOf);
            c01702.label = 3;
            Object objInternalNext$IdentitySDK_release = internalNext$IdentitySDK_release(null, null, mapMapOf, str3, c01702);
            if (objInternalNext$IdentitySDK_release != coroutine_suspended) {
                return objInternalNext$IdentitySDK_release;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence handleSemanticAction$lambda$19(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "missing(" + str + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object internalNext$IdentitySDK_release$default(ProxyFlowControl proxyFlowControl, Map map, String str, Map map2, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map2 = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        return proxyFlowControl.internalNext$IdentitySDK_release(map, str, map2, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object obfuscateClientOnlyKeys(Map<String, ? extends Object> map, Continuation<? super Map<String, ? extends Object>> continuation) {
        C01721 c01721;
        wo0.a aVar;
        if (continuation instanceof C01721) {
            c01721 = (C01721) continuation;
            int i = c01721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01721.label = i - Integer.MIN_VALUE;
            } else {
                c01721 = new C01721(continuation);
            }
        } else {
            c01721 = new C01721(continuation);
        }
        Object obj = c01721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01721.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.clientOnlyKeysMutex;
            c01721.L$0 = map;
            c01721.L$1 = aVar;
            c01721.I$0 = 0;
            c01721.label = 1;
            if (aVar.q((Object) null, c01721) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar2 = (wo0.a) c01721.L$1;
            Map<String, ? extends Object> map2 = (Map) c01721.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            map = map2;
        }
        try {
            if (this.clientOnlyKeys.isEmpty()) {
                return map;
            }
            return SensitiveDataObfuscator.INSTANCE.sanitizeMap$IdentitySDK_release(map, CollectionsKt.toList(this.clientOnlyKeys), SetsKt.emptySet());
        } finally {
            aVar.E((Object) null);
        }
    }

    private final StepResult performBack(TelemetryEventKey telemetryEventKey) {
        Object obj;
        JsonObject data;
        JsonElement jsonElement;
        Stumper stumper = this.stumper;
        String str = "UXProxy FlowControl: performBack() called at depth " + this.dataBagStack.count() + ", dslStackSize: " + this.dslStack.size();
        LogCategory logCategory = LogCategory.DSL;
        Stumper.d$default(stumper, TAG, str, logCategory, null, 8, null);
        Stumper.d$default(this.stumper, TAG, "Processing step: " + this.currentStep, logCategory, null, 8, null);
        if (!this.canGoBack) {
            Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: back() called but canGoBack is false", logCategory, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_ACTION, "error(cannotGoBack)", null, null, 48, null);
            return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.CANNOT_GO_BACK)), null, null, false, 8, null);
        }
        if (this.dslStack.isEmpty()) {
            Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: back() called but DSL stack is empty", logCategory, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "error(dslStackEmpty)", null, null, 48, null);
            return new StepResult(MapsKt.mapOf(TuplesKt.to("error", "noPreviousScreen")), null, null, false, 8, null);
        }
        List<DSLFrame> list = this.dslStack;
        list.remove(CollectionsKt.getLastIndex(list));
        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Popped DSL stack (new size: " + this.dslStack.size() + ")", logCategory, null, 8, null);
        DSLFrame dSLFrame = (DSLFrame) CollectionsKt.lastOrNull(this.dslStack);
        if (dSLFrame == null) {
            Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: No previous screen in DSL stack after pop", logCategory, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "error(noPreviousScreen)", null, null, 48, null);
            return new StepResult(MapsKt.mapOf(TuplesKt.to("error", "noPreviousScreen")), null, null, false, 8, null);
        }
        int depth = dSLFrame.getDepth();
        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Restoring dataBagStack to depth " + depth + " (current: " + this.dataBagStack.count() + ")", logCategory, null, 8, null);
        while (this.dataBagStack.count() > depth) {
            this.dataBagStack.pop();
        }
        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: back() restored to depth " + this.dataBagStack.count() + ", dslStackSize: " + this.dslStack.size(), LogCategory.DSL, null, 8, null);
        ReentrantLock reentrantLock = this.stateLock;
        reentrantLock.lock();
        try {
            this.canGoBack = dSLFrame.getCanGoBack();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            try {
                Result.Companion companion = Result.Companion;
                Gson gson = this.gson;
                String flowDSL = dSLFrame.getFlowDSL();
                DSLResponse dSLResponse = (DSLResponse) (gson == null ? gson.fromJson(flowDSL, DSLResponse.class) : GsonInstrumentation.fromJson(gson, flowDSL, DSLResponse.class));
                obj = Result.constructor-impl((dSLResponse == null || (data = dSLResponse.getData()) == null || (jsonElement = data.get("screenType")) == null) ? null : jsonElement.getAsString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str2 = (String) obj;
            Telemetry telemetry = this.telemetry;
            Pair pair = TuplesKt.to(UXProxyConstants.Telemetry.DEPTH_KEY, String.valueOf(this.dataBagStack.count()));
            if (str2 == null) {
                str2 = UXProxyConstants.Telemetry.UNKNOWN_VALUE;
            }
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, null, null, TelemetryUtilsKt.telemetryInfoOf(pair, TuplesKt.to("screenType", str2)), null, null, 54, null);
            return new StepResult(null, dSLFrame.getFlowDSL(), UXProxyConstants.FlowControl.CONTINUE_ACTION, dSLFrame.getCanGoBack());
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final JsonObject resolveParamWrappers(JsonObject actionObject, Map<String, ? extends JSONValue> userData) throws NoWhenBranchMatchedException {
        JsonObject jsonObjectDeepCopy = actionObject.deepCopy();
        JsonObject asJsonObject = jsonObjectDeepCopy.getAsJsonObject(UXProxyConstants.FlowControl.PARAMS_KEY);
        if (asJsonObject == null) {
            Intrinsics.checkNotNull(jsonObjectDeepCopy);
            return jsonObjectDeepCopy;
        }
        Set setEntrySet = asJsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        for (Map.Entry entry : CollectionsKt.toList(setEntrySet)) {
            Intrinsics.checkNotNull(entry);
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement.isJsonObject()) {
                JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                JsonElement jsonElement2 = asJsonObject2.get("type");
                String asString = jsonElement2 != null ? jsonElement2.getAsString() : null;
                JsonElement jsonElement3 = asJsonObject2.get("value");
                if (asString != null && jsonElement3 != null) {
                    if (Intrinsics.areEqual(asString, "value")) {
                        asJsonObject.add(str, jsonElement3);
                    } else if (Intrinsics.areEqual(asString, "key")) {
                        String asString2 = jsonElement3.getAsString();
                        JSONValue jSONValue = userData.get(asString2);
                        if (jSONValue instanceof JSONValue.StringValue) {
                            asJsonObject.addProperty(str, ((JSONValue.StringValue) jSONValue).getValue());
                        } else if (jSONValue instanceof JSONValue.BooleanValue) {
                            asJsonObject.addProperty(str, Boolean.valueOf(((JSONValue.BooleanValue) jSONValue).getValue()));
                        } else if (jSONValue instanceof JSONValue.ObjectValue) {
                            asJsonObject.addProperty(str, ((JSONValue.ObjectValue) jSONValue).toString());
                        } else if (jSONValue instanceof JSONValue.ArrayValue) {
                            asJsonObject.addProperty(str, ((JSONValue.ArrayValue) jSONValue).toString());
                        } else {
                            if (jSONValue != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Data bag missing value for key '" + asString2 + "' (param '" + str + "')", LogCategory.DSL, null, 8, null);
                            List listMutableListOf = CollectionsKt.mutableListOf(new Pair[]{TuplesKt.to(UXProxyConstants.Telemetry.PARAM_KEY, str)});
                            listMutableListOf.addAll(this.session.telemetryStateSnapshot());
                            Telemetry telemetry = this.telemetry;
                            TelemetryEventKey telemetryEventKey = this.passedInTelemetryEventKey;
                            TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
                            TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_INVALID_VALUE;
                            Pair[] pairArr = (Pair[]) listMutableListOf.toArray(new Pair[0]);
                            Telemetry.appendCodes$default(telemetry, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, TelemetryUtilsKt.telemetryInfoOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length)), null, null, 48, null);
                            asJsonObject.addProperty(str, C4Constants.LogDomain.DEFAULT);
                        }
                    } else {
                        Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: Unknown param wrapper type '" + asString + "' for key '" + str + "'", LogCategory.DSL, null, 8, null);
                    }
                }
            }
        }
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        return jsonObjectDeepCopy;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void validateDSLResponse(DSLResponse dslResponse, int depth, TelemetryEventKey telemetryEventKey) throws NoWhenBranchMatchedException {
        if (dslResponse.validate()) {
            return;
        }
        Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: DSL response validation failed at depth " + depth, LogCategory.DSL, null, 8, null);
        String strValidationErrorMessage = dslResponse.validationErrorMessage();
        if (strValidationErrorMessage != null) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, strValidationErrorMessage, null, null, 48, null);
        }
    }

    @Override // com.disney.id.android.uxproxy.FlowControl
    @NotNull
    public StepResult back() {
        Stumper stumper = this.stumper;
        String str = "UXProxy FlowControl: back() called at depth " + this.dataBagStack.count() + ", dslStackSize: " + this.dslStack.size();
        LogCategory logCategory = LogCategory.DSL;
        Stumper.d$default(stumper, TAG, str, logCategory, null, 8, null);
        if (this.isClosed.get()) {
            return closedFlowResult("back()", EventAction.UX_PROXY_BACK, ClosedFlowCaller.INTEGRATOR);
        }
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, this.passedInTelemetryEventKey.getConversationId(), EventAction.UX_PROXY_BACK, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.DIRECTION_KEY, UXProxyConstants.Telemetry.DIRECTION_BACK)), null, null, false, null, null, 248, null);
        if (!this.isProcessing.compareAndSet(false, true)) {
            Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Concurrent back() call blocked - operation already in progress", logCategory, null, 8, null);
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_ACTION, "error(Concurrent back() call blocked)", false, null, 48, null);
            return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.OPERATION_IN_PROGRESS)), null, null, false, 8, null);
        }
        try {
            StepResult stepResultPerformBack = performBack(telemetryEventKeyStartEvent$default);
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
            return stepResultPerformBack;
        } finally {
            this.isProcessing.set(false);
        }
    }

    @Override // com.disney.id.android.uxproxy.FlowControl
    public void done() {
        FlowResult flowResultMapCancellation;
        Stumper stumper = this.stumper;
        LogCategory logCategory = LogCategory.DSL;
        Stumper.d$default(stumper, TAG, "UXProxy FlowControl: done() called - Flow complete", logCategory, null, 8, null);
        if (!this.isClosed.compareAndSet(false, true)) {
            Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: done() ignored - flow already closed", logCategory, null, 8, null);
            return;
        }
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, this.passedInTelemetryEventKey.getConversationId(), EventAction.UX_PROXY_DONE, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.FLOW_KEY, this.flowType.getValue()), TuplesKt.to(UXProxyConstants.Telemetry.DEPTH_KEY, String.valueOf(this.dataBagStack.count()))), null, null, false, null, null, 248, null);
        ReentrantLock reentrantLock = this.stateLock;
        reentrantLock.lock();
        try {
            Map<String, ? extends Object> map = this.finalSuccessData;
            if (map != null) {
                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Flow completed successfully with data: " + map, logCategory, null, 8, null);
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, "done(success)", false, null, 54, null);
                Object obj = map.get(UXProxyConstants.FlowControl.ACCOUNT_CREATED_KEY);
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                flowResultMapCancellation = FlowResultMapper.INSTANCE.mapSuccess(this.flowType, bool != null ? bool.booleanValue() : false);
            } else {
                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Flow completed without success data - user cancelled", logCategory, null, 8, null);
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, "done(cancelled)", false, null, 54, null);
                flowResultMapCancellation = FlowResultMapper.INSTANCE.mapCancellation(this.flowType);
            }
            FlowResult flowResult = flowResultMapCancellation;
            reentrantLock.unlock();
            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Emitting flow result: " + Reflection.getOrCreateKotlinClass(flowResult.getClass()).getSimpleName(), logCategory, null, 8, null);
            i.d(this.defaultScope, (CoroutineContext) null, (r0) null, new C01691(flowResult, null), 3, (Object) null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: getCanGoBack$IdentitySDK_release, reason: from getter */
    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    @NotNull
    public final Set<String> getClientOnlyKeys$IdentitySDK_release() {
        return this.clientOnlyKeys;
    }

    @NotNull
    /* JADX INFO: renamed from: getDataBagStack$IdentitySDK_release, reason: from getter */
    public final DataBagStack getDataBagStack() {
        return this.dataBagStack;
    }

    @NotNull
    public final List<DSLFrame> getDslStack$IdentitySDK_release() {
        return this.dslStack;
    }

    @Nullable
    public final Map<String, Object> getFinalSuccessData$IdentitySDK_release() {
        return this.finalSuccessData;
    }

    @Nullable
    /* JADX INFO: renamed from: getPendingRecaptchaToken$IdentitySDK_release, reason: from getter */
    public final String getPendingRecaptchaToken() {
        return this.pendingRecaptchaToken;
    }

    @Nullable
    /* JADX INFO: renamed from: getPendingSecurityChallenge$IdentitySDK_release, reason: from getter */
    public final String getPendingSecurityChallenge() {
        return this.pendingSecurityChallenge;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:53:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x017b  */
    /* JADX WARN: Code duplicated, block: B:57:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x018e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:63:0x0194  */
    /* JADX WARN: Code duplicated, block: B:64:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Nullable
    public final Object initializeWithFirstScreen$IdentitySDK_release(@Nullable DSLResponse dSLResponse, @NotNull Continuation<? super Unit> continuation) {
        ProxyFlowControl$initializeWithFirstScreen$1 proxyFlowControl$initializeWithFirstScreen$1;
        String asString;
        String str;
        boolean z;
        boolean z2;
        int i;
        Boolean canGoBack;
        JsonElement jsonElement;
        Boolean boolIsPageStackExempt;
        ?? r8;
        ?? r2;
        Gson gson;
        String json;
        boolean z3;
        String str2;
        boolean z4;
        ?? r9;
        DSLResponse dSLResponse2 = dSLResponse;
        if (continuation instanceof ProxyFlowControl$initializeWithFirstScreen$1) {
            proxyFlowControl$initializeWithFirstScreen$1 = (ProxyFlowControl$initializeWithFirstScreen$1) continuation;
            int i2 = proxyFlowControl$initializeWithFirstScreen$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                proxyFlowControl$initializeWithFirstScreen$1.label = i2 - Integer.MIN_VALUE;
            } else {
                proxyFlowControl$initializeWithFirstScreen$1 = new ProxyFlowControl$initializeWithFirstScreen$1(this, continuation);
            }
        } else {
            proxyFlowControl$initializeWithFirstScreen$1 = new ProxyFlowControl$initializeWithFirstScreen$1(this, continuation);
        }
        Object obj = proxyFlowControl$initializeWithFirstScreen$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = proxyFlowControl$initializeWithFirstScreen$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (dSLResponse2 != null) {
                Navigation navigation = dSLResponse2.getNavigation();
                boolean zBooleanValue = (navigation == null || (boolIsPageStackExempt = navigation.isPageStackExempt()) == null) ? false : boolIsPageStackExempt.booleanValue();
                JsonObject data = dSLResponse2.getData();
                asString = (data == null || (jsonElement = data.get("screenType")) == null) ? null : jsonElement.getAsString();
                if (asString != null) {
                    str = asString;
                } else {
                    Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from initial DSL response, using sentinel referrer", LogCategory.DSL, null, 8, null);
                    Telemetry.appendCodes$default(this.telemetry, this.passedInTelemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownInitialScreen)", null, null, 48, null);
                    str = UXProxyConstants.DSLRequest.REFERRER_UNKNOWN;
                }
                DataBag dataBag = new DataBag(MapsKt.emptyMap(), zBooleanValue, str);
                boolean zPush = this.dataBagStack.push(dataBag);
                if (!zPush) {
                    Stumper.e$default(this.stumper, TAG, "Failed to initialize first screen in DataBag stack", null, null, 12, null);
                    Telemetry.appendCodes$default(this.telemetry, this.passedInTelemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "error(databagStackInitFailed),depth(" + this.dataBagStack.count() + ")", null, null, 48, null);
                }
                Navigation navigation2 = dSLResponse2.getNavigation();
                boolean zBooleanValue2 = (navigation2 == null || (canGoBack = navigation2.getCanGoBack()) == null) ? false : canGoBack.booleanValue();
                ReentrantLock reentrantLock = this.stateLock;
                reentrantLock.lock();
                try {
                    this.canGoBack = zBooleanValue2;
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    List<String> clientOnlyKeys = dSLResponse2.getClientOnlyKeys();
                    if (clientOnlyKeys != null) {
                        proxyFlowControl$initializeWithFirstScreen$1.L$0 = SpillingKt.nullOutSpilledVariable(dSLResponse2);
                        proxyFlowControl$initializeWithFirstScreen$1.L$1 = dSLResponse2;
                        proxyFlowControl$initializeWithFirstScreen$1.L$2 = asString;
                        proxyFlowControl$initializeWithFirstScreen$1.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        proxyFlowControl$initializeWithFirstScreen$1.L$4 = SpillingKt.nullOutSpilledVariable(dataBag);
                        proxyFlowControl$initializeWithFirstScreen$1.L$5 = SpillingKt.nullOutSpilledVariable(clientOnlyKeys);
                        z = false;
                        proxyFlowControl$initializeWithFirstScreen$1.I$0 = 0;
                        proxyFlowControl$initializeWithFirstScreen$1.I$1 = zBooleanValue ? 1 : 0;
                        proxyFlowControl$initializeWithFirstScreen$1.Z$0 = zPush;
                        proxyFlowControl$initializeWithFirstScreen$1.I$2 = zBooleanValue2 ? 1 : 0;
                        proxyFlowControl$initializeWithFirstScreen$1.I$3 = 0;
                        z2 = true;
                        proxyFlowControl$initializeWithFirstScreen$1.label = 1;
                        if (accumulateClientOnlyKeys(clientOnlyKeys, proxyFlowControl$initializeWithFirstScreen$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = zBooleanValue ? 1 : 0;
                        r9 = zBooleanValue2;
                    } else {
                        z = false;
                        z2 = true;
                        r2 = zBooleanValue;
                        r8 = zBooleanValue2;
                    }
                    List<DSLFrame> list = this.dslStack;
                    gson = this.gson;
                    if (gson == null) {
                        json = gson.toJson(dSLResponse2);
                    } else {
                        json = GsonInstrumentation.toJson(gson, dSLResponse2);
                    }
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    if (r8 != 0) {
                        z3 = z2;
                    } else {
                        z3 = z;
                    }
                    list.add(new DSLFrame(json, z3, this.dataBagStack.count()));
                    Stumper stumper = this.stumper;
                    if (asString == null) {
                        str2 = "nil";
                    } else {
                        str2 = asString;
                    }
                    if (r2 != 0) {
                        z4 = z2;
                    } else {
                        z4 = z;
                    }
                    Stumper.d$default(stumper, TAG, "UXProxy FlowControl: Initialized with first screen (screenType: " + str2 + ", exempt: " + z4 + ", stackSize: " + this.dataBagStack.count() + ", dslStackSize: " + this.dslStack.size() + ")", LogCategory.DSL, null, 8, null);
                    Telemetry telemetry = this.telemetry;
                    EventAction eventAction = EventAction.UX_PROXY_SHOW;
                    Pair pair = TuplesKt.to(UXProxyConstants.Telemetry.FLOW_KEY, this.flowType.getValue());
                    if (asString == null) {
                        asString = UXProxyConstants.Telemetry.UNKNOWN_VALUE;
                    }
                    Telemetry.startEvent$default(telemetry, this.passedInTelemetryEventKey.getConversationId(), eventAction, TelemetryUtilsKt.telemetryInfoOf(pair, TuplesKt.to("screenType", asString)), null, null, true, null, null, 216, null);
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i4 = proxyFlowControl$initializeWithFirstScreen$1.I$2;
        i = proxyFlowControl$initializeWithFirstScreen$1.I$1;
        asString = (String) proxyFlowControl$initializeWithFirstScreen$1.L$2;
        DSLResponse dSLResponse3 = (DSLResponse) proxyFlowControl$initializeWithFirstScreen$1.L$1;
        ResultKt.throwOnFailure(obj);
        z2 = true;
        r9 = i4;
        dSLResponse2 = dSLResponse3;
        z = false;
        r2 = i;
        r8 = r9;
        List<DSLFrame> list2 = this.dslStack;
        gson = this.gson;
        if (gson == null) {
            json = gson.toJson(dSLResponse2);
        } else {
            json = GsonInstrumentation.toJson(gson, dSLResponse2);
        }
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        if (r8 != 0) {
            z3 = z2;
        } else {
            z3 = z;
        }
        list2.add(new DSLFrame(json, z3, this.dataBagStack.count()));
        Stumper stumper2 = this.stumper;
        if (asString == null) {
            str2 = "nil";
        } else {
            str2 = asString;
        }
        if (r2 != 0) {
            z4 = z2;
        } else {
            z4 = z;
        }
        Stumper.d$default(stumper2, TAG, "UXProxy FlowControl: Initialized with first screen (screenType: " + str2 + ", exempt: " + z4 + ", stackSize: " + this.dataBagStack.count() + ", dslStackSize: " + this.dslStack.size() + ")", LogCategory.DSL, null, 8, null);
        Telemetry telemetry2 = this.telemetry;
        EventAction eventAction2 = EventAction.UX_PROXY_SHOW;
        Pair pair2 = TuplesKt.to(UXProxyConstants.Telemetry.FLOW_KEY, this.flowType.getValue());
        if (asString == null) {
            asString = UXProxyConstants.Telemetry.UNKNOWN_VALUE;
        }
        Telemetry.startEvent$default(telemetry2, this.passedInTelemetryEventKey.getConversationId(), eventAction2, TelemetryUtilsKt.telemetryInfoOf(pair2, TuplesKt.to("screenType", asString)), null, null, true, null, null, 216, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:105:0x051d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0551  */
    /* JADX WARN: Code duplicated, block: B:109:0x0555 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x0652  */
    /* JADX WARN: Code duplicated, block: B:127:0x065d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0675  */
    /* JADX WARN: Code duplicated, block: B:131:0x0677  */
    /* JADX WARN: Code duplicated, block: B:133:0x0681  */
    /* JADX WARN: Code duplicated, block: B:135:0x0684 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0935  */
    /* JADX WARN: Code duplicated, block: B:208:0x0945  */
    /* JADX WARN: Code duplicated, block: B:210:0x094b  */
    /* JADX WARN: Code duplicated, block: B:213:0x0956  */
    /* JADX WARN: Code duplicated, block: B:215:0x0959  */
    /* JADX WARN: Code duplicated, block: B:218:0x09d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:221:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:224:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:227:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:228:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:231:0x0a80  */
    /* JADX WARN: Code duplicated, block: B:238:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0a9f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:243:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:248:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0383  */
    /* JADX WARN: Code duplicated, block: B:55:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0497  */
    /* JADX WARN: Code duplicated, block: B:75:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:85:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:87:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:90:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:92:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x04f7  */
    /* JADX WARN: Instruction removed from duplicated block: B:227:0x0a30, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:242:0x0aab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:248:0x0b12, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [int] */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r13v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v33, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v40, types: [java.lang.StringBuilder] */
    @Nullable
    public final Object internalNext$IdentitySDK_release(@Nullable Map<String, ? extends Object> map, @Nullable String str, @Nullable Map<String, String> map2, @Nullable String str2, @NotNull Continuation<? super StepResult> continuation) throws NoWhenBranchMatchedException {
        ProxyFlowControl$internalNext$1 proxyFlowControl$internalNext$1;
        int iCount;
        String str3;
        Object obj;
        Map<String, ? extends Object> map3;
        TelemetryEventKey telemetryEventKey;
        Object obj2;
        String str4;
        String str5;
        String str6;
        Object obj3;
        Object obj4;
        String str7;
        ProxyFlowControl$internalNext$1 proxyFlowControl$internalNext$2;
        Object obj5;
        TelemetryEventKey telemetryEventKey2;
        Map<String, ? extends Object> map4;
        String str8;
        Map<String, ? extends Object> map5;
        String str9;
        Map<String, String> map6;
        int i;
        Map<String, ? extends Object> map7;
        ServiceDSLResult serviceDSLResult;
        Map<String, String> map8;
        TelemetryEventKey telemetryEventKey3;
        DSLResponse dslResponse;
        ServiceDSLResult serviceDSLResult2;
        TelemetryEventKey telemetryEventKey4;
        Map<String, ? extends Object> map9;
        ServiceDSLResult serviceDSLResult3;
        TelemetryEventKey telemetryEventKey5;
        Map<String, String> map10;
        String str10;
        Map<String, ? extends Object> map11;
        ServiceDSLResult serviceDSLResult4;
        LogCategory logCategory;
        Navigation navigation;
        ?? BooleanValue;
        DSLResponseType responseType;
        DSLResponseType dSLResponseType;
        Map<String, ? extends Object> map12;
        JsonObject data;
        String asString;
        JsonElement jsonElement;
        String str11;
        int i2;
        String str12;
        Object obj6;
        int i3;
        String str13;
        String str14;
        int i4;
        DSLResponseType responseType2;
        int i5;
        StepResult stepResult;
        TelemetryEventKey telemetryEventKey6;
        Object obj7;
        int i6;
        TelemetryEventKey telemetryEventKey7;
        boolean zBooleanValue;
        JsonObject data2;
        String asString2;
        LogCategory logCategory2;
        Navigation navigation2;
        ReentrantLock reentrantLock;
        Gson gson;
        String json;
        Boolean canGoBack;
        JsonElement jsonElement2;
        JsonObject data3;
        ?? r12;
        Object objInternalNext$IdentitySDK_release$default;
        JsonElement jsonElement3;
        boolean asBoolean;
        TelemetryEventKey telemetryEventKey8;
        JsonElement jsonElement4;
        Map mapEmptyMap;
        Set setEntrySet;
        String string;
        JsonElement jsonElement5;
        JsonObject data4;
        String strJoinToString$default;
        JsonObject asJsonObject;
        Set setKeySet;
        JsonObject data5;
        boolean asBoolean2;
        JsonElement jsonElement6;
        Boolean boolIsPageStackExempt;
        Map<String, ? extends Object> map13 = map;
        Map<String, String> map14 = map2;
        if (continuation instanceof ProxyFlowControl$internalNext$1) {
            proxyFlowControl$internalNext$1 = (ProxyFlowControl$internalNext$1) continuation;
            int i7 = proxyFlowControl$internalNext$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                proxyFlowControl$internalNext$1.label = i7 - Integer.MIN_VALUE;
            } else {
                proxyFlowControl$internalNext$1 = new ProxyFlowControl$internalNext$1(this, continuation);
            }
        } else {
            proxyFlowControl$internalNext$1 = new ProxyFlowControl$internalNext$1(this, continuation);
        }
        Object objHandleSemanticAction = proxyFlowControl$internalNext$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = proxyFlowControl$internalNext$1.label;
        String str15 = UXProxyConstants.Telemetry.DEPTH_KEY;
        if (i8 != 0) {
            if (i8 == 1) {
                int i9 = proxyFlowControl$internalNext$1.I$0;
                Map<String, ? extends Object> map15 = (Map) proxyFlowControl$internalNext$1.L$6;
                TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) proxyFlowControl$internalNext$1.L$5;
                String str16 = (String) proxyFlowControl$internalNext$1.L$4;
                String str17 = (String) proxyFlowControl$internalNext$1.L$3;
                Map<String, String> map16 = (Map) proxyFlowControl$internalNext$1.L$2;
                String str18 = (String) proxyFlowControl$internalNext$1.L$1;
                Map<String, ? extends Object> map17 = (Map) proxyFlowControl$internalNext$1.L$0;
                ResultKt.throwOnFailure(objHandleSemanticAction);
                map3 = map15;
                str5 = str17;
                obj = "error";
                str3 = str16;
                telemetryEventKey = telemetryEventKey9;
                obj2 = objHandleSemanticAction;
                map14 = map16;
                str4 = str18;
                iCount = i9;
                map13 = map17;
            } else {
                if (i8 == 2) {
                    int i10 = proxyFlowControl$internalNext$1.I$0;
                    String str19 = (String) proxyFlowControl$internalNext$1.L$9;
                    String str20 = (String) proxyFlowControl$internalNext$1.L$8;
                    Map<String, ? extends Object> map18 = (Map) proxyFlowControl$internalNext$1.L$7;
                    Map<String, ? extends Object> map19 = (Map) proxyFlowControl$internalNext$1.L$6;
                    TelemetryEventKey telemetryEventKey10 = (TelemetryEventKey) proxyFlowControl$internalNext$1.L$5;
                    String str21 = (String) proxyFlowControl$internalNext$1.L$4;
                    str9 = (String) proxyFlowControl$internalNext$1.L$3;
                    Map<String, String> map20 = (Map) proxyFlowControl$internalNext$1.L$2;
                    String str22 = (String) proxyFlowControl$internalNext$1.L$1;
                    Map<String, ? extends Object> map21 = (Map) proxyFlowControl$internalNext$1.L$0;
                    ResultKt.throwOnFailure(objHandleSemanticAction);
                    str6 = str19;
                    telemetryEventKey2 = telemetryEventKey10;
                    str4 = str22;
                    obj5 = objHandleSemanticAction;
                    map4 = map18;
                    map7 = map21;
                    proxyFlowControl$internalNext$2 = proxyFlowControl$internalNext$1;
                    str7 = ERRORS_KEY;
                    obj4 = "error";
                    str3 = str21;
                    i = i10;
                    map5 = map19;
                    str8 = str20;
                    obj3 = coroutine_suspended;
                    map6 = map20;
                    serviceDSLResult = (ServiceDSLResult) obj5;
                    if (this.isClosed.get()) {
                        Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: Discarding DSL response - flow closed by done() during POST", LogCategory.DSL, null, 8, null);
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.REASON_KEY, UXProxyConstants.Telemetry.REASON_FLOW_CLOSED)), false, null, 52, null);
                        return new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, UXProxyConstants.FlowControl.FLOW_CLOSED)), null, null, false, 8, null);
                    }
                    map8 = map6;
                    telemetryEventKey3 = telemetryEventKey2;
                    dslResponse = serviceDSLResult.getDslResponse();
                    if (serviceDSLResult.getError() == null || dslResponse == null) {
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "missing(dsl),depth(" + this.dataBagStack.count() + ")", false, null, 48, null);
                        return new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, UXProxyConstants.FlowControl.FAILED_TO_RETRIEVE_DSL)), null, null, false, 8, null);
                    }
                    validateDSLResponse(dslResponse, this.dataBagStack.count(), telemetryEventKey3);
                    List<String> clientOnlyKeys = dslResponse.getClientOnlyKeys();
                    if (clientOnlyKeys != null) {
                        proxyFlowControl$internalNext$2.L$0 = map7;
                        map9 = map7;
                        proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                        proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                        proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                        proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                        proxyFlowControl$internalNext$2.L$5 = telemetryEventKey3;
                        proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                        proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map4);
                        proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                        proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                        proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult);
                        proxyFlowControl$internalNext$2.L$11 = dslResponse;
                        proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(clientOnlyKeys);
                        proxyFlowControl$internalNext$2.I$0 = i;
                        proxyFlowControl$internalNext$2.I$1 = 0;
                        proxyFlowControl$internalNext$2.label = 3;
                        if (accumulateClientOnlyKeys(clientOnlyKeys, proxyFlowControl$internalNext$2) != obj3) {
                            serviceDSLResult3 = serviceDSLResult;
                            telemetryEventKey5 = telemetryEventKey3;
                            map10 = map8;
                            Unit unit = Unit.INSTANCE;
                            map8 = map10;
                            telemetryEventKey4 = telemetryEventKey5;
                            serviceDSLResult2 = serviceDSLResult3;
                            map7 = map9;
                        }
                        return obj3;
                    }
                    serviceDSLResult2 = serviceDSLResult;
                    telemetryEventKey4 = telemetryEventKey3;
                    Stumper stumper = this.stumper;
                    DSLResponseType responseType3 = dslResponse.getResponseType();
                    map11 = map7;
                    StringBuilder sb = new StringBuilder();
                    serviceDSLResult4 = serviceDSLResult2;
                    sb.append("UXProxy FlowControl: Response type: ");
                    sb.append(responseType3);
                    String string2 = sb.toString();
                    logCategory = LogCategory.DSL;
                    Stumper.d$default(stumper, TAG, string2, logCategory, null, 8, null);
                    navigation = dslResponse.getNavigation();
                    if (navigation != null) {
                        BooleanValue = 0;
                    } else {
                        BooleanValue = 0;
                    }
                    responseType = dslResponse.getResponseType();
                    dSLResponseType = DSLResponseType.FORM_SUBMIT;
                    map12 = map4;
                    if (responseType == dSLResponseType) {
                        data = dslResponse.getData();
                        if (data != null) {
                        }
                        asString = null;
                        str11 = str4;
                        if (dslResponse.getResponseType() != dSLResponseType) {
                            i2 = 0;
                        } else {
                            data5 = dslResponse.getData();
                            if (data5 != null) {
                                asBoolean2 = false;
                            } else {
                                asBoolean2 = false;
                            }
                            if (asBoolean2) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                        }
                        str12 = str3;
                        if (dslResponse.getResponseType() != dSLResponseType) {
                            data4 = dslResponse.getData();
                            if (data4 != null) {
                                strJoinToString$default = "none";
                            } else {
                                strJoinToString$default = "none";
                            }
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=" + (i2 ^ 1) + ", errorFields=[" + strJoinToString$default + "]", logCategory, null, 8, null);
                        }
                        if (map11 == null) {
                            obj6 = obj3;
                            i3 = i2;
                            str13 = str9;
                            str14 = str10;
                            i4 = 2;
                            if (i3 != 0) {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                            }
                        } else {
                            obj6 = obj3;
                            i3 = i2;
                            str13 = str9;
                            str14 = str10;
                            i4 = 2;
                            if (i3 != 0) {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                            }
                        }
                        responseType2 = dslResponse.getResponseType();
                        if (responseType2 == null) {
                            i5 = -1;
                        } else {
                            i5 = WhenMappings.$EnumSwitchMapping$0[responseType2.ordinal()];
                        }
                        if (i5 == -1) {
                            if (i5 == 1) {
                                obj7 = obj6;
                                i6 = i3;
                                telemetryEventKey7 = telemetryEventKey4;
                                zBooleanValue = false;
                                if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                    data3 = dslResponse.getData();
                                    if (data3 != null) {
                                        r12 = 0;
                                    } else {
                                        r12 = 0;
                                    }
                                    if (r12 != 0) {
                                        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                        proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                        proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                        proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                        proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                        proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                        proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                        proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                        proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                        proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                        proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                        proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                        proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                        proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                        proxyFlowControl$internalNext$2.I$0 = i;
                                        proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                        proxyFlowControl$internalNext$2.I$2 = i6;
                                        proxyFlowControl$internalNext$2.I$3 = r12;
                                        proxyFlowControl$internalNext$2.label = 4;
                                        objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                        if (objInternalNext$IdentitySDK_release$default == obj7) {
                                            r12 = asBoolean;
                                            return obj7;
                                        }
                                        r12 = asBoolean;
                                        return objInternalNext$IdentitySDK_release$default;
                                    }
                                }
                                r12 = asBoolean;
                                int iCount2 = this.dataBagStack.count();
                                data2 = dslResponse.getData();
                                if (data2 != null) {
                                    asString2 = null;
                                } else {
                                    asString2 = null;
                                }
                                logCategory2 = LogCategory.DSL;
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount2 + ", depth: " + i + str14, logCategory2, null, 8, null);
                                if (asString2 == null) {
                                    Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                    telemetryEventKey4 = telemetryEventKey7;
                                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                                } else {
                                    telemetryEventKey4 = telemetryEventKey7;
                                }
                                navigation2 = dslResponse.getNavigation();
                                if (navigation2 != null) {
                                    zBooleanValue = canGoBack.booleanValue();
                                }
                                reentrantLock = this.stateLock;
                                reentrantLock.lock();
                                this.canGoBack = zBooleanValue;
                                Unit unit2 = Unit.INSTANCE;
                                reentrantLock.unlock();
                                gson = this.gson;
                                if (gson == null) {
                                    json = gson.toJson(dslResponse);
                                } else {
                                    json = GsonInstrumentation.toJson(gson, dslResponse);
                                }
                                if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                    List<DSLFrame> list = this.dslStack;
                                    Intrinsics.checkNotNull(json);
                                    list.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                                } else {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                                }
                                stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                            } else {
                                obj7 = obj6;
                                i6 = i3;
                                telemetryEventKey7 = telemetryEventKey4;
                                zBooleanValue = false;
                                if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                    data3 = dslResponse.getData();
                                    if (data3 != null) {
                                        r12 = 0;
                                    } else {
                                        r12 = 0;
                                    }
                                    if (r12 != 0) {
                                        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                        proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                        proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                        proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                        proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                        proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                        proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                        proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                        proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                        proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                        proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                        proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                        proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                        proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                        proxyFlowControl$internalNext$2.I$0 = i;
                                        proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                        proxyFlowControl$internalNext$2.I$2 = i6;
                                        proxyFlowControl$internalNext$2.I$3 = r12;
                                        proxyFlowControl$internalNext$2.label = 4;
                                        objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                        if (objInternalNext$IdentitySDK_release$default == obj7) {
                                            r12 = asBoolean;
                                            return obj7;
                                        }
                                        r12 = asBoolean;
                                        return objInternalNext$IdentitySDK_release$default;
                                    }
                                }
                                r12 = asBoolean;
                                int iCount3 = this.dataBagStack.count();
                                data2 = dslResponse.getData();
                                if (data2 != null) {
                                    asString2 = null;
                                } else {
                                    asString2 = null;
                                }
                                logCategory2 = LogCategory.DSL;
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount3 + ", depth: " + i + str14, logCategory2, null, 8, null);
                                if (asString2 == null) {
                                    Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                    telemetryEventKey4 = telemetryEventKey7;
                                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                                } else {
                                    telemetryEventKey4 = telemetryEventKey7;
                                }
                                navigation2 = dslResponse.getNavigation();
                                if (navigation2 != null) {
                                    zBooleanValue = canGoBack.booleanValue();
                                }
                                reentrantLock = this.stateLock;
                                reentrantLock.lock();
                                this.canGoBack = zBooleanValue;
                                Unit unit3 = Unit.INSTANCE;
                                reentrantLock.unlock();
                                gson = this.gson;
                                if (gson == null) {
                                    json = gson.toJson(dslResponse);
                                } else {
                                    json = GsonInstrumentation.toJson(gson, dslResponse);
                                }
                                if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                    List<DSLFrame> list2 = this.dslStack;
                                    Intrinsics.checkNotNull(json);
                                    list2.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                                } else {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                                }
                                stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                            }
                            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                            return stepResult;
                        }
                        Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Unknown response type: " + dslResponse.getType(), LogCategory.DSL, null, 8, null);
                        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(unknownResponseType:" + dslResponse.getType() + "),depth(" + this.dataBagStack.count() + str14, null, null, 48, null);
                        String type = dslResponse.getType();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(UXProxyConstants.FlowControl.UNKNOWN_RESPONSE_TYPE_PREFIX);
                        sb2.append(type);
                        stepResult = new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, sb2.toString())), null, null, false, 8, null);
                        telemetryEventKey6 = telemetryEventKey4;
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                        return stepResult;
                    }
                    asString = this.dataBagStack.top().getReferrer();
                    str11 = str4;
                    if (dslResponse.getResponseType() != dSLResponseType) {
                        i2 = 0;
                    } else {
                        data5 = dslResponse.getData();
                        if (data5 != null) {
                            asBoolean2 = false;
                        } else {
                            asBoolean2 = false;
                        }
                        if (asBoolean2) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                    }
                    str12 = str3;
                    if (dslResponse.getResponseType() != dSLResponseType) {
                        data4 = dslResponse.getData();
                        if (data4 != null) {
                            strJoinToString$default = "none";
                        } else {
                            strJoinToString$default = "none";
                        }
                        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=" + (i2 ^ 1) + ", errorFields=[" + strJoinToString$default + "]", logCategory, null, 8, null);
                    }
                    if (map11 == null) {
                        obj6 = obj3;
                        i3 = i2;
                        str13 = str9;
                        str14 = str10;
                        i4 = 2;
                        if (i3 != 0) {
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                        }
                    } else {
                        obj6 = obj3;
                        i3 = i2;
                        str13 = str9;
                        str14 = str10;
                        i4 = 2;
                        if (i3 != 0) {
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                        }
                    }
                    responseType2 = dslResponse.getResponseType();
                    if (responseType2 == null) {
                        i5 = -1;
                    } else {
                        i5 = WhenMappings.$EnumSwitchMapping$0[responseType2.ordinal()];
                    }
                    if (i5 == -1) {
                        if (i5 == 1) {
                            obj7 = obj6;
                            i6 = i3;
                            telemetryEventKey7 = telemetryEventKey4;
                            zBooleanValue = false;
                            if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                data3 = dslResponse.getData();
                                if (data3 != null) {
                                    r12 = 0;
                                } else {
                                    r12 = 0;
                                }
                                if (r12 != 0) {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                    proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                    proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                    proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                    proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                    proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                    proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                    proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                    proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                    proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                    proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                    proxyFlowControl$internalNext$2.I$0 = i;
                                    proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                    proxyFlowControl$internalNext$2.I$2 = i6;
                                    proxyFlowControl$internalNext$2.I$3 = r12;
                                    proxyFlowControl$internalNext$2.label = 4;
                                    objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                    if (objInternalNext$IdentitySDK_release$default == obj7) {
                                        r12 = asBoolean;
                                        return obj7;
                                    }
                                    r12 = asBoolean;
                                    return objInternalNext$IdentitySDK_release$default;
                                }
                            }
                            r12 = asBoolean;
                            int iCount4 = this.dataBagStack.count();
                            data2 = dslResponse.getData();
                            if (data2 != null) {
                                asString2 = null;
                            } else {
                                asString2 = null;
                            }
                            logCategory2 = LogCategory.DSL;
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount4 + ", depth: " + i + str14, logCategory2, null, 8, null);
                            if (asString2 == null) {
                                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                telemetryEventKey4 = telemetryEventKey7;
                                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                            } else {
                                telemetryEventKey4 = telemetryEventKey7;
                            }
                            navigation2 = dslResponse.getNavigation();
                            if (navigation2 != null) {
                                zBooleanValue = canGoBack.booleanValue();
                            }
                            reentrantLock = this.stateLock;
                            reentrantLock.lock();
                            this.canGoBack = zBooleanValue;
                            Unit unit4 = Unit.INSTANCE;
                            reentrantLock.unlock();
                            gson = this.gson;
                            if (gson == null) {
                                json = gson.toJson(dslResponse);
                            } else {
                                json = GsonInstrumentation.toJson(gson, dslResponse);
                            }
                            if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                List<DSLFrame> list3 = this.dslStack;
                                Intrinsics.checkNotNull(json);
                                list3.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                            } else {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                            }
                            stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                        } else {
                            obj7 = obj6;
                            i6 = i3;
                            telemetryEventKey7 = telemetryEventKey4;
                            zBooleanValue = false;
                            if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                data3 = dslResponse.getData();
                                if (data3 != null) {
                                    r12 = 0;
                                } else {
                                    r12 = 0;
                                }
                                if (r12 != 0) {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                    proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                    proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                    proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                    proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                    proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                    proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                    proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                    proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                    proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                    proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                    proxyFlowControl$internalNext$2.I$0 = i;
                                    proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                    proxyFlowControl$internalNext$2.I$2 = i6;
                                    proxyFlowControl$internalNext$2.I$3 = r12;
                                    proxyFlowControl$internalNext$2.label = 4;
                                    objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                    if (objInternalNext$IdentitySDK_release$default == obj7) {
                                        r12 = asBoolean;
                                        return obj7;
                                    }
                                    r12 = asBoolean;
                                    return objInternalNext$IdentitySDK_release$default;
                                }
                            }
                            r12 = asBoolean;
                            int iCount5 = this.dataBagStack.count();
                            data2 = dslResponse.getData();
                            if (data2 != null) {
                                asString2 = null;
                            } else {
                                asString2 = null;
                            }
                            logCategory2 = LogCategory.DSL;
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount5 + ", depth: " + i + str14, logCategory2, null, 8, null);
                            if (asString2 == null) {
                                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                telemetryEventKey4 = telemetryEventKey7;
                                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                            } else {
                                telemetryEventKey4 = telemetryEventKey7;
                            }
                            navigation2 = dslResponse.getNavigation();
                            if (navigation2 != null) {
                                zBooleanValue = canGoBack.booleanValue();
                            }
                            reentrantLock = this.stateLock;
                            reentrantLock.lock();
                            this.canGoBack = zBooleanValue;
                            Unit unit5 = Unit.INSTANCE;
                            reentrantLock.unlock();
                            gson = this.gson;
                            if (gson == null) {
                                json = gson.toJson(dslResponse);
                            } else {
                                json = GsonInstrumentation.toJson(gson, dslResponse);
                            }
                            if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                List<DSLFrame> list4 = this.dslStack;
                                Intrinsics.checkNotNull(json);
                                list4.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                            } else {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                            }
                            stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                        }
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                        return stepResult;
                    }
                    Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Unknown response type: " + dslResponse.getType(), LogCategory.DSL, null, 8, null);
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(unknownResponseType:" + dslResponse.getType() + "),depth(" + this.dataBagStack.count() + str14, null, null, 48, null);
                    String type2 = dslResponse.getType();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(UXProxyConstants.FlowControl.UNKNOWN_RESPONSE_TYPE_PREFIX);
                    sb3.append(type2);
                    stepResult = new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, sb3.toString())), null, null, false, 8, null);
                    telemetryEventKey6 = telemetryEventKey4;
                    Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                    return stepResult;
                }
                if (i8 == 3) {
                    int i11 = proxyFlowControl$internalNext$1.I$0;
                    DSLResponse dSLResponse = (DSLResponse) proxyFlowControl$internalNext$1.L$11;
                    ServiceDSLResult serviceDSLResult5 = (ServiceDSLResult) proxyFlowControl$internalNext$1.L$10;
                    String str23 = (String) proxyFlowControl$internalNext$1.L$9;
                    str8 = (String) proxyFlowControl$internalNext$1.L$8;
                    Map<String, ? extends Object> map22 = (Map) proxyFlowControl$internalNext$1.L$7;
                    map5 = (Map) proxyFlowControl$internalNext$1.L$6;
                    TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) proxyFlowControl$internalNext$1.L$5;
                    String str24 = (String) proxyFlowControl$internalNext$1.L$4;
                    String str25 = (String) proxyFlowControl$internalNext$1.L$3;
                    Map<String, String> map23 = (Map) proxyFlowControl$internalNext$1.L$2;
                    String str26 = (String) proxyFlowControl$internalNext$1.L$1;
                    Map<String, ? extends Object> map24 = (Map) proxyFlowControl$internalNext$1.L$0;
                    ResultKt.throwOnFailure(objHandleSemanticAction);
                    i = i11;
                    obj3 = coroutine_suspended;
                    dslResponse = dSLResponse;
                    proxyFlowControl$internalNext$2 = proxyFlowControl$internalNext$1;
                    str7 = ERRORS_KEY;
                    serviceDSLResult3 = serviceDSLResult5;
                    map9 = map24;
                    str6 = str23;
                    str15 = UXProxyConstants.Telemetry.DEPTH_KEY;
                    str10 = ")";
                    map4 = map22;
                    obj4 = "error";
                    telemetryEventKey5 = telemetryEventKey11;
                    str4 = str26;
                    str3 = str24;
                    str9 = str25;
                    map10 = map23;
                    Unit unit6 = Unit.INSTANCE;
                    map8 = map10;
                    telemetryEventKey4 = telemetryEventKey5;
                    serviceDSLResult2 = serviceDSLResult3;
                    map7 = map9;
                    Stumper stumper2 = this.stumper;
                    DSLResponseType responseType4 = dslResponse.getResponseType();
                    map11 = map7;
                    StringBuilder sb4 = new StringBuilder();
                    serviceDSLResult4 = serviceDSLResult2;
                    sb4.append("UXProxy FlowControl: Response type: ");
                    sb4.append(responseType4);
                    String string3 = sb4.toString();
                    logCategory = LogCategory.DSL;
                    Stumper.d$default(stumper2, TAG, string3, logCategory, null, 8, null);
                    navigation = dslResponse.getNavigation();
                    if (navigation != null || (boolIsPageStackExempt = navigation.isPageStackExempt()) == null) {
                        BooleanValue = 0;
                    } else {
                        BooleanValue = boolIsPageStackExempt.booleanValue();
                    }
                    responseType = dslResponse.getResponseType();
                    dSLResponseType = DSLResponseType.FORM_SUBMIT;
                    map12 = map4;
                    if (responseType == dSLResponseType) {
                        data = dslResponse.getData();
                        if (data != null || (jsonElement = data.get("screenType")) == null) {
                            asString = null;
                        } else {
                            asString = jsonElement.getAsString();
                        }
                        str11 = str4;
                        if (dslResponse.getResponseType() != dSLResponseType) {
                            i2 = 0;
                        } else {
                            data5 = dslResponse.getData();
                            if (data5 != null || (jsonElement6 = data5.get("success")) == null) {
                                asBoolean2 = false;
                            } else {
                                asBoolean2 = jsonElement6.getAsBoolean();
                            }
                            if (asBoolean2) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                        }
                        str12 = str3;
                        if (dslResponse.getResponseType() != dSLResponseType) {
                            data4 = dslResponse.getData();
                            if (data4 != null || (asJsonObject = data4.getAsJsonObject(str7)) == null || (setKeySet = asJsonObject.keySet()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(setKeySet, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) {
                                strJoinToString$default = "none";
                            }
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=" + (i2 ^ 1) + ", errorFields=[" + strJoinToString$default + "]", logCategory, null, 8, null);
                        }
                        if (map11 == null && i2 == 0) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<Map.Entry<String, ? extends Object>> it = map11.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry<String, ? extends Object> next = it.next();
                                String key = next.getKey();
                                Iterator<Map.Entry<String, ? extends Object>> it2 = it;
                                Object obj8 = obj3;
                                int i12 = i2;
                                String str27 = str9;
                                JSONValue jSONValueFrom$default = JSONValue.Companion.from$default(JSONValue.INSTANCE, next.getValue(), 0, 2, null);
                                Pair pair = jSONValueFrom$default != null ? TuplesKt.to(key, jSONValueFrom$default) : null;
                                if (pair != null) {
                                    arrayList.add(pair);
                                }
                                it = it2;
                                str9 = str27;
                                obj3 = obj8;
                                i2 = i12;
                            }
                            obj6 = obj3;
                            i3 = i2;
                            str13 = str9;
                            i4 = 2;
                            if (!this.dataBagStack.push(new DataBag(MapsKt.toMap(arrayList), BooleanValue, asString))) {
                                Stumper.e$default(this.stumper, TAG, "DataBag stack overflow at depth " + this.dataBagStack.count(), null, null, 12, null);
                                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "error(databagStackOverflow),depth(" + this.dataBagStack.count() + str10, false, null, 48, null);
                                return new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, UXProxyConstants.FlowControl.FLOW_DEPTH_EXCEEDED)), null, null, false, 8, null);
                            }
                            str14 = str10;
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed new DataBag (exempt: " + BooleanValue + ", referrer: " + asString + str14, LogCategory.DSL, null, 8, null);
                        } else {
                            obj6 = obj3;
                            i3 = i2;
                            str13 = str9;
                            str14 = str10;
                            i4 = 2;
                            if (i3 != 0) {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                            }
                        }
                        responseType2 = dslResponse.getResponseType();
                        if (responseType2 == null) {
                            i5 = -1;
                        } else {
                            i5 = WhenMappings.$EnumSwitchMapping$0[responseType2.ordinal()];
                        }
                        if (i5 == -1) {
                            Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Unknown response type: " + dslResponse.getType(), LogCategory.DSL, null, 8, null);
                            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(unknownResponseType:" + dslResponse.getType() + "),depth(" + this.dataBagStack.count() + str14, null, null, 48, null);
                            String type3 = dslResponse.getType();
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(UXProxyConstants.FlowControl.UNKNOWN_RESPONSE_TYPE_PREFIX);
                            sb5.append(type3);
                            stepResult = new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, sb5.toString())), null, null, false, 8, null);
                        } else {
                            if (i5 == 1 && i5 != i4) {
                                if (i5 == 3) {
                                    TelemetryEventKey telemetryEventKey12 = telemetryEventKey4;
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Handling semantic action (no stack push, depth: " + this.dataBagStack.count() + str14, LogCategory.DSL, null, 8, null);
                                    proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                    proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                    proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                    proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    proxyFlowControl$internalNext$2.L$5 = telemetryEventKey12;
                                    proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                    proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                    proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                    proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                    proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                    proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                    proxyFlowControl$internalNext$2.I$0 = i;
                                    proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                    proxyFlowControl$internalNext$2.I$2 = i3;
                                    proxyFlowControl$internalNext$2.label = 5;
                                    objHandleSemanticAction = handleSemanticAction(dslResponse, proxyFlowControl$internalNext$2);
                                    Object obj9 = obj6;
                                    if (objHandleSemanticAction == obj9) {
                                        return obj9;
                                    }
                                    telemetryEventKey8 = telemetryEventKey12;
                                } else {
                                    if (i5 != 4) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Stumper stumper3 = this.stumper;
                                    LogCategory logCategory3 = LogCategory.DSL;
                                    Stumper.d$default(stumper3, TAG, "UXProxy FlowControl: Handling final state", logCategory3, null, 8, null);
                                    JsonObject data6 = dslResponse.getData();
                                    if ((data6 == null || (jsonElement5 = data6.get("success")) == null) ? false : jsonElement5.getAsBoolean()) {
                                        JsonObject asJsonObject2 = dslResponse.getData().getAsJsonObject(UXProxyConstants.FlowControl.SUCCESS_DATA_KEY);
                                        if (asJsonObject2 == null || (setEntrySet = asJsonObject2.entrySet()) == null) {
                                            mapEmptyMap = MapsKt.emptyMap();
                                        } else {
                                            Set<Map.Entry> set = setEntrySet;
                                            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
                                            for (Map.Entry entry : set) {
                                                Object key2 = entry.getKey();
                                                JsonElement jsonElement7 = (JsonElement) entry.getValue();
                                                if (jsonElement7 == null || (string = jsonElement7.getAsString()) == null) {
                                                    string = ((JsonElement) entry.getValue()).toString();
                                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                }
                                                Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.Any");
                                                Pair pair2 = TuplesKt.to(key2, string);
                                                mapEmptyMap.put(pair2.getFirst(), pair2.getSecond());
                                            }
                                        }
                                        if (mapEmptyMap == null) {
                                            mapEmptyMap = MapsKt.emptyMap();
                                        }
                                        if (mapEmptyMap.isEmpty()) {
                                            Stumper.i$default(this.stumper, TAG, "UXProxy FlowControl: finalState success with no/empty successData — downstream consumers will see defaults", LogCategory.DSL, null, 8, null);
                                            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, null, null, UXProxyConstants.ResponseValidation.MISSING_SUCCESS_DATA_IN_DATA, null, null, 54, null);
                                        }
                                        ReentrantLock reentrantLock2 = this.stateLock;
                                        reentrantLock2.lock();
                                        try {
                                            Map<String, ? extends Object> mapEmptyMap2 = this.finalSuccessData;
                                            if (mapEmptyMap2 == null) {
                                                mapEmptyMap2 = MapsKt.emptyMap();
                                            }
                                            this.finalSuccessData = MapsKt.plus(mapEmptyMap2, mapEmptyMap);
                                            Unit unit7 = Unit.INSTANCE;
                                            reentrantLock2.unlock();
                                            stepResult = new StepResult(MapsKt.mapOf(TuplesKt.to(UXProxyConstants.FlowControl.SUCCESS_DATA_KEY, mapEmptyMap)), null, null, false, 8, null);
                                        } catch (Throwable th) {
                                            reentrantLock2.unlock();
                                            throw th;
                                        }
                                    } else {
                                        JsonObject data7 = dslResponse.getData();
                                        boolean z = data7 != null && data7.has(UXProxyConstants.FlowControl.CONTENT_KEY);
                                        JsonObject data8 = dslResponse.getData();
                                        String asString3 = (data8 == null || (jsonElement4 = data8.get("screenType")) == null) ? null : jsonElement4.getAsString();
                                        if (z) {
                                            Stumper.i$default(this.stumper, TAG, "UXProxy FlowControl: Final state with success=false and content (screenType: " + asString3 + ") — showing terminal screen", logCategory3, null, 8, null);
                                            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Flow terminated by server: isFinalState=true, success=false, screenType=" + asString3 + str14, null, null, 48, null);
                                            Pair pair3 = TuplesKt.to(str15, String.valueOf(this.dataBagStack.count()));
                                            if (asString3 == null) {
                                                asString3 = UXProxyConstants.Telemetry.UNKNOWN_VALUE;
                                            }
                                            List listMutableListOf = CollectionsKt.mutableListOf(new Pair[]{pair3, TuplesKt.to("screenType", asString3)});
                                            listMutableListOf.addAll(this.session.telemetryStateSnapshot());
                                            Telemetry telemetry = this.telemetry;
                                            EventAction eventAction = EventAction.UX_PROXY_ROADBLOCK;
                                            Pair[] pairArr = (Pair[]) listMutableListOf.toArray(new Pair[0]);
                                            Telemetry.startEvent$default(telemetry, telemetryEventKey4.getConversationId(), eventAction, TelemetryUtilsKt.telemetryInfoOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length)), TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, true, null, null, 208, null);
                                            Gson gson2 = this.gson;
                                            stepResult = new StepResult(null, gson2 == null ? gson2.toJson(dslResponse) : GsonInstrumentation.toJson(gson2, dslResponse), null, false);
                                        } else {
                                            Stumper.i$default(this.stumper, TAG, "UXProxy FlowControl: Final state with success=false — flow terminated by server", logCategory3, null, 8, null);
                                            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Flow terminated by server: isFinalState=true, success=false)", null, null, 48, null);
                                            stepResult = new StepResult(null, null, null, false, 8, null);
                                            telemetryEventKey6 = telemetryEventKey4;
                                        }
                                    }
                                }
                                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                                return stepResult;
                            }
                            obj7 = obj6;
                            i6 = i3;
                            telemetryEventKey7 = telemetryEventKey4;
                            zBooleanValue = false;
                            if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                data3 = dslResponse.getData();
                                if (data3 != null || (jsonElement3 = data3.get("success")) == null) {
                                    r12 = 0;
                                } else {
                                    asBoolean = jsonElement3.getAsBoolean();
                                }
                                if (r12 != 0) {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                    proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                    proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                    proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                    proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                    proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                    proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                    proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                    proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                    proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                    proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                    proxyFlowControl$internalNext$2.I$0 = i;
                                    proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                    proxyFlowControl$internalNext$2.I$2 = i6;
                                    proxyFlowControl$internalNext$2.I$3 = r12;
                                    proxyFlowControl$internalNext$2.label = 4;
                                    objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                    if (objInternalNext$IdentitySDK_release$default == obj7) {
                                        r12 = asBoolean;
                                        return obj7;
                                    }
                                    r12 = asBoolean;
                                    return objInternalNext$IdentitySDK_release$default;
                                }
                            }
                            r12 = asBoolean;
                            int iCount6 = this.dataBagStack.count();
                            data2 = dslResponse.getData();
                            if (data2 != null || (jsonElement2 = data2.get("screenType")) == null) {
                                asString2 = null;
                            } else {
                                asString2 = jsonElement2.getAsString();
                            }
                            logCategory2 = LogCategory.DSL;
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount6 + ", depth: " + i + str14, logCategory2, null, 8, null);
                            if (asString2 == null) {
                                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                telemetryEventKey4 = telemetryEventKey7;
                                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                            } else {
                                telemetryEventKey4 = telemetryEventKey7;
                            }
                            navigation2 = dslResponse.getNavigation();
                            if (navigation2 != null && (canGoBack = navigation2.getCanGoBack()) != null) {
                                zBooleanValue = canGoBack.booleanValue();
                            }
                            reentrantLock = this.stateLock;
                            reentrantLock.lock();
                            try {
                                this.canGoBack = zBooleanValue;
                                Unit unit8 = Unit.INSTANCE;
                                reentrantLock.unlock();
                                gson = this.gson;
                                if (gson == null) {
                                    json = gson.toJson(dslResponse);
                                } else {
                                    json = GsonInstrumentation.toJson(gson, dslResponse);
                                }
                                if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                    List<DSLFrame> list5 = this.dslStack;
                                    Intrinsics.checkNotNull(json);
                                    list5.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                                } else {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                                }
                                stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                            } catch (Throwable th2) {
                                reentrantLock.unlock();
                                throw th2;
                            }
                        }
                        telemetryEventKey6 = telemetryEventKey4;
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                        return stepResult;
                    }
                    asString = this.dataBagStack.top().getReferrer();
                    str11 = str4;
                    if (dslResponse.getResponseType() != dSLResponseType) {
                        i2 = 0;
                    } else {
                        data5 = dslResponse.getData();
                        if (data5 != null) {
                            asBoolean2 = false;
                        } else {
                            asBoolean2 = false;
                        }
                        if (asBoolean2) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                    }
                    str12 = str3;
                    if (dslResponse.getResponseType() != dSLResponseType) {
                        data4 = dslResponse.getData();
                        if (data4 != null) {
                            strJoinToString$default = "none";
                        } else {
                            strJoinToString$default = "none";
                        }
                        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=" + (i2 ^ 1) + ", errorFields=[" + strJoinToString$default + "]", logCategory, null, 8, null);
                    }
                    if (map11 == null) {
                        obj6 = obj3;
                        i3 = i2;
                        str13 = str9;
                        str14 = str10;
                        i4 = 2;
                        if (i3 != 0) {
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                        }
                    } else {
                        obj6 = obj3;
                        i3 = i2;
                        str13 = str9;
                        str14 = str10;
                        i4 = 2;
                        if (i3 != 0) {
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DataBag push for formSubmit validation error (user will re-submit)", logCategory, null, 8, null);
                        }
                    }
                    responseType2 = dslResponse.getResponseType();
                    if (responseType2 == null) {
                        i5 = -1;
                    } else {
                        i5 = WhenMappings.$EnumSwitchMapping$0[responseType2.ordinal()];
                    }
                    if (i5 == -1) {
                        if (i5 == 1) {
                            obj7 = obj6;
                            i6 = i3;
                            telemetryEventKey7 = telemetryEventKey4;
                            zBooleanValue = false;
                            if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                data3 = dslResponse.getData();
                                if (data3 != null) {
                                    r12 = 0;
                                } else {
                                    r12 = 0;
                                }
                                if (r12 != 0) {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                    proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                    proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                    proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                    proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                    proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                    proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                    proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                    proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                    proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                    proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                    proxyFlowControl$internalNext$2.I$0 = i;
                                    proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                    proxyFlowControl$internalNext$2.I$2 = i6;
                                    proxyFlowControl$internalNext$2.I$3 = r12;
                                    proxyFlowControl$internalNext$2.label = 4;
                                    objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                    if (objInternalNext$IdentitySDK_release$default == obj7) {
                                        r12 = asBoolean;
                                        return obj7;
                                    }
                                    r12 = asBoolean;
                                    return objInternalNext$IdentitySDK_release$default;
                                }
                            }
                            r12 = asBoolean;
                            int iCount7 = this.dataBagStack.count();
                            data2 = dslResponse.getData();
                            if (data2 != null) {
                                asString2 = null;
                            } else {
                                asString2 = null;
                            }
                            logCategory2 = LogCategory.DSL;
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount7 + ", depth: " + i + str14, logCategory2, null, 8, null);
                            if (asString2 == null) {
                                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                telemetryEventKey4 = telemetryEventKey7;
                                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                            } else {
                                telemetryEventKey4 = telemetryEventKey7;
                            }
                            navigation2 = dslResponse.getNavigation();
                            if (navigation2 != null) {
                                zBooleanValue = canGoBack.booleanValue();
                            }
                            reentrantLock = this.stateLock;
                            reentrantLock.lock();
                            this.canGoBack = zBooleanValue;
                            Unit unit9 = Unit.INSTANCE;
                            reentrantLock.unlock();
                            gson = this.gson;
                            if (gson == null) {
                                json = gson.toJson(dslResponse);
                            } else {
                                json = GsonInstrumentation.toJson(gson, dslResponse);
                            }
                            if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                List<DSLFrame> list6 = this.dslStack;
                                Intrinsics.checkNotNull(json);
                                list6.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                            } else {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                            }
                            stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                        } else {
                            obj7 = obj6;
                            i6 = i3;
                            telemetryEventKey7 = telemetryEventKey4;
                            zBooleanValue = false;
                            if (dslResponse.getResponseType() == DSLResponseType.FORM_SUBMIT) {
                                data3 = dslResponse.getData();
                                if (data3 != null) {
                                    r12 = 0;
                                } else {
                                    r12 = 0;
                                }
                                if (r12 != 0) {
                                    Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: formSubmit success=true, auto-continuing flow", LogCategory.DSL, null, 8, null);
                                    proxyFlowControl$internalNext$2.L$0 = SpillingKt.nullOutSpilledVariable(map11);
                                    proxyFlowControl$internalNext$2.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                                    proxyFlowControl$internalNext$2.L$2 = SpillingKt.nullOutSpilledVariable(map8);
                                    proxyFlowControl$internalNext$2.L$3 = SpillingKt.nullOutSpilledVariable(str13);
                                    proxyFlowControl$internalNext$2.L$4 = SpillingKt.nullOutSpilledVariable(str12);
                                    proxyFlowControl$internalNext$2.L$5 = SpillingKt.nullOutSpilledVariable(telemetryEventKey7);
                                    proxyFlowControl$internalNext$2.L$6 = SpillingKt.nullOutSpilledVariable(map5);
                                    proxyFlowControl$internalNext$2.L$7 = SpillingKt.nullOutSpilledVariable(map12);
                                    proxyFlowControl$internalNext$2.L$8 = SpillingKt.nullOutSpilledVariable(str8);
                                    proxyFlowControl$internalNext$2.L$9 = SpillingKt.nullOutSpilledVariable(str6);
                                    proxyFlowControl$internalNext$2.L$10 = SpillingKt.nullOutSpilledVariable(serviceDSLResult4);
                                    proxyFlowControl$internalNext$2.L$11 = SpillingKt.nullOutSpilledVariable(dslResponse);
                                    proxyFlowControl$internalNext$2.L$12 = SpillingKt.nullOutSpilledVariable(asString);
                                    proxyFlowControl$internalNext$2.I$0 = i;
                                    proxyFlowControl$internalNext$2.I$1 = BooleanValue;
                                    proxyFlowControl$internalNext$2.I$2 = i6;
                                    proxyFlowControl$internalNext$2.I$3 = r12;
                                    proxyFlowControl$internalNext$2.label = 4;
                                    objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(this, null, null, null, null, proxyFlowControl$internalNext$2, 12, null);
                                    if (objInternalNext$IdentitySDK_release$default == obj7) {
                                        r12 = asBoolean;
                                        return obj7;
                                    }
                                    r12 = asBoolean;
                                    return objInternalNext$IdentitySDK_release$default;
                                }
                            }
                            r12 = asBoolean;
                            int iCount8 = this.dataBagStack.count();
                            data2 = dslResponse.getData();
                            if (data2 != null) {
                                asString2 = null;
                            } else {
                                asString2 = null;
                            }
                            logCategory2 = LogCategory.DSL;
                            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Showing screen (screenType: " + asString2 + ", exempt: " + BooleanValue + ", stackSize: " + iCount8 + ", depth: " + i + str14, logCategory2, null, 8, null);
                            if (asString2 == null) {
                                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: screenType missing from DSL response at depth " + i, logCategory2, null, 8, null);
                                telemetryEventKey4 = telemetryEventKey7;
                                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(referrerUnknownAtDepth" + i + str14, null, null, 48, null);
                            } else {
                                telemetryEventKey4 = telemetryEventKey7;
                            }
                            navigation2 = dslResponse.getNavigation();
                            if (navigation2 != null) {
                                zBooleanValue = canGoBack.booleanValue();
                            }
                            reentrantLock = this.stateLock;
                            reentrantLock.lock();
                            this.canGoBack = zBooleanValue;
                            Unit unit10 = Unit.INSTANCE;
                            reentrantLock.unlock();
                            gson = this.gson;
                            if (gson == null) {
                                json = gson.toJson(dslResponse);
                            } else {
                                json = GsonInstrumentation.toJson(gson, dslResponse);
                            }
                            if (dslResponse.getResponseType() == DSLResponseType.SCREEN) {
                                List<DSLFrame> list7 = this.dslStack;
                                Intrinsics.checkNotNull(json);
                                list7.add(new DSLFrame(json, zBooleanValue, this.dataBagStack.count()));
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Pushed DSL frame (dslStackSize: " + this.dslStack.size() + ", dataBagDepth: " + this.dataBagStack.count() + str14, logCategory2, null, 8, null);
                            } else {
                                Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Skipping DSL cache for formSubmit (inline validation)", logCategory2, null, 8, null);
                            }
                            stepResult = new StepResult(null, json, UXProxyConstants.FlowControl.CONTINUE_ACTION, zBooleanValue);
                        }
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                        return stepResult;
                    }
                    Stumper.e$default(this.stumper, TAG, "UXProxy FlowControl: Unknown response type: " + dslResponse.getType(), LogCategory.DSL, null, 8, null);
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(unknownResponseType:" + dslResponse.getType() + "),depth(" + this.dataBagStack.count() + str14, null, null, 48, null);
                    String type4 = dslResponse.getType();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(UXProxyConstants.FlowControl.UNKNOWN_RESPONSE_TYPE_PREFIX);
                    sb6.append(type4);
                    stepResult = new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, sb6.toString())), null, null, false, 8, null);
                    telemetryEventKey6 = telemetryEventKey4;
                    Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
                    return stepResult;
                }
                if (i8 == 4) {
                    ResultKt.throwOnFailure(objHandleSemanticAction);
                    return objHandleSemanticAction;
                }
                if (i8 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                telemetryEventKey8 = (TelemetryEventKey) proxyFlowControl$internalNext$1.L$5;
                ResultKt.throwOnFailure(objHandleSemanticAction);
            }
            stepResult = (StepResult) objHandleSemanticAction;
            telemetryEventKey6 = telemetryEventKey8;
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey6, null, null, null, false, null, 62, null);
            return stepResult;
        }
        ResultKt.throwOnFailure(objHandleSemanticAction);
        if (this.isClosed.get()) {
            return closedFlowResult("POST", EventAction.UX_PROXY_NEXT, ClosedFlowCaller.IN_FLIGHT_WORK);
        }
        iCount = this.dataBagStack.count();
        LogCategory logCategory4 = LogCategory.DSL;
        Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: next() called at depth " + iCount, logCategory4, null, 8, null);
        Stumper.d$default(this.stumper, TAG, "Processing step: " + this.currentStep + ", action: " + str + ", data: " + map13, logCategory4, null, 8, null);
        String referrer = str2 == null ? this.dataBagStack.top().getReferrer() : str2;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, this.passedInTelemetryEventKey.getConversationId(), EventAction.UX_PROXY_NEXT, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.DIRECTION_KEY, UXProxyConstants.Telemetry.DIRECTION_FORWARD), TuplesKt.to(UXProxyConstants.Telemetry.DEPTH_KEY, String.valueOf(iCount)), TuplesKt.to(UXProxyConstants.Telemetry.REFERRER_KEY, referrer == null ? UXProxyConstants.Telemetry.UNKNOWN_VALUE : referrer)), null, null, false, null, null, 248, null);
        Map<String, ? extends Object> mutableMap = MapsKt.toMutableMap(this.dataBagStack.flattenAsDictionary());
        if (map13 != null) {
            mutableMap.putAll(map13);
            Unit unit11 = Unit.INSTANCE;
        }
        if (map14 != null) {
            Stumper.d$default(this.stumper, TAG, "UXProxy FlowControl: Merged error context for action '" + str + "': " + map14, logCategory4, null, 8, null);
            mutableMap.put(ERRORS_KEY, map14);
            Unit unit12 = Unit.INSTANCE;
        }
        proxyFlowControl$internalNext$1.L$0 = map13;
        proxyFlowControl$internalNext$1.L$1 = str;
        proxyFlowControl$internalNext$1.L$2 = SpillingKt.nullOutSpilledVariable(map14);
        proxyFlowControl$internalNext$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
        proxyFlowControl$internalNext$1.L$4 = referrer;
        proxyFlowControl$internalNext$1.L$5 = telemetryEventKeyStartEvent$default;
        proxyFlowControl$internalNext$1.L$6 = SpillingKt.nullOutSpilledVariable(mutableMap);
        proxyFlowControl$internalNext$1.I$0 = iCount;
        proxyFlowControl$internalNext$1.label = 1;
        Object objObfuscateClientOnlyKeys = obfuscateClientOnlyKeys(mutableMap, proxyFlowControl$internalNext$1);
        if (objObfuscateClientOnlyKeys == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = referrer;
        obj = "error";
        map3 = mutableMap;
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        obj2 = objObfuscateClientOnlyKeys;
        str4 = str;
        str5 = str2;
        Map<String, ? extends Object> map25 = (Map) obj2;
        String str28 = this.pendingSecurityChallenge;
        this.pendingSecurityChallenge = null;
        String str29 = str5;
        String str30 = this.pendingRecaptchaToken;
        this.pendingRecaptchaToken = null;
        DSLProvider dSLProvider = this.dslProvider;
        LaunchDSLFlow launchDSLFlow = this.flowType;
        IdentityOptions identityOptions = this.identityOptions;
        int iCount9 = this.dataBagStack.count() + 1;
        str6 = str30;
        String ssoIdToken = this.actionHandler.getSsoIdToken();
        proxyFlowControl$internalNext$1.L$0 = map13;
        Map<String, ? extends Object> map26 = map13;
        proxyFlowControl$internalNext$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
        proxyFlowControl$internalNext$1.L$2 = SpillingKt.nullOutSpilledVariable(map14);
        proxyFlowControl$internalNext$1.L$3 = SpillingKt.nullOutSpilledVariable(str29);
        proxyFlowControl$internalNext$1.L$4 = SpillingKt.nullOutSpilledVariable(str3);
        proxyFlowControl$internalNext$1.L$5 = telemetryEventKey;
        proxyFlowControl$internalNext$1.L$6 = SpillingKt.nullOutSpilledVariable(map3);
        proxyFlowControl$internalNext$1.L$7 = SpillingKt.nullOutSpilledVariable(map25);
        proxyFlowControl$internalNext$1.L$8 = SpillingKt.nullOutSpilledVariable(str28);
        proxyFlowControl$internalNext$1.L$9 = SpillingKt.nullOutSpilledVariable(str6);
        proxyFlowControl$internalNext$1.I$0 = iCount;
        proxyFlowControl$internalNext$1.label = 2;
        Map<String, String> map27 = map14;
        obj3 = coroutine_suspended;
        obj4 = obj;
        ProxyFlowControl$internalNext$1 proxyFlowControl$internalNext$3 = proxyFlowControl$internalNext$1;
        str7 = ERRORS_KEY;
        Object objPostFlow = dSLProvider.postFlow(launchDSLFlow, telemetryEventKey, identityOptions, iCount9, map25, str4, str3, ssoIdToken, str28, str6, proxyFlowControl$internalNext$3);
        proxyFlowControl$internalNext$2 = proxyFlowControl$internalNext$3;
        if (objPostFlow != obj3) {
            obj5 = objPostFlow;
            telemetryEventKey2 = telemetryEventKey;
            map4 = map25;
            str8 = str28;
            map5 = map3;
            str9 = str29;
            map6 = map27;
            i = iCount;
            map7 = map26;
            serviceDSLResult = (ServiceDSLResult) obj5;
            if (this.isClosed.get()) {
                Stumper.w$default(this.stumper, TAG, "UXProxy FlowControl: Discarding DSL response - flow closed by done() during POST", LogCategory.DSL, null, 8, null);
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.REASON_KEY, UXProxyConstants.Telemetry.REASON_FLOW_CLOSED)), false, null, 52, null);
                return new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, UXProxyConstants.FlowControl.FLOW_CLOSED)), null, null, false, 8, null);
            }
            map8 = map6;
            telemetryEventKey3 = telemetryEventKey2;
            dslResponse = serviceDSLResult.getDslResponse();
            if (serviceDSLResult.getError() == null) {
            }
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "missing(dsl),depth(" + this.dataBagStack.count() + ")", false, null, 48, null);
            return new StepResult(MapsKt.mapOf(TuplesKt.to(obj4, UXProxyConstants.FlowControl.FAILED_TO_RETRIEVE_DSL)), null, null, false, 8, null);
        }
        return obj3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.disney.id.android.uxproxy.ProxyFlowControl] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // com.disney.id.android.uxproxy.FlowControl
    @Nullable
    public Object next(@Nullable Map<String, ? extends Object> map, @Nullable String str, @NotNull Continuation<? super StepResult> continuation) {
        C01711 c01711;
        ProxyFlowControl proxyFlowControl = this;
        if (continuation instanceof C01711) {
            c01711 = (C01711) continuation;
            int i = c01711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01711.label = i - Integer.MIN_VALUE;
            } else {
                c01711 = new C01711(continuation);
            }
        } else {
            c01711 = new C01711(continuation);
        }
        C01711 c01712 = c01711;
        Object objInternalNext$IdentitySDK_release$default = c01712.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01712.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInternalNext$IdentitySDK_release$default);
                if (proxyFlowControl.isClosed.get()) {
                    return proxyFlowControl.closedFlowResult("next()", EventAction.UX_PROXY_NEXT, ClosedFlowCaller.INTEGRATOR);
                }
                if (!proxyFlowControl.isProcessing.compareAndSet(false, true)) {
                    Stumper.e$default(proxyFlowControl.stumper, TAG, "UXProxy FlowControl: Concurrent next() call blocked - operation already in progress", LogCategory.DSL, null, 8, null);
                    Telemetry.appendCodes$default(proxyFlowControl.telemetry, proxyFlowControl.passedInTelemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_ACTION, "error(Concurrent next() call blocked)", null, null, 48, null);
                    return new StepResult(MapsKt.mapOf(TuplesKt.to("error", UXProxyConstants.FlowControl.OPERATION_IN_PROGRESS)), null, null, false, 8, null);
                }
                c01712.L$0 = SpillingKt.nullOutSpilledVariable(map);
                c01712.L$1 = SpillingKt.nullOutSpilledVariable(str);
                c01712.label = 1;
                objInternalNext$IdentitySDK_release$default = internalNext$IdentitySDK_release$default(proxyFlowControl, map, str, null, null, c01712, 12, null);
                if (objInternalNext$IdentitySDK_release$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInternalNext$IdentitySDK_release$default);
            }
            proxyFlowControl = proxyFlowControl.isProcessing;
            proxyFlowControl.set(false);
            return objInternalNext$IdentitySDK_release$default;
        } catch (Throwable th) {
            proxyFlowControl.isProcessing.set(false);
            throw th;
        }
    }

    public final void setCanGoBack$IdentitySDK_release(boolean z) {
        this.canGoBack = z;
    }

    public final void setFinalSuccessData$IdentitySDK_release(@Nullable Map<String, ? extends Object> map) {
        this.finalSuccessData = map;
    }

    public final void setPendingRecaptchaToken$IdentitySDK_release(@Nullable String str) {
        this.pendingRecaptchaToken = str;
    }

    public final void setPendingSecurityChallenge$IdentitySDK_release(@Nullable String str) {
        this.pendingSecurityChallenge = str;
    }
}
