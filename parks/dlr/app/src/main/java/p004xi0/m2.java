package p004xi0;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.c4;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.g1;
import d0.e2;
import e3.h;
import g2.i;
import g3.d0;
import g3.g;
import g3.g0;
import g3.u;
import h2.e;
import i1.a0;
import i1.cj;
import i1.h7;
import i1.jb;
import i1.jg;
import i1.ke;
import i1.l7;
import i1.p7;
import i1.se;
import i1.te;
import i1.yi;
import i1.z7;
import i1.zi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import l2.C0120v;
import l2.d;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.e0;
import n3.z;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import t2.j0;
import t2.t0;
import u3.j;
import ui0.l;
import v1.v;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a¦\u0001\u0010\u0013\u001a\u00020\u00032\b\b\u0001\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052:\b\u0002\u0010\u000f\u001a4\u0012\u0004\u0012\u00020\b\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102-\u0010\u0012\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\tH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a¦\u0001\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052:\b\u0002\u0010\u000f\u001a4\u0012\u0004\u0012\u00020\b\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102-\u0010\u0012\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\tH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a¸\u0001\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u000528\u0010\u000f\u001a4\u0012\u0004\u0012\u00020\b\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2-\u0010\u0012\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001au\u0010 \u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00172:\b\u0002\u0010\u000f\u001a4\u0012\u0004\u0012\u00020\b\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"", MessageBundle.TITLE_ENTRY, "Lkotlin/Function0;", "", "onBack", "Ll2/d;", "backIcon", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "showSnackBar", "Lkotlin/ExtensionFunctionType;", "topAppBarActions", "Landroidx/compose/ui/graphics/i0;", "containerColor", "content", "w", "(ILkotlin/jvm/functions/Function0;Ll2/d;Lkotlin/jvm/functions/Function4;JLkotlin/jvm/functions/Function3;Ln1/m;II)V", "x", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ll2/d;Lkotlin/jvm/functions/Function4;JLkotlin/jvm/functions/Function3;Ln1/m;II)V", "Li1/te;", "snackBarHostState", "Lg2/i;", "localFocusManager", "Lui0/l;", "viewComponents", "p", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ll2/d;Lkotlin/jvm/functions/Function4;JLi1/te;Lg2/i;Lui0/l;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "navigationIcon", "A", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ll2/d;Li1/te;Lkotlin/jvm/functions/Function4;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenScaffold.kt\ncom/salesforce/android/smi/ui/internal/common/component/ScreenScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,192:1\n1282#2,6:193\n1282#2,3:208\n1285#2,3:212\n1282#2,6:215\n1282#2,3:228\n1285#2,3:232\n1282#2,6:272\n1282#2,6:282\n1282#2,6:288\n75#3:199\n75#3:200\n607#4:201\n604#4,6:202\n607#4:221\n604#4,6:222\n605#5:211\n605#5:231\n70#6:235\n67#6,9:236\n77#6:281\n80#7,6:245\n87#7,3:260\n90#7,2:269\n94#7:280\n391#8,9:251\n400#8:271\n401#8,2:278\n4360#9,6:263\n*S KotlinDebug\n*F\n+ 1 ScreenScaffold.kt\ncom/salesforce/android/smi/ui/internal/common/component/ScreenScaffoldKt\n*L\n70#1:193,6\n99#1:208,3\n99#1:212,3\n105#1:215,6\n143#1:228,3\n143#1:232,3\n125#1:272,6\n150#1:282,6\n173#1:288,6\n71#1:199\n72#1:200\n99#1:201\n99#1:202,6\n143#1:221\n143#1:222,6\n99#1:211\n143#1:231\n117#1:235\n117#1:236,9\n117#1:281\n117#1:245,6\n117#1:260,3\n117#1:269,2\n117#1:280\n117#1:251,9\n117#1:271\n117#1:278,2\n117#1:263,6\n*E\n"})
public final class m2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {
        final /* synthetic */ i a;

        a(i iVar) {
            this.a = iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(i iVar, e eVar) {
            i.k(iVar, false, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final i iVar = this.a;
            Object objK = e2.k(j0Var, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: xi0.l2
                public final Object invoke(Object obj) {
                    return m2.a.b(iVar, (e) obj);
                }
            }, continuation, 7, (Object) null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.component.ScreenScaffoldKt$RegularScaffold$4$1$1$1$1", f = "ScreenScaffold.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ te p;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(te teVar, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = teVar;
            this.q = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                te teVar = this.p;
                String str = this.q;
                this.o = 1;
                if (te.f(teVar, str, (String) null, false, (ke) null, this, 14, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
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
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.component.ScreenScaffoldKt$ScreenTopAppBar$3$1$1$1", f = "ScreenScaffold.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ te p;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(te teVar, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = teVar;
            this.q = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                te teVar = this.p;
                String str = this.q;
                this.o = 1;
                if (te.f(teVar, str, (String) null, false, (ke) null, this, 14, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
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

    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1 A[PHI: r3 r5
  0x00a1: PHI (r3v16 int) = (r3v11 int), (r3v8 int), (r3v18 int) binds: [B:64:0x00b6, B:58:0x009d, B:59:0x009f] A[DONT_GENERATE, DONT_INLINE]
  0x00a1: PHI (r5v12 l2.d) = (r5v6 l2.d), (r5v3 l2.d), (r5v3 l2.d) binds: [B:64:0x00b6, B:58:0x009d, B:59:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    private static final void A(final String str, final Function0<Unit> function0, d dVar, final te teVar, Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4, m mVar, final int i, final int i2) {
        int i3;
        final d dVarC;
        Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function5;
        boolean z;
        final d dVar2;
        final Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function6;
        w3 w3VarC;
        int i4;
        final Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4H;
        Object objN;
        m mVarA = mVar.A(-1831906987);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                dVarC = dVar;
                int i5 = mVarA.P(dVarC) ? 256 : 128;
                i3 |= i5;
            } else {
                dVarC = dVar;
            }
            i3 |= i5;
        } else {
            dVarC = dVar;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(teVar) ? NewHope.SENDB_BYTES : 1024;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                function5 = function4;
                i3 |= mVarA.P(function5) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if ((i2 & 4) != 0) {
                        dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                        i3 &= -897;
                    }
                    if (i6 != 0) {
                        i4 = i3;
                        function4H = a0.a.h();
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1831906987, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar (ScreenScaffold.kt:141)");
                    }
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    final p0 p0Var = (p0) objN;
                    yi yiVarE = zi.a.e(k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground(), 0L, 0L, 0L, 0L, 0L, mVarA, zi.k << 18, 62);
                    mVarA = mVarA;
                    a0.r(v.e(-289997799, true, new Function2() { // from class: xi0.j2
                        public final Object invoke(Object obj, Object obj2) {
                            return m2.B(str, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), (androidx.compose.ui.e) null, v.e(612922779, true, new Function2() { // from class: xi0.k2
                        public final Object invoke(Object obj, Object obj2) {
                            return m2.D(dVarC, function0, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), v.e(801999876, true, new Function3() { // from class: xi0.x1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return m2.F(function4H, p0Var, teVar, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), 0.0f, (u3) null, yiVarE, (cj) null, mVarA, 3462, 178);
                    if (w.P()) {
                        w.X();
                    }
                    d dVar3 = dVarC;
                    function6 = function4H;
                    dVar2 = dVar3;
                } else {
                    mVarA.n();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                }
                i4 = i3;
                function4H = function5;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1831906987, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar (ScreenScaffold.kt:141)");
                }
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                final p0 p0Var2 = (p0) objN;
                yi yiVarE2 = zi.a.e(k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground(), 0L, 0L, 0L, 0L, 0L, mVarA, zi.k << 18, 62);
                mVarA = mVarA;
                a0.r(v.e(-289997799, true, new Function2() { // from class: xi0.j2
                    public final Object invoke(Object obj, Object obj2) {
                        return m2.B(str, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), (androidx.compose.ui.e) null, v.e(612922779, true, new Function2() { // from class: xi0.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return m2.D(dVarC, function0, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), v.e(801999876, true, new Function3() { // from class: xi0.x1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m2.F(function4H, p0Var2, teVar, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), 0.0f, (u3) null, yiVarE2, (cj) null, mVarA, 3462, 178);
                if (w.P()) {
                    w.X();
                }
                d dVar4 = dVarC;
                function6 = function4H;
                dVar2 = dVar4;
            } else {
                mVarA.n();
                dVar2 = dVarC;
                function6 = function5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return m2.H(str, function0, dVar2, teVar, function6, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function5 = function4;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if ((i2 & 4) != 0) {
                    dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                    i3 &= -897;
                }
                if (i6 != 0) {
                    i4 = i3;
                    function4H = a0.a.h();
                } else {
                    i4 = i3;
                    function4H = function5;
                }
            } else {
                if ((i2 & 4) != 0) {
                    dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                    i3 &= -897;
                }
                if (i6 != 0) {
                    i4 = i3;
                    function4H = a0.a.h();
                } else {
                    i4 = i3;
                    function4H = function5;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1831906987, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar (ScreenScaffold.kt:141)");
            }
            objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final p0 p0Var3 = (p0) objN;
            yi yiVarE3 = zi.a.e(k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground(), 0L, 0L, 0L, 0L, 0L, mVarA, zi.k << 18, 62);
            mVarA = mVarA;
            a0.r(v.e(-289997799, true, new Function2() { // from class: xi0.j2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.B(str, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (androidx.compose.ui.e) null, v.e(612922779, true, new Function2() { // from class: xi0.k2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.D(dVarC, function0, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v.e(801999876, true, new Function3() { // from class: xi0.x1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m2.F(function4H, p0Var3, teVar, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), 0.0f, (u3) null, yiVarE3, (cj) null, mVarA, 3462, 178);
            if (w.P()) {
                w.X();
            }
            d dVar5 = dVarC;
            function6 = function4H;
            dVar2 = dVar5;
        } else {
            mVarA.n();
            dVar2 = dVarC;
            function6 = function5;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.y1
                public final Object invoke(Object obj, Object obj2) {
                    return m2.H(str, function0, dVar2, teVar, function6, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(String str, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-289997799, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar.<anonymous> (ScreenScaffold.kt:146)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: xi0.b2
                    public final Object invoke(Object obj) {
                        return m2.C((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(aVar, false, (Function1) objN, 1, (Object) null);
            int iB = u3.v.a.b();
            z7 z7Var = z7.a;
            int i2 = z7.b;
            jg.j(str, eVarF, k.j(z7Var, mVar, i2).getCommon().getNavigationText(), (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (j) null, 0L, iB, false, 1, 0, (Function1) null, z7Var.e(mVar, i2).A(), mVar, 0, 24960, 110584);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.u(g0Var);
        d0.l0(g0Var, g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(final d dVar, Function0 function0, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(612922779, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar.<anonymous> (ScreenScaffold.kt:161)");
            }
            if (dVar == null) {
                mVar.s(1676574969);
            } else {
                mVar.s(1676574970);
                l7.c(function0, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, v.e(-673635297, true, new Function2() { // from class: xi0.z1
                    public final Object invoke(Object obj, Object obj2) {
                        return m2.E(dVar, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar, 54), mVar, 1572864, 62);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(d dVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-673635297, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar.<anonymous>.<anonymous>.<anonymous> (ScreenScaffold.kt:163)");
            }
            p7.d(dVar, h.a(ui0.h.g, mVar, 0), (androidx.compose.ui.e) null, C0120v.b(k.j(z7.a, mVar, z7.b).getCommon().getNavigationIcon(), dVar), mVar, 0, 4);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Function4 function4, final p0 p0Var, final te teVar, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TopAppBar");
        if ((i & 6) == 0) {
            i |= mVar.changed(f3Var) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(801999876, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenTopAppBar.<anonymous> (ScreenScaffold.kt:172)");
            }
            boolean zP = mVar.P(p0Var) | mVar.changed(teVar);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: xi0.a2
                    public final Object invoke(Object obj) {
                        return m2.G(p0Var, teVar, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            function4.invoke(f3Var, (Function1) objN, mVar, Integer.valueOf(i & 14));
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(p0 p0Var, te teVar, String str) {
        Intrinsics.checkNotNullParameter(str, "snackBarText");
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(teVar, str, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(String str, Function0 function0, d dVar, te teVar, Function4 function4, int i, int i2, m mVar, int i3) {
        A(str, function0, dVar, teVar, function4, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void p(final String str, final Function0<Unit> function0, final d dVar, final Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4, final long j, final te teVar, final i iVar, final l lVar, final Function3<? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function3, m mVar, final int i) {
        int i2;
        final d dVar2;
        final Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function5;
        m mVar2;
        m mVarA = mVar.A(-1853390277);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            dVar2 = dVar;
            i2 |= mVarA.P(dVar2) ? 256 : 128;
        } else {
            dVar2 = dVar;
        }
        if ((i & 3072) == 0) {
            function5 = function4;
            i2 |= mVarA.P(function5) ? NewHope.SENDB_BYTES : 1024;
        } else {
            function5 = function4;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.x(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.changed(teVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(iVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= (16777216 & i) == 0 ? mVarA.changed(lVar) : mVarA.P(lVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= mVarA.P(function3) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (mVarA.e((38347923 & i3) != 38347922, i3 & 1)) {
            if (w.P()) {
                w.Y(-1853390277, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.RegularScaffold (ScreenScaffold.kt:97)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final p0 p0Var = (p0) objN;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            Unit unit = Unit.INSTANCE;
            boolean zP = mVarA.P(iVar);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new a(iVar);
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            jb.f(t0.c(aVar2, unit, (PointerInputEventHandler) objN2), v.e(-166742793, true, new Function2() { // from class: xi0.d2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.q(lVar, str, function0, dVar2, teVar, function5, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, v.e(-2119292747, true, new Function2() { // from class: xi0.e2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.s(teVar, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, 0, j, 0L, (u3) null, v.e(-1031629620, true, new Function3() { // from class: xi0.f2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m2.t(function3, p0Var, teVar, (s2) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, (3670016 & (i3 << 6)) | 805309488, 436);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.g2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.v(str, function0, dVar, function4, j, teVar, iVar, lVar, function3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(l lVar, final String str, final Function0 function0, final d dVar, final te teVar, final Function4 function4, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-166742793, i, -1, "com.salesforce.android.smi.ui.internal.common.component.RegularScaffold.<anonymous> (ScreenScaffold.kt:111)");
            }
            lVar.a(v.e(1856613683, true, new Function2() { // from class: xi0.h2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.r(str, function0, dVar, teVar, function4, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, Function0 function0, d dVar, te teVar, Function4 function4, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1856613683, i, -1, "com.salesforce.android.smi.ui.internal.common.component.RegularScaffold.<anonymous>.<anonymous> (ScreenScaffold.kt:112)");
            }
            A(str, function0, dVar, teVar, function4, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(te teVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-2119292747, i, -1, "com.salesforce.android.smi.ui.internal.common.component.RegularScaffold.<anonymous> (ScreenScaffold.kt:109)");
            }
            se.f(teVar, (androidx.compose.ui.e) null, (Function3) null, mVar, 0, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function3 function3, final p0 p0Var, final te teVar, s2 s2Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(s2Var, "it");
        if ((i & 6) == 0) {
            i |= mVar.changed(s2Var) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(-1031629620, i, -1, "com.salesforce.android.smi.ui.internal.common.component.RegularScaffold.<anonymous> (ScreenScaffold.kt:116)");
            }
            androidx.compose.ui.e eVarD = z3.d(a4.a(p2.l(z3.c(androidx.compose.ui.e.a, s2Var), s2Var)), c4.e(u3.a, mVar, 6));
            x2.d0 d0VarI = q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            boolean zP = mVar.P(p0Var) | mVar.changed(teVar);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: xi0.i2
                    public final Object invoke(Object obj) {
                        return m2.u(p0Var, teVar, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            function3.invoke((Function1) objN, mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(p0 p0Var, te teVar, String str) {
        Intrinsics.checkNotNullParameter(str, "snackBarText");
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(teVar, str, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(String str, Function0 function0, d dVar, Function4 function4, long j, te teVar, i iVar, l lVar, Function3 function3, int i, m mVar, int i2) {
        p(str, function0, dVar, function4, j, teVar, iVar, lVar, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:90:0x012f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void w(final int i, @NotNull final Function0<Unit> function0, @Nullable d dVar, @Nullable Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4, long j, @NotNull final Function3<? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i2, final int i3) {
        int i4;
        d dVarC;
        Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function5;
        long navigationBackground;
        boolean z;
        final d dVar2;
        final Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function6;
        final long j2;
        w3 w3VarC;
        Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4J;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function3, "content");
        m mVarA = mVar.A(740146623);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.w(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            if ((i3 & 4) == 0) {
                dVarC = dVar;
                int i7 = mVarA.P(dVarC) ? 256 : 128;
                i4 |= i7;
            } else {
                dVarC = dVar;
            }
            i4 |= i7;
        } else {
            dVarC = dVar;
        }
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                function5 = function4;
                i4 |= mVarA.P(function5) ? NewHope.SENDB_BYTES : 1024;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    navigationBackground = j;
                    int i9 = mVarA.x(navigationBackground) ? 16384 : 8192;
                    i4 |= i9;
                } else {
                    navigationBackground = j;
                }
                i4 |= i9;
            } else {
                navigationBackground = j;
            }
            if ((196608 & i2) == 0) {
                if (mVarA.P(function3)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0 || mVarA.p()) {
                    if ((i3 & 4) != 0) {
                        dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                        i4 &= -897;
                    }
                    if (i8 != 0) {
                        function4J = a0.a.j();
                    } else {
                        function4J = function5;
                    }
                    if ((i3 & 16) != 0) {
                        navigationBackground = k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground();
                        i4 &= -57345;
                    }
                } else {
                    mVarA.n();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                    }
                    function4J = function5;
                }
                i5 = i4;
                d dVar3 = dVarC;
                Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function7 = function4J;
                long j3 = navigationBackground;
                mVarA.H();
                if (w.P()) {
                    w.Y(740146623, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenScaffold (ScreenScaffold.kt:55)");
                }
                x(h.a(i, mVarA, i5 & 14), function0, dVar3, function7, j3, function3, mVarA, 524272 & i5, 0);
                if (w.P()) {
                    w.X();
                }
                dVar2 = dVar3;
                function6 = function7;
                j2 = j3;
            } else {
                mVarA.n();
                dVar2 = dVarC;
                function6 = function5;
                j2 = navigationBackground;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.c2
                    public final Object invoke(Object obj, Object obj2) {
                        return m2.y(i, function0, dVar2, function6, j2, function3, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        function5 = function4;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                navigationBackground = j;
                if (mVarA.x(navigationBackground)) {
                }
                i4 |= i9;
            } else {
                navigationBackground = j;
            }
            i4 |= i9;
        } else {
            navigationBackground = j;
        }
        if ((196608 & i2) == 0) {
            if (mVarA.P(function3)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i4 |= i6;
        }
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                    i4 &= -897;
                }
                if (i8 != 0) {
                    function4J = a0.a.j();
                } else {
                    function4J = function5;
                }
                if ((i3 & 16) != 0) {
                    navigationBackground = k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground();
                    i4 &= -57345;
                }
            } else {
                if ((i3 & 4) != 0) {
                    dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                    i4 &= -897;
                }
                if (i8 != 0) {
                    function4J = a0.a.j();
                } else {
                    function4J = function5;
                }
                if ((i3 & 16) != 0) {
                    navigationBackground = k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground();
                    i4 &= -57345;
                }
            }
            i5 = i4;
            d dVar4 = dVarC;
            Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function8 = function4J;
            long j4 = navigationBackground;
            mVarA.H();
            if (w.P()) {
                w.Y(740146623, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenScaffold (ScreenScaffold.kt:55)");
            }
            x(h.a(i, mVarA, i5 & 14), function0, dVar4, function8, j4, function3, mVarA, 524272 & i5, 0);
            if (w.P()) {
                w.X();
            }
            dVar2 = dVar4;
            function6 = function8;
            j2 = j4;
        } else {
            mVarA.n();
            dVar2 = dVarC;
            function6 = function5;
            j2 = navigationBackground;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.c2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.y(i, function0, dVar2, function6, j2, function3, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x0125  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0173  */
    /* JADX WARN: Code duplicated, block: B:96:0x017f  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"UnusedMaterial3ScaffoldPaddingParameter"})
    public static final void x(@NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable d dVar, @Nullable Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4, long j, @NotNull final Function3<? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i, final int i2) {
        int i3;
        d dVarC;
        Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function4I;
        long navigationBackground;
        boolean z;
        final d dVar2;
        final Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function5;
        final long j2;
        w3 w3VarC;
        int i4;
        Object objN;
        int i5;
        Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function3, "content");
        m mVarA = mVar.A(1875946513);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                dVarC = dVar;
                int i6 = mVarA.P(dVarC) ? 256 : 128;
                i3 |= i6;
            } else {
                dVarC = dVar;
            }
            i3 |= i6;
        } else {
            dVarC = dVar;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                function4I = function4;
                i3 |= mVarA.P(function4I) ? NewHope.SENDB_BYTES : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    navigationBackground = j;
                    int i8 = mVarA.x(navigationBackground) ? 16384 : 8192;
                    i3 |= i8;
                } else {
                    navigationBackground = j;
                }
                i3 |= i8;
            } else {
                navigationBackground = j;
            }
            if ((i & 196608) == 0) {
                if (mVarA.P(function3)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if ((i2 & 4) != 0) {
                        dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                        i3 &= -897;
                    }
                    if (i7 != 0) {
                        function4I = a0.a.i();
                    }
                    if ((i2 & 16) != 0) {
                        navigationBackground = k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground();
                        i3 &= -57345;
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                }
                i4 = i3;
                Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function6 = function4I;
                mVarA.H();
                if (w.P()) {
                    w.Y(1875946513, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenScaffold (ScreenScaffold.kt:68)");
                }
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = new te();
                    mVarA.G(objN);
                }
                d dVar3 = dVarC;
                long j3 = navigationBackground;
                p(str, function0, dVar3, function6, j3, (te) objN, (i) mVarA.l(g1.g()), (l) mVarA.l(w2.c()), function3, mVarA, 196608 | (i4 & 14) | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | ((i4 << 9) & 234881024));
                if (w.P()) {
                    w.X();
                }
                j2 = j3;
                function5 = function6;
                dVar2 = dVar3;
            } else {
                mVarA.n();
                dVar2 = dVarC;
                function5 = function4I;
                j2 = navigationBackground;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.w1
                    public final Object invoke(Object obj, Object obj2) {
                        return m2.z(str, function0, dVar2, function5, j2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4I = function4;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                navigationBackground = j;
                if (mVarA.x(navigationBackground)) {
                }
                i3 |= i8;
            } else {
                navigationBackground = j;
            }
            i3 |= i8;
        } else {
            navigationBackground = j;
        }
        if ((i & 196608) == 0) {
            if (mVarA.P(function3)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i3 |= i5;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if ((i2 & 4) != 0) {
                    dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                    i3 &= -897;
                }
                if (i7 != 0) {
                    function4I = a0.a.i();
                }
                if ((i2 & 16) != 0) {
                    navigationBackground = k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground();
                    i3 &= -57345;
                }
            } else {
                if ((i2 & 4) != 0) {
                    dVarC = k.k(z7.a, mVarA, z7.b).c(mVarA, 0);
                    i3 &= -897;
                }
                if (i7 != 0) {
                    function4I = a0.a.i();
                }
                if ((i2 & 16) != 0) {
                    navigationBackground = k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground();
                    i3 &= -57345;
                }
            }
            i4 = i3;
            Function4<? super f3, ? super Function1<? super String, Unit>, ? super m, ? super Integer, Unit> function7 = function4I;
            mVarA.H();
            if (w.P()) {
                w.Y(1875946513, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ScreenScaffold (ScreenScaffold.kt:68)");
            }
            objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new te();
                mVarA.G(objN);
            }
            d dVar4 = dVarC;
            long j4 = navigationBackground;
            p(str, function0, dVar4, function7, j4, (te) objN, (i) mVarA.l(g1.g()), (l) mVarA.l(w2.c()), function3, mVarA, 196608 | (i4 & 14) | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | ((i4 << 9) & 234881024));
            if (w.P()) {
                w.X();
            }
            j2 = j4;
            function5 = function7;
            dVar2 = dVar4;
        } else {
            mVarA.n();
            dVar2 = dVarC;
            function5 = function4I;
            j2 = navigationBackground;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.w1
                public final Object invoke(Object obj, Object obj2) {
                    return m2.z(str, function0, dVar2, function5, j2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(int i, Function0 function0, d dVar, Function4 function4, long j, Function3 function3, int i2, int i3, m mVar, int i4) {
        w(i, function0, dVar, function4, j, function3, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(String str, Function0 function0, d dVar, Function4 function4, long j, Function3 function3, int i, int i2, m mVar, int i3) {
        x(str, function0, dVar, function4, j, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
