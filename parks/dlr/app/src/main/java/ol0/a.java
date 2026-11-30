package ol0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0003\u001f\u0006\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0017R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010,\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010/\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\t008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\r008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101¨\u00064"}, d2 = {"Lol0/a;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", Utils.Str.EMPTY_STRING, "c", "b", "e", "d", "Lol0/a$a;", "listener", "f", "(Lol0/a$a;)V", "Lol0/a$c;", "g", "(Lol0/a$c;)V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", Utils.Str.EMPTY_STRING, "a", "I", "getCounter", "()I", "setCounter", "(I)V", "counter", Utils.Str.EMPTY_STRING, "Z", "getConfigChangeInProgress", "()Z", "setConfigChangeInProgress", "(Z)V", "configChangeInProgress", "getActivityTransitionInProgress", "setActivityTransitionInProgress", "activityTransitionInProgress", Utils.Str.EMPTY_STRING, "Ljava/util/List;", "activityTransitionListeners", "configChangeListeners", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nActivityLifecycleSuppressionCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityLifecycleSuppressionCallbacks.kt\nio/heap/autocapture/control/ActivityLifecycleSuppressionCallbacks\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 UnsafeRun.kt\nio/heap/autocapture/util/UnsafeRunKt\n*L\n1#1,146:1\n1855#2,2:147\n1855#2,2:149\n1855#2,2:151\n1855#2,2:153\n35#3,13:155\n35#3,13:168\n35#3,13:181\n35#3,13:194\n35#3,13:207\n35#3,13:220\n35#3,13:233\n*S KotlinDebug\n*F\n+ 1 ActivityLifecycleSuppressionCallbacks.kt\nio/heap/autocapture/control/ActivityLifecycleSuppressionCallbacks\n*L\n43#1:147,2\n49#1:149,2\n55#1:151,2\n61#1:153,2\n67#1:155,13\n73#1:168,13\n100#1:181,13\n106#1:194,13\n112#1:207,13\n135#1:220,13\n141#1:233,13\n*E\n"})
public final class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final a g = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int counter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean configChangeInProgress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean activityTransitionInProgress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<InterfaceC0041a> activityTransitionListeners = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final List<c> configChangeListeners = new ArrayList();

    /* JADX INFO: renamed from: ol0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lol0/a$a;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "b", "()V", "a", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface InterfaceC0041a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: ol0.a$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lol0/a$b;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lol0/a;", "INSTANCE", "Lol0/a;", "a", "()Lol0/a;", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a() {
            return a.g;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lol0/a$c;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "a", "()V", "b", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface c {
        void a();

        void b();
    }

    private final void b() {
        Iterator<T> it = this.activityTransitionListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC0041a) it.next()).a();
        }
    }

    private final void c() {
        Iterator<T> it = this.activityTransitionListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC0041a) it.next()).b();
        }
    }

    private final void d() {
        Iterator<T> it = this.configChangeListeners.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b();
        }
    }

    private final void e() {
        Iterator<T> it = this.configChangeListeners.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a();
        }
    }

    public final void f(@NotNull InterfaceC0041a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activityTransitionListeners.add(listener);
    }

    public final void g(@NotNull c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.configChangeListeners.add(listener);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
            } else {
                ol0.c.a.f();
                tl0.d dVar = tl0.d.a;
            }
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
            } else {
                ol0.c.a.f();
                tl0.d dVar = tl0.d.a;
            }
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
            } else {
                ol0.c.a.f();
                tl0.d dVar = tl0.d.a;
            }
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
            } else {
                ol0.c.a.f();
                tl0.d dVar = tl0.d.a;
            }
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
            } else {
                ol0.c.a.f();
                tl0.d dVar = tl0.d.a;
            }
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
                return;
            }
            boolean z = this.configChangeInProgress;
            this.configChangeInProgress = false;
            if (z) {
                d();
            } else if (this.counter == 0) {
                ol0.c.a.f();
            } else {
                ol0.c.a.d();
                this.activityTransitionInProgress = true;
                c();
            }
            this.counter++;
            tl0.d dVar = tl0.d.a;
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
                return;
            }
            if (activity.isChangingConfigurations()) {
                this.configChangeInProgress = true;
                e();
            }
            int i = this.counter - 1;
            this.counter = i;
            if (i == 0) {
                if (!this.configChangeInProgress) {
                    ol0.c.a.f();
                }
            } else if (this.activityTransitionInProgress) {
                ol0.c.a.e();
                this.activityTransitionInProgress = false;
                b();
            }
            tl0.d dVar = tl0.d.a;
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar = tl0.b.a;
        }
    }
}
