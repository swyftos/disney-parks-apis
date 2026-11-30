package mj0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import i1.jg;
import i1.nf;
import i1.qf;
import i1.uf;
import i1.z7;
import j3.g3;
import java.util.List;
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
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.Attachment;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "isEnabled", "", TextBundle.TEXT_ENTRY, "", "Ljj0/i;", "attachments", "Lkotlin/Function1;", "", "onValueChange", "", "onIndexRemoved", "Lkotlin/Function0;", "trailingIcon", "f", "(Landroidx/compose/ui/e;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRichInputField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichInputField.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/RichInputFieldKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,219:1\n607#2:220\n604#2,6:221\n1282#3,3:227\n1285#3,3:231\n1282#3,6:235\n1282#3,6:241\n1282#3,6:281\n605#4:230\n75#5:234\n87#6,6:247\n94#6:290\n80#7,6:253\n87#7,3:268\n90#7,2:277\n94#7:289\n391#8,9:259\n400#8:279\n401#8,2:287\n4360#9,6:271\n1#10:280\n66#11,5:291\n*S KotlinDebug\n*F\n+ 1 RichInputField.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/RichInputFieldKt\n*L\n53#1:220\n53#1:221,6\n53#1:227,3\n53#1:231,3\n59#1:235,6\n74#1:241,6\n103#1:281,6\n53#1:230\n55#1:234\n81#1:247,6\n81#1:290\n81#1:253,6\n81#1:268,3\n81#1:277,2\n81#1:289\n81#1:259,9\n81#1:279\n81#1:287,2\n81#1:271,6\n68#1:291,5\n*E\n"})
public final class y2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputFieldKt$RichInputField$1$1$listener$1$1", f = "RichInputField.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ androidx.compose.foundation.w2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.w2 w2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = w2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.w2 w2Var = this.p;
                int iO = w2Var.o();
                this.o = 1;
                if (w2Var.q(iO, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputFieldKt$RichInputField$2$1", f = "RichInputField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ androidx.compose.foundation.w2 p;
        final /* synthetic */ kotlinx.coroutines.p0 q;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputFieldKt$RichInputField$2$1$1", f = "RichInputField.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ androidx.compose.foundation.w2 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.foundation.w2 w2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = w2Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.w2 w2Var = this.p;
                    int iO = w2Var.o();
                    this.o = 1;
                    if (w2Var.q(iO, this) == coroutine_suspended) {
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

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.w2 w2Var, kotlinx.coroutines.p0 p0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = w2Var;
            this.q = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.p.getCanScrollForward()) {
                kotlinx.coroutines.i.d(this.q, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(this.p, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"mj0/y2$c", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 RichInputField.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/RichInputFieldKt\n*L\n1#1,69:1\n69#2,2:70\n*E\n"})
    public static final class c implements n1.v0 {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener b;

        public c(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            this.a = viewTreeObserver;
            this.b = onGlobalLayoutListener;
        }

        public void dispose() {
            this.a.removeOnGlobalLayoutListener(this.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0227  */
    /* JADX WARN: Code duplicated, block: B:105:0x022b  */
    /* JADX WARN: Code duplicated, block: B:108:0x024a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0258  */
    /* JADX WARN: Code duplicated, block: B:113:0x0278  */
    /* JADX WARN: Code duplicated, block: B:114:0x027a  */
    /* JADX WARN: Code duplicated, block: B:116:0x027d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0287  */
    /* JADX WARN: Code duplicated, block: B:121:0x042c  */
    /* JADX WARN: Code duplicated, block: B:122:0x042e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0436  */
    /* JADX WARN: Code duplicated, block: B:127:0x043c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0496  */
    /* JADX WARN: Code duplicated, block: B:132:0x049e  */
    /* JADX WARN: Code duplicated, block: B:135:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:0x0131  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137  */
    /* JADX WARN: Code duplicated, block: B:91:0x0153  */
    /* JADX WARN: Code duplicated, block: B:93:0x0159  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0188  */
    public static final void f(@Nullable androidx.compose.ui.e eVar, boolean z, @NotNull final String str, @NotNull final List<Attachment> list, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super Integer, Unit> function2, @Nullable Function2<? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Function2<? super n1.m, ? super Integer, Unit> function4;
        int i5;
        boolean z3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        final boolean z4;
        final Function2<? super n1.m, ? super Integer, Unit> function5;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        Function2<? super n1.m, ? super Integer, Unit> function6;
        final androidx.compose.foundation.w2 w2VarD;
        Object objN;
        n1.m.a aVar;
        final kotlinx.coroutines.p0 p0Var;
        final ViewTreeObserver viewTreeObserver;
        boolean zChanged;
        Object objN2;
        boolean zChanged2;
        Object objN3;
        long jI;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        List<Attachment> list2;
        int i6;
        boolean z5;
        Object objN4;
        int i7;
        int i8;
        int i9;
        int i10;
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(list, "attachments");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Intrinsics.checkNotNullParameter(function2, "onIndexRemoved");
        n1.m mVarA2 = mVar.A(943166100);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA2.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= mVarA2.t(z2) ? 32 : 16;
            }
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                if (mVarA2.changed(str)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i3 |= i10;
            }
            if ((i & 3072) == 0) {
                if (mVarA2.P(list)) {
                    i9 = NewHope.SENDB_BYTES;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i & 24576) == 0) {
                if (mVarA2.P(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (mVarA2.P(function2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    function4 = function3;
                    if (mVarA2.P(function4)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                if ((599187 & i3) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA2.e(z3, i3 & 1)) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i12 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
                    }
                    w2VarD = androidx.compose.foundation.l2.d(0, mVarA2, 0, 1);
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    viewTreeObserver = ((View) mVarA2.l(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
                    zChanged = mVarA2.changed(w2VarD) | mVarA2.P(p0Var) | mVarA2.P(viewTreeObserver);
                    objN2 = mVarA2.N();
                    if (zChanged || objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: mj0.t2
                            public final Object invoke(Object obj) {
                                return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    n1.z0.c(viewTreeObserver, (Function1) objN2, mVarA2, 0);
                    zChanged2 = mVarA2.changed(w2VarD) | mVarA2.P(p0Var);
                    objN3 = mVarA2.N();
                    if (zChanged2 || objN3 == aVar.a()) {
                        objN3 = new b(w2VarD, p0Var, null);
                        mVarA2.G(objN3);
                    }
                    int i13 = (i3 >> 6) & 14;
                    n1.z0.g(str, (Function2) objN3, mVarA2, i13);
                    if (z2) {
                        mVarA2.s(144561917);
                        jI = zj0.k.j(z7.a, mVarA2, z7.b).getCommon().getInputText();
                        mVarA2.q();
                    } else {
                        mVarA2.s(144562591);
                        mVarA2.q();
                        jI = androidx.compose.ui.graphics.i0.b.i();
                    }
                    long j = jI;
                    androidx.compose.ui.e eVarH = i3.h(eVar3, 0.0f, 1, (Object) null);
                    float fA = zj0.a.f.a.a();
                    z7 z7Var = z7.a;
                    int i14 = z7.b;
                    long inputBorder = zj0.k.j(z7Var, mVarA2, i14).getCommon().getInputBorder();
                    zj0.a.d dVar = zj0.a.d.a;
                    androidx.compose.ui.e eVarI = androidx.compose.foundation.l2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(eVarH, fA, inputBorder, o0.h.d(dVar.a())), zj0.k.j(z7Var, mVarA2, i14).getCommon().getInputBackground(), o0.h.d(dVar.a())), w2VarD, false, (d0.w0) null, false, 14, (Object) null);
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.h(), b2.e.a.k(), mVarA2, 54);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarI);
                    z2.g.a aVar2 = z2.g.k0;
                    function0A = aVar2.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA, aVar2.e());
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    if (list.isEmpty()) {
                        list2 = null;
                    } else {
                        list2 = list;
                    }
                    if (list2 == null) {
                        mVarA2.s(1007878397);
                    } else {
                        mVarA2.s(1007878398);
                        s2.o(list, function2, mVarA2, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                        Unit unit = Unit.INSTANCE;
                    }
                    mVarA2.q();
                    androidx.compose.ui.e eVarC = l2.r.c(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), mVarA2, 6);
                    g3 g3VarC = g3.c(z7Var.e(mVarA2, i14).c(), j, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
                    qf qfVar = qf.a;
                    androidx.compose.ui.graphics.i0.a aVar3 = androidx.compose.ui.graphics.i0.b;
                    long jI2 = aVar3.i();
                    long jI3 = aVar3.i();
                    long jI4 = aVar3.i();
                    long inputPlaceholder = zj0.k.j(z7Var, mVarA2, i14).getCommon().getInputPlaceholder();
                    long inputPlaceholder2 = zj0.k.j(z7Var, mVarA2, i14).getCommon().getInputPlaceholder();
                    long jI5 = aVar3.i();
                    long iconForeground = zj0.k.j(z7Var, mVarA2, i14).getCommon().getIconForeground();
                    long iconForeground2 = zj0.k.j(z7Var, mVarA2, i14).getCommon().getIconForeground();
                    long iconForeground3 = zj0.k.j(z7Var, mVarA2, i14).getCommon().getIconForeground();
                    i6 = i3;
                    final boolean z6 = z2;
                    androidx.compose.ui.e eVar4 = eVar3;
                    nf nfVarH = qfVar.h(0L, 0L, 0L, 0L, jI2, jI3, jI4, 0L, 0L, 0L, (b1.o2) null, aVar3.i(), aVar3.i(), aVar3.i(), 0L, 0L, 0L, 0L, 0L, iconForeground, iconForeground2, iconForeground3, 0L, 0L, 0L, 0L, 0L, inputPlaceholder, inputPlaceholder2, jI5, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
                    if ((i6 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN4 = mVarA2.N();
                    if (z5 || objN4 == aVar.a()) {
                        objN4 = new Function1() { // from class: mj0.u2
                            public final Object invoke(Object obj) {
                                return y2.i(function1, (String) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    mVar2 = mVarA2;
                    Function2<? super n1.m, ? super Integer, Unit> function7 = function6;
                    uf.d(str, (Function1) objN4, eVarC, z6, false, g3VarC, (Function2) null, v1.v.e(-1212536635, true, new Function2() { // from class: mj0.v2
                        public final Object invoke(Object obj, Object obj2) {
                            return y2.j(z6, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), (Function2) null, function7, (Function2) null, (Function2) null, (Function2) null, false, (o3.e1) null, (p0.n2) null, (p0.m2) null, false, 6, 1, (f0.m) null, (androidx.compose.ui.graphics.x1) null, nfVarH, mVar2, i13 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z4 = z6;
                    function5 = function7;
                    eVar2 = eVar4;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    eVar2 = eVar;
                    z4 = z2;
                    function5 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mj0.w2
                        public final Object invoke(Object obj, Object obj2) {
                            return y2.k(eVar2, z4, str, list, function1, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            function4 = function3;
            if ((599187 & i3) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i12 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
                }
                w2VarD = androidx.compose.foundation.l2.d(0, mVarA2, 0, 1);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                viewTreeObserver = ((View) mVarA2.l(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
                zChanged = mVarA2.changed(w2VarD) | mVarA2.P(p0Var) | mVarA2.P(viewTreeObserver);
                objN2 = mVarA2.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: mj0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: mj0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                n1.z0.c(viewTreeObserver, (Function1) objN2, mVarA2, 0);
                zChanged2 = mVarA2.changed(w2VarD) | mVarA2.P(p0Var);
                objN3 = mVarA2.N();
                if (zChanged2) {
                    objN3 = new b(w2VarD, p0Var, null);
                    mVarA2.G(objN3);
                } else {
                    objN3 = new b(w2VarD, p0Var, null);
                    mVarA2.G(objN3);
                }
                int i15 = (i3 >> 6) & 14;
                n1.z0.g(str, (Function2) objN3, mVarA2, i15);
                if (z2) {
                    mVarA2.s(144561917);
                    jI = zj0.k.j(z7.a, mVarA2, z7.b).getCommon().getInputText();
                    mVarA2.q();
                } else {
                    mVarA2.s(144562591);
                    mVarA2.q();
                    jI = androidx.compose.ui.graphics.i0.b.i();
                }
                long j2 = jI;
                androidx.compose.ui.e eVarH2 = i3.h(eVar3, 0.0f, 1, (Object) null);
                float fA2 = zj0.a.f.a.a();
                z7 z7Var2 = z7.a;
                int i16 = z7.b;
                long inputBorder2 = zj0.k.j(z7Var2, mVarA2, i16).getCommon().getInputBorder();
                zj0.a.d dVar2 = zj0.a.d.a;
                androidx.compose.ui.e eVarI2 = androidx.compose.foundation.l2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(eVarH2, fA2, inputBorder2, o0.h.d(dVar2.a())), zj0.k.j(z7Var2, mVarA2, i16).getCommon().getInputBackground(), o0.h.d(dVar2.a())), w2VarD, false, (d0.w0) null, false, 14, (Object) null);
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.h(), b2.e.a.k(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarI2);
                z2.g.a aVar4 = z2.g.k0;
                function0A = aVar4.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA2, aVar4.e());
                z4.b(mVarA, i0VarF2, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar4.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                if (list.isEmpty()) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    mVarA2.s(1007878397);
                } else {
                    mVarA2.s(1007878398);
                    s2.o(list, function2, mVarA2, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                    Unit unit2 = Unit.INSTANCE;
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC2 = l2.r.c(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), mVarA2, 6);
                g3 g3VarC2 = g3.c(z7Var2.e(mVarA2, i16).c(), j2, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
                qf qfVar2 = qf.a;
                androidx.compose.ui.graphics.i0.a aVar5 = androidx.compose.ui.graphics.i0.b;
                long jI6 = aVar5.i();
                long jI7 = aVar5.i();
                long jI8 = aVar5.i();
                long inputPlaceholder3 = zj0.k.j(z7Var2, mVarA2, i16).getCommon().getInputPlaceholder();
                long inputPlaceholder4 = zj0.k.j(z7Var2, mVarA2, i16).getCommon().getInputPlaceholder();
                long jI9 = aVar5.i();
                long iconForeground4 = zj0.k.j(z7Var2, mVarA2, i16).getCommon().getIconForeground();
                long iconForeground5 = zj0.k.j(z7Var2, mVarA2, i16).getCommon().getIconForeground();
                long iconForeground6 = zj0.k.j(z7Var2, mVarA2, i16).getCommon().getIconForeground();
                i6 = i3;
                final boolean z7 = z2;
                androidx.compose.ui.e eVar5 = eVar3;
                nf nfVarH2 = qfVar2.h(0L, 0L, 0L, 0L, jI6, jI7, jI8, 0L, 0L, 0L, (b1.o2) null, aVar5.i(), aVar5.i(), aVar5.i(), 0L, 0L, 0L, 0L, 0L, iconForeground4, iconForeground5, iconForeground6, 0L, 0L, 0L, 0L, 0L, inputPlaceholder3, inputPlaceholder4, jI9, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
                if ((i6 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN4 = mVarA2.N();
                if (z5) {
                    objN4 = new Function1() { // from class: mj0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    mVarA2.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: mj0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    mVarA2.G(objN4);
                }
                mVar2 = mVarA2;
                Function2<? super n1.m, ? super Integer, Unit> function8 = function6;
                uf.d(str, (Function1) objN4, eVarC2, z7, false, g3VarC2, (Function2) null, v1.v.e(-1212536635, true, new Function2() { // from class: mj0.v2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.j(z7, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), (Function2) null, function8, (Function2) null, (Function2) null, (Function2) null, false, (o3.e1) null, (p0.n2) null, (p0.m2) null, false, 6, 1, (f0.m) null, (androidx.compose.ui.graphics.x1) null, nfVarH2, mVar2, i15 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z7;
                function5 = function8;
                eVar2 = eVar5;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar2 = eVar;
                z4 = z2;
                function5 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mj0.w2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.k(eVar2, z4, str, list, function1, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if (mVarA2.changed(str)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i3 |= i10;
        }
        if ((i & 3072) == 0) {
            if (mVarA2.P(list)) {
                i9 = NewHope.SENDB_BYTES;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i & 24576) == 0) {
            if (mVarA2.P(function1)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((196608 & i) == 0) {
            if (mVarA2.P(function2)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                function4 = function3;
                if (mVarA2.P(function4)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            if ((599187 & i3) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i12 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
                }
                w2VarD = androidx.compose.foundation.l2.d(0, mVarA2, 0, 1);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                viewTreeObserver = ((View) mVarA2.l(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
                zChanged = mVarA2.changed(w2VarD) | mVarA2.P(p0Var) | mVarA2.P(viewTreeObserver);
                objN2 = mVarA2.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: mj0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: mj0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                n1.z0.c(viewTreeObserver, (Function1) objN2, mVarA2, 0);
                zChanged2 = mVarA2.changed(w2VarD) | mVarA2.P(p0Var);
                objN3 = mVarA2.N();
                if (zChanged2) {
                    objN3 = new b(w2VarD, p0Var, null);
                    mVarA2.G(objN3);
                } else {
                    objN3 = new b(w2VarD, p0Var, null);
                    mVarA2.G(objN3);
                }
                int i17 = (i3 >> 6) & 14;
                n1.z0.g(str, (Function2) objN3, mVarA2, i17);
                if (z2) {
                    mVarA2.s(144561917);
                    jI = zj0.k.j(z7.a, mVarA2, z7.b).getCommon().getInputText();
                    mVarA2.q();
                } else {
                    mVarA2.s(144562591);
                    mVarA2.q();
                    jI = androidx.compose.ui.graphics.i0.b.i();
                }
                long j3 = jI;
                androidx.compose.ui.e eVarH3 = i3.h(eVar3, 0.0f, 1, (Object) null);
                float fA3 = zj0.a.f.a.a();
                z7 z7Var3 = z7.a;
                int i18 = z7.b;
                long inputBorder3 = zj0.k.j(z7Var3, mVarA2, i18).getCommon().getInputBorder();
                zj0.a.d dVar3 = zj0.a.d.a;
                androidx.compose.ui.e eVarI3 = androidx.compose.foundation.l2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(eVarH3, fA3, inputBorder3, o0.h.d(dVar3.a())), zj0.k.j(z7Var3, mVarA2, i18).getCommon().getInputBackground(), o0.h.d(dVar3.a())), w2VarD, false, (d0.w0) null, false, 14, (Object) null);
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.h(), b2.e.a.k(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarI3);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA3, aVar6.e());
                z4.b(mVarA, i0VarF3, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar6.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                if (list.isEmpty()) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    mVarA2.s(1007878397);
                } else {
                    mVarA2.s(1007878398);
                    s2.o(list, function2, mVarA2, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                    Unit unit3 = Unit.INSTANCE;
                }
                mVarA2.q();
                androidx.compose.ui.e eVarC3 = l2.r.c(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), mVarA2, 6);
                g3 g3VarC3 = g3.c(z7Var3.e(mVarA2, i18).c(), j3, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
                qf qfVar3 = qf.a;
                androidx.compose.ui.graphics.i0.a aVar7 = androidx.compose.ui.graphics.i0.b;
                long jI10 = aVar7.i();
                long jI11 = aVar7.i();
                long jI12 = aVar7.i();
                long inputPlaceholder5 = zj0.k.j(z7Var3, mVarA2, i18).getCommon().getInputPlaceholder();
                long inputPlaceholder6 = zj0.k.j(z7Var3, mVarA2, i18).getCommon().getInputPlaceholder();
                long jI13 = aVar7.i();
                long iconForeground7 = zj0.k.j(z7Var3, mVarA2, i18).getCommon().getIconForeground();
                long iconForeground8 = zj0.k.j(z7Var3, mVarA2, i18).getCommon().getIconForeground();
                long iconForeground9 = zj0.k.j(z7Var3, mVarA2, i18).getCommon().getIconForeground();
                i6 = i3;
                final boolean z8 = z2;
                androidx.compose.ui.e eVar6 = eVar3;
                nf nfVarH3 = qfVar3.h(0L, 0L, 0L, 0L, jI10, jI11, jI12, 0L, 0L, 0L, (b1.o2) null, aVar7.i(), aVar7.i(), aVar7.i(), 0L, 0L, 0L, 0L, 0L, iconForeground7, iconForeground8, iconForeground9, 0L, 0L, 0L, 0L, 0L, inputPlaceholder5, inputPlaceholder6, jI13, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
                if ((i6 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN4 = mVarA2.N();
                if (z5) {
                    objN4 = new Function1() { // from class: mj0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    mVarA2.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: mj0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    mVarA2.G(objN4);
                }
                mVar2 = mVarA2;
                Function2<? super n1.m, ? super Integer, Unit> function9 = function6;
                uf.d(str, (Function1) objN4, eVarC3, z8, false, g3VarC3, (Function2) null, v1.v.e(-1212536635, true, new Function2() { // from class: mj0.v2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.j(z8, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), (Function2) null, function9, (Function2) null, (Function2) null, (Function2) null, false, (o3.e1) null, (p0.n2) null, (p0.m2) null, false, 6, 1, (f0.m) null, (androidx.compose.ui.graphics.x1) null, nfVarH3, mVar2, i17 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z8;
                function5 = function9;
                eVar2 = eVar6;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar2 = eVar;
                z4 = z2;
                function5 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mj0.w2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.k(eVar2, z4, str, list, function1, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function4 = function3;
        if ((599187 & i3) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA2.e(z3, i3 & 1)) {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar;
            }
            if (i12 != 0) {
                z2 = true;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
            }
            w2VarD = androidx.compose.foundation.l2.d(0, mVarA2, 0, 1);
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                mVarA2.G(objN);
            }
            p0Var = (kotlinx.coroutines.p0) objN;
            viewTreeObserver = ((View) mVarA2.l(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
            zChanged = mVarA2.changed(w2VarD) | mVarA2.P(p0Var) | mVarA2.P(viewTreeObserver);
            objN2 = mVarA2.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: mj0.t2
                    public final Object invoke(Object obj) {
                        return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: mj0.t2
                    public final Object invoke(Object obj) {
                        return y2.g(viewTreeObserver, w2VarD, p0Var, (n1.w0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            n1.z0.c(viewTreeObserver, (Function1) objN2, mVarA2, 0);
            zChanged2 = mVarA2.changed(w2VarD) | mVarA2.P(p0Var);
            objN3 = mVarA2.N();
            if (zChanged2) {
                objN3 = new b(w2VarD, p0Var, null);
                mVarA2.G(objN3);
            } else {
                objN3 = new b(w2VarD, p0Var, null);
                mVarA2.G(objN3);
            }
            int i19 = (i3 >> 6) & 14;
            n1.z0.g(str, (Function2) objN3, mVarA2, i19);
            if (z2) {
                mVarA2.s(144561917);
                jI = zj0.k.j(z7.a, mVarA2, z7.b).getCommon().getInputText();
                mVarA2.q();
            } else {
                mVarA2.s(144562591);
                mVarA2.q();
                jI = androidx.compose.ui.graphics.i0.b.i();
            }
            long j4 = jI;
            androidx.compose.ui.e eVarH4 = i3.h(eVar3, 0.0f, 1, (Object) null);
            float fA4 = zj0.a.f.a.a();
            z7 z7Var4 = z7.a;
            int i110 = z7.b;
            long inputBorder4 = zj0.k.j(z7Var4, mVarA2, i110).getCommon().getInputBorder();
            zj0.a.d dVar4 = zj0.a.d.a;
            androidx.compose.ui.e eVarI4 = androidx.compose.foundation.l2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(eVarH4, fA4, inputBorder4, o0.h.d(dVar4.a())), zj0.k.j(z7Var4, mVarA2, i110).getCommon().getInputBackground(), o0.h.d(dVar4.a())), w2VarD, false, (d0.w0) null, false, 14, (Object) null);
            x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.h(), b2.e.a.k(), mVarA2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarI4);
            z2.g.a aVar8 = z2.g.k0;
            function0A = aVar8.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA4, aVar8.e());
            z4.b(mVarA, i0VarF4, aVar8.g());
            function2B = aVar8.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar8.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            if (list.isEmpty()) {
                list2 = list;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                mVarA2.s(1007878397);
            } else {
                mVarA2.s(1007878398);
                s2.o(list, function2, mVarA2, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                Unit unit4 = Unit.INSTANCE;
            }
            mVarA2.q();
            androidx.compose.ui.e eVarC4 = l2.r.c(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), mVarA2, 6);
            g3 g3VarC4 = g3.c(z7Var4.e(mVarA2, i110).c(), j4, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
            qf qfVar4 = qf.a;
            androidx.compose.ui.graphics.i0.a aVar9 = androidx.compose.ui.graphics.i0.b;
            long jI14 = aVar9.i();
            long jI15 = aVar9.i();
            long jI16 = aVar9.i();
            long inputPlaceholder7 = zj0.k.j(z7Var4, mVarA2, i110).getCommon().getInputPlaceholder();
            long inputPlaceholder8 = zj0.k.j(z7Var4, mVarA2, i110).getCommon().getInputPlaceholder();
            long jI17 = aVar9.i();
            long iconForeground10 = zj0.k.j(z7Var4, mVarA2, i110).getCommon().getIconForeground();
            long iconForeground11 = zj0.k.j(z7Var4, mVarA2, i110).getCommon().getIconForeground();
            long iconForeground12 = zj0.k.j(z7Var4, mVarA2, i110).getCommon().getIconForeground();
            i6 = i3;
            final boolean z9 = z2;
            androidx.compose.ui.e eVar7 = eVar3;
            nf nfVarH4 = qfVar4.h(0L, 0L, 0L, 0L, jI14, jI15, jI16, 0L, 0L, 0L, (b1.o2) null, aVar9.i(), aVar9.i(), aVar9.i(), 0L, 0L, 0L, 0L, 0L, iconForeground10, iconForeground11, iconForeground12, 0L, 0L, 0L, 0L, 0L, inputPlaceholder7, inputPlaceholder8, jI17, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
            if ((i6 & 57344) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            objN4 = mVarA2.N();
            if (z5) {
                objN4 = new Function1() { // from class: mj0.u2
                    public final Object invoke(Object obj) {
                        return y2.i(function1, (String) obj);
                    }
                };
                mVarA2.G(objN4);
            } else {
                objN4 = new Function1() { // from class: mj0.u2
                    public final Object invoke(Object obj) {
                        return y2.i(function1, (String) obj);
                    }
                };
                mVarA2.G(objN4);
            }
            mVar2 = mVarA2;
            Function2<? super n1.m, ? super Integer, Unit> function10 = function6;
            uf.d(str, (Function1) objN4, eVarC4, z9, false, g3VarC4, (Function2) null, v1.v.e(-1212536635, true, new Function2() { // from class: mj0.v2
                public final Object invoke(Object obj, Object obj2) {
                    return y2.j(z9, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), (Function2) null, function10, (Function2) null, (Function2) null, (Function2) null, false, (o3.e1) null, (p0.n2) null, (p0.m2) null, false, 6, 1, (f0.m) null, (androidx.compose.ui.graphics.x1) null, nfVarH4, mVar2, i19 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z9;
            function5 = function10;
            eVar2 = eVar7;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar2 = eVar;
            z4 = z2;
            function5 = function4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mj0.w2
                public final Object invoke(Object obj, Object obj2) {
                    return y2.k(eVar2, z4, str, list, function1, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n1.v0 g(ViewTreeObserver viewTreeObserver, final androidx.compose.foundation.w2 w2Var, final kotlinx.coroutines.p0 p0Var, n1.w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: mj0.x2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                y2.h(w2Var, p0Var);
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new c(viewTreeObserver, onGlobalLayoutListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(androidx.compose.foundation.w2 w2Var, kotlinx.coroutines.p0 p0Var) {
        if (w2Var.getCanScrollForward()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(w2Var, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(boolean z, n1.m mVar, int i) {
        androidx.compose.ui.e eVarC;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1212536635, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField.<anonymous>.<anonymous> (RichInputField.kt:108)");
            }
            String strA = e3.h.a(ui0.h.N, mVar, 0);
            androidx.compose.ui.e eVar = androidx.compose.ui.e.a;
            if (z) {
                mVar.s(-2003410891);
                mVar.q();
                eVarC = eVar;
            } else {
                mVar.s(-2003715063);
                eVarC = wi0.b.c(eVar, zj0.k.j(z7.a, mVar, z7.b).getLoading().getInputTextPlaceholder(), o0.h.d(zj0.a.d.a.a()), null, null, 0, 0.0f, 0, 124, null);
                mVar.q();
            }
            jg.j(strA, eVar.then(eVarC), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262140);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.e eVar, boolean z, String str, List list, Function1 function1, Function1 function2, Function2 function3, int i, int i2, n1.m mVar, int i3) {
        f(eVar, z, str, list, function1, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
