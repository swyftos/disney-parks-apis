package kotlin;

import a0.k;
import a0.l;
import a0.o;
import a0.v2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *N\b\u0002\u0010#\"#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u00042#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006$"}, d2 = {"Lc1/g7;", "hostState", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Lc1/v6;", "", "snackbar", "f", "(Lc1/g7;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lc1/x6;", "", "hasAction", "Landroidx/compose/ui/platform/h;", "accessibilityManager", "", "m", "(Lc1/x6;ZLandroidx/compose/ui/platform/h;)J", "current", "content", "d", "(Lc1/v6;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "La0/k;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Ln1/v4;", "j", "(La0/k;ZLkotlin/jvm/functions/Function0;Ln1/m;II)Ln1/v4;", "l", "(La0/k;ZLn1/m;I)Ln1/v4;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n75#2:363\n1282#3,6:364\n1282#3,6:370\n1282#3,6:442\n1282#3,6:448\n1282#3,6:454\n1282#3,6:460\n1282#3,6:466\n150#4,3:376\n34#4,6:379\n153#4:385\n197#4,2:386\n34#4,6:388\n199#4:394\n34#4,6:432\n70#5:395\n67#5,9:396\n77#5:441\n79#6,6:405\n86#6,3:420\n89#6,2:429\n93#6:440\n347#7,9:411\n356#7:431\n357#7,2:438\n4206#8,6:423\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n*L\n158#1:363\n159#1:364,6\n247#1:370,6\n340#1:442,6\n342#1:448,6\n343#1:454,6\n352#1:460,6\n353#1:466,6\n251#1:376,3\n251#1:379,6\n251#1:385\n256#1:386,2\n256#1:388,6\n256#1:394\n318#1:432,6\n316#1:395\n316#1:396,9\n316#1:441\n316#1:405,6\n316#1:420,3\n316#1:429,2\n316#1:440\n316#1:411,9\n316#1:431\n316#1:438,2\n316#1:423,6\n*E\n"})
public final class f7 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n1282#2,6:363\n1282#2,6:369\n70#3:375\n67#3,9:376\n77#3:415\n79#4,6:385\n86#4,3:400\n89#4,2:409\n93#4:414\n347#5,9:391\n356#5,3:411\n4206#6,6:403\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n*L\n276#1:363,6\n300#1:369,6\n294#1:375\n294#1:376,9\n294#1:415\n294#1:385,6\n294#1:400,3\n294#1:409,2\n294#1:414\n294#1:391,9\n294#1:411,3\n294#1:403,6\n*E\n"})
    static final class a implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v6 f8983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v6 f8984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<v6> f8985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f3<v6> f8986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f8987e;

        a(v6 v6Var, v6 v6Var2, List<v6> list, f3<v6> f3Var, String str) {
            this.f8983a = v6Var;
            this.f8984b = v6Var2;
            this.f8985c = list;
            this.f8986d = f3Var;
            this.f8987e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(final v6 v6Var, f3 f3Var) {
            if (!Intrinsics.areEqual(v6Var, f3Var.getCurrent())) {
                CollectionsKt.removeAll(f3Var.b(), new Function1() { // from class: c1.e7
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(f7.a.g(v6Var, (FadeInFadeOutAnimationItem) obj));
                    }
                });
                y2 scope = f3Var.getScope();
                if (scope != null) {
                    scope.invalidate();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(v6 v6Var, FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
            return Intrinsics.areEqual(fadeInFadeOutAnimationItem.c(), v6Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(boolean z5, String str, final v6 v6Var, g0 g0Var) {
            if (z5) {
                d0.l0(g0Var, g.INSTANCE.b());
            }
            d0.m0(g0Var, str);
            d0.m(g0Var, null, new Function0() { // from class: c1.d7
                public final Object invoke() {
                    return Boolean.valueOf(f7.a.i(v6Var));
                }
            }, 1, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(v6 v6Var) {
            v6Var.dismiss();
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
                w.Y(-1032415134, i7, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:257)");
            }
            final boolean zAreEqual = Intrinsics.areEqual(this.f8983a, this.f8984b);
            int i8 = zAreEqual ? 150 : 75;
            int i9 = (!zAreEqual || z3.b.b(this.f8985c).size() == 1) ? 0 : 75;
            v2 v2VarK = l.k(i8, i9, a0.g0.e());
            boolean zP = mVar.P(this.f8983a) | mVar.P(this.f8986d);
            final v6 v6Var = this.f8983a;
            final f3<v6> f3Var = this.f8986d;
            Object objN = mVar.N();
            if (zP || objN == m.INSTANCE.a()) {
                objN = new Function0() { // from class: c1.b7
                    public final Object invoke() {
                        return f7.a.f(v6Var, f3Var);
                    }
                };
                mVar.G(objN);
            }
            v4 v4VarJ = f7.j(v2VarK, zAreEqual, (Function0) objN, mVar, 0, 0);
            v4 v4VarL = f7.l(l.k(i8, i9, a0.g0.d()), zAreEqual, mVar, 0);
            androidx.compose.ui.e eVarB = w0.b(androidx.compose.ui.e.INSTANCE, (124895 & 1) != 0 ? 1.0f : ((Number) v4VarL.getValue()).floatValue(), (124895 & 2) != 0 ? 1.0f : ((Number) v4VarL.getValue()).floatValue(), (124895 & 4) == 0 ? ((Number) v4VarJ.getValue()).floatValue() : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : null, (124895 & NotificationCompat.FLAG_BUBBLE) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? y0.a() : 0L, (32768 & 124895) != 0 ? y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
            boolean zT = mVar.t(zAreEqual) | mVar.changed(this.f8987e) | mVar.P(this.f8983a);
            final String str = this.f8987e;
            final v6 v6Var2 = this.f8983a;
            Object objN2 = mVar.N();
            if (zT || objN2 == m.INSTANCE.a()) {
                objN2 = new Function1() { // from class: c1.c7
                    public final Object invoke(Object obj) {
                        return f7.a.h(zAreEqual, str, v6Var2, (g0) obj);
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
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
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
        final /* synthetic */ Function3<v6, m, Integer, Unit> f8988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v6 f8989b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super v6, ? super m, ? super Integer, Unit> function3, v6 v6Var) {
            this.f8988a = function3;
            this.f8989b = v6Var;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(2017516783, i6, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:317)");
            }
            Function3<v6, m, Integer, Unit> function3 = this.f8988a;
            v6 v6Var = this.f8989b;
            Intrinsics.checkNotNull(v6Var);
            function3.invoke(v6Var, mVar, 0);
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
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8990o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ v6 f8991p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.h f8992q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v6 v6Var, androidx.compose.ui.platform.h hVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8991p = v6Var;
            this.f8992q = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f8991p, this.f8992q, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8990o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                v6 v6Var = this.f8991p;
                if (v6Var != null) {
                    long jM = f7.m(v6Var.getDuration(), this.f8991p.b() != null, this.f8992q);
                    this.f8990o = 1;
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
            this.f8991p.dismiss();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8993a;

        static {
            int[] iArr = new int[x6.values().length];
            try {
                iArr[x6.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x6.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x6.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8993a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8994o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f8995p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f8996q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f8997r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f8998s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(a0.b<Float, o> bVar, boolean z5, k<Float> kVar, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8995p = bVar;
            this.f8996q = z5;
            this.f8997r = kVar;
            this.f8998s = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f8995p, this.f8996q, this.f8997r, this.f8998s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            e eVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8994o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, o> bVar = this.f8995p;
                Float fBoxFloat = Boxing.boxFloat(this.f8996q ? 1.0f : 0.0f);
                k<Float> kVar = this.f8997r;
                this.f8994o = 1;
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
            eVar.f8998s.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8999o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<Float, o> f9000p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f9001q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f9002r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(a0.b<Float, o> bVar, boolean z5, k<Float> kVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9000p = bVar;
            this.f9001q = z5;
            this.f9002r = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f9000p, this.f9001q, this.f9002r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8999o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<Float, o> bVar = this.f9000p;
                Float fBoxFloat = Boxing.boxFloat(this.f9001q ? 1.0f : 0.8f);
                k<Float> kVar = this.f9002r;
                this.f8999o = 1;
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
    private static final void d(final v6 v6Var, androidx.compose.ui.e eVar, final Function3<? super v6, ? super m, ? super Integer, Unit> function3, m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        int i10;
        boolean z5;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Object objN;
        f3 f3Var;
        int i11;
        String strA;
        int i12;
        int iA;
        Function0<z2.g> function0A;
        m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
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
        v6 v6Var2 = v6Var;
        m mVarA2 = mVar.A(1354335728);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA2.changed(v6Var2) : mVarA2.P(v6Var2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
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
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1354335728, i8, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)");
                }
                objN = mVarA2.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new f3();
                    mVarA2.G(objN);
                }
                f3Var = (f3) objN;
                i11 = 6;
                strA = r7.a(q7.INSTANCE.h(), mVarA2, 6);
                if (Intrinsics.areEqual(v6Var2, f3Var.getCurrent())) {
                    i12 = 6;
                    mVarA2.s(95900978);
                    mVarA2.q();
                } else {
                    mVarA2.s(141556995);
                    f3Var.d(v6Var2);
                    listB2 = f3Var.b();
                    arrayList = new ArrayList(listB2.size());
                    size2 = listB2.size();
                    for (i13 = 0; i13 < size2; i13++) {
                        arrayList.add((v6) ((FadeInFadeOutAnimationItem) listB2.get(i13)).c());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    if (!mutableList.contains(v6Var2)) {
                        mutableList.add(v6Var2);
                    }
                    f3Var.b().clear();
                    listB3 = z3.b.b(mutableList);
                    listB4 = f3Var.b();
                    i14 = 0;
                    for (size3 = listB3.size(); i14 < size3; size3 = size3) {
                        v6 v6Var3 = (v6) listB3.get(i14);
                        listB4.add(new FadeInFadeOutAnimationItem(v6Var3, v.e(-1032415134, true, new a(v6Var3, v6Var2, mutableList, f3Var, strA), mVarA2, 54)));
                        i14++;
                        v6Var2 = v6Var;
                        i11 = i11;
                    }
                    i12 = i11;
                    mVarA2.q();
                }
                x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                iA = h.a(mVarA2, 0);
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.Companion companion = z2.g.INSTANCE;
                function0A = companion.a();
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
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                f3Var.e(h.c(mVarA2, 0));
                mVarA2.s(-1757732554);
                listB = f3Var.b();
                size = listB.size();
                for (i10 = 0; i10 < size; i10++) {
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) listB.get(i10);
                    v6 v6Var4 = (v6) fadeInFadeOutAnimationItem.a();
                    Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> function3B = fadeInFadeOutAnimationItem.b();
                    mVarA2.R(-1515535286, v6Var4);
                    function3B.invoke(v.e(2017516783, true, new b(function3, v6Var4), mVarA2, 54), mVarA2, Integer.valueOf(i12));
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.z6
                    public final Object invoke(Object obj, Object obj2) {
                        return f7.e(v6Var, eVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
            if (i15 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(1354335728, i8, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)");
            }
            objN = mVarA2.N();
            if (objN == m.INSTANCE.a()) {
                objN = new f3();
                mVarA2.G(objN);
            }
            f3Var = (f3) objN;
            i11 = 6;
            strA = r7.a(q7.INSTANCE.h(), mVarA2, 6);
            if (Intrinsics.areEqual(v6Var2, f3Var.getCurrent())) {
                mVarA2.s(141556995);
                f3Var.d(v6Var2);
                listB2 = f3Var.b();
                arrayList = new ArrayList(listB2.size());
                size2 = listB2.size();
                while (i13 < size2) {
                    arrayList.add((v6) ((FadeInFadeOutAnimationItem) listB2.get(i13)).c());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                if (!mutableList.contains(v6Var2)) {
                    mutableList.add(v6Var2);
                }
                f3Var.b().clear();
                listB3 = z3.b.b(mutableList);
                listB4 = f3Var.b();
                i14 = 0;
                while (i14 < size3) {
                    v6 v6Var5 = (v6) listB3.get(i14);
                    listB4.add(new FadeInFadeOutAnimationItem(v6Var5, v.e(-1032415134, true, new a(v6Var5, v6Var2, mutableList, f3Var, strA), mVarA2, 54)));
                    i14++;
                    v6Var2 = v6Var;
                    i11 = i11;
                }
                i12 = i11;
                mVarA2.q();
            } else {
                i12 = 6;
                mVarA2.s(95900978);
                mVarA2.q();
            }
            x2.d0 d0VarI2 = q.i(b2.e.INSTANCE.o(), false);
            iA = h.a(mVarA2, 0);
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar4);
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
            z4.b(mVarA, d0VarI2, companion2.e());
            z4.b(mVarA, i0VarF2, companion2.g());
            function2B = companion2.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
            f3Var.e(h.c(mVarA2, 0));
            mVarA2.s(-1757732554);
            listB = f3Var.b();
            size = listB.size();
            while (i10 < size) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (FadeInFadeOutAnimationItem) listB.get(i10);
                v6 v6Var6 = (v6) fadeInFadeOutAnimationItem2.a();
                Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> function3B2 = fadeInFadeOutAnimationItem2.b();
                mVarA2.R(-1515535286, v6Var6);
                function3B2.invoke(v.e(2017516783, true, new b(function3, v6Var6), mVarA2, 54), mVarA2, Integer.valueOf(i12));
                mVarA2.W();
            }
            mVarA2.q();
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.z6
                public final Object invoke(Object obj, Object obj2) {
                    return f7.e(v6Var, eVar3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(v6 v6Var, androidx.compose.ui.e eVar, Function3 function3, int i6, int i7, m mVar, int i8) {
        d(v6Var, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f(@NotNull final g7 g7Var, @Nullable androidx.compose.ui.e eVar, @Nullable Function3<? super v6, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        final androidx.compose.ui.e eVar2;
        final Function3<? super v6, ? super m, ? super Integer, Unit> function4;
        m mVarA = mVar.A(1351125615);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(g7Var) ? 4 : 2) | i6;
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
                function3 = q0.f9701a.a();
            }
            if (w.P()) {
                w.Y(1351125615, i8, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:155)");
            }
            v6 v6VarA = g7Var.a();
            androidx.compose.ui.platform.h hVar = (androidx.compose.ui.platform.h) mVarA.l(g1.c());
            boolean zP = mVarA.P(v6VarA) | mVarA.P(hVar);
            Object objN = mVarA.N();
            if (zP || objN == m.INSTANCE.a()) {
                objN = new c(v6VarA, hVar, null);
                mVarA.G(objN);
            }
            p008n1.Function0.g(v6VarA, (Function2) objN, mVarA, 0);
            Function3<? super v6, ? super m, ? super Integer, Unit> function5 = function3;
            d(g7Var.a(), eVar3, function5, mVarA, i8 & 1008, 0);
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
            w3VarC.a(new Function2() { // from class: c1.y6
                public final Object invoke(Object obj, Object obj2) {
                    return f7.g(g7Var, eVar2, function4, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g7 g7Var, androidx.compose.ui.e eVar, Function3 function3, int i6, int i7, m mVar, int i8) {
        f(g7Var, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v4<Float> j(k<Float> kVar, boolean z5, Function0<Unit> function0, m mVar, int i6, int i7) {
        if ((i7 & 4) != 0) {
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function0() { // from class: c1.a7
                    public final Object invoke() {
                        return f7.k();
                    }
                };
                mVar.G(objN);
            }
            function0 = (Function0) objN;
        }
        Function0<Unit> function1 = function0;
        if (w.P()) {
            w.Y(1016418159, i6, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:340)");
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
            w.Y(2003504988, i6, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:350)");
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
    public static final long m(@NotNull x6 x6Var, boolean z5, @Nullable androidx.compose.ui.platform.h hVar) throws NoWhenBranchMatchedException {
        long j6;
        int i6 = d.f8993a[x6Var.ordinal()];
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
