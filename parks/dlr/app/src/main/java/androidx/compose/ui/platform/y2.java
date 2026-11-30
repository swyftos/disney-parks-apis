package androidx.compose.ui.platform;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/y2;", "Landroidx/compose/ui/e$c;", "Lz2/c2;", "", "tag", "<init>", "(Ljava/lang/String;)V", "Lg3/g0;", "", "C0", "(Lg3/g0;)V", "a", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class y2 extends androidx.compose.ui.e.c implements z2.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String tag;

    public y2(@NotNull String str) {
        this.tag = str;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
        p002g3.d0.w0(g0Var, this.tag);
    }

    public final void M2(@NotNull String str) {
        this.tag = str;
    }
}
