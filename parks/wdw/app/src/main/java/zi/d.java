package zi;

import android.app.Application;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.e0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001(\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lzi/d;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/lifecycle/e0;", "appLifecycleOwner", "Landroid/app/Application;", "application", "Laj/a;", "configDownloaderFactory", ResidentOffersDataFactory.EMPTY_STRING, "userId", "Lzi/b;", "configuration", "Lvi/c;", "logMonitor", "<init>", "(Landroidx/lifecycle/e0;Landroid/app/Application;Laj/a;Ljava/lang/String;Lzi/b;Lvi/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "g", "()V", "Lzi/a;", "configRetrieverCallback", "f", "(Lzi/a;)V", "a", "Landroidx/lifecycle/e0;", "b", "Landroid/app/Application;", "c", "Laj/a;", "d", "Ljava/lang/String;", "e", "Lzi/b;", "Lvi/c;", "Lzi/a;", "onFirstConfigLoaded", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "onFirstDownloadedCallback", "zi/d$a", "i", "Lzi/d$a;", "appLifeCycleObserver", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e0 appLifecycleOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Application application;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final aj.a configDownloaderFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final zi.b configuration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final vi.c logMonitor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private zi.a onFirstConfigLoaded;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> onFirstDownloadedCallback;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final a appLifeCycleObserver;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"zi/d$a", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/e0;", "owner", ResidentOffersDataFactory.EMPTY_STRING, "onCreate", "(Landroidx/lifecycle/e0;)V", "onResume", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements DefaultLifecycleObserver {
        public a() {
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onCreate(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            d.this.onFirstDownloadedCallback.invoke();
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onResume(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            d.this.g();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<Unit> {
        public b() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m68invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m68invoke() {
            if (d.this.configuration.b() != null) {
                d dVar = d.this;
                zi.a aVar = dVar.onFirstConfigLoaded;
                if (aVar != null) {
                    aVar.a();
                }
                dVar.onFirstConfigLoaded = null;
            }
        }
    }

    public d(e0 e0Var, Application application, aj.a aVar, String str, zi.b bVar, vi.c cVar) {
        Intrinsics.checkNotNullParameter(e0Var, "appLifecycleOwner");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(aVar, "configDownloaderFactory");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(cVar, "logMonitor");
        this.appLifecycleOwner = e0Var;
        this.application = application;
        this.configDownloaderFactory = aVar;
        this.userId = str;
        this.configuration = bVar;
        this.logMonitor = cVar;
        this.onFirstDownloadedCallback = new b();
        this.appLifeCycleObserver = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        this.configuration.m(this.logMonitor);
        aj.b bVarA = this.configDownloaderFactory.a(this.configuration);
        String str = this.userId;
        String packageName = this.application.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "application.packageName");
        bVarA.c(str, packageName, this.onFirstDownloadedCallback);
    }

    public final void f(zi.a configRetrieverCallback) {
        Intrinsics.checkNotNullParameter(configRetrieverCallback, "configRetrieverCallback");
        this.onFirstConfigLoaded = configRetrieverCallback;
        this.appLifecycleOwner.getLifecycle().a(this.appLifeCycleObserver);
    }
}
