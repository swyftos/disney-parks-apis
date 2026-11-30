package u5;

import androidx.compose.runtime.Composer;
import androidx.p001lifecycle.x1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.g2;
import p008k1.h2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lu5/b;", "", "<init>", "()V", "Landroidx/lifecycle/x1;", "viewModelStoreOwner", "Lk1/h2;", "d", "(Landroidx/lifecycle/x1;)Lk1/h2;", "Lk1/g2;", "b", "Lk1/g2;", "LocalViewModelStoreOwner", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/lifecycle/x1;", "current", "lifecycle-viewmodel-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalViewModelStoreOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalViewModelStoreOwner.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,50:1\n75#2:51\n*S KotlinDebug\n*F\n+ 1 LocalViewModelStoreOwner.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner\n*L\n36#1:51\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f22232a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final g2<x1> LocalViewModelStoreOwner = b0.h(null, new Function0() { // from class: u5.a
        public final Object invoke() {
            return b.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22234c = 0;

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x1 b() {
        return null;
    }

    @JvmName(name = "getCurrent")
    public final x1 c(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-584162872, i6, -1, "androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.<get-current> (LocalViewModelStoreOwner.kt:35)");
        }
        x1 x1VarA = (x1) composer.p(LocalViewModelStoreOwner);
        if (x1VarA == null) {
            composer.v(1260197608);
            x1VarA = c.a(composer, 0);
        } else {
            composer.v(1260196492);
        }
        composer.t();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return x1VarA;
    }

    public final h2<x1> d(x1 viewModelStoreOwner) {
        return LocalViewModelStoreOwner.d(viewModelStoreOwner);
    }
}
