package p004xi0;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import com.salesforce.android.smi.common.api.Result;
import g3.u;
import i1.jg;
import i1.z7;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.e0;
import n3.z;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001ai\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00070\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lxi0/z0;", TextBundle.TEXT_ENTRY, "Lxi0/r0;", "colors", "Lkotlin/Function0;", "", "onConfirm", "onClose", "g", "(Landroidx/compose/ui/e;Lxi0/z0;Lxi0/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/salesforce/android/smi/common/api/Result;", "", "onConfirmResult", "h", "(Landroidx/compose/ui/e;Lxi0/z0;Lxi0/r0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "confirmResult", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLeaveScreenDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeaveScreenDialog.kt\ncom/salesforce/android/smi/ui/internal/common/component/LeaveScreenDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,197:1\n1282#2,6:198\n1282#2,6:204\n1282#2,3:217\n1285#2,3:221\n1282#2,6:224\n1282#2,6:330\n1282#2,6:382\n1282#2,6:430\n607#3:210\n604#3,6:211\n605#4:220\n87#5,6:230\n87#5,6:296\n94#5:339\n94#5:443\n80#6,6:236\n87#6,3:251\n90#6,2:260\n80#6,6:269\n87#6,3:284\n90#6,2:293\n80#6,6:302\n87#6,3:317\n90#6,2:326\n94#6:338\n94#6:342\n80#6,6:355\n87#6,3:370\n90#6,2:379\n94#6:390\n80#6,6:403\n87#6,3:418\n90#6,2:427\n94#6:438\n94#6:442\n391#7,9:242\n400#7:262\n391#7,9:275\n400#7:295\n391#7,9:308\n400#7:328\n401#7,2:336\n401#7,2:340\n391#7,9:361\n400#7:381\n401#7,2:388\n391#7,9:409\n400#7:429\n401#7,2:436\n401#7,2:440\n4360#8,6:254\n4360#8,6:287\n4360#8,6:320\n4360#8,6:373\n4360#8,6:421\n99#9,6:263\n106#9:343\n99#9:344\n95#9,10:345\n106#9:391\n99#9:392\n95#9,10:393\n106#9:439\n1#10:329\n85#11:444\n117#11,2:445\n*S KotlinDebug\n*F\n+ 1 LeaveScreenDialog.kt\ncom/salesforce/android/smi/ui/internal/common/component/LeaveScreenDialogKt\n*L\n44#1:198,6\n48#1:204,6\n59#1:217,3\n59#1:221,3\n60#1:224,6\n86#1:330,6\n129#1:382,6\n146#1:430,6\n59#1:210\n59#1:211,6\n59#1:220\n62#1:230,6\n81#1:296,6\n81#1:339\n62#1:443\n62#1:236,6\n62#1:251,3\n62#1:260,2\n72#1:269,6\n72#1:284,3\n72#1:293,2\n81#1:302,6\n81#1:317,3\n81#1:326,2\n81#1:338\n72#1:342\n126#1:355,6\n126#1:370,3\n126#1:379,2\n126#1:390\n143#1:403,6\n143#1:418,3\n143#1:427,2\n143#1:438\n62#1:442\n62#1:242,9\n62#1:262\n72#1:275,9\n72#1:295\n81#1:308,9\n81#1:328\n81#1:336,2\n72#1:340,2\n126#1:361,9\n126#1:381\n126#1:388,2\n143#1:409,9\n143#1:429\n143#1:436,2\n62#1:440,2\n62#1:254,6\n72#1:287,6\n81#1:320,6\n126#1:373,6\n143#1:421,6\n72#1:263,6\n72#1:343\n126#1:344\n126#1:345,10\n126#1:391\n143#1:392\n143#1:393,10\n143#1:439\n60#1:444\n60#1:445,2\n*E\n"})
public final class y0 {

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result$Empty;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialogKt$LeaveScreenDialog$1$1", f = "LeaveScreenDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function1<Continuation<? super Result.Empty>, Object> {
        int o;
        final /* synthetic */ Function0<Unit> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(1, continuation);
            this.p = function0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.p.invoke();
            return Result.Empty.INSTANCE;
        }

        public final Object invoke(Continuation<? super Result.Empty> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialogKt$LeaveScreenDialog$4$2$1$1$1", f = "LeaveScreenDialog.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        final /* synthetic */ Function1<Continuation<? super Result<? extends Object>>, Object> q;
        final /* synthetic */ b2<Result<Object>> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1<? super Continuation<? super Result<? extends Object>>, ? extends Object> function1, b2<Result<Object>> b2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = function1;
            this.r = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            b2<Result<Object>> b2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b2<Result<Object>> b2Var2 = this.r;
                Function1<Continuation<? super Result<? extends Object>>, Object> function1 = this.q;
                this.o = b2Var2;
                this.p = 1;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                b2Var = b2Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b2Var = (b2) this.o;
                ResultKt.throwOnFailure(obj);
            }
            y0.l(b2Var, (Result) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void g(@Nullable e eVar, @NotNull final LeaveScreenDialogText leaveScreenDialogText, @Nullable LeaveScreenDialogColors leaveScreenDialogColors, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        LeaveScreenDialogColors leaveScreenDialogColors2;
        final e eVar3;
        final LeaveScreenDialogColors leaveScreenDialogColors3;
        e eVar4;
        Intrinsics.checkNotNullParameter(leaveScreenDialogText, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(function1, "onClose");
        m mVarA = mVar.A(710276167);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(leaveScreenDialogText) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
                int i5 = mVarA.changed(leaveScreenDialogColors2) ? 256 : 128;
                i3 |= i5;
            } else {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
            }
            i3 |= i5;
        } else {
            leaveScreenDialogColors2 = leaveScreenDialogColors;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                eVar4 = i4 != 0 ? e.a : eVar2;
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    leaveScreenDialogColors2 = new LeaveScreenDialogColors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 255, null);
                }
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                eVar4 = eVar2;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(710276167, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialog (LeaveScreenDialog.kt:38)");
            }
            boolean z = (i3 & 7168) == 2048;
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new a(function0, null);
                mVarA.G(objN);
            }
            Function1 function2 = (Function1) objN;
            boolean z2 = (57344 & i3) == 16384;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: xi0.s0
                    public final Object invoke(Object obj) {
                        return y0.i(function1, (Result) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVar5 = eVar4;
            LeaveScreenDialogColors leaveScreenDialogColors4 = leaveScreenDialogColors2;
            h(eVar5, leaveScreenDialogText, leaveScreenDialogColors4, function2, (Function1) objN2, mVarA, i3 & 1022, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            leaveScreenDialogColors3 = leaveScreenDialogColors4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            leaveScreenDialogColors3 = leaveScreenDialogColors2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.j(eVar3, leaveScreenDialogText, leaveScreenDialogColors3, function0, function1, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x028a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0296  */
    /* JADX WARN: Code duplicated, block: B:106:0x029a  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:122:0x031b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0324  */
    /* JADX WARN: Code duplicated, block: B:126:0x0357  */
    /* JADX WARN: Code duplicated, block: B:128:0x0360  */
    /* JADX WARN: Code duplicated, block: B:130:0x036c  */
    /* JADX WARN: Code duplicated, block: B:131:0x037d  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:136:0x040c  */
    /* JADX WARN: Code duplicated, block: B:139:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:142:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:143:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:148:0x0514  */
    /* JADX WARN: Code duplicated, block: B:153:0x0565  */
    /* JADX WARN: Code duplicated, block: B:156:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:159:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:160:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:165:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:168:0x0627  */
    /* JADX WARN: Code duplicated, block: B:169:0x062a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0637  */
    /* JADX WARN: Code duplicated, block: B:177:0x0665  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:81:0x017c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0180  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:90:0x0202  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0212  */
    /* JADX WARN: Code duplicated, block: B:99:0x023f  */
    public static final void h(@Nullable e eVar, @NotNull final LeaveScreenDialogText leaveScreenDialogText, @Nullable LeaveScreenDialogColors leaveScreenDialogColors, @NotNull final Function1<? super Continuation<? super Result<? extends Object>>, ? extends Object> function1, @NotNull final Function1<? super Result<? extends Object>, Unit> function2, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        LeaveScreenDialogColors leaveScreenDialogColors2;
        m mVar2;
        final e eVar3;
        final LeaveScreenDialogColors leaveScreenDialogColors3;
        e eVar4;
        int i4;
        LeaveScreenDialogColors leaveScreenDialogColors4;
        Object objN;
        m.a aVar;
        final p0 p0Var;
        Object objN2;
        b2 b2Var;
        zj0.a.c cVar;
        j jVar;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        e eVar5;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        m mVarA3;
        Function2 function2B3;
        final String loadingText;
        boolean zChanged;
        Object objN3;
        boolean z;
        e eVarF;
        Result<Object> resultK;
        boolean z2;
        int i5;
        final b2 b2Var2;
        e eVar6;
        j jVar2;
        String errorText;
        int iHashCode4;
        Function0 function0A4;
        m mVarA4;
        Function2 function2B4;
        boolean zP;
        Object objN4;
        m mVar3;
        int iHashCode5;
        Function0 function0A5;
        m mVarA5;
        Function2 function2B5;
        boolean z3;
        Object objN5;
        Intrinsics.checkNotNullParameter(leaveScreenDialogText, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(function1, "onConfirmResult");
        Intrinsics.checkNotNullParameter(function2, "onClose");
        m mVarA6 = mVar.A(-769675644);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA6.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA6.changed(leaveScreenDialogText) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
                int i7 = mVarA6.changed(leaveScreenDialogColors2) ? 256 : 128;
                i3 |= i7;
            } else {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
            }
            i3 |= i7;
        } else {
            leaveScreenDialogColors2 = leaveScreenDialogColors;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA6.P(function1) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA6.P(function2) ? 16384 : 8192;
        }
        if (mVarA6.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA6.Q();
            if ((i & 1) == 0 || mVarA6.p()) {
                eVar4 = i6 != 0 ? e.a : eVar2;
                if ((i2 & 4) != 0) {
                    i4 = i3 & (-897);
                    leaveScreenDialogColors4 = new LeaveScreenDialogColors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 255, null);
                }
                mVarA6.H();
                if (w.P()) {
                    w.Y(-769675644, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialog (LeaveScreenDialog.kt:57)");
                }
                objN = mVarA6.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA6);
                    mVarA6.G(objN);
                }
                p0Var = (p0) objN;
                objN2 = mVarA6.N();
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(Result.Empty.INSTANCE, (i4) null, 2, (Object) null);
                    mVarA6.G(objN2);
                }
                b2Var = (b2) objN2;
                e eVarD = i3.d(i3.h(eVar4, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                cVar = zj0.a.c.a;
                e eVarD2 = h.d(p2.n(eVarD, cVar.a()), leaveScreenDialogColors4.getBackground(), (x1) null, 2, (Object) null);
                jVar = j.a;
                j.f fVarR = jVar.r(cVar.a());
                b2.e.a aVar2 = b2.e.a;
                d0 d0VarA = c0.a(fVarR, aVar2.g(), mVarA6, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF = mVarA6.f();
                e eVarE = c.e(mVarA6, eVarD2);
                g.a aVar3 = g.k0;
                function0A = aVar3.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A);
                } else {
                    mVarA6.g();
                }
                mVarA = z4.a(mVarA6);
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                g0 g0Var = g0.a;
                b2.e.c cVarI = aVar2.i();
                j.f fVarE = jVar.e();
                eVar5 = e.a;
                e eVar7 = eVar4;
                e eVarA = g0Var.a(i3.h(i3.d(eVar5, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), 1.0f, true);
                d0 d0VarB = c3.b(fVarE, cVarI, mVarA6, 54);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF2 = mVarA6.f();
                e eVarE2 = c.e(mVarA6, eVarA);
                function0A2 = aVar3.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A2);
                } else {
                    mVarA6.g();
                }
                mVarA2 = z4.a(mVarA6);
                z4.b(mVarA2, d0VarB, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                g3 g3Var = g3.a;
                e eVarH = i3.h(eVar5, 0.0f, 1, (Object) null);
                d0 d0VarA2 = c0.a(jVar.r(cVar.f()), aVar2.g(), mVarA6, 54);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF3 = mVarA6.f();
                e eVarE3 = c.e(mVarA6, eVarH);
                function0A3 = aVar3.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A3);
                } else {
                    mVarA6.g();
                }
                mVarA3 = z4.a(mVarA6);
                z4.b(mVarA3, d0VarA2, aVar3.e());
                z4.b(mVarA3, i0VarF3, aVar3.g());
                function2B3 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE3, aVar3.f());
                loadingText = leaveScreenDialogText.getLoadingText();
                if (loadingText == null) {
                    mVarA6.s(541029783);
                    mVarA6.q();
                    z = true;
                    eVarF = null;
                } else {
                    mVarA6.s(541029784);
                    zChanged = mVarA6.changed(loadingText);
                    objN3 = mVarA6.N();
                    if (zChanged || objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: xi0.u0
                            public final Object invoke(Object obj) {
                                return y0.m(loadingText, (g3.g0) obj);
                            }
                        };
                        mVarA6.G(objN3);
                    }
                    z = true;
                    eVarF = u.f(eVar5, false, (Function1) objN3, 1, (Object) null);
                    mVarA6.q();
                }
                if (eVarF == null) {
                    eVarF = eVar5;
                }
                resultK = k(b2Var);
                if (resultK instanceof Result.Loading) {
                    mVarA6.s(433100241);
                    e eVarThen = p2.n(eVar5, cVar.a()).then(eVarF);
                    z2 = z;
                    int i8 = i4;
                    eVar6 = eVar5;
                    b2Var2 = b2Var;
                    b1.b(eVarThen, 0L, 0L, mVarA6, 0, 6);
                    mVarA6.q();
                    Unit unit = Unit.INSTANCE;
                    i5 = i8;
                    jVar2 = jVar;
                } else {
                    z2 = z;
                    i5 = i4;
                    b2Var2 = b2Var;
                    eVar6 = eVar5;
                    if (resultK instanceof Result.Error) {
                        mVarA6.s(541540013);
                        errorText = leaveScreenDialogText.getErrorText();
                        if (errorText == null) {
                            mVarA6.s(541540012);
                            mVarA6.q();
                            jVar2 = jVar;
                        } else {
                            mVarA6.s(541540013);
                            jVar2 = jVar;
                            jg.j(errorText, p2.p(eVar6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA6, 48, 0, 261112);
                            mVarA6 = mVarA6;
                            Unit unit2 = Unit.INSTANCE;
                            mVarA6.q();
                        }
                        mVarA6.q();
                    } else {
                        i5 = i5;
                        jVar2 = jVar;
                        if (resultK instanceof Result.Success) {
                            mVarA6.s(433123370);
                            mVarA6.q();
                            function2.invoke(k(b2Var2));
                            Unit unit3 = Unit.INSTANCE;
                        } else {
                            mVarA6.s(541995527);
                            String title = leaveScreenDialogText.getTitle();
                            j3.g3 g3VarA = z7.a.e(mVarA6, z7.b).A();
                            e eVarP = p2.p(eVar6, cVar.b(), 0.0f, 2, (Object) null);
                            u3.j.a aVar4 = u3.j.b;
                            jg.j(title, eVarP, leaveScreenDialogColors4.getContent(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarA, mVarA6, 48, 0, 130040);
                            jg.j(leaveScreenDialogText.getSubTitle(), p2.p(eVar6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA6, 48, 0, 261112);
                            mVarA6 = mVarA6;
                            mVarA6.q();
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                }
                mVarA6.i();
                mVarA6.i();
                d0 d0VarB2 = c3.b(jVar2.j(), aVar2.i(), mVarA6, 48);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF4 = mVarA6.f();
                e eVarE4 = c.e(mVarA6, eVar6);
                function0A4 = aVar3.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A4);
                } else {
                    mVarA6.g();
                }
                mVarA4 = z4.a(mVarA6);
                z4.b(mVarA4, d0VarB2, aVar3.e());
                z4.b(mVarA4, i0VarF4, aVar3.g());
                function2B4 = aVar3.b();
                if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA4, eVarE4, aVar3.f());
                String leaveText = leaveScreenDialogText.getLeaveText();
                boolean z4 = !Intrinsics.areEqual(k(b2Var2), Result.Loading.INSTANCE);
                long leaveButton = leaveScreenDialogColors4.getLeaveButton();
                long leaveButtonText = leaveScreenDialogColors4.getLeaveButtonText();
                zj0.a.f fVar = zj0.a.f.a;
                t tVarA = androidx.compose.foundation.u.a(fVar.a(), leaveScreenDialogColors4.getLeaveButtonBorder());
                zP = mVarA6.P(p0Var) | mVarA6.P(function1);
                objN4 = mVarA6.N();
                if (zP || objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: xi0.v0
                        public final Object invoke() {
                            return y0.n(p0Var, b2Var2, function1);
                        }
                    };
                    mVarA6.G(objN4);
                }
                mVar3 = mVarA6;
                d.g(null, leaveText, false, leaveButton, leaveButtonText, null, null, tVarA, z4, null, (Function0) objN4, mVar3, 0, 0, 613);
                mVar3.i();
                d0 d0VarB3 = c3.b(jVar2.j(), aVar2.i(), mVar3, 48);
                iHashCode5 = Long.hashCode(n1.h.b(mVar3, 0));
                i0 i0VarF5 = mVar3.f();
                e eVarE5 = c.e(mVar3, eVar6);
                function0A5 = aVar3.a();
                if (mVar3.B() == null) {
                    n1.h.d();
                }
                mVar3.k();
                if (mVar3.z()) {
                    mVar3.T(function0A5);
                } else {
                    mVar3.g();
                }
                mVarA5 = z4.a(mVar3);
                z4.b(mVarA5, d0VarB3, aVar3.e());
                z4.b(mVarA5, i0VarF5, aVar3.g());
                function2B5 = aVar3.b();
                if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode5))) {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                }
                z4.b(mVarA5, eVarE5, aVar3.f());
                String cancelText = leaveScreenDialogText.getCancelText();
                long cancelButton = leaveScreenDialogColors4.getCancelButton();
                long cancelButtonText = leaveScreenDialogColors4.getCancelButtonText();
                t tVarA2 = androidx.compose.foundation.u.a(fVar.a(), leaveScreenDialogColors4.getCancelButtonBorder());
                if ((i5 & 57344) == 16384) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                objN5 = mVar3.N();
                if (z3 || objN5 == aVar.a()) {
                    objN5 = new Function0() { // from class: xi0.w0
                        public final Object invoke() {
                            return y0.o(function2, b2Var2);
                        }
                    };
                    mVar3.G(objN5);
                }
                d.g(null, cancelText, false, cancelButton, cancelButtonText, null, null, tVarA2, false, null, (Function0) objN5, mVar3, 0, 0, 869);
                mVar2 = mVar3;
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                leaveScreenDialogColors3 = leaveScreenDialogColors4;
                eVar3 = eVar7;
            } else {
                mVarA6.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                eVar4 = eVar2;
            }
            i4 = i3;
            leaveScreenDialogColors4 = leaveScreenDialogColors2;
            mVarA6.H();
            if (w.P()) {
                w.Y(-769675644, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialog (LeaveScreenDialog.kt:57)");
            }
            objN = mVarA6.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA6);
                mVarA6.G(objN);
            }
            p0Var = (p0) objN;
            objN2 = mVarA6.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.i(Result.Empty.INSTANCE, (i4) null, 2, (Object) null);
                mVarA6.G(objN2);
            }
            b2Var = (b2) objN2;
            e eVarD3 = i3.d(i3.h(eVar4, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            cVar = zj0.a.c.a;
            e eVarD4 = h.d(p2.n(eVarD3, cVar.a()), leaveScreenDialogColors4.getBackground(), (x1) null, 2, (Object) null);
            jVar = j.a;
            j.f fVarR2 = jVar.r(cVar.a());
            b2.e.a aVar5 = b2.e.a;
            d0 d0VarA3 = c0.a(fVarR2, aVar5.g(), mVarA6, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF6 = mVarA6.f();
            e eVarE6 = c.e(mVarA6, eVarD4);
            g.a aVar6 = g.k0;
            function0A = aVar6.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A);
            } else {
                mVarA6.g();
            }
            mVarA = z4.a(mVarA6);
            z4.b(mVarA, d0VarA3, aVar6.e());
            z4.b(mVarA, i0VarF6, aVar6.g());
            function2B = aVar6.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE6, aVar6.f());
            g0 g0Var2 = g0.a;
            b2.e.c cVarI2 = aVar5.i();
            j.f fVarE2 = jVar.e();
            eVar5 = e.a;
            e eVar8 = eVar4;
            e eVarA2 = g0Var2.a(i3.h(i3.d(eVar5, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), 1.0f, true);
            d0 d0VarB4 = c3.b(fVarE2, cVarI2, mVarA6, 54);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF7 = mVarA6.f();
            e eVarE7 = c.e(mVarA6, eVarA2);
            function0A2 = aVar6.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A2);
            } else {
                mVarA6.g();
            }
            mVarA2 = z4.a(mVarA6);
            z4.b(mVarA2, d0VarB4, aVar6.e());
            z4.b(mVarA2, i0VarF7, aVar6.g());
            function2B2 = aVar6.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE7, aVar6.f());
            g3 g3Var2 = g3.a;
            e eVarH2 = i3.h(eVar5, 0.0f, 1, (Object) null);
            d0 d0VarA4 = c0.a(jVar.r(cVar.f()), aVar5.g(), mVarA6, 54);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF8 = mVarA6.f();
            e eVarE8 = c.e(mVarA6, eVarH2);
            function0A3 = aVar6.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A3);
            } else {
                mVarA6.g();
            }
            mVarA3 = z4.a(mVarA6);
            z4.b(mVarA3, d0VarA4, aVar6.e());
            z4.b(mVarA3, i0VarF8, aVar6.g());
            function2B3 = aVar6.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE8, aVar6.f());
            loadingText = leaveScreenDialogText.getLoadingText();
            if (loadingText == null) {
                mVarA6.s(541029783);
                mVarA6.q();
                z = true;
                eVarF = null;
            } else {
                mVarA6.s(541029784);
                zChanged = mVarA6.changed(loadingText);
                objN3 = mVarA6.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: xi0.u0
                        public final Object invoke(Object obj) {
                            return y0.m(loadingText, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: xi0.u0
                        public final Object invoke(Object obj) {
                            return y0.m(loadingText, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN3);
                }
                z = true;
                eVarF = u.f(eVar5, false, (Function1) objN3, 1, (Object) null);
                mVarA6.q();
            }
            if (eVarF == null) {
                eVarF = eVar5;
            }
            resultK = k(b2Var);
            if (resultK instanceof Result.Loading) {
                mVarA6.s(433100241);
                e eVarThen2 = p2.n(eVar5, cVar.a()).then(eVarF);
                z2 = z;
                int i9 = i4;
                eVar6 = eVar5;
                b2Var2 = b2Var;
                b1.b(eVarThen2, 0L, 0L, mVarA6, 0, 6);
                mVarA6.q();
                Unit unit5 = Unit.INSTANCE;
                i5 = i9;
                jVar2 = jVar;
            } else {
                z2 = z;
                i5 = i4;
                b2Var2 = b2Var;
                eVar6 = eVar5;
                if (resultK instanceof Result.Error) {
                    mVarA6.s(541540013);
                    errorText = leaveScreenDialogText.getErrorText();
                    if (errorText == null) {
                        mVarA6.s(541540012);
                        mVarA6.q();
                        jVar2 = jVar;
                    } else {
                        mVarA6.s(541540013);
                        jVar2 = jVar;
                        jg.j(errorText, p2.p(eVar6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA6, 48, 0, 261112);
                        mVarA6 = mVarA6;
                        Unit unit6 = Unit.INSTANCE;
                        mVarA6.q();
                    }
                    mVarA6.q();
                } else {
                    i5 = i5;
                    jVar2 = jVar;
                    if (resultK instanceof Result.Success) {
                        mVarA6.s(433123370);
                        mVarA6.q();
                        function2.invoke(k(b2Var2));
                        Unit unit7 = Unit.INSTANCE;
                    } else {
                        mVarA6.s(541995527);
                        String title2 = leaveScreenDialogText.getTitle();
                        j3.g3 g3VarA2 = z7.a.e(mVarA6, z7.b).A();
                        e eVarP2 = p2.p(eVar6, cVar.b(), 0.0f, 2, (Object) null);
                        u3.j.a aVar7 = u3.j.b;
                        jg.j(title2, eVarP2, leaveScreenDialogColors4.getContent(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar7.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarA2, mVarA6, 48, 0, 130040);
                        jg.j(leaveScreenDialogText.getSubTitle(), p2.p(eVar6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar7.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA6, 48, 0, 261112);
                        mVarA6 = mVarA6;
                        mVarA6.q();
                        Unit unit8 = Unit.INSTANCE;
                    }
                }
            }
            mVarA6.i();
            mVarA6.i();
            d0 d0VarB5 = c3.b(jVar2.j(), aVar5.i(), mVarA6, 48);
            iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF9 = mVarA6.f();
            e eVarE9 = c.e(mVarA6, eVar6);
            function0A4 = aVar6.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A4);
            } else {
                mVarA6.g();
            }
            mVarA4 = z4.a(mVarA6);
            z4.b(mVarA4, d0VarB5, aVar6.e());
            z4.b(mVarA4, i0VarF9, aVar6.g());
            function2B4 = aVar6.b();
            if (mVarA4.z()) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            } else {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE9, aVar6.f());
            String leaveText2 = leaveScreenDialogText.getLeaveText();
            boolean z5 = !Intrinsics.areEqual(k(b2Var2), Result.Loading.INSTANCE);
            long leaveButton2 = leaveScreenDialogColors4.getLeaveButton();
            long leaveButtonText2 = leaveScreenDialogColors4.getLeaveButtonText();
            zj0.a.f fVar2 = zj0.a.f.a;
            t tVarA3 = androidx.compose.foundation.u.a(fVar2.a(), leaveScreenDialogColors4.getLeaveButtonBorder());
            zP = mVarA6.P(p0Var) | mVarA6.P(function1);
            objN4 = mVarA6.N();
            if (zP) {
                objN4 = new Function0() { // from class: xi0.v0
                    public final Object invoke() {
                        return y0.n(p0Var, b2Var2, function1);
                    }
                };
                mVarA6.G(objN4);
            } else {
                objN4 = new Function0() { // from class: xi0.v0
                    public final Object invoke() {
                        return y0.n(p0Var, b2Var2, function1);
                    }
                };
                mVarA6.G(objN4);
            }
            mVar3 = mVarA6;
            d.g(null, leaveText2, false, leaveButton2, leaveButtonText2, null, null, tVarA3, z5, null, (Function0) objN4, mVar3, 0, 0, 613);
            mVar3.i();
            d0 d0VarB6 = c3.b(jVar2.j(), aVar5.i(), mVar3, 48);
            iHashCode5 = Long.hashCode(n1.h.b(mVar3, 0));
            i0 i0VarF10 = mVar3.f();
            e eVarE10 = c.e(mVar3, eVar6);
            function0A5 = aVar6.a();
            if (mVar3.B() == null) {
                n1.h.d();
            }
            mVar3.k();
            if (mVar3.z()) {
                mVar3.T(function0A5);
            } else {
                mVar3.g();
            }
            mVarA5 = z4.a(mVar3);
            z4.b(mVarA5, d0VarB6, aVar6.e());
            z4.b(mVarA5, i0VarF10, aVar6.g());
            function2B5 = aVar6.b();
            if (mVarA5.z()) {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            } else {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            }
            z4.b(mVarA5, eVarE10, aVar6.f());
            String cancelText2 = leaveScreenDialogText.getCancelText();
            long cancelButton2 = leaveScreenDialogColors4.getCancelButton();
            long cancelButtonText2 = leaveScreenDialogColors4.getCancelButtonText();
            t tVarA4 = androidx.compose.foundation.u.a(fVar2.a(), leaveScreenDialogColors4.getCancelButtonBorder());
            if ((i5 & 57344) == 16384) {
                z3 = z2;
            } else {
                z3 = false;
            }
            objN5 = mVar3.N();
            if (z3) {
                objN5 = new Function0() { // from class: xi0.w0
                    public final Object invoke() {
                        return y0.o(function2, b2Var2);
                    }
                };
                mVar3.G(objN5);
            } else {
                objN5 = new Function0() { // from class: xi0.w0
                    public final Object invoke() {
                        return y0.o(function2, b2Var2);
                    }
                };
                mVar3.G(objN5);
            }
            d.g(null, cancelText2, false, cancelButton2, cancelButtonText2, null, null, tVarA4, false, null, (Function0) objN5, mVar3, 0, 0, 869);
            mVar2 = mVar3;
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            leaveScreenDialogColors3 = leaveScreenDialogColors4;
            eVar3 = eVar8;
        } else {
            mVar2 = mVarA6;
            mVar2.n();
            eVar3 = eVar2;
            leaveScreenDialogColors3 = leaveScreenDialogColors2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.x0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.p(eVar3, leaveScreenDialogText, leaveScreenDialogColors3, function1, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 function0, Result result) {
        Intrinsics.checkNotNullParameter(result, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(e eVar, LeaveScreenDialogText leaveScreenDialogText, LeaveScreenDialogColors leaveScreenDialogColors, Function0 function0, Function0 function1, int i, int i2, m mVar, int i3) {
        g(eVar, leaveScreenDialogText, leaveScreenDialogColors, function0, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Result<Object> k(b2<Result<Object>> b2Var) {
        return (Result) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(b2<Result<Object>> b2Var, Result<? extends Object> result) {
        b2Var.setValue(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(p0 p0Var, b2 b2Var, Function1 function1) {
        l(b2Var, Result.Loading.INSTANCE);
        i.d(p0Var, (CoroutineContext) null, (r0) null, new b(function1, b2Var, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function1 function1, b2 b2Var) {
        function1.invoke(k(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(e eVar, LeaveScreenDialogText leaveScreenDialogText, LeaveScreenDialogColors leaveScreenDialogColors, Function1 function1, Function1 function2, int i, int i2, m mVar, int i3) {
        h(eVar, leaveScreenDialogText, leaveScreenDialogColors, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
