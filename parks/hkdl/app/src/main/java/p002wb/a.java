package p002wb;

import ab.u;
import ab.w;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb.d;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000 )2\u00020\u0001:\u0003\u0007\u000e\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR=\u0010\u0011\u001a\"\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u00020\nj\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u0002`\f8\u0006¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u0012\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0017\u001a\u00060\u0012R\u00020\u00008\u0006¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\b\u001a\u0004\b\u0013\u0010\u0015R!\u0010\u001d\u001a\u00060\u0018R\u00020\u00008\u0006¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u0012\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001fR*\u0010(\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010\b\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lwb/a;", "Lwb/a0;", "Lab/w;", "strongImageLoaderReference", "<init>", "(Lab/w;)V", "", "a", "()V", "d", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Lcoil3/util/WeakReference;", "Ljava/lang/ref/WeakReference;", "c", "()Ljava/lang/ref/WeakReference;", "getImageLoader$annotations", "imageLoader", "Lwb/a$a;", "b", "Lwb/a$a;", "()Lwb/a$a;", "getActivityCallbacks$annotations", "activityCallbacks", "Lwb/a$c;", "Lwb/a$c;", "getComponentCallbacks", "()Lwb/a$c;", "getComponentCallbacks$annotations", "componentCallbacks", "Landroid/content/Context;", "Landroid/content/Context;", "application", "", "value", "e", "Z", "getShutdown", "()Z", "getShutdown$annotations", "shutdown", "f", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSystemCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks\n*L\n1#1,150:1\n64#1,2:151\n*S KotlinDebug\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks\n*L\n43#1:151,2\n*E\n"})
public final class a implements a0 {
    private static final b f = new b(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WeakReference<w> imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final C0105a activityCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final c componentCallbacks = new c();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Context application;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean shutdown;

    /* JADX INFO: renamed from: wb.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lwb/a$a;", "Lwb/g;", "Lab/w;", "strongImageLoaderReference", "<init>", "(Lwb/a;Lab/w;)V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "b", "Landroid/app/Activity;", "activity", "onActivityStarted", "(Landroid/app/Activity;)V", "", "D", "backgroundMaxSizePercent", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSystemCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks$ActivityCallbacks\n+ 2 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks\n+ 3 logging.kt\ncoil3/util/LoggingKt\n*L\n1#1,150:1\n64#2:151\n65#2:156\n64#2:157\n65#2:162\n68#3,4:152\n68#3,4:158\n*S KotlinDebug\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks$ActivityCallbacks\n*L\n81#1:151\n81#1:156\n100#1:157\n100#1:162\n85#1:152,4\n104#1:158,4\n*E\n"})
    public final class C0105a implements g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final double backgroundMaxSizePercent;

        public C0105a(w wVar) {
            this.backgroundMaxSizePercent = u.d(wVar.getOptions());
        }

        public final void a(Context context) {
            if (this.backgroundMaxSizePercent == 1.0d) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            a aVar = a.this;
            w wVar = aVar.c().get();
            if (wVar == null) {
                aVar.d();
                return;
            }
            d dVarF = wVar.f();
            if (dVarF != null) {
                dVarF.b((long) (this.backgroundMaxSizePercent * dVarF.c()));
                r logger = wVar.getOptions().getLogger();
                if (logger != null) {
                    r.a aVar2 = r.a.Verbose;
                    if (logger.b().compareTo(aVar2) <= 0) {
                        logger.a("AndroidSystemCallbacks", aVar2, "Restricting " + dVarF + "'s max size to " + dVarF.d() + " bytes.", null);
                    }
                }
            }
        }

        public final void b(Context context) {
            if (this.backgroundMaxSizePercent == 1.0d) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
            a aVar = a.this;
            w wVar = aVar.c().get();
            if (wVar == null) {
                aVar.d();
                return;
            }
            d dVarF = wVar.f();
            if (dVarF != null) {
                dVarF.b(dVarF.c());
                r logger = wVar.getOptions().getLogger();
                if (logger != null) {
                    r.a aVar2 = r.a.Verbose;
                    if (logger.b().compareTo(aVar2) <= 0) {
                        logger.a("AndroidSystemCallbacks", aVar2, "Restoring " + dVarF + "'s max size to " + dVarF.d() + " bytes.", null);
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            b(activity);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwb/a$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lwb/a$c;", "Landroid/content/ComponentCallbacks2;", "<init>", "(Lwb/a;)V", "", "level", "", "onTrimMemory", "(I)V", "onLowMemory", "()V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSystemCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks$ComponentCallbacks\n+ 2 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n64#2:151\n65#2:157\n64#2,2:158\n68#3,4:152\n1#4:156\n*S KotlinDebug\n*F\n+ 1 SystemCallbacks.kt\ncoil3/util/AndroidSystemCallbacks$ComponentCallbacks\n*L\n117#1:151\n117#1:157\n143#1:158,2\n118#1:152,4\n*E\n"})
    public final class c implements ComponentCallbacks2 {
        public c() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            a aVar = a.this;
            synchronized (aVar) {
                if (aVar.c().get() == null) {
                    aVar.d();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            onTrimMemory(80);
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            d dVarF;
            a aVar = a.this;
            synchronized (aVar) {
                try {
                    w wVar = aVar.c().get();
                    if (wVar != null) {
                        r logger = wVar.getOptions().getLogger();
                        if (logger != null) {
                            r.a aVar2 = r.a.Verbose;
                            if (logger.b().compareTo(aVar2) <= 0) {
                                logger.a("AndroidSystemCallbacks", aVar2, "trimMemory, level=" + level, null);
                            }
                        }
                        if (level >= 40) {
                            d dVarF2 = wVar.f();
                            if (dVarF2 != null) {
                                dVarF2.clear();
                            }
                        } else if (level >= 20) {
                            aVar.getActivityCallbacks().a(wVar.getOptions().getApplication());
                        } else if (level >= 10 && (dVarF = wVar.f()) != null) {
                            dVarF.e(dVarF.getSize() / ((long) 2));
                        }
                    } else {
                        aVar.d();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public a(w wVar) {
        this.imageLoader = new WeakReference<>(wVar);
        this.activityCallbacks = new C0105a(wVar);
    }

    @Override // p002wb.a0
    public synchronized void a() {
        try {
            w wVar = c().get();
            if (wVar == null) {
                d();
            } else if (this.application == null) {
                Context application = wVar.getOptions().getApplication();
                this.application = application;
                application.registerComponentCallbacks(this.componentCallbacks);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C0105a getActivityCallbacks() {
        return this.activityCallbacks;
    }

    public final WeakReference<w> c() {
        return this.imageLoader;
    }

    public synchronized void d() {
        try {
            if (this.shutdown) {
                return;
            }
            this.shutdown = true;
            Context context = this.application;
            if (context != null) {
                this.activityCallbacks.b(context);
                context.unregisterComponentCallbacks(this.componentCallbacks);
            }
            this.imageLoader.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
