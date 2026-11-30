package kotlin;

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
import java.util.ArrayList;
import java.util.List;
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
import z.g0;
import z.k;
import z.l;
import z.o;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *N\b\u0002\u0010#\"#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u00042#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006$"}, d2 = {"Lb1/k4;", "hostState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lb1/z3;", "", "snackbar", "f", "(Lb1/k4;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lb1/b4;", "", "hasAction", "Landroidx/compose/ui/platform/h;", "accessibilityManager", "", "m", "(Lb1/b4;ZLandroidx/compose/ui/platform/h;)J", "current", "content", "d", "(Lb1/z3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lz/k;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Lk1/n3;", "j", "(Lz/k;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "l", "(Lz/k;ZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n75#2:363\n1282#3,6:364\n1282#3,6:370\n1282#3,6:442\n1282#3,6:448\n1282#3,6:454\n1282#3,6:460\n1282#3,6:466\n150#4,3:376\n34#4,6:379\n153#4:385\n197#4,2:386\n34#4,6:388\n199#4:394\n34#4,6:432\n70#5:395\n67#5,9:396\n77#5:441\n79#6,6:405\n86#6,3:420\n89#6,2:429\n93#6:440\n347#7,9:411\n356#7:431\n357#7,2:438\n4206#8,6:423\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n*L\n158#1:363\n159#1:364,6\n247#1:370,6\n340#1:442,6\n342#1:448,6\n343#1:454,6\n352#1:460,6\n353#1:466,6\n251#1:376,3\n251#1:379,6\n251#1:385\n256#1:386,2\n256#1:388,6\n256#1:394\n318#1:432,6\n316#1:395\n316#1:396,9\n316#1:441\n316#1:405,6\n316#1:420,3\n316#1:429,2\n316#1:440\n316#1:411,9\n316#1:431\n316#1:438,2\n316#1:423,6\n*E\n"})
public final class j4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n1282#2,6:363\n1282#2,6:369\n70#3:375\n67#3,9:376\n77#3:415\n79#4,6:385\n86#4,3:400\n89#4,2:409\n93#4:414\n347#5,9:391\n356#5,3:411\n4206#6,6:403\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n*L\n276#1:363,6\n300#1:369,6\n294#1:375\n294#1:376,9\n294#1:415\n294#1:385,6\n294#1:400,3\n294#1:409,2\n294#1:414\n294#1:391,9\n294#1:411,3\n294#1:403,6\n*E\n"})
    static final class a implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z3 f9268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z3 f9269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<z3> f9270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f2<z3> f9271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f9272e;

        a(z3 z3Var, z3 z3Var2, List<z3> list, f2<z3> f2Var, String str) {
            this.f9268a = z3Var;
            this.f9269b = z3Var2;
            this.f9270c = list;
            this.f9271d = f2Var;
            this.f9272e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(final z3 z3Var, f2 f2Var) {
            if (!Intrinsics.areEqual(z3Var, f2Var.getCurrent())) {
                CollectionsKt.removeAll(f2Var.b(), new Function1() { // from class: b1.i4
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(j4.a.g(z3Var, (FadeInFadeOutAnimationItem) obj));
                    }
                });
                i2 scope = f2Var.getScope();
                if (scope != null) {
                    scope.invalidate();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(z3 z3Var, FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
            return Intrinsics.areEqual(fadeInFadeOutAnimationItem.c(), z3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(boolean z6, String str, final z3 z3Var, f0 f0Var) {
            if (z6) {
                d0.j0(f0Var, g.INSTANCE.b());
            }
            d0.k0(f0Var, str);
            d0.l(f0Var, null, new Function0() { // from class: b1.h4
                public final Object invoke() {
                    return Boolean.valueOf(j4.a.i(z3Var));
                }
            }, 1, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(z3 z3Var) {
            z3Var.dismiss();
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
                androidx.compose.runtime.d.Y(-1032415134, i7, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:257)");
            }
            final boolean zAreEqual = Intrinsics.areEqual(this.f9268a, this.f9269b);
            int i8 = zAreEqual ? 150 : 75;
            int i9 = (!zAreEqual || w3.b.b(this.f9270c).size() == 1) ? 0 : 75;
            u2 u2VarK = l.k(i8, i9, g0.e());
            boolean zR = composer.R(this.f9268a) | composer.R(this.f9271d);
            final z3 z3Var = this.f9268a;
            final f2<z3> f2Var = this.f9271d;
            Object objO = composer.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: b1.f4
                    public final Object invoke() {
                        return j4.a.f(z3Var, f2Var);
                    }
                };
                composer.I(objO);
            }
            n3 n3VarJ = j4.j(u2VarK, zAreEqual, (Function0) objO, composer, 0, 0);
            n3 n3VarL = j4.l(l.k(i8, i9, g0.d()), zAreEqual, composer, 0);
            Modifier modifierB = w0.b(Modifier.INSTANCE, (124895 & 1) != 0 ? 1.0f : ((Number) n3VarL.getValue()).floatValue(), (124895 & 2) != 0 ? 1.0f : ((Number) n3VarL.getValue()).floatValue(), (124895 & 4) == 0 ? ((Number) n3VarJ.getValue()).floatValue() : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : null, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? y0.a() : 0L, (32768 & 124895) != 0 ? y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
            boolean zW = composer.w(zAreEqual) | composer.changed(this.f9272e) | composer.R(this.f9268a);
            final String str = this.f9272e;
            final z3 z3Var2 = this.f9268a;
            Object objO2 = composer.O();
            if (zW || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function1() { // from class: b1.g4
                    public final Object invoke(Object obj) {
                        return j4.a.h(zAreEqual, str, z3Var2, (f0) obj);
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
        final /* synthetic */ Function3<z3, Composer, Integer, Unit> f9273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z3 f9274b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super z3, ? super Composer, ? super Integer, Unit> function3, z3 z3Var) {
            this.f9273a = function3;
            this.f9274b = z3Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2017516783, i6, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:317)");
            }
            Function3<z3, Composer, Integer, Unit> function3 = this.f9273a;
            z3 z3Var = this.f9274b;
            Intrinsics.checkNotNull(z3Var);
            function3.invoke(z3Var, composer, 0);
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
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9275j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z3 f9276k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ h f9277l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z3 z3Var, h hVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9276k = z3Var;
            this.f9277l = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f9276k, this.f9277l, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9275j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z3 z3Var = this.f9276k;
                if (z3Var != null) {
                    long jM = j4.m(z3Var.getDuration(), this.f9276k.c() != null, this.f9277l);
                    this.f9275j = 1;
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
            this.f9276k.dismiss();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9278a;

        static {
            int[] iArr = new int[b4.values().length];
            try {
                iArr[b4.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b4.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b4.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9278a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9279j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f9280k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f9281l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f9282m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9283n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(z.b<Float, o> bVar, boolean z6, k<Float> kVar, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f9280k = bVar;
            this.f9281l = z6;
            this.f9282m = kVar;
            this.f9283n = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f9280k, this.f9281l, this.f9282m, this.f9283n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            e eVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9279j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.f9280k;
                Float fBoxFloat = Boxing.boxFloat(this.f9281l ? 1.0f : 0.0f);
                k<Float> kVar = this.f9282m;
                this.f9279j = 1;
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
            eVar.f9283n.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9284j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<Float, o> f9285k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f9286l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f9287m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z.b<Float, o> bVar, boolean z6, k<Float> kVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9285k = bVar;
            this.f9286l = z6;
            this.f9287m = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f9285k, this.f9286l, this.f9287m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9284j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.f9285k;
                Float fBoxFloat = Boxing.boxFloat(this.f9286l ? 1.0f : 0.8f);
                k<Float> kVar = this.f9287m;
                this.f9284j = 1;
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

    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5 A[LOOP:0: B:55:0x00d3->B:56:0x00d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110 A[LOOP:1: B:61:0x010e->B:62:0x0110, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x0173  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e1 A[LOOP:2: B:78:0x01df->B:79:0x01e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x021c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    /* JADX WARN: Code duplicated, block: B:87:0x022b  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    private static final void d(final z3 z3Var, Modifier modifier, final Function3<? super z3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        int i10;
        boolean z6;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Object objO;
        f2 f2Var;
        int i11;
        String strA;
        int i12;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        List listB;
        int size;
        List listB2;
        ArrayList arrayList;
        int size2;
        int i13;
        List mutableList;
        List listB3;
        List listB4;
        int size3;
        int i14;
        z3 z3Var2 = z3Var;
        Composer composerD = composer.D(1354335728);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(z3Var2) : composerD.R(z3Var2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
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
                if (i15 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1354335728, i8, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new f2();
                    composerD.I(objO);
                }
                f2Var = (f2) objO;
                i11 = 6;
                strA = v4.a(u4.INSTANCE.h(), composerD, 6);
                if (Intrinsics.areEqual(z3Var2, f2Var.getCurrent())) {
                    i12 = 6;
                    composerD.v(95900978);
                    composerD.t();
                } else {
                    composerD.v(141556995);
                    f2Var.d(z3Var2);
                    listB2 = f2Var.b();
                    arrayList = new ArrayList(listB2.size());
                    size2 = listB2.size();
                    for (i13 = 0; i13 < size2; i13++) {
                        arrayList.add((z3) ((FadeInFadeOutAnimationItem) listB2.get(i13)).c());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    if (!mutableList.contains(z3Var2)) {
                        mutableList.add(z3Var2);
                    }
                    f2Var.b().clear();
                    listB3 = w3.b.b(mutableList);
                    listB4 = f2Var.b();
                    i14 = 0;
                    for (size3 = listB3.size(); i14 < size3; size3 = size3) {
                        z3 z3Var3 = (z3) listB3.get(i14);
                        listB4.add(new FadeInFadeOutAnimationItem(z3Var3, s1.v.e(-1032415134, true, new a(z3Var3, z3Var2, mutableList, f2Var, strA), composerD, 54)));
                        i14++;
                        z3Var2 = z3Var;
                        i11 = i11;
                    }
                    i12 = i11;
                    composerD.t();
                }
                u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier4);
                w2.g.Companion companion = w2.g.INSTANCE;
                function0A = companion.a();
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
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                v vVar = v.f3649a;
                f2Var.e(p008k1.g.c(composerD, 0));
                composerD.v(-1757732554);
                listB = f2Var.b();
                size = listB.size();
                for (i10 = 0; i10 < size; i10++) {
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) listB.get(i10);
                    z3 z3Var4 = (z3) fadeInFadeOutAnimationItem.a();
                    Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function3B = fadeInFadeOutAnimationItem.b();
                    composerD.T(-1515535286, z3Var4);
                    function3B.invoke(s1.v.e(2017516783, true, new b(function3, z3Var4), composerD, 54), composerD, Integer.valueOf(i12));
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.d4
                    public final Object invoke(Object obj, Object obj2) {
                        return j4.e(z3Var, modifier3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
            if (i15 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1354335728, i8, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)");
            }
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new f2();
                composerD.I(objO);
            }
            f2Var = (f2) objO;
            i11 = 6;
            strA = v4.a(u4.INSTANCE.h(), composerD, 6);
            if (Intrinsics.areEqual(z3Var2, f2Var.getCurrent())) {
                composerD.v(141556995);
                f2Var.d(z3Var2);
                listB2 = f2Var.b();
                arrayList = new ArrayList(listB2.size());
                size2 = listB2.size();
                while (i13 < size2) {
                    arrayList.add((z3) ((FadeInFadeOutAnimationItem) listB2.get(i13)).c());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                if (!mutableList.contains(z3Var2)) {
                    mutableList.add(z3Var2);
                }
                f2Var.b().clear();
                listB3 = w3.b.b(mutableList);
                listB4 = f2Var.b();
                i14 = 0;
                while (i14 < size3) {
                    z3 z3Var5 = (z3) listB3.get(i14);
                    listB4.add(new FadeInFadeOutAnimationItem(z3Var5, s1.v.e(-1032415134, true, new a(z3Var5, z3Var2, mutableList, f2Var, strA), composerD, 54)));
                    i14++;
                    z3Var2 = z3Var;
                    i11 = i11;
                }
                i12 = i11;
                composerD.t();
            } else {
                i12 = 6;
                composerD.v(95900978);
                composerD.t();
            }
            u2.d0 d0VarI2 = p.i(y1.e.INSTANCE.o(), false);
            iA = p008k1.g.a(composerD, 0);
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier4);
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
            q3.b(composerA, d0VarI2, companion2.e());
            q3.b(composerA, c0VarI2, companion2.g());
            function2B = companion2.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, companion2.f());
            v vVar2 = v.f3649a;
            f2Var.e(p008k1.g.c(composerD, 0));
            composerD.v(-1757732554);
            listB = f2Var.b();
            size = listB.size();
            while (i10 < size) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (FadeInFadeOutAnimationItem) listB.get(i10);
                z3 z3Var6 = (z3) fadeInFadeOutAnimationItem2.a();
                Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function3B2 = fadeInFadeOutAnimationItem2.b();
                composerD.T(-1515535286, z3Var6);
                function3B2.invoke(s1.v.e(2017516783, true, new b(function3, z3Var6), composerD, 54), composerD, Integer.valueOf(i12));
                composerD.Y();
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.d4
                public final Object invoke(Object obj, Object obj2) {
                    return j4.e(z3Var, modifier3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(z3 z3Var, Modifier modifier, Function3 function3, int i6, int i7, Composer composer, int i8) {
        d(z3Var, modifier, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f(final k4 k4Var, Modifier modifier, Function3<? super z3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        final Modifier modifier2;
        final Function3<? super z3, ? super Composer, ? super Integer, Unit> function4;
        Composer composerD = composer.D(1351125615);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(k4Var) ? 4 : 2) | i6;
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
                function3 = h0.f9217a.a();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1351125615, i8, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:155)");
            }
            z3 z3VarA = k4Var.a();
            h hVar = (h) composerD.p(g1.c());
            boolean zR = composerD.R(z3VarA) | composerD.R(hVar);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new c(z3VarA, hVar, null);
                composerD.I(objO);
            }
            p008k1.Function0.g(z3VarA, (Function2) objO, composerD, 0);
            Function3<? super z3, ? super Composer, ? super Integer, Unit> function5 = function3;
            d(k4Var.a(), modifier3, function5, composerD, i8 & 1008, 0);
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
            d3VarF.a(new Function2() { // from class: b1.c4
                public final Object invoke(Object obj, Object obj2) {
                    return j4.g(k4Var, modifier2, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(k4 k4Var, Modifier modifier, Function3 function3, int i6, int i7, Composer composer, int i8) {
        f(k4Var, modifier, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n3<Float> j(k<Float> kVar, boolean z6, Function0<Unit> function0, Composer composer, int i6, int i7) {
        if ((i7 & 4) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: b1.e4
                    public final Object invoke() {
                        return j4.k();
                    }
                };
                composer.I(objO);
            }
            function0 = (Function0) objO;
        }
        Function0<Unit> function1 = function0;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1016418159, i6, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:340)");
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
            androidx.compose.runtime.d.Y(2003504988, i6, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:350)");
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
    public static final long m(b4 b4Var, boolean z6, h hVar) throws NoWhenBranchMatchedException {
        long j6;
        int i6 = d.f9278a[b4Var.ordinal()];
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
