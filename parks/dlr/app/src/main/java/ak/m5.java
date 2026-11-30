package ak;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class m5 implements nf {

    @NotNull
    public static final Lazy<Class<?>> a = LazyKt.lazy(a.l);

    public static final class a extends Lambda implements Function0<Class<?>> {
        public static final a l = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            try {
                return Class.forName("androidx.appcompat.widget.ActionBarOverlayLayout$NoSystemUiLayoutFlagView");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    @Override // ak.nf
    public final boolean a(@NotNull View view, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        Class cls = (Class) a.getValue();
        return cls != null && cls.isInstance(view);
    }
}
