package k1;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import com.salesforce.android.smi.common.api.Result;
import com.twobigears.audio360.AudioEngine;
import com.venuenext.vncoredata.data.Device;
import d3.u;
import g1.af;
import g1.u7;
import g3.z2;
import k3.l;
import k3.y;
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
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import o0.i3;
import r3.j;
import r3.k;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001ai\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00070\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnj0/z0;", "text", "Lnj0/r0;", "colors", "Lkotlin/Function0;", "", "onConfirm", "onClose", "g", "(Landroidx/compose/ui/Modifier;Lnj0/z0;Lnj0/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/salesforce/android/smi/common/api/Result;", "", "onConfirmResult", "h", "(Landroidx/compose/ui/Modifier;Lnj0/z0;Lnj0/r0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "confirmResult", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLeaveScreenDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeaveScreenDialog.kt\ncom/salesforce/android/smi/ui/internal/common/component/LeaveScreenDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,197:1\n1282#2,6:198\n1282#2,6:204\n1282#2,3:217\n1285#2,3:221\n1282#2,6:224\n1282#2,6:330\n1282#2,6:382\n1282#2,6:430\n607#3:210\n604#3,6:211\n605#4:220\n87#5,6:230\n87#5,6:296\n94#5:339\n94#5:443\n80#6,6:236\n87#6,3:251\n90#6,2:260\n80#6,6:269\n87#6,3:284\n90#6,2:293\n80#6,6:302\n87#6,3:317\n90#6,2:326\n94#6:338\n94#6:342\n80#6,6:355\n87#6,3:370\n90#6,2:379\n94#6:390\n80#6,6:403\n87#6,3:418\n90#6,2:427\n94#6:438\n94#6:442\n391#7,9:242\n400#7:262\n391#7,9:275\n400#7:295\n391#7,9:308\n400#7:328\n401#7,2:336\n401#7,2:340\n391#7,9:361\n400#7:381\n401#7,2:388\n391#7,9:409\n400#7:429\n401#7,2:436\n401#7,2:440\n4360#8,6:254\n4360#8,6:287\n4360#8,6:320\n4360#8,6:373\n4360#8,6:421\n99#9,6:263\n106#9:343\n99#9:344\n95#9,10:345\n106#9:391\n99#9:392\n95#9,10:393\n106#9:439\n1#10:329\n85#11:444\n117#11,2:445\n*S KotlinDebug\n*F\n+ 1 LeaveScreenDialog.kt\ncom/salesforce/android/smi/ui/internal/common/component/LeaveScreenDialogKt\n*L\n44#1:198,6\n48#1:204,6\n59#1:217,3\n59#1:221,3\n60#1:224,6\n86#1:330,6\n129#1:382,6\n146#1:430,6\n59#1:210\n59#1:211,6\n59#1:220\n62#1:230,6\n81#1:296,6\n81#1:339\n62#1:443\n62#1:236,6\n62#1:251,3\n62#1:260,2\n72#1:269,6\n72#1:284,3\n72#1:293,2\n81#1:302,6\n81#1:317,3\n81#1:326,2\n81#1:338\n72#1:342\n126#1:355,6\n126#1:370,3\n126#1:379,2\n126#1:390\n143#1:403,6\n143#1:418,3\n143#1:427,2\n143#1:438\n62#1:442\n62#1:242,9\n62#1:262\n72#1:275,9\n72#1:295\n81#1:308,9\n81#1:328\n81#1:336,2\n72#1:340,2\n126#1:361,9\n126#1:381\n126#1:388,2\n143#1:409,9\n143#1:429\n143#1:436,2\n62#1:440,2\n62#1:254,6\n72#1:287,6\n81#1:320,6\n126#1:373,6\n143#1:421,6\n72#1:263,6\n72#1:343\n126#1:344\n126#1:345,10\n126#1:391\n143#1:392\n143#1:393,10\n143#1:439\n60#1:444\n60#1:445,2\n*E\n"})
public final class y0 {

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result$Empty;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialogKt$LeaveScreenDialog$1$1", f = "LeaveScreenDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function1<Continuation<? super Result.Empty>, Object> {
        int j;
        final /* synthetic */ Function0<Unit> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(1, continuation);
            this.k = function0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.k.invoke();
            return Result.Empty.INSTANCE;
        }

        public final Object invoke(Continuation<? super Result.Empty> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialogKt$LeaveScreenDialog$4$2$1$1$1", f = "LeaveScreenDialog.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        final /* synthetic */ Function1<Continuation<? super Result<? extends Object>>, Object> l;
        final /* synthetic */ o1<Result<Object>> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1<? super Continuation<? super Result<? extends Object>>, ? extends Object> function1, o1<Result<Object>> o1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.l = function1;
            this.m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            o1<Result<Object>> o1Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                o1<Result<Object>> o1Var2 = this.m;
                Function1<Continuation<? super Result<? extends Object>>, Object> function1 = this.l;
                this.j = o1Var2;
                this.k = 1;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                o1Var = o1Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o1Var = (o1) this.j;
                ResultKt.throwOnFailure(obj);
            }
            y0.l(o1Var, (Result) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void g(Modifier modifier, final LeaveScreenDialogText leaveScreenDialogText, LeaveScreenDialogColors leaveScreenDialogColors, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        LeaveScreenDialogColors leaveScreenDialogColors2;
        final Modifier modifier3;
        final LeaveScreenDialogColors leaveScreenDialogColors3;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(leaveScreenDialogText, "text");
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(function1, "onClose");
        Composer composerD = composer.D(710276167);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(leaveScreenDialogText) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
                int i5 = composerD.changed(leaveScreenDialogColors2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                i3 |= i5;
            } else {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
            }
            i3 |= i5;
        } else {
            leaveScreenDialogColors2 = leaveScreenDialogColors;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function1) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                modifier4 = i4 != 0 ? Modifier.a : modifier2;
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    leaveScreenDialogColors2 = new LeaveScreenDialogColors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Device.SystemSettings.BRIGHTNESS_MAX_VALUE, null);
                }
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                modifier4 = modifier2;
            }
            composerD.J();
            if (d.P()) {
                d.Y(710276167, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialog (LeaveScreenDialog.kt:38)");
            }
            boolean z = (i3 & 7168) == 2048;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new a(function0, null);
                composerD.I(objO);
            }
            Function1 function2 = (Function1) objO;
            boolean z2 = (57344 & i3) == 16384;
            Object objO2 = composerD.O();
            if (z2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: nj0.s0
                    public final Object invoke(Object obj) {
                        return y0.i(function1, (Result) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifier5 = modifier4;
            LeaveScreenDialogColors leaveScreenDialogColors4 = leaveScreenDialogColors2;
            h(modifier5, leaveScreenDialogText, leaveScreenDialogColors4, function2, (Function1) objO2, composerD, i3 & 1022, 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
            leaveScreenDialogColors3 = leaveScreenDialogColors4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            leaveScreenDialogColors3 = leaveScreenDialogColors2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.j(modifier3, leaveScreenDialogText, leaveScreenDialogColors3, function0, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final void h(Modifier modifier, final LeaveScreenDialogText leaveScreenDialogText, LeaveScreenDialogColors leaveScreenDialogColors, final Function1<? super Continuation<? super Result<? extends Object>>, ? extends Object> function1, final Function1<? super Result<? extends Object>, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        LeaveScreenDialogColors leaveScreenDialogColors2;
        Composer composer2;
        final Modifier modifier3;
        final LeaveScreenDialogColors leaveScreenDialogColors3;
        Modifier modifier4;
        int i4;
        LeaveScreenDialogColors leaveScreenDialogColors4;
        Object objO;
        Composer.a aVar;
        final p0 p0Var;
        Object objO2;
        o1 o1Var;
        pk0.a.c cVar;
        i iVar;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier modifier5;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        final String loadingText;
        boolean zChanged;
        Object objO3;
        boolean z;
        Modifier modifierF;
        Result<Object> resultK;
        boolean z2;
        int i5;
        final o1 o1Var2;
        Modifier modifier6;
        i iVar2;
        String errorText;
        int iHashCode4;
        Function0 function0A4;
        Composer composerA4;
        Function2 function2B4;
        boolean zR;
        Object objO4;
        Composer composer3;
        int iHashCode5;
        Function0 function0A5;
        Composer composerA5;
        Function2 function2B5;
        boolean z3;
        Object objO5;
        Intrinsics.checkNotNullParameter(leaveScreenDialogText, "text");
        Intrinsics.checkNotNullParameter(function1, "onConfirmResult");
        Intrinsics.checkNotNullParameter(function2, "onClose");
        Composer composerD = composer.D(-769675644);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(leaveScreenDialogText) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
                int i7 = composerD.changed(leaveScreenDialogColors2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                i3 |= i7;
            } else {
                leaveScreenDialogColors2 = leaveScreenDialogColors;
            }
            i3 |= i7;
        } else {
            leaveScreenDialogColors2 = leaveScreenDialogColors;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function2) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                modifier4 = i6 != 0 ? Modifier.a : modifier2;
                if ((i2 & 4) != 0) {
                    i4 = i3 & (-897);
                    leaveScreenDialogColors4 = new LeaveScreenDialogColors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Device.SystemSettings.BRIGHTNESS_MAX_VALUE, null);
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-769675644, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialog (LeaveScreenDialog.kt:57)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (p0) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = d0.i(Result.Empty.INSTANCE, (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                }
                o1Var = (o1) objO2;
                Modifier modifierD = g3.d(g3.h(modifier4, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                cVar = pk0.a.c.a;
                Modifier modifierD2 = h.d(o2.n(modifierD, cVar.a()), leaveScreenDialogColors4.getBackground(), (x1) null, 2, (Object) null);
                iVar = i.a;
                i.f fVarR = iVar.r(cVar.a());
                e.a aVar2 = e.a;
                u2.d0 d0VarA = b0.a(fVarR, aVar2.g(), composerD, 54);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifierD2);
                g.a aVar3 = g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                f0 f0Var = f0.a;
                e.c cVarI = aVar2.i();
                i.f fVarE = iVar.e();
                modifier5 = Modifier.a;
                Modifier modifier7 = modifier4;
                Modifier modifierA = f0Var.a(g3.h(g3.d(modifier5, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), 1.0f, true);
                u2.d0 d0VarB = b3.b(fVarE, cVarI, composerD, 54);
                iHashCode2 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierA);
                function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                f3 f3Var = f3.a;
                Modifier modifierH = g3.h(modifier5, 0.0f, 1, (Object) null);
                u2.d0 d0VarA2 = b0.a(iVar.r(cVar.f()), aVar2.g(), composerD, 54);
                iHashCode3 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = c.e(composerD, modifierH);
                function0A3 = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarA2, aVar3.e());
                q3.b(composerA3, c0VarI3, aVar3.g());
                function2B3 = aVar3.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar3.f());
                loadingText = leaveScreenDialogText.getLoadingText();
                if (loadingText == null) {
                    composerD.v(541029783);
                    composerD.t();
                    z = true;
                    modifierF = null;
                } else {
                    composerD.v(541029784);
                    zChanged = composerD.changed(loadingText);
                    objO3 = composerD.O();
                    if (zChanged || objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: nj0.u0
                            public final Object invoke(Object obj) {
                                return y0.m(loadingText, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    z = true;
                    modifierF = u.f(modifier5, false, (Function1) objO3, 1, (Object) null);
                    composerD.t();
                }
                if (modifierF == null) {
                    modifierF = modifier5;
                }
                resultK = k(o1Var);
                if (resultK instanceof Result.Loading) {
                    composerD.v(433100241);
                    Modifier modifierThen = o2.n(modifier5, cVar.a()).then(modifierF);
                    z2 = z;
                    int i8 = i4;
                    modifier6 = modifier5;
                    o1Var2 = o1Var;
                    b1.b(modifierThen, 0L, 0L, composerD, 0, 6);
                    composerD.t();
                    Unit unit = Unit.INSTANCE;
                    i5 = i8;
                    iVar2 = iVar;
                } else {
                    z2 = z;
                    i5 = i4;
                    o1Var2 = o1Var;
                    modifier6 = modifier5;
                    if (resultK instanceof Result.Error) {
                        composerD.v(541540013);
                        errorText = leaveScreenDialogText.getErrorText();
                        if (errorText == null) {
                            composerD.v(541540012);
                            composerD.t();
                            iVar2 = iVar;
                        } else {
                            composerD.v(541540013);
                            iVar2 = iVar;
                            af.g(errorText, o2.p(modifier6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 48, 0, 261112);
                            composerD = composerD;
                            Unit unit2 = Unit.INSTANCE;
                            composerD.t();
                        }
                        composerD.t();
                    } else {
                        i5 = i5;
                        iVar2 = iVar;
                        if (resultK instanceof Result.Success) {
                            composerD.v(433123370);
                            composerD.t();
                            function2.invoke(k(o1Var2));
                            Unit unit3 = Unit.INSTANCE;
                        } else {
                            composerD.v(541995527);
                            String title = leaveScreenDialogText.getTitle();
                            z2 z2VarY = u7.a.e(composerD, u7.b).y();
                            Modifier modifierP = o2.p(modifier6, cVar.b(), 0.0f, 2, (Object) null);
                            j.a aVar4 = j.b;
                            af.g(title, modifierP, leaveScreenDialogColors4.getContent(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, z2VarY, composerD, 48, 0, 130040);
                            af.g(leaveScreenDialogText.getSubTitle(), o2.p(modifier6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 48, 0, 261112);
                            composerD = composerD;
                            composerD.t();
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                }
                composerD.l();
                composerD.l();
                u2.d0 d0VarB2 = b3.b(iVar2.j(), aVar2.i(), composerD, 48);
                iHashCode4 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = c.e(composerD, modifier6);
                function0A4 = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A4);
                } else {
                    composerD.j();
                }
                composerA4 = q3.a(composerD);
                q3.b(composerA4, d0VarB2, aVar3.e());
                q3.b(composerA4, c0VarI4, aVar3.g());
                function2B4 = aVar3.b();
                if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE4, aVar3.f());
                String leaveText = leaveScreenDialogText.getLeaveText();
                boolean z4 = !Intrinsics.areEqual(k(o1Var2), Result.Loading.INSTANCE);
                long leaveButton = leaveScreenDialogColors4.getLeaveButton();
                long leaveButtonText = leaveScreenDialogColors4.getLeaveButtonText();
                pk0.a.f fVar = pk0.a.f.a;
                t tVarA = androidx.compose.foundation.u.a(fVar.a(), leaveScreenDialogColors4.getLeaveButtonBorder());
                zR = composerD.R(p0Var) | composerD.R(function1);
                objO4 = composerD.O();
                if (zR || objO4 == aVar.a()) {
                    objO4 = new Function0() { // from class: nj0.v0
                        public final Object invoke() {
                            return y0.n(p0Var, o1Var2, function1);
                        }
                    };
                    composerD.I(objO4);
                }
                composer3 = composerD;
                d.g(null, leaveText, false, leaveButton, leaveButtonText, null, null, tVarA, z4, null, (Function0) objO4, composer3, 0, 0, 613);
                composer3.l();
                u2.d0 d0VarB3 = b3.b(iVar2.j(), aVar2.i(), composer3, 48);
                iHashCode5 = Long.hashCode(g.b(composer3, 0));
                c0 c0VarI5 = composer3.i();
                Modifier modifierE5 = c.e(composer3, modifier6);
                function0A5 = aVar3.a();
                if (composer3.E() == null) {
                    g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A5);
                } else {
                    composer3.j();
                }
                composerA5 = q3.a(composer3);
                q3.b(composerA5, d0VarB3, aVar3.e());
                q3.b(composerA5, c0VarI5, aVar3.g());
                function2B5 = aVar3.b();
                if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                    composerA5.I(Integer.valueOf(iHashCode5));
                    composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                }
                q3.b(composerA5, modifierE5, aVar3.f());
                String cancelText = leaveScreenDialogText.getCancelText();
                long cancelButton = leaveScreenDialogColors4.getCancelButton();
                long cancelButtonText = leaveScreenDialogColors4.getCancelButtonText();
                t tVarA2 = androidx.compose.foundation.u.a(fVar.a(), leaveScreenDialogColors4.getCancelButtonBorder());
                if ((i5 & 57344) == 16384) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                objO5 = composer3.O();
                if (z3 || objO5 == aVar.a()) {
                    objO5 = new Function0() { // from class: nj0.w0
                        public final Object invoke() {
                            return y0.o(function2, o1Var2);
                        }
                    };
                    composer3.I(objO5);
                }
                d.g(null, cancelText, false, cancelButton, cancelButtonText, null, null, tVarA2, false, null, (Function0) objO5, composer3, 0, 0, 869);
                composer2 = composer3;
                composer2.l();
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                leaveScreenDialogColors3 = leaveScreenDialogColors4;
                modifier3 = modifier7;
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                modifier4 = modifier2;
            }
            i4 = i3;
            leaveScreenDialogColors4 = leaveScreenDialogColors2;
            composerD.J();
            if (d.P()) {
                d.Y(-769675644, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.LeaveScreenDialog (LeaveScreenDialog.kt:57)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            p0Var = (p0) objO;
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = d0.i(Result.Empty.INSTANCE, (l3) null, 2, (Object) null);
                composerD.I(objO2);
            }
            o1Var = (o1) objO2;
            Modifier modifierD3 = g3.d(g3.h(modifier4, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            cVar = pk0.a.c.a;
            Modifier modifierD4 = h.d(o2.n(modifierD3, cVar.a()), leaveScreenDialogColors4.getBackground(), (x1) null, 2, (Object) null);
            iVar = i.a;
            i.f fVarR2 = iVar.r(cVar.a());
            e.a aVar5 = e.a;
            u2.d0 d0VarA3 = b0.a(fVarR2, aVar5.g(), composerD, 54);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI6 = composerD.i();
            Modifier modifierE6 = c.e(composerD, modifierD4);
            g.a aVar6 = g.y0;
            function0A = aVar6.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA3, aVar6.e());
            q3.b(composerA, c0VarI6, aVar6.g());
            function2B = aVar6.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE6, aVar6.f());
            f0 f0Var2 = f0.a;
            e.c cVarI2 = aVar5.i();
            i.f fVarE2 = iVar.e();
            modifier5 = Modifier.a;
            Modifier modifier8 = modifier4;
            Modifier modifierA2 = f0Var2.a(g3.h(g3.d(modifier5, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), 1.0f, true);
            u2.d0 d0VarB4 = b3.b(fVarE2, cVarI2, composerD, 54);
            iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI7 = composerD.i();
            Modifier modifierE7 = c.e(composerD, modifierA2);
            function0A2 = aVar6.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB4, aVar6.e());
            q3.b(composerA2, c0VarI7, aVar6.g());
            function2B2 = aVar6.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE7, aVar6.f());
            f3 f3Var2 = f3.a;
            Modifier modifierH2 = g3.h(modifier5, 0.0f, 1, (Object) null);
            u2.d0 d0VarA4 = b0.a(iVar.r(cVar.f()), aVar5.g(), composerD, 54);
            iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = c.e(composerD, modifierH2);
            function0A3 = aVar6.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA4, aVar6.e());
            q3.b(composerA3, c0VarI8, aVar6.g());
            function2B3 = aVar6.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE8, aVar6.f());
            loadingText = leaveScreenDialogText.getLoadingText();
            if (loadingText == null) {
                composerD.v(541029783);
                composerD.t();
                z = true;
                modifierF = null;
            } else {
                composerD.v(541029784);
                zChanged = composerD.changed(loadingText);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: nj0.u0
                        public final Object invoke(Object obj) {
                            return y0.m(loadingText, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: nj0.u0
                        public final Object invoke(Object obj) {
                            return y0.m(loadingText, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                z = true;
                modifierF = u.f(modifier5, false, (Function1) objO3, 1, (Object) null);
                composerD.t();
            }
            if (modifierF == null) {
                modifierF = modifier5;
            }
            resultK = k(o1Var);
            if (resultK instanceof Result.Loading) {
                composerD.v(433100241);
                Modifier modifierThen2 = o2.n(modifier5, cVar.a()).then(modifierF);
                z2 = z;
                int i9 = i4;
                modifier6 = modifier5;
                o1Var2 = o1Var;
                b1.b(modifierThen2, 0L, 0L, composerD, 0, 6);
                composerD.t();
                Unit unit5 = Unit.INSTANCE;
                i5 = i9;
                iVar2 = iVar;
            } else {
                z2 = z;
                i5 = i4;
                o1Var2 = o1Var;
                modifier6 = modifier5;
                if (resultK instanceof Result.Error) {
                    composerD.v(541540013);
                    errorText = leaveScreenDialogText.getErrorText();
                    if (errorText == null) {
                        composerD.v(541540012);
                        composerD.t();
                        iVar2 = iVar;
                    } else {
                        composerD.v(541540013);
                        iVar2 = iVar;
                        af.g(errorText, o2.p(modifier6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 48, 0, 261112);
                        composerD = composerD;
                        Unit unit6 = Unit.INSTANCE;
                        composerD.t();
                    }
                    composerD.t();
                } else {
                    i5 = i5;
                    iVar2 = iVar;
                    if (resultK instanceof Result.Success) {
                        composerD.v(433123370);
                        composerD.t();
                        function2.invoke(k(o1Var2));
                        Unit unit7 = Unit.INSTANCE;
                    } else {
                        composerD.v(541995527);
                        String title2 = leaveScreenDialogText.getTitle();
                        z2 z2VarY2 = u7.a.e(composerD, u7.b).y();
                        Modifier modifierP2 = o2.p(modifier6, cVar.b(), 0.0f, 2, (Object) null);
                        j.a aVar7 = j.b;
                        af.g(title2, modifierP2, leaveScreenDialogColors4.getContent(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(aVar7.a()), 0L, 0, false, 0, 0, (Function1) null, z2VarY2, composerD, 48, 0, 130040);
                        af.g(leaveScreenDialogText.getSubTitle(), o2.p(modifier6, cVar.b(), 0.0f, 2, (Object) null), leaveScreenDialogColors4.getContent(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, j.h(aVar7.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 48, 0, 261112);
                        composerD = composerD;
                        composerD.t();
                        Unit unit8 = Unit.INSTANCE;
                    }
                }
            }
            composerD.l();
            composerD.l();
            u2.d0 d0VarB5 = b3.b(iVar2.j(), aVar5.i(), composerD, 48);
            iHashCode4 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI9 = composerD.i();
            Modifier modifierE9 = c.e(composerD, modifier6);
            function0A4 = aVar6.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarB5, aVar6.e());
            q3.b(composerA4, c0VarI9, aVar6.g());
            function2B4 = aVar6.b();
            if (composerA4.C()) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            } else {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE9, aVar6.f());
            String leaveText2 = leaveScreenDialogText.getLeaveText();
            boolean z5 = !Intrinsics.areEqual(k(o1Var2), Result.Loading.INSTANCE);
            long leaveButton2 = leaveScreenDialogColors4.getLeaveButton();
            long leaveButtonText2 = leaveScreenDialogColors4.getLeaveButtonText();
            pk0.a.f fVar2 = pk0.a.f.a;
            t tVarA3 = androidx.compose.foundation.u.a(fVar2.a(), leaveScreenDialogColors4.getLeaveButtonBorder());
            zR = composerD.R(p0Var) | composerD.R(function1);
            objO4 = composerD.O();
            if (zR) {
                objO4 = new Function0() { // from class: nj0.v0
                    public final Object invoke() {
                        return y0.n(p0Var, o1Var2, function1);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function0() { // from class: nj0.v0
                    public final Object invoke() {
                        return y0.n(p0Var, o1Var2, function1);
                    }
                };
                composerD.I(objO4);
            }
            composer3 = composerD;
            d.g(null, leaveText2, false, leaveButton2, leaveButtonText2, null, null, tVarA3, z5, null, (Function0) objO4, composer3, 0, 0, 613);
            composer3.l();
            u2.d0 d0VarB6 = b3.b(iVar2.j(), aVar5.i(), composer3, 48);
            iHashCode5 = Long.hashCode(g.b(composer3, 0));
            c0 c0VarI10 = composer3.i();
            Modifier modifierE10 = c.e(composer3, modifier6);
            function0A5 = aVar6.a();
            if (composer3.E() == null) {
                g.d();
            }
            composer3.n();
            if (composer3.C()) {
                composer3.V(function0A5);
            } else {
                composer3.j();
            }
            composerA5 = q3.a(composer3);
            q3.b(composerA5, d0VarB6, aVar6.e());
            q3.b(composerA5, c0VarI10, aVar6.g());
            function2B5 = aVar6.b();
            if (composerA5.C()) {
                composerA5.I(Integer.valueOf(iHashCode5));
                composerA5.e(Integer.valueOf(iHashCode5), function2B5);
            } else {
                composerA5.I(Integer.valueOf(iHashCode5));
                composerA5.e(Integer.valueOf(iHashCode5), function2B5);
            }
            q3.b(composerA5, modifierE10, aVar6.f());
            String cancelText2 = leaveScreenDialogText.getCancelText();
            long cancelButton2 = leaveScreenDialogColors4.getCancelButton();
            long cancelButtonText2 = leaveScreenDialogColors4.getCancelButtonText();
            t tVarA4 = androidx.compose.foundation.u.a(fVar2.a(), leaveScreenDialogColors4.getCancelButtonBorder());
            if ((i5 & 57344) == 16384) {
                z3 = z2;
            } else {
                z3 = false;
            }
            objO5 = composer3.O();
            if (z3) {
                objO5 = new Function0() { // from class: nj0.w0
                    public final Object invoke() {
                        return y0.o(function2, o1Var2);
                    }
                };
                composer3.I(objO5);
            } else {
                objO5 = new Function0() { // from class: nj0.w0
                    public final Object invoke() {
                        return y0.o(function2, o1Var2);
                    }
                };
                composer3.I(objO5);
            }
            d.g(null, cancelText2, false, cancelButton2, cancelButtonText2, null, null, tVarA4, false, null, (Function0) objO5, composer3, 0, 0, 869);
            composer2 = composer3;
            composer2.l();
            composer2.l();
            if (d.P()) {
                d.X();
            }
            leaveScreenDialogColors3 = leaveScreenDialogColors4;
            modifier3 = modifier8;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            leaveScreenDialogColors3 = leaveScreenDialogColors2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.x0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.p(modifier3, leaveScreenDialogText, leaveScreenDialogColors3, function1, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit j(Modifier modifier, LeaveScreenDialogText leaveScreenDialogText, LeaveScreenDialogColors leaveScreenDialogColors, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        g(modifier, leaveScreenDialogText, leaveScreenDialogColors, function0, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Result<Object> k(o1<Result<Object>> o1Var) {
        return (Result) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(o1<Result<Object>> o1Var, Result<? extends Object> result) {
        o1Var.setValue(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(p0 p0Var, o1 o1Var, Function1 function1) {
        l(o1Var, Result.Loading.INSTANCE);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(function1, o1Var, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function1 function1, o1 o1Var) {
        function1.invoke(k(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Modifier modifier, LeaveScreenDialogText leaveScreenDialogText, LeaveScreenDialogColors leaveScreenDialogColors, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        h(modifier, leaveScreenDialogText, leaveScreenDialogColors, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
