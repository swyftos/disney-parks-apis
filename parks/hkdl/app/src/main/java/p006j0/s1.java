package p006j0;

import android.os.Build;
import android.view.View;
import androidx.compose.foundation.h2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lj0/r1;", "a", "(Landroidx/compose/runtime/Composer;I)Lj0/r1;", "j0/s1$a", "Lj0/s1$a;", "getRobolectricImpl$annotations", "()V", "RobolectricImpl", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,302:1\n75#2:303\n1282#3,6:304\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n*L\n41#1:303\n42#1:304,6\n*E\n"})
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f17504a;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"j0/s1$a", "Lj0/r1;", "Lj0/p1;", "prefetchRequest", "", "a", "(Lj0/p1;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements r1 {
        a() {
        }

        @Override // p006j0.r1
        public void a(p1 prefetchRequest) {
        }
    }

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        f17504a = Intrinsics.areEqual(lowerCase, "robolectric") ? new a() : null;
    }

    public static final r1 a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1141871251, i6, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:36)");
        }
        r1 r1Var = f17504a;
        if (r1Var != null) {
            composer.v(1345648624);
            composer.t();
        } else {
            composer.v(1345697697);
            View view = (View) composer.p(AndroidCompositionLocals_androidKt.k());
            boolean zChanged = composer.changed(view);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                Object tag = view.getTag(h2.f3204a);
                Object bVar = tag instanceof r1 ? (r1) tag : null;
                if (bVar == null) {
                    bVar = new b(view);
                    view.setTag(h2.f3204a, bVar);
                }
                objO = bVar;
                composer.I(objO);
            }
            r1Var = (r1) objO;
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return r1Var;
    }
}
