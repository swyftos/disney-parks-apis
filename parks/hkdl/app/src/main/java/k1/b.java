package k1;

import ab.s;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import apptentive.com.android.feedback.utils.StreamSearcher;
import cb.c;
import cb.m;
import coil3.compose.internal.ContentPainterElement;
import g2.f;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rb.ImageRequest;
import u2.d0;
import u2.h;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aß\u0001\u0010 \u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a¡\u0001\u0010%\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\f2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b%\u0010&\u001a\u0085\u0001\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\f2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"", "model", "", "contentDescription", "Lab/s;", "imageLoader", "Landroidx/compose/ui/Modifier;", "modifier", "Li2/d;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lbb/e$c$c;", "", "onLoading", "Lbb/e$c$d;", "onSuccess", "Lbb/e$c$b;", "onError", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "", "clipToBounds", "c", "(Ljava/lang/Object;Ljava/lang/String;Lab/s;Landroidx/compose/ui/Modifier;Li2/d;Li2/d;Li2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;IZLandroidx/compose/runtime/Composer;III)V", "Lbb/e$c;", "transform", "onState", "d", "(Ljava/lang/Object;Ljava/lang/String;Lab/s;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;IZLandroidx/compose/runtime/Composer;III)V", "Lcb/c;", "state", "b", "(Lcb/c;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;IZLandroidx/compose/runtime/Composer;II)V", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImage.kt\ncoil3/compose/AsyncImageKt\n+ 2 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,181:1\n149#2:182\n149#2:184\n75#3:183\n75#3:185\n121#4,6:186\n128#4,4:201\n132#4:211\n134#4:214\n272#5,9:192\n281#5,2:212\n4206#6,6:205\n*S KotlinDebug\n*F\n+ 1 AsyncImage.kt\ncoil3/compose/AsyncImageKt\n*L\n74#1:182\n127#1:184\n74#1:183\n127#1:185\n160#1:186,6\n160#1:201,4\n160#1:211\n160#1:214\n160#1:192,9\n160#1:212,2\n160#1:205,6\n*E\n"})
public final class b {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final void b(final c cVar, final String str, final Modifier modifier, final Function1<? super e.c, ? extends e.c> function1, final Function1<? super e.c, Unit> function2, final e eVar, final h hVar, final float f, final j0 j0Var, final int i, final boolean z, Composer composer, final int i2, final int i3) throws KotlinNothingValueException {
        c cVar2;
        int i4;
        String str2;
        Function1<? super e.c, ? extends e.c> function3;
        Function1<? super e.c, Unit> function4;
        e eVar2;
        float f2;
        j0 j0Var2;
        int i5;
        int i6;
        Composer composerD = composer.D(1236588022);
        if ((i2 & 6) == 0) {
            cVar2 = cVar;
            i4 = (composerD.changed(cVar2) ? 4 : 2) | i2;
        } else {
            cVar2 = cVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i4 |= composerD.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function3 = function1;
            i4 |= composerD.R(function3) ? 2048 : StreamSearcher.MAX_PATTERN_LENGTH;
        } else {
            function3 = function1;
        }
        if ((i2 & 24576) == 0) {
            function4 = function2;
            i4 |= composerD.R(function4) ? 16384 : 8192;
        } else {
            function4 = function2;
        }
        if ((196608 & i2) == 0) {
            eVar2 = eVar;
            i4 |= composerD.changed(eVar2) ? 131072 : 65536;
        } else {
            eVar2 = eVar;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerD.changed(hVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            f2 = f;
            i4 |= composerD.x(f2) ? 8388608 : 4194304;
        } else {
            f2 = f;
        }
        if ((100663296 & i2) == 0) {
            j0Var2 = j0Var;
            i4 |= composerD.changed(j0Var2) ? 67108864 : 33554432;
        } else {
            j0Var2 = j0Var;
        }
        if ((805306368 & i2) == 0) {
            i5 = i;
            i4 |= composerD.z(i5) ? 536870912 : 268435456;
        } else {
            i5 = i;
        }
        if ((i3 & 6) == 0) {
            i6 = i3 | (composerD.w(z) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if (composerD.g(((i4 & 306783379) == 306783378 && (i6 & 3) == 2) ? false : true, i4 & 1)) {
            if (d.P()) {
                d.Y(1236588022, i4, i6, "coil3.compose.AsyncImage (AsyncImage.kt:152)");
            }
            ImageRequest imageRequestM = m.m(cVar2.getModel(), hVar, composerD, (i4 >> 15) & 112);
            m.v(imageRequestM);
            int i7 = i5;
            Modifier modifierThen = modifier.then(new ContentPainterElement(imageRequestM, cVar2.getImageLoader(), cVar2.getModelEqualityDelegate(), function3, function4, i7, eVar2, hVar, f2, j0Var2, z, m.j(composerD, 0), str2, null));
            d0 d0VarF = m.f();
            int iA = g.a(composerD, 0);
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
            c0 c0VarI = composerD.i();
            g.a aVar = g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarF, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            q3.b(composerA, modifierE, aVar.f());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: bb.a
                public final Object invoke(Object obj, Object obj2) {
                    return b.e(cVar, str, modifier, function1, function2, eVar, hVar, f, j0Var, i, z, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void c(Object obj, String str, s sVar, Modifier modifier, i2.d dVar, i2.d dVar2, i2.d dVar3, Function1<? super e.c.Loading, Unit> function1, Function1<? super e.c.Success, Unit> function2, Function1<? super e.c.Error, Unit> function3, e eVar, h hVar, float f, j0 j0Var, int i, boolean z, Composer composer, int i2, int i3, int i4) throws KotlinNothingValueException {
        Modifier modifier2 = (i4 & 8) != 0 ? Modifier.a : modifier;
        i2.d dVar4 = (i4 & 16) != 0 ? null : dVar;
        i2.d dVar5 = (i4 & 32) != 0 ? null : dVar2;
        i2.d dVar6 = (i4 & 64) != 0 ? dVar5 : dVar3;
        Function1<? super e.c.Loading, Unit> function4 = (i4 & 128) != 0 ? null : function1;
        Function1<? super e.c.Success, Unit> function5 = (i4 & 256) != 0 ? null : function2;
        Function1<? super e.c.Error, Unit> function6 = (i4 & 512) != 0 ? null : function3;
        e eVarE = (i4 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? e.a.e() : eVar;
        h hVarE = (i4 & 2048) != 0 ? h.a.e() : hVar;
        float f2 = (i4 & 4096) != 0 ? 1.0f : f;
        j0 j0Var2 = (i4 & 8192) == 0 ? j0Var : null;
        int iB = (i4 & 16384) != 0 ? f.s0.b() : i;
        boolean z2 = (i4 & 32768) != 0 ? true : z;
        if (d.P()) {
            d.Y(-1128374444, i2, i3, "coil3.compose.AsyncImage (AsyncImage.kt:72)");
        }
        int i5 = i3 << 15;
        b(new c(obj, (c) composer.p(g2.c()), sVar), str, modifier2, m.r(dVar4, dVar5, dVar6), m.h(function4, function5, function6), eVarE, hVarE, f2, j0Var2, iB, z2, composer, ((i2 >> 3) & 896) | (i2 & 112) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | (234881024 & i5) | (i5 & 1879048192), (i3 >> 15) & 14);
        if (d.P()) {
            d.X();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void d(Object obj, String str, s sVar, Modifier modifier, Function1<? super e.c, ? extends e.c> function1, Function1<? super e.c, Unit> function2, e eVar, h hVar, float f, j0 j0Var, int i, boolean z, Composer composer, int i2, int i3, int i4) throws KotlinNothingValueException {
        Modifier modifier2 = (i4 & 8) != 0 ? Modifier.a : modifier;
        Function1<? super e.c, ? extends e.c> function1A = (i4 & 16) != 0 ? e.INSTANCE.a() : function1;
        Function1<? super e.c, Unit> function3 = (i4 & 32) != 0 ? null : function2;
        e eVarE = (i4 & 64) != 0 ? e.a.e() : eVar;
        h hVarE = (i4 & 128) != 0 ? h.a.e() : hVar;
        float f2 = (i4 & 256) != 0 ? 1.0f : f;
        j0 j0Var2 = (i4 & 512) != 0 ? null : j0Var;
        int iB = (i4 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? f.s0.b() : i;
        boolean z2 = (i4 & 2048) != 0 ? true : z;
        if (d.P()) {
            d.Y(40041566, i2, i3, "coil3.compose.AsyncImage (AsyncImage.kt:125)");
        }
        int i5 = i2 >> 3;
        b(new c(obj, (c) composer.p(g2.c()), sVar), str, modifier2, function1A, function3, eVarE, hVarE, f2, j0Var2, iB, z2, composer, (i2 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | (i5 & 234881024) | ((i3 << 27) & 1879048192), (i3 >> 3) & 14);
        if (d.P()) {
            d.X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final Unit e(c cVar, String str, Modifier modifier, Function1 function1, Function1 function2, e eVar, h hVar, float f, j0 j0Var, int i, boolean z, int i2, int i3, Composer composer, int i4) throws KotlinNothingValueException {
        b(cVar, str, modifier, function1, function2, eVar, hVar, f, j0Var, i, z, composer, k2.a(i2 | 1), k2.a(i3));
        return Unit.INSTANCE;
    }
}
