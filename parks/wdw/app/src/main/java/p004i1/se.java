package p004i1;

import a0.h0;
import a0.k;
import a0.o;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import j1.a2;
import j1.b2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.y2;
import p008n1.z4;
import v1.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *N\b\u0002\u0010#\"#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u00042#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006$"}, d2 = {"Li1/te;", "hostState", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Li1/ie;", "", "snackbar", "f", "(Li1/te;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Li1/ke;", "", "hasAction", "Landroidx/compose/ui/platform/h;", "accessibilityManager", "", "m", "(Li1/ke;ZLandroidx/compose/ui/platform/h;)J", "current", "content", "d", "(Li1/ie;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "La0/k;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Ln1/v4;", "j", "(La0/k;ZLkotlin/jvm/functions/Function0;Ln1/m;II)Ln1/v4;", "l", "(La0/k;ZLn1/m;I)Ln1/v4;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n75#2:424\n1282#3,6:425\n1282#3,6:432\n1282#3,6:504\n1282#3,6:510\n1282#3,6:516\n1282#3,6:522\n1282#3,6:528\n78#4:431\n150#5,3:438\n34#5,6:441\n153#5:447\n197#5,2:448\n34#5,6:450\n199#5:456\n34#5,6:494\n70#6:457\n67#6,9:458\n77#6:503\n79#7,6:467\n86#7,3:482\n89#7,2:491\n93#7:502\n347#8,9:473\n356#8:493\n357#8,2:500\n4206#9,6:485\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n*L\n223#1:424\n224#1:425,6\n329#1:432,6\n405#1:504,6\n407#1:510,6\n408#1:516,6\n417#1:522,6\n418#1:528,6\n328#1:431\n332#1:438,3\n332#1:441,6\n332#1:447\n337#1:448,2\n337#1:450,6\n337#1:456\n383#1:494,6\n381#1:457\n381#1:458,9\n381#1:503\n381#1:467,6\n381#1:482,3\n381#1:491,2\n381#1:502\n381#1:473,9\n381#1:493\n381#1:500,2\n381#1:485,6\n*E\n"})
public final class se {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n1282#2,6:424\n1282#2,6:430\n70#3:436\n67#3,9:437\n77#3:476\n79#4,6:446\n86#4,3:461\n89#4,2:470\n93#4:475\n347#5,9:452\n356#5,3:472\n4206#6,6:464\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n*L\n345#1:424,6\n365#1:430,6\n359#1:436\n359#1:437,9\n359#1:476\n359#1:446,6\n359#1:461,3\n359#1:470,2\n359#1:475\n359#1:452,9\n359#1:472,3\n359#1:464,6\n*E\n"})
    static final class a implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ie f14516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ie f14517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f7<ie> f14518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f14519d;

        a(ie ieVar, ie ieVar2, f7<ie> f7Var, String str) {
            this.f14516a = ieVar;
            this.f14517b = ieVar2;
            this.f14518c = f7Var;
            this.f14519d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(final ie ieVar, f7 f7Var) {
            if (!Intrinsics.areEqual(ieVar, f7Var.getCurrent())) {
                CollectionsKt.removeAll(f7Var.b(), new Function1() { // from class: i1.re
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(se.a.g(ieVar, (FadeInFadeOutAnimationItem) obj));
                    }
                });
                y2 scope = f7Var.getScope();
                if (scope != null) {
                    scope.invalidate();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(ie ieVar, FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
            return Intrinsics.areEqual(fadeInFadeOutAnimationItem.c(), ieVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(boolean z5, String str, final ie ieVar, g0 g0Var) {
            if (z5) {
                d0.l0(g0Var, g.INSTANCE.b());
            }
            d0.m(g0Var, null, new Function0() { // from class: i1.qe
                public final Object invoke() {
                    return Boolean.valueOf(se.a.i(ieVar));
                }
            }, 1, null);
            d0.m0(g0Var, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(ie ieVar) {
            ieVar.dismiss();
            return true;
        }

        public final void e(Function2<? super m, ? super Integer, Unit> function2, m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | (mVar.P(function2) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!mVar.e((i7 & 19) != 18, i7 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1952400805, i7, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
            }
            final boolean zAreEqual = Intrinsics.areEqual(this.f14516a, this.f14517b);
            h0 h0VarB = s9.b(b0.FastEffects, mVar, 6);
            boolean zChanged = mVar.changed(this.f14516a) | mVar.P(this.f14518c);
            final ie ieVar = this.f14516a;
            final f7<ie> f7Var = this.f14518c;
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = new Function0() { // from class: i1.oe
                    public final Object invoke() {
                        return se.a.f(ieVar, f7Var);
                    }
                };
                mVar.G(objN);
            }
            v4 v4VarJ = se.j(h0VarB, zAreEqual, (Function0) objN, mVar, 0, 0);
            v4 v4VarL = se.l(s9.b(b0.FastSpatial, mVar, 6), zAreEqual, mVar, 0);
            androidx.compose.ui.e eVarB = w0.b(androidx.compose.ui.e.INSTANCE, (124895 & 1) != 0 ? 1.0f : ((Number) v4VarL.getValue()).floatValue(), (124895 & 2) != 0 ? 1.0f : ((Number) v4VarL.getValue()).floatValue(), (124895 & 4) == 0 ? ((Number) v4VarJ.getValue()).floatValue() : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : null, (124895 & NotificationCompat.FLAG_BUBBLE) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? y0.a() : 0L, (32768 & 124895) != 0 ? y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
            boolean zT = mVar.t(zAreEqual) | mVar.changed(this.f14516a) | mVar.changed(this.f14519d);
            final String str = this.f14519d;
            final ie ieVar2 = this.f14516a;
            Object objN2 = mVar.N();
            if (zT || objN2 == m.INSTANCE.a()) {
                objN2 = new Function1() { // from class: i1.pe
                    public final Object invoke(Object obj) {
                        return se.a.h(zAreEqual, str, ieVar2, (g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarF = u.f(eVarB, false, (Function1) objN2, 1, null);
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            function2.invoke(mVar, Integer.valueOf(i7 & 14));
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            e((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<ie, m, Integer, Unit> f14520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ie f14521b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super ie, ? super m, ? super Integer, Unit> function3, ie ieVar) {
            this.f14520a = function3;
            this.f14521b = ieVar;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1893791890, i6, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:382)");
            }
            Function3<ie, m, Integer, Unit> function3 = this.f14520a;
            ie ieVar = this.f14521b;
            Intrinsics.checkNotNull(ieVar);
            function3.invoke(ieVar, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14522o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ie f14523p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.h f14524q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ie ieVar, androidx.compose.ui.platform.h hVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f14523p = ieVar;
            this.f14524q = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f14523p, this.f14524q, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14522o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ie ieVar = this.f14523p;
                if (ieVar != null) {
                    long jM = se.m(ieVar.getVisuals().getDuration(), this.f14523p.getVisuals().getActionLabel() != null, this.f14524q);
                    this.f14522o = 1;
                    if (z0.b(jM, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f14523p.dismiss();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14525a;

        static {
            int[] iArr = new int[ke.values().length];
            try {
                iArr[ke.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ke.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ke.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14525a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14526o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f14527p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f14528q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f14529r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14530s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(a0.b<Float, o> bVar, boolean z5, k<Float> kVar, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f14527p = bVar;
            this.f14528q = z5;
            this.f14529r = kVar;
            this.f14530s = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f14527p, this.f14528q, this.f14529r, this.f14530s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            e eVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14526o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, o> bVar = this.f14527p;
                Float fBoxFloat = Boxing.boxFloat(this.f14528q ? 1.0f : 0.0f);
                k<Float> kVar = this.f14529r;
                this.f14526o = 1;
                eVar = this;
                if (a0.b.g(bVar, fBoxFloat, kVar, null, null, eVar, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                eVar = this;
            }
            eVar.f14530s.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14531o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f14532p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f14533q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f14534r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(a0.b<Float, o> bVar, boolean z5, k<Float> kVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f14532p = bVar;
            this.f14533q = z5;
            this.f14534r = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f14532p, this.f14533q, this.f14534r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14531o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, o> bVar = this.f14532p;
                Float fBoxFloat = Boxing.boxFloat(this.f14533q ? 1.0f : 0.8f);
                k<Float> kVar = this.f14534r;
                this.f14531o = 1;
                if (a0.b.g(bVar, fBoxFloat, kVar, null, null, this, 12, null) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb A[LOOP:0: B:52:0x00c9->B:53:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0105 A[LOOP:1: B:58:0x0103->B:59:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    /* JADX WARN: Code duplicated, block: B:73:0x0196  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9 A[LOOP:2: B:75:0x01c7->B:76:0x01c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    /* JADX WARN: Code duplicated, block: B:80:0x0209  */
    /* JADX WARN: Code duplicated, block: B:83:0x0213  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    private static final void d(final ie ieVar, androidx.compose.ui.e eVar, final Function3<? super ie, ? super m, ? super Integer, Unit> function3, m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z5;
        androidx.compose.ui.e eVar3;
        w3 w3VarC;
        String strB;
        Object objN;
        f7 f7Var;
        int iA;
        Function0<z2.g> function0A;
        m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        List listB;
        int size;
        int i10;
        List listB2;
        ArrayList arrayList;
        int size2;
        int i11;
        List mutableList;
        List listB3;
        List listB4;
        int size3;
        int i12;
        m mVarA2 = mVar.A(-977568115);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(ieVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i13 = i7 & 2;
        if (i13 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA2.P(function3)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            if ((i8 & 147) != 146) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i13 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(-977568115, i8, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
                }
                a2.Companion companion = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_snackbar_pane_title), mVarA2, 0);
                objN = mVarA2.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new f7();
                    mVarA2.G(objN);
                }
                f7Var = (f7) objN;
                if (Intrinsics.areEqual(ieVar, f7Var.getCurrent())) {
                    mVarA2.s(1443908949);
                    mVarA2.q();
                } else {
                    mVarA2.s(1154891761);
                    f7Var.d(ieVar);
                    listB2 = f7Var.b();
                    arrayList = new ArrayList(listB2.size());
                    size2 = listB2.size();
                    for (i11 = 0; i11 < size2; i11++) {
                        arrayList.add((ie) ((FadeInFadeOutAnimationItem) listB2.get(i11)).c());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    if (!mutableList.contains(ieVar)) {
                        mutableList.add(ieVar);
                    }
                    f7Var.b().clear();
                    listB3 = z3.b.b(mutableList);
                    listB4 = f7Var.b();
                    size3 = listB3.size();
                    i12 = 0;
                    while (i12 < size3) {
                        ie ieVar2 = (ie) listB3.get(i12);
                        listB4.add(new FadeInFadeOutAnimationItem(ieVar2, v.e(-1952400805, true, new a(ieVar2, ieVar, f7Var, strB), mVarA2, 54)));
                        i12++;
                        strB = strB;
                    }
                    mVarA2.q();
                }
                x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                iA = h.a(mVarA2, 0);
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar3);
                z2.g.Companion companion2 = z2.g.INSTANCE;
                function0A = companion2.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                f7Var.e(h.c(mVarA2, 0));
                mVarA2.s(-1888182177);
                listB = f7Var.b();
                size = listB.size();
                for (i10 = 0; i10 < size; i10++) {
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) listB.get(i10);
                    ie ieVar3 = (ie) fadeInFadeOutAnimationItem.a();
                    Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> function3B = fadeInFadeOutAnimationItem.b();
                    mVarA2.R(1325010085, ieVar3);
                    function3B.invoke(v.e(-1893791890, true, new b(function3, ieVar3), mVarA2, 54), mVarA2, 6);
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar4 = eVar3;
                w3VarC.a(new Function2() { // from class: i1.me
                    public final Object invoke(Object obj, Object obj2) {
                        return se.e(ieVar, eVar4, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA2.P(function3)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        if ((i8 & 147) != 146) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            if (i13 != 0) {
                eVar3 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(-977568115, i8, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
            }
            a2.Companion companion3 = a2.INSTANCE;
            strB = b2.b(a2.a(wa.m3c_snackbar_pane_title), mVarA2, 0);
            objN = mVarA2.N();
            if (objN == m.INSTANCE.a()) {
                objN = new f7();
                mVarA2.G(objN);
            }
            f7Var = (f7) objN;
            if (Intrinsics.areEqual(ieVar, f7Var.getCurrent())) {
                mVarA2.s(1154891761);
                f7Var.d(ieVar);
                listB2 = f7Var.b();
                arrayList = new ArrayList(listB2.size());
                size2 = listB2.size();
                while (i11 < size2) {
                    arrayList.add((ie) ((FadeInFadeOutAnimationItem) listB2.get(i11)).c());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                if (!mutableList.contains(ieVar)) {
                    mutableList.add(ieVar);
                }
                f7Var.b().clear();
                listB3 = z3.b.b(mutableList);
                listB4 = f7Var.b();
                size3 = listB3.size();
                i12 = 0;
                while (i12 < size3) {
                    ie ieVar4 = (ie) listB3.get(i12);
                    listB4.add(new FadeInFadeOutAnimationItem(ieVar4, v.e(-1952400805, true, new a(ieVar4, ieVar, f7Var, strB), mVarA2, 54)));
                    i12++;
                    strB = strB;
                }
                mVarA2.q();
            } else {
                mVarA2.s(1443908949);
                mVarA2.q();
            }
            x2.d0 d0VarI2 = q.i(b2.e.INSTANCE.o(), false);
            iA = h.a(mVarA2, 0);
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar3);
            z2.g.Companion companion4 = z2.g.INSTANCE;
            function0A = companion4.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI2, companion4.e());
            z4.b(mVarA, i0VarF2, companion4.g());
            function2B = companion4.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion4.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3814a;
            f7Var.e(h.c(mVarA2, 0));
            mVarA2.s(-1888182177);
            listB = f7Var.b();
            size = listB.size();
            while (i10 < size) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (FadeInFadeOutAnimationItem) listB.get(i10);
                ie ieVar5 = (ie) fadeInFadeOutAnimationItem2.a();
                Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> function3B2 = fadeInFadeOutAnimationItem2.b();
                mVarA2.R(1325010085, ieVar5);
                function3B2.invoke(v.e(-1893791890, true, new b(function3, ieVar5), mVarA2, 54), mVarA2, 6);
                mVarA2.W();
            }
            mVarA2.q();
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar5 = eVar3;
            w3VarC.a(new Function2() { // from class: i1.me
                public final Object invoke(Object obj, Object obj2) {
                    return se.e(ieVar, eVar5, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(ie ieVar, androidx.compose.ui.e eVar, Function3 function3, int i6, int i7, m mVar, int i8) {
        d(ieVar, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f(@NotNull final te teVar, @Nullable androidx.compose.ui.e eVar, @Nullable Function3<? super ie, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        final androidx.compose.ui.e eVar2;
        final Function3<? super ie, ? super m, ? super Integer, Unit> function4;
        m mVarA = mVar.A(-1077081618);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(teVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVar3 = eVar;
            if (i10 != 0) {
                function3 = o2.f13867a.a();
            }
            if (w.P()) {
                w.Y(-1077081618, i8, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)");
            }
            ie ieVarB = teVar.b();
            androidx.compose.ui.platform.h hVar = (androidx.compose.ui.platform.h) mVarA.l(g1.c());
            boolean zChanged = mVarA.changed(ieVarB) | mVarA.P(hVar);
            Object objN = mVarA.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = new c(ieVarB, hVar, null);
                mVarA.G(objN);
            }
            p008n1.Function0.g(ieVarB, (Function2) objN, mVarA, 0);
            Function3<? super ie, ? super m, ? super Integer, Unit> function5 = function3;
            d(teVar.b(), eVar3, function5, mVarA, i8 & 1008, 0);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
            function4 = function5;
        } else {
            mVarA.n();
            eVar2 = eVar;
            function4 = function3;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.le
                public final Object invoke(Object obj, Object obj2) {
                    return se.g(teVar, eVar2, function4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(te teVar, androidx.compose.ui.e eVar, Function3 function3, int i6, int i7, m mVar, int i8) {
        f(teVar, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v4<Float> j(k<Float> kVar, boolean z5, Function0<Unit> function0, m mVar, int i6, int i7) {
        if ((i7 & 4) != 0) {
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function0() { // from class: i1.ne
                    public final Object invoke() {
                        return se.k();
                    }
                };
                mVar.G(objN);
            }
            function0 = (Function0) objN;
        }
        Function0<Unit> function1 = function0;
        if (w.P()) {
            w.Y(1431889134, i6, -1, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:405)");
        }
        Object objN2 = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN2 == companion.a()) {
            objN2 = a0.c.b(!z5 ? 1.0f : 0.0f, 0.0f, 2, null);
            mVar.G(objN2);
        }
        a0.b bVar = (a0.b) objN2;
        Boolean boolValueOf = Boolean.valueOf(z5);
        boolean zP = mVar.P(bVar) | ((((i6 & 112) ^ 48) > 32 && mVar.t(z5)) || (i6 & 48) == 32) | mVar.P(kVar) | ((((i6 & 896) ^ 384) > 256 && mVar.changed(function1)) || (i6 & 384) == 256);
        Object objN3 = mVar.N();
        if (zP || objN3 == companion.a()) {
            Object eVar = new e(bVar, z5, kVar, function1, null);
            mVar.G(eVar);
            objN3 = eVar;
        }
        p008n1.Function0.g(boolValueOf, (Function2) objN3, mVar, (i6 >> 3) & 14);
        v4<Float> v4VarH = bVar.h();
        if (w.P()) {
            w.X();
        }
        return v4VarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v4<Float> l(k<Float> kVar, boolean z5, m mVar, int i6) {
        if (w.P()) {
            w.Y(1966809761, i6, -1, "androidx.compose.material3.animatedScale (SnackbarHost.kt:415)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = a0.c.b(!z5 ? 1.0f : 0.8f, 0.0f, 2, null);
            mVar.G(objN);
        }
        a0.b bVar = (a0.b) objN;
        Boolean boolValueOf = Boolean.valueOf(z5);
        boolean zP = mVar.P(bVar) | ((((i6 & 112) ^ 48) > 32 && mVar.t(z5)) || (i6 & 48) == 32) | mVar.P(kVar);
        Object objN2 = mVar.N();
        if (zP || objN2 == companion.a()) {
            objN2 = new f(bVar, z5, kVar, null);
            mVar.G(objN2);
        }
        p008n1.Function0.g(boolValueOf, (Function2) objN2, mVar, (i6 >> 3) & 14);
        v4<Float> v4VarH = bVar.h();
        if (w.P()) {
            w.X();
        }
        return v4VarH;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long m(@NotNull ke keVar, boolean z5, @Nullable androidx.compose.ui.platform.h hVar) throws NoWhenBranchMatchedException {
        long j6;
        int i6 = d.f14525a[keVar.ordinal()];
        if (i6 == 1) {
            j6 = Long.MAX_VALUE;
        } else if (i6 == 2) {
            j6 = 10000;
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j6 = 4000;
        }
        long j7 = j6;
        return hVar == null ? j7 : hVar.a(j7, true, true, z5);
    }
}
