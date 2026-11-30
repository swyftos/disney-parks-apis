package ab;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import apptentive.com.android.core.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\n2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lab/j;", "Lab/f;", "", "name", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Looper;", "looper", "(Landroid/os/Looper;Ljava/lang/String;)V", "Lkotlin/Function0;", "", "task", "f", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "c", "(DLkotlin/jvm/functions/Function0;)V", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "handler", "Landroid/os/HandlerThread;", "e", "Landroid/os/HandlerThread;", "handlerThread", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class j extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Handler handler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final HandlerThread handlerThread;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
        this.handlerThread = handlerThread;
    }

    private final void f(Function0<Unit> task) {
        try {
            task.invoke();
        } catch (Exception e6) {
            fb.d.e(fb.g.a.d(), "Exception while dispatching task", e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(j jVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        jVar.f(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(j jVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$task");
        jVar.f(function0);
    }

    @Override // ab.f
    public void c(double delay, @NotNull final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (delay <= 0.0d) {
            this.handler.post(new Runnable() { // from class: ab.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.h(this.f648a, task);
                }
            });
        } else {
            this.handler.postDelayed(new Runnable() { // from class: ab.h
                @Override // java.lang.Runnable
                public final void run() {
                    j.g(this.f646a, task);
                }
            }, w.f(delay));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull Looper looper, @NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(str, "name");
        this.handler = new Handler(looper);
        this.handlerThread = null;
    }
}
