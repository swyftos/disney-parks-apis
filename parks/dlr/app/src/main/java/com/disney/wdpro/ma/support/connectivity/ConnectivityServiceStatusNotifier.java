package com.disney.wdpro.ma.support.connectivity;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Message;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.support.connectivity.di.NetworkConnectivityStatusNotifierLifecycle;
import com.disney.wdpro.opp.dine.common.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import gn0.a;
import gn0.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002-,B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;", "Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler$NetworkStatusListener;", "Landroidx/lifecycle/d0;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroid/net/ConnectivityManager;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", OppAnalyticsHelper.STATUS_KEY, OppStringUtils.EMPTY_STRING, "notifyObservers", "(Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;)V", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatusObserver;", "observer", "addConnectivityStatusObserver", "(Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatusObserver;)V", "removeConnectivityStatusObserver", "getCurrentConnectivityStatus", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Network;", "network", "connected", "(Landroid/net/Network;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnected", "unregisterFromNetworkNotifications", "()V", "Landroid/net/ConnectivityManager;", OppStringUtils.EMPTY_STRING, "connectivityStatusObserverList", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler;", "networkNotificationHandler", "Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier$NetworkCallback;", "networkCallback", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier$NetworkCallback;", "connectivityStatus", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", "Lgn0/a;", "connectivityStatusLock", "Lgn0/a;", "Companion", "NetworkCallback", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectivityServiceStatusNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectivityServiceStatusNotifier.kt\ncom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1#2:143\n116#3,11:144\n116#3,11:155\n1869#4,2:166\n*S KotlinDebug\n*F\n+ 1 ConnectivityServiceStatusNotifier.kt\ncom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier\n*L\n70#1:144,11\n74#1:155,11\n79#1:166,2\n*E\n"})
public final class ConnectivityServiceStatusNotifier implements ConnectivityStatusNotifier, NetworkNotificationHandler.NetworkStatusListener, d0 {
    public static final int CONNECTED_TO_INTERNET_MSG = 347640;
    public static final long CONNECTION_STATUS_TIMEOUT = 1300;
    public static final long DELAY_BEFORE_NOTIFYING_NO_CONNECTION = 1000;
    public static final int NO_INTERNET_CONNECTION_MSG = 347639;

    @NotNull
    private final ConnectivityManager connectivityManager;

    @Nullable
    private volatile ConnectivityStatusNotifier.ConnectivityStatus connectivityStatus;

    @NotNull
    private final a connectivityStatusLock;

    @NotNull
    private final List<ConnectivityStatusNotifier.ConnectivityStatusObserver> connectivityStatusObserverList;

    @NotNull
    private final NetworkCallback networkCallback;

    @NotNull
    private final NetworkNotificationHandler networkNotificationHandler;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier$NetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "handler", "Landroid/os/Handler;", "<init>", "(Landroid/os/Handler;)V", "weakHandler", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "availableInternetNetworks", OppStringUtils.EMPTY_STRING, "onAvailable", OppStringUtils.EMPTY_STRING, "network", "Landroid/net/Network;", "onLost", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class NetworkCallback extends ConnectivityManager.NetworkCallback {
        private volatile int availableInternetNetworks;

        @NotNull
        private final WeakReference<Handler> weakHandler;

        public NetworkCallback(@NotNull Handler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.weakHandler = new WeakReference<>(handler);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.availableInternetNetworks++;
            Handler handler = this.weakHandler.get();
            if (handler != null) {
                handler.removeMessages(ConnectivityServiceStatusNotifier.NO_INTERNET_CONNECTION_MSG);
                Message messageObtain = Message.obtain();
                messageObtain.what = ConnectivityServiceStatusNotifier.CONNECTED_TO_INTERNET_MSG;
                messageObtain.obj = network;
                handler.sendMessage(messageObtain);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network network) {
            Handler handler;
            Intrinsics.checkNotNullParameter(network, "network");
            this.availableInternetNetworks--;
            if (this.availableInternetNetworks != 0 || (handler = this.weakHandler.get()) == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = ConnectivityServiceStatusNotifier.NO_INTERNET_CONNECTION_MSG;
            handler.sendMessageDelayed(messageObtain, 1000L);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier$connected$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier", f = "ConnectivityServiceStatusNotifier.kt", i = {0, 0, 0}, l = {148}, m = "connected", n = {"network", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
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
            return ConnectivityServiceStatusNotifier.this.connected(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier$disconnected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier", f = "ConnectivityServiceStatusNotifier.kt", i = {0, 0}, l = {148}, m = "disconnected", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00021 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00021(Continuation<? super C00021> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectivityServiceStatusNotifier.this.disconnected(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier$getCurrentConnectivityStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier", f = "ConnectivityServiceStatusNotifier.kt", i = {}, l = {63}, m = "getCurrentConnectivityStatus", n = {}, s = {}, v = 1)
    static final class C00031 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00031(Continuation<? super C00031> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectivityServiceStatusNotifier.this.getCurrentConnectivityStatus(this);
        }
    }

    @Inject
    public ConnectivityServiceStatusNotifier(@NotNull ConnectivityManager connectivityManager, @NetworkConnectivityStatusNotifierLifecycle @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.connectivityManager = connectivityManager;
        this.connectivityStatusObserverList = new ArrayList();
        NetworkNotificationHandler networkNotificationHandler = new NetworkNotificationHandler(this);
        this.networkNotificationHandler = networkNotificationHandler;
        NetworkCallback networkCallback = new NetworkCallback(networkNotificationHandler);
        this.networkCallback = networkCallback;
        this.connectivityStatusLock = g.b(false, 1, (Object) null);
        uVar.a(this);
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), networkCallback);
    }

    private final void notifyObservers(ConnectivityStatusNotifier.ConnectivityStatus status) {
        Iterator<T> it = this.connectivityStatusObserverList.iterator();
        while (it.hasNext()) {
            ((ConnectivityStatusNotifier.ConnectivityStatusObserver) it.next()).onConnectivityStatusChanged(status);
        }
    }

    @Override // com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier
    public void addConnectivityStatusObserver(@NotNull ConnectivityStatusNotifier.ConnectivityStatusObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.connectivityStatusObserverList) {
            this.connectivityStatusObserverList.add(observer);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.support.connectivity.NetworkNotificationHandler.NetworkStatusListener
    @Nullable
    public Object connected(@NotNull Network network, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        a aVar;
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
            aVar = this.connectivityStatusLock;
            anonymousClass1.L$0 = network;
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
            a aVar2 = (a) anonymousClass1.L$1;
            Network network2 = (Network) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            network = network2;
        }
        try {
            ConnectivityStatusNotifier.ConnectivityStatus.InternetConnectionAvailable internetConnectionAvailable = new ConnectivityStatusNotifier.ConnectivityStatus.InternetConnectionAvailable(network);
            notifyObservers(internetConnectionAvailable);
            this.connectivityStatus = internetConnectionAvailable;
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.support.connectivity.NetworkNotificationHandler.NetworkStatusListener
    @Nullable
    public Object disconnected(@NotNull Continuation<? super Unit> continuation) {
        C00021 c00021;
        a aVar;
        if (continuation instanceof C00021) {
            c00021 = (C00021) continuation;
            int i = c00021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00021.label = i - Integer.MIN_VALUE;
            } else {
                c00021 = new C00021(continuation);
            }
        } else {
            c00021 = new C00021(continuation);
        }
        Object obj = c00021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = this.connectivityStatusLock;
            c00021.L$0 = aVar2;
            c00021.I$0 = 0;
            c00021.label = 1;
            if (aVar2.q((Object) null, c00021) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) c00021.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            ConnectivityStatusNotifier.ConnectivityStatus.NoInternetConnection noInternetConnection = ConnectivityStatusNotifier.ConnectivityStatus.NoInternetConnection.INSTANCE;
            notifyObservers(noInternetConnection);
            this.connectivityStatus = noInternetConnection;
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier
    @Nullable
    public Object getCurrentConnectivityStatus(@NotNull Continuation<? super ConnectivityStatusNotifier.ConnectivityStatus> continuation) {
        C00031 c00031;
        ConnectivityStatusNotifier.ConnectivityStatus connectivityStatus;
        if (continuation instanceof C00031) {
            c00031 = (C00031) continuation;
            int i = c00031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00031.label = i - Integer.MIN_VALUE;
            } else {
                c00031 = new C00031(continuation);
            }
        } else {
            c00031 = new C00031(continuation);
        }
        Object obj = c00031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.connectivityStatus == null) {
                c00031.label = 1;
                if (z0.b(CONNECTION_STATUS_TIMEOUT, c00031) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                connectivityStatus = this.connectivityStatus;
            }
            if (connectivityStatus == null) {
                return ConnectivityStatusNotifier.ConnectivityStatus.Undefined.INSTANCE;
            }
            return connectivityStatus;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        connectivityStatus = this.connectivityStatus;
        if (connectivityStatus == null) {
            return ConnectivityStatusNotifier.ConnectivityStatus.Undefined.INSTANCE;
        }
        return connectivityStatus;
    }

    @Override // com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier
    public void removeConnectivityStatusObserver(@NotNull ConnectivityStatusNotifier.ConnectivityStatusObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.connectivityStatusObserverList) {
            this.connectivityStatusObserverList.remove(observer);
            Unit unit = Unit.INSTANCE;
        }
    }

    @t0(u.a.ON_DESTROY)
    public final void unregisterFromNetworkNotifications() {
        synchronized (this.connectivityStatusObserverList) {
            this.connectivityStatusObserverList.clear();
            Unit unit = Unit.INSTANCE;
        }
        this.connectivityManager.unregisterNetworkCallback(this.networkCallback);
    }
}
