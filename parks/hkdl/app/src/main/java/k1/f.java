package k1;

import ab.s;
import android.os.Trace;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import cb.c;
import cb.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import rb.ImageRequest;
import u2.h;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u000e\u001a\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aQ\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "model", "Lab/s;", "imageLoader", "Lkotlin/Function1;", "Lbb/e$c;", "transform", "", "onState", "Lu2/h;", "contentScale", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "Lbb/e;", "a", "(Ljava/lang/Object;Lab/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lu2/h;ILandroidx/compose/runtime/Composer;II)Lbb/e;", "Lcb/c;", "state", "b", "(Lcb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lu2/h;ILandroidx/compose/runtime/Composer;I)Lbb/e;", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n+ 2 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,419:1\n149#2:420\n149#2:422\n75#3:421\n75#3:423\n26#4,3:424\n30#4:447\n1247#5,6:427\n1247#5,3:440\n1250#5,3:444\n557#6:433\n554#6,6:434\n555#7:443\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n*L\n87#1:420\n121#1:422\n87#1:421\n121#1:423\n135#1:424,3\n135#1:447\n140#1:427,6\n141#1:440,3\n141#1:444,3\n141#1:433\n141#1:434,6\n141#1:443\n*E\n"})
public final class f {
    public static final e a(Object obj, s sVar, Function1<? super e.c, ? extends e.c> function1, Function1<? super e.c, Unit> function2, h hVar, int i, Composer composer, int i2, int i3) {
        if ((i3 & 4) != 0) {
            function1 = e.INSTANCE.a();
        }
        Function1<? super e.c, ? extends e.c> function3 = function1;
        if ((i3 & 8) != 0) {
            function2 = null;
        }
        Function1<? super e.c, Unit> function4 = function2;
        if ((i3 & 16) != 0) {
            hVar = h.a.e();
        }
        h hVar2 = hVar;
        if ((i3 & 32) != 0) {
            i = g2.f.s0.b();
        }
        int i4 = i;
        if (d.P()) {
            d.Y(1066092719, i2, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:119)");
        }
        e eVarB = b(new c(obj, (c) composer.p(g2.c()), sVar), function3, function4, hVar2, i4, composer, (i2 >> 3) & 65520);
        if (d.P()) {
            d.X();
        }
        return eVarB;
    }

    private static final e b(c cVar, Function1<? super e.c, ? extends e.c> function1, Function1<? super e.c, Unit> function2, h hVar, int i, Composer composer, int i2) {
        composer.v(-1242991349);
        if (d.P()) {
            d.Y(-1242991349, i2, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:134)");
        }
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            ImageRequest imageRequestL = m.l(cVar.getModel(), composer, 0);
            m.v(imageRequestL);
            e.Input input = new e.Input(cVar.getImageLoader(), imageRequestL, cVar.getModelEqualityDelegate());
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new e(input);
                composer.I(objO);
            }
            e eVar = (e) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = q0.k(EmptyCoroutineContext.INSTANCE, composer);
                composer.I(objO2);
            }
            eVar.I((p0) objO2);
            eVar.J(function1);
            eVar.E(function2);
            eVar.B(hVar);
            eVar.D(i);
            eVar.G(m.j(composer, 0));
            eVar.K(input);
            if (d.P()) {
                d.X();
            }
            composer.t();
            return eVar;
        } finally {
            Trace.endSection();
        }
    }
}
