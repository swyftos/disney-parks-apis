package p005g1;

import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h;
import com.baidu.location.LocationConst;
import h1.a2;
import h1.b2;
import j1.a0;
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
import p004d3.d0;
import p004d3.f0;
import p004d3.g;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.i2;
import p008k1.k2;
import p008k1.n3;
import p008k1.q3;
import z.h0;
import z.k;
import z.o;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *N\b\u0002\u0010#\"#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u00042#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006$"}, d2 = {"Lg1/cd;", "hostState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lg1/rc;", "", "snackbar", "f", "(Lg1/cd;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lg1/tc;", "", "hasAction", "Landroidx/compose/ui/platform/h;", "accessibilityManager", "", "m", "(Lg1/tc;ZLandroidx/compose/ui/platform/h;)J", "current", "content", "d", "(Lg1/rc;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lz/k;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Lk1/n3;", "j", "(Lz/k;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "l", "(Lz/k;ZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n75#2:424\n1282#3,6:425\n1282#3,6:432\n1282#3,6:504\n1282#3,6:510\n1282#3,6:516\n1282#3,6:522\n1282#3,6:528\n78#4:431\n150#5,3:438\n34#5,6:441\n153#5:447\n197#5,2:448\n34#5,6:450\n199#5:456\n34#5,6:494\n70#6:457\n67#6,9:458\n77#6:503\n79#7,6:467\n86#7,3:482\n89#7,2:491\n93#7:502\n347#8,9:473\n356#8:493\n357#8,2:500\n4206#9,6:485\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n*L\n223#1:424\n224#1:425,6\n329#1:432,6\n405#1:504,6\n407#1:510,6\n408#1:516,6\n417#1:522,6\n418#1:528,6\n328#1:431\n332#1:438,3\n332#1:441,6\n332#1:447\n337#1:448,2\n337#1:450,6\n337#1:456\n383#1:494,6\n381#1:457\n381#1:458,9\n381#1:503\n381#1:467,6\n381#1:482,3\n381#1:491,2\n381#1:502\n381#1:473,9\n381#1:493\n381#1:500,2\n381#1:485,6\n*E\n"})
public final class bd {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n1282#2,6:424\n1282#2,6:430\n70#3:436\n67#3,9:437\n77#3:476\n79#4,6:446\n86#4,3:461\n89#4,2:470\n93#4:475\n347#5,9:452\n356#5,3:472\n4206#6,6:464\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n*L\n345#1:424,6\n365#1:430,6\n359#1:436\n359#1:437,9\n359#1:476\n359#1:446,6\n359#1:461,3\n359#1:470,2\n359#1:475\n359#1:452,9\n359#1:472,3\n359#1:464,6\n*E\n"})
    static final class a implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ rc f12805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ rc f12806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b7<rc> f12807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f12808d;

        a(rc rcVar, rc rcVar2, b7<rc> b7Var, String str) {
            this.f12805a = rcVar;
            this.f12806b = rcVar2;
            this.f12807c = b7Var;
            this.f12808d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(final rc rcVar, b7 b7Var) {
            if (!Intrinsics.areEqual(rcVar, b7Var.getCurrent())) {
                CollectionsKt.removeAll(b7Var.b(), new Function1() { // from class: g1.ad
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(bd.a.g(rcVar, (FadeInFadeOutAnimationItem) obj));
                    }
                });
                i2 scope = b7Var.getScope();
                if (scope != null) {
                    scope.invalidate();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(rc rcVar, FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
            return Intrinsics.areEqual(fadeInFadeOutAnimationItem.c(), rcVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(boolean z6, String str, final rc rcVar, f0 f0Var) {
            if (z6) {
                d0.j0(f0Var, g.INSTANCE.b());
            }
            d0.l(f0Var, null, new Function0() { // from class: g1.zc
                public final Object invoke() {
                    return Boolean.valueOf(bd.a.i(rcVar));
                }
            }, 1, null);
            d0.k0(f0Var, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(rc rcVar) {
            rcVar.dismiss();
            return true;
        }

        public final void e(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | (composer.R(function2) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1952400805, i7, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
            }
            final boolean zAreEqual = Intrinsics.areEqual(this.f12805a, this.f12806b);
            h0 h0VarB = n9.b(a0.FastEffects, composer, 6);
            boolean zChanged = composer.changed(this.f12805a) | composer.R(this.f12807c);
            final rc rcVar = this.f12805a;
            final b7<rc> b7Var = this.f12807c;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: g1.xc
                    public final Object invoke() {
                        return bd.a.f(rcVar, b7Var);
                    }
                };
                composer.I(objO);
            }
            n3 n3VarJ = bd.j(h0VarB, zAreEqual, (Function0) objO, composer, 0, 0);
            n3 n3VarL = bd.l(n9.b(a0.FastSpatial, composer, 6), zAreEqual, composer, 0);
            Modifier modifierB = w0.b(Modifier.INSTANCE, (124895 & 1) != 0 ? 1.0f : ((Number) n3VarL.getValue()).floatValue(), (124895 & 2) != 0 ? 1.0f : ((Number) n3VarL.getValue()).floatValue(), (124895 & 4) == 0 ? ((Number) n3VarJ.getValue()).floatValue() : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : null, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? y0.a() : 0L, (32768 & 124895) != 0 ? y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
            boolean zW = composer.w(zAreEqual) | composer.changed(this.f12805a) | composer.changed(this.f12808d);
            final String str = this.f12808d;
            final rc rcVar2 = this.f12805a;
            Object objO2 = composer.O();
            if (zW || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function1() { // from class: g1.yc
                    public final Object invoke(Object obj) {
                        return bd.a.h(zAreEqual, str, rcVar2, (f0) obj);
                    }
                };
                composer.I(objO2);
            }
            Modifier modifierF = u.f(modifierB, false, (Function1) objO2, 1, null);
            u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            function2.invoke(composer, Integer.valueOf(i7 & 14));
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            e((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<rc, Composer, Integer, Unit> f12809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ rc f12810b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super rc, ? super Composer, ? super Integer, Unit> function3, rc rcVar) {
            this.f12809a = function3;
            this.f12810b = rcVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1893791890, i6, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:382)");
            }
            Function3<rc, Composer, Integer, Unit> function3 = this.f12809a;
            rc rcVar = this.f12810b;
            Intrinsics.checkNotNull(rcVar);
            function3.invoke(rcVar, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12811j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ rc f12812k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ h f12813l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(rc rcVar, h hVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12812k = rcVar;
            this.f12813l = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f12812k, this.f12813l, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12811j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                rc rcVar = this.f12812k;
                if (rcVar != null) {
                    long jM = bd.m(rcVar.getVisuals().getDuration(), this.f12812k.getVisuals().getActionLabel() != null, this.f12813l);
                    this.f12811j = 1;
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
            this.f12812k.dismiss();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12814a;

        static {
            int[] iArr = new int[tc.values().length];
            try {
                iArr[tc.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[tc.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[tc.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12814a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12815j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f12816k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f12817l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f12818m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f12819n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(z.b<Float, o> bVar, boolean z6, k<Float> kVar, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f12816k = bVar;
            this.f12817l = z6;
            this.f12818m = kVar;
            this.f12819n = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f12816k, this.f12817l, this.f12818m, this.f12819n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            e eVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12815j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.f12816k;
                Float fBoxFloat = Boxing.boxFloat(this.f12817l ? 1.0f : 0.0f);
                k<Float> kVar = this.f12818m;
                this.f12815j = 1;
                eVar = this;
                if (z.b.f(bVar, fBoxFloat, kVar, null, null, eVar, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                eVar = this;
            }
            eVar.f12819n.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12820j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f12821k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f12822l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f12823m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z.b<Float, o> bVar, boolean z6, k<Float> kVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f12821k = bVar;
            this.f12822l = z6;
            this.f12823m = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f12821k, this.f12822l, this.f12823m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12820j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.f12821k;
                Float fBoxFloat = Boxing.boxFloat(this.f12822l ? 1.0f : 0.8f);
                k<Float> kVar = this.f12823m;
                this.f12820j = 1;
                if (z.b.f(bVar, fBoxFloat, kVar, null, null, this, 12, null) == coroutine_suspended) {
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
    private static final void d(final rc rcVar, Modifier modifier, final Function3<? super rc, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z6;
        Modifier modifier3;
        d3 d3VarF;
        String strB;
        Object objO;
        b7 b7Var;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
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
        Composer composerD = composer.D(-977568115);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(rcVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i13 = i7 & 2;
        if (i13 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.R(function3)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            if ((i8 & 147) != 146) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-977568115, i8, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
                }
                a2.Companion companion = a2.INSTANCE;
                strB = b2.b(a2.a(ra.J), composerD, 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new b7();
                    composerD.I(objO);
                }
                b7Var = (b7) objO;
                if (Intrinsics.areEqual(rcVar, b7Var.getCurrent())) {
                    composerD.v(1443908949);
                    composerD.t();
                } else {
                    composerD.v(1154891761);
                    b7Var.d(rcVar);
                    listB2 = b7Var.b();
                    arrayList = new ArrayList(listB2.size());
                    size2 = listB2.size();
                    for (i11 = 0; i11 < size2; i11++) {
                        arrayList.add((rc) ((FadeInFadeOutAnimationItem) listB2.get(i11)).c());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    if (!mutableList.contains(rcVar)) {
                        mutableList.add(rcVar);
                    }
                    b7Var.b().clear();
                    listB3 = w3.b.b(mutableList);
                    listB4 = b7Var.b();
                    size3 = listB3.size();
                    i12 = 0;
                    while (i12 < size3) {
                        rc rcVar2 = (rc) listB3.get(i12);
                        listB4.add(new FadeInFadeOutAnimationItem(rcVar2, s1.v.e(-1952400805, true, new a(rcVar2, rcVar, b7Var, strB), composerD, 54)));
                        i12++;
                        strB = strB;
                    }
                    composerD.t();
                }
                u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.Companion companion2 = w2.g.INSTANCE;
                function0A = companion2.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, companion2.e());
                q3.b(composerA, c0VarI, companion2.g());
                function2B = companion2.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion2.f());
                v vVar = v.f3649a;
                b7Var.e(p008k1.g.c(composerD, 0));
                composerD.v(-1888182177);
                listB = b7Var.b();
                size = listB.size();
                for (i10 = 0; i10 < size; i10++) {
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) listB.get(i10);
                    rc rcVar3 = (rc) fadeInFadeOutAnimationItem.a();
                    Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function3B = fadeInFadeOutAnimationItem.b();
                    composerD.T(1325010085, rcVar3);
                    function3B.invoke(s1.v.e(-1893791890, true, new b(function3, rcVar3), composerD, 54), composerD, 6);
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier4 = modifier3;
                d3VarF.a(new Function2() { // from class: g1.vc
                    public final Object invoke(Object obj, Object obj2) {
                        return bd.e(rcVar, modifier4, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.R(function3)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        if ((i8 & 147) != 146) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-977568115, i8, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
            }
            a2.Companion companion3 = a2.INSTANCE;
            strB = b2.b(a2.a(ra.J), composerD, 0);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new b7();
                composerD.I(objO);
            }
            b7Var = (b7) objO;
            if (Intrinsics.areEqual(rcVar, b7Var.getCurrent())) {
                composerD.v(1154891761);
                b7Var.d(rcVar);
                listB2 = b7Var.b();
                arrayList = new ArrayList(listB2.size());
                size2 = listB2.size();
                while (i11 < size2) {
                    arrayList.add((rc) ((FadeInFadeOutAnimationItem) listB2.get(i11)).c());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                if (!mutableList.contains(rcVar)) {
                    mutableList.add(rcVar);
                }
                b7Var.b().clear();
                listB3 = w3.b.b(mutableList);
                listB4 = b7Var.b();
                size3 = listB3.size();
                i12 = 0;
                while (i12 < size3) {
                    rc rcVar4 = (rc) listB3.get(i12);
                    listB4.add(new FadeInFadeOutAnimationItem(rcVar4, s1.v.e(-1952400805, true, new a(rcVar4, rcVar, b7Var, strB), composerD, 54)));
                    i12++;
                    strB = strB;
                }
                composerD.t();
            } else {
                composerD.v(1443908949);
                composerD.t();
            }
            u2.d0 d0VarI2 = p.i(y1.e.INSTANCE.o(), false);
            iA = p008k1.g.a(composerD, 0);
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier3);
            w2.g.Companion companion4 = w2.g.INSTANCE;
            function0A = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI2, companion4.e());
            q3.b(composerA, c0VarI2, companion4.g());
            function2B = companion4.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, companion4.f());
            v vVar2 = v.f3649a;
            b7Var.e(p008k1.g.c(composerD, 0));
            composerD.v(-1888182177);
            listB = b7Var.b();
            size = listB.size();
            while (i10 < size) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (FadeInFadeOutAnimationItem) listB.get(i10);
                rc rcVar5 = (rc) fadeInFadeOutAnimationItem2.a();
                Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function3B2 = fadeInFadeOutAnimationItem2.b();
                composerD.T(1325010085, rcVar5);
                function3B2.invoke(s1.v.e(-1893791890, true, new b(function3, rcVar5), composerD, 54), composerD, 6);
                composerD.Y();
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier5 = modifier3;
            d3VarF.a(new Function2() { // from class: g1.vc
                public final Object invoke(Object obj, Object obj2) {
                    return bd.e(rcVar, modifier5, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(rc rcVar, Modifier modifier, Function3 function3, int i6, int i7, Composer composer, int i8) {
        d(rcVar, modifier, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f(final cd cdVar, Modifier modifier, Function3<? super rc, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        final Modifier modifier2;
        final Function3<? super rc, ? super Composer, ? super Integer, Unit> function4;
        Composer composerD = composer.D(-1077081618);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(cdVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(modifier) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(function3) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i10 != 0) {
                function3 = j2.f13664a.a();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1077081618, i8, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)");
            }
            rc rcVarB = cdVar.b();
            h hVar = (h) composerD.p(g1.c());
            boolean zChanged = composerD.changed(rcVarB) | composerD.R(hVar);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new c(rcVarB, hVar, null);
                composerD.I(objO);
            }
            p008k1.Function0.g(rcVarB, (Function2) objO, composerD, 0);
            Function3<? super rc, ? super Composer, ? super Integer, Unit> function5 = function3;
            d(cdVar.b(), modifier3, function5, composerD, i8 & 1008, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
            function4 = function5;
        } else {
            composerD.r();
            modifier2 = modifier;
            function4 = function3;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.uc
                public final Object invoke(Object obj, Object obj2) {
                    return bd.g(cdVar, modifier2, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(cd cdVar, Modifier modifier, Function3 function3, int i6, int i7, Composer composer, int i8) {
        f(cdVar, modifier, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n3<Float> j(k<Float> kVar, boolean z6, Function0<Unit> function0, Composer composer, int i6, int i7) {
        if ((i7 & 4) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: g1.wc
                    public final Object invoke() {
                        return bd.k();
                    }
                };
                composer.I(objO);
            }
            function0 = (Function0) objO;
        }
        Function0<Unit> function1 = function0;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1431889134, i6, -1, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:405)");
        }
        Object objO2 = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO2 == companion.a()) {
            objO2 = z.c.b(!z6 ? 1.0f : 0.0f, 0.0f, 2, null);
            composer.I(objO2);
        }
        z.b bVar = (z.b) objO2;
        Boolean boolValueOf = Boolean.valueOf(z6);
        boolean zR = composer.R(bVar) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.w(z6)) || (i6 & 48) == 32) | composer.R(kVar) | ((((i6 & 896) ^ 384) > 256 && composer.changed(function1)) || (i6 & 384) == 256);
        Object objO3 = composer.O();
        if (zR || objO3 == companion.a()) {
            Object eVar = new e(bVar, z6, kVar, function1, null);
            composer.I(eVar);
            objO3 = eVar;
        }
        p008k1.Function0.g(boolValueOf, (Function2) objO3, composer, (i6 >> 3) & 14);
        n3<Float> n3VarG = bVar.g();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n3<Float> l(k<Float> kVar, boolean z6, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1966809761, i6, -1, "androidx.compose.material3.animatedScale (SnackbarHost.kt:415)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = z.c.b(!z6 ? 1.0f : 0.8f, 0.0f, 2, null);
            composer.I(objO);
        }
        z.b bVar = (z.b) objO;
        Boolean boolValueOf = Boolean.valueOf(z6);
        boolean zR = composer.R(bVar) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.w(z6)) || (i6 & 48) == 32) | composer.R(kVar);
        Object objO2 = composer.O();
        if (zR || objO2 == companion.a()) {
            objO2 = new f(bVar, z6, kVar, null);
            composer.I(objO2);
        }
        p008k1.Function0.g(boolValueOf, (Function2) objO2, composer, (i6 >> 3) & 14);
        n3<Float> n3VarG = bVar.g();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long m(tc tcVar, boolean z6, h hVar) throws NoWhenBranchMatchedException {
        long j6;
        int i6 = d.f12814a[tcVar.ordinal()];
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
        return hVar == null ? j7 : hVar.a(j7, true, true, z6);
    }
}
