package com.disney.id.android;

import U3.C1869d;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: com.disney.id.android.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0003\u0012\f\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0018\u0010%\u001a\u00060#R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R$\u00106\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R&\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060;0:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/disney/id/android/y;", "Lcom/disney/id/android/h;", "<init>", "()V", "Lza/G;", "k", "Lcom/disney/id/android/h$a;", "listener", "c", "(Lcom/disney/id/android/h$a;)V", "e", "", "b", "()Z", "", "d", "()Ljava/lang/String;", "Landroid/content/Context;", "a", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "appContext", "LX3/a;", "LX3/a;", "m", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Lcom/disney/id/android/y$c;", "Lcom/disney/id/android/y$c;", "networkCallback", "Landroid/os/HandlerThread;", "Landroid/os/HandlerThread;", "connectivityThread", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "connectivityHandler", "Ljava/lang/Runnable;", "g", "Ljava/lang/Runnable;", "connectivityRunner", "Ljava/util/HashSet;", "Landroid/net/Network;", "Lkotlin/collections/HashSet;", "h", "Ljava/util/HashSet;", "availableNetworks", "i", "Z", "lastBroadcastWasConnected", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/WeakReference;", "j", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getListeners$OneID_release", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2560y implements InterfaceC2539h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f26075l = C2560y.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Context appContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c networkCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final HandlerThread connectivityThread;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Handler connectivityHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Runnable connectivityRunner;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final HashSet<Network> availableNetworks;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean lastBroadcastWasConnected;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<WeakReference<InterfaceC2539h.a>> listeners;

    /* JADX INFO: renamed from: com.disney.id.android.y$b */
    /* JADX INFO: compiled from: Connectivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/y$b;", "Landroid/os/Handler;", "Landroid/os/Looper;", "looper", "<init>", "(Lcom/disney/id/android/y;Landroid/os/Looper;)V", "Landroid/os/Message;", "msg", "Lza/G;", "handleMessage", "(Landroid/os/Message;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2560y f26086a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2560y c2560y, Looper looper) {
            super(looper);
            C4448t.f(looper, "looper");
            this.f26086a = c2560y;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            C4448t.f(msg, "msg");
            int i10 = msg.what;
            if (i10 == 1) {
                HashSet hashSet = this.f26086a.availableNetworks;
                Object obj = msg.obj;
                C4448t.d(obj, "null cannot be cast to non-null type android.net.Network");
                hashSet.add((Network) obj);
                X3.a aVarM = this.f26086a.m();
                String TAG = C2560y.f26075l;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.a(aVarM, TAG, "Network added // " + msg.obj, null, 4, null);
            } else {
                if (i10 != 2) {
                    super.handleMessage(msg);
                    return;
                }
                HashSet hashSet2 = this.f26086a.availableNetworks;
                Object obj2 = msg.obj;
                C4448t.d(obj2, "null cannot be cast to non-null type android.net.Network");
                hashSet2.remove((Network) obj2);
                X3.a aVarM2 = this.f26086a.m();
                String TAG2 = C2560y.f26075l;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarM2, TAG2, "Network removed // " + msg.obj, null, 4, null);
            }
            removeCallbacks(this.f26086a.connectivityRunner);
            postDelayed(this.f26086a.connectivityRunner, 150L);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.y$c */
    /* JADX INFO: compiled from: Connectivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/id/android/y$c;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "(Lcom/disney/id/android/y;)V", "Landroid/net/Network;", "network", "Lza/G;", "onLost", "(Landroid/net/Network;)V", "onAvailable", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class c extends ConnectivityManager.NetworkCallback {
        public c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            C4448t.f(network, "network");
            Message.obtain(C2560y.this.connectivityHandler, 1, network).sendToTarget();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            C4448t.f(network, "network");
            Message.obtain(C2560y.this.connectivityHandler, 2, network).sendToTarget();
        }
    }

    public C2560y() {
        NetworkCapabilities networkCapabilities;
        c cVar = new c();
        this.networkCallback = cVar;
        this.availableNetworks = new HashSet<>();
        this.listeners = new CopyOnWriteArrayList<>();
        C1869d.a().A(this);
        HandlerThread handlerThread = new HandlerThread("OneID Connectivity Monitor");
        this.connectivityThread = handlerThread;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        C4448t.e(looper, "connectivityThread.looper");
        this.connectivityHandler = new b(this, looper);
        this.connectivityRunner = new Runnable() { // from class: com.disney.id.android.x
            @Override // java.lang.Runnable
            public final void run() {
                C2560y.f(this.f26073a);
            }
        };
        Object systemService = l().getSystemService("connectivity");
        C4448t.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        this.connectivityManager = connectivityManager;
        NetworkRequest.Builder builderAddCapability = new NetworkRequest.Builder().addCapability(12).addCapability(13);
        builderAddCapability.addCapability(16);
        builderAddCapability.addCapability(19).addCapability(21);
        connectivityManager.registerNetworkCallback(builderAddCapability.build(), cVar);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            this.lastBroadcastWasConnected = activeNetworkInfo.isConnected();
        }
        if (this.lastBroadcastWasConnected) {
            try {
                networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            } catch (Exception e10) {
                X3.a aVarM = m();
                String TAG = f26075l;
                C4448t.e(TAG, "TAG");
                aVarM.c(TAG, "Unexpected exception attempting to retrieve network capabilities", e10);
                networkCapabilities = null;
            }
            if (networkCapabilities != null) {
                boolean z10 = false;
                boolean z11 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(13) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(17);
                this.lastBroadcastWasConnected = z11;
                if (z11) {
                    if (networkCapabilities.hasCapability(19) && networkCapabilities.hasCapability(21)) {
                        z10 = true;
                    }
                    this.lastBroadcastWasConnected = z10;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C2560y this$0) {
        C4448t.f(this$0, "this$0");
        this$0.k();
    }

    private final void k() {
        boolean zB = b();
        boolean z10 = zB && !this.lastBroadcastWasConnected;
        boolean z11 = !zB && this.lastBroadcastWasConnected;
        if (!z10 && !z11) {
            X3.a aVarM = m();
            String TAG = f26075l;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarM, TAG, "Not sending any state, returning", null, 4, null);
            return;
        }
        Iterator<WeakReference<InterfaceC2539h.a>> it = this.listeners.iterator();
        C4448t.e(it, "listeners.iterator()");
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            WeakReference<InterfaceC2539h.a> listenerWeakRef = it.next();
            InterfaceC2539h.a aVar = listenerWeakRef.get();
            if (aVar == null) {
                aVar = null;
            } else if (z11) {
                X3.a aVarM2 = m();
                String TAG2 = f26075l;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.a(aVarM2, TAG2, "Sending disconnected to " + aVar, null, 4, null);
                aVar.b();
                this.lastBroadcastWasConnected = false;
            } else if (z10) {
                X3.a aVarM3 = m();
                String TAG3 = f26075l;
                C4448t.e(TAG3, "TAG");
                X3.a.C0149a.a(aVarM3, TAG3, "Sending connected to " + aVar, null, 4, null);
                aVar.a();
                this.lastBroadcastWasConnected = true;
            }
            if (aVar == null) {
                X3.a aVarM4 = m();
                String TAG4 = f26075l;
                C4448t.e(TAG4, "TAG");
                X3.a.C0149a.a(aVarM4, TAG4, "Removing listener // " + listenerWeakRef, null, 4, null);
                C4448t.e(listenerWeakRef, "listenerWeakRef");
                arrayList.add(listenerWeakRef);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.listeners.removeAll(arrayList);
    }

    @Override // com.disney.id.android.InterfaceC2539h
    public boolean b() {
        boolean z10;
        HashSet<Network> hashSet = this.availableNetworks;
        if (hashSet != null && hashSet.isEmpty()) {
            return false;
        }
        Iterator<T> it = hashSet.iterator();
        while (it.hasNext()) {
            NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities((Network) it.next());
            if (networkCapabilities != null) {
                z10 = !networkCapabilities.hasCapability(17);
            } else {
                z10 = !this.availableNetworks.isEmpty();
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.id.android.InterfaceC2539h
    public void c(InterfaceC2539h.a listener) {
        C4448t.f(listener, "listener");
        this.listeners.add(new WeakReference<>(listener));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    @Override // com.disney.id.android.InterfaceC2539h
    public String d() {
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
        } else if (networkCapabilities.hasTransport(3)) {
            lowerCase = "ethernet";
        } else {
            lowerCase = "none";
        }
        if (C4448t.a(lowerCase, "none")) {
            LinkProperties linkProperties = this.connectivityManager.getLinkProperties(activeNetwork);
            if (linkProperties == null || (interfaceName = linkProperties.getInterfaceName()) == null) {
                lowerCase = "unknown";
            } else {
                Locale ROOT = Locale.ROOT;
                C4448t.e(ROOT, "ROOT");
                lowerCase = interfaceName.toLowerCase(ROOT);
                C4448t.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
        }
        if (b()) {
            return lowerCase;
        }
        return ((Object) lowerCase) + " (disconnected)";
    }

    @Override // com.disney.id.android.InterfaceC2539h
    public void e(InterfaceC2539h.a listener) {
        C4448t.f(listener, "listener");
        Iterator<WeakReference<InterfaceC2539h.a>> it = this.listeners.iterator();
        C4448t.e(it, "listeners.iterator()");
        while (it.hasNext()) {
            WeakReference<InterfaceC2539h.a> next = it.next();
            if (C4448t.a(listener, next.get())) {
                this.listeners.remove(next);
                return;
            }
        }
    }

    public final Context l() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        C4448t.w("appContext");
        return null;
    }

    public final X3.a m() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }
}
