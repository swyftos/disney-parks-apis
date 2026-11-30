package cb;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.x1;
import java.util.List;
import java.util.Map;
import k1.C0172r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.l0;
import rb.ImageRequest;
import rb.o;
import sb.Size;
import u2.c0;
import u2.d0;
import u2.e0;
import u3.r;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a_\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0005H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\"\u001a\u00020!*\u00020 H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010*\u001a\u00020(*\u00020 2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020(*\u00020 2\u0006\u0010,\u001a\u00020(H\u0000¢\u0006\u0004\b-\u0010+\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001a\u0011\u00103\u001a\u0004\u0018\u000102H\u0001¢\u0006\u0004\b3\u00104\u001a\u0017\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0002H\u0000¢\u0006\u0004\b6\u00107\u001a!\u0010<\u001a\u00020;2\u0006\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u000208H\u0002¢\u0006\u0004\b<\u0010=\"\u001a\u0010C\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u001a\u0010H\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\" \u0010O\u001a\u0004\u0018\u00010J*\u00020I8@X\u0080\u0004¢\u0006\f\u0012\u0004\bM\u0010N\u001a\u0004\bK\u0010L¨\u0006P"}, d2 = {"", "model", "Lrb/f;", "l", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Lrb/f;", "Lu2/h;", "contentScale", "m", "(Ljava/lang/Object;Lu2/h;Landroidx/compose/runtime/Composer;I)Lrb/f;", "Lsb/j;", "k", "(Lu2/h;Landroidx/compose/runtime/Composer;I)Lsb/j;", "Li2/d;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lbb/e$c;", "r", "(Li2/d;Li2/d;Li2/d;)Lkotlin/jvm/functions/Function1;", "Lbb/e$c$c;", "", "onLoading", "Lbb/e$c$d;", "onSuccess", "Lbb/e$c$b;", "onError", "h", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Lsb/f;", "p", "(Lu2/h;)Lsb/f;", "Lu3/b;", "Lsb/h;", "q", "(J)Lsb/h;", "", "Lsb/a;", "n", "(I)Lsb/a;", "", "width", "d", "(JF)F", "height", "c", "Le2/k;", "Lu3/r;", "o", "(J)J", "Lbb/h;", "j", "(Landroidx/compose/runtime/Composer;I)Lbb/h;", "request", "v", "(Lrb/f;)V", "", "name", "description", "", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "Lu2/d0;", "a", "Lu2/d0;", "f", "()Lu2/d0;", "UseMinConstraintsMeasurePolicy", "b", "J", "g", "()J", "ZeroConstraints", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/l0;", "e", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/l0;", "getDispatcher$annotations", "(Lkotlin/coroutines/CoroutineContext;)V", "dispatcher", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,253:1\n5#2:254\n5#2:268\n75#3:255\n75#3:269\n75#3:282\n75#3:301\n75#3:302\n1247#4,6:256\n1247#4,6:262\n1247#4,6:270\n1247#4,6:276\n153#5:283\n57#6:284\n61#6:287\n57#6:289\n61#6:292\n57#6:296\n61#6:299\n60#7:285\n70#7:288\n60#7:290\n70#7:293\n80#7:295\n60#7:297\n70#7:300\n22#8:286\n22#8:291\n22#8:298\n30#9:294\n*S KotlinDebug\n*F\n+ 1 utils.kt\ncoil3/compose/internal/UtilsKt\n*L\n47#1:254\n75#1:268\n47#1:255\n75#1:269\n149#1:282\n220#1:301\n221#1:302\n48#1:256,6\n68#1:262,6\n77#1:270,6\n89#1:276,6\n188#1:283\n189#1:284\n189#1:287\n209#1:289\n209#1:292\n211#1:296\n211#1:299\n189#1:285\n189#1:288\n209#1:290\n209#1:293\n209#1:295\n211#1:297\n211#1:300\n189#1:286\n209#1:291\n211#1:298\n209#1:294\n*E\n"})
public final class m {
    private static final d0 a = a.a;
    private static final long b = u3.c.b(0, 0, 0, 0, 5, (Object) null);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements d0 {
        public static final a a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v.a aVar) {
            return Unit.INSTANCE;
        }

        public final e0 e(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j) {
            return androidx.compose.ui.layout.m.q1(mVar, u3.b.n(j), u3.b.m(j), (Map) null, new Function1() { // from class: cb.l
                public final Object invoke(Object obj) {
                    return m.a.d((v.a) obj);
                }
            }, 4, (Object) null);
        }
    }

    public static final float c(long j, float f) {
        return RangesKt.coerceIn(f, u3.b.m(j), u3.b.k(j));
    }

    public static final float d(long j, float f) {
        return RangesKt.coerceIn(f, u3.b.n(j), u3.b.l(j));
    }

    public static final l0 e(CoroutineContext coroutineContext) {
        return coroutineContext.get(l0.Key);
    }

    public static final d0 f() {
        return a;
    }

    public static final long g() {
        return b;
    }

    public static final Function1<bb.e.c, Unit> h(final Function1<? super bb.e.c.Loading, Unit> function1, final Function1<? super bb.e.c.Success, Unit> function2, final Function1<? super bb.e.c.Error, Unit> function3) {
        if (function1 == null && function2 == null && function3 == null) {
            return null;
        }
        return new Function1() { // from class: cb.k
            public final Object invoke(Object obj) {
                return m.i(function1, function2, function3, (bb.e.c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit i(Function1 function1, Function1 function2, Function1 function3, bb.e.c cVar) throws NoWhenBranchMatchedException {
        if (cVar instanceof bb.e.c.Loading) {
            if (function1 != null) {
                function1.invoke(cVar);
            }
        } else if (cVar instanceof bb.e.c.Success) {
            if (function2 != null) {
                function2.invoke(cVar);
            }
        } else if (cVar instanceof bb.e.c.Error) {
            if (function3 != null) {
                function3.invoke(cVar);
            }
        } else if (!(cVar instanceof bb.e.c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static final k1.h j(Composer composer, int i) {
        k1.h hVar;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2074249623, i, -1, "coil3.compose.internal.previewHandler (utils.kt:218)");
        }
        if (((Boolean) composer.p(x1.a())).booleanValue()) {
            composer.v(2019071620);
            hVar = (k1.h) composer.p(C0172r.c());
            composer.t();
        } else {
            composer.v(2019129125);
            composer.t();
            hVar = null;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return hVar;
    }

    private static final sb.j k(u2.h hVar, Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-894086142, i, -1, "coil3.compose.internal.rememberSizeResolver (utils.kt:86)");
        }
        boolean zAreEqual = Intrinsics.areEqual(hVar, u2.h.a.g());
        boolean zW = composer.w(zAreEqual);
        Object objO = composer.O();
        if (zW || objO == Composer.a.a()) {
            objO = zAreEqual ? sb.j.c : new k1.j();
            composer.I(objO);
        }
        sb.j jVar = (sb.j) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jVar;
    }

    public static final ImageRequest l(Object obj, Composer composer, int i) {
        composer.v(1319639034);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1319639034, i, -1, "coil3.compose.internal.requestOf (utils.kt:42)");
        }
        if (obj instanceof ImageRequest) {
            composer.v(1530922508);
            ImageRequest imageRequest = (ImageRequest) obj;
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return imageRequest;
        }
        composer.v(1530961754);
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        boolean zChanged = composer.changed(context) | composer.changed(obj);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = new ImageRequest.a(context).c(obj).a();
            composer.I(objO);
        }
        ImageRequest imageRequest2 = (ImageRequest) objO;
        composer.t();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return imageRequest2;
    }

    public static final ImageRequest m(Object obj, u2.h hVar, Composer composer, int i) {
        composer.v(-329318062);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-329318062, i, -1, "coil3.compose.internal.requestOfWithSizeResolver (utils.kt:61)");
        }
        if (!(obj instanceof ImageRequest)) {
            composer.v(-1008549326);
            Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
            sb.j jVarK = k(hVar, composer, (i >> 3) & 14);
            boolean zChanged = composer.changed(context) | composer.changed(obj) | composer.changed(jVarK);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new ImageRequest.a(context).c(obj).s(jVarK).a();
                composer.I(objO);
            }
            ImageRequest imageRequest = (ImageRequest) objO;
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return imageRequest;
        }
        composer.v(-1008895720);
        ImageRequest imageRequest2 = (ImageRequest) obj;
        if (imageRequest2.getDefined().getSizeResolver() != null) {
            composer.v(-1008855668);
            composer.t();
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return imageRequest2;
        }
        composer.v(-1008807494);
        sb.j jVarK2 = k(hVar, composer, (i >> 3) & 14);
        boolean zChanged2 = composer.changed(imageRequest2) | composer.changed(jVarK2);
        Object objO2 = composer.O();
        if (zChanged2 || objO2 == Composer.a.a()) {
            objO2 = ImageRequest.A(imageRequest2, null, 1, null).s(jVarK2).a();
            composer.I(objO2);
        }
        ImageRequest imageRequest3 = (ImageRequest) objO2;
        composer.t();
        composer.t();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return imageRequest3;
    }

    private static final sb.a n(int i) {
        return i != Integer.MAX_VALUE ? sb.a.C0095a.a(sb.b.a(i)) : sb.a.b.a;
    }

    public static final long o(long j) {
        int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (j >> 32)));
        return r.c((((long) MathKt.roundToInt(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iRoundToInt) << 32));
    }

    public static final sb.f p(u2.h hVar) {
        u2.h.a aVar = u2.h.a;
        return (Intrinsics.areEqual(hVar, aVar.e()) || Intrinsics.areEqual(hVar, aVar.f())) ? sb.f.FIT : sb.f.FILL;
    }

    public static final Size q(long j) {
        return new Size(n(u3.b.l(j)), n(u3.b.k(j)));
    }

    public static final Function1<bb.e.c, bb.e.c> r(final i2.d dVar, final i2.d dVar2, final i2.d dVar3) {
        return (dVar == null && dVar2 == null && dVar3 == null) ? k1.e.INSTANCE.a() : new Function1() { // from class: cb.j
            public final Object invoke(Object obj) {
                return m.s(dVar, dVar3, dVar2, (bb.e.c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bb.e.c s(i2.d dVar, i2.d dVar2, i2.d dVar3, bb.e.c cVar) {
        bb.e.c cVar2;
        if (cVar instanceof bb.e.c.Loading) {
            bb.e.c.Loading loading = (bb.e.c.Loading) cVar;
            return dVar != null ? loading.a(dVar) : loading;
        }
        if (cVar instanceof bb.e.c.Error) {
            bb.e.c.Error error = (bb.e.c.Error) cVar;
            if (error.getResult().getThrowable() instanceof o) {
                if (dVar2 != null) {
                    return bb.e.c.Error.c(error, dVar2, null, 2, null);
                }
            } else if (dVar3 != null) {
                return bb.e.c.Error.c(error, dVar3, null, 2, null);
            }
        }
        cVar2 = cVar;
        return cVar2;
    }

    private static final Void t(String str, String str2) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + str2);
    }

    static /* synthetic */ Void u(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "If you wish to display this " + str + ", use androidx.compose.foundation.Image.";
        }
        return t(str, str2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final void v(ImageRequest imageRequest) throws KotlinNothingValueException {
        Object data = imageRequest.getData();
        if (data instanceof ImageRequest.a) {
            t("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw new KotlinNothingValueException();
        }
        if (data instanceof z0) {
            u("ImageBitmap", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof j2.d) {
            u("ImageVector", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof i2.d) {
            u("Painter", null, 2, null);
            throw new KotlinNothingValueException();
        }
        n.a(imageRequest);
    }
}
