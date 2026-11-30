package ak;

import android.os.IBinder;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class qk {

    @NotNull
    public final cj.c a = new cj.c("GestureStorage");

    @Nullable
    public a b;

    public static final class a {
        public final int a;
        public final int b;

        @NotNull
        public final WeakReference<IBinder> c;

        public a(@NotNull IBinder iBinder, int i, int i2) {
            Intrinsics.checkNotNullParameter(iBinder, "windowToken");
            this.a = i;
            this.b = i2;
            this.c = new WeakReference<>(iBinder);
        }
    }
}
