package a6;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.C0350z1;
import androidx.view.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/x1;", "a", "(Ln1/m;I)Landroidx/lifecycle/x1;", "lifecycle-viewmodel-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalViewModelStoreOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalViewModelStoreOwner.android.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,27:1\n75#2:28\n*S KotlinDebug\n*F\n+ 1 LocalViewModelStoreOwner.android.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner_androidKt\n*L\n26#1:28\n*E\n"})
public final class c {
    @Nullable
    public static final x1 a(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(927641011, i, -1, "androidx.lifecycle.viewmodel.compose.findDefaultViewModelStoreOwner (LocalViewModelStoreOwner.android.kt:25)");
        }
        x1 x1VarA = C0350z1.a((View) mVar.l(AndroidCompositionLocals_androidKt.k()));
        if (w.P()) {
            w.X();
        }
        return x1VarA;
    }
}
