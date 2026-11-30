package p009p0;

import android.view.KeyEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import r2.c;
import r2.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lr2/b;", "", "a", "(Landroid/view/KeyEvent;)Z", "", "b", "()V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g2 {
    public static final boolean a(@NotNull KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 4 && c.e(d.b(keyEvent), c.INSTANCE.b());
    }

    public static final void b() {
    }
}
