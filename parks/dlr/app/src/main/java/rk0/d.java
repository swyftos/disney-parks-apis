package rk0;

import com.venuenext.vncoredata.utils.Utils;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qk0.g;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\f\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u000f\u0010\t¨\u0006\u0013"}, d2 = {"Lrk0/d;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lqk0/g;", "a", "Ljava/util/concurrent/CopyOnWriteArrayList;", "d", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "touchEventInterceptors", "Lqk0/c;", "b", "keyEventInterceptors", "Lqk0/d;", "c", "onContentChangedListeners", "Lqk0/f;", "onWindowFocusChangedListeners", "curtains_release"}, k = 1, mv = {1, 4, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final CopyOnWriteArrayList<g> touchEventInterceptors = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final CopyOnWriteArrayList<qk0.c> keyEventInterceptors = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final CopyOnWriteArrayList<qk0.d> onContentChangedListeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final CopyOnWriteArrayList<qk0.f> onWindowFocusChangedListeners = new CopyOnWriteArrayList<>();

    @NotNull
    public final CopyOnWriteArrayList<qk0.c> a() {
        return this.keyEventInterceptors;
    }

    @NotNull
    public final CopyOnWriteArrayList<qk0.d> b() {
        return this.onContentChangedListeners;
    }

    @NotNull
    public final CopyOnWriteArrayList<qk0.f> c() {
        return this.onWindowFocusChangedListeners;
    }

    @NotNull
    public final CopyOnWriteArrayList<g> d() {
        return this.touchEventInterceptors;
    }
}
