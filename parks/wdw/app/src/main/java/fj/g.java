package fj;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\b\u0004*\u00013\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R*\u00102\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00104¨\u00066"}, d2 = {"Lfj/g;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "Lgj/e;", "buildInstantiable", "Lfj/c;", "cellularNetworkProvider", "<init>", "(Landroid/content/Context;Lgj/e;Lfj/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "g", "()V", "j", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", "Lfj/d;", "i", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)Lfj/d;", "Lfj/h;", "listener", "k", "(Lfj/h;)V", "a", "Landroid/content/Context;", "b", "Lgj/e;", "c", "Lfj/c;", "Lcj/c;", "d", "Lcj/c;", "logger", "Landroid/net/ConnectivityManager;", "e", "Landroid/net/ConnectivityManager;", "connectivityManager", "Ljava/util/WeakHashMap;", ResidentOffersDataFactory.EMPTY_STRING, "f", "Ljava/util/WeakHashMap;", "listeners", "value", "Lfj/d;", "h", "()Lfj/d;", "l", "(Lfj/d;)V", "connectionType", "fj/g$a", "Lfj/g$a;", "networkCallback", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkInfoProvider.kt\ncom/contentsquare/android/core/system/NetworkInfoProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,163:1\n215#2,2:164\n*S KotlinDebug\n*F\n+ 1 NetworkInfoProvider.kt\ncom/contentsquare/android/core/system/NetworkInfoProvider\n*L\n96#1:164,2\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final gj.e buildInstantiable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final c cellularNetworkProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final WeakHashMap<h, Boolean> listeners;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private d connectionType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final a networkCallback;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"fj/g$a", "Landroid/net/ConnectivityManager$NetworkCallback;", ResidentOffersDataFactory.EMPTY_STRING, "onUnavailable", "()V", "Landroid/net/Network;", "network", "onLost", "(Landroid/net/Network;)V", "onAvailable", "Landroid/net/NetworkCapabilities;", "capabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            NetworkCapabilities networkCapabilities = g.this.connectivityManager.getNetworkCapabilities(network);
            g gVar = g.this;
            gVar.l(networkCapabilities == null ? d.CONNECTIVITY_ERROR : gVar.i(network, networkCapabilities));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            if (capabilities.hasTransport(1) || !g.this.cellularNetworkProvider.getIsListening()) {
                g gVar = g.this;
                gVar.l(gVar.i(network, capabilities));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            g.this.l(d.OFFLINE);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            g.this.l(d.CONNECTIVITY_ERROR);
        }
    }

    public g(Context context, gj.e eVar, c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "buildInstantiable");
        Intrinsics.checkNotNullParameter(cVar, "cellularNetworkProvider");
        this.context = context;
        this.buildInstantiable = eVar;
        this.cellularNetworkProvider = cVar;
        this.logger = new cj.c("NetworkInfoProvider");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.listeners = new WeakHashMap<>();
        this.connectionType = d.CONNECTIVITY_ERROR;
        this.networkCallback = new a();
        cVar.j(new c.a() { // from class: fj.f
            @Override // fj.c.a
            public final void a(d dVar) {
                g.b(this.a, dVar);
            }
        });
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(g gVar, d dVar) {
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "newConnectionType");
        gVar.l(dVar);
    }

    private final synchronized void g() {
        Iterator<Map.Entry<h, Boolean>> it = this.listeners.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d i(Network network, NetworkCapabilities capabilities) {
        if (capabilities.hasTransport(1)) {
            return d.WIFI;
        }
        return capabilities.hasTransport(0) ? this.cellularNetworkProvider.d(network) : d.OFFLINE;
    }

    private final void j() {
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
        try {
            if (this.buildInstantiable.e(24)) {
                this.connectivityManager.registerDefaultNetworkCallback(this.networkCallback);
            } else {
                this.connectivityManager.registerNetworkCallback(networkRequestBuild, this.networkCallback);
            }
        } catch (SecurityException e) {
            this.logger.i(e, "We couldn't register a Network Callback, the network information will be less accurate.");
            l(d.CONNECTIVITY_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(d dVar) {
        if (this.connectionType != dVar) {
            this.logger.f("Network type change from: " + this.connectionType + " to: " + dVar);
            this.connectionType = dVar;
            g();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final d getConnectionType() {
        return this.connectionType;
    }

    public final synchronized void k(h listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.put(listener, Boolean.TRUE);
    }

    public /* synthetic */ g(Context context, gj.e eVar, c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Context context2;
        eVar = (i & 2) != 0 ? new gj.e() : eVar;
        if ((i & 4) != 0) {
            context2 = context;
            cVar = new c(context2, null, null, 6, null);
        } else {
            context2 = context;
        }
        this(context2, eVar, cVar);
    }
}
