package p009o0;

import a1.i2;
import a1.n1;
import android.content.res.Resources;
import androidx.compose.foundation.j0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.k0;
import b0.ContextMenuState;
import b0.g;
import b0.o;
import b0.r;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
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
import p008k1.Function0;
import p008k1.d3;
import p008k1.k2;
import p008k1.o1;
import q0.c;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aD\u0010\u0012\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0002\b\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0014\u0010\u0015\u001a\u00020\u0014*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"La1/n1;", "manager", "Lkotlin/Function0;", "", "content", "d", "(La1/n1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lq0/a;", "Landroid/content/res/Resources;", "resources", "Lo0/j3;", "item", "", "enabled", "Lkotlin/Function1;", "Lr0/g;", "Lkotlin/ExtensionFunctionType;", "onClick", "i", "(Lq0/a;Landroid/content/res/Resources;Lo0/j3;ZLkotlin/jvm/functions/Function1;)V", "Lo0/c3;", "h", "(La1/n1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,292:1\n1282#2,6:293\n1282#2,3:306\n1285#2,3:310\n1282#2,6:313\n1282#2,6:319\n1282#2,6:325\n1282#2,6:331\n1282#2,6:337\n1282#2,3:350\n1285#2,3:354\n1282#2,6:357\n1282#2,6:363\n1282#2,6:369\n1282#2,6:375\n1282#2,6:381\n1282#2,6:387\n607#3:299\n604#3,6:300\n607#3:343\n604#3,6:344\n605#4:309\n605#4:353\n*S KotlinDebug\n*F\n+ 1 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n*L\n57#1:293,6\n58#1:306,3\n58#1:310,3\n59#1:313,6\n63#1:319,6\n66#1:325,6\n87#1:331,6\n100#1:337,6\n101#1:350,3\n101#1:354,3\n102#1:357,6\n107#1:363,6\n122#1:369,6\n125#1:375,6\n141#1:381,6\n144#1:387,6\n58#1:299\n58#1:300,6\n101#1:343\n101#1:344,6\n58#1:309\n101#1:353\n*E\n"})
public final class x0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$2$1$1", f = "ContextMenu.android.kt", i = {}, l = {BDLocation.TypeOffLineLocationNetworkFail}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20504j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f20505k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o1<c3> f20506l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ n1 f20507m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o1<c3> o1Var, n1 n1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20506l = o1Var;
            this.f20507m = n1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20506l, this.f20507m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            o1 o1Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f20505k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                o1<c3> o1Var2 = this.f20506l;
                n1 n1Var = this.f20507m;
                this.f20504j = o1Var2;
                this.f20505k = 1;
                Object objH = x0.h(n1Var, this);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objH;
                o1Var = o1Var2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o1Var = (o1) this.f20504j;
                ResultKt.throwOnFailure(obj);
            }
            o1Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt", f = "ContextMenu.android.kt", i = {0}, l = {240}, m = "getContextMenuItemsAvailability", n = {"$this$getContextMenuItemsAvailability"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20508j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f20509k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f20510l;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f20509k = obj;
            this.f20510l |= Integer.MIN_VALUE;
            return x0.h(null, this);
        }
    }

    public static final void d(final n1 n1Var, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        Composer composerD = composer.D(2080741862);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(n1Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (d.P()) {
                d.Y(2080741862, i7, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:52)");
            }
            if (j0.isNewContextMenuEnabled) {
                composerD.v(-1881943916);
                t0.j0.i(n1Var.N(), function2, composerD, i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, 0);
                composerD.t();
                function3 = function2;
            } else {
                composerD.v(-1881814801);
                Object objO = composerD.O();
                Composer.Companion companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new ContextMenuState(null, 1, null);
                    composerD.I(objO);
                }
                final ContextMenuState contextMenuState = (ContextMenuState) objO;
                Object objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                final p0 p0Var = (p0) objO2;
                Object objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = k0.d(c3.b(c3.INSTANCE.a()), null, 2, null);
                    composerD.I(objO3);
                }
                final o1 o1Var = (o1) objO3;
                Object objO4 = composerD.O();
                if (objO4 == companion.a()) {
                    objO4 = new kotlin.jvm.functions.Function0() { // from class: o0.u0
                        public final Object invoke() {
                            return x0.e(contextMenuState);
                        }
                    };
                    composerD.I(objO4);
                }
                kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) objO4;
                Function1<o, Unit> function1Y = i2.y(n1Var, contextMenuState, o1Var);
                boolean zT = n1Var.T();
                boolean zR = composerD.R(p0Var) | composerD.R(n1Var);
                Object objO5 = composerD.O();
                if (zR || objO5 == companion.a()) {
                    objO5 = new kotlin.jvm.functions.Function0() { // from class: o0.v0
                        public final Object invoke() {
                            return x0.f(p0Var, o1Var, n1Var);
                        }
                    };
                    composerD.I(objO5);
                }
                function3 = function2;
                g.i(contextMenuState, function0, function1Y, null, zT, (kotlin.jvm.functions.Function0) objO5, function3, composerD, ((i7 << 15) & 3670016) | 54, 8);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            function3 = function2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.w0
                public final Object invoke(Object obj, Object obj2) {
                    return x0.g(n1Var, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit f(p0 p0Var, o1 o1Var, n1 n1Var) {
        i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new a(o1Var, n1Var, null), 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(n1 n1Var, Function2 function2, int i6, Composer composer, int i7) {
        d(n1Var, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(n1 n1Var, Continuation<? super c3> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f20510l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f20510l = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f20509k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f20510l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            bVar.f20508j = n1Var;
            bVar.f20510l = 1;
            if (n1Var.S0(bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n1Var = (n1) bVar.f20508j;
            ResultKt.throwOnFailure(obj);
        }
        return c3.b(c3.d(n1Var.v(), n1Var.x(), n1Var.w(), n1Var.y(), n1Var.u()));
    }

    public static final void i(q0.a aVar, Resources resources, j3 j3Var, boolean z6, Function1<? super r0.g, Unit> function1) {
        if (z6) {
            c.a(aVar, j3Var.getKey(), j3Var.resolveString(resources), j3Var.getDrawableId(), function1);
        }
    }
}
