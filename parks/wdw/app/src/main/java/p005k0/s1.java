package p005k0;

import android.os.Build;
import android.view.View;
import androidx.compose.foundation.i2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lk0/r1;", "a", "(Ln1/m;I)Lk0/r1;", "k0/s1$a", "Lk0/s1$a;", "getRobolectricImpl$annotations", "()V", "RobolectricImpl", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,302:1\n75#2:303\n1282#3,6:304\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n*L\n41#1:303\n42#1:304,6\n*E\n"})
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static final a f16733a;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"k0/s1$a", "Lk0/r1;", "Lk0/p1;", "prefetchRequest", "", "a", "(Lk0/p1;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements r1 {
        a() {
        }

        @Override // p005k0.r1
        public void a(p1 prefetchRequest) {
        }
    }

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        f16733a = Intrinsics.areEqual(lowerCase, "robolectric") ? new a() : null;
    }

    @NotNull
    public static final r1 a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1141871251, i6, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:36)");
        }
        r1 r1Var = f16733a;
        if (r1Var != null) {
            mVar.s(1345648624);
            mVar.q();
        } else {
            mVar.s(1345697697);
            View view = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
            boolean zChanged = mVar.changed(view);
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                Object tag = view.getTag(i2.compose_prefetch_scheduler);
                Object bVar = tag instanceof r1 ? (r1) tag : null;
                if (bVar == null) {
                    bVar = new b(view);
                    view.setTag(i2.compose_prefetch_scheduler, bVar);
                }
                objN = bVar;
                mVar.G(objN);
            }
            r1Var = (r1) objN;
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return r1Var;
    }
}
