package com.disney.id.android;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 >2\u00020\u0001:\u0003>?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u00060\"R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020/0.j\b\u0012\u0004\u0012\u00020/`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R&\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000609088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/disney/id/android/OneIDConnectivity;", "Lcom/disney/id/android/Connectivity;", "<init>", "()V", "", "communicateConnectionState", "Lcom/disney/id/android/Connectivity$Listener;", "listener", "addListener", "(Lcom/disney/id/android/Connectivity$Listener;)V", "removeListener", "", "isConnected", "()Z", "", "networkType", "()Ljava/lang/String;", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager;", "Lcom/disney/id/android/OneIDConnectivity$OneIDNetworkCallback;", "networkCallback", "Lcom/disney/id/android/OneIDConnectivity$OneIDNetworkCallback;", "Landroid/os/HandlerThread;", "connectivityThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "connectivityHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "connectivityRunner", "Ljava/lang/Runnable;", "Ljava/util/HashSet;", "Landroid/net/Network;", "Lkotlin/collections/HashSet;", "availableNetworks", "Ljava/util/HashSet;", "", "countNetworks", "I", "lastBroadcastWasConnected", "Z", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/WeakReference;", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getListeners$OneID_release", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "Companion", "ConnectivityHandler", "OneIDNetworkCallback", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OneIDConnectivity implements Connectivity {
    private static final String TAG = OneIDConnectivity.class.getSimpleName();
    private static ConnectivityManager.NetworkCallback networkCallbackHolder;

    @Inject
    public Context appContext;
    private final HashSet<Network> availableNetworks;
    private final Handler connectivityHandler;
    private final ConnectivityManager connectivityManager;
    private final Runnable connectivityRunner;
    private final HandlerThread connectivityThread;
    private int countNetworks;
    private boolean lastBroadcastWasConnected;
    private final CopyOnWriteArrayList<WeakReference<Connectivity.Listener>> listeners;

    @Inject
    public Logger logger;
    private final OneIDNetworkCallback networkCallback;

    public OneIDConnectivity() {
        NetworkCapabilities networkCapabilities;
        OneIDNetworkCallback oneIDNetworkCallback = new OneIDNetworkCallback();
        this.networkCallback = oneIDNetworkCallback;
        this.availableNetworks = new HashSet<>();
        this.listeners = new CopyOnWriteArrayList<>();
        OneIDDagger.getComponent().inject(this);
        HandlerThread handlerThread = new HandlerThread("OneID Connectivity Monitor");
        this.connectivityThread = handlerThread;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.connectivityHandler = new ConnectivityHandler(this, looper);
        this.connectivityRunner = new Runnable() { // from class: com.disney.id.android.OneIDConnectivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OneIDConnectivity._init_$lambda$0(this.f$0);
            }
        };
        Object systemService = getAppContext$OneID_release().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        this.connectivityManager = connectivityManager;
        NetworkRequest.Builder builderAddCapability = new NetworkRequest.Builder().addCapability(12).addCapability(13);
        builderAddCapability.addCapability(16);
        builderAddCapability.addCapability(19).addCapability(21);
        ConnectivityManager.NetworkCallback networkCallback = networkCallbackHolder;
        if (networkCallback != null) {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        }
        connectivityManager.registerNetworkCallback(builderAddCapability.build(), oneIDNetworkCallback);
        networkCallbackHolder = oneIDNetworkCallback;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            this.lastBroadcastWasConnected = activeNetworkInfo.isConnected();
        }
        if (this.lastBroadcastWasConnected) {
            try {
                networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            } catch (Exception e) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger$OneID_release.e(str, "Unexpected exception attempting to retrieve network capabilities", e);
                networkCapabilities = null;
            }
            if (networkCapabilities != null) {
                boolean z = false;
                boolean z2 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(13) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(17);
                this.lastBroadcastWasConnected = z2;
                if (z2) {
                    if (networkCapabilities.hasCapability(19) && networkCapabilities.hasCapability(21)) {
                        z = true;
                    }
                    this.lastBroadcastWasConnected = z;
                }
            }
        }
    }

    public final Context getAppContext$OneID_release() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appContext");
        return null;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(OneIDConnectivity oneIDConnectivity) {
        Intrinsics.checkNotNullParameter(oneIDConnectivity, "this$0");
        oneIDConnectivity.communicateConnectionState();
    }

    @Override // com.disney.id.android.Connectivity
    public void addListener(Connectivity.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(new WeakReference<>(listener));
    }

    @Override // com.disney.id.android.Connectivity
    public void removeListener(Connectivity.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<WeakReference<Connectivity.Listener>> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<Connectivity.Listener> next = it.next();
            if (Intrinsics.areEqual(listener, next.get())) {
                this.listeners.remove(next);
                return;
            }
        }
    }

    @Override // com.disney.id.android.Connectivity
    public boolean isConnected() {
        try {
            Iterator<Network> it = this.availableNetworks.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Network next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(next);
                if (networkCapabilities != null && !networkCapabilities.hasCapability(17)) {
                    return true;
                }
            }
            return !this.availableNetworks.isEmpty();
        } catch (Exception e) {
            String message = e.getMessage();
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger$OneID_release.e(str, "Unexpected exception attempting to iterate availableNetworks // " + message, e);
            return this.countNetworks > 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // com.disney.id.android.Connectivity
    public String networkType() {
        String lowerCase;
        String interfaceName;
        Network activeNetwork = this.connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return "none";
        }
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            lowerCase = "none";
        } else if (networkCapabilities.hasTransport(1)) {
            lowerCase = "wifi";
        } else if (networkCapabilities.hasTransport(0)) {
            lowerCase = "cellular";
        } else if (!networkCapabilities.hasTransport(3)) {
            lowerCase = "none";
        } else {
            lowerCase = "ethernet";
        }
        if (Intrinsics.areEqual(lowerCase, "none")) {
            LinkProperties linkProperties = this.connectivityManager.getLinkProperties(activeNetwork);
            if (linkProperties == null || (interfaceName = linkProperties.getInterfaceName()) == null) {
                lowerCase = "unknown";
            } else {
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                lowerCase = interfaceName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
        }
        if (isConnected()) {
            return lowerCase;
        }
        return ((Object) lowerCase) + " (disconnected)";
    }

    private final void communicateConnectionState() {
        boolean zIsConnected = isConnected();
        boolean z = zIsConnected && !this.lastBroadcastWasConnected;
        boolean z2 = !zIsConnected && this.lastBroadcastWasConnected;
        if (!z && !z2) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release, str, "Not sending any state, returning", null, 4, null);
            return;
        }
        Iterator<WeakReference<Connectivity.Listener>> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            WeakReference<Connectivity.Listener> next = it.next();
            Connectivity.Listener listener = next.get();
            if (listener == null) {
                listener = null;
            } else if (z2) {
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "Sending disconnected to " + listener, null, 4, null);
                listener.onDisconnected();
                this.lastBroadcastWasConnected = false;
            } else if (z) {
                Logger logger$OneID_release3 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                Logger.DefaultImpls.d$default(logger$OneID_release3, str3, "Sending connected to " + listener, null, 4, null);
                listener.onConnected();
                this.lastBroadcastWasConnected = true;
            }
            if (listener == null) {
                Logger logger$OneID_release4 = getLogger$OneID_release();
                String str4 = TAG;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                Logger.DefaultImpls.d$default(logger$OneID_release4, str4, "Removing listener // " + next, null, 4, null);
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.listeners.removeAll(arrayList);
    }

    /* JADX INFO: compiled from: Connectivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/disney/id/android/OneIDConnectivity$ConnectivityHandler;", "Landroid/os/Handler;", "looper", "Landroid/os/Looper;", "(Lcom/disney/id/android/OneIDConnectivity;Landroid/os/Looper;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class ConnectivityHandler extends Handler {
        final /* synthetic */ OneIDConnectivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectivityHandler(OneIDConnectivity oneIDConnectivity, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.this$0 = oneIDConnectivity;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i == 1) {
                HashSet hashSet = this.this$0.availableNetworks;
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.net.Network");
                hashSet.add((Network) obj);
                this.this$0.countNetworks++;
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDConnectivity.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Network added // " + msg.obj, null, 4, null);
            } else if (i == 2) {
                HashSet hashSet2 = this.this$0.availableNetworks;
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.net.Network");
                hashSet2.remove((Network) obj2);
                this.this$0.countNetworks--;
                Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                String str2 = OneIDConnectivity.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "Network removed // " + msg.obj, null, 4, null);
            } else {
                super.handleMessage(msg);
                return;
            }
            removeCallbacks(this.this$0.connectivityRunner);
            postDelayed(this.this$0.connectivityRunner, 150L);
        }
    }

    /* JADX INFO: compiled from: Connectivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/id/android/OneIDConnectivity$OneIDNetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "(Lcom/disney/id/android/OneIDConnectivity;)V", "onAvailable", "", "network", "Landroid/net/Network;", "onLost", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class OneIDNetworkCallback extends ConnectivityManager.NetworkCallback {
        public OneIDNetworkCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            Message.obtain(OneIDConnectivity.this.connectivityHandler, 2, network).sendToTarget();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            Message.obtain(OneIDConnectivity.this.connectivityHandler, 1, network).sendToTarget();
        }
    }
}
