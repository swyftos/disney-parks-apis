package zl0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vl0.ActivityInfo;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\fJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\fR\"\u0010 \u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010.\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00101\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-¨\u00062"}, d2 = {"Lzl0/c;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", Utils.Str.EMPTY_STRING, "a", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "f", "(Landroid/app/Activity;)V", "d", "c", "g", "outState", "e", "b", "onActivityCreated", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", Utils.Str.EMPTY_STRING, "I", "getCounter", "()I", "setCounter", "(I)V", "counter", Utils.Str.EMPTY_STRING, "Ljava/lang/String;", "getCurrentActivityName", "()Ljava/lang/String;", "setCurrentActivityName", "(Ljava/lang/String;)V", "currentActivityName", Utils.Str.EMPTY_STRING, "Z", "getConfigChangeInProgress", "()Z", "setConfigChangeInProgress", "(Z)V", "configChangeInProgress", "getActivityTransitionInProgress", "setActivityTransitionInProgress", "activityTransitionInProgress", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int counter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private String currentActivityName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean configChangeInProgress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean activityTransitionInProgress;

    private final void a(Activity activity, Bundle savedInstanceState) {
        if (am0.a.a.c()) {
            return;
        }
        this.currentActivityName = activity.getLocalClassName();
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void e(Activity activity, Bundle outState) {
    }

    private final void f(Activity activity) {
        if (am0.a.a.c()) {
            return;
        }
        this.currentActivityName = activity.getLocalClassName();
        boolean z = this.configChangeInProgress;
        this.configChangeInProgress = false;
        if (!z) {
            if (this.counter == 0) {
                a.a.e(a.EnumC0058a.VISIBILITY_STATE_APP_FOREGROUND);
            } else {
                this.activityTransitionInProgress = true;
            }
            b bVar = b.a;
            String canonicalName = activity.getClass().getCanonicalName();
            if (canonicalName == null) {
                canonicalName = Utils.Str.EMPTY_STRING;
            }
            bVar.a(new ActivityInfo(canonicalName, activity.hashCode()));
        }
        this.counter++;
    }

    private final void g(Activity activity) {
        if (am0.a.a.c()) {
            return;
        }
        if (activity.isChangingConfigurations()) {
            this.configChangeInProgress = true;
        }
        int i = this.counter - 1;
        this.counter = i;
        if (i != 0) {
            if (this.activityTransitionInProgress) {
                this.activityTransitionInProgress = false;
            }
        } else {
            if (this.configChangeInProgress) {
                return;
            }
            a.a.e(a.EnumC0058a.VISIBILITY_STATE_APP_BACKGROUND);
            this.currentActivityName = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            a(activity, savedInstanceState);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            b(activity);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            c(activity);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            d(activity);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        try {
            e(activity, outState);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            f(activity);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            g(activity);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }
}
