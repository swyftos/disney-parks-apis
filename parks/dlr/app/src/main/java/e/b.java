package e;

import androidx.p000activity.t0;
import b9.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Le/b;", "", "Lb9/c;", "navigationEventDispatcher", "Landroidx/activity/t0;", "onBackPressedDispatcher", "<init>", "(Lb9/c;Landroidx/activity/t0;)V", "Le/a;", "handler", "", "a", "(Le/a;)V", "b", "Lb9/c;", "Landroidx/activity/t0;", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final c navigationEventDispatcher;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final t0 onBackPressedDispatcher;

    public b(@Nullable c cVar, @Nullable t0 t0Var) {
        this.navigationEventDispatcher = cVar;
        this.onBackPressedDispatcher = t0Var;
        if ((cVar == null ? t0Var : cVar) == null) {
            throw new IllegalArgumentException("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        }
    }

    public final void a(@NotNull a handler) {
        c cVar = this.navigationEventDispatcher;
        if (cVar != null) {
            c.b(cVar, handler.a(), 0, 2, (Object) null);
            return;
        }
        t0 t0Var = this.onBackPressedDispatcher;
        if (t0Var == null) {
            throw new IllegalStateException("Unreachable");
        }
        t0Var.f(handler.getOnBackPressedCallback());
    }

    public final void b(@NotNull a handler) throws Exception {
        if (this.navigationEventDispatcher != null) {
            handler.a().w();
        } else {
            if (this.onBackPressedDispatcher == null) {
                throw new IllegalStateException("Unreachable");
            }
            handler.getOnBackPressedCallback().remove();
        }
    }
}
