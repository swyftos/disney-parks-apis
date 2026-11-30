package rj;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.android.internal.core.telemetry.event.ApiUsageEvent;
import com.contentsquare.android.internal.core.telemetry.event.CustomEvent;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import ej.h;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import yj.ac;
import yj.bi;
import yj.dd;
import yj.df;
import yj.i4;
import yj.ie;
import yj.mi;
import yj.nc;
import yj.qe;
import yj.uh;
import yj.xh;
import yj.y5;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\u0006\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b \u0010!R!\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b%\u0010&R!\u0010+\u001a\b\u0012\u0004\u0012\u00020(0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010&R(\u00104\u001a\u00020,8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R!\u0010?\u001a\u00020<8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b/\u0010\u001b\u0012\u0004\b>\u0010\u0003\u001a\u0004\b-\u0010=R\u0014\u0010B\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010A¨\u0006C"}, d2 = {"Lrj/a;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "l", "(Landroid/app/Application;)V", "T", "", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "value", com.baidu.mapsdkplatform.comapi.d.a, "(Ljava/lang/String;Ljava/lang/Object;)V", "key", "n", "(Ljava/lang/String;)V", "o", "apiName", "e", "(Ljava/lang/String;)Lkotlin/Unit;", "m", "b", "Landroid/app/Application;", "Lej/h;", "c", "Lkotlin/Lazy;", "h", "()Lej/h;", "fileStorageUtil", "Lyj/h;", "j", "()Lyj/h;", "staticCollector", "", "Lyj/g9;", "getAgents", "()Ljava/util/List;", "agents", "Lyj/mi;", "f", "getSubscribers", "subscribers", "Landroidx/lifecycle/e0;", "g", "Landroidx/lifecycle/e0;", "i", "()Landroidx/lifecycle/e0;", "setLifecycleOwner$library_release", "(Landroidx/lifecycle/e0;)V", "getLifecycleOwner$library_release$annotations", "lifecycleOwner", "Lyj/nc;", "Lyj/nc;", "k", "()Lyj/nc;", "setTelemetryManager$library_release", "(Lyj/nc;)V", "telemetryManager", "Lyj/ie;", "()Lyj/ie;", "getCustomEventCollector$library_release$annotations", "customEventCollector", "Lni/a;", "()Lni/a;", "coreModule", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Telemetry.kt\ncom/contentsquare/android/internal/core/telemetry/Telemetry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1855#2,2:202\n1855#2,2:204\n*S KotlinDebug\n*F\n+ 1 Telemetry.kt\ncom/contentsquare/android/internal/core/telemetry/Telemetry\n*L\n159#1:202,2\n163#1:204,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Application application;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static nc telemetryManager;
    public static final a a = new a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Lazy fileStorageUtil = LazyKt.lazy(c.a);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Lazy staticCollector = LazyKt.lazy(d.a);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Lazy agents = LazyKt.lazy(C0244a.a);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final Lazy subscribers = LazyKt.lazy(e.a);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static e0 lifecycleOwner = x0.i.a();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final Lazy customEventCollector = LazyKt.lazy(b.a);

    /* JADX INFO: renamed from: rj.a$a, reason: collision with other inner class name */
    public static final class C0244a extends Lambda implements Function0<List<? extends xh>> {
        public static final C0244a a = new C0244a();

        public C0244a() {
            super(0);
        }

        public final Object invoke() {
            i4 i4Var = new i4();
            a aVar = a.a;
            h hVarH = aVar.h();
            Application application = a.application;
            Application application2 = null;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
                application = null;
            }
            Context applicationContext = application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
            xh xhVar = new xh(i4Var, new bi(hVarH, applicationContext, "cpu"));
            y5 y5Var = new y5();
            h hVarH2 = aVar.h();
            Application application3 = a.application;
            if (application3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
            } else {
                application2 = application3;
            }
            Context applicationContext2 = application2.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "application.applicationContext");
            return CollectionsKt.listOf(new xh[]{xhVar, new xh(y5Var, new bi(hVarH2, applicationContext2, "ram"))});
        }
    }

    public static final class b extends Lambda implements Function0<ie> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        public final Object invoke() {
            return new ie();
        }
    }

    public static final class c extends Lambda implements Function0<h> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        public final Object invoke() {
            return new h();
        }
    }

    public static final class d extends Lambda implements Function0<yj.h> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        public final Object invoke() {
            a aVar = a.a;
            dj.e eVarE = aVar.f().e();
            xi.b configuration = aVar.f().getConfiguration();
            Application application = a.application;
            Application application2 = null;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
                application = null;
            }
            ClassLoader classLoader = application.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "application.classLoader");
            uh uhVar = new uh(classLoader);
            Application application3 = a.application;
            if (application3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
            } else {
                application2 = application3;
            }
            return new yj.h(eVarE, configuration, uhVar, application2);
        }
    }

    public static final class e extends Lambda implements Function0<List<? extends mi>> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        public final Object invoke() {
            a aVar = a.a;
            return CollectionsKt.listOf(new mi[]{new df(aVar.f().e(), aVar.f().getConfiguration()), new ac(aVar.f().e(), aVar.f().getConfiguration())});
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"rj/a$f", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f implements DefaultLifecycleObserver {
        public final void onStop(e0 e0Var) {
            Intrinsics.checkNotNullParameter(e0Var, "owner");
            if (ContentsquareModule.b() == null) {
                a aVar = a.a;
                bj.d preferencesStore = aVar.f().getPreferencesStore();
                bj.c cVar = bj.c.TELEMETRY_IS_FORCED_REPORT_SENT;
                if (!preferencesStore.b(cVar, false)) {
                    nc ncVarK = aVar.k();
                    if (ncVarK != null && ncVarK.q != 2) {
                        ncVarK.q = 2;
                        i.d(ncVarK.n, (CoroutineContext) null, (r0) null, new dd(ncVarK, null), 3, (Object) null);
                    }
                    aVar.f().getPreferencesStore().h(cVar, true);
                }
            }
            a.a.i().getLifecycle().d(this);
        }
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ni.a f() {
        ni.a.Companion companion = ni.a.INSTANCE;
        Application application2 = application;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("application");
            application2 = null;
        }
        return companion.c(application2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h h() {
        return (h) fileStorageUtil.getValue();
    }

    private final yj.h j() {
        return (yj.h) staticCollector.getValue();
    }

    public final <T> void d(String name, T value) {
        Intrinsics.checkNotNullParameter(name, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        Intrinsics.checkNotNullParameter(value, "value");
        ie ieVarG = g();
        String str = "custom." + name;
        String string = value.toString();
        CustomEvent customEvent = new CustomEvent(str, string);
        ieVarG.getClass();
        Intrinsics.checkNotNullParameter(customEvent, "event");
        ieVarG.b.put(str, customEvent);
        ieVarG.a.f("Telemetry collected custom event: " + str + " with value: " + string);
    }

    public final Unit e(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        nc ncVar = telemetryManager;
        if (ncVar == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(apiName, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        ncVar.e.a(new ApiUsageEvent(apiName, 1L));
        return Unit.INSTANCE;
    }

    public final ie g() {
        return (ie) customEventCollector.getValue();
    }

    public final e0 i() {
        return lifecycleOwner;
    }

    public final nc k() {
        return telemetryManager;
    }

    @JvmName(name = "init")
    public final void l(Application application2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        if (application == null) {
            application = application2;
            nc ncVar = new nc(application2, f().getPreferencesStore(), lifecycleOwner, new qe(f().getPreferencesStore(), f().e()), g(), j(), f().e(), f().getConfiguration());
            telemetryManager = ncVar;
            ncVar.b();
        }
    }

    public final void m(Application application2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        l(application2);
        nc ncVar = telemetryManager;
        if (ncVar != null) {
            ncVar.f();
        }
        nc ncVar2 = telemetryManager;
        if (ncVar2 != null) {
            Boolean bool = Boolean.TRUE;
            Intrinsics.checkNotNullParameter("is_heap_started", "key");
            Intrinsics.checkNotNullParameter(bool, "value");
            yj.h hVar = ncVar2.h;
            hVar.getClass();
            Intrinsics.checkNotNullParameter("is_heap_started", "key");
            Intrinsics.checkNotNullParameter(bool, "value");
            hVar.e.put("is_heap_started", bool);
        }
        lifecycleOwner.getLifecycle().a(new f());
    }

    public final void n(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        nc ncVar = telemetryManager;
        if (ncVar != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            yj.i.a(ncVar.f, key);
        }
    }

    public final void o(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        nc ncVar = telemetryManager;
        if (ncVar != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            yj.i.b(ncVar.f, key);
        }
    }
}
