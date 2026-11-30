package yj;

import android.graphics.Point;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m1 {

    public static final class a {
        public final WeakReference<View> a;
        public final Point b;

        public a(WeakReference<View> weakReference, Point point) {
            Intrinsics.checkNotNullParameter(weakReference, "scrollViewRef");
            Intrinsics.checkNotNullParameter(point, "scrollState");
            this.a = weakReference;
            this.b = point;
        }
    }
}
