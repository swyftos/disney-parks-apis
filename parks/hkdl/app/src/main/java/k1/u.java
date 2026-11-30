package k1;

import ab.d0;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import apptentive.com.android.feedback.utils.StreamSearcher;
import g2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a²\u0001\u0010\u001a\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lbb/e$c;", "transform", "", "onState", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "", "clipToBounds", "Lbb/z;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "coil-compose_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonSubcomposeAsyncImage.kt\ncoil3/compose/SingletonSubcomposeAsyncImageKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,143:1\n5#2:144\n5#2:146\n75#3:145\n75#3:147\n*S KotlinDebug\n*F\n+ 1 SingletonSubcomposeAsyncImage.kt\ncoil3/compose/SingletonSubcomposeAsyncImageKt\n*L\n69#1:144\n131#1:146\n69#1:145\n131#1:147\n*E\n"})
public final class u {
    public static final void a(Object obj, String str, Modifier modifier, Function1<? super e.c, ? extends e.c> function1, Function1<? super e.c, Unit> function2, e eVar, h hVar, float f, j0 j0Var, int i, boolean z, Function3<? super z, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i2, int i3, int i4) {
        Modifier modifier2 = (i4 & 4) != 0 ? Modifier.a : modifier;
        Function1<? super e.c, ? extends e.c> function1A = (i4 & 8) != 0 ? e.INSTANCE.a() : function1;
        Function1<? super e.c, Unit> function4 = (i4 & 16) != 0 ? null : function2;
        e eVarE = (i4 & 32) != 0 ? e.a.e() : eVar;
        h hVarE = (i4 & 64) != 0 ? h.a.e() : hVar;
        float f2 = (i4 & 128) != 0 ? 1.0f : f;
        j0 j0Var2 = (i4 & 256) != 0 ? null : j0Var;
        int iB = (i4 & 512) != 0 ? f.s0.b() : i;
        boolean z2 = (i4 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? true : z;
        if (d.P()) {
            d.Y(19935049, i2, i3, "coil3.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:127)");
        }
        int i5 = i2 << 3;
        int i6 = i3 << 3;
        y.d(obj, str, d0.a((Context) composer.p(AndroidCompositionLocals_androidKt.g())), modifier2, function1A, function4, eVarE, hVarE, f2, j0Var2, iB, z2, function3, composer, (i2 & 126) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | (234881024 & i5) | (i5 & 1879048192), ((i2 >> 27) & 14) | (i6 & 112) | (i6 & 896), 0);
        if (d.P()) {
            d.X();
        }
    }
}
