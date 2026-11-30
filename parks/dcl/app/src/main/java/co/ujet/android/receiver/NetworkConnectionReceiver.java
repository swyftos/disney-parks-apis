package co.ujet.android.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import co.ujet.android.extensions.ListExtensionsKt;
import co.ujet.android.libs.logger.Logger;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/receiver/NetworkConnectionReceiver;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class NetworkConnectionReceiver {
    public ConnectivityManager a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;

    public NetworkConnectionReceiver() {
        this(null, null);
    }

    public NetworkConnectionReceiver(final Function0 function0, final Function0 function1) {
        this.e = LazyKt.lazy(new Function0<NetworkConnectionReceiver$callback$2.AnonymousClass1>() { // from class: co.ujet.android.receiver.NetworkConnectionReceiver$callback$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [co.ujet.android.receiver.NetworkConnectionReceiver$callback$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final NetworkConnectionReceiver networkConnectionReceiver = this.a;
                final Function0 function2 = function1;
                final Function0 function3 = function0;
                return new ConnectivityManager.NetworkCallback() { // from class: co.ujet.android.receiver.NetworkConnectionReceiver$callback$2.1
                    public final ArrayList a = new ArrayList();

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onAvailable(Network network) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(network, "network");
                        ArrayList arrayList = this.a;
                        boolean z2 = true;
                        if (arrayList != null && arrayList.isEmpty()) {
                            z = true;
                            break;
                        }
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = true;
                                break;
                            } else if (Intrinsics.areEqual((Network) it.next(), network)) {
                                z = false;
                                break;
                            }
                        }
                        ListExtensionsKt.a(arrayList, Boolean.valueOf(z), network);
                        NetworkConnectionReceiver networkConnectionReceiver2 = networkConnectionReceiver;
                        if (!networkConnectionReceiver2.c && !this.a.isEmpty()) {
                            z2 = false;
                        }
                        networkConnectionReceiver2.b = z2;
                        if (Build.VERSION.SDK_INT < 31) {
                            ConnectivityManager connectivityManager = networkConnectionReceiver.a;
                            if (connectivityManager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("connectivityManager");
                                connectivityManager = null;
                            }
                            Logger.b("Network is available. Available network count - " + connectivityManager.getAllNetworks().length, new Object[0]);
                        }
                        Function0 function4 = function2;
                        if (function4 != null) {
                            function4.invoke();
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLost(final Network network) {
                        Function0 function4;
                        Intrinsics.checkNotNullParameter(network, "network");
                        networkConnectionReceiver.b();
                        CollectionsKt.removeAll((List) this.a, (Function1) new Function1<Network, Boolean>() { // from class: co.ujet.android.receiver.NetworkConnectionReceiver$callback$2$1$onLost$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(Network network2) {
                                Network activeNetwork = network2;
                                Intrinsics.checkNotNullParameter(activeNetwork, "activeNetwork");
                                return Boolean.valueOf(Intrinsics.areEqual(activeNetwork, network));
                            }
                        });
                        NetworkConnectionReceiver networkConnectionReceiver2 = networkConnectionReceiver;
                        networkConnectionReceiver2.b = networkConnectionReceiver2.c || this.a.isEmpty();
                        Logger.b("Network is lost. No networks available - " + networkConnectionReceiver.b, new Object[0]);
                        if (!networkConnectionReceiver.b || (function4 = function3) == null) {
                            return;
                        }
                        function4.invoke();
                    }
                };
            }
        });
        this.f = LazyKt.lazy(new Function0<NetworkConnectionReceiver$receiver$2.AnonymousClass1>() { // from class: co.ujet.android.receiver.NetworkConnectionReceiver$receiver$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [co.ujet.android.receiver.NetworkConnectionReceiver$receiver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final NetworkConnectionReceiver networkConnectionReceiver = this.a;
                return new BroadcastReceiver() { // from class: co.ujet.android.receiver.NetworkConnectionReceiver$receiver$2.1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        networkConnectionReceiver.c = intent != null ? intent.getBooleanExtra("state", false) : false;
                        Logger.b("Airplane mode enabled - " + networkConnectionReceiver.c, new Object[0]);
                    }
                };
            }
        });
    }

    public final boolean a() {
        if (!this.c) {
            ConnectivityManager connectivityManager = this.a;
            ConnectivityManager connectivityManager2 = null;
            if (connectivityManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectivityManager");
                connectivityManager = null;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null) {
                ConnectivityManager connectivityManager3 = this.a;
                if (connectivityManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connectivityManager");
                } else {
                    connectivityManager2 = connectivityManager3;
                }
                NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null && (networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void b() {
        this.d = true;
    }

    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
        Object systemService = context.getApplicationContext().getSystemService(AnalyticsConstants.CONNECTIVITY);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        this.a = connectivityManager;
        connectivityManager.registerNetworkCallback(networkRequestBuild, (NetworkConnectionReceiver$callback$2.AnonymousClass1) this.e.getValue());
        context.getApplicationContext().registerReceiver((NetworkConnectionReceiver$receiver$2.AnonymousClass1) this.f.getValue(), new IntentFilter("android.intent.action.AIRPLANE_MODE"));
    }

    public final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ConnectivityManager connectivityManager = this.a;
            if (connectivityManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectivityManager");
                connectivityManager = null;
            }
            connectivityManager.unregisterNetworkCallback((NetworkConnectionReceiver$callback$2.AnonymousClass1) this.e.getValue());
            context.getApplicationContext().unregisterReceiver((NetworkConnectionReceiver$receiver$2.AnonymousClass1) this.f.getValue());
        } catch (Exception e) {
            throw new RuntimeException("Failed unregister network connection callback", e);
        }
    }
}
