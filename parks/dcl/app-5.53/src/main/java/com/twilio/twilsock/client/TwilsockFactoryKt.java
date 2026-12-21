package com.twilio.twilsock.client;

import com.twilio.twilsock.util.ConnectivityMonitor;
import com.twilio.twilsock.util.ConnectivityMonitorImpl;
import com.twilio.voice.EventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TwilsockFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a¾\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2p\b\u0002\u0010\u0010\u001aj\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0011j\u0004\u0018\u0001`\u001b¨\u0006\u001c"}, d2 = {"TwilsockFactory", "Lcom/twilio/twilsock/client/Twilsock;", EventKeys.URL, "", "useProxy", "", "authData", "Lcom/twilio/twilsock/client/AuthData;", "clientMetadata", "Lcom/twilio/twilsock/client/ClientMetadata;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "continuationTokenStorage", "Lcom/twilio/twilsock/client/ContinuationTokenStorage;", "connectivityMonitor", "Lcom/twilio/twilsock/util/ConnectivityMonitor;", "twilsockTransportFactory", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "Lkotlin/time/Duration;", "connectTimeout", "", "certificates", "Lcom/twilio/twilsock/client/TwilsockTransportListener;", "listener", "Lcom/twilio/twilsock/client/TwilsockTransport;", "Lcom/twilio/twilsock/client/TwilsockTransportFactory;", "twilsock_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class TwilsockFactoryKt {
    public static final Twilsock TwilsockFactory(String str, boolean z, AuthData authData, ClientMetadata clientMetadata, CoroutineScope coroutineScope, ContinuationTokenStorage continuationTokenStorage, ConnectivityMonitor connectivityMonitor, Function4<? super CoroutineScope, ? super Duration, ? super List<String>, ? super TwilsockTransportListener, TwilsockTransport> function4) {
        Intrinsics.checkNotNullParameter(str, EventKeys.URL);
        Intrinsics.checkNotNullParameter(authData, "authData");
        Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        return new TwilsockImpl(coroutineScope, str, z, authData, clientMetadata, continuationTokenStorage == null ? new ContinuationTokenStorageImpl() : continuationTokenStorage, connectivityMonitor == null ? new ConnectivityMonitorImpl(coroutineScope) : connectivityMonitor, function4 == null ? AnonymousClass1.INSTANCE : function4);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockFactoryKt$TwilsockFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: TwilsockFactory.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function4<CoroutineScope, Duration, List<? extends String>, TwilsockTransportListener, TwilsockTransport> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(4, TwilsockTransportKt.class, "TwilsockTransportFactory", "TwilsockTransportFactory-dWUq8MI(Lkotlinx/coroutines/CoroutineScope;JLjava/util/List;Lcom/twilio/twilsock/client/TwilsockTransportListener;)Lcom/twilio/twilsock/client/TwilsockTransport;", 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return m2305invokedWUq8MI((CoroutineScope) obj, ((Duration) obj2).unbox-impl(), (List) obj3, (TwilsockTransportListener) obj4);
        }

        /* JADX INFO: renamed from: invoke-dWUq8MI, reason: not valid java name */
        public final TwilsockTransport m2305invokedWUq8MI(CoroutineScope coroutineScope, long j, List<String> list, TwilsockTransportListener twilsockTransportListener) {
            Intrinsics.checkNotNullParameter(coroutineScope, "p0");
            Intrinsics.checkNotNullParameter(list, "p2");
            Intrinsics.checkNotNullParameter(twilsockTransportListener, "p3");
            return TwilsockTransportKt.m2332TwilsockTransportFactorydWUq8MI(coroutineScope, j, list, twilsockTransportListener);
        }
    }
}
