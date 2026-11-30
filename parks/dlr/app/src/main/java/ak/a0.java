package ak;

import android.view.View;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class a0 {
    public final boolean a;
    public final boolean b;

    @Nullable
    public final View c;

    public a0(@Nullable View view, boolean z) {
        this.a = z;
        if (z) {
            this.b = false;
            this.c = view;
        } else {
            this.b = true;
            this.c = null;
        }
    }
}
