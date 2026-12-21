package com.twilio.conversations.twilsock;

import com.twilio.twilsock.client.AuthData;
import com.twilio.twilsock.client.ClientMetadata;
import com.twilio.twilsock.client.Twilsock;
import com.twilio.twilsock.client.TwilsockFactoryKt;
import com.twilio.twilsock.client.TwilsockObserver;
import com.twilio.twilsock.util.HttpKt;
import com.twilio.twilsock.util.HttpResponse;
import com.twilio.util.CoroutineContextAndroidKt;
import com.twilio.util.ErrorInfo;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import com.twilio.voice.EventKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: TwilsockWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J,\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u00192\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0005J\u0014\u0010#\u001a\u00020\u00162\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050%J\u000e\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020 J\u0006\u0010(\u001a\u00020\u0016J\t\u0010)\u001a\u00020\u0016H\u0082 J\t\u0010*\u001a\u00020\u0016H\u0082 J\u0011\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0005H\u0082 J\u0011\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020/H\u0082 J\u0011\u00100\u001a\u00020\u00162\u0006\u0010.\u001a\u00020/H\u0082 J\t\u00101\u001a\u00020\u0016H\u0082 J\t\u00102\u001a\u00020\u0016H\u0082 J\u0019\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0082 J\u0019\u00106\u001a\u00020\u00162\u0006\u0010'\u001a\u00020 2\u0006\u00107\u001a\u00020\u0003H\u0082 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u00068"}, d2 = {"Lcom/twilio/conversations/twilsock/TwilsockWrapper;", "", "nativeId", "", EventKeys.URL, "", "useProxy", "", "authData", "Lcom/twilio/twilsock/client/AuthData;", "clientMetadata", "Lcom/twilio/twilsock/client/ClientMetadata;", "<init>", "(ILjava/lang/String;ZLcom/twilio/twilsock/client/AuthData;Lcom/twilio/twilsock/client/ClientMetadata;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "twilsock", "Lcom/twilio/twilsock/client/Twilsock;", "getTwilsock", "()Lcom/twilio/twilsock/client/Twilsock;", "createTwilsock", "connect", "", "disconnect", "sendRequest", "Lcom/twilio/conversations/twilsock/JniFuture;", "Lcom/twilio/twilsock/util/HttpResponse;", "jniFutureId", "requestId", "timeout", "", "request", "", "updateToken", "newToken", "populateInitRegistrations", "messageTypes", "", "handleMessageReceived", EventKeys.DATA, "close", "notifyConnecting", "notifyConnected", "notifyDisconnected", "reason", "notifyFatalError", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "notifyNonFatalError", "notifyTokenAboutToExpire", "notifyTokenExpired", "notifyTargetedMessageReceived", "messageType", "message", "notifyRawDataReceived", "len", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TwilsockWrapper {
    private final AuthData authData;
    private final ClientMetadata clientMetadata;
    private final CoroutineScope coroutineScope;
    private final int nativeId;
    private final Twilsock twilsock;
    private final String url;
    private final boolean useProxy;

    private final native void notifyConnected();

    private final native void notifyConnecting();

    private final native void notifyDisconnected(String reason);

    private final native void notifyFatalError(ErrorInfo errorInfo);

    private final native void notifyNonFatalError(ErrorInfo errorInfo);

    private final native void notifyRawDataReceived(byte[] data, int len);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void notifyTargetedMessageReceived(String messageType, String message);

    private final native void notifyTokenAboutToExpire();

    private final native void notifyTokenExpired();

    public TwilsockWrapper(int i, String str, boolean z, AuthData authData, ClientMetadata clientMetadata) {
        Intrinsics.checkNotNullParameter(str, EventKeys.URL);
        Intrinsics.checkNotNullParameter(authData, "authData");
        Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
        this.nativeId = i;
        this.url = str;
        this.useProxy = z;
        this.authData = authData;
        this.clientMetadata = clientMetadata;
        try {
            CoroutineDispatcher coroutineDispatcherNewSingleThreadCoroutineContext = CoroutineContextAndroidKt.newSingleThreadCoroutineContext("TwilsockWrapper[" + i + ']');
            this.coroutineScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcherNewSingleThreadCoroutineContext.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
            this.twilsock = (Twilsock) BuildersKt.runBlocking(coroutineDispatcherNewSingleThreadCoroutineContext, new AnonymousClass1(null));
        } catch (Throwable th) {
            TwilioLoggerKt.getLogger(this).e("Fatal error while constructing TwilsockWrapper", th);
            throw th;
        }
    }

    public final Twilsock getTwilsock() {
        return this.twilsock;
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.TwilsockWrapper$1, reason: invalid class name */
    /* JADX INFO: compiled from: TwilsockWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/twilio/twilsock/client/Twilsock;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$1", f = "TwilsockWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Twilsock>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockWrapper.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Twilsock> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return TwilsockWrapper.this.createTwilsock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Twilsock createTwilsock() {
        Twilsock twilsockTwilsockFactory = TwilsockFactoryKt.TwilsockFactory(this.url, (224 & 2) != 0 ? false : this.useProxy, this.authData, (224 & 8) != 0 ? new ClientMetadata((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 8191, (DefaultConstructorMarker) null) : this.clientMetadata, (224 & 16) != 0 ? CoroutineScopeKt.CoroutineScope(CoroutineContextAndroidKt.newSingleThreadCoroutineContext("TwilsockCoroutineContext").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : this.coroutineScope, (224 & 32) != 0 ? null : null, (224 & 64) != 0 ? null : null, (224 & 128) != 0 ? null : null);
        twilsockTwilsockFactory.addObserver(new Function1() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8(this.f$0, (TwilsockObserver) obj);
            }
        });
        return twilsockTwilsockFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8(final TwilsockWrapper twilsockWrapper, TwilsockObserver twilsockObserver) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$addObserver");
        twilsockObserver.setOnConnecting(new Function0() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda0
            public final Object invoke() {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$0(this.f$0);
            }
        });
        twilsockObserver.setOnConnected(new Function0() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda1
            public final Object invoke() {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$1(this.f$0);
            }
        });
        twilsockObserver.setOnDisconnected(new Function1() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$2(this.f$0, (String) obj);
            }
        });
        twilsockObserver.setOnMessageReceived(new TwilsockWrapper$createTwilsock$1$1$4(twilsockWrapper));
        twilsockObserver.setOnNonFatalError(new Function1() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$3(this.f$0, (ErrorInfo) obj);
            }
        });
        twilsockObserver.setOnFatalError(new Function1() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$4(this.f$0, (ErrorInfo) obj);
            }
        });
        twilsockObserver.setOnTokenAboutToExpire(new Function0() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda5
            public final Object invoke() {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$5(this.f$0);
            }
        });
        twilsockObserver.setOnTokenExpired(new Function0() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda6
            public final Object invoke() {
                return TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$6(this.f$0);
            }
        });
        twilsockObserver.setOnRawDataReceived(new Function1() { // from class: com.twilio.conversations.twilsock.TwilsockWrapper$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TwilsockWrapper.createTwilsock$lambda$9$lambda$8$lambda$7(this.f$0, (byte[]) obj));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$0(TwilsockWrapper twilsockWrapper) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        twilsockWrapper.notifyConnecting();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$1(TwilsockWrapper twilsockWrapper) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        twilsockWrapper.notifyConnected();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$2(TwilsockWrapper twilsockWrapper, String str) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        twilsockWrapper.notifyDisconnected(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$3(TwilsockWrapper twilsockWrapper, ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        Intrinsics.checkNotNullParameter(errorInfo, "it");
        twilsockWrapper.notifyNonFatalError(errorInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$4(TwilsockWrapper twilsockWrapper, ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        Intrinsics.checkNotNullParameter(errorInfo, "it");
        twilsockWrapper.notifyFatalError(errorInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$5(TwilsockWrapper twilsockWrapper) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        twilsockWrapper.notifyTokenAboutToExpire();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTwilsock$lambda$9$lambda$8$lambda$6(TwilsockWrapper twilsockWrapper) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        twilsockWrapper.notifyTokenExpired();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createTwilsock$lambda$9$lambda$8$lambda$7(TwilsockWrapper twilsockWrapper, byte[] bArr) {
        Intrinsics.checkNotNullParameter(twilsockWrapper, "this$0");
        Intrinsics.checkNotNullParameter(bArr, "it");
        twilsockWrapper.notifyRawDataReceived(bArr, bArr.length);
        return true;
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.TwilsockWrapper$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TwilsockWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$connect$1", f = "TwilsockWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C01991(Continuation<? super C01991> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockWrapper.this.new C01991(continuation);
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
            TwilsockWrapper.this.getTwilsock().connect();
            return Unit.INSTANCE;
        }
    }

    public final void connect() {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C01991(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.TwilsockWrapper$disconnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TwilsockWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$disconnect$1", f = "TwilsockWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C02001(Continuation<? super C02001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockWrapper.this.new C02001(continuation);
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
            TwilsockWrapper.this.getTwilsock().disconnect();
            return Unit.INSTANCE;
        }
    }

    public final void disconnect() {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C02001(null), 3, (Object) null);
    }

    public final JniFuture<HttpResponse> sendRequest(int jniFutureId, String requestId, long timeout, byte[] request) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        return new JniFuture<>(this.coroutineScope, jniFutureId, BuildersKt.async$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockWrapper$sendRequest$deferred$1(this, requestId, timeout > 0 ? DurationKt.toDuration(timeout, DurationUnit.MILLISECONDS) : HttpKt.getKDefaultRequestTimeout(), request, null), 3, (Object) null));
    }

    public final JniFuture<Unit> updateToken(int jniFutureId, String newToken) {
        Intrinsics.checkNotNullParameter(newToken, "newToken");
        return new JniFuture<>(this.coroutineScope, jniFutureId, BuildersKt.async$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new TwilsockWrapper$updateToken$deferred$1(this, newToken, null), 3, (Object) null));
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.TwilsockWrapper$populateInitRegistrations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TwilsockWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$populateInitRegistrations$1", f = "TwilsockWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<String> $messageTypes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02021(Set<String> set, Continuation<? super C02021> continuation) {
            super(2, continuation);
            this.$messageTypes = set;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockWrapper.this.new C02021(this.$messageTypes, continuation);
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
            TwilsockWrapper.this.getTwilsock().populateInitRegistrations(this.$messageTypes);
            return Unit.INSTANCE;
        }
    }

    public final void populateInitRegistrations(Set<String> messageTypes) {
        Intrinsics.checkNotNullParameter(messageTypes, "messageTypes");
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C02021(messageTypes, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.TwilsockWrapper$handleMessageReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TwilsockWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$handleMessageReceived$1", f = "TwilsockWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02011(byte[] bArr, Continuation<? super C02011> continuation) {
            super(2, continuation);
            this.$data = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockWrapper.this.new C02011(this.$data, continuation);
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
            TwilsockWrapper.this.getTwilsock().handleMessageReceived(this.$data);
            return Unit.INSTANCE;
        }
    }

    public final void handleMessageReceived(byte[] data) {
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C02011(data, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.twilio.conversations.twilsock.TwilsockWrapper$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TwilsockWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$close$1", f = "TwilsockWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C01981(Continuation<? super C01981> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TwilsockWrapper.this.new C01981(continuation);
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
            TwilsockWrapper.this.getTwilsock().disconnect();
            return Unit.INSTANCE;
        }
    }

    public final void close() {
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "close", (Throwable) null, 2, (Object) null);
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C01981(null), 3, (Object) null);
    }
}
