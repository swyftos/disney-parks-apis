package com.inmobile;

import android.app.Application;
import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.twilio.voice.EventKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import rrdmyaixwdidvtq.ΰνΰΰννν;
import rrdmyaixwdidvtq.ψξψξξψψ;
import rrdmyaixwdidvtq.ψψψψξξψ;
import rrdmyaixwdidvtq.ψψψψψψξ;
import rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ;
import rrdmyaixwdidvtq.ϕϕΰΰΰϕϕ;
import rrdmyaixwdidvtq.ϕϕϕϕϕΰϕ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 d2\u00020\u0001:\u0001dB\u0011\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019Jt\u0010\u001a\u001a\u00020\u00112\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001f2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0018\u001a\u00020'H\u0002J \u0010(\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\u0010\u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020'H\u0002J&\u0010-\u001a\u00020\u00112\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\u0006\u0010\u0018\u001a\u00020'J>\u0010-\u001a\u00020\u00112\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001f2\u0006\u0010\u0018\u001a\u00020'JJ\u0010-\u001a\u00020\u00112\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0018\u001a\u00020'J:\u0010.\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u00010\u001d2\b\u00103\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020+0*J(\u00104\u001a\u00020\u00112\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u00106\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020'J\u001e\u00107\u001a\u00020\u00112\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020'J(\u00107\u001a\u00020\u00112\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u00108\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020'J\u000e\u00109\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020'J\u001e\u00109\u001a\u00020\u00112\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020'J(\u00109\u001a\u00020\u00112\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u0010:\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020'J>\u00109\u001a\u00020\u00112\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\b\u0010:\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020'J\\\u00109\u001a\u00020\u00112\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001f2\u0006\u0010\u0018\u001a\u00020'Jh\u00109\u001a\u00020\u00112\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0018\u001a\u00020'J\u0014\u0010;\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020+0*J\u001c\u0010;\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u001d2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020+0*J\u000e\u0010<\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020'J$\u0010<\u001a\u00020\u00112\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\u0006\u0010\u0018\u001a\u00020'J4\u0010<\u001a\u00020\u00112\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\b\u0010=\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020+0*J\u001e\u0010>\u001a\u00020\u00112\b\u0010=\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020+0*J\u0010\u0010?\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001dJ\u0016\u0010A\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020BJ\u000e\u0010C\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020DJ\u000e\u0010E\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020FJ\u0016\u0010E\u001a\u00020\u00112\u0006\u0010G\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020FJ\u0018\u0010H\u001a\u00020\u00112\b\u0010I\u001a\u0004\u0018\u00010+2\u0006\u0010\u0018\u001a\u00020JJ6\u0010K\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010L\u001a\u0004\u0018\u00010\u001d2\b\u0010M\u001a\u0004\u0018\u00010+2\b\u0010N\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020OJ@\u0010K\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010L\u001a\u0004\u0018\u00010\u001d2\b\u0010M\u001a\u0004\u0018\u00010+2\b\u0010N\u001a\u0004\u0018\u00010\u001d2\b\u0010P\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020OJ\u0006\u0010Q\u001a\u00020#J\u0010\u0010R\u001a\u00020#2\b\u0010=\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010S\u001a\u00020#J\u0018\u0010T\u001a\u00020\u00112\b\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010\u0018\u001a\u00020'J\u0010\u0010T\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020'H\u0007J8\u0010W\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010L\u001a\u0004\u0018\u00010\u001d2\b\u0010M\u001a\u0004\u0018\u00010+2\b\u0010N\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020'H\u0007JB\u0010W\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010L\u001a\u0004\u0018\u00010\u001d2\b\u0010M\u001a\u0004\u0018\u00010+2\b\u0010N\u001a\u0004\u0018\u00010\u001d2\b\u0010P\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020'H\u0007J7\u0010X\u001a\u00020\u001d2\b\u0010Y\u001a\u0004\u0018\u00010\u001d2\b\u0010Z\u001a\u0004\u0018\u00010+2\u0016\u0010[\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010]0\\\"\u0004\u0018\u00010]¢\u0006\u0002\u0010^J-\u0010_\u001a\u00020\u001d2\b\u0010Y\u001a\u0004\u0018\u00010\u001d2\u0016\u0010[\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010]0\\\"\u0004\u0018\u00010]¢\u0006\u0002\u0010`J-\u0010a\u001a\u00020+2\b\u0010Y\u001a\u0004\u0018\u00010\u001d2\u0016\u0010[\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010]0\\\"\u0004\u0018\u00010]¢\u0006\u0002\u0010bJ7\u0010c\u001a\u00020\u001d2\b\u0010Y\u001a\u0004\u0018\u00010\u001d2\b\u0010Z\u001a\u0004\u0018\u00010+2\u0016\u0010[\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010]0\\\"\u0004\u0018\u00010]¢\u0006\u0002\u0010^R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/inmobile/MME;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "api", "Lcom/inmobile/sse/core/api/ApiCore;", "getApi", "()Lcom/inmobile/sse/core/api/ApiCore;", "api$delegate", "Lkotlin/Lazy;", "networking", "Lcom/inmobile/MMENetworking;", "getNetworking", "()Lcom/inmobile/MMENetworking;", "networking$delegate", "authenticate", "", "application", "Landroid/app/Application;", "activity", "Landroidx/fragment/app/FragmentActivity;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "callback", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "doGenerateLogPayload", "logSelectionList", "", "", "customLog", "", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "validateCustomLog", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/MMEConstants$MLEventType;", "Lcom/inmobile/InMobileByteArrayCallback;", "doGeneratePendingMessagesRequest", "uID", "Lcom/inmobile/InMobileCallback;", "", "doUnRegister", "generateCustomLogPayload", "generateCustomerResponsePayload", "inAuthenticateMessage", "Lcom/inmobile/InAuthenticateMessage;", "response", "eventId", "priority", "generateDeltaRequestPayload", "requestSelectionList", "toVersion", "generateListRequestPayload", "version", "generateLogPayload", "transactionID", "generatePendingMessagesRequest", "generateRegistrationPayload", "deviceToken", "generateUpdateDeviceTokenPayload", "getListVersion", "listType", "getLocalModelScoringState", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getMalwareDetectionState", "Lcom/inmobile/InMobileMalwareLogCallback;", "getRootDetectionState", "Lcom/inmobile/InMobileRootLogCallback;", "detectHiddenBinaries", "handlePayload", "opaqueObject", "Lcom/inmobile/InMobileStringObjectMapCallback;", "init", "accountGUID", "serverKeysMessage", "applicationID", "Lcom/inmobile/InMobileStringCallback;", "advertisingID", "isBiometricsEnrolled", "isDeviceTokenUpdated", "isRegistered", "unRegister", "context", "Landroid/content/Context;", "upgrade", "whiteBoxCreateItem", "name", EventKeys.DATA, "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxUpdateItem", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MME {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MME> instance$delegate;

    /* JADX INFO: renamed from: т04420442т0442т0442, reason: contains not printable characters */
    public static int f420442044204420442 = 1;

    /* JADX INFO: renamed from: т0442тт0442т0442, reason: contains not printable characters */
    public static int f43044204420442 = 56;

    /* JADX INFO: renamed from: тт044204420442т0442, reason: contains not printable characters */
    public static int f440442044204420442 = 0;

    /* JADX INFO: renamed from: ттт04420442т0442, reason: contains not printable characters */
    public static int f45044204420442 = 2;

    /* JADX INFO: renamed from: api$delegate, reason: from kotlin metadata */
    private final Lazy api;

    /* JADX INFO: renamed from: networking$delegate, reason: from kotlin metadata */
    private final Lazy networking;
    private final CoroutineScope scope;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/inmobile/MME$Companion;", "", "()V", "instance", "Lcom/inmobile/MME;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/MME;", "instance$delegate", "Lkotlin/Lazy;", "getInstanceSuspendable", "Lcom/inmobile/MMESuspendable;", "context", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: т04420442тт04420442, reason: contains not printable characters */
        public static int f460442044204420442 = 1;

        /* JADX INFO: renamed from: т0442ттт04420442, reason: contains not printable characters */
        public static int f47044204420442 = 46;

        /* JADX INFO: renamed from: тт0442тт04420442, reason: contains not printable characters */
        public static int f48044204420442 = 0;

        /* JADX INFO: renamed from: ттт0442т04420442, reason: contains not printable characters */
        public static int f49044204420442 = 2;

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: т044204420442т04420442, reason: contains not printable characters */
        public static int m8604420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: т0442т0442т04420442, reason: contains not printable characters */
        public static int m870442044204420442() {
            return 75;
        }

        /* JADX INFO: renamed from: тт04420442т04420442, reason: contains not printable characters */
        public static int m880442044204420442() {
            return 1;
        }

        public final MME getInstance() {
            Lazy lazyAccess$getInstance$delegate$cp = MME.access$getInstance$delegate$cp();
            int i = f47044204420442;
            if ((i * (f460442044204420442 + i)) % f49044204420442 != 0) {
                f47044204420442 = m870442044204420442();
                f48044204420442 = m870442044204420442();
            }
            MME mme = (MME) lazyAccess$getInstance$delegate$cp.getValue();
            int i2 = f47044204420442;
            if (((f460442044204420442 + i2) * i2) % f49044204420442 != f48044204420442) {
                f47044204420442 = 8;
                f48044204420442 = 28;
            }
            return mme;
        }

        public final MMESuspendable getInstanceSuspendable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = f47044204420442;
            int iM880442044204420442 = i * (m880442044204420442() + i);
            int i2 = f49044204420442;
            if (iM880442044204420442 % i2 != 0) {
                f47044204420442 = 65;
                f48044204420442 = 59;
                if (((f460442044204420442 + 65) * 65) % i2 != 59) {
                    f47044204420442 = m870442044204420442();
                    f48044204420442 = m870442044204420442();
                }
            }
            return ψξψξξψψ.ъъъ044Aъ044Aъ.ЇЇ0407ЇЇ0407Ї(context).ЩЩЩ0429ЩЩЩ();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxCreateItem$1", f = "MME.kt", i = {}, l = {879}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0003 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б043104310431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f5004310431043104310431;

        /* JADX INFO: renamed from: б0431б0431б04310431, reason: contains not printable characters */
        public int f510431043104310431;

        /* JADX INFO: renamed from: б0431бб043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f520431043104310431;

        /* JADX INFO: renamed from: бббб043104310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f54043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0003(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0003> continuation) {
            super(1, continuation);
            this.f5004310431043104310431 = str;
            this.f54043104310431 = bArr;
            this.f520431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476047604760476Ѷ, reason: contains not printable characters */
        public static int m9404760476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ047604760476Ѷ, reason: contains not printable characters */
        public static int m950476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476047604760476Ѷ, reason: contains not printable characters */
        public static int m960476047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ047604760476Ѷ, reason: contains not printable characters */
        public static int m97047604760476() {
            return 75;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m97047604760476() + m960476047604760476()) * m97047604760476()) % m9404760476047604760476() != m950476047604760476()) {
                int iM97047604760476 = ((m97047604760476() + m960476047604760476()) * m97047604760476()) % m9404760476047604760476();
                m950476047604760476();
            }
            return MME.this.new C0003(this.f5004310431043104310431, this.f54043104310431, this.f520431043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM97047604760476 = ((m97047604760476() + m960476047604760476()) * m97047604760476()) % m9404760476047604760476();
            m950476047604760476();
            return m98040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f510431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f5004310431043104310431;
            byte[] bArr = this.f54043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f520431043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f510431043104310431 = 1;
            return r7.ѫ046B046Bѫѫѫѫ(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400Ѐ0400, reason: contains not printable characters */
        public final Object m98040004000400(Continuation<? super String> continuation) {
            int iM97047604760476 = ((m97047604760476() + m960476047604760476()) * m97047604760476()) % m9404760476047604760476();
            m950476047604760476();
            C0003 c0003Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM97047604760477 = ((m97047604760476() + m960476047604760476()) * m97047604760476()) % m9404760476047604760476();
            m950476047604760476();
            return c0003Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateDeltaRequestPayload$1", f = "MME.kt", i = {}, l = {675}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0004 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040EЎ040E040E040E040E, reason: contains not printable characters */
        public int f55040E040E040E040E040E;

        /* JADX INFO: renamed from: б0431ббббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f570431;

        /* JADX INFO: renamed from: бб0431бббб, reason: contains not printable characters */
        public final /* synthetic */ String f580431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0004(List<String> list, String str, Continuation<? super C0004> continuation) {
            super(1, continuation);
            this.f570431 = list;
            this.f580431 = str;
        }

        /* JADX INFO: renamed from: е04350435е04350435е, reason: contains not printable characters */
        public static int m990435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е043504350435е, reason: contains not printable characters */
        public static int m1000435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е04350435е, reason: contains not printable characters */
        public static int m101043504350435() {
            return 64;
        }

        /* JADX INFO: renamed from: еее043504350435е, reason: contains not printable characters */
        public static int m102043504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0004 c0004 = MME.this.new C0004(this.f570431, this.f580431, continuation);
            int iM101043504350435 = m101043504350435();
            if ((iM101043504350435 * (m990435043504350435() + iM101043504350435)) % m102043504350435() != 0) {
                int iM101043504350436 = ((m101043504350435() + m990435043504350435()) * m101043504350435()) % m102043504350435();
                m1000435043504350435();
            }
            return c0004;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM101043504350435 = m101043504350435();
            int iM990435043504350435 = (iM101043504350435 * (m990435043504350435() + iM101043504350435)) % m102043504350435();
            int iM101043504350436 = m101043504350435();
            int iM990435043504350436 = (iM101043504350436 * (m990435043504350435() + iM101043504350436)) % m102043504350435();
            return m103040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f55040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM101043504350435 = ((m101043504350435() + m990435043504350435()) * m101043504350435()) % m102043504350435();
            m1000435043504350435();
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM101043504350436 = m101043504350435();
            int iM990435043504350435 = (iM101043504350436 * (m990435043504350435() + iM101043504350436)) % m102043504350435();
            ψψψψψψξ r5 = MME.access$getApi(mme);
            List<String> list = this.f570431;
            String str = this.f580431;
            this.f55040E040E040E040E040E = 1;
            Object obj2 = r5.Щ0429ЩЩЩЩ0429(list, str, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m103040004000400(Continuation<? super byte[]> continuation) {
            int iM101043504350435 = ((m101043504350435() + m990435043504350435()) * m101043504350435()) % m102043504350435();
            m1000435043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getRootDetectionState$1", f = "MME.kt", i = {}, l = {833}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0005 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: б04310431б04310431б, reason: contains not printable characters */
        public final /* synthetic */ boolean f590431043104310431;

        /* JADX INFO: renamed from: б0431бб04310431б, reason: contains not printable characters */
        public int f60043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0005(boolean z, Continuation<? super C0005> continuation) {
            super(1, continuation);
            this.f590431043104310431 = z;
        }

        /* JADX INFO: renamed from: е04350435е043504350435, reason: contains not printable characters */
        public static int m10404350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435043504350435, reason: contains not printable characters */
        public static int m10504350435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е043504350435, reason: contains not printable characters */
        public static int m1060435043504350435() {
            return 59;
        }

        /* JADX INFO: renamed from: еее0435043504350435, reason: contains not printable characters */
        public static int m1070435043504350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0005 c0005 = MME.this.new C0005(this.f590431043104310431, continuation);
            int iM1060435043504350435 = ((m1060435043504350435() + m1070435043504350435()) * m1060435043504350435()) % m10504350435043504350435();
            m10404350435043504350435();
            return c0005;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super RootLog> continuation = (Continuation) obj;
            if (((m1060435043504350435() + m1070435043504350435()) * m1060435043504350435()) % m10504350435043504350435() != m10404350435043504350435()) {
                int iM1060435043504350435 = ((m1060435043504350435() + m1070435043504350435()) * m1060435043504350435()) % m10504350435043504350435();
                m10404350435043504350435();
            }
            return m10804000400(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f60043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MME.access$getApi(MME.this);
                boolean z = this.f590431043104310431;
                this.f60043104310431 = 1;
                obj = r4.ЩЩЩЩЩ04290429(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m10804000400(Continuation<? super RootLog> continuation) {
            C0005 c0005Create = create(continuation);
            int iM1060435043504350435 = ((m1060435043504350435() + m1070435043504350435()) * m1060435043504350435()) % m10504350435043504350435();
            m10404350435043504350435();
            Unit unit = Unit.INSTANCE;
            int iM1060435043504350436 = ((m1060435043504350435() + m1070435043504350435()) * m1060435043504350435()) % m10504350435043504350435();
            m10404350435043504350435();
            return c0005Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateUpdateDeviceTokenPayload$1", f = "MME.kt", i = {}, l = {1124}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0006 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: бб043104310431бб, reason: contains not printable characters */
        public int f63043104310431;

        /* JADX INFO: renamed from: ббббб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f640431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0006(String str, Continuation<? super C0006> continuation) {
            super(1, continuation);
            this.f640431 = str;
        }

        /* JADX INFO: renamed from: е04350435е0435е0435, reason: contains not printable characters */
        public static int m1090435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е04350435е0435, reason: contains not printable characters */
        public static int m1100435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е0435е0435, reason: contains not printable characters */
        public static int m111043504350435() {
            return 57;
        }

        /* JADX INFO: renamed from: еее04350435е0435, reason: contains not printable characters */
        public static int m112043504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0006 c0006 = MME.this.new C0006(this.f640431, continuation);
            if (((m111043504350435() + m1090435043504350435()) * m111043504350435()) % m112043504350435() != m1100435043504350435()) {
                int iM111043504350435 = ((m111043504350435() + m1090435043504350435()) * m111043504350435()) % m112043504350435();
                m1100435043504350435();
            }
            return c0006;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM111043504350435 = m111043504350435();
            int iM1090435043504350435 = (iM111043504350435 * (m1090435043504350435() + iM111043504350435)) % m112043504350435();
            int iM111043504350436 = m111043504350435();
            int iM1090435043504350436 = (iM111043504350436 * (m1090435043504350435() + iM111043504350436)) % m112043504350435();
            return m1130400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f63043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f640431;
            this.f63043104310431 = 1;
            Object obj2 = r4.Щ04290429Щ0429Щ0429(str, this);
            int iM111043504350435 = ((m111043504350435() + m1090435043504350435()) * m111043504350435()) % m112043504350435();
            m1100435043504350435();
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ040004000400Ѐ, reason: contains not printable characters */
        public final Object m1130400040004000400(Continuation<? super byte[]> continuation) {
            C0006 c0006Create = create(continuation);
            if (((m111043504350435() + m1090435043504350435()) * m111043504350435()) % m112043504350435() != m1100435043504350435()) {
                int iM111043504350435 = ((m111043504350435() + m1090435043504350435()) * m111043504350435()) % m112043504350435();
                m1100435043504350435();
            }
            return c0006Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGeneratePendingMessagesRequest$1", f = "MME.kt", i = {}, l = {1101}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0007 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f66040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎЎ040E040E, reason: contains not printable characters */
        public int f67040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0007(String str, Continuation<? super C0007> continuation) {
            super(1, continuation);
            this.f66040E040E040E = str;
        }

        /* JADX INFO: renamed from: е04350435е0435ее, reason: contains not printable characters */
        public static int m114043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е04350435ее, reason: contains not printable characters */
        public static int m115043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е0435ее, reason: contains not printable characters */
        public static int m11604350435() {
            return 66;
        }

        /* JADX INFO: renamed from: еее04350435ее, reason: contains not printable characters */
        public static int m11704350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0007 c0007 = MME.this.new C0007(this.f66040E040E040E, continuation);
            int iM11604350435 = m11604350435();
            if ((iM11604350435 * (m11704350435() + iM11604350435)) % m115043504350435() != 0) {
                int iM11604350436 = m11604350435();
                int iM11704350435 = (iM11604350436 * (m11704350435() + iM11604350436)) % m115043504350435();
            }
            return c0007;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m11604350435() + m11704350435()) * m11604350435()) % m115043504350435() != m114043504350435()) {
                int iM11604350435 = m11604350435();
                int iM11704350435 = (iM11604350435 * (m11704350435() + iM11604350435)) % m115043504350435();
            }
            return m118040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (((m11604350435() + m11704350435()) * m11604350435()) % m115043504350435() != m114043504350435()) {
                int iM11604350435 = ((m11604350435() + m11704350435()) * m11604350435()) % m115043504350435();
                m114043504350435();
            }
            int i = this.f67040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f66040E040E040E;
            this.f67040E040E = 1;
            Object obj2 = r4.Щ0429Щ0429ЩЩ0429(str, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m118040004000400(Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((m11604350435() + m11704350435()) * m11604350435()) % m115043504350435() != m114043504350435()) {
                int iM11604350435 = ((m11604350435() + m11704350435()) * m11604350435()) % m115043504350435();
                m114043504350435();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isDeviceTokenUpdated$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0008 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб0431б0431б0431, reason: contains not printable characters */
        public final /* synthetic */ String f69043104310431;

        /* JADX INFO: renamed from: бббб0431б0431, reason: contains not printable characters */
        public int f7004310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0008(String str, Continuation<? super C0008> continuation) {
            super(1, continuation);
            this.f69043104310431 = str;
        }

        /* JADX INFO: renamed from: Ѷ0476047604760476ѶѶ, reason: contains not printable characters */
        public static int m1190476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ04760476ѶѶ, reason: contains not printable characters */
        public static int m120047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ047604760476ѶѶ, reason: contains not printable characters */
        public static int m121047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ04760476ѶѶ, reason: contains not printable characters */
        public static int m12204760476() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0008 c0008 = MME.this.new C0008(this.f69043104310431, continuation);
            int iM12204760476 = m12204760476();
            int iM121047604760476 = iM12204760476 * (m121047604760476() + iM12204760476);
            int iM12204760477 = m12204760476();
            int iM121047604760477 = (iM12204760477 * (m121047604760476() + iM12204760477)) % m1190476047604760476();
            int iM1190476047604760476 = iM121047604760476 % m1190476047604760476();
            return c0008;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM12204760476 = ((m12204760476() + m121047604760476()) * m12204760476()) % m1190476047604760476();
            m120047604760476();
            return m123040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM12204760476 = ((m12204760476() + m121047604760476()) * m12204760476()) % m1190476047604760476();
            m120047604760476();
            if (this.f7004310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            String str = this.f69043104310431;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(Boxing.boxBoolean(MME.access$getApi(mme).Щ0429ЩЩ042904290429(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 == null) {
                int iM12204760477 = ((m12204760476() + m121047604760476()) * m12204760476()) % m1190476047604760476();
                m120047604760476();
                return obj2;
            }
            ϕϕΰΰΰϕϕ.ϕΰΰΰΰϕϕ r3 = ϕϕΰΰΰϕϕ.оо043Eооо043E;
            r3.ѿѿ047F047F047F047Fѿ("An error occurred when attempting to determine whether the device token is updated. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            r3.ѿ047F047F047F047F047Fѿ(th2);
            return Boxing.boxBoolean(false);
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m123040004000400(Continuation<? super Boolean> continuation) {
            C0008 c0008Create = create(continuation);
            int iM12204760476 = m12204760476();
            if ((iM12204760476 * (m121047604760476() + iM12204760476)) % m1190476047604760476() != 0) {
                int iM12204760477 = m12204760476();
                int iM121047604760476 = (iM12204760477 * (m121047604760476() + iM12204760477)) % m1190476047604760476();
            }
            return c0008Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxReadItem$1", f = "MME.kt", i = {}, l = {926}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0009 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f7104270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f730427;

        /* JADX INFO: renamed from: бб04310431043104310431, reason: contains not printable characters */
        public int f7404310431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0009(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0009> continuation) {
            super(1, continuation);
            this.f730427 = str;
            this.f7104270427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶ0476, reason: contains not printable characters */
        public static int m1240476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶ0476, reason: contains not printable characters */
        public static int m125047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶ0476, reason: contains not printable characters */
        public static int m126047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶ0476, reason: contains not printable characters */
        public static int m12704760476() {
            return 97;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0009 c0009 = MME.this.new C0009(this.f730427, this.f7104270427, continuation);
            int iM12704760476 = m12704760476();
            int iM126047604760476 = (iM12704760476 * (m126047604760476() + iM12704760476)) % m1240476047604760476();
            int iM12704760477 = m12704760476();
            int iM126047604760477 = (iM12704760477 * (m126047604760476() + iM12704760477)) % m1240476047604760476();
            return c0009;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM1280400040004000400 = m1280400040004000400((Continuation) obj);
            int iM12704760476 = ((m12704760476() + m126047604760476()) * m12704760476()) % m1240476047604760476();
            m125047604760476();
            return objM1280400040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f7404310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MME.access$getApi(MME.this);
            String str = this.f730427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f7104270427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f7404310431043104310431 = 1;
            Object obj2 = r6.ѫ046Bѫ046Bѫѫѫ(str, whiteboxPolicyArr2, this);
            if (((m12704760476() + m126047604760476()) * m12704760476()) % m1240476047604760476() != m125047604760476()) {
                int iM12704760476 = m12704760476();
                int iM126047604760476 = (iM12704760476 * (m126047604760476() + iM12704760476)) % m1240476047604760476();
            }
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ04000400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m1280400040004000400(Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM12704760476 = m12704760476();
            int iM126047604760476 = (iM12704760476 * (m126047604760476() + iM12704760476)) % m1240476047604760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$1", f = "MME.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0010 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б043104310431ббб, reason: contains not printable characters */
        public int f75043104310431;

        /* JADX INFO: renamed from: б0431бб0431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f7604310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0010(Map<String, String> map, Continuation<? super C0010> continuation) {
            super(1, continuation);
            this.f7604310431 = map;
        }

        /* JADX INFO: renamed from: е04350435еее0435, reason: contains not printable characters */
        public static int m129043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е0435ее0435, reason: contains not printable characters */
        public static int m130043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435еее0435, reason: contains not printable characters */
        public static int m13104350435() {
            return 32;
        }

        /* JADX INFO: renamed from: еее0435ее0435, reason: contains not printable characters */
        public static int m13204350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM13104350435 = m13104350435();
            int iM129043504350435 = (iM13104350435 * (m129043504350435() + iM13104350435)) % m13204350435();
            C0010 c0010 = MME.this.new C0010(this.f7604310431, continuation);
            int iM13104350436 = ((m13104350435() + m129043504350435()) * m13104350435()) % m13204350435();
            m130043504350435();
            return c0010;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM13104350435 = ((m13104350435() + m129043504350435()) * m13104350435()) % m13204350435();
            m130043504350435();
            int iM13104350436 = ((m13104350435() + m129043504350435()) * m13104350435()) % m13204350435();
            m130043504350435();
            return m1330400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f75043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f7604310431;
            int iM13104350435 = ((m13104350435() + m129043504350435()) * m13104350435()) % m13204350435();
            m130043504350435();
            this.f75043104310431 = 1;
            Object obj2 = ψψψψψψξ.ЩЩ04290429ЩЩ0429(r3, map, (String) null, this, 2, (Object) null);
            int iM13104350436 = m13104350435();
            int iM129043504350435 = (iM13104350436 * (m129043504350435() + iM13104350436)) % m13204350435();
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ04000400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m1330400040004000400(Continuation<? super byte[]> continuation) {
            int iM13104350435 = ((m13104350435() + m129043504350435()) * m13104350435()) % m13204350435();
            m130043504350435();
            C0010 c0010Create = create(continuation);
            int iM13104350436 = m13104350435();
            int iM129043504350435 = (iM13104350436 * (m129043504350435() + iM13104350436)) % m13204350435();
            return c0010Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$authenticate$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0011 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.AuthenticationCallback f78040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎЎ040E, reason: contains not printable characters */
        public int f79040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ FragmentActivity f80040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.PromptInfo f81040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0011(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super C0011> continuation) {
            super(1, continuation);
            this.f80040E040E040E = fragmentActivity;
            this.f81040E040E040E = promptInfo;
            this.f78040E040E040E040E = authenticationCallback;
        }

        /* JADX INFO: renamed from: е04350435ееее, reason: contains not printable characters */
        public static int m13404350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435еее, reason: contains not printable characters */
        public static int m13504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ееее, reason: contains not printable characters */
        public static int m1360435() {
            return 24;
        }

        /* JADX INFO: renamed from: еее0435еее, reason: contains not printable characters */
        public static int m1370435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MME.this.new C0011(this.f80040E040E040E, this.f81040E040E040E, this.f78040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m1360435() + m1370435()) * m1360435()) % m13504350435() != m13404350435()) {
                int iM1360435 = ((m1360435() + m1370435()) * m1360435()) % m13504350435();
                m13404350435();
            }
            return m138040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f79040E040E040E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            FragmentActivity fragmentActivity = this.f80040E040E040E;
            int iM1360435 = ((m1360435() + m1370435()) * m1360435()) % m13504350435();
            m13404350435();
            BiometricPrompt.PromptInfo promptInfo = this.f81040E040E040E;
            int iM1360436 = ((m1360435() + m1370435()) * m1360435()) % m13504350435();
            m13404350435();
            r5.ЩЩ0429042904290429Щ(fragmentActivity, promptInfo, this.f78040E040E040E040E);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ѐ04000400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final Object m138040004000400(Continuation<? super Unit> continuation) {
            if (((m1360435() + m1370435()) * m1360435()) % m13504350435() != m13404350435()) {
                int iM1360435 = ((m1360435() + m1370435()) * m1360435()) % m13504350435();
                m13404350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$init$1", f = "MME.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0012 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431043104310431б, reason: contains not printable characters */
        public int f8304310431043104310431;

        /* JADX INFO: renamed from: б04310431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f84043104310431;

        /* JADX INFO: renamed from: б0431б0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f85043104310431;

        /* JADX INFO: renamed from: б0431бббб0431, reason: contains not printable characters */
        public final /* synthetic */ MME f8604310431;

        /* JADX INFO: renamed from: бб0431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ String f8704310431;

        /* JADX INFO: renamed from: ббб0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f8804310431;

        /* JADX INFO: renamed from: бббббб0431, reason: contains not printable characters */
        public final /* synthetic */ Application f890431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0012(Application application, MME mme, String str, byte[] bArr, String str2, String str3, Continuation<? super C0012> continuation) {
            super(1, continuation);
            this.f890431 = application;
            this.f8604310431 = mme;
            this.f8704310431 = str;
            this.f84043104310431 = bArr;
            this.f8804310431 = str2;
            this.f85043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶѶ, reason: contains not printable characters */
        public static int m139047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶѶ, reason: contains not printable characters */
        public static int m14004760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶѶ, reason: contains not printable characters */
        public static int m14104760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶѶ, reason: contains not printable characters */
        public static int m1420476() {
            return 74;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0012 c0012 = new C0012(this.f890431, this.f8604310431, this.f8704310431, this.f84043104310431, this.f8804310431, this.f85043104310431, continuation);
            int iM1420476 = ((m1420476() + m14104760476()) * m1420476()) % m139047604760476();
            m14004760476();
            int iM1420477 = m1420476();
            int iM14104760476 = (iM1420477 * (m14104760476() + iM1420477)) % m139047604760476();
            return c0012;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m1420476() + m14104760476()) * m1420476()) % m139047604760476() != m14004760476()) {
                int iM1420476 = ((m1420476() + m14104760476()) * m1420476()) % m139047604760476();
                m14004760476();
            }
            return m143040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8304310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            ResultKt.throwOnFailure(obj);
            int iM1420476 = m1420476();
            int iM14104760476 = (iM1420476 * (m14104760476() + iM1420476)) % m139047604760476();
            ϕΰΰΰϕϕΰ.ФФ04240424042404240424(this.f890431);
            ψψψψψψξ r3 = MME.access$getApi(this.f8604310431);
            String str = this.f8704310431;
            int iM1420477 = ((m1420476() + m14104760476()) * m1420476()) % m139047604760476();
            m14004760476();
            byte[] bArr = this.f84043104310431;
            String str2 = this.f8804310431;
            String str3 = this.f85043104310431;
            this.f8304310431043104310431 = 1;
            return r3.Щ042904290429Щ04290429(str, bArr, str2, str3, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
        }

        /* JADX INFO: renamed from: Ѐ04000400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m143040004000400(Continuation<? super String> continuation) {
            int iM1420476 = ((m1420476() + m14104760476()) * m1420476()) % m139047604760476();
            m14004760476();
            C0012 c0012Create = create(continuation);
            int iM1420477 = m1420476();
            int iM14104760476 = (iM1420477 * (m14104760476() + iM1420477)) % m139047604760476();
            return c0012Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getLocalModelScoringState$1", f = "MME.kt", i = {}, l = {811}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0013 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: бб04310431б0431б, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f91043104310431;

        /* JADX INFO: renamed from: ббб0431б0431б, reason: contains not printable characters */
        public int f9204310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0013(MMEConstants.MLEventType mLEventType, Continuation<? super C0013> continuation) {
            super(1, continuation);
            this.f91043104310431 = mLEventType;
        }

        /* JADX INFO: renamed from: е04350435ее04350435, reason: contains not printable characters */
        public static int m1440435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435е04350435, reason: contains not printable characters */
        public static int m1450435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ее04350435, reason: contains not printable characters */
        public static int m146043504350435() {
            return 67;
        }

        /* JADX INFO: renamed from: еее0435е04350435, reason: contains not printable characters */
        public static int m147043504350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m146043504350435() + m147043504350435()) * m146043504350435()) % m1450435043504350435() != m1440435043504350435()) {
                int iM146043504350435 = ((m146043504350435() + m147043504350435()) * m146043504350435()) % m1450435043504350435();
                m1440435043504350435();
            }
            return MME.this.new C0013(this.f91043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM14804000400040004000400 = m14804000400040004000400((Continuation) obj);
            int iM146043504350435 = m146043504350435() + m147043504350435();
            int iM146043504350436 = ((m146043504350435() + m147043504350435()) * m146043504350435()) % m1450435043504350435();
            m1440435043504350435();
            int iM146043504350437 = (iM146043504350435 * m146043504350435()) % m1450435043504350435();
            m1440435043504350435();
            return objM14804000400040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9204310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            MMEConstants.MLEventType mLEventType = this.f91043104310431;
            this.f9204310431 = 1;
            int iM146043504350435 = ((m146043504350435() + m147043504350435()) * m146043504350435()) % m1450435043504350435();
            m1440435043504350435();
            Object obj2 = r5.ЩЩ042904290429Щ0429(mLEventType, this);
            int iM146043504350436 = ((m146043504350435() + m147043504350435()) * m146043504350435()) % m1450435043504350435();
            m1440435043504350435();
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ04000400040004000400Ѐ, reason: contains not printable characters */
        public final Object m14804000400040004000400(Continuation<? super MLScoringLog> continuation) {
            C0013 c0013Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM146043504350435 = m146043504350435();
            int iM147043504350435 = (iM146043504350435 * (m147043504350435() + iM146043504350435)) % m1450435043504350435();
            return c0013Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/MMENetworking;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0014 extends Lambda implements Function0<MMENetworking> {

        /* JADX INFO: renamed from: б0431б04310431б0431, reason: contains not printable characters */
        public static final C0014 f930431043104310431;

        static {
            C0014 c0014 = new C0014();
            int iM15204760476 = ((m15204760476() + m151047604760476()) * m15204760476()) % m1490476047604760476();
            m150047604760476();
            f930431043104310431 = c0014;
            int iM15204760477 = m15204760476();
            int iM151047604760476 = (iM15204760477 * (m151047604760476() + iM15204760477)) % m1490476047604760476();
        }

        public C0014() {
            super(0);
        }

        /* JADX INFO: renamed from: Ѷ047604760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m1490476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m150047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m151047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m15204760476() {
            return 21;
        }

        /* JADX INFO: renamed from: Ѐ040004000400ЀЀ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final MMENetworking invoke() {
            ψψψψξξψ r3 = ψψψψξξψ.ъъ044Aъ044A044A044A.Ї0407ЇЇЇ04070407();
            int iM15204760476 = (m15204760476() + m151047604760476()) * m15204760476();
            int iM15204760477 = ((m15204760476() + m151047604760476()) * m15204760476()) % m1490476047604760476();
            m150047604760476();
            int iM1490476047604760476 = iM15204760476 % m1490476047604760476();
            m150047604760476();
            return r3.Щ04290429ЩЩЩЩ();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxDestroyItem$1", f = "MME.kt", i = {}, l = {948}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0015 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б0431б0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f9504310431043104310431;

        /* JADX INFO: renamed from: бб0431б043104310431, reason: contains not printable characters */
        public int f960431043104310431;

        /* JADX INFO: renamed from: ббб0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ String f970431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0015(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0015> continuation) {
            super(1, continuation);
            this.f970431043104310431 = str;
            this.f9504310431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶ0476, reason: contains not printable characters */
        public static int m154047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶ0476, reason: contains not printable characters */
        public static int m15504760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶ0476, reason: contains not printable characters */
        public static int m15604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶѶ0476, reason: contains not printable characters */
        public static int m1570476() {
            return 8;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0015 c0015 = MME.this.new C0015(this.f970431043104310431, this.f9504310431043104310431, continuation);
            int iM1570476 = m1570476();
            int iM15604760476 = (iM1570476 * (m15604760476() + iM1570476)) % m154047604760476();
            int iM1570477 = ((m1570476() + m15604760476()) * m1570476()) % m154047604760476();
            m15504760476();
            return c0015;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM1570476 = m1570476();
            int iM15604760476 = (iM1570476 * (m15604760476() + iM1570476)) % m154047604760476();
            Object objM158040004000400 = m158040004000400((Continuation) obj);
            int iM1570477 = ((m1570476() + m15604760476()) * m1570476()) % m154047604760476();
            m15504760476();
            return objM158040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f960431043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MME.access$getApi(MME.this);
                String str = this.f970431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f9504310431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f960431043104310431 = 1;
                return r6.ѫѫѫ046Bѫѫѫ(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            if (((m1570476() + m15604760476()) * m1570476()) % m154047604760476() == m15504760476()) {
                throw illegalStateException;
            }
            int iM1570476 = ((m1570476() + m15604760476()) * m1570476()) % m154047604760476();
            m15504760476();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m158040004000400(Continuation<? super String> continuation) {
            int iM1570476 = m1570476();
            if ((iM1570476 * (m15604760476() + iM1570476)) % m154047604760476() != 0) {
                int iM1570477 = ((m1570476() + m15604760476()) * m1570476()) % m154047604760476();
                m15504760476();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateListRequestPayload$1", f = "MME.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0016 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б04310431бббб, reason: contains not printable characters */
        public int f9804310431;

        /* JADX INFO: renamed from: б0431б0431ббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f9904310431;

        /* JADX INFO: renamed from: бб04310431ббб, reason: contains not printable characters */
        public final /* synthetic */ String f10004310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0016(List<String> list, String str, Continuation<? super C0016> continuation) {
            super(1, continuation);
            this.f9904310431 = list;
            this.f10004310431 = str;
        }

        /* JADX INFO: renamed from: е04350435043504350435е, reason: contains not printable characters */
        public static int m15904350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ееее0435, reason: contains not printable characters */
        public static int m16004350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435043504350435е, reason: contains not printable characters */
        public static int m1610435043504350435() {
            return 90;
        }

        /* JADX INFO: renamed from: ееееее0435, reason: contains not printable characters */
        public static int m1620435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0016 c0016 = MME.this.new C0016(this.f9904310431, this.f10004310431, continuation);
            int iM1610435043504350435 = ((m1610435043504350435() + m1620435()) * m1610435043504350435()) % m16004350435();
            m15904350435043504350435();
            return c0016;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM1610435043504350435 = m1610435043504350435();
            int iM1620435 = (iM1610435043504350435 * (m1620435() + iM1610435043504350435)) % m16004350435();
            int iM1610435043504350436 = m1610435043504350435();
            int iM1620436 = (iM1610435043504350436 * (m1620435() + iM1610435043504350436)) % m16004350435();
            return m163040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9804310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                List<String> list = this.f9904310431;
                String str = this.f10004310431;
                this.f9804310431 = 1;
                Object obj2 = r5.ЩЩ0429ЩЩЩ0429(list, str, this);
                return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM1610435043504350435 = m1610435043504350435();
                int iM1620435 = (iM1610435043504350435 * (m1620435() + iM1610435043504350435)) % m16004350435();
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM1610435043504350436 = ((m1610435043504350435() + m1620435()) * m1610435043504350435()) % m16004350435();
            m15904350435043504350435();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m163040004000400(Continuation<? super byte[]> continuation) {
            C0016 c0016Create = create(continuation);
            int iM1610435043504350435 = m1610435043504350435() + m1620435();
            int iM1610435043504350436 = m1610435043504350435();
            int iM1610435043504350437 = ((m1610435043504350435() + m1620435()) * m1610435043504350435()) % m16004350435();
            m15904350435043504350435();
            int iM16004350435 = (iM1610435043504350435 * iM1610435043504350436) % m16004350435();
            m15904350435043504350435();
            return c0016Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0017 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎЎ040E, reason: contains not printable characters */
        public static final C0017 f102040E040E;

        static {
            C0017 c0017 = new C0017();
            int iM1670442044204420442 = ((m1670442044204420442() + m16504420442044204420442()) * m1670442044204420442()) % m16604420442044204420442();
            m1640435();
            int iM1670442044204420443 = m1670442044204420442();
            int iM16504420442044204420442 = (iM1670442044204420443 * (m16504420442044204420442() + iM1670442044204420443)) % m16604420442044204420442();
            f102040E040E = c0017;
        }

        public C0017() {
            super(0);
        }

        /* JADX INFO: renamed from: е0435еееее, reason: contains not printable characters */
        public static int m1640435() {
            return 0;
        }

        /* JADX INFO: renamed from: т0442т0442044204420442, reason: contains not printable characters */
        public static int m16504420442044204420442() {
            return 1;
        }

        /* JADX INFO: renamed from: тт04420442044204420442, reason: contains not printable characters */
        public static int m16604420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: ттт0442044204420442, reason: contains not printable characters */
        public static int m1670442044204420442() {
            return 14;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            if (((m1670442044204420442() + m16504420442044204420442()) * m1670442044204420442()) % m16604420442044204420442() != m1640435()) {
                int iM1670442044204420442 = ((m1670442044204420442() + m16504420442044204420442()) * m1670442044204420442()) % m16604420442044204420442();
                m1640435();
            }
            return m16804000400();
        }

        /* JADX INFO: renamed from: ЀЀ0400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final ψψψψψψξ m16804000400() {
            ψψψψξξψ r2 = ψψψψξξψ.ъъ044Aъ044A044A044A.Ї0407ЇЇЇ04070407();
            int iM1670442044204420442 = ((m1670442044204420442() + m16504420442044204420442()) * m1670442044204420442()) % m16604420442044204420442();
            m1640435();
            ψψψψψψξ r3 = r2.Ї04070407Ї040704070407();
            int iM1670442044204420443 = m1670442044204420442();
            int iM16504420442044204420442 = (iM1670442044204420443 * (m16504420442044204420442() + iM1670442044204420443)) % m16604420442044204420442();
            return r3;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$handlePayload$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0018 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: бб0431043104310431б, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1040431043104310431;

        /* JADX INFO: renamed from: ббб043104310431б, reason: contains not printable characters */
        public int f105043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0018(byte[] bArr, Continuation<? super C0018> continuation) {
            super(1, continuation);
            this.f1040431043104310431 = bArr;
        }

        /* JADX INFO: renamed from: ее04350435043504350435, reason: contains not printable characters */
        public static int m16904350435043504350435() {
            return 69;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶѶ, reason: contains not printable characters */
        public static int m17004760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶѶ, reason: contains not printable characters */
        public static int m1710476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶѶ, reason: contains not printable characters */
        public static int m1720476() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0018 c0018 = MME.this.new C0018(this.f1040431043104310431, continuation);
            int iM16904350435043504350435 = m16904350435043504350435();
            if ((iM16904350435043504350435 * (m1710476() + iM16904350435043504350435)) % m1720476() != 0) {
                int iM16904350435043504350436 = m16904350435043504350435();
                int iM1710476 = (iM16904350435043504350436 * (m1710476() + iM16904350435043504350436)) % m1720476();
            }
            return c0018;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM16904350435043504350435 = ((m16904350435043504350435() + m1710476()) * m16904350435043504350435()) % m1720476();
            m17004760476();
            return m17304000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f105043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM16904350435043504350435 = m16904350435043504350435();
            if ((iM16904350435043504350435 * (m1710476() + iM16904350435043504350435)) % m1720476() != 0) {
                int iM16904350435043504350436 = m16904350435043504350435();
                int iM1710476 = (iM16904350435043504350436 * (m1710476() + iM16904350435043504350436)) % m1720476();
            }
            return MME.access$getApi(mme).Щ04290429ЩЩ04290429(this.f1040431043104310431);
        }

        /* JADX INFO: renamed from: ЀЀ0400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m17304000400(Continuation<? super Map<String, Object>> continuation) {
            C0018 c0018Create = create(continuation);
            int iM16904350435043504350435 = m16904350435043504350435();
            int iM1710476 = (iM16904350435043504350435 * (m1710476() + iM16904350435043504350435)) % m1720476();
            Object objInvokeSuspend = c0018Create.invokeSuspend(Unit.INSTANCE);
            int iM16904350435043504350436 = ((m16904350435043504350435() + m1710476()) * m16904350435043504350435()) % m1720476();
            m17004760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getListVersion$1", f = "MME.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0019 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431бб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f106043104310431;

        /* JADX INFO: renamed from: б0431ббб0431б, reason: contains not printable characters */
        public int f10704310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0019(String str, Continuation<? super C0019> continuation) {
            super(1, continuation);
            this.f106043104310431 = str;
        }

        /* JADX INFO: renamed from: е0435043504350435е0435, reason: contains not printable characters */
        public static int m17404350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее04350435, reason: contains not printable characters */
        public static int m175043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435е0435, reason: contains not printable characters */
        public static int m1760435043504350435() {
            return 77;
        }

        /* JADX INFO: renamed from: еееее04350435, reason: contains not printable characters */
        public static int m17704350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM1760435043504350435 = m1760435043504350435();
            int iM17704350435 = (iM1760435043504350435 * (m17704350435() + iM1760435043504350435)) % m175043504350435();
            return MME.this.new C0019(this.f106043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM1780400040004000400 = m1780400040004000400((Continuation) obj);
            int iM1760435043504350435 = ((m1760435043504350435() + m17704350435()) * m1760435043504350435()) % m175043504350435();
            int iM1760435043504350436 = m1760435043504350435();
            int iM17704350435 = (iM1760435043504350436 * (m17704350435() + iM1760435043504350436)) % m175043504350435();
            m17404350435043504350435();
            return objM1780400040004000400;
        }

        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM1760435043504350435 = m1760435043504350435();
            int iM17704350435 = (iM1760435043504350435 * (m17704350435() + iM1760435043504350435)) % m175043504350435();
            int i = this.f10704310431;
            if (i == 0) {
                int iM1760435043504350436 = ((m1760435043504350435() + m17704350435()) * m1760435043504350435()) % m175043504350435();
                m17404350435043504350435();
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                String str = this.f106043104310431;
                this.f10704310431 = 1;
                obj = r5.Щ0429Щ04290429Щ0429(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            if (str2 != null) {
                return str2;
            }
            throw new InMobileFailedException(MMEConstants.MISSING_SIGFILE, "Could not find a valid sigfile");
        }

        /* JADX INFO: renamed from: ЀЀ0400040004000400Ѐ, reason: contains not printable characters */
        public final Object m1780400040004000400(Continuation<? super String> continuation) {
            int iM1760435043504350435 = m1760435043504350435();
            int iM17704350435 = (iM1760435043504350435 * (m17704350435() + iM1760435043504350435)) % m175043504350435();
            C0019 c0019Create = create(continuation);
            int iM1760435043504350436 = m1760435043504350435();
            int iM17704350436 = (iM1760435043504350436 * (m17704350435() + iM1760435043504350436)) % m175043504350435();
            return c0019Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doUnRegister$1", f = "MME.kt", i = {1}, l = {773, 777}, m = "invokeSuspend", n = {EventKeys.PAYLOAD}, s = {"L$0"})
    public static final class C0020 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040EЎЎ040E040E, reason: contains not printable characters */
        public Object f109040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040E040E, reason: contains not printable characters */
        public int f111040E040E040E;

        /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ$θθπππθθ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0021 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: ЎЎ040E040EЎ040E040E, reason: contains not printable characters */
            public static final C0021 f112040E040E040E040E;

            static {
                C0021 c0021 = new C0021();
                int iM18604350435 = m18604350435();
                int iM18704350435 = (iM18604350435 * (m18704350435() + iM18604350435)) % m185043504350435();
                f112040E040E040E040E = c0021;
            }

            public C0021() {
                super(0);
            }

            /* JADX INFO: renamed from: е04350435ее0435е, reason: contains not printable characters */
            public static int m184043504350435() {
                return 0;
            }

            /* JADX INFO: renamed from: е0435е0435е0435е, reason: contains not printable characters */
            public static int m185043504350435() {
                return 2;
            }

            /* JADX INFO: renamed from: ее0435ее0435е, reason: contains not printable characters */
            public static int m18604350435() {
                return 15;
            }

            /* JADX INFO: renamed from: еее0435е0435е, reason: contains not printable characters */
            public static int m18704350435() {
                return 1;
            }

            /* JADX INFO: renamed from: ЀЀ04000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final String invoke() {
                int iM18604350435 = ((m18604350435() + m18704350435()) * m18604350435()) % m185043504350435();
                m184043504350435();
                int iM18604350436 = ((m18604350435() + m18704350435()) * m18604350435()) % m185043504350435();
                m184043504350435();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }
        }

        public C0020(Continuation<? super C0020> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е0435043504350435ее, reason: contains not printable characters */
        public static int m1790435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее0435е, reason: contains not printable characters */
        public static int m18004350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435ее, reason: contains not printable characters */
        public static int m181043504350435() {
            return 10;
        }

        /* JADX INFO: renamed from: еееее0435е, reason: contains not printable characters */
        public static int m1820435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM181043504350435 = m181043504350435();
            int iM1820435 = (iM181043504350435 * (m1820435() + iM181043504350435)) % m18004350435();
            int iM181043504350436 = m181043504350435();
            int iM1820436 = (iM181043504350436 * (m1820435() + iM181043504350436)) % m18004350435();
            return MME.this.new C0020(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0099 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f111040E040E040E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MME mme = MME.this;
                    Result.Companion companion = Result.Companion;
                    ψψψψψψξ r6 = MME.access$getApi(mme);
                    this.f111040E040E040E = 1;
                    obj = r6.Щ0429ЩЩ0429Щ0429(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int iM181043504350435 = ((m181043504350435() + m1820435()) * m181043504350435()) % m18004350435();
                    m1790435043504350435();
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = this.f109040E040E040E040E;
                    ResultKt.throwOnFailure(obj);
                }
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
                obj2 = Result.constructor-impl((byte[]) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                ϕϕϕϕϕΰϕ.ѿ047Fѿѿѿ047F047F(ϕϕΰΰΰϕϕ.оо043Eооо043E, th2, C0021.f112040E040E040E040E);
            }
            ψψψψψψξ r1 = MME.access$getApi(MME.this);
            this.f109040E040E040E040E = obj2;
            this.f111040E040E040E = 2;
            Object obj4 = r1.Щ04290429042904290429Щ(this);
            int iM181043504350436 = ((m181043504350435() + m1820435()) * m181043504350435()) % m18004350435();
            m1790435043504350435();
            if (obj4 != coroutine_suspended) {
                obj3 = obj2;
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: Ѐ040004000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super byte[]> continuation) {
            int iM181043504350435 = m181043504350435();
            if ((iM181043504350435 * (m1820435() + iM181043504350435)) % m18004350435() != 0) {
                int iM181043504350436 = m181043504350435();
                int iM1820435 = (iM181043504350436 * (m1820435() + iM181043504350436)) % m18004350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isRegistered$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0022 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: б04310431б0431б0431, reason: contains not printable characters */
        public int f1130431043104310431;

        public C0022(Continuation<? super C0022> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m189047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m19004760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m19104760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m1920476() {
            return 37;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM1920476 = m1920476();
            int iM19104760476 = (iM1920476 * (m19104760476() + iM1920476)) % m189047604760476();
            return MME.this.new C0022(continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m1920476() + m19104760476()) * m1920476()) % m189047604760476() != m19004760476()) {
                int iM1920476 = ((m1920476() + m19104760476()) * m1920476()) % m189047604760476();
                m19004760476();
            }
            return m193040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1130431043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            try {
                Result.Companion companion = Result.Companion;
                int iM1920476 = ((m1920476() + m19104760476()) * m1920476()) % m189047604760476();
                m19004760476();
                obj2 = Result.constructor-impl(Boxing.boxBoolean(MME.access$getApi(mme).ЩЩ0429Щ042904290429()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 == null) {
                return obj2;
            }
            ϕϕΰΰΰϕϕ.ϕΰΰΰΰϕϕ r3 = ϕϕΰΰΰϕϕ.оо043Eооо043E;
            int iM1920477 = m1920476();
            int iM19104760476 = (iM1920477 * (m19104760476() + iM1920477)) % m189047604760476();
            r3.ѿѿ047F047F047F047Fѿ("An error occurred when attempting to determine whether registration occurred. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            r3.ѿ047F047F047F047F047Fѿ(th2);
            return Boxing.boxBoolean(false);
        }

        /* JADX INFO: renamed from: ЀЀ04000400ЀЀ0400, reason: contains not printable characters */
        public final Object m193040004000400(Continuation<? super Boolean> continuation) {
            int iM1920476 = m1920476();
            int iM19104760476 = (iM1920476 * (m19104760476() + iM1920476)) % m189047604760476();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM1920477 = ((m1920476() + m19104760476()) * m1920476()) % m189047604760476();
            m19004760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxUpdateItem$1", f = "MME.kt", i = {}, l = {903}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0023 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f115042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f11704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧЧ, reason: contains not printable characters */
        public int f1180427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1190427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0023(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0023> continuation) {
            super(1, continuation);
            this.f11704270427 = str;
            this.f115042704270427 = bArr;
            this.f1190427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m1940476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m195047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m196047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m19704760476() {
            return 66;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM19704760476 = m19704760476();
            int iM195047604760476 = (iM19704760476 * (m195047604760476() + iM19704760476)) % m196047604760476();
            C0023 c0023 = MME.this.new C0023(this.f11704270427, this.f115042704270427, this.f1190427, continuation);
            int iM19704760477 = m19704760476();
            int iM195047604760477 = (iM19704760477 * (m195047604760476() + iM19704760477)) % m196047604760476();
            return c0023;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM19704760476 = ((m19704760476() + m195047604760476()) * m19704760476()) % m196047604760476();
            m1940476047604760476();
            return m198040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1180427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f11704270427;
            byte[] bArr = this.f115042704270427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1190427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f1180427 = 1;
            if (r7.ѫѫ046B046Bѫѫѫ(str, bArr, whiteboxPolicyArr2, this) != coroutine_suspended) {
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            int iM19704760476 = m19704760476();
            if ((iM19704760476 * (m195047604760476() + iM19704760476)) % m196047604760476() != 0) {
                int iM19704760477 = m19704760476();
                int iM195047604760476 = (iM19704760477 * (m195047604760476() + iM19704760477)) % m196047604760476();
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ЀЀЀ04000400Ѐ0400, reason: contains not printable characters */
        public final Object m198040004000400(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$2", f = "MME.kt", i = {}, l = {Defaults.RESPONSE_BODY_LIMIT}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0024 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431б04310431бб, reason: contains not printable characters */
        public final /* synthetic */ String f121043104310431;

        /* JADX INFO: renamed from: бб0431б0431бб, reason: contains not printable characters */
        public int f12204310431;

        /* JADX INFO: renamed from: ббб04310431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f12304310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0024(Map<String, String> map, String str, Continuation<? super C0024> continuation) {
            super(1, continuation);
            this.f12304310431 = map;
            this.f121043104310431 = str;
        }

        /* JADX INFO: renamed from: е043504350435ее0435, reason: contains not printable characters */
        public static int m1990435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435е0435, reason: contains not printable characters */
        public static int m200043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435ее0435, reason: contains not printable characters */
        public static int m201043504350435() {
            return 76;
        }

        /* JADX INFO: renamed from: ееее0435е0435, reason: contains not printable characters */
        public static int m20204350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0024 c0024 = MME.this.new C0024(this.f12304310431, this.f121043104310431, continuation);
            int iM201043504350435 = ((m201043504350435() + m20204350435()) * m201043504350435()) % m200043504350435();
            m1990435043504350435();
            int iM201043504350436 = m201043504350435();
            int iM20204350435 = (iM201043504350436 * (m20204350435() + iM201043504350436)) % m200043504350435();
            return c0024;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM201043504350435 = m201043504350435();
            int iM20204350435 = (iM201043504350435 * (m20204350435() + iM201043504350435)) % m200043504350435();
            return m203040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM201043504350435 = ((m201043504350435() + m20204350435()) * m201043504350435()) % m200043504350435();
            m1990435043504350435();
            int i = this.f12204310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f12304310431;
            String str = this.f121043104310431;
            this.f12204310431 = 1;
            Object obj2 = r5.Щ042904290429ЩЩ0429(map, str, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀЀ040004000400Ѐ, reason: contains not printable characters */
        public final Object m203040004000400(Continuation<? super byte[]> continuation) {
            C0024 c0024Create = create(continuation);
            if (((m201043504350435() + m20204350435()) * m201043504350435()) % m200043504350435() != m1990435043504350435()) {
                int iM201043504350435 = m201043504350435();
                int iM20204350435 = (iM201043504350435 * (m20204350435() + iM201043504350435)) % m200043504350435();
            }
            return c0024Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGenerateLogPayload$1", f = "MME.kt", i = {}, l = {580}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMME.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1603#2,9:1156\n1855#2:1165\n1856#2:1167\n1612#2:1168\n1#3:1166\n*S KotlinDebug\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n*L\n570#1:1156,9\n570#1:1165\n570#1:1167\n570#1:1168\n570#1:1166\n*E\n"})
    public static final class C0025 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f124040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ List<String> f125040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ String f126040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ boolean f127040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f128040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f129040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MME f130040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040EЎ040E, reason: contains not printable characters */
        public int f131040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0025(boolean z, Map<String, String> map, List<String> list, MME mme, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0025> continuation) {
            super(1, continuation);
            this.f127040E040E040E = z;
            this.f129040E040E040E = map;
            this.f125040E040E040E040E = list;
            this.f130040E040E040E = mme;
            this.f126040E040E040E040E = str;
            this.f128040E040E040E040E = map2;
            this.f124040E040E040E040E040E = mLEventType;
        }

        /* JADX INFO: renamed from: е043504350435еее, reason: contains not printable characters */
        public static int m204043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435ее, reason: contains not printable characters */
        public static int m20504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435еее, reason: contains not printable characters */
        public static int m20604350435() {
            return 3;
        }

        /* JADX INFO: renamed from: ееее0435ее, reason: contains not printable characters */
        public static int m2070435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0025(this.f127040E040E040E, this.f129040E040E040E, this.f125040E040E040E040E, this.f130040E040E040E, this.f126040E040E040E040E, this.f128040E040E040E040E, this.f124040E040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM20604350435 = m20604350435();
            int iM2070435 = (iM20604350435 * (m2070435() + iM20604350435)) % m20504350435();
            Object objM20804000400 = m20804000400((Continuation) obj);
            int iM20604350436 = ((m20604350435() + m2070435()) * m20604350435()) % m20504350435();
            m204043504350435();
            return objM20804000400;
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            List listEmptyList;
            Map<String, String> map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f131040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (this.f127040E040E040E && ((map = this.f129040E040E040E) == null || map.isEmpty())) {
                int iM20604350435 = ((m20604350435() + m2070435()) * m20604350435()) % m20504350435();
                m204043504350435();
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            List<String> list = this.f125040E040E040E040E;
            if (list != null) {
                listEmptyList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ΰνΰΰννν r3 = ΰνΰΰννν.о043E043Eоооо.л043Bл043B043B043Bл((String) it.next());
                    if (r3 != null) {
                        listEmptyList.add(r3);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList;
            List<String> listEmptyList2 = this.f125040E040E040E040E;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            boolean zContains = listEmptyList2.contains(MMEConstants.AMD_LOG);
            if (!zContains && list2.isEmpty()) {
                List<String> listEmptyList3 = this.f125040E040E040E040E;
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                if (!listEmptyList3.isEmpty()) {
                    List<String> listEmptyList4 = this.f125040E040E040E040E;
                    if (listEmptyList4 == null) {
                        listEmptyList4 = CollectionsKt.emptyList();
                    }
                    throw new InvalidParameterException(MMEConstants.SELECTED_LOGS_NOT_IN_SERVER_LOG_CONFIGURATION, "Selected logs are not in the server log config: " + listEmptyList4);
                }
            }
            ψψψψψψξ r4 = MME.access$getApi(this.f130040E040E040E);
            Map<String, String> map2 = this.f129040E040E040E;
            String str = this.f126040E040E040E040E;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f128040E040E040E040E;
            MMEConstants.MLEventType mLEventType = this.f124040E040E040E040E040E;
            int iM20604350436 = ((m20604350435() + m2070435()) * m20604350435()) % m20504350435();
            m204043504350435();
            this.f131040E040E = 1;
            Object obj2 = r4.ЩЩЩ0429ЩЩ0429(list2, zContains, map2, str, map3, mLEventType, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m20804000400(Continuation<? super byte[]> continuation) {
            int iM20604350435 = ((m20604350435() + m2070435()) * m20604350435()) % m20504350435();
            m204043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isBiometricsEnrolled$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0026 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб04310431бб0431, reason: contains not printable characters */
        public int f133043104310431;

        public C0026(Continuation<? super C0026> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m209047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m21004760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m21104760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m2120476() {
            return 99;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0026 c0026 = MME.this.new C0026(continuation);
            if (((m2120476() + m21004760476()) * m2120476()) % m21104760476() != m209047604760476()) {
                int iM2120476 = ((m2120476() + m21004760476()) * m2120476()) % m21104760476();
                m209047604760476();
            }
            return c0026;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM2120476 = m2120476();
            int iM21004760476 = (iM2120476 * (m21004760476() + iM2120476)) % m21104760476();
            return m21304000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM2120476 = m2120476();
            if ((iM2120476 * (m21004760476() + iM2120476)) % m21104760476() != 0) {
                int iM2120477 = ((m2120476() + m21004760476()) * m2120476()) % m21104760476();
                m209047604760476();
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f133043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(MME.access$getApi(MME.this).ЩЩЩЩ042904290429());
        }

        /* JADX INFO: renamed from: ЀЀЀ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m21304000400(Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getMalwareDetectionState$1", f = "MME.kt", i = {}, l = {856}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0027 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: б043104310431б0431б, reason: contains not printable characters */
        public int f1340431043104310431;

        public C0027(Continuation<? super C0027> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е043504350435е04350435, reason: contains not printable characters */
        public static int m21404350435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435ее043504350435, reason: contains not printable characters */
        public static int m2150435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее04350435е04350435, reason: contains not printable characters */
        public static int m2160435043504350435() {
            return 9;
        }

        /* JADX INFO: renamed from: ееее043504350435, reason: contains not printable characters */
        public static int m217043504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0027 c0027 = MME.this.new C0027(continuation);
            int iM2160435043504350435 = m2160435043504350435();
            int iM21404350435043504350435 = (iM2160435043504350435 * (m21404350435043504350435() + iM2160435043504350435)) % m217043504350435();
            int iM2160435043504350436 = m2160435043504350435();
            int iM21404350435043504350436 = (iM2160435043504350436 * (m21404350435043504350435() + iM2160435043504350436)) % m217043504350435();
            return c0027;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MalwareLog> continuation = (Continuation) obj;
            int iM2160435043504350435 = m2160435043504350435();
            if ((iM2160435043504350435 * (m21404350435043504350435() + iM2160435043504350435)) % m217043504350435() != 0) {
                int iM2160435043504350436 = m2160435043504350435();
                int iM21404350435043504350435 = (iM2160435043504350436 * (m21404350435043504350435() + iM2160435043504350436)) % m217043504350435();
            }
            return m2180400(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1340431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM2160435043504350435 = m2160435043504350435();
                int iM21404350435043504350435 = (iM2160435043504350435 * (m21404350435043504350435() + iM2160435043504350435)) % m217043504350435();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int iM2160435043504350436 = m2160435043504350435();
            int iM21404350435043504350436 = (iM2160435043504350436 * (m21404350435043504350435() + iM2160435043504350436)) % m217043504350435();
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            this.f1340431043104310431 = 1;
            Object obj2 = r4.Щ0429042904290429Щ0429(this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m2180400(Continuation<? super MalwareLog> continuation) {
            if (((m2160435043504350435() + m21404350435043504350435()) * m2160435043504350435()) % m217043504350435() != m2150435043504350435()) {
                int iM2160435043504350435 = ((m2160435043504350435() + m21404350435043504350435()) * m2160435043504350435()) % m217043504350435();
                m2150435043504350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateCustomerResponsePayload$1", f = "MME.kt", i = {}, l = {1055}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0028 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040E040E, reason: contains not printable characters */
        public int f136040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f137040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f138040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f139040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f140040E040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0028(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super C0028> continuation) {
            super(1, continuation);
            this.f138040E040E040E040E = inAuthenticateMessage;
            this.f139040E040E040E040E = str;
            this.f137040E040E040E040E040E = str2;
            this.f140040E040E040E040E = str3;
        }

        /* JADX INFO: renamed from: е043504350435е0435е, reason: contains not printable characters */
        public static int m2190435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее04350435е, reason: contains not printable characters */
        public static int m220043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435е0435е, reason: contains not printable characters */
        public static int m221043504350435() {
            return 41;
        }

        /* JADX INFO: renamed from: ееее04350435е, reason: contains not printable characters */
        public static int m22204350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MME.this.new C0028(this.f138040E040E040E040E, this.f139040E040E040E040E, this.f137040E040E040E040E040E, this.f140040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM221043504350435 = ((m221043504350435() + m22204350435()) * m221043504350435()) % m220043504350435();
            int iM221043504350436 = ((m221043504350435() + m22204350435()) * m221043504350435()) % m220043504350435();
            m2190435043504350435();
            m2190435043504350435();
            return m22304000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f136040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            InAuthenticateMessage inAuthenticateMessage = this.f138040E040E040E040E;
            String str = this.f139040E040E040E040E;
            String str2 = this.f137040E040E040E040E040E;
            String str3 = this.f140040E040E040E040E;
            if (((m221043504350435() + m22204350435()) * m221043504350435()) % m220043504350435() != m2190435043504350435()) {
                int iM221043504350435 = ((m221043504350435() + m22204350435()) * m221043504350435()) % m220043504350435();
                m2190435043504350435();
            }
            this.f136040E040E040E040E040E = 1;
            Object obj2 = r3.ЩЩЩЩЩЩ0429(inAuthenticateMessage, str, str2, str3, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m22304000400(Continuation<? super byte[]> continuation) {
            C0028 c0028Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM221043504350435 = ((m221043504350435() + m22204350435()) * m221043504350435()) % m220043504350435();
            m2190435043504350435();
            int iM221043504350436 = m221043504350435();
            int iM22204350435 = (iM221043504350436 * (m22204350435() + iM221043504350436)) % m220043504350435();
            return c0028Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$upgrade$1", f = "MME.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0029 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431043104310431б0431, reason: contains not printable characters */
        public final /* synthetic */ Application f14204310431043104310431;

        /* JADX INFO: renamed from: б04310431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f1430431043104310431;

        /* JADX INFO: renamed from: б0431ббб04310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f144043104310431;

        /* JADX INFO: renamed from: бб043104310431б0431, reason: contains not printable characters */
        public int f1450431043104310431;

        /* JADX INFO: renamed from: бб0431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ MME f146043104310431;

        /* JADX INFO: renamed from: ббб0431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f147043104310431;

        /* JADX INFO: renamed from: ббббб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f14804310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0029(Application application, String str, byte[] bArr, MME mme, String str2, String str3, Continuation<? super C0029> continuation) {
            super(1, continuation);
            this.f14204310431043104310431 = application;
            this.f14804310431 = str;
            this.f144043104310431 = bArr;
            this.f146043104310431 = mme;
            this.f1430431043104310431 = str2;
            this.f147043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m2240476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m225047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m226047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m22704760476() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM22704760476 = m22704760476();
            int iM226047604760476 = (iM22704760476 * (m226047604760476() + iM22704760476)) % m2240476047604760476();
            C0029 c0029 = new C0029(this.f14204310431043104310431, this.f14804310431, this.f144043104310431, this.f146043104310431, this.f1430431043104310431, this.f147043104310431, continuation);
            int iM22704760477 = ((m22704760476() + m226047604760476()) * m22704760476()) % m2240476047604760476();
            m225047604760476();
            return c0029;
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1450431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM22704760476 = ((m22704760476() + m226047604760476()) * m22704760476()) % m2240476047604760476();
                m225047604760476();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ϕΰΰΰϕϕΰ.ФФ04240424042404240424(this.f14204310431043104310431);
            String str = this.f14804310431;
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_ACCOUNTGUID, "AccountGUID is null or empty during initialize");
            }
            byte[] bArr = this.f144043104310431;
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVERKEYSMESSAGE, "ServerKeysMessage is null or empty during initialize");
            }
            int iM22704760477 = ((m22704760476() + m226047604760476()) * m22704760476()) % m2240476047604760476();
            m225047604760476();
            ψψψψψψξ r3 = MME.access$getApi(this.f146043104310431);
            String str2 = this.f14804310431;
            byte[] bArr2 = this.f144043104310431;
            String str3 = this.f1430431043104310431;
            String str4 = this.f147043104310431;
            this.f1450431043104310431 = 1;
            Object obj2 = r3.ѫѫ046Bѫѫѫѫ(str2, bArr2, str3, str4, (String) null, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀЀЀ0400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super byte[]> continuation) {
            C0029 c0029Create = create(continuation);
            if (((m22704760476() + m226047604760476()) * m22704760476()) % m2240476047604760476() != m225047604760476()) {
                int iM22704760476 = ((m22704760476() + m226047604760476()) * m22704760476()) % m2240476047604760476();
                m225047604760476();
            }
            return c0029Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Lazy<MME> lazy = LazyKt.lazy(new Function0<MME>() { // from class: com.inmobile.MME$Companion$instance$2
            static {
                int iM92044204420442 = m92044204420442();
                if ((iM92044204420442 * (m900442044204420442() + iM92044204420442)) % m910442044204420442() != 0) {
                    int iM92044204420443 = m92044204420442();
                    int iM900442044204420442 = (iM92044204420443 * (m900442044204420442() + iM92044204420443)) % m910442044204420442();
                }
            }

            /* JADX INFO: renamed from: т04420442т044204420442, reason: contains not printable characters */
            public static int m8904420442044204420442() {
                return 0;
            }

            /* JADX INFO: renamed from: т0442тт044204420442, reason: contains not printable characters */
            public static int m900442044204420442() {
                return 1;
            }

            /* JADX INFO: renamed from: тт0442т044204420442, reason: contains not printable characters */
            public static int m910442044204420442() {
                return 2;
            }

            /* JADX INFO: renamed from: тттт044204420442, reason: contains not printable characters */
            public static int m92044204420442() {
                return 73;
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MME m93invoke() {
                int iM92044204420442 = m92044204420442();
                int iM92044204420443 = ((m92044204420442() + m900442044204420442()) * m92044204420442()) % m910442044204420442();
                m8904420442044204420442();
                int iM900442044204420442 = (iM92044204420442 * (m900442044204420442() + iM92044204420442)) % m910442044204420442();
                CoroutineScope coroutineScope = null;
                return new MME(coroutineScope, 1, coroutineScope);
            }
        });
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m8504420442() != f440442044204420442) {
            f43044204420442 = 10;
            f440442044204420442 = 79;
        }
        instance$delegate = lazy;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MME() {
        CoroutineScope coroutineScope = null;
        this(coroutineScope, 1, coroutineScope);
    }

    public MME(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        this.scope = coroutineScope;
        this.api = LazyKt.lazy(C0017.f102040E040E);
        this.networking = LazyKt.lazy(C0014.f930431043104310431);
    }

    public /* synthetic */ MME(CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : coroutineScope);
    }

    public static final /* synthetic */ ψψψψψψξ access$getApi(MME mme) {
        ψψψψψψξ api = mme.getApi();
        int iM830442044204420442 = (m830442044204420442() + f420442044204420442) * m830442044204420442();
        int i = f45044204420442;
        if (iM830442044204420442 % i != f440442044204420442) {
            f43044204420442 = 47;
            f440442044204420442 = 1;
            if ((47 * (f420442044204420442 + 47)) % i != 0) {
                f43044204420442 = 85;
                f440442044204420442 = 78;
            }
        }
        return api;
    }

    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        Lazy<MME> lazy = instance$delegate;
        if (((f43044204420442 + m8204420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 78;
        }
        return lazy;
    }

    private final void doGenerateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionId, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, boolean validateCustomLog, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = 91;
            f440442044204420442 = m830442044204420442();
        }
        CoroutineScope coroutineScope = this.scope;
        C0025 c0025 = new C0025(validateCustomLog, customLog, logSelectionList, this, transactionId, disclosureMap, eventType, null);
        if (((f43044204420442 + m8204420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 72;
            f440442044204420442 = 90;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6004", "MME:generateLogPayload:", callback, c0025);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doGenerateLogPayload$default(MME mme, List list, Map map, String str, Map map2, boolean z, MMEConstants.MLEventType mLEventType, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 65;
            int iM830442044204420442 = m830442044204420442();
            f440442044204420442 = iM830442044204420442;
            int i3 = f43044204420442;
            if (((f420442044204420442 + i3) * i3) % f45044204420442 != iM830442044204420442) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = 45;
            }
        }
        mme.doGenerateLogPayload(list, map, str, map2, z, mLEventType, inMobileByteArrayCallback);
    }

    private final void doGeneratePendingMessagesRequest(String uID, InMobileCallback<byte[]> callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        CoroutineScope coroutineScope = this.scope;
        C0007 c0007 = new C0007(uID, null);
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != m84044204420442()) {
            f43044204420442 = 70;
            f440442044204420442 = 72;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "4013", "MME:generatePendingMessagesRequest:", callback, c0007);
    }

    private final void doUnRegister(InMobileByteArrayCallback callback) {
        CoroutineScope coroutineScope = this.scope;
        int iM8204420442044204420442 = f43044204420442 + m8204420442044204420442();
        int i = f43044204420442;
        if ((iM8204420442044204420442 * i) % f45044204420442 != f440442044204420442) {
            if ((i * (f420442044204420442 + i)) % m8504420442() != 0) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = m830442044204420442();
            }
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 45;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6010", "MME:unRegister:", callback, new C0020(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = m830442044204420442();
                int i3 = f43044204420442;
                if ((i3 * (f420442044204420442 + i3)) % f45044204420442 != 0) {
                    f43044204420442 = 84;
                    f440442044204420442 = m830442044204420442();
                }
            }
            map = null;
        }
        mme.generateCustomLogPayload(map, inMobileByteArrayCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, Map map2, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
                f43044204420442 = 6;
                f440442044204420442 = m830442044204420442();
            }
            map2 = null;
        }
        mme.generateCustomLogPayload(map, map2, inMobileByteArrayCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, Map map2, MMEConstants.MLEventType mLEventType, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != m84044204420442()) {
                f43044204420442 = 28;
                f440442044204420442 = 4;
            }
            map2 = null;
        }
        if ((i & 4) != 0) {
            mLEventType = null;
        }
        if (((m830442044204420442() + f420442044204420442) * m830442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        mme.generateCustomLogPayload(map, map2, mLEventType, inMobileByteArrayCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateLogPayload$default(MME mme, List list, Map map, String str, Map map2, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        int i2 = i & 4;
        int i3 = f43044204420442;
        if (((f420442044204420442 + i3) * i3) % f45044204420442 != m84044204420442()) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 37;
        }
        if (i2 != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        int i4 = f43044204420442;
        if (((f420442044204420442 + i4) * i4) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 7;
            f440442044204420442 = 60;
        }
        mme.generateLogPayload(list, map, str, map2, inMobileByteArrayCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateLogPayload$default(MME mme, List list, Map map, String str, Map map2, MMEConstants.MLEventType mLEventType, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 54;
            f440442044204420442 = m830442044204420442();
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            mLEventType = null;
        }
        mme.generateLogPayload(list, map, str, map2, mLEventType, inMobileByteArrayCallback);
    }

    private final ψψψψψψξ getApi() {
        Lazy lazy = this.api;
        int i = f43044204420442;
        int i2 = ((f420442044204420442 + i) * i) % f45044204420442;
        int iM84044204420442 = m84044204420442();
        if (((f43044204420442 + m8204420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 86;
            f440442044204420442 = 71;
        }
        if (i2 != iM84044204420442) {
            f43044204420442 = 8;
            f420442044204420442 = m830442044204420442();
        }
        return (ψψψψψψξ) lazy.getValue();
    }

    public static final MME getInstance() {
        Companion companion = INSTANCE;
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 8;
        }
        MME companion2 = companion.getInstance();
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = 73;
            f440442044204420442 = m830442044204420442();
        }
        return companion2;
    }

    /* JADX INFO: renamed from: т0442044204420442т0442, reason: contains not printable characters */
    public static int m8204420442044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: т0442т04420442т0442, reason: contains not printable characters */
    public static int m830442044204420442() {
        return 29;
    }

    /* JADX INFO: renamed from: тт0442т0442т0442, reason: contains not printable characters */
    public static int m84044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: ттттт04420442, reason: contains not printable characters */
    public static int m8504420442() {
        return 2;
    }

    public final void authenticate(Application application, FragmentActivity activity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        int i = f43044204420442;
        int iM8204420442044204420442 = i * (m8204420442044204420442() + i);
        int i2 = f45044204420442;
        if (iM8204420442044204420442 % i2 != 0) {
            int i3 = f43044204420442;
            if (((f420442044204420442 + i3) * i3) % i2 != f440442044204420442) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = m830442044204420442();
            }
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("6022", "MME:authenticate:", new C0011(activity, promptInfo, callback, null));
    }

    public final void generateCustomLogPayload(Map<String, String> customLog, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m830442044204420442() + m8204420442044204420442()) * m830442044204420442()) % f45044204420442 != m84044204420442()) {
            int i = f43044204420442;
            if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = 19;
            }
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        doGenerateLogPayload$default(this, null, customLog, null, null, true, null, callback, 45, null);
    }

    public final void generateCustomLogPayload(Map<String, String> customLog, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, null, callback, 37, null);
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % m8504420442() != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 26;
        }
        if (i3 % f45044204420442 != f440442044204420442) {
            f43044204420442 = 70;
            f440442044204420442 = 90;
        }
    }

    public final void generateCustomLogPayload(Map<String, String> customLog, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != m84044204420442()) {
            f43044204420442 = 4;
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, eventType, callback, 5, null);
    }

    public final void generateCustomerResponsePayload(InAuthenticateMessage inAuthenticateMessage, String response, String eventId, String priority, InMobileCallback<byte[]> callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m8504420442() != f440442044204420442) {
            f43044204420442 = 16;
            f440442044204420442 = 95;
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int i2 = f43044204420442;
        if ((i2 * (m8204420442044204420442() + i2)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 45;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "4006", "MME:generateCustomerResponsePayload:", callback, new C0028(inAuthenticateMessage, response, eventId, priority, null));
    }

    public final void generateDeltaRequestPayload(List<String> requestSelectionList, String toVersion, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 94;
        }
        if (i3 % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 53;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6007", "MME:generateDeltaRequestPayload:", callback, new C0004(requestSelectionList, toVersion, null));
    }

    public final void generateListRequestPayload(List<String> requestSelectionList, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            int iM830442044204420442 = m830442044204420442();
            f43044204420442 = iM830442044204420442;
            f440442044204420442 = 55;
            if (((iM830442044204420442 + m8204420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
                f43044204420442 = 68;
                f440442044204420442 = m830442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        generateListRequestPayload(requestSelectionList, null, callback);
    }

    public final void generateListRequestPayload(List<String> requestSelectionList, String version, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int iM8204420442044204420442 = f43044204420442 + m8204420442044204420442();
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        if ((iM8204420442044204420442 * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 6;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6006", "MME:generateListRequestPayload:", callback, new C0016(requestSelectionList, version, null));
    }

    public final void generateLogPayload(InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = 90;
            f440442044204420442 = 71;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        doGenerateLogPayload$default(this, null, null, null, null, false, null, callback, 63, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 95;
        }
        if ((i * i3) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 1;
        }
        doGenerateLogPayload$default(this, logSelectionList, null, null, null, false, null, callback, 62, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, String transactionID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m830442044204420442() + f420442044204420442) * m830442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 25;
            int iM830442044204420442 = m830442044204420442();
            f440442044204420442 = iM830442044204420442;
            int i = f43044204420442;
            if (((f420442044204420442 + i) * i) % f45044204420442 != iM830442044204420442) {
                f43044204420442 = 73;
                f440442044204420442 = m830442044204420442();
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, null, transactionID, null, false, null, callback, 58, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = 33;
            f440442044204420442 = m830442044204420442();
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != m84044204420442()) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = 28;
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, null, false, null, callback, 56, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionID, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        if (((m830442044204420442() + f420442044204420442) * m830442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 54;
            f440442044204420442 = m830442044204420442();
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, null, callback, 48, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionID, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f43044204420442 + m8204420442044204420442()) * f43044204420442) % f45044204420442 != m84044204420442()) {
            int i = f43044204420442;
            if (((f420442044204420442 + i) * i) % f45044204420442 != m84044204420442()) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = 3;
            }
            f43044204420442 = 29;
            f440442044204420442 = 46;
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, eventType, callback, 16, null);
    }

    public final void generatePendingMessagesRequest(InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m8504420442() != f440442044204420442) {
            f43044204420442 = 84;
            f440442044204420442 = m830442044204420442();
        }
        doGeneratePendingMessagesRequest(null, callback);
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % m8504420442() != f440442044204420442) {
            f43044204420442 = 84;
            f440442044204420442 = m830442044204420442();
        }
    }

    public final void generatePendingMessagesRequest(String uID, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        int i2 = (f420442044204420442 + i) * i;
        if (((i + m8204420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        if (i2 % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        doGeneratePendingMessagesRequest(uID, callback);
    }

    public final void generateRegistrationPayload(InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
            if (((m830442044204420442() + f420442044204420442) * m830442044204420442()) % m8504420442() != f440442044204420442) {
                f43044204420442 = 39;
                f440442044204420442 = 93;
            }
        }
        generateRegistrationPayload(null, callback);
    }

    public final void generateRegistrationPayload(Map<String, String> customLog, InMobileByteArrayCallback callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        if (customLog == null) {
            int i = f43044204420442;
            int i2 = f420442044204420442;
            int i3 = (i + i2) * i;
            int i4 = f45044204420442;
            if (i3 % i4 != f440442044204420442) {
                f43044204420442 = 15;
                f440442044204420442 = 7;
            }
            int i5 = f43044204420442;
            if (((i2 + i5) * i5) % i4 != f440442044204420442) {
                f43044204420442 = 63;
                f440442044204420442 = m830442044204420442();
            }
            str = "MME:Overloads:generateRegistrationPayload:";
        } else {
            str = "MME:generateRegistrationPayload:";
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6002", str, callback, new C0010(customLog, null));
    }

    public final void generateRegistrationPayload(Map<String, String> customLog, String deviceToken, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        String str = (customLog == null || deviceToken == null) ? "MME:Overloads:generateRegistrationPayload:" : "MME:generateRegistrationPayload:";
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 6;
        }
        C0024 c0024 = new C0024(customLog, deviceToken, null);
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 67;
            f440442044204420442 = m830442044204420442();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6002", str, callback, c0024);
    }

    public final void generateUpdateDeviceTokenPayload(String deviceToken, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        C0006 c0006 = new C0006(deviceToken, null);
        int i2 = f43044204420442;
        if ((i2 * (m8204420442044204420442() + i2)) % m8504420442() != 0) {
            f43044204420442 = 15;
            f440442044204420442 = 33;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "4013", "MME:generateUpdateDeviceTokenPayload:", callback, c0006);
    }

    public final String getListVersion(String listType) throws InMobileException {
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("6008", "MME:getListVersion:", new C0019(listType, null));
    }

    public final void getLocalModelScoringState(MMEConstants.MLEventType eventType, InMobileLocalModelLogCallback callback) {
        int iM830442044204420442 = m830442044204420442();
        if ((iM830442044204420442 * (m8204420442044204420442() + iM830442044204420442)) % m8504420442() != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(eventType, AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        C0013 c0013 = new C0013(eventType, null);
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 56;
            f440442044204420442 = m830442044204420442();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6027", "MME:getLocalModelState:", callback, c0013);
    }

    public final void getMalwareDetectionState(InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(this.scope, "6014", "MME:getMalwareDetectionState:", callback, new C0027(null));
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = f45044204420442;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f440442044204420442) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = m830442044204420442();
            }
            f43044204420442 = 92;
            f440442044204420442 = m830442044204420442();
        }
    }

    public final MMENetworking getNetworking() {
        return (MMENetworking) this.networking.getValue();
    }

    public final void getRootDetectionState(InMobileRootLogCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 81;
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    public final void getRootDetectionState(boolean detectHiddenBinaries, InMobileRootLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int iM830442044204420442 = m830442044204420442();
        if ((iM830442044204420442 * (f420442044204420442 + iM830442044204420442)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        C0005 c0005 = new C0005(detectHiddenBinaries, null);
        if (((f43044204420442 + m8204420442044204420442()) * f43044204420442) % m8504420442() != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6013", "MME:getRootDetectionState:", callback, c0005);
    }

    public final void handlePayload(byte[] opaqueObject, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 90;
            f440442044204420442 = m830442044204420442();
        }
        C0018 c0018 = new C0018(opaqueObject, null);
        if (((m830442044204420442() + f420442044204420442) * m830442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 55;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6009", "MME:handlePayload:", callback, c0018);
    }

    public final void init(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, InMobileStringCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m8504420442() != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 22;
        }
        init(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    public final void init(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, InMobileStringCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(this.scope, "6000", advertisingID == null ? "MME:Overloads:init:" : "MME:init:", callback, new C0012(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, null));
    }

    public final boolean isBiometricsEnrolled() throws InMobileException {
        boolean zBooleanValue = ((Boolean) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("1024", "MME:isBiometricsEnrolled:", new C0026(null))).booleanValue();
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
            int i2 = f43044204420442;
            if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
                f43044204420442 = 25;
                f440442044204420442 = m830442044204420442();
            }
        }
        return zBooleanValue;
    }

    public final boolean isDeviceTokenUpdated(String deviceToken) {
        C0008 c0008 = new C0008(deviceToken, null);
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f45044204420442 != 0) {
            f43044204420442 = 6;
            f440442044204420442 = m830442044204420442();
        }
        if ((i3 * i) % m8504420442() != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        return ((Boolean) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("4014", "MME:isDeviceTokenUpdated:", c0008)).booleanValue();
    }

    public final boolean isRegistered() {
        C0022 c0022 = new C0022(null);
        if (((m830442044204420442() + m8204420442044204420442()) * m830442044204420442()) % f45044204420442 != f440442044204420442) {
            int i = f43044204420442;
            if ((i * (f420442044204420442 + i)) % m8504420442() != 0) {
                f43044204420442 = 95;
                f440442044204420442 = 41;
            }
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 77;
        }
        return ((Boolean) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("1003", "MME:isRegistered:", c0022)).booleanValue();
    }

    public final void unRegister(Context context, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 65;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        ϕΰΰΰϕϕΰ.ФФ04240424042404240424(context);
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = 37;
            f440442044204420442 = m830442044204420442();
        }
        doUnRegister(callback);
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unRegister(context, callback)", imports = {}))
    public final void unRegister(InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        int i2 = f420442044204420442 + i;
        int iM830442044204420442 = m830442044204420442();
        if ((iM830442044204420442 * (f420442044204420442 + iM830442044204420442)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        if ((i2 * i) % m8504420442() != f440442044204420442) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 8;
        }
        upgrade(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        String str = advertisingID == null ? "MME:Overloads:upgrade:" : "MME:upgrade:";
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f45044204420442 != 0) {
            f43044204420442 = m830442044204420442();
            f440442044204420442 = m830442044204420442();
        }
        if (i3 % f45044204420442 != f440442044204420442) {
            f43044204420442 = 13;
            f440442044204420442 = m830442044204420442();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6001", str, callback, new C0029(application, accountGUID, serverKeysMessage, this, applicationID, advertisingID, null));
    }

    public final String whiteBoxCreateItem(String name, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0003 c0003 = new C0003(name, data, policies, null);
        if (((f43044204420442 + m8204420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 22;
            f440442044204420442 = 38;
            int iM830442044204420442 = m830442044204420442();
            if ((iM830442044204420442 * (f420442044204420442 + iM830442044204420442)) % f45044204420442 != 0) {
                f43044204420442 = 53;
                f440442044204420442 = 65;
            }
        }
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("6015", "MME:whiteBoxCreateItem:", c0003);
    }

    public final String whiteBoxDestroyItem(String name, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 91;
            f440442044204420442 = 11;
        }
        C0015 c0015 = new C0015(name, policies, null);
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = 67;
            f440442044204420442 = 60;
        }
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("6018", "MME:whiteBoxDestroyItem:", c0015);
    }

    public final byte[] whiteBoxReadItem(String name, WhiteboxPolicy... policies) throws InMobileException {
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = f45044204420442;
        if (((i + i2) * i) % i3 != f440442044204420442) {
            if ((i * (i2 + i)) % i3 != 0) {
                f43044204420442 = 67;
                f440442044204420442 = m830442044204420442();
            }
            f43044204420442 = m830442044204420442();
            f440442044204420442 = 45;
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (byte[]) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("6017", "MEManager:whiteBoxReadItem:", new C0009(name, policies, null));
    }

    public final String whiteBoxUpdateItem(String name, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        if (((m830442044204420442() + f420442044204420442) * m830442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 1;
            f440442044204420442 = m830442044204420442();
            int iM830442044204420442 = m830442044204420442();
            if ((iM830442044204420442 * (f420442044204420442 + iM830442044204420442)) % m8504420442() != 0) {
                f43044204420442 = m830442044204420442();
                f440442044204420442 = m830442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("6016", "MME:whiteBoxUpdateItem:", new C0023(name, data, policies, null));
    }
}
