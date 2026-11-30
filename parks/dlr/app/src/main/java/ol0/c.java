package ol0;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001a¨\u0006\u001c"}, d2 = {"Lol0/c;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "b", "f", "Lol0/d;", "kind", "g", "(Lol0/d;)V", "d", "e", "Landroid/os/Handler;", "Landroid/os/Handler;", "uiHandler", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "c", "Ljava/util/Map;", "suppressing", "Landroid/view/View;", "suppressedViews", "Z", "activityTransitionInProgress", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "runnable", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static boolean activityTransitionInProgress;

    @NotNull
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Map<d, Boolean> suppressing = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Map<View, Boolean> suppressedViews = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final Runnable runnable = new Runnable() { // from class: ol0.b
        @Override // java.lang.Runnable
        public final void run() {
            c.c();
        }
    };

    private c() {
    }

    private final void b() {
        if (activityTransitionInProgress) {
            return;
        }
        suppressing.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        a.b();
    }

    public final void d() {
        activityTransitionInProgress = true;
        suppressing.put(d.ALL, Boolean.TRUE);
    }

    public final void e() {
        activityTransitionInProgress = false;
        b();
    }

    public final void f() {
        g(d.ALL);
    }

    public final void g(@NotNull d kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        suppressing.put(kind, Boolean.TRUE);
        uiHandler.postAtFrontOfQueue(runnable);
    }
}
