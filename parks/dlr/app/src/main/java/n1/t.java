package n1;

import android.content.Context;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.utils.StreamSearcher;
import hb.d0;
import j2.f;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.d;
import org.jetbrains.annotations.Nullable;
import x2.h;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a×\u0001\u0010\u001e\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0099\u0001\u0010#\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\n2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/e;", "modifier", "Ll2/d;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lib/e$c$c;", "", "onLoading", "Lib/e$c$d;", "onSuccess", "Lib/e$c$b;", "onError", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "", "clipToBounds", "b", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/e;Ll2/d;Ll2/d;Ll2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;IZLn1/m;III)V", "Lib/e$c;", "transform", "onState", "a", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;IZLn1/m;III)V", "coil-compose_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonAsyncImage.kt\ncoil3/compose/SingletonAsyncImageKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,132:1\n5#2:133\n5#2:135\n75#3:134\n75#3:136\n*S KotlinDebug\n*F\n+ 1 SingletonAsyncImage.kt\ncoil3/compose/SingletonAsyncImageKt\n*L\n65#1:133\n121#1:135\n65#1:134\n121#1:136\n*E\n"})
public final class t {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void a(@Nullable Object obj, @Nullable String str, @Nullable e eVar, @Nullable Function1<? super e.c, ? extends e.c> function1, @Nullable Function1<? super e.c, Unit> function2, @Nullable b2.e eVar2, @Nullable h hVar, float f, @Nullable j0 j0Var, int i, boolean z, @Nullable m mVar, int i2, int i3, int i4) throws KotlinNothingValueException {
        e eVar3 = (i4 & 4) != 0 ? e.a : eVar;
        Function1<? super e.c, ? extends e.c> function1A = (i4 & 8) != 0 ? e.INSTANCE.a() : function1;
        Function1<? super e.c, Unit> function3 = (i4 & 16) != 0 ? null : function2;
        b2.e eVarE = (i4 & 32) != 0 ? b2.e.a.e() : eVar2;
        h hVarE = (i4 & 64) != 0 ? h.a.e() : hVar;
        float f2 = (i4 & 128) != 0 ? 1.0f : f;
        j0 j0Var2 = (i4 & 256) != 0 ? null : j0Var;
        int iB = (i4 & 512) != 0 ? f.c0.b() : i;
        boolean z2 = (i4 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? true : z;
        if (w.P()) {
            w.Y(1976030921, i2, i3, "coil3.compose.AsyncImage (SingletonAsyncImage.kt:117)");
        }
        int i5 = i2 << 3;
        b.d(obj, str, d0.a((Context) mVar.l(AndroidCompositionLocals_androidKt.g())), eVar3, function1A, function3, eVarE, hVarE, f2, j0Var2, iB, z2, mVar, (i2 & 126) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | (234881024 & i5) | (i5 & 1879048192), ((i2 >> 27) & 14) | ((i3 << 3) & 112), 0);
        if (w.P()) {
            w.X();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void b(@Nullable Object obj, @Nullable String str, @Nullable e eVar, @Nullable d dVar, @Nullable d dVar2, @Nullable d dVar3, @Nullable Function1<? super e.c.Loading, Unit> function1, @Nullable Function1<? super e.c.Success, Unit> function2, @Nullable Function1<? super e.c.Error, Unit> function3, @Nullable b2.e eVar2, @Nullable h hVar, float f, @Nullable j0 j0Var, int i, boolean z, @Nullable m mVar, int i2, int i3, int i4) throws KotlinNothingValueException {
        e eVar3 = (i4 & 4) != 0 ? e.a : eVar;
        d dVar4 = (i4 & 8) != 0 ? null : dVar;
        d dVar5 = (i4 & 16) != 0 ? null : dVar2;
        d dVar6 = (i4 & 32) != 0 ? dVar5 : dVar3;
        Function1<? super e.c.Loading, Unit> function4 = (i4 & 64) != 0 ? null : function1;
        Function1<? super e.c.Success, Unit> function5 = (i4 & 128) != 0 ? null : function2;
        Function1<? super e.c.Error, Unit> function6 = (i4 & 256) != 0 ? null : function3;
        b2.e eVarE = (i4 & 512) != 0 ? b2.e.a.e() : eVar2;
        h hVarE = (i4 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? h.a.e() : hVar;
        float f2 = (i4 & 2048) != 0 ? 1.0f : f;
        j0 j0Var2 = (i4 & 4096) != 0 ? null : j0Var;
        int iB = (i4 & 8192) != 0 ? f.c0.b() : i;
        boolean z2 = (i4 & 16384) != 0 ? true : z;
        if (w.P()) {
            w.Y(-846727149, i2, i3, "coil3.compose.AsyncImage (SingletonAsyncImage.kt:61)");
        }
        int i5 = i2 << 3;
        int i6 = i3 << 3;
        b.c(obj, str, d0.a((Context) mVar.l(AndroidCompositionLocals_androidKt.g())), eVar3, dVar4, dVar5, dVar6, function4, function5, function6, eVarE, hVarE, f2, j0Var2, iB, z2, mVar, (i2 & 126) | (i5 & 7168) | (i5 & 57344) | (i5 & 458752) | (i5 & 3670016) | (i5 & 29360128) | (i5 & 234881024) | (i5 & 1879048192), ((i2 >> 27) & 14) | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & 57344) | (i6 & 458752), 0);
        if (w.P()) {
            w.X();
        }
    }
}
