package ak;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class fk {
    public boolean a;
    public int b;

    @Nullable
    public m6 c;
    public int d;
    public double e;
    public double f;
    public double g;
    public double h;
    public int i;
    public int j;

    @Nullable
    public w3<View> k;

    @Nullable
    public j0 l;

    public static final class a {
        public static boolean a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "path");
            return (!StringsKt.contains$default(str, ">FlutterView", false, 2, (Object) null) || StringsKt.contains$default(str, ">PlatformViewWrapper", false, 2, (Object) null) || StringsKt.contains$default(str, ">FlutterMutatorView", false, 2, (Object) null)) ? false : true;
        }

        public static boolean b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "path");
            if (StringsKt.contains$default(str, ">WebView", false, 2, (Object) null) || StringsKt.contains$default(str, ">RNCWebView", false, 2, (Object) null) || StringsKt.contains$default(str, ">CapacitorWebView", false, 2, (Object) null) || StringsKt.contains$default(str, ">SystemWebView", false, 2, (Object) null)) {
                return true;
            }
            return StringsKt.contains$default(str, ">FlutterView", false, 2, (Object) null) && (StringsKt.contains$default(str, ">PlatformViewWrapper", false, 2, (Object) null) || StringsKt.contains$default(str, ">FlutterMutatorView", false, 2, (Object) null)) && StringsKt.contains$default(str, "WebView", false, 2, (Object) null);
        }
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("GestureResult{unresponsive=");
        sb.append(this.a);
        sb.append(", gesture=");
        sb.append(this.b);
        sb.append(", pathDescriptor=");
        m6 m6Var = this.c;
        sb.append(m6Var != null ? m6Var.a() : null);
        sb.append(", fingerDirection=");
        sb.append(this.d);
        sb.append(", gestureDistance=");
        sb.append(this.e);
        sb.append(", gestureVelocity=");
        sb.append(this.f);
        sb.append(", position=");
        sb.append(this.l);
        sb.append('}');
        return sb.toString();
    }
}
