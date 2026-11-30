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
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 -2\u00020\u0001:\u0003-./B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001aH\u0016J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020\u0016H\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001aH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00060$R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/id/android/OneIDConnectivity;", "Lcom/disney/id/android/Connectivity;", "()V", "appContext", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "availableNetworks", "Ljava/util/HashSet;", "Landroid/net/Network;", "Lkotlin/collections/HashSet;", "connectivityHandler", "Landroid/os/Handler;", "connectivityManager", "Landroid/net/ConnectivityManager;", "connectivityRunner", "Ljava/lang/Runnable;", "connectivityThread", "Landroid/os/HandlerThread;", "lastBroadcastWasConnected", "", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/disney/id/android/Connectivity$Listener;", "getListeners$OneID_release", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "networkCallback", "Lcom/disney/id/android/OneIDConnectivity$OneIDNetworkCallback;", "addListener", "", "listener", "communicateConnectionState", "isConnected", "networkType", "", "removeListener", "Companion", "ConnectivityHandler", "OneIDNetworkCallback", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneIDConnectivity implements Connectivity {
    private static final long CONNECTIVITY_DEBOUNCE_DELAY_MS = 150;
    private static final int MESSAGE_ADD_NETWORK = 1;
    private static final int MESSAGE_REMOVE_NETWORK = 2;
    private static final String NETWORK_NONE = "none";
    private static ConnectivityManager.NetworkCallback networkCallbackHolder;

    @Inject
    public Context appContext;
    private final HashSet<Network> availableNetworks;
    private final Handler connectivityHandler;
    private final ConnectivityManager connectivityManager;
    private final Runnable connectivityRunner;
    private final HandlerThread connectivityThread;
    private boolean lastBroadcastWasConnected;
    private final CopyOnWriteArrayList<WeakReference<Connectivity.Listener>> listeners;

    @Inject
    public Logger logger;
    private final OneIDNetworkCallback networkCallback;
    private static final String TAG = "OneIDConnectivity";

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
                boolean z = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(13) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(17);
                this.lastBroadcastWasConnected = z;
                if (z) {
                    this.lastBroadcastWasConnected = networkCapabilities.hasCapability(19) && networkCapabilities.hasCapability(21);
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

    public final void setAppContext$OneID_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.appContext = context;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final void setLogger$OneID_release(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final CopyOnWriteArrayList<WeakReference<Connectivity.Listener>> getListeners$OneID_release() {
        return this.listeners;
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
        boolean z;
        HashSet<Network> hashSet = this.availableNetworks;
        if ((hashSet instanceof Collection) && hashSet.isEmpty()) {
            return false;
        }
        Iterator<T> it = hashSet.iterator();
        while (it.hasNext()) {
            NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities((Network) it.next());
            if (networkCapabilities != null) {
                z = !networkCapabilities.hasCapability(17);
            } else {
                z = !this.availableNetworks.isEmpty();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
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
                lowerCase = AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
            } else {
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                lowerCase = interfaceName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
        }
        return !isConnected() ? ((Object) lowerCase) + " (disconnected)" : lowerCase;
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
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        this.listeners.removeAll(arrayList2);
    }

    /* JADX INFO: compiled from: Connectivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/disney/id/android/OneIDConnectivity$ConnectivityHandler;", "Landroid/os/Handler;", "looper", "Landroid/os/Looper;", "(Lcom/disney/id/android/OneIDConnectivity;Landroid/os/Looper;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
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
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDConnectivity.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Network added // " + msg.obj, null, 4, null);
            } else if (i == 2) {
                HashSet hashSet2 = this.this$0.availableNetworks;
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.net.Network");
                hashSet2.remove((Network) obj2);
                Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                String str2 = OneIDConnectivity.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "Network removed // " + msg.obj, null, 4, null);
            } else {
                super.handleMessage(msg);
                return;
            }
            removeCallbacks(this.this$0.connectivityRunner);
            postDelayed(this.this$0.connectivityRunner, OneIDConnectivity.CONNECTIVITY_DEBOUNCE_DELAY_MS);
        }
    }

    /* JADX INFO: compiled from: Connectivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/id/android/OneIDConnectivity$OneIDNetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "(Lcom/disney/id/android/OneIDConnectivity;)V", "onAvailable", "", "network", "Landroid/net/Network;", "onLost", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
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
