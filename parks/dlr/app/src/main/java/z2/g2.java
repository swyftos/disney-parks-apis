package z2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lz2/g2;", "Landroidx/compose/ui/e$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "v2", "w2", "", "a", "Z", "M2", "()Z", "setAttachHasBeenRun", "(Z)V", "attachHasBeenRun", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g2 extends androidx.compose.ui.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean attachHasBeenRun;

    public g2() {
        B2(0);
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final boolean getAttachHasBeenRun() {
        return this.attachHasBeenRun;
    }

    @NotNull
    public String toString() {
        return "<tail>";
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        this.attachHasBeenRun = true;
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        this.attachHasBeenRun = false;
    }
}
