package p009p0;

import android.content.res.Resources;
import androidx.compose.foundation.j0;
import b1.i2;
import b1.n1;
import c0.ContextMenuState;
import c0.g;
import c0.o;
import c0.r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b2;
import p008n1.b3;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import r0.c;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aD\u0010\u0012\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0002\b\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0014\u0010\u0015\u001a\u00020\u0014*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lb1/n1;", "manager", "Lkotlin/Function0;", "", "content", "d", "(Lb1/n1;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lr0/a;", "Landroid/content/res/Resources;", "resources", "Lp0/j3;", "item", "", "enabled", "Lkotlin/Function1;", "Ls0/g;", "Lkotlin/ExtensionFunctionType;", "onClick", "i", "(Lr0/a;Landroid/content/res/Resources;Lp0/j3;ZLkotlin/jvm/functions/Function1;)V", "Lp0/c3;", "h", "(Lb1/n1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,292:1\n1282#2,6:293\n1282#2,3:306\n1285#2,3:310\n1282#2,6:313\n1282#2,6:319\n1282#2,6:325\n1282#2,6:331\n1282#2,6:337\n1282#2,3:350\n1285#2,3:354\n1282#2,6:357\n1282#2,6:363\n1282#2,6:369\n1282#2,6:375\n1282#2,6:381\n1282#2,6:387\n607#3:299\n604#3,6:300\n607#3:343\n604#3,6:344\n605#4:309\n605#4:353\n*S KotlinDebug\n*F\n+ 1 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n*L\n57#1:293,6\n58#1:306,3\n58#1:310,3\n59#1:313,6\n63#1:319,6\n66#1:325,6\n87#1:331,6\n100#1:337,6\n101#1:350,3\n101#1:354,3\n102#1:357,6\n107#1:363,6\n122#1:369,6\n125#1:375,6\n141#1:381,6\n144#1:387,6\n58#1:299\n58#1:300,6\n101#1:343\n101#1:344,6\n58#1:309\n101#1:353\n*E\n"})
public final class x0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$2$1$1", f = "ContextMenu.android.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f21000o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f21001p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ b2<c3> f21002q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ n1 f21003r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b2<c3> b2Var, n1 n1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21002q = b2Var;
            this.f21003r = n1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f21002q, this.f21003r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            b2 b2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f21001p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                b2<c3> b2Var2 = this.f21002q;
                n1 n1Var = this.f21003r;
                this.f21000o = b2Var2;
                this.f21001p = 1;
                Object objH = x0.h(n1Var, this);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objH;
                b2Var = b2Var2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b2Var = (b2) this.f21000o;
                ResultKt.throwOnFailure(obj);
            }
            b2Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt", f = "ContextMenu.android.kt", i = {0}, l = {240}, m = "getContextMenuItemsAvailability", n = {"$this$getContextMenuItemsAvailability"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f21004o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f21005p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21006q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21005p = obj;
            this.f21006q |= androidx.customview.widget.a.INVALID_ID;
            return x0.h(null, this);
        }
    }

    public static final void d(@NotNull final n1 n1Var, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        int i7;
        final Function2<? super m, ? super Integer, Unit> function3;
        m mVarA = mVar.A(2080741862);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(n1Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (w.P()) {
                w.Y(2080741862, i7, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:52)");
            }
            if (j0.isNewContextMenuEnabled) {
                mVarA.s(-1881943916);
                u0.j0.i(n1Var.N(), function2, mVarA, i7 & 112, 0);
                mVarA.q();
                function3 = function2;
            } else {
                mVarA.s(-1881814801);
                Object objN = mVarA.N();
                m.Companion companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new ContextMenuState(null, 1, null);
                    mVarA.G(objN);
                }
                final ContextMenuState contextMenuState = (ContextMenuState) objN;
                Object objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN2);
                }
                final p0 p0Var = (p0) objN2;
                Object objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = q4.d(c3.b(c3.INSTANCE.a()), null, 2, null);
                    mVarA.G(objN3);
                }
                final b2 b2Var = (b2) objN3;
                Object objN4 = mVarA.N();
                if (objN4 == companion.a()) {
                    objN4 = new kotlin.jvm.functions.Function0() { // from class: p0.u0
                        public final Object invoke() {
                            return x0.e(contextMenuState);
                        }
                    };
                    mVarA.G(objN4);
                }
                kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) objN4;
                Function1<o, Unit> function1Y = i2.y(n1Var, contextMenuState, b2Var);
                boolean zT = n1Var.T();
                boolean zP = mVarA.P(p0Var) | mVarA.P(n1Var);
                Object objN5 = mVarA.N();
                if (zP || objN5 == companion.a()) {
                    objN5 = new kotlin.jvm.functions.Function0() { // from class: p0.v0
                        public final Object invoke() {
                            return x0.f(p0Var, b2Var, n1Var);
                        }
                    };
                    mVarA.G(objN5);
                }
                function3 = function2;
                g.i(contextMenuState, function0, function1Y, null, zT, (kotlin.jvm.functions.Function0) objN5, function3, mVarA, ((i7 << 15) & 3670016) | 54, 8);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            function3 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: p0.w0
                public final Object invoke(Object obj, Object obj2) {
                    return x0.g(n1Var, function3, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(ContextMenuState contextMenuState) {
        r.a(contextMenuState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(p0 p0Var, b2 b2Var, n1 n1Var) {
        i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new a(b2Var, n1Var, null), 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(n1 n1Var, Function2 function2, int i6, m mVar, int i7) {
        d(n1Var, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object h(@NotNull n1 n1Var, @NotNull Continuation<? super c3> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f21006q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f21006q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f21005p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f21006q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            bVar.f21004o = n1Var;
            bVar.f21006q = 1;
            if (n1Var.S0(bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n1Var = (n1) bVar.f21004o;
            ResultKt.throwOnFailure(obj);
        }
        return c3.b(c3.d(n1Var.v(), n1Var.x(), n1Var.w(), n1Var.y(), n1Var.u()));
    }

    public static final void i(@NotNull r0.a aVar, @NotNull Resources resources, @NotNull j3 j3Var, boolean z5, @NotNull Function1<? super s0.g, Unit> function1) {
        if (z5) {
            c.a(aVar, j3Var.getKey(), j3Var.resolveString(resources), j3Var.getDrawableId(), function1);
        }
    }
}
