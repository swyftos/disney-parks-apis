package com.twilio.twilsock.client;

import com.inmobile.MMEConstants;
import com.newrelic.agent.android.util.Constants;
import com.twilio.twilsock.client.TwilsockImpl.C02071;
import com.twilio.twilsock.util.CommonUtilsKt;
import com.twilio.twilsock.util.ConnectivityMonitor;
import com.twilio.twilsock.util.ConnectivityMonitorImpl;
import com.twilio.twilsock.util.HandledInCppException;
import com.twilio.twilsock.util.HttpRequest;
import com.twilio.twilsock.util.HttpResponse;
import com.twilio.twilsock.util.MultiMapKt;
import com.twilio.twilsock.util.Unsubscriber;
import com.twilio.util.AccountDescriptor;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.FibonacciKt;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.StateMachine;
import com.twilio.util.Timer;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import com.twilio.voice.EventKeys;
import io.ktor.http.HttpStatusCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: Twilsock.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012l\b\u0002\u0010\u0011\u001af\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0012j\u0002`\u001b¢\u0006\u0002\u0010\u001cJ\u000e\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u000201J!\u0010I\u001a\u00020J2\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020N0M¢\u0006\u0002\bOH\u0016J\u0012\u0010P\u001a\u0004\u0018\u0001042\u0006\u0010Q\u001a\u000204H\u0002J\u0015\u0010R\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bS\u0010TJ\b\u0010U\u001a\u00020NH\u0002J\b\u0010V\u001a\u00020NH\u0016J\b\u0010W\u001a\u00020NH\u0002J\u001a\u0010X\u001a\u0002042\u0006\u0010Y\u001a\u00020\u0015H\u0002ø\u0001\u0001¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u0002042\u0006\u0010]\u001a\u00020\u0006H\u0002J\u0010\u0010^\u001a\u0002042\u0006\u0010_\u001a\u00020`H\u0002J*\u0010^\u001a\u0002042\u0006\u0010a\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020bH\u0002ø\u0001\u0001¢\u0006\u0004\bc\u0010dJ\b\u0010e\u001a\u00020NH\u0016J\u0010\u0010f\u001a\u00020N2\u0006\u0010g\u001a\u00020hH\u0002J\u0010\u0010i\u001a\u00020N2\u0006\u0010g\u001a\u00020hH\u0002J\u0010\u0010j\u001a\u00020N2\u0006\u0010k\u001a\u00020lH\u0002J\u0010\u0010m\u001a\u00020N2\u0006\u0010k\u001a\u00020nH\u0002J\u0010\u0010o\u001a\u00020N2\u0006\u0010k\u001a\u00020pH\u0002J\u0010\u0010o\u001a\u00020N2\u0006\u0010q\u001a\u00020bH\u0016J\u0010\u0010r\u001a\u00020N2\u0006\u0010k\u001a\u00020sH\u0002J\u0010\u0010t\u001a\u00020N2\u0006\u0010k\u001a\u00020uH\u0002J$\u0010v\u001a\u00020w2\u0019\b\u0004\u0010L\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020N0M¢\u0006\u0002\bOH\u0082\bJ\"\u0010x\u001a\u00020N2\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020N0M¢\u0006\u0002\bOH\u0082\bJ\b\u0010y\u001a\u00020NH\u0002J\b\u0010z\u001a\u00020NH\u0002J\u0010\u0010{\u001a\u00020N2\u0006\u0010q\u001a\u00020bH\u0016J\u0010\u0010|\u001a\u00020N2\u0006\u0010Q\u001a\u000204H\u0002J\b\u0010}\u001a\u00020NH\u0002J\b\u0010~\u001a\u00020NH\u0016J\u0010\u0010\u007f\u001a\u00020N2\u0006\u0010g\u001a\u00020hH\u0016J\u0019\u0010\u0080\u0001\u001a\u00020N2\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0082\u0001H\u0016J\t\u0010\u0083\u0001\u001a\u00020NH\u0002J\t\u0010\u0084\u0001\u001a\u00020NH\u0002J\u0019\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010_\u001a\u00020`H\u0096@¢\u0006\u0003\u0010\u0087\u0001J0\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010a\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00152\u0007\u0010\u0088\u0001\u001a\u00020bH\u0096@ø\u0001\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\t\u0010\u008b\u0001\u001a\u00020NH\u0002J\t\u0010\u008c\u0001\u001a\u00020NH\u0002J\u0018\u0010\u008d\u0001\u001a\u00020N2\u0006\u0010]\u001a\u00020\u0006H\u0096@¢\u0006\u0003\u0010\u008e\u0001J\r\u0010\u008f\u0001\u001a\u00020N*\u000204H\u0002J\"\u0010\u0090\u0001\u001a\u00020N*\u00020p2\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u0006H\u0002R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010.R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020403¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020403¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0011\u00109\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<R \u0010=\u001a\u0014\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ERr\u0010\u0011\u001af\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0012j\u0002`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockImpl;", "Lcom/twilio/twilsock/client/Twilsock;", "Lcom/twilio/twilsock/client/TwilsockTransportListener;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", EventKeys.URL, "", "useProxy", "", "authData", "Lcom/twilio/twilsock/client/AuthData;", "clientMetadata", "Lcom/twilio/twilsock/client/ClientMetadata;", "continuationTokenStorage", "Lcom/twilio/twilsock/client/ContinuationTokenStorage;", "connectivityMonitor", "Lcom/twilio/twilsock/util/ConnectivityMonitor;", "twilsockTransportFactory", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "Lkotlin/time/Duration;", "connectTimeout", "", "certificates", "listener", "Lcom/twilio/twilsock/client/TwilsockTransport;", "Lcom/twilio/twilsock/client/TwilsockTransportFactory;", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;ZLcom/twilio/twilsock/client/AuthData;Lcom/twilio/twilsock/client/ClientMetadata;Lcom/twilio/twilsock/client/ContinuationTokenStorage;Lcom/twilio/twilsock/util/ConnectivityMonitor;Lkotlin/jvm/functions/Function4;)V", "accountDescriptor", "Lcom/twilio/util/AccountDescriptor;", "getAccountDescriptor", "()Lcom/twilio/util/AccountDescriptor;", "setAccountDescriptor", "(Lcom/twilio/util/AccountDescriptor;)V", "failedReconnectionAttempts", "", "getFailedReconnectionAttempts", "()I", "setFailedReconnectionAttempts", "(I)V", "initRegistrations", "", "getInitRegistrations", "()Ljava/util/Set;", "isConnected", "()Z", "isNetworkAvailable", "observers", "Lcom/twilio/twilsock/client/TwilsockObserver;", "pendingRequests", "", "Lcom/twilio/twilsock/client/TwilsockRequest;", "getPendingRequests", "()Ljava/util/Map;", "sentRequests", "getSentRequests", "state", "Lcom/twilio/twilsock/client/TwilsockState;", "getState", "()Lcom/twilio/twilsock/client/TwilsockState;", "stateMachine", "Lcom/twilio/util/StateMachine;", "Lcom/twilio/twilsock/client/TwilsockEvent;", "Lcom/twilio/twilsock/client/SideEffect;", "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "watchdogTimer", "Lcom/twilio/util/Timer;", "websocket", "addObserver", "Lcom/twilio/twilsock/util/Unsubscriber;", "observer", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "addPendingRequest", "request", "calcDefaultWaitTime", "calcDefaultWaitTime-UwyO8pc", "()J", "cancelWatchdogTimer", "connect", "connectWebSocket", "createInitRequest", "timeout", "createInitRequest-LRDsOJo", "(J)Lcom/twilio/twilsock/client/TwilsockRequest;", "createUpdateTokenRequest", "newToken", "createUpstreamRequest", "httpRequest", "Lcom/twilio/twilsock/util/HttpRequest;", "requestId", "", "createUpstreamRequest-8Mi8wO0", "(Ljava/lang/String;J[B)Lcom/twilio/twilsock/client/TwilsockRequest;", "disconnect", "failAllPendingRequests", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "failAllSentRequests", "handleClientUpdateMessage", "message", "Lcom/twilio/twilsock/client/TwilsockClientUpdateMessage;", "handleCloseMessage", "Lcom/twilio/twilsock/client/TwilsockCloseMessage;", "handleMessageReceived", "Lcom/twilio/twilsock/client/TwilsockMessage;", EventKeys.DATA, "handleNotificationMessage", "Lcom/twilio/twilsock/client/TwilsockNotificationMessage;", "handleReplyMessage", "Lcom/twilio/twilsock/client/TwilsockReplyMessage;", "notifyObservers", "Lkotlinx/coroutines/Job;", "notifyObserversSync", "onConnectivityChanged", "onInitMessageReceived", "onMessageReceived", "onRequestFinished", "onTimeout", "onTransportConnected", "onTransportDisconnected", "populateInitRegistrations", "messageTypes", "", "restartWatchdogTimer", "sendAllPendingRequests", "sendRequest", "Lcom/twilio/twilsock/util/HttpResponse;", "(Lcom/twilio/twilsock/util/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rawMessage", "sendRequest-dWUq8MI", "(Ljava/lang/String;J[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdownWebSocket", "startWatchdogTimer", "updateToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "sendReply", "status", "Lcom/twilio/twilsock/client/Status;", "description", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Timer.kt\ncom/twilio/util/Timer\n+ 5 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n+ 6 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 7 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,983:1\n606#1:1015\n607#1:1018\n601#1,3:1024\n601#1,3:1047\n601#1,3:1055\n601#1,3:1058\n1#2:984\n1855#3,2:985\n1855#3,2:987\n1855#3,2:989\n1855#3,2:1003\n1855#3,2:1016\n24#4,7:991\n111#5,5:998\n105#5,5:1019\n105#5,5:1027\n105#5,5:1032\n105#5,5:1037\n105#5,5:1042\n117#5,5:1050\n105#5,5:1061\n28#6,4:1005\n28#6,4:1010\n28#6,3:1066\n31#6:1070\n211#7:1009\n211#7:1014\n211#7:1069\n*S KotlinDebug\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl\n*L\n746#1:1015\n746#1:1018\n832#1:1024,3\n892#1:1047,3\n910#1:1055,3\n924#1:1058,3\n439#1:985,2\n445#1:987,2\n449#1:989,2\n606#1:1003,2\n746#1:1016,2\n467#1:991,7\n562#1:998,5\n789#1:1019,5\n866#1:1027,5\n873#1:1032,5\n880#1:1037,5\n889#1:1042,5\n900#1:1050,5\n928#1:1061,5\n633#1:1005,4\n662#1:1010,4\n939#1:1066,3\n939#1:1070\n648#1:1009\n685#1:1014\n940#1:1069\n*E\n"})
public final class TwilsockImpl implements Twilsock, TwilsockTransportListener {
    private AccountDescriptor accountDescriptor;
    private final AuthData authData;
    private final ClientMetadata clientMetadata;
    private final ConnectivityMonitor connectivityMonitor;
    private final ContinuationTokenStorage continuationTokenStorage;
    private final CoroutineScope coroutineScope;
    private int failedReconnectionAttempts;
    private final Set<String> initRegistrations;
    private final Set<TwilsockObserver> observers;
    private final Map<String, TwilsockRequest> pendingRequests;
    private final Map<String, TwilsockRequest> sentRequests;
    private final StateMachine<TwilsockState, TwilsockEvent, SideEffect> stateMachine;
    private String token;
    private final Function4<CoroutineScope, Duration, List<String>, TwilsockTransportListener, TwilsockTransport> twilsockTransportFactory;
    private final String url;
    private final boolean useProxy;
    private final Timer watchdogTimer;
    private TwilsockTransport websocket;

    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorReason.values().length];
            try {
                iArr[ErrorReason.SslHandshakeError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorReason.HostnameUnverified.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$sendRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl", f = "Twilsock.kt", i = {0, 0}, l = {500}, m = "sendRequest", n = {"this", "request"}, s = {"L$0", "L$1"})
    static final class C02091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02091(Continuation<? super C02091> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TwilsockImpl.this.sendRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$sendRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl", f = "Twilsock.kt", i = {0, 0}, l = {536}, m = "sendRequest-dWUq8MI", n = {"this", "request"}, s = {"L$0", "L$1"})
    static final class C02102 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02102(Continuation<? super C02102> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TwilsockImpl.this.mo2300sendRequestdWUq8MI(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$updateToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl", f = "Twilsock.kt", i = {0, 0}, l = {569}, m = "updateToken", n = {"this", "request"}, s = {"L$0", "L$1"})
    static final class C02111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02111(Continuation<? super C02111> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TwilsockImpl.this.updateToken(null, this);
        }
    }

    public TwilsockImpl(CoroutineScope coroutineScope, String str, boolean z, AuthData authData, ClientMetadata clientMetadata, ContinuationTokenStorage continuationTokenStorage, ConnectivityMonitor connectivityMonitor, Function4<? super CoroutineScope, ? super Duration, ? super List<String>, ? super TwilsockTransportListener, TwilsockTransport> function4) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(str, EventKeys.URL);
        Intrinsics.checkNotNullParameter(authData, "authData");
        Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
        Intrinsics.checkNotNullParameter(continuationTokenStorage, "continuationTokenStorage");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        Intrinsics.checkNotNullParameter(function4, "twilsockTransportFactory");
        this.coroutineScope = coroutineScope;
        this.url = str;
        this.useProxy = z;
        this.authData = authData;
        this.clientMetadata = clientMetadata;
        this.continuationTokenStorage = continuationTokenStorage;
        this.connectivityMonitor = connectivityMonitor;
        this.twilsockTransportFactory = function4;
        this.token = authData.getToken();
        this.initRegistrations = new LinkedHashSet();
        this.pendingRequests = new LinkedHashMap();
        this.sentRequests = new LinkedHashMap();
        this.observers = new LinkedHashSet();
        this.watchdogTimer = new Timer(coroutineScope);
        this.stateMachine = StateMachine.INSTANCE.create(new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect> graphBuilder) {
                Intrinsics.checkNotNullParameter(graphBuilder, "$this$create");
                graphBuilder.initialState(new TwilsockState.Disconnected(new ErrorInfo((ErrorReason) null, 0, 0, "twilsock created", (String) null, 23, (DefaultConstructorMarker) null)));
                final TwilsockImpl twilsockImpl = this.this$0;
                Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected>, Unit> function1 = new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected> stateDefinitionBuilder) {
                        Intrinsics.checkNotNullParameter(stateDefinitionBuilder, "$this$state");
                        final TwilsockImpl twilsockImpl2 = twilsockImpl;
                        stateDefinitionBuilder.onEnter(new Function2<TwilsockState.Disconnected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.1
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Disconnected) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Disconnected disconnected, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(disconnected, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                twilsockImpl2.setFailedReconnectionAttempts(0);
                                twilsockImpl2.connectivityMonitor.stop();
                                twilsockImpl2.failAllSentRequests(disconnected.getErrorInfo());
                                twilsockImpl2.failAllPendingRequests(disconnected.getErrorInfo());
                                twilsockImpl2.shutdownWebSocket();
                                TwilsockImpl twilsockImpl3 = twilsockImpl2;
                                BuildersKt.launch$default(twilsockImpl3.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$stateMachine$1$1$1$invoke$$inlined$notifyObservers$1(twilsockImpl3, null, disconnected), 3, (Object) null);
                            }
                        });
                        final TwilsockImpl twilsockImpl3 = twilsockImpl;
                        stateDefinitionBuilder.onExit(new Function2<TwilsockState.Disconnected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.2
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Disconnected) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Disconnected disconnected, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(disconnected, "$this$onExit");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                twilsockImpl3.connectivityMonitor.start();
                            }
                        });
                        Function2<TwilsockState.Disconnected, TwilsockEvent.OnConnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Disconnected, TwilsockEvent.OnConnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Disconnected disconnected, TwilsockEvent.OnConnect onConnect) {
                                Intrinsics.checkNotNullParameter(disconnected, "$this$on");
                                Intrinsics.checkNotNullParameter(onConnect, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, disconnected, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion = StateMachine.Matcher.INSTANCE;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnConnect.class)), (Function2) function2);
                        final TwilsockImpl twilsockImpl4 = twilsockImpl;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.Disconnected, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Disconnected disconnected, TwilsockEvent.OnUpdateToken onUpdateToken) {
                                Intrinsics.checkNotNullParameter(disconnected, "$this$on");
                                Intrinsics.checkNotNullParameter(onUpdateToken, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl4.setToken(onUpdateToken.getToken());
                                onUpdateToken.getRequest().cancel(new ErrorInfo(ErrorReason.TokenUpdatedLocally, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, disconnected, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        });
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Disconnected, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Disconnected disconnected, TwilsockEvent.OnSendRequest onSendRequest) {
                                Intrinsics.checkNotNullParameter(disconnected, "$this$on");
                                Intrinsics.checkNotNullParameter(onSendRequest, MMEConstants.CUSTOM_INFO_LOG);
                                onSendRequest.getRequest().cancel(new ErrorInfo(ErrorReason.TransportDisconnected, 0, 0, "Cannot send request in disconnected state", (String) null, 22, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, disconnected, null, 1, null);
                            }
                        });
                    }
                };
                StateMachine.Matcher.Companion companion = StateMachine.Matcher.INSTANCE;
                graphBuilder.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Disconnected.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) function1);
                final TwilsockImpl twilsockImpl2 = this.this$0;
                graphBuilder.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Connecting.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connecting>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.2
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connecting>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connecting> stateDefinitionBuilder) {
                        Intrinsics.checkNotNullParameter(stateDefinitionBuilder, "$this$state");
                        final TwilsockImpl twilsockImpl3 = twilsockImpl2;
                        stateDefinitionBuilder.onEnter(new Function2<TwilsockState.Connecting, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.1
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Connecting) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Connecting connecting, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(connecting, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                twilsockImpl3.connectWebSocket();
                                TwilsockImpl twilsockImpl4 = twilsockImpl3;
                                BuildersKt.launch$default(twilsockImpl4.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$stateMachine$1$2$1$invoke$$inlined$notifyObservers$1(twilsockImpl4, null), 3, (Object) null);
                            }
                        });
                        TwilsockKt.defaultOnDisconnect(stateDefinitionBuilder);
                        final TwilsockImpl twilsockImpl4 = twilsockImpl2;
                        Function2<TwilsockState.Connecting, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Connecting, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connecting connecting, TwilsockEvent.OnUpdateToken onUpdateToken) {
                                Intrinsics.checkNotNullParameter(connecting, "$this$on");
                                Intrinsics.checkNotNullParameter(onUpdateToken, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl4.setToken(onUpdateToken.getToken());
                                onUpdateToken.getRequest().cancel(new ErrorInfo(ErrorReason.TokenUpdatedLocally, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, connecting, null, 1, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) function2);
                        final TwilsockImpl twilsockImpl5 = twilsockImpl2;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Connecting, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connecting connecting, TwilsockEvent.OnSendRequest onSendRequest) {
                                Intrinsics.checkNotNullParameter(connecting, "$this$on");
                                Intrinsics.checkNotNullParameter(onSendRequest, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl5.addPendingRequest(onSendRequest.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, connecting, null, 1, null);
                            }
                        });
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTransportConnected.class)), (Function2) new Function2<TwilsockState.Connecting, TwilsockEvent.OnTransportConnected, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connecting connecting, TwilsockEvent.OnTransportConnected onTransportConnected) {
                                Intrinsics.checkNotNullParameter(connecting, "$this$on");
                                Intrinsics.checkNotNullParameter(onTransportConnected, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, connecting, TwilsockState.Initializing.INSTANCE, null, false, 6, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(stateDefinitionBuilder);
                        TwilsockKt.defaultOnNonFatalError(stateDefinitionBuilder);
                        TwilsockKt.defaultOnFatalError(stateDefinitionBuilder);
                    }
                });
                final TwilsockImpl twilsockImpl3 = this.this$0;
                graphBuilder.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Initializing.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Initializing>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.3
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Initializing>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Initializing> stateDefinitionBuilder) {
                        Intrinsics.checkNotNullParameter(stateDefinitionBuilder, "$this$state");
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final TwilsockImpl twilsockImpl4 = twilsockImpl3;
                        stateDefinitionBuilder.onEnter(new Function2<TwilsockState.Initializing, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Initializing) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Initializing initializing, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(initializing, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                Ref.ObjectRef<TwilsockRequest> objectRef2 = objectRef;
                                TwilsockImpl twilsockImpl5 = twilsockImpl4;
                                Duration.Companion companion2 = Duration.Companion;
                                TwilsockRequest twilsockRequestM2309createInitRequestLRDsOJo = twilsockImpl5.m2309createInitRequestLRDsOJo(DurationKt.toDuration(2, DurationUnit.SECONDS));
                                final TwilsockImpl twilsockImpl6 = twilsockImpl4;
                                twilsockImpl6.send(twilsockRequestM2309createInitRequestLRDsOJo);
                                twilsockRequestM2309createInitRequestLRDsOJo.deferredResponse.invokeOnCompletion(new Function1<Throwable, Unit>(twilsockImpl6) { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1$3$1$invoke$lambda$2$$inlined$onReply$default$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Throwable) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Throwable th) {
                                        if (th != null) {
                                            if ((th instanceof TwilioException) && ((TwilioException) th).getErrorInfo().getReason() == ErrorReason.Timeout) {
                                                this.this$0.onTimeout();
                                                return;
                                            }
                                            return;
                                        }
                                        this.this$0.onInitMessageReceived();
                                    }
                                });
                                objectRef2.element = twilsockRequestM2309createInitRequestLRDsOJo;
                            }
                        });
                        stateDefinitionBuilder.onExit(new Function2<TwilsockState.Initializing, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Initializing) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Initializing initializing, TwilsockEvent twilsockEvent) {
                                TwilsockRequest twilsockRequest;
                                Intrinsics.checkNotNullParameter(initializing, "$this$onExit");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                Object obj = objectRef.element;
                                if (obj == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("request");
                                    twilsockRequest = null;
                                } else {
                                    twilsockRequest = (TwilsockRequest) obj;
                                }
                                TwilsockRequest.cancel$default(twilsockRequest, null, 1, null);
                            }
                        });
                        Function2<TwilsockState.Initializing, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Initializing, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing initializing, TwilsockEvent.OnTimeout onTimeout) {
                                Intrinsics.checkNotNullParameter(initializing, "$this$on");
                                Intrinsics.checkNotNullParameter(onTimeout, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, initializing, new TwilsockState.WaitAndReconnect(null, 1, null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.3.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TwilsockObserver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TwilsockObserver twilsockObserver) {
                                        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$$receiver");
                                        twilsockObserver.getOnNonFatalError().invoke(new ErrorInfo(ErrorReason.Timeout, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                    }
                                }), false, 4, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTimeout.class)), (Function2) function2);
                        TwilsockKt.defaultOnMessageReceived(stateDefinitionBuilder);
                        TwilsockKt.defaultOnDisconnect(stateDefinitionBuilder);
                        final TwilsockImpl twilsockImpl5 = twilsockImpl3;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing initializing, TwilsockEvent.OnUpdateToken onUpdateToken) {
                                Intrinsics.checkNotNullParameter(initializing, "$this$on");
                                Intrinsics.checkNotNullParameter(onUpdateToken, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl5.setToken(onUpdateToken.getToken());
                                twilsockImpl5.addPendingRequest(onUpdateToken.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, initializing, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl6 = twilsockImpl3;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing initializing, TwilsockEvent.OnSendRequest onSendRequest) {
                                Intrinsics.checkNotNullParameter(initializing, "$this$on");
                                Intrinsics.checkNotNullParameter(onSendRequest, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl6.addPendingRequest(onSendRequest.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, initializing, null, 1, null);
                            }
                        });
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnInitMessageReceived.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnInitMessageReceived, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing initializing, TwilsockEvent.OnInitMessageReceived onInitMessageReceived) {
                                Intrinsics.checkNotNullParameter(initializing, "$this$on");
                                Intrinsics.checkNotNullParameter(onInitMessageReceived, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, initializing, TwilsockState.Connected.INSTANCE, null, false, 6, null);
                            }
                        });
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTooManyRequests.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnTooManyRequests, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing initializing, TwilsockEvent.OnTooManyRequests onTooManyRequests) {
                                Intrinsics.checkNotNullParameter(initializing, "$this$on");
                                Intrinsics.checkNotNullParameter(onTooManyRequests, MMEConstants.CUSTOM_INFO_LOG);
                                final ErrorInfo errorInfo = new ErrorInfo(ErrorReason.TooManyRequests, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, initializing, new TwilsockState.WaitAndReconnect(Duration.box-impl(onTooManyRequests.m2304getWaitTimeUwyO8pc()), null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.7.1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TwilsockObserver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TwilsockObserver twilsockObserver) {
                                        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$$receiver");
                                        twilsockObserver.getOnNonFatalError().invoke(errorInfo);
                                    }
                                }), false, 4, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(stateDefinitionBuilder);
                        TwilsockKt.defaultOnNonFatalError(stateDefinitionBuilder);
                        TwilsockKt.defaultOnFatalError(stateDefinitionBuilder);
                    }
                });
                final TwilsockImpl twilsockImpl4 = this.this$0;
                graphBuilder.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Connected.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connected>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.4
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connected>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connected> stateDefinitionBuilder) {
                        Intrinsics.checkNotNullParameter(stateDefinitionBuilder, "$this$state");
                        final TwilsockImpl twilsockImpl5 = twilsockImpl4;
                        stateDefinitionBuilder.onEnter(new Function2<TwilsockState.Connected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.1
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Connected) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Connected connected, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(connected, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                twilsockImpl5.setFailedReconnectionAttempts(0);
                                twilsockImpl5.startWatchdogTimer();
                                twilsockImpl5.sendAllPendingRequests();
                                TwilsockImpl twilsockImpl6 = twilsockImpl5;
                                BuildersKt.launch$default(twilsockImpl6.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$stateMachine$1$4$1$invoke$$inlined$notifyObservers$1(twilsockImpl6, null), 3, (Object) null);
                            }
                        });
                        final TwilsockImpl twilsockImpl6 = twilsockImpl4;
                        stateDefinitionBuilder.onExit(new Function2<TwilsockState.Connected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.2
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Connected) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Connected connected, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(connected, "$this$onExit");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                twilsockImpl6.cancelWatchdogTimer();
                            }
                        });
                        TwilsockKt.defaultOnMessageReceived(stateDefinitionBuilder);
                        TwilsockKt.defaultOnDisconnect(stateDefinitionBuilder);
                        final TwilsockImpl twilsockImpl7 = twilsockImpl4;
                        Function2<TwilsockState.Connected, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Connected, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connected connected, TwilsockEvent.OnUpdateToken onUpdateToken) {
                                Intrinsics.checkNotNullParameter(connected, "$this$on");
                                Intrinsics.checkNotNullParameter(onUpdateToken, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl7.setToken(onUpdateToken.getToken());
                                twilsockImpl7.send(onUpdateToken.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, connected, null, 1, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) function2);
                        final TwilsockImpl twilsockImpl8 = twilsockImpl4;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Connected, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connected connected, TwilsockEvent.OnSendRequest onSendRequest) {
                                Intrinsics.checkNotNullParameter(connected, "$this$on");
                                Intrinsics.checkNotNullParameter(onSendRequest, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl8.send(onSendRequest.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, connected, null, 1, null);
                            }
                        });
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTooManyRequests.class)), (Function2) new Function2<TwilsockState.Connected, TwilsockEvent.OnTooManyRequests, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connected connected, TwilsockEvent.OnTooManyRequests onTooManyRequests) {
                                Intrinsics.checkNotNullParameter(connected, "$this$on");
                                Intrinsics.checkNotNullParameter(onTooManyRequests, MMEConstants.CUSTOM_INFO_LOG);
                                final ErrorInfo errorInfo = new ErrorInfo(ErrorReason.TooManyRequests, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, connected, new TwilsockState.Throttling(onTooManyRequests.m2304getWaitTimeUwyO8pc(), null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.5.1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TwilsockObserver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TwilsockObserver twilsockObserver) {
                                        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$$receiver");
                                        twilsockObserver.getOnNonFatalError().invoke(errorInfo);
                                    }
                                }), false, 4, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(stateDefinitionBuilder);
                        TwilsockKt.defaultOnNonFatalError(stateDefinitionBuilder);
                        TwilsockKt.defaultOnFatalError(stateDefinitionBuilder);
                    }
                });
                final TwilsockImpl twilsockImpl5 = this.this$0;
                graphBuilder.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.WaitAndReconnect.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.WaitAndReconnect>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.5
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.WaitAndReconnect>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.WaitAndReconnect> stateDefinitionBuilder) {
                        Intrinsics.checkNotNullParameter(stateDefinitionBuilder, "$this$state");
                        final Timer timer = new Timer(twilsockImpl5.coroutineScope);
                        final TwilsockImpl twilsockImpl6 = twilsockImpl5;
                        stateDefinitionBuilder.onEnter(new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.WaitAndReconnect) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                Duration durationM2331getWaitTimeFghU774 = waitAndReconnect.m2331getWaitTimeFghU774();
                                long j = durationM2331getWaitTimeFghU774 != null ? durationM2331getWaitTimeFghU774.unbox-impl() : twilsockImpl6.m2308calcDefaultWaitTimeUwyO8pc();
                                TwilioLogger logger = TwilioLoggerKt.getLogger(waitAndReconnect);
                                TwilsockImpl twilsockImpl7 = twilsockImpl6;
                                if (logger.isDebugEnabled()) {
                                    logger.d("failedReconnectionAttempts: " + twilsockImpl7.getFailedReconnectionAttempts() + "; finalWaitTime: " + ((Object) Duration.toString-impl(j)), (Throwable) null);
                                }
                                twilsockImpl6.failAllSentRequests(new ErrorInfo(ErrorReason.TransportDisconnected, 0, 0, "Transport disconnected, will try to reconnect after " + ((Object) Duration.toString-impl(j)), (String) null, 22, (DefaultConstructorMarker) null));
                                twilsockImpl6.shutdownWebSocket();
                                if (twilsockImpl6.isNetworkAvailable()) {
                                    Timer timer2 = timer;
                                    TwilsockImpl twilsockImpl8 = twilsockImpl6;
                                    timer2.cancel();
                                    timer2.setJob(BuildersKt.launch$default(timer2.getScope(), (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$scheduleVtjQ1oo$1(j, timer2, null, twilsockImpl8), 3, (Object) null));
                                }
                                TwilsockImpl twilsockImpl9 = twilsockImpl6;
                                twilsockImpl9.setFailedReconnectionAttempts(twilsockImpl9.getFailedReconnectionAttempts() + 1);
                                TwilsockImpl twilsockImpl10 = twilsockImpl6;
                                BuildersKt.launch$default(twilsockImpl10.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1(twilsockImpl10, null), 3, (Object) null);
                            }
                        });
                        stateDefinitionBuilder.onExit(new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.2
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.WaitAndReconnect) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$onExit");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                timer.cancel();
                            }
                        });
                        Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent.OnTimeout onTimeout) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$on");
                                Intrinsics.checkNotNullParameter(onTimeout, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, waitAndReconnect, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTimeout.class)), (Function2) function2);
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnConnect.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnConnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent.OnConnect onConnect) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$on");
                                Intrinsics.checkNotNullParameter(onConnect, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, waitAndReconnect, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        });
                        TwilsockKt.defaultOnDisconnect(stateDefinitionBuilder);
                        final TwilsockImpl twilsockImpl7 = twilsockImpl5;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent.OnUpdateToken onUpdateToken) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$on");
                                Intrinsics.checkNotNullParameter(onUpdateToken, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl7.setToken(onUpdateToken.getToken());
                                onUpdateToken.getRequest().cancel(new ErrorInfo(ErrorReason.TokenUpdatedLocally, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, waitAndReconnect, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl8 = twilsockImpl5;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent.OnSendRequest onSendRequest) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$on");
                                Intrinsics.checkNotNullParameter(onSendRequest, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl8.addPendingRequest(onSendRequest.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, waitAndReconnect, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl9 = twilsockImpl5;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnNetworkBecameReachable.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnNetworkBecameReachable, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent.OnNetworkBecameReachable onNetworkBecameReachable) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$on");
                                Intrinsics.checkNotNullParameter(onNetworkBecameReachable, "it");
                                twilsockImpl9.setFailedReconnectionAttempts(0);
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, waitAndReconnect, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        });
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnNetworkBecameUnreachable.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnNetworkBecameUnreachable, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent.OnNetworkBecameUnreachable onNetworkBecameUnreachable) {
                                Intrinsics.checkNotNullParameter(waitAndReconnect, "$this$on");
                                Intrinsics.checkNotNullParameter(onNetworkBecameUnreachable, "it");
                                timer.cancel();
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, waitAndReconnect, null, 1, null);
                            }
                        });
                    }
                });
                final TwilsockImpl twilsockImpl6 = this.this$0;
                graphBuilder.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Throttling.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Throttling>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.6
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Throttling>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Throttling> stateDefinitionBuilder) {
                        Intrinsics.checkNotNullParameter(stateDefinitionBuilder, "$this$state");
                        final Timer timer = new Timer(twilsockImpl6.coroutineScope);
                        final TwilsockImpl twilsockImpl7 = twilsockImpl6;
                        stateDefinitionBuilder.onEnter(new Function2<TwilsockState.Throttling, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Throttling) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Throttling throttling, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(throttling, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                Timer timer2 = timer;
                                long jM2327getWaitTimeUwyO8pc = throttling.m2327getWaitTimeUwyO8pc();
                                TwilsockImpl twilsockImpl8 = twilsockImpl7;
                                timer2.cancel();
                                timer2.setJob(BuildersKt.launch$default(timer2.getScope(), (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$stateMachine$1$6$1$invoke$$inlined$scheduleVtjQ1oo$1(jM2327getWaitTimeUwyO8pc, timer2, null, twilsockImpl8), 3, (Object) null));
                            }
                        });
                        stateDefinitionBuilder.onExit(new Function2<TwilsockState.Throttling, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.2
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((TwilsockState.Throttling) obj, (TwilsockEvent) obj2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TwilsockState.Throttling throttling, TwilsockEvent twilsockEvent) {
                                Intrinsics.checkNotNullParameter(throttling, "$this$onExit");
                                Intrinsics.checkNotNullParameter(twilsockEvent, "it");
                                timer.cancel();
                            }
                        });
                        Function2<TwilsockState.Throttling, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Throttling, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Throttling throttling, TwilsockEvent.OnTimeout onTimeout) {
                                Intrinsics.checkNotNullParameter(throttling, "$this$on");
                                Intrinsics.checkNotNullParameter(onTimeout, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, throttling, TwilsockState.Connected.INSTANCE, null, false, 6, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTimeout.class)), (Function2) function2);
                        TwilsockKt.defaultOnMessageReceived(stateDefinitionBuilder);
                        TwilsockKt.defaultOnDisconnect(stateDefinitionBuilder);
                        final TwilsockImpl twilsockImpl8 = twilsockImpl6;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.Throttling, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Throttling throttling, TwilsockEvent.OnUpdateToken onUpdateToken) {
                                Intrinsics.checkNotNullParameter(throttling, "$this$on");
                                Intrinsics.checkNotNullParameter(onUpdateToken, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl8.setToken(onUpdateToken.getToken());
                                twilsockImpl8.addPendingRequest(onUpdateToken.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, throttling, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl9 = twilsockImpl6;
                        stateDefinitionBuilder.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Throttling, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Throttling throttling, TwilsockEvent.OnSendRequest onSendRequest) {
                                Intrinsics.checkNotNullParameter(throttling, "$this$on");
                                Intrinsics.checkNotNullParameter(onSendRequest, MMEConstants.CUSTOM_INFO_LOG);
                                twilsockImpl9.addPendingRequest(onSendRequest.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(stateDefinitionBuilder, throttling, null, 1, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(stateDefinitionBuilder);
                        TwilsockKt.defaultOnNonFatalError(stateDefinitionBuilder);
                        TwilsockKt.defaultOnFatalError(stateDefinitionBuilder);
                    }
                });
                final TwilsockImpl twilsockImpl7 = this.this$0;
                graphBuilder.onTransition(new Function1<StateMachine.Transition<? extends TwilsockState, ? extends TwilsockEvent, ? extends SideEffect>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((StateMachine.Transition<? extends TwilsockState, ? extends TwilsockEvent, ? extends SideEffect>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(StateMachine.Transition<? extends TwilsockState, ? extends TwilsockEvent, ? extends SideEffect> transition) {
                        SideEffect sideEffect;
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        if (transition instanceof StateMachine.Transition.Valid) {
                            TwilioLogger logger = TwilioLoggerKt.getLogger(graphBuilder);
                            if (logger.isDebugEnabled()) {
                                logger.d("onTransition: " + Reflection.getOrCreateKotlinClass(transition.getFromState().getClass()).getSimpleName() + " -> " + Reflection.getOrCreateKotlinClass(((StateMachine.Transition.Valid) transition).getToState().getClass()).getSimpleName() + " [" + transition.getEvent() + ']', (Throwable) null);
                            }
                            sideEffect = (SideEffect) ((StateMachine.Transition.Valid) transition).getSideEffect();
                        } else {
                            if (!(transition instanceof StateMachine.Transition.DontTransition)) {
                                return;
                            }
                            TwilioLogger logger2 = TwilioLoggerKt.getLogger(graphBuilder);
                            if (logger2.isDebugEnabled()) {
                                logger2.d("dontTransition: " + Reflection.getOrCreateKotlinClass(transition.getFromState().getClass()).getSimpleName() + " [" + transition.getEvent() + ']', (Throwable) null);
                            }
                            sideEffect = (SideEffect) ((StateMachine.Transition.DontTransition) transition).getSideEffect();
                        }
                        if (sideEffect instanceof SideEffect.NotifyObservers) {
                            TwilsockImpl twilsockImpl8 = twilsockImpl7;
                            BuildersKt.launch$default(twilsockImpl8.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, twilsockImpl8.new C02071(((SideEffect.NotifyObservers) sideEffect).getBlock(), null), 3, (Object) null);
                        } else if (sideEffect instanceof SideEffect.HandleMessageReceived) {
                            twilsockImpl7.handleMessageReceived(((SideEffect.HandleMessageReceived) sideEffect).getMessage());
                        }
                    }
                });
            }
        });
        connectivityMonitor.setOnChanged(new AnonymousClass2(this));
    }

    public /* synthetic */ TwilsockImpl(CoroutineScope coroutineScope, String str, boolean z, AuthData authData, ClientMetadata clientMetadata, ContinuationTokenStorage continuationTokenStorage, ConnectivityMonitor connectivityMonitor, Function4 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, str, z, authData, clientMetadata, (i & 32) != 0 ? new ContinuationTokenStorageImpl() : continuationTokenStorage, (i & 64) != 0 ? new ConnectivityMonitorImpl(coroutineScope) : connectivityMonitor, (i & 128) != 0 ? AnonymousClass1.INSTANCE : function4);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function4<CoroutineScope, Duration, List<? extends String>, TwilsockTransportListener, TwilsockTransport> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(4, TwilsockTransportKt.class, "TwilsockTransportFactory", "TwilsockTransportFactory-dWUq8MI(Lkotlinx/coroutines/CoroutineScope;JLjava/util/List;Lcom/twilio/twilsock/client/TwilsockTransportListener;)Lcom/twilio/twilsock/client/TwilsockTransport;", 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return m2311invokedWUq8MI((CoroutineScope) obj, ((Duration) obj2).unbox-impl(), (List) obj3, (TwilsockTransportListener) obj4);
        }

        /* JADX INFO: renamed from: invoke-dWUq8MI, reason: not valid java name */
        public final TwilsockTransport m2311invokedWUq8MI(CoroutineScope coroutineScope, long j, List<String> list, TwilsockTransportListener twilsockTransportListener) {
            Intrinsics.checkNotNullParameter(coroutineScope, "p0");
            Intrinsics.checkNotNullParameter(list, "p2");
            Intrinsics.checkNotNullParameter(twilsockTransportListener, "p3");
            return TwilsockTransportKt.m2332TwilsockTransportFactorydWUq8MI(coroutineScope, j, list, twilsockTransportListener);
        }
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public boolean isConnected() {
        return getState() instanceof TwilsockState.Connected;
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public AccountDescriptor getAccountDescriptor() {
        return this.accountDescriptor;
    }

    public void setAccountDescriptor(AccountDescriptor accountDescriptor) {
        this.accountDescriptor = accountDescriptor;
    }

    public final TwilsockState getState() {
        return this.stateMachine.getState();
    }

    public final String getToken() {
        return this.token;
    }

    public final void setToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    public final Set<String> getInitRegistrations() {
        return this.initRegistrations;
    }

    public final Map<String, TwilsockRequest> getPendingRequests() {
        return this.pendingRequests;
    }

    public final Map<String, TwilsockRequest> getSentRequests() {
        return this.sentRequests;
    }

    public final int getFailedReconnectionAttempts() {
        return this.failedReconnectionAttempts;
    }

    public final void setFailedReconnectionAttempts(int i) {
        this.failedReconnectionAttempts = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNetworkAvailable() {
        return this.connectivityMonitor.isNetworkAvailable();
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, TwilsockImpl.class, "onConnectivityChanged", "onConnectivityChanged()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m2312invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2312invoke() {
            ((TwilsockImpl) ((CallableReference) this).receiver).onConnectivityChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failAllPendingRequests(ErrorInfo errorInfo) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.addAll(this.pendingRequests.values());
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        this.pendingRequests.clear();
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            ((TwilsockRequest) it.next()).cancel(errorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failAllSentRequests(ErrorInfo errorInfo) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.addAll(this.sentRequests.values());
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        this.sentRequests.clear();
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            ((TwilsockRequest) it.next()).cancel(errorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAllPendingRequests() {
        Iterator<T> it = this.pendingRequests.values().iterator();
        while (it.hasNext()) {
            send((TwilsockRequest) it.next());
        }
        this.pendingRequests.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TwilsockRequest addPendingRequest(TwilsockRequest request) {
        return this.pendingRequests.put(request.getMessage().getRequestId(), request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: calcDefaultWaitTime-UwyO8pc, reason: not valid java name */
    public final long m2308calcDefaultWaitTimeUwyO8pc() {
        double dMin = Math.min(FibonacciKt.fibonacci(this.failedReconnectionAttempts), 45.0d);
        double dNextDouble = 0.2d * dMin * Random.Default.nextDouble(0.0d, 1.0d);
        Duration.Companion companion = Duration.Companion;
        return DurationKt.toDuration(dMin + dNextDouble, DurationUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startWatchdogTimer() {
        Timer timer = this.watchdogTimer;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(45, DurationUnit.SECONDS);
        timer.cancel();
        timer.setJob(BuildersKt.launch$default(timer.getScope(), (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$startWatchdogTimer$$inlined$scheduleVtjQ1oo$1(duration, timer, null, this), 3, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelWatchdogTimer() {
        this.watchdogTimer.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartWatchdogTimer() {
        if (this.watchdogTimer.isScheduled()) {
            cancelWatchdogTimer();
            startWatchdogTimer();
        }
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public void connect() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "connect", (Throwable) null, 2, (Object) null);
        this.stateMachine.transition(TwilsockEvent.OnConnect.INSTANCE);
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public void disconnect() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "disconnect", (Throwable) null, 2, (Object) null);
        this.stateMachine.transition(TwilsockEvent.OnDisconnect.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.twilio.twilsock.client.Twilsock
    public Object sendRequest(HttpRequest httpRequest, Continuation<? super HttpResponse> continuation) {
        C02091 c02091;
        TwilsockRequest twilsockRequestCreateUpstreamRequest;
        Throwable th;
        Object obj;
        if (continuation instanceof C02091) {
            c02091 = (C02091) continuation;
            int i = c02091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02091.label = i - Integer.MIN_VALUE;
            } else {
                c02091 = new C02091(continuation);
            }
        } else {
            c02091 = new C02091(continuation);
        }
        Object objAwaitResponse = c02091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02091.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitResponse);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "sendRequest", (Throwable) null, 2, (Object) null);
            twilsockRequestCreateUpstreamRequest = createUpstreamRequest(httpRequest);
            this.stateMachine.transition(new TwilsockEvent.OnSendRequest(twilsockRequestCreateUpstreamRequest));
            try {
                Result.Companion companion = Result.Companion;
                c02091.L$0 = this;
                c02091.L$1 = twilsockRequestCreateUpstreamRequest;
                c02091.label = 1;
                objAwaitResponse = twilsockRequestCreateUpstreamRequest.awaitResponse(c02091);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TwilsockRequest twilsockRequest = (TwilsockRequest) c02091.L$1;
            TwilsockImpl twilsockImpl = (TwilsockImpl) c02091.L$0;
            try {
                ResultKt.throwOnFailure(objAwaitResponse);
                twilsockRequestCreateUpstreamRequest = twilsockRequest;
                this = twilsockImpl;
            } catch (Throwable th3) {
                th = th3;
                twilsockRequestCreateUpstreamRequest = twilsockRequest;
                this = twilsockImpl;
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        obj = Result.constructor-impl((TwilsockReplyMessage) objAwaitResponse);
        if (Result.exceptionOrNull-impl(obj) instanceof CancellationException) {
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "the request " + twilsockRequestCreateUpstreamRequest.getMessage().getRequestId() + " has been cancelled by the user", (Throwable) null, 2, (Object) null);
            TwilsockRequest.cancel$default(twilsockRequestCreateUpstreamRequest, null, 1, null);
        }
        ResultKt.throwOnFailure(obj);
        TwilsockReplyMessage twilsockReplyMessage = (TwilsockReplyMessage) obj;
        return new HttpResponse(twilsockReplyMessage.getReplyHeaders().getHttpStatus().getCode(), twilsockReplyMessage.getReplyHeaders().getHttpStatus().getStatus(), twilsockReplyMessage.getRawHeaders(), MultiMapKt.toMultiMap(twilsockReplyMessage.getReplyHeaders().getHttpHeaders()), twilsockReplyMessage.getPayload());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.twilio.twilsock.client.Twilsock
    /* JADX INFO: renamed from: sendRequest-dWUq8MI */
    public Object mo2300sendRequestdWUq8MI(String str, long j, byte[] bArr, Continuation<? super HttpResponse> continuation) {
        C02102 c02102;
        TwilsockRequest twilsockRequestM2310createUpstreamRequest8Mi8wO0;
        Throwable th;
        Object obj;
        TwilsockImpl twilsockImpl = this;
        if (continuation instanceof C02102) {
            c02102 = (C02102) continuation;
            int i = c02102.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02102.label = i - Integer.MIN_VALUE;
            } else {
                c02102 = twilsockImpl.new C02102(continuation);
            }
        } else {
            c02102 = twilsockImpl.new C02102(continuation);
        }
        Object objAwaitResponse = c02102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02102.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitResponse);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(twilsockImpl), "sendRequest(raw)", (Throwable) null, 2, (Object) null);
            twilsockRequestM2310createUpstreamRequest8Mi8wO0 = m2310createUpstreamRequest8Mi8wO0(str, j, bArr);
            if (twilsockImpl.stateMachine.getState() == TwilsockState.Connected.INSTANCE) {
                twilsockImpl.send(twilsockRequestM2310createUpstreamRequest8Mi8wO0);
            } else {
                twilsockImpl.stateMachine.transition(new TwilsockEvent.OnSendRequest(twilsockRequestM2310createUpstreamRequest8Mi8wO0));
            }
            try {
                Result.Companion companion = Result.Companion;
                c02102.L$0 = twilsockImpl;
                c02102.L$1 = twilsockRequestM2310createUpstreamRequest8Mi8wO0;
                c02102.label = 1;
                objAwaitResponse = twilsockRequestM2310createUpstreamRequest8Mi8wO0.awaitResponse(c02102);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TwilsockRequest twilsockRequest = (TwilsockRequest) c02102.L$1;
            TwilsockImpl twilsockImpl2 = (TwilsockImpl) c02102.L$0;
            try {
                ResultKt.throwOnFailure(objAwaitResponse);
                twilsockRequestM2310createUpstreamRequest8Mi8wO0 = twilsockRequest;
                twilsockImpl = twilsockImpl2;
            } catch (Throwable th3) {
                th = th3;
                twilsockRequestM2310createUpstreamRequest8Mi8wO0 = twilsockRequest;
                twilsockImpl = twilsockImpl2;
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        obj = Result.constructor-impl((TwilsockReplyMessage) objAwaitResponse);
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 instanceof HandledInCppException) {
            twilsockRequestM2310createUpstreamRequest8Mi8wO0.cancel(new ErrorInfo((ErrorReason) null, 0, 0, "Reply has been handled on CPP level", (String) null, 23, (DefaultConstructorMarker) null));
        } else if (th4 instanceof CancellationException) {
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(twilsockImpl), "the request " + twilsockRequestM2310createUpstreamRequest8Mi8wO0.getMessage().getRequestId() + " has been cancelled by the user", (Throwable) null, 2, (Object) null);
            TwilsockRequest.cancel$default(twilsockRequestM2310createUpstreamRequest8Mi8wO0, null, 1, null);
        }
        ResultKt.throwOnFailure(obj);
        TwilsockReplyMessage twilsockReplyMessage = (TwilsockReplyMessage) obj;
        return new HttpResponse(twilsockReplyMessage.getReplyHeaders().getHttpStatus().getCode(), twilsockReplyMessage.getReplyHeaders().getHttpStatus().getStatus(), twilsockReplyMessage.getRawHeaders(), MultiMapKt.toMultiMap(twilsockReplyMessage.getReplyHeaders().getHttpHeaders()), twilsockReplyMessage.getPayload());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.twilio.twilsock.client.Twilsock
    public Object updateToken(String str, Continuation<? super Unit> continuation) {
        C02111 c02111;
        TwilsockRequest twilsockRequestCreateUpdateTokenRequest;
        Object objAwaitResponse;
        Throwable th;
        Object obj;
        if (continuation instanceof C02111) {
            c02111 = (C02111) continuation;
            int i = c02111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02111.label = i - Integer.MIN_VALUE;
            } else {
                c02111 = new C02111(continuation);
            }
        } else {
            c02111 = new C02111(continuation);
        }
        Object obj2 = c02111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "updateToken", (Throwable) null, 2, (Object) null);
            if (Intrinsics.areEqual(str, this.token)) {
                TwilioLogger logger = TwilioLoggerKt.getLogger(this);
                if (logger.isInfoEnabled()) {
                    logger.i("token is the same, skipping update", (Throwable) null);
                }
                return Unit.INSTANCE;
            }
            twilsockRequestCreateUpdateTokenRequest = createUpdateTokenRequest(str);
            this.stateMachine.transition(new TwilsockEvent.OnUpdateToken(str, twilsockRequestCreateUpdateTokenRequest));
            try {
                Result.Companion companion = Result.Companion;
                c02111.L$0 = this;
                c02111.L$1 = twilsockRequestCreateUpdateTokenRequest;
                c02111.label = 1;
                objAwaitResponse = twilsockRequestCreateUpdateTokenRequest.awaitResponse(c02111);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TwilsockRequest twilsockRequest = (TwilsockRequest) c02111.L$1;
            TwilsockImpl twilsockImpl = (TwilsockImpl) c02111.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                twilsockRequestCreateUpdateTokenRequest = twilsockRequest;
                this = twilsockImpl;
                objAwaitResponse = obj2;
            } catch (Throwable th3) {
                twilsockRequestCreateUpdateTokenRequest = twilsockRequest;
                this = twilsockImpl;
                th = th3;
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        obj = Result.constructor-impl((TwilsockMessage) objAwaitResponse);
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 instanceof TwilioException) {
            if (((TwilioException) th4).getErrorInfo().getReason() == ErrorReason.TokenUpdatedLocally) {
                TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "token updated locally", (Throwable) null, 2, (Object) null);
                return Unit.INSTANCE;
            }
        } else if (th4 instanceof CancellationException) {
            TwilioLoggerKt.getLogger(this).w("updateToken cancelled", th4);
            TwilsockRequest.cancel$default(twilsockRequestCreateUpdateTokenRequest, null, 1, null);
        } else if (th4 == null) {
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "token updated remotely", (Throwable) null, 2, (Object) null);
        }
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public void populateInitRegistrations(Set<String> messageTypes) {
        Intrinsics.checkNotNullParameter(messageTypes, "messageTypes");
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "populateInitRegistrations: " + messageTypes, (Throwable) null, 2, (Object) null);
        this.initRegistrations.addAll(messageTypes);
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public Unsubscriber addObserver(Function1<? super TwilsockObserver, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TwilsockObserver twilsockObserver = new TwilsockObserver(null, null, null, null, null, null, null, null, null, 511, null);
        block.invoke(twilsockObserver);
        return addObserver(twilsockObserver);
    }

    public final Unsubscriber addObserver(final TwilsockObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(observer);
        return new Unsubscriber(new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.addObserver.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m2313invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2313invoke() {
                TwilsockImpl.this.observers.remove(observer);
            }
        });
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$notifyObservers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl$notifyObservers$1", f = "Twilsock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTwilsock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$notifyObservers$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,983:1\n1855#2,2:984\n*S KotlinDebug\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$notifyObservers$1\n*L\n602#1:984,2\n*E\n"})
    public static final class C02071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<TwilsockObserver, Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02071(Function1<? super TwilsockObserver, Unit> function1, Continuation<? super C02071> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockImpl.this.new C02071(this.$block, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Set set = TwilsockImpl.this.observers;
                Function1<TwilsockObserver, Unit> function1 = this.$block;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    function1.invoke((TwilsockObserver) it.next());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            Set set = TwilsockImpl.this.observers;
            Function1<TwilsockObserver, Unit> function1 = this.$block;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                function1.invoke((TwilsockObserver) it.next());
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    private final Job notifyObservers(Function1<? super TwilsockObserver, Unit> block) {
        return BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C02071(block, null), 3, (Object) null);
    }

    private final void notifyObserversSync(Function1<? super TwilsockObserver, Unit> block) {
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            block.invoke((TwilsockObserver) it.next());
        }
    }

    @Override // com.twilio.twilsock.client.TwilsockTransportListener
    public void onMessageReceived(byte[] data) {
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        Iterator<T> it = this.observers.iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((Boolean) ((TwilsockObserver) it.next()).getOnRawDataReceived().invoke(data)).booleanValue();
        }
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C02082(null), 3, (Object) null);
        if (zBooleanValue) {
            return;
        }
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(data, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectWebSocket() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "connectWebSocket", (Throwable) null, 2, (Object) null);
        if (this.websocket != null) {
            throw new IllegalStateException("Check failed.");
        }
        Duration.Companion companion = Duration.Companion;
        TwilsockTransport twilsockTransport = (TwilsockTransport) this.twilsockTransportFactory.invoke(this.coroutineScope, Duration.box-impl(DurationKt.toDuration(60, DurationUnit.SECONDS)), this.authData.getCertificates(), this);
        twilsockTransport.connect(this.url, this.useProxy);
        this.websocket = twilsockTransport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shutdownWebSocket() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "shutdownWebSocket", (Throwable) null, 2, (Object) null);
        TwilsockTransport twilsockTransport = this.websocket;
        if (twilsockTransport != null) {
            twilsockTransport.disconnect("shutdownWebSocket");
        }
        this.websocket = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createInitRequest-LRDsOJo, reason: not valid java name */
    public final TwilsockRequest m2309createInitRequestLRDsOJo(long timeout) {
        InitRegistration initRegistration = new InitRegistration(this.authData.getNotificationProductId(), (String) null, 0, this.initRegistrations, 6, (DefaultConstructorMarker) null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "tweak_key", "TweakKey-2019");
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        List listListOf = CollectionsKt.listOf(new String[]{"client_update", "account_descriptor"});
        String str = this.token;
        String continuationToken = this.continuationTokenStorage.getContinuationToken();
        if (continuationToken.length() <= 0) {
            continuationToken = null;
        }
        InitMessageHeaders initMessageHeaders = new InitMessageHeaders(listListOf, str, continuationToken, !initRegistration.getMessageTypes().isEmpty() ? CollectionsKt.listOf(initRegistration) : null, !this.authData.getTweaks().isEmpty() ? new JsonObject(MapsKt.plus(jsonObjectBuild, this.authData.getTweaks())) : null, this.clientMetadata);
        TwilsockMessage.Method method = TwilsockMessage.Method.INIT;
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        return new TwilsockRequest(this.coroutineScope, new TwilsockMessage(null, method, null, JsonElementKt.getJsonObject(json.encodeToJsonElement(InitMessageHeaders.INSTANCE.serializer(), initMessageHeaders)), null, null, null, 117, null), timeout, new TwilsockImpl$createInitRequest$1(this), null);
    }

    private final TwilsockRequest createUpdateTokenRequest(String newToken) {
        TwilsockMessage.Method method = TwilsockMessage.Method.UPDATE;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "token", newToken);
        Unit unit = Unit.INSTANCE;
        TwilsockMessage twilsockMessage = new TwilsockMessage(null, method, null, jsonObjectBuilder.build(), null, null, null, 117, null);
        CoroutineScope coroutineScope = this.coroutineScope;
        Duration.Companion companion = Duration.Companion;
        return new TwilsockRequest(coroutineScope, twilsockMessage, DurationKt.toDuration(60, DurationUnit.SECONDS), new C02041(this), null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$createUpdateTokenRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class C02041 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
        C02041(Object obj) {
            super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((TwilsockRequest) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(TwilsockRequest twilsockRequest) {
            Intrinsics.checkNotNullParameter(twilsockRequest, "p0");
            ((TwilsockImpl) ((CallableReference) this).receiver).onRequestFinished(twilsockRequest);
        }
    }

    private final TwilsockRequest createUpstreamRequest(HttpRequest httpRequest) {
        String str;
        UpstreamRequestMessageHeaders upstreamRequestMessageHeaders = new UpstreamRequestMessageHeaders(this.authData.getActiveGrant(), httpRequest);
        TwilsockMessage.Method method = TwilsockMessage.Method.UPSTREAM_REQUEST;
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        JsonObject jsonObject = JsonElementKt.getJsonObject(json.encodeToJsonElement(UpstreamRequestMessageHeaders.INSTANCE.serializer(), upstreamRequestMessageHeaders));
        Set<String> set = httpRequest.getHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
        if (set == null || (str = (String) CollectionsKt.first(set)) == null) {
            str = "application/json";
        }
        return new TwilsockRequest(this.coroutineScope, new TwilsockMessage(null, method, null, jsonObject, str, httpRequest.getPayload(), null, 69, null), httpRequest.m2350getTimeoutUwyO8pc(), new C02051(this), null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$createUpstreamRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class C02051 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
        C02051(Object obj) {
            super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((TwilsockRequest) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(TwilsockRequest twilsockRequest) {
            Intrinsics.checkNotNullParameter(twilsockRequest, "p0");
            ((TwilsockImpl) ((CallableReference) this).receiver).onRequestFinished(twilsockRequest);
        }
    }

    /* JADX INFO: renamed from: createUpstreamRequest-8Mi8wO0, reason: not valid java name */
    private final TwilsockRequest m2310createUpstreamRequest8Mi8wO0(String requestId, long timeout, byte[] request) {
        return new TwilsockRequest(this.coroutineScope, new TwilsockMessage(requestId, TwilsockMessage.Method.UPSTREAM_REQUEST, null, null, null, null, request, 60, null), timeout, new C02062(this), null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$createUpstreamRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class C02062 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
        C02062(Object obj) {
            super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((TwilsockRequest) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(TwilsockRequest twilsockRequest) {
            Intrinsics.checkNotNullParameter(twilsockRequest, "p0");
            ((TwilsockImpl) ((CallableReference) this).receiver).onRequestFinished(twilsockRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequestFinished(TwilsockRequest request) {
        this.pendingRequests.remove(request.getMessage().getRequestId());
        this.sentRequests.remove(request.getMessage().getRequestId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimeout() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "onTimeout", (Throwable) null, 2, (Object) null);
        this.stateMachine.transition(TwilsockEvent.OnTimeout.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInitMessageReceived() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "onInitMessageReceived", (Throwable) null, 2, (Object) null);
        this.stateMachine.transition(TwilsockEvent.OnInitMessageReceived.INSTANCE);
    }

    @Override // com.twilio.twilsock.client.TwilsockTransportListener
    public void onTransportConnected() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "onTransportConnected", (Throwable) null, 2, (Object) null);
        this.stateMachine.transition(TwilsockEvent.OnTransportConnected.INSTANCE);
    }

    @Override // com.twilio.twilsock.client.TwilsockTransportListener
    public void onTransportDisconnected(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "onTransportDisconnected: " + errorInfo, (Throwable) null, 2, (Object) null);
        int i = WhenMappings.$EnumSwitchMapping$0[errorInfo.getReason().ordinal()];
        if (i == 1 || i == 2) {
            this.stateMachine.transition(new TwilsockEvent.OnFatalError(errorInfo));
        } else {
            this.stateMachine.transition(new TwilsockEvent.OnNonFatalError(errorInfo));
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$onMessageReceived$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl$onMessageReceived$2", f = "Twilsock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C02082(Continuation<? super C02082> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockImpl.this.new C02082(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TwilsockImpl.this.restartWatchdogTimer();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$onMessageReceived$3, reason: invalid class name */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl$onMessageReceived$3", f = "Twilsock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$data = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockImpl.this.new AnonymousClass3(this.$data, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TwilsockImpl.this.handleMessageReceived(this.$data);
            return Unit.INSTANCE;
        }
    }

    @Override // com.twilio.twilsock.client.Twilsock
    public void handleMessageReceived(byte[] data) {
        Object obj;
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        String strDecodeToString = StringsKt.decodeToString(data);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(TwilsockMessageKt.parse(TwilsockMessage.INSTANCE, strDecodeToString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            TwilioLoggerKt.getLogger(this).w("Error parsing incoming message: " + strDecodeToString, th2);
            this.stateMachine.transition(new TwilsockEvent.OnFatalError(new ErrorInfo(ErrorReason.CannotParse, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null)));
            return;
        }
        TwilsockMessage twilsockMessage = (TwilsockMessage) obj;
        if (this.stateMachine.getState() == TwilsockState.Connected.INSTANCE) {
            handleMessageReceived(twilsockMessage);
        } else {
            this.stateMachine.transition(new TwilsockEvent.OnMessageReceived(twilsockMessage));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleMessageReceived(TwilsockMessage message) {
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("handleMessageReceived: " + message.getRequestId(), (Throwable) null);
        }
        if (message instanceof TwilsockReplyMessage) {
            handleReplyMessage((TwilsockReplyMessage) message);
            return;
        }
        if (message instanceof TwilsockCloseMessage) {
            handleCloseMessage((TwilsockCloseMessage) message);
            return;
        }
        if (message instanceof TwilsockClientUpdateMessage) {
            handleClientUpdateMessage((TwilsockClientUpdateMessage) message);
            return;
        }
        if (message instanceof TwilsockNotificationMessage) {
            handleNotificationMessage((TwilsockNotificationMessage) message);
            return;
        }
        if (message instanceof TwilsockPingMessage) {
            sendReply$default(this, message, Status.INSTANCE.getOk(), null, 2, null);
            return;
        }
        TwilioLogger.w$default(TwilioLoggerKt.getLogger(this), "Skipped message with unexpected method " + message.getMethod(), (Throwable) null, 2, (Object) null);
    }

    private final void handleReplyMessage(TwilsockReplyMessage message) {
        ErrorInfo errorInfo;
        TwilsockRequest twilsockRequest = this.sentRequests.get(message.getRequestId());
        if (twilsockRequest == null) {
            TwilioLogger.w$default(TwilioLoggerKt.getLogger(this), "Skipped reply for unknown request: " + message.getRequestId(), (Throwable) null, 2, (Object) null);
            return;
        }
        Status status = message.getReplyHeaders().getStatus();
        if (status.getCode() / 100 != 2) {
            HttpStatusCode.Companion companion = HttpStatusCode.Companion;
            HttpStatusCode httpStatusCodeFromValue = companion.fromValue(status.getCode());
            Integer errorCode = status.getErrorCode();
            if (errorCode != null && errorCode.intValue() == 20104) {
                errorInfo = CommonUtilsKt.toErrorInfo(status, ErrorReason.TokenExpired);
            } else if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getUnauthorized())) {
                errorInfo = CommonUtilsKt.toErrorInfo(status, ErrorReason.Unauthorized);
            } else {
                errorInfo = Intrinsics.areEqual(httpStatusCodeFromValue, companion.getTooManyRequests()) ? CommonUtilsKt.toErrorInfo(status, ErrorReason.TooManyRequests) : CommonUtilsKt.toErrorInfo(status, ErrorReason.Unknown);
            }
            twilsockRequest.cancel(errorInfo);
            Integer errorCode2 = status.getErrorCode();
            if (errorCode2 != null && errorCode2.intValue() == 20104) {
                TwilioLogger.w$default(TwilioLoggerKt.getLogger(this), "Token expired reply received", (Throwable) null, 2, (Object) null);
                BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$handleReplyMessage$$inlined$notifyObservers$1(this, null), 3, (Object) null);
            }
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getUnauthorized())) {
                this.stateMachine.transition(new TwilsockEvent.OnFatalError(errorInfo));
                return;
            }
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getTooManyRequests())) {
                BackoffPolicy backoffPolicy = message.getReplyPayload().getBackoffPolicy();
                int iNextInt = Random.Default.nextInt(backoffPolicy.getReconnectMinMilliseconds(), backoffPolicy.getReconnectMaxMilliseconds());
                StateMachine<TwilsockState, TwilsockEvent, SideEffect> stateMachine = this.stateMachine;
                Duration.Companion companion2 = Duration.Companion;
                stateMachine.transition(new TwilsockEvent.OnTooManyRequests(DurationKt.toDuration(iNextInt, DurationUnit.MILLISECONDS), null));
                return;
            }
            this.stateMachine.transition(new TwilsockEvent.OnNonFatalError(errorInfo));
            return;
        }
        String continuationToken = message.getReplyHeaders().getContinuationToken();
        if (continuationToken.length() > 0) {
            this.continuationTokenStorage.setContinuationToken(continuationToken);
        }
        AccountDescriptor accountDescriptor = message.getReplyHeaders().getAccountDescriptor();
        if (accountDescriptor != null) {
            setAccountDescriptor(accountDescriptor);
        }
        twilsockRequest.complete(message);
    }

    private final void handleCloseMessage(TwilsockCloseMessage message) {
        Integer errorCode;
        Integer errorCode2;
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("Server has just initiated process of closing connection: " + message.getPayload(), (Throwable) null);
        }
        sendReply$default(this, message, Status.INSTANCE.getOk(), null, 2, null);
        ErrorInfo errorInfo = CommonUtilsKt.toErrorInfo(message.getStatus(), ErrorReason.CloseMessageReceived);
        if (message.getStatus().getCode() == 308 && (errorCode2 = message.getStatus().getErrorCode()) != null && errorCode2.intValue() == 51232) {
            TwilioLogger logger2 = TwilioLoggerKt.getLogger(this);
            if (logger2.isDebugEnabled()) {
                logger2.d("Token with different instanceSid", (Throwable) null);
            }
            this.stateMachine.transition(new TwilsockEvent.OnFatalError(errorInfo));
            return;
        }
        int code = message.getStatus().getCode();
        if (code == 308) {
            TwilioLogger logger3 = TwilioLoggerKt.getLogger(this);
            if (logger3.isDebugEnabled()) {
                logger3.d("Offloading to another instance", (Throwable) null);
            }
            this.stateMachine.transition(new TwilsockEvent.OnNonFatalError(errorInfo));
            return;
        }
        if (code != 401 && code != 406 && code != 410 && code != 417) {
            TwilioLogger logger4 = TwilioLoggerKt.getLogger(this);
            if (logger4.isWarnEnabled()) {
                logger4.w("Unexpected close message: " + errorInfo, (Throwable) null);
            }
            this.stateMachine.transition(new TwilsockEvent.OnNonFatalError(errorInfo));
            return;
        }
        TwilioLogger logger5 = TwilioLoggerKt.getLogger(this);
        if (logger5.isDebugEnabled()) {
            logger5.d("Server closed connection because of fatal error: " + errorInfo, (Throwable) null);
        }
        if (code == 410 || ((errorCode = message.getStatus().getErrorCode()) != null && errorCode.intValue() == 20104)) {
            errorInfo = ErrorInfo.copy$default(errorInfo, ErrorReason.TokenExpired, 0, 0, null, null, 30, null);
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$handleCloseMessage$$inlined$notifyObservers$1(this, null), 3, (Object) null);
        } else if (code == 401) {
            errorInfo = ErrorInfo.copy$default(errorInfo, ErrorReason.Unauthorized, 0, 0, null, null, 30, null);
        }
        this.stateMachine.transition(new TwilsockEvent.OnFatalError(errorInfo));
    }

    private final void handleClientUpdateMessage(TwilsockClientUpdateMessage message) {
        sendReply$default(this, message, Status.INSTANCE.getOk(), null, 2, null);
        if (Intrinsics.areEqual(message.getClientUpdateType(), "token_about_to_expire")) {
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$handleClientUpdateMessage$$inlined$notifyObservers$1(this, null), 3, (Object) null);
            return;
        }
        TwilioLogger.w$default(TwilioLoggerKt.getLogger(this), "Ignoring unknown client update: " + message.getClientUpdateType(), (Throwable) null, 2, (Object) null);
    }

    private final void handleNotificationMessage(TwilsockNotificationMessage message) {
        if (message.getPayload().length() == 0) {
            TwilioLogger.w$default(TwilioLoggerKt.getLogger(this), "Notification message is skipped. Payload is empty: " + message.getRequestId(), (Throwable) null, 2, (Object) null);
            sendReply(message, Status.INSTANCE.getBadRequest(), "Notification message must carry data");
            return;
        }
        sendReply$default(this, message, Status.INSTANCE.getOk(), null, 2, null);
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockImpl$handleNotificationMessage$$inlined$notifyObservers$1(this, null, message), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConnectivityChanged() {
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isDebugEnabled()) {
            logger.d("onConnectivityChanged: " + isNetworkAvailable(), (Throwable) null);
        }
        this.stateMachine.transition(isNetworkAvailable() ? TwilsockEvent.OnNetworkBecameReachable.INSTANCE : TwilsockEvent.OnNetworkBecameUnreachable.INSTANCE);
    }

    static /* synthetic */ void sendReply$default(TwilsockImpl twilsockImpl, TwilsockMessage twilsockMessage, Status status, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        twilsockImpl.sendReply(twilsockMessage, status, str);
    }

    private final void sendReply(TwilsockMessage twilsockMessage, Status status, String str) {
        TwilsockTransport twilsockTransport = this.websocket;
        if (twilsockTransport == null) {
            return;
        }
        String requestId = twilsockMessage.getRequestId();
        TwilsockMessage.Method method = TwilsockMessage.Method.REPLY;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        jsonObjectBuilder.put("status", json.encodeToJsonElement(Status.INSTANCE.serializer(), status));
        Unit unit = Unit.INSTANCE;
        twilsockTransport.sendMessage(StringsKt.encodeToByteArray(TwilsockMessageKt.encode(new TwilsockMessage(requestId, method, null, jsonObjectBuilder.build(), str.length() > 0 ? "text/plain" : "", str, null, 68, null))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(TwilsockRequest twilsockRequest) {
        byte[] bArrEncodeToByteArray = TwilsockMessageKt.encodeToByteArray(twilsockRequest.getMessage());
        TwilsockTransport twilsockTransport = this.websocket;
        if (twilsockTransport == null) {
            throw new IllegalStateException("Required value was null.");
        }
        twilsockTransport.sendMessage(bArrEncodeToByteArray);
        this.sentRequests.put(twilsockRequest.getMessage().getRequestId(), twilsockRequest);
    }
}
