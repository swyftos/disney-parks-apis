package p009o0;

import androidx.compose.foundation.y0;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.a3;
import com.baidu.location.LocationConst;
import e0.m;
import e2.g;
import g3.SpanStyle;
import g3.TextLayoutInput;
import g3.TextLayoutResult;
import g3.e;
import g3.k;
import g3.l;
import g3.v2;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.p0;
import p004d3.a0;
import p004d3.e0;
import p004d3.f0;
import p004d3.u;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.o1;
import q2.v;
import q2.w;
import u3.d;
import u3.n;
import u3.p;
import u3.q;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J@\u0010'\u001a\u00020\u001e2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010!\"\u0004\u0018\u00010\u00012\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0002\b%H\u0003¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001eH\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010,R/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010:\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010.\u001a\u0004\b8\u0010,\"\u0004\b9\u0010\u0005R+\u0010>\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0002\b%0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lo0/o5;", "", "Lg3/e;", "initialText", "<init>", "(Lg3/e;)V", "Landroidx/compose/ui/Modifier;", "Lg3/e$d;", "Lg3/k;", "Landroidx/compose/foundation/text/LinkRange;", "link", "J", "(Landroidx/compose/ui/Modifier;Lg3/e$d;)Landroidx/compose/ui/Modifier;", "A", "Landroidx/compose/ui/graphics/x1;", "I", "(Lg3/e$d;)Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/ui/graphics/k1;", "G", "(Lg3/e$d;)Landroidx/compose/ui/graphics/k1;", "Lg3/u2;", "textLayoutResult", "z", "(Lg3/e$d;Lg3/u2;)Lg3/e$d;", "Lg3/j2;", "other", "F", "(Lg3/j2;Lg3/j2;)Lg3/j2;", "Landroidx/compose/ui/platform/a3;", "uriHandler", "", "E", "(Lg3/k;Landroidx/compose/ui/platform/a3;)V", "", "keys", "Lkotlin/Function1;", "Lo0/h3;", "Lkotlin/ExtensionFunctionType;", "block", "s", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "n", "(Landroidx/compose/runtime/Composer;I)V", "y", "()Lg3/e;", "a", "Lg3/e;", "getInitialText$foundation_release", "<set-?>", "b", "Lk1/o1;", "D", "()Lg3/u2;", "H", "(Lg3/u2;)V", "c", "getText$foundation_release", "setText$foundation_release", "text", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "d", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "annotators", "Lkotlin/Function0;", "", "C", "()Lkotlin/jvm/functions/Function0;", "shouldMeasureLinks", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLinkScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,382:1\n85#2:383\n117#2,2:384\n30#3:386\n53#4,3:387\n150#5:390\n75#6:391\n35#7,3:392\n39#7:431\n35#7,5:432\n1282#8,6:395\n1282#8,6:401\n1282#8,6:407\n1282#8,6:413\n1282#8,6:419\n1282#8,6:425\n1282#8,6:437\n66#9,5:443\n*S KotlinDebug\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n*L\n66#1:383\n66#1:384,2\n180#1:386\n180#1:387,3\n180#1:390\n216#1:391\n219#1:392,3\n219#1:431\n307#1:432,5\n221#1:395,6\n225#1:401,6\n235#1:407,6\n244#1:413,6\n247#1:419,6\n257#1:425,6\n317#1:437,6\n319#1:443,5\n*E\n"})
public final class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e initialText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o1 textLayoutResult = k0.d(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<Function1<h3, Unit>> annotators = d0.f();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", f = "TextLinkScope.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20263j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ t2 f20264k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t2 t2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20264k = t2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20264k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f20263j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                t2 t2Var = this.f20264k;
                this.f20263j = 1;
                if (t2Var.e(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"o0/o5$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n*L\n1#1,69:1\n319#2:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f20266b;

        public b(Function1 function1) {
            this.f20266b = function1;
        }

        @Override // p008k1.m0
        public void dispose() {
            o5.this.annotators.remove(this.f20266b);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"o0/o5$c", "Landroidx/compose/ui/graphics/x1;", "Le2/k;", "size", "Lu3/t;", "layoutDirection", "Lu3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLu3/t;Lu3/d;)Landroidx/compose/ui/graphics/g1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements x1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k1 f20267a;

        c(k1 k1Var) {
            this.f20267a = k1Var;
        }

        @Override // androidx.compose.ui.graphics.x1
        public g1 a(long size, t layoutDirection, d density) {
            return new g1.a(this.f20267a);
        }
    }

    public o5(e eVar) {
        this.initialText = eVar;
        this.text = eVar.a(new Function1() { // from class: o0.b5
            public final Object invoke(Object obj) {
                return o5.w((e.Range) obj);
            }
        });
    }

    private final Modifier A(Modifier modifier, final e.Range<k> range) {
        return w0.a(modifier, new Function1() { // from class: o0.k5
            public final Object invoke(Object obj) {
                return o5.B(this.f20138a, range, (x0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(o5 o5Var, e.Range range, x0 x0Var) {
        x1 x1VarI = o5Var.I(range);
        if (x1VarI != null) {
            x0Var.B0(x1VarI);
            x0Var.i(true);
        }
        return Unit.INSTANCE;
    }

    private final void E(k link, a3 uriHandler) {
        l linkInteractionListener;
        if (!(link instanceof k.b)) {
            if (!(link instanceof k.a) || (linkInteractionListener = ((k.a) link).getLinkInteractionListener()) == null) {
                return;
            }
            linkInteractionListener.a(link);
            return;
        }
        l linkInteractionListener2 = ((k.b) link).getLinkInteractionListener();
        if (linkInteractionListener2 != null) {
            linkInteractionListener2.a(link);
        } else {
            try {
                uriHandler.a(((k.b) link).getUrl());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    private final SpanStyle F(SpanStyle spanStyle, SpanStyle spanStyle2) {
        SpanStyle spanStyleX;
        return (spanStyle == null || (spanStyleX = spanStyle.x(spanStyle2)) == null) ? spanStyle2 : spanStyleX;
    }

    private final k1 G(e.Range<k> link) {
        TextLayoutResult textLayoutResultD;
        e.Range<k> rangeZ;
        if (!((Boolean) C().invoke()).booleanValue() || (textLayoutResultD = D()) == null || (rangeZ = z(link, textLayoutResultD)) == null) {
            return null;
        }
        k1 k1VarZ = textLayoutResultD.z(rangeZ.h(), rangeZ.f());
        g gVarD = textLayoutResultD.d(rangeZ.h());
        k1VarZ.g(e2.e.e(e2.e.e((((long) Float.floatToRawIntBits(textLayoutResultD.q(rangeZ.h()) == textLayoutResultD.q(rangeZ.f() + (-1)) ? Math.min(textLayoutResultD.d(rangeZ.f() - 1).getLeft(), gVarD.getLeft()) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(gVarD.getTop())) & 4294967295L)) ^ (-9223372034707292160L)));
        return k1VarZ;
    }

    private final x1 I(e.Range<k> link) {
        k1 k1VarG = G(link);
        if (k1VarG != null) {
            return new c(k1VarG);
        }
        return null;
    }

    private final Modifier J(Modifier modifier, final e.Range<k> range) {
        return modifier.then(new v5(new w5() { // from class: o0.n5
            @Override // p009o0.w5
            public final t5 a(u5 u5Var) {
                return o5.K(this.f20242a, range, u5Var);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t5 K(o5 o5Var, e.Range range, u5 u5Var) {
        TextLayoutResult textLayoutResultD = o5Var.D();
        if (textLayoutResultD == null) {
            return u5Var.a(0, 0, new Function0() { // from class: o0.c5
                public final Object invoke() {
                    return o5.L();
                }
            });
        }
        e.Range<k> rangeZ = o5Var.z(range, textLayoutResultD);
        if (rangeZ == null) {
            return u5Var.a(0, 0, new Function0() { // from class: o0.d5
                public final Object invoke() {
                    return o5.M();
                }
            });
        }
        final p pVarB = q.b(textLayoutResultD.z(rangeZ.h(), rangeZ.f()).getBounds());
        return u5Var.a(pVarB.k(), pVarB.f(), new Function0() { // from class: o0.e5
            public final Object invoke() {
                return o5.N(pVarB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n L() {
        return n.c(n.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n M() {
        return n.c(n.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n N(p pVar) {
        return n.c(pVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(f0 f0Var) {
        e0<Unit> e0VarX = a0.f11719a.x();
        Unit unit = Unit.INSTANCE;
        f0Var.c(e0VarX, unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(o5 o5Var, e.Range range, a3 a3Var) {
        o5Var.E((k) range.g(), a3Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(o5 o5Var, e.Range range, t2 t2Var, h3 h3Var) {
        v2 styles;
        v2 styles2;
        v2 styles3;
        v2 styles4 = ((k) range.g()).getStyles();
        SpanStyle pressedStyle = null;
        SpanStyle spanStyleF = o5Var.F(o5Var.F(styles4 != null ? styles4.getStyle() : null, (!t2Var.f() || (styles3 = ((k) range.g()).getStyles()) == null) ? null : styles3.getFocusedStyle()), (!t2Var.g() || (styles2 = ((k) range.g()).getStyles()) == null) ? null : styles2.getHoveredStyle());
        if (t2Var.h() && (styles = ((k) range.g()).getStyles()) != null) {
            pressedStyle = styles.getPressedStyle();
        }
        h3Var.c(range, o5Var.F(spanStyleF, pressedStyle));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(o5 o5Var, int i6, Composer composer, int i7) {
        o5Var.n(composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private final void s(final Object[] objArr, final Function1<? super h3, Unit> function1, Composer composer, final int i6) {
        Composer composerD = composer.D(-2083052099);
        int i7 = (i6 & 48) == 0 ? (composerD.R(function1) ? 32 : 16) | i6 : i6;
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(this) ? 256 : 128;
        }
        composerD.T(-358305778, Integer.valueOf(objArr.length));
        int i8 = i7 | (composerD.z(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i8 |= composerD.R(obj) ? 4 : 0;
        }
        composerD.Y();
        if ((i8 & 14) == 0) {
            i8 |= 2;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2083052099, i8, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:315)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(function1);
            spreadBuilder.addSpread(objArr);
            Object[] array = spreadBuilder.toArray(new Object[spreadBuilder.size()]);
            boolean zR = composerD.R(this) | ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: o0.l5
                    public final Object invoke(Object obj2) {
                        return o5.t(this.f20171a, function1, (n0) obj2);
                    }
                };
                composerD.I(objO);
            }
            p008k1.Function0.d(array, (Function1) objO, composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.m5
                public final Object invoke(Object obj2, Object obj3) {
                    return o5.u(this.f20201a, objArr, function1, i6, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 t(o5 o5Var, Function1 function1, n0 n0Var) {
        o5Var.annotators.add(function1);
        return o5Var.new b(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(o5 o5Var, Object[] objArr, Function1 function1, int i6, Composer composer, int i7) {
        o5Var.s(objArr, function1, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(o5 o5Var) {
        TextLayoutInput layoutInput;
        e eVar = o5Var.text;
        TextLayoutResult textLayoutResultD = o5Var.D();
        return Intrinsics.areEqual(eVar, (textLayoutResultD == null || (layoutInput = textLayoutResultD.getLayoutInput()) == null) ? null : layoutInput.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(e.Range range) {
        SpanStyle spanStyle;
        if (range.g() instanceof k) {
            Object objG = range.g();
            Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
            if (!p5.b(((k) objG).getStyles())) {
                Object objG2 = range.g();
                Intrinsics.checkNotNull(objG2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                v2 styles = ((k) objG2).getStyles();
                if (styles == null || (spanStyle = styles.getStyle()) == null) {
                    spanStyle = new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65535, null);
                }
                return CollectionsKt.arrayListOf(new e.Range[]{range, new e.Range(spanStyle, range.h(), range.f())});
            }
        }
        return CollectionsKt.arrayListOf(new e.Range[]{range});
    }

    private final e.Range<k> z(e.Range<k> link, TextLayoutResult textLayoutResult) {
        int iP = TextLayoutResult.p(textLayoutResult, textLayoutResult.n() - 1, false, 2, null);
        if (link.h() < iP) {
            return e.Range.e(link, null, 0, Math.min(link.f(), iP), null, 11, null);
        }
        return null;
    }

    public final Function0<Boolean> C() {
        return new Function0() { // from class: o0.j5
            public final Object invoke() {
                return Boolean.valueOf(o5.v(this.f20106a));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextLayoutResult D() {
        return (TextLayoutResult) this.textLayoutResult.getValue();
    }

    public final void H(TextLayoutResult textLayoutResult) {
        this.textLayoutResult.setValue(textLayoutResult);
    }

    public final void n(Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(1154651354);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(this) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        int i8 = 1;
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1154651354, i7, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:214)");
            }
            final a3 a3Var = (a3) composerD.p(androidx.compose.ui.platform.g1.r());
            e eVar = this.text;
            List<e.Range<k>> listE = eVar.e(0, eVar.length());
            int size = listE.size();
            int i9 = 0;
            while (i9 < size) {
                final e.Range<k> range = listE.get(i9);
                if (range.h() != range.f()) {
                    composerD.v(725478935);
                    Object objO = composerD.O();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = e0.l.a();
                        composerD.I(objO);
                    }
                    m mVar = (m) objO;
                    Modifier modifierA = A(Modifier.INSTANCE, range);
                    Object objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new Function1() { // from class: o0.f5
                            public final Object invoke(Object obj) {
                                return o5.o((f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierB = w.b(y0.b(J(u.f(modifierA, false, (Function1) objO2, i8, null), range), mVar, false, 2, null), v.INSTANCE.b(), false, 2, null);
                    boolean zR = composerD.R(this) | composerD.changed(range) | composerD.R(a3Var);
                    Object objO3 = composerD.O();
                    if (zR || objO3 == companion.a()) {
                        objO3 = new Function0() { // from class: o0.g5
                            public final Object invoke() {
                                return o5.p(this.f20051a, range, a3Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    androidx.compose.foundation.layout.p.b(z.l(modifierB, mVar, null, false, null, null, null, null, null, false, (Function0) objO3, 508, null), composerD, 0);
                    if (p5.b(range.g().getStyles())) {
                        composerD.v(728331710);
                        composerD.t();
                    } else {
                        composerD.v(726303039);
                        Object objO4 = composerD.O();
                        if (objO4 == companion.a()) {
                            objO4 = new t2(mVar);
                            composerD.I(objO4);
                        }
                        final t2 t2Var = (t2) objO4;
                        Unit unit = Unit.INSTANCE;
                        Object objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new a(t2Var, null);
                            composerD.I(objO5);
                        }
                        p008k1.Function0.g(unit, (Function2) objO5, composerD, 6);
                        Boolean boolValueOf = Boolean.valueOf(t2Var.g());
                        Boolean boolValueOf2 = Boolean.valueOf(t2Var.f());
                        Boolean boolValueOf3 = Boolean.valueOf(t2Var.h());
                        v2 styles = range.g().getStyles();
                        SpanStyle style = styles != null ? styles.getStyle() : null;
                        v2 styles2 = range.g().getStyles();
                        SpanStyle focusedStyle = styles2 != null ? styles2.getFocusedStyle() : null;
                        v2 styles3 = range.g().getStyles();
                        SpanStyle hoveredStyle = styles3 != null ? styles3.getHoveredStyle() : null;
                        v2 styles4 = range.g().getStyles();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, style, focusedStyle, hoveredStyle, styles4 != null ? styles4.getPressedStyle() : null};
                        boolean zR2 = composerD.R(this) | composerD.changed(range);
                        Object objO6 = composerD.O();
                        if (zR2 || objO6 == companion.a()) {
                            objO6 = new Function1() { // from class: o0.h5
                                public final Object invoke(Object obj) {
                                    return o5.q(this.f20069a, range, t2Var, (h3) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        s(objArr, (Function1) objO6, composerD, (i7 << 6) & 896);
                        composerD.t();
                    }
                    composerD.t();
                } else {
                    composerD.v(728345598);
                    composerD.t();
                }
                i9++;
                i8 = 1;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.i5
                public final Object invoke(Object obj, Object obj2) {
                    return o5.r(this.f20098a, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final e y() {
        e styledText;
        if (this.annotators.isEmpty()) {
            styledText = this.text;
        } else {
            h3 h3Var = new h3(this.text);
            SnapshotStateList<Function1<h3, Unit>> snapshotStateList = this.annotators;
            int size = snapshotStateList.size();
            for (int i6 = 0; i6 < size; i6++) {
                snapshotStateList.get(i6).invoke(h3Var);
            }
            styledText = h3Var.getStyledText();
        }
        this.text = styledText;
        return styledText;
    }
}
