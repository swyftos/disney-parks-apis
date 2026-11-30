package com.twilio.twilsock.client;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.neovisionaries.ws.client.ProxySettings;
import com.neovisionaries.ws.client.WebSocket;
import com.neovisionaries.ws.client.WebSocketAdapter;
import com.neovisionaries.ws.client.WebSocketError;
import com.neovisionaries.ws.client.WebSocketException;
import com.neovisionaries.ws.client.WebSocketFactory;
import com.neovisionaries.ws.client.WebSocketFrame;
import com.twilio.twilsock.util.ProxyInfo;
import com.twilio.twilsock.util.SslContextKt;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: compiled from: TwilsockTransport.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001(B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\bJ\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J9\u0010\u001e\u001a\u00020\u00152)\b\u0004\u0010\u001f\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150!\u0012\u0006\u0012\u0004\u0018\u00010\u00010 ¢\u0006\u0002\b\"H\u0082\b¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockTransport;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "connectTimeout", "Lkotlin/time/Duration;", "certificates", "", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/twilio/twilsock/client/TwilsockTransportListener;", "(Lkotlinx/coroutines/CoroutineScope;JLjava/util/List;Lcom/twilio/twilsock/client/TwilsockTransportListener;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "mState", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/twilio/twilsock/client/TwilsockTransport$State;", "kotlin.jvm.PlatformType", "webSocket", "Lcom/neovisionaries/ws/client/WebSocket;", "webSocketFactory", "Lcom/neovisionaries/ws/client/WebSocketFactory;", "connect", "", "url", "useProxy", "", "disconnect", "reason", "doDisconnect", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "notifyListener", BlockContactsIQ.ELEMENT, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)V", "sendMessage", "bytes", "", "setupProxy", "State", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsockTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockTransport.kt\ncom/twilio/twilsock/client/TwilsockTransport\n+ 2 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n*L\n1#1,166:1\n151#1,4:172\n99#2,5:167\n*S KotlinDebug\n*F\n+ 1 TwilsockTransport.kt\ncom/twilio/twilsock/client/TwilsockTransport\n*L\n125#1:172,4\n112#1:167,5\n*E\n"})
public final class TwilsockTransport {
    private final CoroutineScope coroutineScope;
    private final TwilsockTransportListener listener;
    private final AtomicReference<State> mState;
    private WebSocket webSocket;
    private final WebSocketFactory webSocketFactory;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TwilsockTransport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockTransport$State;", "", "(Ljava/lang/String;I)V", "DISCONNECTED", "CONNECTING", "CONNECTED", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    enum State {
        DISCONNECTED,
        CONNECTING,
        CONNECTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ TwilsockTransport(CoroutineScope coroutineScope, long j, List list, TwilsockTransportListener twilsockTransportListener, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, j, list, twilsockTransportListener);
    }

    private TwilsockTransport(CoroutineScope coroutineScope, long j, List<String> certificates, TwilsockTransportListener listener) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(certificates, "certificates");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.coroutineScope = coroutineScope;
        this.listener = listener;
        this.mState = new AtomicReference<>(State.DISCONNECTED);
        WebSocketFactory webSocketFactory = new WebSocketFactory();
        this.webSocketFactory = webSocketFactory;
        webSocketFactory.setConnectionTimeout((int) Duration.m8782getInWholeMillisecondsimpl(j));
        webSocketFactory.setSSLContext(SslContextKt.SslContext(certificates));
        TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "constructed connectionTimeout: " + webSocketFactory.getConnectionTimeout(), (Throwable) null, 2, (Object) null);
    }

    public static /* synthetic */ void connect$default(TwilsockTransport twilsockTransport, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        twilsockTransport.connect(str, z);
    }

    public final synchronized void connect(String url, boolean useProxy) {
        try {
            Intrinsics.checkNotNullParameter(url, "url");
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "connect: " + url, (Throwable) null, 2, (Object) null);
            if (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.mState, State.DISCONNECTED, State.CONNECTING)) {
                TwilioLogger.w$default(TwilioLoggerKt.getLogger(this), "cannot connect in state" + this.mState.get() + ". Ignored.", (Throwable) null, 2, (Object) null);
                return;
            }
            try {
                setupProxy(useProxy);
                WebSocket webSocketCreateSocket = this.webSocketFactory.createSocket(url);
                webSocketCreateSocket.addExtension("permessage-deflate");
                webSocketCreateSocket.setMissingCloseFrameAllowed(true);
                webSocketCreateSocket.addListener(new WebSocketAdapter() { // from class: com.twilio.twilsock.client.TwilsockTransport$connect$1$1

                    /* JADX INFO: compiled from: TwilsockTransport.kt */
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[WebSocketError.values().length];
                            try {
                                iArr[WebSocketError.HOSTNAME_UNVERIFIED.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[WebSocketError.SSL_HANDSHAKE_ERROR.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // com.neovisionaries.ws.client.WebSocketAdapter, com.neovisionaries.ws.client.WebSocketListener
                    public void onConnected(WebSocket websocket, Map<String, ? extends List<String>> headers) throws Exception {
                        Intrinsics.checkNotNullParameter(websocket, "websocket");
                        super.onConnected(websocket, headers);
                        AtomicReference atomicReference = this.this$0.mState;
                        TwilsockTransport.State state = TwilsockTransport.State.CONNECTED;
                        TwilsockTransport.State state2 = (TwilsockTransport.State) atomicReference.getAndSet(state);
                        TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "Connected: " + state2, (Throwable) null, 2, (Object) null);
                        if (state2 != state) {
                            TwilsockTransport twilsockTransport = this.this$0;
                            BuildersKt__Builders_commonKt.launch$default(twilsockTransport.coroutineScope, null, null, new TwilsockTransport$connect$1$1$onConnected$$inlined$notifyListener$1(twilsockTransport, null), 3, null);
                        }
                    }

                    @Override // com.neovisionaries.ws.client.WebSocketAdapter, com.neovisionaries.ws.client.WebSocketListener
                    public void onConnectError(WebSocket websocket, WebSocketException exception) throws Exception {
                        ErrorInfo errorInfo;
                        Intrinsics.checkNotNullParameter(websocket, "websocket");
                        super.onConnectError(websocket, exception);
                        TwilioLoggerKt.getLogger(this).e("onConnectError: ", exception);
                        WebSocketError error = exception != null ? exception.getError() : null;
                        int i = error == null ? -1 : WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
                        if (i == 1) {
                            errorInfo = new ErrorInfo(ErrorReason.HostnameUnverified, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
                        } else if (i == 2) {
                            errorInfo = new ErrorInfo(ErrorReason.SslHandshakeError, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null);
                        } else {
                            errorInfo = new ErrorInfo(ErrorReason.Unknown, 0, 0, "Failed to connect", (String) null, 22, (DefaultConstructorMarker) null);
                        }
                        this.this$0.doDisconnect(errorInfo);
                    }

                    @Override // com.neovisionaries.ws.client.WebSocketAdapter, com.neovisionaries.ws.client.WebSocketListener
                    public void onDisconnected(WebSocket websocket, WebSocketFrame serverCloseFrame, WebSocketFrame clientCloseFrame, boolean closedByServer) throws Exception {
                        Intrinsics.checkNotNullParameter(websocket, "websocket");
                        super.onDisconnected(websocket, serverCloseFrame, clientCloseFrame, closedByServer);
                        TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "onDisconnected: by server=" + closedByServer + "\nserverCloseFrame: " + serverCloseFrame + "\nclientCloseFrame: " + clientCloseFrame, (Throwable) null, 2, (Object) null);
                        TwilsockTransport twilsockTransport = this.this$0;
                        ErrorReason errorReason = ErrorReason.TransportDisconnected;
                        StringBuilder sb = new StringBuilder();
                        sb.append("onDisconnected: by server=");
                        sb.append(closedByServer);
                        twilsockTransport.doDisconnect(new ErrorInfo(errorReason, 0, 0, sb.toString(), (String) null, 22, (DefaultConstructorMarker) null));
                    }

                    @Override // com.neovisionaries.ws.client.WebSocketAdapter, com.neovisionaries.ws.client.WebSocketListener
                    public void onBinaryMessage(WebSocket websocket, byte[] binary) throws Exception {
                        Intrinsics.checkNotNullParameter(websocket, "websocket");
                        Intrinsics.checkNotNullParameter(binary, "binary");
                        super.onBinaryMessage(websocket, binary);
                        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
                        if (logger.isVerboseEnabled()) {
                            logger.v("onBinaryMessage: " + StringsKt.decodeToString(binary), (Throwable) null);
                        }
                        TwilsockTransport twilsockTransport = this.this$0;
                        BuildersKt__Builders_commonKt.launch$default(twilsockTransport.coroutineScope, null, null, new TwilsockTransport$connect$1$1$onBinaryMessage$$inlined$notifyListener$1(twilsockTransport, null, binary), 3, null);
                    }
                });
                this.webSocket = webSocketCreateSocket;
                Intrinsics.checkNotNull(webSocketCreateSocket);
                webSocketCreateSocket.connectAsynchronously();
            } catch (Throwable th) {
                TwilioLoggerKt.getLogger(this).e("Error in connect: ", th);
                doDisconnect(new ErrorInfo(ErrorReason.Unknown, 0, 0, "Error in connect: " + ExceptionsKt.stackTraceToString(th), (String) null, 22, (DefaultConstructorMarker) null));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void sendMessage(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        WebSocket webSocket = this.webSocket;
        if ((webSocket != null ? webSocket.sendBinary(bytes) : null) == null) {
            throw new IllegalStateException("TwilsockTransport is not ready. Call connect() first");
        }
        TwilioLogger logger = TwilioLoggerKt.getLogger(this);
        if (logger.isVerboseEnabled()) {
            logger.v("sendMessage: " + StringsKt.decodeToString(bytes), (Throwable) null);
        }
    }

    public final void disconnect(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        doDisconnect(new ErrorInfo(ErrorReason.TransportDisconnected, 0, 0, "Disconnect called: " + reason, (String) null, 22, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void doDisconnect(ErrorInfo errorInfo) {
        try {
            AtomicReference<State> atomicReference = this.mState;
            State state = State.DISCONNECTED;
            State andSet = atomicReference.getAndSet(state);
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "doDisconnect(" + errorInfo + "): " + andSet, (Throwable) null, 2, (Object) null);
            if (andSet != state) {
                WebSocket webSocket = this.webSocket;
                if (webSocket != null) {
                    webSocket.disconnect(1000);
                }
                BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new TwilsockTransport$doDisconnect$$inlined$notifyListener$1(this, null, errorInfo), 3, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void setupProxy(boolean useProxy) {
        ProxySettings proxySettings = this.webSocketFactory.getProxySettings();
        proxySettings.reset();
        if (useProxy) {
            ProxyInfo proxyInfo = new ProxyInfo();
            if (proxyInfo.getHost() == null) {
                TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "Proxy info is not set", (Throwable) null, 2, (Object) null);
                return;
            }
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(this), "Using proxy: " + proxyInfo.getHost() + AbstractJsonLexerKt.COLON + proxyInfo.getPort(), (Throwable) null, 2, (Object) null);
            proxySettings.setHost(proxyInfo.getHost()).setPort(proxyInfo.getPort()).setCredentials(proxyInfo.getUser(), proxyInfo.getPassword());
        }
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockTransport$notifyListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: TwilsockTransport.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.client.TwilsockTransport$notifyListener$1", f = "TwilsockTransport.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTwilsockTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockTransport.kt\ncom/twilio/twilsock/client/TwilsockTransport$notifyListener$1\n*L\n1#1,166:1\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<TwilsockTransportListener, Continuation<? super Unit>, Object> $block;
        int label;
        final /* synthetic */ TwilsockTransport this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super TwilsockTransportListener, ? super Continuation<? super Unit>, ? extends Object> function2, TwilsockTransport twilsockTransport, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.this$0 = twilsockTransport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<TwilsockTransportListener, Continuation<? super Unit>, Object> function2 = this.$block;
                TwilsockTransportListener twilsockTransportListener = this.this$0.listener;
                this.label = 1;
                if (function2.invoke(twilsockTransportListener, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$block.invoke(this.this$0.listener, this);
            return Unit.INSTANCE;
        }
    }

    private final void notifyListener(Function2<? super TwilsockTransportListener, ? super Continuation<? super Unit>, ? extends Object> block) {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(block, this, null), 3, null);
    }
}
