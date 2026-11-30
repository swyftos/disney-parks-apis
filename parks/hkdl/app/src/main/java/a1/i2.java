package a1;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import b0.ContextMenuState;
import g3.x2;
import g3.y2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;
import p009o0.c3;
import p009o0.j3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a:\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011*\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "La1/n1;", "manager", "H", "(Landroidx/compose/ui/Modifier;La1/n1;)Landroidx/compose/ui/Modifier;", "Lkotlinx/coroutines/p0;", "coroutineScope", "n", "(Landroidx/compose/ui/Modifier;La1/n1;Lkotlinx/coroutines/p0;)Landroidx/compose/ui/Modifier;", "Lb0/q;", "contextMenuState", "Lk1/n3;", "Lo0/c3;", "itemsAvailability", "Lkotlin/Function1;", "Lb0/o;", "", "Lkotlin/ExtensionFunctionType;", "y", "(La1/n1;Lb0/q;Lk1/n3;)Lkotlin/jvm/functions/Function1;", "Lq2/o;", "", "G", "(Lq2/o;)Z", "isShiftPressed", "Lu3/r;", "magnifierSize", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n+ 2 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n*L\n1#1,163:1\n202#2,7:164\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n*L\n151#1:164,7\n*E\n"})
public final class i2 {

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1", f = "TextFieldSelectionManager.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f96j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n1 f97k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n1 n1Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f97k = n1Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f97k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f96j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f97k.E();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2", f = "TextFieldSelectionManager.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f98j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n1 f99k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n1 n1Var, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f99k = n1Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f99k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f98j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            n1 n1Var = this.f99k;
            n1Var.A(n1Var.g0());
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3", f = "TextFieldSelectionManager.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f100j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n1 f101k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n1 n1Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f101k = n1Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f101k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f100j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f101k.s0();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1", f = "TextFieldSelectionManager.android.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f102j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f103k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f103k = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f103k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f102j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.f103k;
                this.f102j = 1;
                if (function1.invoke(this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt$textFieldMagnifier$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,163:1\n75#2:164\n1282#3,6:165\n1282#3,6:171\n1282#3,6:177\n85#4:183\n117#4,2:184\n30#5:186\n80#6:187\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt$textFieldMagnifier$1\n*L\n63#1:164\n64#1:165,6\n66#1:171,6\n67#1:177,6\n64#1:183\n64#1:184,2\n73#1:186\n73#1:187\n*E\n"})
    static final class e implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n1 f104a;

        e(n1 n1Var) {
            this.f104a = n1Var;
        }

        private static final long f(p008k1.o1<u3.r> o1Var) {
            return o1Var.getValue().getPackedValue();
        }

        private static final void g(p008k1.o1<u3.r> o1Var, long j6) {
            o1Var.setValue(u3.r.b(j6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e2.e h(n1 n1Var, p008k1.o1 o1Var) {
            return e2.e.d(u1.d(n1Var, f(o1Var)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Modifier i(final u3.d dVar, final p008k1.o1 o1Var, final Function0 function0) {
            return androidx.compose.foundation.q1.f(Modifier.INSTANCE, new Function1() { // from class: a1.l2
                public final Object invoke(Object obj) {
                    return i2.e.j(function0, (u3.d) obj);
                }
            }, null, new Function1() { // from class: a1.m2
                public final Object invoke(Object obj) {
                    return i2.e.k(dVar, o1Var, (u3.k) obj);
                }
            }, 0.0f, true, 0L, 0.0f, 0.0f, false, androidx.compose.foundation.c2.INSTANCE.a(), 490, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e2.e j(Function0 function0, u3.d dVar) {
            return (e2.e) function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit k(u3.d dVar, p008k1.o1 o1Var, u3.k kVar) {
            g(o1Var, u3.r.c((((long) dVar.o1(u3.k.h(kVar.getPackedValue()))) << 32) | (((long) dVar.o1(u3.k.g(kVar.getPackedValue()))) & 4294967295L)));
            return Unit.INSTANCE;
        }

        public final Modifier e(Modifier modifier, Composer composer, int i6) {
            composer.v(1980580247);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1980580247, i6, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:62)");
            }
            final u3.d dVar = (u3.d) composer.p(androidx.compose.ui.platform.g1.f());
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = androidx.compose.runtime.k0.d(u3.r.b(u3.r.INSTANCE.a()), null, 2, null);
                composer.I(objO);
            }
            final p008k1.o1 o1Var = (p008k1.o1) objO;
            boolean zR = composer.R(this.f104a);
            final n1 n1Var = this.f104a;
            Object objO2 = composer.O();
            if (zR || objO2 == companion.a()) {
                objO2 = new Function0() { // from class: a1.j2
                    public final Object invoke() {
                        return i2.e.h(n1Var, o1Var);
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zChanged = composer.changed(dVar);
            Object objO3 = composer.O();
            if (zChanged || objO3 == companion.a()) {
                objO3 = new Function1() { // from class: a1.k2
                    public final Object invoke(Object obj) {
                        return i2.e.i(dVar, o1Var, (Function0) obj);
                    }
                };
                composer.I(objO3);
            }
            Modifier modifierG = y0.g(modifier, function0, (Function1) objO3);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierG;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return e((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(n1 n1Var) {
        n1Var.E();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(n1 n1Var) {
        n1Var.A(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(n1 n1Var) {
        n1Var.s0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(n1 n1Var) {
        n1Var.t0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(n1 n1Var) {
        n1Var.t();
        return Unit.INSTANCE;
    }

    private static final void F(b0.o oVar, ContextMenuState contextMenuState, j3 j3Var, boolean z6, Function0<Unit> function0) {
        if (z6) {
            b0.o.f(oVar, new p009o0.y0(j3Var), null, false, null, new p009o0.z0(function0, contextMenuState), 14, null);
        }
    }

    public static final boolean G(q2.o oVar) {
        return false;
    }

    public static final Modifier H(Modifier modifier, n1 n1Var) {
        return !androidx.compose.foundation.q1.d(0, 1, null) ? modifier : androidx.compose.ui.c.c(modifier, null, new e(n1Var), 1, null);
    }

    public static final Modifier n(Modifier modifier, final n1 n1Var, final kotlinx.coroutines.p0 p0Var) {
        return androidx.compose.foundation.text.contextmenu.modifier.e.a(modifier, new Function2() { // from class: a1.v1
            public final Object invoke(Object obj, Object obj2) {
                return i2.o(n1Var, p0Var, (q0.a) obj, (Context) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(final n1 n1Var, final kotlinx.coroutines.p0 p0Var, q0.a aVar, final Context context) {
        boolean zS = n1Var.S();
        g3.e eVarI0 = n1Var.i0();
        x2 x2VarB = null;
        String text = eVarI0 != null ? eVarI0.getText() : null;
        x2 latestSelection = n1Var.getLatestSelection();
        if (latestSelection != null) {
            long packedValue = latestSelection.getPackedValue();
            l3.i0 offsetMapping = n1Var.getOffsetMapping();
            x2VarB = x2.b(y2.b(offsetMapping.b(x2.n(packedValue)), offsetMapping.b(x2.i(packedValue))));
        }
        w.f(aVar, context, zS, text, x2VarB, n1Var.getPlatformSelectionBehaviors(), new Function1() { // from class: a1.z1
            public final Object invoke(Object obj) {
                return i2.p(n1Var, p0Var, context, (q0.a) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(final n1 n1Var, kotlinx.coroutines.p0 p0Var, Context context, q0.a aVar) {
        aVar.d();
        w(aVar, p0Var, context, j3.Cut, n1Var.w(), new a(n1Var, null));
        w(aVar, p0Var, context, j3.Copy, n1Var.v(), new b(n1Var, null));
        w(aVar, p0Var, context, j3.Paste, n1Var.x(), new c(n1Var, null));
        t(aVar, context, j3.SelectAll, n1Var.y(), new Function0() { // from class: a1.a2
            public final Object invoke() {
                return Boolean.valueOf(i2.q(n1Var));
            }
        }, new Function0() { // from class: a1.b2
            public final Object invoke() {
                return i2.r(n1Var);
            }
        });
        u(aVar, context, j3.Autofill, n1Var.u(), null, new Function0() { // from class: a1.c2
            public final Object invoke() {
                return i2.s(n1Var);
            }
        }, 8, null);
        aVar.d();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(n1 n1Var) {
        return !n1Var.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(n1 n1Var) {
        n1Var.t0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(n1 n1Var) {
        n1Var.t();
        return Unit.INSTANCE;
    }

    private static final void t(q0.a aVar, Context context, j3 j3Var, boolean z6, final Function0<Boolean> function0, final Function0<Unit> function1) {
        p009o0.x0.i(aVar, context.getResources(), j3Var, z6, new Function1() { // from class: a1.y1
            public final Object invoke(Object obj) {
                return i2.v(function1, function0, (r0.g) obj);
            }
        });
    }

    static /* synthetic */ void u(q0.a aVar, Context context, j3 j3Var, boolean z6, Function0 function0, Function0 function1, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            function0 = null;
        }
        t(aVar, context, j3Var, z6, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function0 function0, Function0 function1, r0.g gVar) {
        function0.invoke();
        if (function1 != null ? ((Boolean) function1.invoke()).booleanValue() : true) {
            gVar.close();
        }
        return Unit.INSTANCE;
    }

    private static final void w(q0.a aVar, final kotlinx.coroutines.p0 p0Var, Context context, j3 j3Var, boolean z6, final Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        u(aVar, context, j3Var, z6, null, new Function0() { // from class: a1.x1
            public final Object invoke() {
                return i2.x(p0Var, function1);
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(kotlinx.coroutines.p0 p0Var, Function1 function1) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new d(function1, null), 1, (Object) null);
        return Unit.INSTANCE;
    }

    public static final Function1<b0.o, Unit> y(final n1 n1Var, final ContextMenuState contextMenuState, final n3<c3> n3Var) {
        return new Function1() { // from class: a1.d2
            public final Object invoke(Object obj) {
                return i2.z(n3Var, n1Var, contextMenuState, (b0.o) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(n3 n3Var, final n1 n1Var, ContextMenuState contextMenuState, b0.o oVar) {
        int value = ((c3) n3Var.getValue()).getValue();
        F(oVar, contextMenuState, j3.Cut, c3.h(value), new Function0() { // from class: a1.e2
            public final Object invoke() {
                return i2.A(n1Var);
            }
        });
        F(oVar, contextMenuState, j3.Copy, c3.g(value), new Function0() { // from class: a1.f2
            public final Object invoke() {
                return i2.B(n1Var);
            }
        });
        F(oVar, contextMenuState, j3.Paste, c3.i(value), new Function0() { // from class: a1.g2
            public final Object invoke() {
                return i2.C(n1Var);
            }
        });
        F(oVar, contextMenuState, j3.SelectAll, c3.j(value), new Function0() { // from class: a1.h2
            public final Object invoke() {
                return i2.D(n1Var);
            }
        });
        F(oVar, contextMenuState, j3.Autofill, c3.f(value), new Function0() { // from class: a1.w1
            public final Object invoke() {
                return i2.E(n1Var);
            }
        });
        return Unit.INSTANCE;
    }
}
