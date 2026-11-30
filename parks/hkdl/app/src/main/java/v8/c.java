package v8;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import u8.d;
import u8.r;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lu8/d;", "a", "(Landroidx/compose/runtime/Composer;I)Lu8/d;", "navigationevent-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalNavigationEventDispatcherOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalNavigationEventDispatcherOwner.android.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,27:1\n75#2:28\n*S KotlinDebug\n*F\n+ 1 LocalNavigationEventDispatcherOwner.android.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner_androidKt\n*L\n26#1:28\n*E\n"})
public final class c {
    public static final d a(Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-334864187, i, -1, "androidx.navigationevent.compose.findViewTreeNavigationEventDispatcherOwner (LocalNavigationEventDispatcherOwner.android.kt:25)");
        }
        d dVarA = r.a((View) composer.p(AndroidCompositionLocals_androidKt.k()));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return dVarA;
    }
}
