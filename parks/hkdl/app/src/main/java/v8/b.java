package v8;

import androidx.compose.runtime.Composer;
import k1.b0;
import k1.g2;
import k1.l3;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import u8.d;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lv8/b;", "", "<init>", "()V", "Lk1/g2;", "Lu8/d;", "b", "Lk1/g2;", "LocalNavigationEventDispatcherOwner", "c", "(Landroidx/compose/runtime/Composer;I)Lu8/d;", "current", "navigationevent-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalNavigationEventDispatcherOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,55:1\n75#2:56\n*S KotlinDebug\n*F\n+ 1 LocalNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner\n*L\n39#1:56\n*E\n"})
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final g2<d> LocalNavigationEventDispatcherOwner = b0.h((l3) null, new Function0() { // from class: v8.a
        public final Object invoke() {
            return b.b();
        }
    }, 1, (Object) null);
    public static final int c = 0;

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d b() {
        return null;
    }

    @JvmName(name = "getCurrent")
    public final d c(Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-942026292, i, -1, "androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner.<get-current> (LocalNavigationEventDispatcherOwner.kt:38)");
        }
        d dVarA = (d) composer.p(LocalNavigationEventDispatcherOwner);
        if (dVarA == null) {
            composer.v(950836184);
            dVarA = c.a(composer, 0);
            composer.t();
        } else {
            composer.v(950834231);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return dVarA;
    }
}
