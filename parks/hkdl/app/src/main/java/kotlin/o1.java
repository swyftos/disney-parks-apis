package kotlin;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import g2.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p002c0.d2;
import p002c0.j1;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.q3;
import q2.j0;
import q2.t0;
import u2.d0;
import u3.h;
import u3.n;
import u3.t;
import y1.e;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0086\u0001\u0010\u001a\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!\u001a;\u0010&\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010%\u001a\u00020\u0014H\u0003¢\u0006\u0004\b&\u0010'\"\u0014\u0010)\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(\"\u0014\u0010*\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010(\"\u0014\u0010,\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062²\u0006\f\u00101\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, d2 = {"Lb1/v1;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Lb1/u1;", "v", "(Lb1/v1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lb1/u1;", "Landroidx/compose/foundation/layout/e0;", "", "Lkotlin/ExtensionFunctionType;", "drawerContent", "Landroidx/compose/ui/Modifier;", "modifier", "drawerState", "gesturesEnabled", "Landroidx/compose/ui/graphics/x1;", "drawerShape", "Lu3/h;", "drawerElevation", "Landroidx/compose/ui/graphics/i0;", "drawerBackgroundColor", "drawerContentColor", "scrimColor", "Lkotlin/Function0;", "content", "h", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lb1/u1;ZLandroidx/compose/ui/graphics/x1;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "", "a", "b", "pos", "u", "(FFF)F", "open", "onClose", "fraction", "color", "j", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "F", "EndDrawerPadding", "DrawerPositionalThreshold", "c", "DrawerVelocityThreshold", "Lz/u2;", "d", "Lz/u2;", "AnimationSpec", "alpha", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,838:1\n1282#2,6:839\n1282#2,6:845\n1282#2,6:851\n1282#2,6:858\n1282#2,3:871\n1285#2,3:875\n1282#2,3:885\n1285#2,3:889\n1282#2,6:903\n1282#2,6:909\n1282#2,6:915\n1282#2,6:921\n1282#2,6:927\n1282#2,6:933\n75#3:857\n607#4:864\n604#4,6:865\n607#4:878\n604#4,6:879\n605#5:874\n605#5:888\n65#6,10:892\n635#7:902\n85#8:939\n113#9:940\n113#9:941\n113#9:942\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt\n*L\n390#1:839,6\n392#1:845,6\n408#1:851,6\n415#1:858,6\n463#1:871,3\n463#1:875,3\n590#1:885,3\n590#1:889,3\n733#1:903,6\n734#1:909,6\n745#1:915,6\n756#1:921,6\n757#1:927,6\n768#1:933,6\n411#1:857\n463#1:864\n463#1:865,6\n590#1:878\n590#1:879,6\n463#1:874\n590#1:888\n723#1:892,10\n727#1:902\n729#1:939\n771#1:940\n772#1:941\n773#1:942\n*E\n"})
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9470c = h.h(400);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u2<Float> f9471d = new u2<>(256, 0, null, 6, null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt$ModalDrawer$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,838:1\n75#2:839\n75#2:846\n75#2:938\n1282#3,6:840\n1282#3,6:926\n1282#3,6:932\n1282#3,6:939\n1282#3,6:945\n70#4:847\n67#4,9:848\n70#4:884\n66#4,10:885\n77#4:925\n77#4:954\n79#5,6:857\n86#5,3:872\n89#5,2:881\n79#5,6:895\n86#5,3:910\n89#5,2:919\n93#5:924\n93#5:953\n347#6,9:863\n356#6:883\n347#6,9:901\n356#6,3:921\n357#6,2:951\n4206#7,6:875\n4206#7,6:913\n32#8:955\n80#9:956\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt$ModalDrawer$1\n*L\n473#1:839\n483#1:846\n511#1:938\n474#1:840,6\n495#1:926,6\n505#1:932,6\n519#1:939,6\n521#1:945,6\n484#1:847\n484#1:848,9\n492#1:884\n492#1:885,10\n492#1:925\n484#1:954\n484#1:857,6\n484#1:872,3\n484#1:881,2\n492#1:895,6\n492#1:910,3\n492#1:919,2\n492#1:924\n484#1:953\n484#1:863,9\n484#1:883\n492#1:901,9\n492#1:921,3\n484#1:951,2\n484#1:875,6\n492#1:913,6\n519#1:955\n519#1:956\n*E\n"})
    static final class a implements Function3<z, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u1 f9472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f9474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f9475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ x1 f9476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f9477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f9478g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f9479h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9480i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f9481j;

        /* JADX INFO: renamed from: b1.o1$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {502}, m = "invokeSuspend", n = {}, s = {})
        static final class C0135a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9482j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ u1 f9483k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0135a(u1 u1Var, Continuation<? super C0135a> continuation) {
                super(2, continuation);
                this.f9483k = u1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0135a(this.f9483k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f9482j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    u1 u1Var = this.f9483k;
                    this.f9482j = 1;
                    if (u1Var.e(this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {530}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9484j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ u1 f9485k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(u1 u1Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f9485k = u1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f9485k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f9484j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    u1 u1Var = this.f9485k;
                    this.f9484j = 1;
                    if (u1Var.e(this) == coroutine_suspended) {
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

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt$ModalDrawer$1$2$7\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,838:1\n87#2:839\n84#2,9:840\n94#2:879\n79#3,6:849\n86#3,3:864\n89#3,2:873\n93#3:878\n347#4,9:855\n356#4,3:875\n4206#5,6:867\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt$ModalDrawer$1$2$7\n*L\n541#1:839\n541#1:840,9\n541#1:879\n541#1:849,6\n541#1:864,3\n541#1:873,2\n541#1:878\n541#1:855,9\n541#1:875,3\n541#1:867,6\n*E\n"})
        static final class c implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<e0, Composer, Integer, Unit> f9486a;

            /* JADX WARN: Multi-variable type inference failed */
            c(Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
                this.f9486a = function3;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(1265707871, i6, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:540)");
                }
                Modifier modifierF = g3.f(Modifier.INSTANCE, 0.0f, 1, null);
                Function3<e0, Composer, Integer, Unit> function3 = this.f9486a;
                d0 d0VarA = b0.a(i.f3440a.k(), e.INSTANCE.k(), composer, 0);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
                w2.g.Companion aVar = w2.g.INSTANCE;
                Function0<w2.g> function0A = aVar.a();
                if (composer.E() == null) {
                    g.d();
                }
                composer.n();
                if (composer.getInserting()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2<w2.g, Integer, Unit> function2B = aVar.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                function3.invoke(f0.f3379a, composer, 6);
                composer.l();
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(u1 u1Var, boolean z6, p0 p0Var, long j6, x1 x1Var, long j7, long j8, float f6, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f9472a = u1Var;
            this.f9473b = z6;
            this.f9474c = p0Var;
            this.f9475d = j6;
            this.f9476e = x1Var;
            this.f9477f = j7;
            this.f9478g = j8;
            this.f9479h = f6;
            this.f9480i = function2;
            this.f9481j = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n i(u1 u1Var, u3.d dVar) {
            return n.c(n.d((((long) MathKt.roundToInt(u1Var.j())) << 32) | (((long) 0) & 4294967295L)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(String str, final u1 u1Var, final p0 p0Var, p004d3.f0 f0Var) {
            p004d3.d0.k0(f0Var, str);
            if (u1Var.h()) {
                p004d3.d0.l(f0Var, null, new Function0() { // from class: b1.m1
                    public final Object invoke() {
                        return Boolean.valueOf(o1.a.k(u1Var, p0Var));
                    }
                }, 1, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean k(u1 u1Var, p0 p0Var) {
            if (!((Boolean) u1Var.f().r().invoke(v1.Closed)).booleanValue()) {
                return true;
            }
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(u1Var, null), 3, (Object) null);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(boolean z6, u1 u1Var, p0 p0Var) {
            if (z6 && ((Boolean) u1Var.f().r().invoke(v1.Closed)).booleanValue()) {
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0135a(u1Var, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float m(float f6, float f7, u1 u1Var) {
            return o1.u(f6, f7, u1Var.j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(u1 u1Var, u3.d dVar, final float f6, final float f7) {
            u1Var.k(dVar);
            q.M(u1Var.f(), k.a(new Function1() { // from class: b1.n1
                public final Object invoke(Object obj) {
                    return o1.a.o(f6, f7, (y0) obj);
                }
            }), null, 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(float f6, float f7, y0 y0Var) {
            y0Var.a(v1.Closed, f6);
            y0Var.a(v1.Open, f7);
            return Unit.INSTANCE;
        }

        public final void h(z zVar, Composer composer, int i6) {
            z zVar2;
            int i7;
            if ((i6 & 6) == 0) {
                zVar2 = zVar;
                i7 = i6 | (composer.changed(zVar2) ? 4 : 2);
            } else {
                zVar2 = zVar;
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1549911011, i7, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:464)");
            }
            long jC = zVar2.getConstraints();
            if (!u3.b.h(jC)) {
                throw new IllegalStateException("Drawer shouldn't have infinite width");
            }
            final float f6 = -u3.b.l(jC);
            final u3.d dVar = (u3.d) composer.p(g1.f());
            boolean zChanged = composer.changed(this.f9472a) | composer.changed(dVar) | composer.x(f6);
            final u1 u1Var = this.f9472a;
            Object objO = composer.O();
            final float f7 = 0.0f;
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: b1.h1
                    public final Object invoke() {
                        return o1.a.n(u1Var, dVar, f6, f7);
                    }
                };
                composer.I(objO);
            }
            p008k1.Function0.i((Function0) objO, composer, 0);
            boolean z6 = composer.p(g1.l()) == t.Rtl;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierE = k.e(companion, this.f9472a.f(), j1.Horizontal, this.f9473b, z6, null, false, 48, null);
            final u1 u1Var2 = this.f9472a;
            final boolean z7 = this.f9473b;
            final p0 p0Var = this.f9474c;
            long j6 = this.f9475d;
            x1 x1Var = this.f9476e;
            long j7 = this.f9477f;
            long j8 = this.f9478g;
            float f8 = this.f9479h;
            Function2<Composer, Integer, Unit> function2 = this.f9480i;
            Function3<e0, Composer, Integer, Unit> function3 = this.f9481j;
            e.Companion companion2 = e.INSTANCE;
            d0 d0VarI = p.i(companion2.o(), false);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierE);
            w2.g.Companion aVar = w2.g.INSTANCE;
            Function0<w2.g> function0A = aVar.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2<w2.g, Integer, Unit> function2B = aVar.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, aVar.f());
            v vVar = v.f3649a;
            d0 d0VarI2 = p.i(companion2.o(), false);
            int iA2 = g.a(composer, 0);
            c0 c0VarI2 = composer.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composer, companion);
            Function0<w2.g> function0A2 = aVar.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarI2, aVar.e());
            q3.b(composerA2, c0VarI2, aVar.g());
            Function2<w2.g, Integer, Unit> function2B2 = aVar.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE3, aVar.f());
            function2.invoke(composer, 0);
            composer.l();
            boolean zH = u1Var2.h();
            boolean zW = composer.w(z7) | composer.changed(u1Var2) | composer.R(p0Var);
            Object objO2 = composer.O();
            if (zW || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function0() { // from class: b1.i1
                    public final Object invoke() {
                        return o1.a.l(z7, u1Var2, p0Var);
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zX = composer.x(f6) | composer.changed(u1Var2);
            Object objO3 = composer.O();
            if (zX || objO3 == Composer.INSTANCE.a()) {
                final float f9 = 0.0f;
                objO3 = new Function0() { // from class: b1.j1
                    public final Object invoke() {
                        return Float.valueOf(o1.a.m(f6, f9, u1Var2));
                    }
                };
                composer.I(objO3);
            }
            o1.j(zH, function0, (Function0) objO3, j6, composer, 0);
            final String strA = v4.a(u4.INSTANCE.e(), composer, 6);
            u3.d dVar2 = (u3.d) composer.p(g1.f());
            Modifier modifierU = g3.u(companion, dVar2.z0(u3.b.n(jC)), dVar2.z0(u3.b.m(jC)), dVar2.z0(u3.b.l(jC)), dVar2.z0(u3.b.k(jC)));
            boolean zChanged2 = composer.changed(u1Var2);
            Object objO4 = composer.O();
            if (zChanged2 || objO4 == Composer.INSTANCE.a()) {
                objO4 = new Function1() { // from class: b1.k1
                    public final Object invoke(Object obj) {
                        return o1.a.i(u1Var2, (u3.d) obj);
                    }
                };
                composer.I(objO4);
            }
            Modifier modifierR = o2.r(e2.c(modifierU, (Function1) objO4), 0.0f, 0.0f, o1.f9468a, 0.0f, 11, null);
            boolean zChanged3 = composer.changed(strA) | composer.changed(u1Var2) | composer.R(p0Var);
            Object objO5 = composer.O();
            if (zChanged3 || objO5 == Composer.INSTANCE.a()) {
                objO5 = new Function1() { // from class: b1.l1
                    public final Object invoke(Object obj) {
                        return o1.a.j(strA, u1Var2, p0Var, (p004d3.f0) obj);
                    }
                };
                composer.I(objO5);
            }
            z4.c(u.f(modifierR, false, (Function1) objO5, 1, null), x1Var, j7, j8, null, f8, s1.v.e(1265707871, true, new c(function3), composer, 54), composer, 1572864, 16);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            h((z) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9487a;

        b(Function0<Unit> function0) {
            this.f9487a = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(Function0 function0, e2.e eVar) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final Function0<Unit> function0 = this.f9487a;
            Object objK = d2.k(j0Var, null, null, null, new Function1() { // from class: b1.p1
                public final Object invoke(Object obj) {
                    return o1.b.b(function0, (e2.e) obj);
                }
            }, continuation, 7, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    static {
        float f6 = 56;
        f9468a = h.h(f6);
        f9469b = h.h(f6);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0111  */
    /* JADX WARN: Code duplicated, block: B:105:0x0115  */
    /* JADX WARN: Code duplicated, block: B:107:0x011d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0120  */
    /* JADX WARN: Code duplicated, block: B:112:0x012d  */
    /* JADX WARN: Code duplicated, block: B:113:0x012f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0138  */
    /* JADX WARN: Code duplicated, block: B:118:0x014c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0186  */
    /* JADX WARN: Code duplicated, block: B:139:0x0189  */
    /* JADX WARN: Code duplicated, block: B:142:0x018f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0199  */
    /* JADX WARN: Code duplicated, block: B:145:0x019c  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01da  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:168:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:171:0x020f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0251  */
    /* JADX WARN: Code duplicated, block: B:176:0x0264  */
    /* JADX WARN: Code duplicated, block: B:179:0x0278  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0101  */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    public static final void h(final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Modifier modifier, u1 u1Var, boolean z6, x1 x1Var, float f6, long j6, long j7, long j8, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        u1 u1Var2;
        int i9;
        boolean z7;
        int i10;
        x1 x1Var2;
        int i11;
        float f7;
        int i12;
        int i13;
        int i14;
        boolean z8;
        final Modifier modifier3;
        final u1 u1Var3;
        final boolean z9;
        final x1 x1Var3;
        final float f8;
        final long j9;
        final long j10;
        final long j11;
        d3 d3VarF;
        Modifier modifier4;
        u1 u1VarV;
        x1 x1VarD;
        float fB;
        long jA;
        long jD;
        long jC;
        u1 u1Var4;
        x1 x1Var4;
        float f9;
        long j12;
        long j13;
        boolean z10;
        Object objO;
        int i15;
        int i16;
        int i17;
        Composer composerD = composer.D(1979404999);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i18 = i7 & 2;
        if (i18 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    u1Var2 = u1Var;
                    int i19 = composerD.changed(u1Var2) ? 256 : 128;
                    i8 |= i19;
                } else {
                    u1Var2 = u1Var;
                }
                i8 |= i19;
            } else {
                u1Var2 = u1Var;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        int i20 = composerD.changed(x1Var2) ? 16384 : 8192;
                        i8 |= i20;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i20;
                } else {
                    x1Var2 = x1Var;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        f7 = f6;
                        if (composerD.x(f7)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            i17 = i8;
                            int i21 = composerD.A(j6) ? 1048576 : 524288;
                            i13 = i17 | i21;
                        } else {
                            i17 = i8;
                        }
                        i13 = i17 | i21;
                    } else {
                        i13 = i8;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0 || !composerD.A(j7)) {
                            i16 = 4194304;
                        } else {
                            i16 = 8388608;
                        }
                        i13 |= i16;
                    }
                    if ((100663296 & i6) != 0) {
                        if ((i7 & 256) == 0 || !composerD.A(j8)) {
                            i15 = 33554432;
                        } else {
                            i15 = 67108864;
                        }
                        i13 |= i15;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i14 = 536870912;
                            } else {
                                i14 = 268435456;
                            }
                            i13 |= i14;
                        }
                        if ((306783379 & i13) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i13 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i18 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i7 & 4) != 0) {
                                    u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                    i13 &= -897;
                                } else {
                                    u1VarV = u1Var2;
                                }
                                if (i9 != 0) {
                                    z7 = true;
                                }
                                if ((i7 & 16) != 0) {
                                    x1VarD = z0.f9885a.d(composerD, 6);
                                    i13 &= -57345;
                                } else {
                                    x1VarD = x1Var2;
                                }
                                if (i11 != 0) {
                                    fB = z0.f9885a.b();
                                } else {
                                    fB = f7;
                                }
                                if ((i7 & 64) != 0) {
                                    jA = z0.f9885a.a(composerD, 6);
                                    i13 &= -3670017;
                                } else {
                                    jA = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                    i13 &= -29360129;
                                } else {
                                    jD = j7;
                                }
                                if ((i7 & 256) != 0) {
                                    jC = z0.f9885a.c(composerD, 6);
                                    i13 &= -234881025;
                                } else {
                                    jC = j8;
                                }
                                u1Var4 = u1VarV;
                                x1Var4 = x1VarD;
                                f9 = fB;
                                j12 = jA;
                                j13 = jD;
                                z10 = z7;
                            } else {
                                composerD.r();
                                if ((i7 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i7 & 16) != 0) {
                                    i13 &= -57345;
                                }
                                if ((i7 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i7 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i7 & 256) != 0) {
                                    i13 &= -234881025;
                                }
                                j12 = j6;
                                j13 = j7;
                                jC = j8;
                                modifier4 = modifier2;
                                u1Var4 = u1Var2;
                                z10 = z7;
                                x1Var4 = x1Var2;
                                f9 = f7;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                            }
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO);
                            }
                            y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                            u1Var3 = u1Var4;
                            z9 = z10;
                            j11 = jC;
                            x1Var3 = x1Var4;
                            j9 = j12;
                            j10 = j13;
                            f8 = f9;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            u1Var3 = u1Var2;
                            z9 = z7;
                            x1Var3 = x1Var2;
                            f8 = f7;
                            j9 = j6;
                            j10 = j7;
                            j11 = j8;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.c1
                                public final Object invoke(Object obj, Object obj2) {
                                    return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 805306368;
                    if ((306783379 & i13) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        } else {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                        }
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        u1Var3 = u1Var4;
                        z9 = z10;
                        j11 = jC;
                        x1Var3 = x1Var4;
                        j9 = j12;
                        j10 = j13;
                        f8 = f9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        u1Var3 = u1Var2;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        f8 = f7;
                        j9 = j6;
                        j10 = j7;
                        j11 = j8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.c1
                            public final Object invoke(Object obj, Object obj2) {
                                return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                f7 = f6;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i17 = i8;
                        if (composerD.A(j6)) {
                        }
                        i13 = i17 | i21;
                    } else {
                        i17 = i8;
                    }
                    i13 = i17 | i21;
                } else {
                    i13 = i8;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i13 |= i16;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i13 |= i15;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i13 |= i14;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        } else {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                        }
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        u1Var3 = u1Var4;
                        z9 = z10;
                        j11 = jC;
                        x1Var3 = x1Var4;
                        j9 = j12;
                        j10 = j13;
                        f8 = f9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        u1Var3 = u1Var2;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        f8 = f7;
                        j9 = j6;
                        j10 = j7;
                        j11 = j8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.c1
                            public final Object invoke(Object obj, Object obj2) {
                                return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((306783379 & i13) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    } else {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    u1Var3 = u1Var4;
                    z9 = z10;
                    j11 = jC;
                    x1Var3 = x1Var4;
                    j9 = j12;
                    j10 = j13;
                    f8 = f9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    u1Var3 = u1Var2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    f8 = f7;
                    j9 = j6;
                    j10 = j7;
                    j11 = j8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.c1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i20;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i20;
            } else {
                x1Var2 = x1Var;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i17 = i8;
                        if (composerD.A(j6)) {
                        }
                        i13 = i17 | i21;
                    } else {
                        i17 = i8;
                    }
                    i13 = i17 | i21;
                } else {
                    i13 = i8;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i13 |= i16;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i13 |= i15;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i13 |= i14;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        } else {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                        }
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        u1Var3 = u1Var4;
                        z9 = z10;
                        j11 = jC;
                        x1Var3 = x1Var4;
                        j9 = j12;
                        j10 = j13;
                        f8 = f9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        u1Var3 = u1Var2;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        f8 = f7;
                        j9 = j6;
                        j10 = j7;
                        j11 = j8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.c1
                            public final Object invoke(Object obj, Object obj2) {
                                return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((306783379 & i13) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    } else {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    u1Var3 = u1Var4;
                    z9 = z10;
                    j11 = jC;
                    x1Var3 = x1Var4;
                    j9 = j12;
                    j10 = j13;
                    f8 = f9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    u1Var3 = u1Var2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    f8 = f7;
                    j9 = j6;
                    j10 = j7;
                    j11 = j8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.c1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i17 = i8;
                    if (composerD.A(j6)) {
                    }
                    i13 = i17 | i21;
                } else {
                    i17 = i8;
                }
                i13 = i17 | i21;
            } else {
                i13 = i8;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i13 |= i16;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i13 |= i15;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i13 |= i14;
                }
                if ((306783379 & i13) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    } else {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    u1Var3 = u1Var4;
                    z9 = z10;
                    j11 = jC;
                    x1Var3 = x1Var4;
                    j9 = j12;
                    j10 = j13;
                    f8 = f9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    u1Var3 = u1Var2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    f8 = f7;
                    j9 = j6;
                    j10 = j7;
                    j11 = j8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.c1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((306783379 & i13) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                } else {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                u1Var3 = u1Var4;
                z9 = z10;
                j11 = jC;
                x1Var3 = x1Var4;
                j9 = j12;
                j10 = j13;
                f8 = f9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                u1Var3 = u1Var2;
                z9 = z7;
                x1Var3 = x1Var2;
                f8 = f7;
                j9 = j6;
                j10 = j7;
                j11 = j8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                u1Var2 = u1Var;
                if (composerD.changed(u1Var2)) {
                }
                i8 |= i19;
            } else {
                u1Var2 = u1Var;
            }
            i8 |= i19;
        } else {
            u1Var2 = u1Var;
        }
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i20;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i20;
            } else {
                x1Var2 = x1Var;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    f7 = f6;
                    if (composerD.x(f7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i17 = i8;
                        if (composerD.A(j6)) {
                        }
                        i13 = i17 | i21;
                    } else {
                        i17 = i8;
                    }
                    i13 = i17 | i21;
                } else {
                    i13 = i8;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i13 |= i16;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0) {
                        i15 = 33554432;
                    } else {
                        i15 = 33554432;
                    }
                    i13 |= i15;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i13 |= i14;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i13 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        } else {
                            if (i18 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i7 & 4) != 0) {
                                u1VarV = v(v1.Closed, null, composerD, 6, 2);
                                i13 &= -897;
                            } else {
                                u1VarV = u1Var2;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarD = z0.f9885a.d(composerD, 6);
                                i13 &= -57345;
                            } else {
                                x1VarD = x1Var2;
                            }
                            if (i11 != 0) {
                                fB = z0.f9885a.b();
                            } else {
                                fB = f7;
                            }
                            if ((i7 & 64) != 0) {
                                jA = z0.f9885a.a(composerD, 6);
                                i13 &= -3670017;
                            } else {
                                jA = j6;
                            }
                            if ((i7 & 128) != 0) {
                                jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 256) != 0) {
                                jC = z0.f9885a.c(composerD, 6);
                                i13 &= -234881025;
                            } else {
                                jC = j8;
                            }
                            u1Var4 = u1VarV;
                            x1Var4 = x1VarD;
                            f9 = fB;
                            j12 = jA;
                            j13 = jD;
                            z10 = z7;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                        }
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                        u1Var3 = u1Var4;
                        z9 = z10;
                        j11 = jC;
                        x1Var3 = x1Var4;
                        j9 = j12;
                        j10 = j13;
                        f8 = f9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        u1Var3 = u1Var2;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        f8 = f7;
                        j9 = j6;
                        j10 = j7;
                        j11 = j8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.c1
                            public final Object invoke(Object obj, Object obj2) {
                                return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 805306368;
                if ((306783379 & i13) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    } else {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    u1Var3 = u1Var4;
                    z9 = z10;
                    j11 = jC;
                    x1Var3 = x1Var4;
                    j9 = j12;
                    j10 = j13;
                    f8 = f9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    u1Var3 = u1Var2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    f8 = f7;
                    j9 = j6;
                    j10 = j7;
                    j11 = j8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.c1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            f7 = f6;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i17 = i8;
                    if (composerD.A(j6)) {
                    }
                    i13 = i17 | i21;
                } else {
                    i17 = i8;
                }
                i13 = i17 | i21;
            } else {
                i13 = i8;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i13 |= i16;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i13 |= i15;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i13 |= i14;
                }
                if ((306783379 & i13) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    } else {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    u1Var3 = u1Var4;
                    z9 = z10;
                    j11 = jC;
                    x1Var3 = x1Var4;
                    j9 = j12;
                    j10 = j13;
                    f8 = f9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    u1Var3 = u1Var2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    f8 = f7;
                    j9 = j6;
                    j10 = j7;
                    j11 = j8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.c1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((306783379 & i13) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                } else {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                u1Var3 = u1Var4;
                z9 = z10;
                j11 = jC;
                x1Var3 = x1Var4;
                j9 = j12;
                j10 = j13;
                f8 = f9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                u1Var3 = u1Var2;
                z9 = z7;
                x1Var3 = x1Var2;
                f8 = f7;
                j9 = j6;
                j10 = j7;
                j11 = j8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                }
                i8 |= i20;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i20;
        } else {
            x1Var2 = x1Var;
        }
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                f7 = f6;
                if (composerD.x(f7)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i17 = i8;
                    if (composerD.A(j6)) {
                    }
                    i13 = i17 | i21;
                } else {
                    i17 = i8;
                }
                i13 = i17 | i21;
            } else {
                i13 = i8;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i13 |= i16;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i15 = 33554432;
                } else {
                    i15 = 33554432;
                }
                i13 |= i15;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i13 |= i14;
                }
                if ((306783379 & i13) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i13 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    } else {
                        if (i18 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            u1VarV = v(v1.Closed, null, composerD, 6, 2);
                            i13 &= -897;
                        } else {
                            u1VarV = u1Var2;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarD = z0.f9885a.d(composerD, 6);
                            i13 &= -57345;
                        } else {
                            x1VarD = x1Var2;
                        }
                        if (i11 != 0) {
                            fB = z0.f9885a.b();
                        } else {
                            fB = f7;
                        }
                        if ((i7 & 64) != 0) {
                            jA = z0.f9885a.a(composerD, 6);
                            i13 &= -3670017;
                        } else {
                            jA = j6;
                        }
                        if ((i7 & 128) != 0) {
                            jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 256) != 0) {
                            jC = z0.f9885a.c(composerD, 6);
                            i13 &= -234881025;
                        } else {
                            jC = j8;
                        }
                        u1Var4 = u1VarV;
                        x1Var4 = x1VarD;
                        f9 = fB;
                        j12 = jA;
                        j13 = jD;
                        z10 = z7;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    u1Var3 = u1Var4;
                    z9 = z10;
                    j11 = jC;
                    x1Var3 = x1Var4;
                    j9 = j12;
                    j10 = j13;
                    f8 = f9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    u1Var3 = u1Var2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    f8 = f7;
                    j9 = j6;
                    j10 = j7;
                    j11 = j8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.c1
                        public final Object invoke(Object obj, Object obj2) {
                            return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 805306368;
            if ((306783379 & i13) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                } else {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                u1Var3 = u1Var4;
                z9 = z10;
                j11 = jC;
                x1Var3 = x1Var4;
                j9 = j12;
                j10 = j13;
                f8 = f9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                u1Var3 = u1Var2;
                z9 = z7;
                x1Var3 = x1Var2;
                f8 = f7;
                j9 = j6;
                j10 = j7;
                j11 = j8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        f7 = f6;
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                i17 = i8;
                if (composerD.A(j6)) {
                }
                i13 = i17 | i21;
            } else {
                i17 = i8;
            }
            i13 = i17 | i21;
        } else {
            i13 = i8;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 128) == 0) {
                i16 = 4194304;
            } else {
                i16 = 4194304;
            }
            i13 |= i16;
        }
        if ((100663296 & i6) != 0) {
            if ((i7 & 256) == 0) {
                i15 = 33554432;
            } else {
                i15 = 33554432;
            }
            i13 |= i15;
        }
        if ((i7 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.R(function2)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i13 |= i14;
            }
            if ((306783379 & i13) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i13 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                } else {
                    if (i18 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        u1VarV = v(v1.Closed, null, composerD, 6, 2);
                        i13 &= -897;
                    } else {
                        u1VarV = u1Var2;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarD = z0.f9885a.d(composerD, 6);
                        i13 &= -57345;
                    } else {
                        x1VarD = x1Var2;
                    }
                    if (i11 != 0) {
                        fB = z0.f9885a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 64) != 0) {
                        jA = z0.f9885a.a(composerD, 6);
                        i13 &= -3670017;
                    } else {
                        jA = j6;
                    }
                    if ((i7 & 128) != 0) {
                        jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        jC = z0.f9885a.c(composerD, 6);
                        i13 &= -234881025;
                    } else {
                        jC = j8;
                    }
                    u1Var4 = u1VarV;
                    x1Var4 = x1VarD;
                    f9 = fB;
                    j12 = jA;
                    j13 = jD;
                    z10 = z7;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                u1Var3 = u1Var4;
                z9 = z10;
                j11 = jC;
                x1Var3 = x1Var4;
                j9 = j12;
                j10 = j13;
                f8 = f9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                u1Var3 = u1Var2;
                z9 = z7;
                x1Var3 = x1Var2;
                f8 = f7;
                j9 = j6;
                j10 = j7;
                j11 = j8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.c1
                    public final Object invoke(Object obj, Object obj2) {
                        return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 805306368;
        if ((306783379 & i13) != 306783378) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i13 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i18 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 4) != 0) {
                    u1VarV = v(v1.Closed, null, composerD, 6, 2);
                    i13 &= -897;
                } else {
                    u1VarV = u1Var2;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 16) != 0) {
                    x1VarD = z0.f9885a.d(composerD, 6);
                    i13 &= -57345;
                } else {
                    x1VarD = x1Var2;
                }
                if (i11 != 0) {
                    fB = z0.f9885a.b();
                } else {
                    fB = f7;
                }
                if ((i7 & 64) != 0) {
                    jA = z0.f9885a.a(composerD, 6);
                    i13 &= -3670017;
                } else {
                    jA = j6;
                }
                if ((i7 & 128) != 0) {
                    jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    jC = z0.f9885a.c(composerD, 6);
                    i13 &= -234881025;
                } else {
                    jC = j8;
                }
                u1Var4 = u1VarV;
                x1Var4 = x1VarD;
                f9 = fB;
                j12 = jA;
                j13 = jD;
                z10 = z7;
            } else {
                if (i18 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 4) != 0) {
                    u1VarV = v(v1.Closed, null, composerD, 6, 2);
                    i13 &= -897;
                } else {
                    u1VarV = u1Var2;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 16) != 0) {
                    x1VarD = z0.f9885a.d(composerD, 6);
                    i13 &= -57345;
                } else {
                    x1VarD = x1Var2;
                }
                if (i11 != 0) {
                    fB = z0.f9885a.b();
                } else {
                    fB = f7;
                }
                if ((i7 & 64) != 0) {
                    jA = z0.f9885a.a(composerD, 6);
                    i13 &= -3670017;
                } else {
                    jA = j6;
                }
                if ((i7 & 128) != 0) {
                    jD = f0.d(jA, composerD, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    jC = z0.f9885a.c(composerD, 6);
                    i13 &= -234881025;
                } else {
                    jC = j8;
                }
                u1Var4 = u1VarV;
                x1Var4 = x1VarD;
                f9 = fB;
                j12 = jA;
                j13 = jD;
                z10 = z7;
            }
            composerD.J();
            if (d.P()) {
                d.Y(1979404999, i13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
            }
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            y.c(g3.f(modifier4, 0.0f, 1, null), null, false, s1.v.e(-1549911011, true, new a(u1Var4, z10, (p0) objO, jC, x1Var4, j12, j13, f9, function2, function3), composerD, 54), composerD, 3072, 6);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
            u1Var3 = u1Var4;
            z9 = z10;
            j11 = jC;
            x1Var3 = x1Var4;
            j9 = j12;
            j10 = j13;
            f8 = f9;
        } else {
            composerD.r();
            modifier3 = modifier2;
            u1Var3 = u1Var2;
            z9 = z7;
            x1Var3 = x1Var2;
            f8 = f7;
            j9 = j6;
            j10 = j7;
            j11 = j8;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.c1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.i(function3, modifier3, u1Var3, z9, x1Var3, f8, j9, j10, j11, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function3 function3, Modifier modifier, u1 u1Var, boolean z6, x1 x1Var, float f6, long j6, long j7, long j8, Function2 function2, int i6, int i7, Composer composer, int i8) {
        h(function3, modifier, u1Var, z6, x1Var, f6, j6, j7, j8, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final boolean z6, final Function0<Unit> function0, final Function0<Float> function1, final long j6, Composer composer, final int i6) {
        int i7;
        Modifier modifierE;
        Composer composerD = composer.D(1983403750);
        if ((i6 & 6) == 0) {
            i7 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.A(j6) ? 2048 : 1024;
        }
        if (composerD.g((i7 & 1171) != 1170, i7 & 1)) {
            if (d.P()) {
                d.Y(1983403750, i7, -1, "androidx.compose.material.Scrim (Drawer.kt:751)");
            }
            final String strA = v4.a(u4.INSTANCE.a(), composerD, 6);
            if (z6) {
                composerD.v(1716233810);
                Modifier.Companion companion = Modifier.INSTANCE;
                int i8 = i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                boolean z7 = i8 == 32;
                Object objO = composerD.O();
                if (z7 || objO == Composer.INSTANCE.a()) {
                    objO = new b(function0);
                    composerD.I(objO);
                }
                Modifier modifierC = t0.c(companion, function0, (PointerInputEventHandler) objO);
                boolean zChanged = (i8 == 32) | composerD.changed(strA);
                Object objO2 = composerD.O();
                if (zChanged || objO2 == Composer.INSTANCE.a()) {
                    objO2 = new Function1() { // from class: b1.d1
                        public final Object invoke(Object obj) {
                            return o1.k(strA, function0, (p004d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                modifierE = u.e(modifierC, true, (Function1) objO2);
                composerD.t();
            } else {
                composerD.v(1716557884);
                composerD.t();
                modifierE = Modifier.INSTANCE;
            }
            Modifier modifierThen = g3.f(Modifier.INSTANCE, 0.0f, 1, null).then(modifierE);
            boolean z8 = ((i7 & 7168) == 2048) | ((i7 & 896) == 256);
            Object objO3 = composerD.O();
            if (z8 || objO3 == Composer.INSTANCE.a()) {
                objO3 = new Function1() { // from class: b1.e1
                    public final Object invoke(Object obj) {
                        return o1.m(j6, function1, (f) obj);
                    }
                };
                composerD.I(objO3);
            }
            w.b(modifierThen, (Function1) objO3, composerD, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.f1
                public final Object invoke(Object obj, Object obj2) {
                    return o1.n(z6, function0, function1, j6, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, final Function0 function0, p004d3.f0 f0Var) {
        p004d3.d0.d0(f0Var, str);
        p004d3.d0.A(f0Var, null, new Function0() { // from class: b1.g1
            public final Object invoke() {
                return Boolean.valueOf(o1.l(function0));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(long j6, Function0 function0, f fVar) {
        f.L1(fVar, j6, 0L, 0L, ((Number) function0.invoke()).floatValue(), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z6, Function0 function0, Function0 function1, long j6, int i6, Composer composer, int i7) {
        j(z6, function0, function1, j6, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float u(float f6, float f7, float f8) {
        float f9 = (f8 - f6) / (f7 - f6);
        if (f9 < 0.0f) {
            f9 = 0.0f;
        }
        if (f9 > 1.0f) {
            return 1.0f;
        }
        return f9;
    }

    public static final u1 v(final v1 v1Var, final Function1<? super v1, Boolean> function1, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: b1.a1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(o1.w((v1) obj));
                    }
                };
                composer.I(objO);
            }
            function1 = (Function1) objO;
        }
        if (d.P()) {
            d.Y(-1435874229, i6, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:390)");
        }
        Object[] objArr = new Object[0];
        u1.z<u1, v1> zVarC = u1.INSTANCE.c(function1);
        boolean z6 = true;
        boolean z7 = (((i6 & 14) ^ 6) > 4 && composer.z(v1Var.ordinal())) || (i6 & 6) == 4;
        if ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 || !composer.changed(function1)) && (i6 & 48) != 32) {
            z6 = false;
        }
        boolean z8 = z7 | z6;
        Object objO2 = composer.O();
        if (z8 || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function0() { // from class: b1.b1
                public final Object invoke() {
                    return o1.x(v1Var, function1);
                }
            };
            composer.I(objO2);
        }
        u1 u1Var = (u1) u1.h.i(objArr, zVarC, (Function0) objO2, composer, 0);
        if (d.P()) {
            d.X();
        }
        return u1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(v1 v1Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1 x(v1 v1Var, Function1 function1) {
        return new u1(v1Var, function1);
    }
}
