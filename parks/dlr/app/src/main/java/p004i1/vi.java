package p004i1;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.window.q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003*\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Li1/vi;", "Li1/ui;", "Lkotlin/Function0;", "Lx2/r;", "getAnchorBounds", "Landroidx/compose/ui/window/q;", "positionProvider", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/q;)V", "Landroidx/compose/ui/layout/m;", "b", "(Landroidx/compose/ui/layout/m;)Lx2/r;", "a", "()Landroidx/compose/ui/window/q;", "Lkotlin/jvm/functions/Function0;", "getGetAnchorBounds", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/window/q;", "getPositionProvider", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class vi implements ui {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<r> getAnchorBounds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q positionProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public vi(@NotNull Function0<? extends r> function0, @NotNull q qVar) {
        this.getAnchorBounds = function0;
        this.positionProvider = qVar;
    }

    @Override // p004i1.ui
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public q getPositionProvider() {
        return this.positionProvider;
    }

    @Override // p004i1.ui
    @Nullable
    public r b(@NotNull m mVar) {
        return (r) this.getAnchorBounds.invoke();
    }
}
