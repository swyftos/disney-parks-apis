package fj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\b\u0005*\u000226\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u00101\u001a\u00020+2\u0006\u0010,\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00105\u001a\u0002028CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00103\u001a\u0004\b(\u00104R\u001b\u00108\u001a\u0002068CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u00103\u001a\u0004\b%\u00107R\u0014\u00109\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u00100¨\u0006:"}, d2 = {"Lfj/c;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "Lfj/a;", "cellularHelper", "Lgj/e;", "buildInstantiable", "<init>", "(Landroid/content/Context;Lfj/a;Lgj/e;)V", "Landroid/telephony/TelephonyDisplayInfo;", "telephonyDisplayInfo", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Landroid/telephony/TelephonyDisplayInfo;)V", "Lfj/c$a;", "onCellularNetworkChanged", "j", "(Lfj/c$a;)V", "Landroid/net/Network;", "network", "Lfj/d;", "d", "(Landroid/net/Network;)Lfj/d;", "a", "Landroid/content/Context;", "b", "Lfj/a;", "c", "Lgj/e;", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/telephony/TelephonyManager;", "Landroid/telephony/TelephonyManager;", "telephonyManager", "Lcj/c;", "f", "Lcj/c;", "logger", "g", "Lfj/c$a;", "callback", ResidentOffersDataFactory.EMPTY_STRING, "<set-?>", "h", "Z", "i", "()Z", "isListening", "fj/c$c$a", "Lkotlin/Lazy;", "()Lfj/c$c$a;", "callbackStartingApi31", "fj/c$b$a", "()Lfj/c$b$a;", "callbackForApi30", "isConnectedToWifi", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final fj.a cellularHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final gj.e buildInstantiable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final TelephonyManager telephonyManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private a callback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isListening;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Lazy callbackStartingApi31;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Lazy callbackForApi30;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lfj/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "Lfj/d;", "connectionType", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lfj/d;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        void a(d connectionType);
    }

    @Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0003*\u0001\u0000\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"fj/c$b$a", "f", "()Lfj/c$b$a;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<a> {

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\u000b\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"fj/c$b$a", "Landroid/telephony/PhoneStateListener;", "Landroid/telephony/TelephonyDisplayInfo;", "telephonyDisplayInfo", ResidentOffersDataFactory.EMPTY_STRING, "onDisplayInfoChanged", "(Landroid/telephony/TelephonyDisplayInfo;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SuppressLint({"MissingPermission"})
        public static final class a extends PhoneStateListener {
            final /* synthetic */ c a;

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // android.telephony.PhoneStateListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                Intrinsics.checkNotNullParameter(telephonyDisplayInfo, "telephonyDisplayInfo");
                super.onDisplayInfoChanged(telephonyDisplayInfo);
                this.a.e(telephonyDisplayInfo);
            }
        }

        public b() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(c.this);
        }
    }

    /* JADX INFO: renamed from: fj.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0003*\u0001\u0000\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"fj/c$c$a", "f", "()Lfj/c$c$a;"}, k = 3, mv = {1, 8, 0})
    public static final class C0204c extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: fj.c$c$a */
        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"fj/c$c$a", "Landroid/telephony/TelephonyCallback;", "Landroid/telephony/TelephonyCallback$DisplayInfoListener;", "Landroid/telephony/TelephonyDisplayInfo;", "telephonyDisplayInfo", ResidentOffersDataFactory.EMPTY_STRING, "onDisplayInfoChanged", "(Landroid/telephony/TelephonyDisplayInfo;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
            final /* synthetic */ c a;

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // android.telephony.TelephonyCallback.DisplayInfoListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                Intrinsics.checkNotNullParameter(telephonyDisplayInfo, "telephonyDisplayInfo");
                this.a.e(telephonyDisplayInfo);
            }
        }

        public C0204c() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(c.this);
        }
    }

    public c(Context context, fj.a aVar, gj.e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "cellularHelper");
        Intrinsics.checkNotNullParameter(eVar, "buildInstantiable");
        this.context = context;
        this.cellularHelper = aVar;
        this.buildInstantiable = eVar;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        Object systemService2 = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService2;
        this.telephonyManager = telephonyManager;
        this.logger = new cj.c("CellularNetworkDetection");
        this.callbackStartingApi31 = LazyKt.lazy(new C0204c());
        this.callbackForApi30 = LazyKt.lazy(new b());
        if (aVar.d()) {
            try {
                if (eVar.e(31)) {
                    telephonyManager.registerTelephonyCallback(new Executor() { // from class: fj.b
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            c.b(runnable);
                        }
                    }, g());
                    this.isListening = true;
                } else if (Build.VERSION.SDK_INT == 30) {
                    telephonyManager.listen(f(), 1048576);
                    this.isListening = true;
                }
            } catch (SecurityException e) {
                this.isListening = false;
                this.logger.i(e, "We couldn't register on TelephonyManager on SDK " + Build.VERSION.SDK_INT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "obj");
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(TelephonyDisplayInfo telephonyDisplayInfo) {
        if (h()) {
            return;
        }
        d dVarB = this.cellularHelper.b(telephonyDisplayInfo);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(dVarB);
        }
    }

    private final b.a f() {
        return (b.a) this.callbackForApi30.getValue();
    }

    private final C0204c.a g() {
        return (C0204c.a) this.callbackStartingApi31.getValue();
    }

    private final boolean h() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(1);
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    @NotNull
    public final d d(Network network) {
        int subtype;
        Intrinsics.checkNotNullParameter(network, "network");
        if (!this.cellularHelper.d()) {
            this.logger.l("Required permissions not granted for determining Cellular Network !");
            return d.CONNECTIVITY_ERROR;
        }
        int i = 0;
        try {
            if (!this.buildInstantiable.e(24)) {
                NetworkInfo networkInfo = this.connectivityManager.getNetworkInfo(network);
                if (networkInfo != null) {
                    subtype = networkInfo.getSubtype();
                }
                return this.cellularHelper.a(i);
            }
            subtype = this.telephonyManager.getDataNetworkType();
            i = subtype;
        } catch (SecurityException e) {
            this.logger.i(e, "Failed to get connection type");
        }
        return this.cellularHelper.a(i);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsListening() {
        return this.isListening;
    }

    public final void j(a onCellularNetworkChanged) {
        Intrinsics.checkNotNullParameter(onCellularNetworkChanged, "onCellularNetworkChanged");
        this.callback = onCellularNetworkChanged;
    }

    public /* synthetic */ c(Context context, fj.a aVar, gj.e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new fj.a(context, null, 2, null) : aVar, (i & 4) != 0 ? new gj.e() : eVar);
    }
}
