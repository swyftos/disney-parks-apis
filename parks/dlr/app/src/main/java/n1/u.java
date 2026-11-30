package n1;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import apptentive.com.android.feedback.Apptentive;
import hb.d0;
import j2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a[\u0010\f\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "model", "Lkotlin/Function1;", "Lib/e$c;", "transform", "", "onState", "Lx2/h;", "contentScale", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "Lib/e;", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lx2/h;ILn1/m;II)Lib/e;", "coil-compose_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonAsyncImagePainter.kt\ncoil3/compose/SingletonAsyncImagePainterKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,91:1\n5#2:92\n5#2:94\n75#3:93\n75#3:95\n*S KotlinDebug\n*F\n+ 1 SingletonAsyncImagePainter.kt\ncoil3/compose/SingletonAsyncImagePainterKt\n*L\n48#1:92\n85#1:94\n48#1:93\n85#1:95\n*E\n"})
public final class u {
    @NotNull
    public static final e a(@Nullable Object obj, @Nullable Function1<? super e.c, ? extends e.c> function1, @Nullable Function1<? super e.c, Unit> function2, @Nullable h hVar, int i, @Nullable m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            function1 = e.INSTANCE.a();
        }
        Function1<? super e.c, ? extends e.c> function3 = function1;
        if ((i3 & 4) != 0) {
            function2 = null;
        }
        Function1<? super e.c, Unit> function4 = function2;
        if ((i3 & 8) != 0) {
            hVar = h.a.e();
        }
        h hVar2 = hVar;
        if ((i3 & 16) != 0) {
            i = f.c0.b();
        }
        int i4 = i;
        if (w.P()) {
            w.Y(-1093003120, i2, -1, "coil3.compose.rememberAsyncImagePainter (SingletonAsyncImagePainter.kt:82)");
        }
        int i5 = i2 << 3;
        e eVarA = f.a(obj, d0.a((Context) mVar.l(AndroidCompositionLocals_androidKt.g())), function3, function4, hVar2, i4, mVar, (i2 & 14) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
        if (w.P()) {
            w.X();
        }
        return eVarA;
    }
}
