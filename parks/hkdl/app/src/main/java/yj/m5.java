package yj;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m5 implements nf {
    public static final Lazy<Class<?>> a = LazyKt.lazy(a.a);

    public static final class a extends Lambda implements Function0<Class<?>> {
        public static final a a = new a();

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

    @Override // yj.nf
    public final boolean a(View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        Class cls = (Class) a.getValue();
        return cls != null && cls.isInstance(view);
    }
}
