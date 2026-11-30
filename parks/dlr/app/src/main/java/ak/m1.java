package ak;

import android.graphics.Point;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class m1 {

    public static final class a {

        @NotNull
        public final WeakReference<View> a;

        @NotNull
        public final Point b;

        public a(@NotNull WeakReference<View> weakReference, @NotNull Point point) {
            Intrinsics.checkNotNullParameter(weakReference, "scrollViewRef");
            Intrinsics.checkNotNullParameter(point, "scrollState");
            this.a = weakReference;
            this.b = point;
        }
    }
}
