package com.twilio.twilsock.client;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.twilio.twilsock.client.TwilsockImpl.C15011;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: compiled from: Twilsock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012l\b\u0002\u0010\u0011\u001af\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0012j\u0002`\u001b¢\u0006\u0002\u0010\u001cJ\u000e\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u000201J!\u0010I\u001a\u00020J2\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020N0M¢\u0006\u0002\bOH\u0016J\u0012\u0010P\u001a\u0004\u0018\u0001042\u0006\u0010Q\u001a\u000204H\u0002J\u0015\u0010R\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bS\u0010TJ\b\u0010U\u001a\u00020NH\u0002J\b\u0010V\u001a\u00020NH\u0016J\b\u0010W\u001a\u00020NH\u0002J\u001a\u0010X\u001a\u0002042\u0006\u0010Y\u001a\u00020\u0015H\u0002ø\u0001\u0001¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u0002042\u0006\u0010]\u001a\u00020\u0006H\u0002J\u0010\u0010^\u001a\u0002042\u0006\u0010_\u001a\u00020`H\u0002J*\u0010^\u001a\u0002042\u0006\u0010a\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020bH\u0002ø\u0001\u0001¢\u0006\u0004\bc\u0010dJ\b\u0010e\u001a\u00020NH\u0016J\u0010\u0010f\u001a\u00020N2\u0006\u0010g\u001a\u00020hH\u0002J\u0010\u0010i\u001a\u00020N2\u0006\u0010g\u001a\u00020hH\u0002J\u0010\u0010j\u001a\u00020N2\u0006\u0010k\u001a\u00020lH\u0002J\u0010\u0010m\u001a\u00020N2\u0006\u0010k\u001a\u00020nH\u0002J\u0010\u0010o\u001a\u00020N2\u0006\u0010k\u001a\u00020pH\u0002J\u0010\u0010o\u001a\u00020N2\u0006\u0010q\u001a\u00020bH\u0016J\u0010\u0010r\u001a\u00020N2\u0006\u0010k\u001a\u00020sH\u0002J\u0010\u0010t\u001a\u00020N2\u0006\u0010k\u001a\u00020uH\u0002J$\u0010v\u001a\u00020w2\u0019\b\u0004\u0010L\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020N0M¢\u0006\u0002\bOH\u0082\bJ\"\u0010x\u001a\u00020N2\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020N0M¢\u0006\u0002\bOH\u0082\bJ\b\u0010y\u001a\u00020NH\u0002J\b\u0010z\u001a\u00020NH\u0002J\u0010\u0010{\u001a\u00020N2\u0006\u0010q\u001a\u00020bH\u0016J\u0010\u0010|\u001a\u00020N2\u0006\u0010Q\u001a\u000204H\u0002J\b\u0010}\u001a\u00020NH\u0002J\b\u0010~\u001a\u00020NH\u0016J\u0010\u0010\u007f\u001a\u00020N2\u0006\u0010g\u001a\u00020hH\u0016J\u0019\u0010\u0080\u0001\u001a\u00020N2\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0082\u0001H\u0016J\t\u0010\u0083\u0001\u001a\u00020NH\u0002J\t\u0010\u0084\u0001\u001a\u00020NH\u0002J\u0019\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010_\u001a\u00020`H\u0096@¢\u0006\u0003\u0010\u0087\u0001J0\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010a\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00152\u0007\u0010\u0088\u0001\u001a\u00020bH\u0096@ø\u0001\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\t\u0010\u008b\u0001\u001a\u00020NH\u0002J\t\u0010\u008c\u0001\u001a\u00020NH\u0002J\u0018\u0010\u008d\u0001\u001a\u00020N2\u0006\u0010]\u001a\u00020\u0006H\u0096@¢\u0006\u0003\u0010\u008e\u0001J\r\u0010\u008f\u0001\u001a\u00020N*\u000204H\u0002J\"\u0010\u0090\u0001\u001a\u00020N*\u00020p2\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u0006H\u0002R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010.R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020403¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020403¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0011\u00109\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<R \u0010=\u001a\u0014\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ERr\u0010\u0011\u001af\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0012j\u0002`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockImpl;", "Lcom/twilio/twilsock/client/Twilsock;", "Lcom/twilio/twilsock/client/TwilsockTransportListener;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "url", "", "useProxy", "", "authData", "Lcom/twilio/twilsock/client/AuthData;", "clientMetadata", "Lcom/twilio/twilsock/client/ClientMetadata;", "continuationTokenStorage", "Lcom/twilio/twilsock/client/ContinuationTokenStorage;", "connectivityMonitor", "Lcom/twilio/twilsock/util/ConnectivityMonitor;", "twilsockTransportFactory", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "Lkotlin/time/Duration;", "connectTimeout", "", "certificates", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/twilio/twilsock/client/TwilsockTransport;", "Lcom/twilio/twilsock/client/TwilsockTransportFactory;", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;ZLcom/twilio/twilsock/client/AuthData;Lcom/twilio/twilsock/client/ClientMetadata;Lcom/twilio/twilsock/client/ContinuationTokenStorage;Lcom/twilio/twilsock/util/ConnectivityMonitor;Lkotlin/jvm/functions/Function4;)V", "accountDescriptor", "Lcom/twilio/util/AccountDescriptor;", "getAccountDescriptor", "()Lcom/twilio/util/AccountDescriptor;", "setAccountDescriptor", "(Lcom/twilio/util/AccountDescriptor;)V", "failedReconnectionAttempts", "", "getFailedReconnectionAttempts", "()I", "setFailedReconnectionAttempts", "(I)V", "initRegistrations", "", "getInitRegistrations", "()Ljava/util/Set;", "isConnected", "()Z", "isNetworkAvailable", "observers", "Lcom/twilio/twilsock/client/TwilsockObserver;", "pendingRequests", "", "Lcom/twilio/twilsock/client/TwilsockRequest;", "getPendingRequests", "()Ljava/util/Map;", "sentRequests", "getSentRequests", "state", "Lcom/twilio/twilsock/client/TwilsockState;", "getState", "()Lcom/twilio/twilsock/client/TwilsockState;", "stateMachine", "Lcom/twilio/util/StateMachine;", "Lcom/twilio/twilsock/client/TwilsockEvent;", "Lcom/twilio/twilsock/client/SideEffect;", "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "watchdogTimer", "Lcom/twilio/util/Timer;", "websocket", "addObserver", "Lcom/twilio/twilsock/util/Unsubscriber;", "observer", BlockContactsIQ.ELEMENT, "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "addPendingRequest", "request", "calcDefaultWaitTime", "calcDefaultWaitTime-UwyO8pc", "()J", "cancelWatchdogTimer", "connect", "connectWebSocket", "createInitRequest", "timeout", "createInitRequest-LRDsOJo", "(J)Lcom/twilio/twilsock/client/TwilsockRequest;", "createUpdateTokenRequest", "newToken", "createUpstreamRequest", "httpRequest", "Lcom/twilio/twilsock/util/HttpRequest;", "requestId", "", "createUpstreamRequest-8Mi8wO0", "(Ljava/lang/String;J[B)Lcom/twilio/twilsock/client/TwilsockRequest;", "disconnect", "failAllPendingRequests", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "failAllSentRequests", "handleClientUpdateMessage", "message", "Lcom/twilio/twilsock/client/TwilsockClientUpdateMessage;", "handleCloseMessage", "Lcom/twilio/twilsock/client/TwilsockCloseMessage;", "handleMessageReceived", "Lcom/twilio/twilsock/client/TwilsockMessage;", "data", "handleNotificationMessage", "Lcom/twilio/twilsock/client/TwilsockNotificationMessage;", "handleReplyMessage", "Lcom/twilio/twilsock/client/TwilsockReplyMessage;", "notifyObservers", "Lkotlinx/coroutines/Job;", "notifyObserversSync", "onConnectivityChanged", "onInitMessageReceived", "onMessageReceived", "onRequestFinished", "onTimeout", "onTransportConnected", "onTransportDisconnected", "populateInitRegistrations", "messageTypes", "", "restartWatchdogTimer", "sendAllPendingRequests", "sendRequest", "Lcom/twilio/twilsock/util/HttpResponse;", "(Lcom/twilio/twilsock/util/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rawMessage", "sendRequest-dWUq8MI", "(Ljava/lang/String;J[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdownWebSocket", "startWatchdogTimer", "updateToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "sendReply", "status", "Lcom/twilio/twilsock/client/Status;", "description", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
    static final class C15031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15031(Continuation<? super C15031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
    static final class C15042 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15042(Continuation<? super C15042> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TwilsockImpl.this.mo7096sendRequestdWUq8MI(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$updateToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl", f = "Twilsock.kt", i = {0, 0}, l = {569}, m = "updateToken", n = {"this", "request"}, s = {"L$0", "L$1"})
    static final class C15051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15051(Continuation<? super C15051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TwilsockImpl.this.updateToken(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TwilsockImpl(CoroutineScope coroutineScope, String url, boolean z, AuthData authData, ClientMetadata clientMetadata, ContinuationTokenStorage continuationTokenStorage, ConnectivityMonitor connectivityMonitor, Function4<? super CoroutineScope, ? super Duration, ? super List<String>, ? super TwilsockTransportListener, TwilsockTransport> twilsockTransportFactory) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(authData, "authData");
        Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
        Intrinsics.checkNotNullParameter(continuationTokenStorage, "continuationTokenStorage");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        Intrinsics.checkNotNullParameter(twilsockTransportFactory, "twilsockTransportFactory");
        this.coroutineScope = coroutineScope;
        this.url = url;
        this.useProxy = z;
        this.authData = authData;
        this.clientMetadata = clientMetadata;
        this.continuationTokenStorage = continuationTokenStorage;
        this.connectivityMonitor = connectivityMonitor;
        this.twilsockTransportFactory = twilsockTransportFactory;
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect> graphBuilder) {
                invoke2(graphBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect> create) {
                Intrinsics.checkNotNullParameter(create, "$this$create");
                create.initialState(new TwilsockState.Disconnected(new ErrorInfo((ErrorReason) null, 0, 0, "twilsock created", (String) null, 23, (DefaultConstructorMarker) null)));
                final TwilsockImpl twilsockImpl = this.this$0;
                Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected>, Unit> function1 = new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected> stateDefinitionBuilder) {
                        invoke2(stateDefinitionBuilder);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Disconnected> state) {
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final TwilsockImpl twilsockImpl2 = twilsockImpl;
                        state.onEnter(new Function2<TwilsockState.Disconnected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Disconnected disconnected, TwilsockEvent twilsockEvent) {
                                invoke2(disconnected, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Disconnected onEnter, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(it, "it");
                                twilsockImpl2.setFailedReconnectionAttempts(0);
                                twilsockImpl2.connectivityMonitor.stop();
                                twilsockImpl2.failAllSentRequests(onEnter.getErrorInfo());
                                twilsockImpl2.failAllPendingRequests(onEnter.getErrorInfo());
                                twilsockImpl2.shutdownWebSocket();
                                TwilsockImpl twilsockImpl3 = twilsockImpl2;
                                BuildersKt__Builders_commonKt.launch$default(twilsockImpl3.coroutineScope, null, null, new TwilsockImpl$stateMachine$1$1$1$invoke$$inlined$notifyObservers$1(twilsockImpl3, null, onEnter), 3, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl3 = twilsockImpl;
                        state.onExit(new Function2<TwilsockState.Disconnected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Disconnected disconnected, TwilsockEvent twilsockEvent) {
                                invoke2(disconnected, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Disconnected onExit, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onExit, "$this$onExit");
                                Intrinsics.checkNotNullParameter(it, "it");
                                twilsockImpl3.connectivityMonitor.start();
                            }
                        });
                        Function2<TwilsockState.Disconnected, TwilsockEvent.OnConnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Disconnected, TwilsockEvent.OnConnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Disconnected on, TwilsockEvent.OnConnect it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion = StateMachine.Matcher.INSTANCE;
                        state.on((StateMachine.Matcher) companion.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnConnect.class)), (Function2) function2);
                        final TwilsockImpl twilsockImpl4 = twilsockImpl;
                        state.on((StateMachine.Matcher) companion.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.Disconnected, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Disconnected on, TwilsockEvent.OnUpdateToken event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl4.setToken(event.getToken());
                                event.getRequest().cancel(new ErrorInfo(ErrorReason.TokenUpdatedLocally, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        });
                        state.on((StateMachine.Matcher) companion.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Disconnected, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.1.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Disconnected on, TwilsockEvent.OnSendRequest event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                event.getRequest().cancel(new ErrorInfo(ErrorReason.TransportDisconnected, 0, 0, "Cannot send request in disconnected state", (String) null, 22, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                    }
                };
                StateMachine.Matcher.Companion companion = StateMachine.Matcher.INSTANCE;
                create.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Disconnected.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) function1);
                final TwilsockImpl twilsockImpl2 = this.this$0;
                create.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Connecting.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connecting>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connecting> stateDefinitionBuilder) {
                        invoke2(stateDefinitionBuilder);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connecting> state) {
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final TwilsockImpl twilsockImpl3 = twilsockImpl2;
                        state.onEnter(new Function2<TwilsockState.Connecting, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Connecting connecting, TwilsockEvent twilsockEvent) {
                                invoke2(connecting, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Connecting onEnter, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(it, "it");
                                twilsockImpl3.connectWebSocket();
                                TwilsockImpl twilsockImpl4 = twilsockImpl3;
                                BuildersKt__Builders_commonKt.launch$default(twilsockImpl4.coroutineScope, null, null, new TwilsockImpl$stateMachine$1$2$1$invoke$$inlined$notifyObservers$1(twilsockImpl4, null), 3, null);
                            }
                        });
                        TwilsockKt.defaultOnDisconnect(state);
                        final TwilsockImpl twilsockImpl4 = twilsockImpl2;
                        Function2<TwilsockState.Connecting, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Connecting, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connecting on, TwilsockEvent.OnUpdateToken event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl4.setToken(event.getToken());
                                event.getRequest().cancel(new ErrorInfo(ErrorReason.TokenUpdatedLocally, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) function2);
                        final TwilsockImpl twilsockImpl5 = twilsockImpl2;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Connecting, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connecting on, TwilsockEvent.OnSendRequest event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl5.addPendingRequest(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTransportConnected.class)), (Function2) new Function2<TwilsockState.Connecting, TwilsockEvent.OnTransportConnected, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.2.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connecting on, TwilsockEvent.OnTransportConnected it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Initializing.INSTANCE, null, false, 6, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(state);
                        TwilsockKt.defaultOnNonFatalError(state);
                        TwilsockKt.defaultOnFatalError(state);
                    }
                });
                final TwilsockImpl twilsockImpl3 = this.this$0;
                create.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Initializing.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Initializing>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Initializing> stateDefinitionBuilder) {
                        invoke2(stateDefinitionBuilder);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Initializing> state) {
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final TwilsockImpl twilsockImpl4 = twilsockImpl3;
                        state.onEnter(new Function2<TwilsockState.Initializing, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Initializing initializing, TwilsockEvent twilsockEvent) {
                                invoke2(initializing, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r4v2, types: [T, com.twilio.twilsock.client.TwilsockRequest] */
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Initializing onEnter, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(it, "it");
                                Ref.ObjectRef<TwilsockRequest> objectRef2 = objectRef;
                                TwilsockImpl twilsockImpl5 = twilsockImpl4;
                                Duration.Companion companion2 = Duration.INSTANCE;
                                ?? M7105createInitRequestLRDsOJo = twilsockImpl5.m7105createInitRequestLRDsOJo(DurationKt.toDuration(2, DurationUnit.SECONDS));
                                final TwilsockImpl twilsockImpl6 = twilsockImpl4;
                                twilsockImpl6.send(M7105createInitRequestLRDsOJo);
                                ((TwilsockRequest) M7105createInitRequestLRDsOJo).deferredResponse.invokeOnCompletion(new Function1<Throwable, Unit>(twilsockImpl6) { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1$3$1$invoke$lambda$2$$inlined$onReply$default$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                        invoke2(th);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Throwable th) {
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
                                objectRef2.element = M7105createInitRequestLRDsOJo;
                            }
                        });
                        state.onExit(new Function2<TwilsockState.Initializing, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Initializing initializing, TwilsockEvent twilsockEvent) {
                                invoke2(initializing, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Initializing onExit, TwilsockEvent it) {
                                TwilsockRequest twilsockRequest;
                                Intrinsics.checkNotNullParameter(onExit, "$this$onExit");
                                Intrinsics.checkNotNullParameter(it, "it");
                                TwilsockRequest twilsockRequest2 = objectRef.element;
                                if (twilsockRequest2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("request");
                                    twilsockRequest = null;
                                } else {
                                    twilsockRequest = twilsockRequest2;
                                }
                                TwilsockRequest.cancel$default(twilsockRequest, null, 1, null);
                            }
                        });
                        Function2<TwilsockState.Initializing, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Initializing, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing on, TwilsockEvent.OnTimeout it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, new TwilsockState.WaitAndReconnect(null, 1, null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.3.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TwilsockObserver twilsockObserver) {
                                        invoke2(twilsockObserver);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(TwilsockObserver $receiver) {
                                        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
                                        $receiver.getOnNonFatalError().invoke(new ErrorInfo(ErrorReason.Timeout, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                    }
                                }), false, 4, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTimeout.class)), (Function2) function2);
                        TwilsockKt.defaultOnMessageReceived(state);
                        TwilsockKt.defaultOnDisconnect(state);
                        final TwilsockImpl twilsockImpl5 = twilsockImpl3;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing on, TwilsockEvent.OnUpdateToken event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl5.setToken(event.getToken());
                                twilsockImpl5.addPendingRequest(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl6 = twilsockImpl3;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing on, TwilsockEvent.OnSendRequest event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl6.addPendingRequest(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnInitMessageReceived.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnInitMessageReceived, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing on, TwilsockEvent.OnInitMessageReceived it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connected.INSTANCE, null, false, 6, null);
                            }
                        });
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTooManyRequests.class)), (Function2) new Function2<TwilsockState.Initializing, TwilsockEvent.OnTooManyRequests, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Initializing on, TwilsockEvent.OnTooManyRequests event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                final ErrorInfo errorInfo = new ErrorInfo(ErrorReason.TooManyRequests, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, new TwilsockState.WaitAndReconnect(Duration.m8769boximpl(event.m7100getWaitTimeUwyO8pc()), null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.3.7.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TwilsockObserver twilsockObserver) {
                                        invoke2(twilsockObserver);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(TwilsockObserver $receiver) {
                                        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
                                        $receiver.getOnNonFatalError().invoke(errorInfo);
                                    }
                                }), false, 4, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(state);
                        TwilsockKt.defaultOnNonFatalError(state);
                        TwilsockKt.defaultOnFatalError(state);
                    }
                });
                final TwilsockImpl twilsockImpl4 = this.this$0;
                create.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Connected.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connected>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connected> stateDefinitionBuilder) {
                        invoke2(stateDefinitionBuilder);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Connected> state) {
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final TwilsockImpl twilsockImpl5 = twilsockImpl4;
                        state.onEnter(new Function2<TwilsockState.Connected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Connected connected, TwilsockEvent twilsockEvent) {
                                invoke2(connected, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Connected onEnter, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(it, "it");
                                twilsockImpl5.setFailedReconnectionAttempts(0);
                                twilsockImpl5.startWatchdogTimer();
                                twilsockImpl5.sendAllPendingRequests();
                                TwilsockImpl twilsockImpl6 = twilsockImpl5;
                                BuildersKt__Builders_commonKt.launch$default(twilsockImpl6.coroutineScope, null, null, new TwilsockImpl$stateMachine$1$4$1$invoke$$inlined$notifyObservers$1(twilsockImpl6, null), 3, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl6 = twilsockImpl4;
                        state.onExit(new Function2<TwilsockState.Connected, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Connected connected, TwilsockEvent twilsockEvent) {
                                invoke2(connected, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Connected onExit, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onExit, "$this$onExit");
                                Intrinsics.checkNotNullParameter(it, "it");
                                twilsockImpl6.cancelWatchdogTimer();
                            }
                        });
                        TwilsockKt.defaultOnMessageReceived(state);
                        TwilsockKt.defaultOnDisconnect(state);
                        final TwilsockImpl twilsockImpl7 = twilsockImpl4;
                        Function2<TwilsockState.Connected, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Connected, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connected on, TwilsockEvent.OnUpdateToken event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl7.setToken(event.getToken());
                                twilsockImpl7.send(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) function2);
                        final TwilsockImpl twilsockImpl8 = twilsockImpl4;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Connected, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connected on, TwilsockEvent.OnSendRequest event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl8.send(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTooManyRequests.class)), (Function2) new Function2<TwilsockState.Connected, TwilsockEvent.OnTooManyRequests, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Connected on, TwilsockEvent.OnTooManyRequests event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                final ErrorInfo errorInfo = new ErrorInfo(ErrorReason.TooManyRequests, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, new TwilsockState.Throttling(event.m7100getWaitTimeUwyO8pc(), null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.4.5.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TwilsockObserver twilsockObserver) {
                                        invoke2(twilsockObserver);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(TwilsockObserver $receiver) {
                                        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
                                        $receiver.getOnNonFatalError().invoke(errorInfo);
                                    }
                                }), false, 4, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(state);
                        TwilsockKt.defaultOnNonFatalError(state);
                        TwilsockKt.defaultOnFatalError(state);
                    }
                });
                final TwilsockImpl twilsockImpl5 = this.this$0;
                create.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.WaitAndReconnect.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.WaitAndReconnect>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.5
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.WaitAndReconnect> stateDefinitionBuilder) {
                        invoke2(stateDefinitionBuilder);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.WaitAndReconnect> state) {
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final Timer timer = new Timer(twilsockImpl5.coroutineScope);
                        final TwilsockImpl twilsockImpl6 = twilsockImpl5;
                        state.onEnter(new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent twilsockEvent) {
                                invoke2(waitAndReconnect, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.WaitAndReconnect onEnter, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(it, "it");
                                Duration durationM7116getWaitTimeFghU774 = onEnter.m7116getWaitTimeFghU774();
                                long rawValue = durationM7116getWaitTimeFghU774 != null ? durationM7116getWaitTimeFghU774.getRawValue() : twilsockImpl6.m7104calcDefaultWaitTimeUwyO8pc();
                                TwilioLogger logger = TwilioLoggerKt.getLogger(onEnter);
                                TwilsockImpl twilsockImpl7 = twilsockImpl6;
                                if (logger.isDebugEnabled()) {
                                    logger.d("failedReconnectionAttempts: " + twilsockImpl7.getFailedReconnectionAttempts() + "; finalWaitTime: " + ((Object) Duration.m8811toStringimpl(rawValue)), (Throwable) null);
                                }
                                twilsockImpl6.failAllSentRequests(new ErrorInfo(ErrorReason.TransportDisconnected, 0, 0, "Transport disconnected, will try to reconnect after " + ((Object) Duration.m8811toStringimpl(rawValue)), (String) null, 22, (DefaultConstructorMarker) null));
                                twilsockImpl6.shutdownWebSocket();
                                if (twilsockImpl6.isNetworkAvailable()) {
                                    Timer timer2 = timer;
                                    TwilsockImpl twilsockImpl8 = twilsockImpl6;
                                    timer2.cancel();
                                    timer2.setJob(BuildersKt__Builders_commonKt.launch$default(timer2.getScope(), null, null, new TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$scheduleVtjQ1oo$1(rawValue, timer2, null, twilsockImpl8), 3, null));
                                }
                                TwilsockImpl twilsockImpl9 = twilsockImpl6;
                                twilsockImpl9.setFailedReconnectionAttempts(twilsockImpl9.getFailedReconnectionAttempts() + 1);
                                TwilsockImpl twilsockImpl10 = twilsockImpl6;
                                BuildersKt__Builders_commonKt.launch$default(twilsockImpl10.coroutineScope, null, null, new TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1(twilsockImpl10, null), 3, null);
                            }
                        });
                        state.onExit(new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.WaitAndReconnect waitAndReconnect, TwilsockEvent twilsockEvent) {
                                invoke2(waitAndReconnect, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.WaitAndReconnect onExit, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onExit, "$this$onExit");
                                Intrinsics.checkNotNullParameter(it, "it");
                                timer.cancel();
                            }
                        });
                        Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect on, TwilsockEvent.OnTimeout it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTimeout.class)), (Function2) function2);
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnConnect.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnConnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect on, TwilsockEvent.OnConnect it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        });
                        TwilsockKt.defaultOnDisconnect(state);
                        final TwilsockImpl twilsockImpl7 = twilsockImpl5;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect on, TwilsockEvent.OnUpdateToken event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl7.setToken(event.getToken());
                                event.getRequest().cancel(new ErrorInfo(ErrorReason.TokenUpdatedLocally, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null));
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl8 = twilsockImpl5;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect on, TwilsockEvent.OnSendRequest event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl8.addPendingRequest(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl9 = twilsockImpl5;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnNetworkBecameReachable.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnNetworkBecameReachable, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect on, TwilsockEvent.OnNetworkBecameReachable it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                twilsockImpl9.setFailedReconnectionAttempts(0);
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connecting.INSTANCE, null, false, 6, null);
                            }
                        });
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnNetworkBecameUnreachable.class)), (Function2) new Function2<TwilsockState.WaitAndReconnect, TwilsockEvent.OnNetworkBecameUnreachable, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.5.8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.WaitAndReconnect on, TwilsockEvent.OnNetworkBecameUnreachable it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                timer.cancel();
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                    }
                });
                final TwilsockImpl twilsockImpl6 = this.this$0;
                create.state(companion.any(Reflection.getOrCreateKotlinClass(TwilsockState.Throttling.class)), (Function1<? super StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S>, Unit>) new Function1<StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Throttling>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.6
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Throttling> stateDefinitionBuilder) {
                        invoke2(stateDefinitionBuilder);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<TwilsockState.Throttling> state) {
                        Intrinsics.checkNotNullParameter(state, "$this$state");
                        final Timer timer = new Timer(twilsockImpl6.coroutineScope);
                        final TwilsockImpl twilsockImpl7 = twilsockImpl6;
                        state.onEnter(new Function2<TwilsockState.Throttling, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Throttling throttling, TwilsockEvent twilsockEvent) {
                                invoke2(throttling, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Throttling onEnter, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                Intrinsics.checkNotNullParameter(it, "it");
                                Timer timer2 = timer;
                                long jM7112getWaitTimeUwyO8pc = onEnter.m7112getWaitTimeUwyO8pc();
                                TwilsockImpl twilsockImpl8 = twilsockImpl7;
                                timer2.cancel();
                                timer2.setJob(BuildersKt__Builders_commonKt.launch$default(timer2.getScope(), null, null, new TwilsockImpl$stateMachine$1$6$1$invoke$$inlined$scheduleVtjQ1oo$1(jM7112getWaitTimeUwyO8pc, timer2, null, twilsockImpl8), 3, null));
                            }
                        });
                        state.onExit(new Function2<TwilsockState.Throttling, TwilsockEvent, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(TwilsockState.Throttling throttling, TwilsockEvent twilsockEvent) {
                                invoke2(throttling, twilsockEvent);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TwilsockState.Throttling onExit, TwilsockEvent it) {
                                Intrinsics.checkNotNullParameter(onExit, "$this$onExit");
                                Intrinsics.checkNotNullParameter(it, "it");
                                timer.cancel();
                            }
                        });
                        Function2<TwilsockState.Throttling, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>> function2 = new Function2<TwilsockState.Throttling, TwilsockEvent.OnTimeout, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Throttling on, TwilsockEvent.OnTimeout it) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(it, "it");
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on, TwilsockState.Connected.INSTANCE, null, false, 6, null);
                            }
                        };
                        StateMachine.Matcher.Companion companion2 = StateMachine.Matcher.INSTANCE;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnTimeout.class)), (Function2) function2);
                        TwilsockKt.defaultOnMessageReceived(state);
                        TwilsockKt.defaultOnDisconnect(state);
                        final TwilsockImpl twilsockImpl8 = twilsockImpl6;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnUpdateToken.class)), (Function2) new Function2<TwilsockState.Throttling, TwilsockEvent.OnUpdateToken, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Throttling on, TwilsockEvent.OnUpdateToken event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl8.setToken(event.getToken());
                                twilsockImpl8.addPendingRequest(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        final TwilsockImpl twilsockImpl9 = twilsockImpl6;
                        state.on((StateMachine.Matcher) companion2.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnSendRequest.class)), (Function2) new Function2<TwilsockState.Throttling, TwilsockEvent.OnSendRequest, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockImpl.stateMachine.1.6.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final StateMachine.Graph.State.TransitionTo<TwilsockState, SideEffect> invoke(TwilsockState.Throttling on, TwilsockEvent.OnSendRequest event) {
                                Intrinsics.checkNotNullParameter(on, "$this$on");
                                Intrinsics.checkNotNullParameter(event, "event");
                                twilsockImpl9.addPendingRequest(event.getRequest());
                                return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on, null, 1, null);
                            }
                        });
                        TwilsockKt.defaultOnNetworkBecameUnreachable(state);
                        TwilsockKt.defaultOnNonFatalError(state);
                        TwilsockKt.defaultOnFatalError(state);
                    }
                });
                final TwilsockImpl twilsockImpl7 = this.this$0;
                create.onTransition(new Function1<StateMachine.Transition<? extends TwilsockState, ? extends TwilsockEvent, ? extends SideEffect>, Unit>() { // from class: com.twilio.twilsock.client.TwilsockImpl$stateMachine$1.7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StateMachine.Transition<? extends TwilsockState, ? extends TwilsockEvent, ? extends SideEffect> transition) {
                        invoke2(transition);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(StateMachine.Transition<? extends TwilsockState, ? extends TwilsockEvent, ? extends SideEffect> transition) {
                        SideEffect sideEffect;
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        if (transition instanceof StateMachine.Transition.Valid) {
                            TwilioLogger logger = TwilioLoggerKt.getLogger(create);
                            if (logger.isDebugEnabled()) {
                                logger.d("onTransition: " + Reflection.getOrCreateKotlinClass(transition.getFromState().getClass()).getSimpleName() + " -> " + Reflection.getOrCreateKotlinClass(((StateMachine.Transition.Valid) transition).getToState().getClass()).getSimpleName() + " [" + transition.getEvent() + AbstractJsonLexerKt.END_LIST, (Throwable) null);
                            }
                            sideEffect = (SideEffect) ((StateMachine.Transition.Valid) transition).getSideEffect();
                        } else {
                            if (!(transition instanceof StateMachine.Transition.DontTransition)) {
                                return;
                            }
                            TwilioLogger logger2 = TwilioLoggerKt.getLogger(create);
                            if (logger2.isDebugEnabled()) {
                                logger2.d("dontTransition: " + Reflection.getOrCreateKotlinClass(transition.getFromState().getClass()).getSimpleName() + " [" + transition.getEvent() + AbstractJsonLexerKt.END_LIST, (Throwable) null);
                            }
                            sideEffect = (SideEffect) ((StateMachine.Transition.DontTransition) transition).getSideEffect();
                        }
                        if (sideEffect instanceof SideEffect.NotifyObservers) {
                            TwilsockImpl twilsockImpl8 = twilsockImpl7;
                            BuildersKt__Builders_commonKt.launch$default(twilsockImpl8.coroutineScope, null, null, twilsockImpl8.new C15011(((SideEffect.NotifyObservers) sideEffect).getBlock(), null), 3, null);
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

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ TwilsockTransport invoke(CoroutineScope coroutineScope, Duration duration, List<? extends String> list, TwilsockTransportListener twilsockTransportListener) {
            return m7107invokedWUq8MI(coroutineScope, duration.getRawValue(), list, twilsockTransportListener);
        }

        /* JADX INFO: renamed from: invoke-dWUq8MI, reason: not valid java name */
        public final TwilsockTransport m7107invokedWUq8MI(CoroutineScope p0, long j, List<String> p2, TwilsockTransportListener p3) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p3, "p3");
            return TwilsockTransportKt.m7117TwilsockTransportFactorydWUq8MI(p0, j, p2, p3);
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

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TwilsockImpl) this.receiver).onConnectivityChanged();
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
    public final long m7104calcDefaultWaitTimeUwyO8pc() {
        double dMin = Math.min(FibonacciKt.fibonacci(this.failedReconnectionAttempts), 45.0d);
        double dNextDouble = 0.2d * dMin * Random.INSTANCE.nextDouble(FolioConstants.AMOUNT_ZERO, 1.0d);
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.toDuration(dMin + dNextDouble, DurationUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startWatchdogTimer() {
        Timer timer = this.watchdogTimer;
        Duration.Companion companion = Duration.INSTANCE;
        long duration = DurationKt.toDuration(45, DurationUnit.SECONDS);
        timer.cancel();
        timer.setJob(BuildersKt__Builders_commonKt.launch$default(timer.getScope(), null, null, new TwilsockImpl$startWatchdogTimer$$inlined$scheduleVtjQ1oo$1(duration, timer, null, this), 3, null));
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
        C15031 c15031;
        TwilsockRequest twilsockRequestCreateUpstreamRequest;
        Throwable th;
        Object objM7411constructorimpl;
        if (continuation instanceof C15031) {
            c15031 = (C15031) continuation;
            int i = c15031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c15031.label = i - Integer.MIN_VALUE;
            } else {
                c15031 = new C15031(continuation);
            }
        } else {
            c15031 = new C15031(continuation);
        }
        Object objAwaitResponse = c15031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c15031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitResponse);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "sendRequest", (Throwable) null, 2, (Object) null);
            twilsockRequestCreateUpstreamRequest = createUpstreamRequest(httpRequest);
            this.stateMachine.transition(new TwilsockEvent.OnSendRequest(twilsockRequestCreateUpstreamRequest));
            try {
                Result.Companion companion = Result.INSTANCE;
                c15031.L$0 = this;
                c15031.L$1 = twilsockRequestCreateUpstreamRequest;
                c15031.label = 1;
                objAwaitResponse = twilsockRequestCreateUpstreamRequest.awaitResponse(c15031);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TwilsockRequest twilsockRequest = (TwilsockRequest) c15031.L$1;
            TwilsockImpl twilsockImpl = (TwilsockImpl) c15031.L$0;
            try {
                ResultKt.throwOnFailure(objAwaitResponse);
                twilsockRequestCreateUpstreamRequest = twilsockRequest;
                this = twilsockImpl;
            } catch (Throwable th3) {
                th = th3;
                twilsockRequestCreateUpstreamRequest = twilsockRequest;
                this = twilsockImpl;
                Result.Companion companion3 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM7411constructorimpl = Result.m7411constructorimpl((TwilsockReplyMessage) objAwaitResponse);
        if (Result.m7414exceptionOrNullimpl(objM7411constructorimpl) instanceof CancellationException) {
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "the request " + twilsockRequestCreateUpstreamRequest.getMessage().getRequestId() + " has been cancelled by the user", (Throwable) null, 2, (Object) null);
            TwilsockRequest.cancel$default(twilsockRequestCreateUpstreamRequest, null, 1, null);
        }
        ResultKt.throwOnFailure(objM7411constructorimpl);
        TwilsockReplyMessage twilsockReplyMessage = (TwilsockReplyMessage) objM7411constructorimpl;
        return new HttpResponse(twilsockReplyMessage.getReplyHeaders().getHttpStatus().getCode(), twilsockReplyMessage.getReplyHeaders().getHttpStatus().getStatus(), twilsockReplyMessage.getRawHeaders(), MultiMapKt.toMultiMap(twilsockReplyMessage.getReplyHeaders().getHttpHeaders()), twilsockReplyMessage.getPayload());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.twilio.twilsock.client.Twilsock
    /* JADX INFO: renamed from: sendRequest-dWUq8MI */
    public Object mo7096sendRequestdWUq8MI(String str, long j, byte[] bArr, Continuation<? super HttpResponse> continuation) {
        C15042 c15042;
        TwilsockRequest twilsockRequestM7106createUpstreamRequest8Mi8wO0;
        Throwable th;
        Object objM7411constructorimpl;
        TwilsockImpl twilsockImpl = this;
        if (continuation instanceof C15042) {
            c15042 = (C15042) continuation;
            int i = c15042.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c15042.label = i - Integer.MIN_VALUE;
            } else {
                c15042 = twilsockImpl.new C15042(continuation);
            }
        } else {
            c15042 = twilsockImpl.new C15042(continuation);
        }
        Object objAwaitResponse = c15042.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c15042.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitResponse);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(twilsockImpl), "sendRequest(raw)", (Throwable) null, 2, (Object) null);
            twilsockRequestM7106createUpstreamRequest8Mi8wO0 = m7106createUpstreamRequest8Mi8wO0(str, j, bArr);
            if (twilsockImpl.stateMachine.getState() == TwilsockState.Connected.INSTANCE) {
                twilsockImpl.send(twilsockRequestM7106createUpstreamRequest8Mi8wO0);
            } else {
                twilsockImpl.stateMachine.transition(new TwilsockEvent.OnSendRequest(twilsockRequestM7106createUpstreamRequest8Mi8wO0));
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                c15042.L$0 = twilsockImpl;
                c15042.L$1 = twilsockRequestM7106createUpstreamRequest8Mi8wO0;
                c15042.label = 1;
                objAwaitResponse = twilsockRequestM7106createUpstreamRequest8Mi8wO0.awaitResponse(c15042);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TwilsockRequest twilsockRequest = (TwilsockRequest) c15042.L$1;
            TwilsockImpl twilsockImpl2 = (TwilsockImpl) c15042.L$0;
            try {
                ResultKt.throwOnFailure(objAwaitResponse);
                twilsockRequestM7106createUpstreamRequest8Mi8wO0 = twilsockRequest;
                twilsockImpl = twilsockImpl2;
            } catch (Throwable th3) {
                th = th3;
                twilsockRequestM7106createUpstreamRequest8Mi8wO0 = twilsockRequest;
                twilsockImpl = twilsockImpl2;
                Result.Companion companion3 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM7411constructorimpl = Result.m7411constructorimpl((TwilsockReplyMessage) objAwaitResponse);
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl instanceof HandledInCppException) {
            twilsockRequestM7106createUpstreamRequest8Mi8wO0.cancel(new ErrorInfo((ErrorReason) null, 0, 0, "Reply has been handled on CPP level", (String) null, 23, (DefaultConstructorMarker) null));
        } else if (thM7414exceptionOrNullimpl instanceof CancellationException) {
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(twilsockImpl), "the request " + twilsockRequestM7106createUpstreamRequest8Mi8wO0.getMessage().getRequestId() + " has been cancelled by the user", (Throwable) null, 2, (Object) null);
            TwilsockRequest.cancel$default(twilsockRequestM7106createUpstreamRequest8Mi8wO0, null, 1, null);
        }
        ResultKt.throwOnFailure(objM7411constructorimpl);
        TwilsockReplyMessage twilsockReplyMessage = (TwilsockReplyMessage) objM7411constructorimpl;
        return new HttpResponse(twilsockReplyMessage.getReplyHeaders().getHttpStatus().getCode(), twilsockReplyMessage.getReplyHeaders().getHttpStatus().getStatus(), twilsockReplyMessage.getRawHeaders(), MultiMapKt.toMultiMap(twilsockReplyMessage.getReplyHeaders().getHttpHeaders()), twilsockReplyMessage.getPayload());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.twilio.twilsock.client.Twilsock
    public Object updateToken(String str, Continuation<? super Unit> continuation) {
        C15051 c15051;
        TwilsockRequest twilsockRequestCreateUpdateTokenRequest;
        Object objAwaitResponse;
        Throwable th;
        Object objM7411constructorimpl;
        if (continuation instanceof C15051) {
            c15051 = (C15051) continuation;
            int i = c15051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c15051.label = i - Integer.MIN_VALUE;
            } else {
                c15051 = new C15051(continuation);
            }
        } else {
            c15051 = new C15051(continuation);
        }
        Object obj = c15051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c15051.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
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
                Result.Companion companion = Result.INSTANCE;
                c15051.L$0 = this;
                c15051.L$1 = twilsockRequestCreateUpdateTokenRequest;
                c15051.label = 1;
                objAwaitResponse = twilsockRequestCreateUpdateTokenRequest.awaitResponse(c15051);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TwilsockRequest twilsockRequest = (TwilsockRequest) c15051.L$1;
            TwilsockImpl twilsockImpl = (TwilsockImpl) c15051.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                twilsockRequestCreateUpdateTokenRequest = twilsockRequest;
                this = twilsockImpl;
                objAwaitResponse = obj;
            } catch (Throwable th3) {
                twilsockRequestCreateUpdateTokenRequest = twilsockRequest;
                this = twilsockImpl;
                th = th3;
                Result.Companion companion3 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM7411constructorimpl = Result.m7411constructorimpl((TwilsockMessage) objAwaitResponse);
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl instanceof TwilioException) {
            if (((TwilioException) thM7414exceptionOrNullimpl).getErrorInfo().getReason() == ErrorReason.TokenUpdatedLocally) {
                TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "token updated locally", (Throwable) null, 2, (Object) null);
                return Unit.INSTANCE;
            }
        } else if (thM7414exceptionOrNullimpl instanceof CancellationException) {
            TwilioLoggerKt.getLogger(this).w("updateToken cancelled", thM7414exceptionOrNullimpl);
            TwilsockRequest.cancel$default(twilsockRequestCreateUpdateTokenRequest, null, 1, null);
        } else if (thM7414exceptionOrNullimpl == null) {
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "token updated remotely", (Throwable) null, 2, (Object) null);
        }
        ResultKt.throwOnFailure(objM7411constructorimpl);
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

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TwilsockImpl.this.observers.remove(observer);
            }
        });
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$notifyObservers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl$notifyObservers$1", f = "Twilsock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTwilsock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$notifyObservers$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,983:1\n1855#2,2:984\n*S KotlinDebug\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$notifyObservers$1\n*L\n602#1:984,2\n*E\n"})
    public static final class C15011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<TwilsockObserver, Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C15011(Function1<? super TwilsockObserver, Unit> function1, Continuation<? super C15011> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockImpl.this.new C15011(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        return BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C15011(block, null), 3, null);
    }

    private final void notifyObserversSync(Function1<? super TwilsockObserver, Unit> block) {
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            block.invoke((TwilsockObserver) it.next());
        }
    }

    @Override // com.twilio.twilsock.client.TwilsockTransportListener
    public void onMessageReceived(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<T> it = this.observers.iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((TwilsockObserver) it.next()).getOnRawDataReceived().invoke(data).booleanValue();
        }
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C15022(null), 3, null);
        if (zBooleanValue) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass3(data, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectWebSocket() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "connectWebSocket", (Throwable) null, 2, (Object) null);
        if (this.websocket != null) {
            throw new IllegalStateException("Check failed.");
        }
        Duration.Companion companion = Duration.INSTANCE;
        TwilsockTransport twilsockTransportInvoke = this.twilsockTransportFactory.invoke(this.coroutineScope, Duration.m8769boximpl(DurationKt.toDuration(60, DurationUnit.SECONDS)), this.authData.getCertificates(), this);
        twilsockTransportInvoke.connect(this.url, this.useProxy);
        this.websocket = twilsockTransportInvoke;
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
    public final TwilsockRequest m7105createInitRequestLRDsOJo(long timeout) {
        InitRegistration initRegistration = new InitRegistration(this.authData.getNotificationProductId(), (String) null, 0, this.initRegistrations, 6, (DefaultConstructorMarker) null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "tweak_key", "TweakKey-2019");
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"client_update", "account_descriptor"});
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
        Duration.Companion companion = Duration.INSTANCE;
        return new TwilsockRequest(coroutineScope, twilsockMessage, DurationKt.toDuration(60, DurationUnit.SECONDS), new C14981(this), null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$createUpdateTokenRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class C14981 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
        C14981(Object obj) {
            super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TwilsockRequest twilsockRequest) {
            invoke2(twilsockRequest);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(TwilsockRequest p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TwilsockImpl) this.receiver).onRequestFinished(p0);
        }
    }

    private final TwilsockRequest createUpstreamRequest(HttpRequest httpRequest) {
        String str;
        UpstreamRequestMessageHeaders upstreamRequestMessageHeaders = new UpstreamRequestMessageHeaders(this.authData.getActiveGrant(), httpRequest);
        TwilsockMessage.Method method = TwilsockMessage.Method.UPSTREAM_REQUEST;
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        JsonObject jsonObject = JsonElementKt.getJsonObject(json.encodeToJsonElement(UpstreamRequestMessageHeaders.INSTANCE.serializer(), upstreamRequestMessageHeaders));
        Set<String> set = httpRequest.getHeaders().get("Content-Type");
        if (set == null || (str = (String) CollectionsKt.first(set)) == null) {
            str = "application/json";
        }
        return new TwilsockRequest(this.coroutineScope, new TwilsockMessage(null, method, null, jsonObject, str, httpRequest.getPayload(), null, 69, null), httpRequest.m7132getTimeoutUwyO8pc(), new C14991(this), null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$createUpstreamRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class C14991 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
        C14991(Object obj) {
            super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TwilsockRequest twilsockRequest) {
            invoke2(twilsockRequest);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(TwilsockRequest p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TwilsockImpl) this.receiver).onRequestFinished(p0);
        }
    }

    /* JADX INFO: renamed from: createUpstreamRequest-8Mi8wO0, reason: not valid java name */
    private final TwilsockRequest m7106createUpstreamRequest8Mi8wO0(String requestId, long timeout, byte[] request) {
        return new TwilsockRequest(this.coroutineScope, new TwilsockMessage(requestId, TwilsockMessage.Method.UPSTREAM_REQUEST, null, null, null, null, request, 60, null), timeout, new C15002(this), null);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockImpl$createUpstreamRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Twilsock.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class C15002 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
        C15002(Object obj) {
            super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TwilsockRequest twilsockRequest) {
            invoke2(twilsockRequest);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(TwilsockRequest p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TwilsockImpl) this.receiver).onRequestFinished(p0);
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
    static final class C15022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15022(Continuation<? super C15022> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockImpl.this.new C15022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockImpl.this.new AnonymousClass3(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        Object objM7411constructorimpl;
        Intrinsics.checkNotNullParameter(data, "data");
        String strDecodeToString = StringsKt.decodeToString(data);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(TwilsockMessageKt.parse(TwilsockMessage.INSTANCE, strDecodeToString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl != null) {
            TwilioLoggerKt.getLogger(this).w("Error parsing incoming message: " + strDecodeToString, thM7414exceptionOrNullimpl);
            this.stateMachine.transition(new TwilsockEvent.OnFatalError(new ErrorInfo(ErrorReason.CannotParse, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null)));
            return;
        }
        TwilsockMessage twilsockMessage = (TwilsockMessage) objM7411constructorimpl;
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
            HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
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
                BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new TwilsockImpl$handleReplyMessage$$inlined$notifyObservers$1(this, null), 3, null);
            }
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getUnauthorized())) {
                this.stateMachine.transition(new TwilsockEvent.OnFatalError(errorInfo));
                return;
            }
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion.getTooManyRequests())) {
                BackoffPolicy backoffPolicy = message.getReplyPayload().getBackoffPolicy();
                int iNextInt = Random.INSTANCE.nextInt(backoffPolicy.getReconnectMinMilliseconds(), backoffPolicy.getReconnectMaxMilliseconds());
                StateMachine<TwilsockState, TwilsockEvent, SideEffect> stateMachine = this.stateMachine;
                Duration.Companion companion2 = Duration.INSTANCE;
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
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new TwilsockImpl$handleCloseMessage$$inlined$notifyObservers$1(this, null), 3, null);
        } else if (code == 401) {
            errorInfo = ErrorInfo.copy$default(errorInfo, ErrorReason.Unauthorized, 0, 0, null, null, 30, null);
        }
        this.stateMachine.transition(new TwilsockEvent.OnFatalError(errorInfo));
    }

    private final void handleClientUpdateMessage(TwilsockClientUpdateMessage message) {
        sendReply$default(this, message, Status.INSTANCE.getOk(), null, 2, null);
        if (Intrinsics.areEqual(message.getClientUpdateType(), "token_about_to_expire")) {
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new TwilsockImpl$handleClientUpdateMessage$$inlined$notifyObservers$1(this, null), 3, null);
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
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new TwilsockImpl$handleNotificationMessage$$inlined$notifyObservers$1(this, null, message), 3, null);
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
