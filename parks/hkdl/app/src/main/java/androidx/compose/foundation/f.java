package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lk1/y;", "Landroidx/compose/foundation/y1;", "b", "(Lk1/y;)Landroidx/compose/foundation/y1;", "Lp2/e;", "source", "", "c", "(I)F", "Landroidx/compose/ui/graphics/i0;", "a", "J", "DefaultGlowColor", "Landroidx/compose/foundation/layout/r2;", "Landroidx/compose/foundation/layout/r2;", "DefaultGlowPaddingValues", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1073:1\n75#2:1074\n75#2:1075\n75#2:1076\n75#2:1077\n75#2:1078\n1282#3,6:1079\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n*L\n87#1:1074\n88#1:1075\n109#1:1076\n110#1:1077\n111#1:1078\n115#1:1079,6\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f2933a = androidx.compose.ui.graphics.k0.d(4284900966L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final androidx.compose.foundation.layout.r2 f2934b = androidx.compose.foundation.layout.o2.g(0.0f, 0.0f, 3, null);

    public static final y1 b(p008k1.y yVar) {
        Context context = (Context) yVar.a(AndroidCompositionLocals_androidKt.g());
        u3.d dVar = (u3.d) yVar.a(androidx.compose.ui.platform.g1.f());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) yVar.a(x1.c());
        if (overscrollConfiguration == null) {
            return null;
        }
        return new e(context, dVar, overscrollConfiguration.getGlowColor(), overscrollConfiguration.getDrawPadding(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(int i6) {
        return p2.e.d(i6, p2.e.INSTANCE.a()) ? 4.0f : 1.0f;
    }
}
