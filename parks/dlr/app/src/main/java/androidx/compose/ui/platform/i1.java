package androidx.compose.ui.platform;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/platform/i1;", "Landroidx/compose/ui/platform/v2;", "Lo3/v0;", "textInputService", "<init>", "(Lo3/v0;)V", "", "show", "()V", "hide", "a", "Lo3/v0;", "getTextInputService", "()Lo3/v0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i1 implements v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o3.v0 textInputService;

    public i1(@NotNull o3.v0 v0Var) {
        this.textInputService = v0Var;
    }

    @Override // androidx.compose.ui.platform.v2
    public void hide() {
        this.textInputService.b();
    }

    @Override // androidx.compose.ui.platform.v2
    public void show() {
        this.textInputService.c();
    }
}
