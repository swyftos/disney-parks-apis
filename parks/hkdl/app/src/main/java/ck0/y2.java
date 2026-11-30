package ck0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.he;
import g1.ke;
import g1.oe;
import g1.u7;
import g3.z2;
import java.util.List;
import k1.d3;
import k1.q3;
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
import o0.i3;
import p003zj0.Attachment;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isEnabled", "", "text", "", "Lzj0/i;", "attachments", "Lkotlin/Function1;", "", "onValueChange", "", "onIndexRemoved", "Lkotlin/Function0;", "trailingIcon", "f", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRichInputField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichInputField.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/RichInputFieldKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,219:1\n607#2:220\n604#2,6:221\n1282#3,3:227\n1285#3,3:231\n1282#3,6:235\n1282#3,6:241\n1282#3,6:281\n605#4:230\n75#5:234\n87#6,6:247\n94#6:290\n80#7,6:253\n87#7,3:268\n90#7,2:277\n94#7:289\n391#8,9:259\n400#8:279\n401#8,2:287\n4360#9,6:271\n1#10:280\n66#11,5:291\n*S KotlinDebug\n*F\n+ 1 RichInputField.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/RichInputFieldKt\n*L\n53#1:220\n53#1:221,6\n53#1:227,3\n53#1:231,3\n59#1:235,6\n74#1:241,6\n103#1:281,6\n53#1:230\n55#1:234\n81#1:247,6\n81#1:290\n81#1:253,6\n81#1:268,3\n81#1:277,2\n81#1:289\n81#1:259,9\n81#1:279\n81#1:287,2\n81#1:271,6\n68#1:291,5\n*E\n"})
public final class y2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputFieldKt$RichInputField$1$1$listener$1$1", f = "RichInputField.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ androidx.compose.foundation.v2 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.v2 v2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = v2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.v2 v2Var = this.k;
                int iM = v2Var.m();
                this.j = 1;
                if (v2Var.o(iM, this) == coroutine_suspended) {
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
        int j;
        final /* synthetic */ androidx.compose.foundation.v2 k;
        final /* synthetic */ kotlinx.coroutines.p0 l;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputFieldKt$RichInputField$2$1$1", f = "RichInputField.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ androidx.compose.foundation.v2 k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.foundation.v2 v2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = v2Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.v2 v2Var = this.k;
                    int iM = v2Var.m();
                    this.j = 1;
                    if (v2Var.o(iM, this) == coroutine_suspended) {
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
        b(androidx.compose.foundation.v2 v2Var, kotlinx.coroutines.p0 p0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = v2Var;
            this.l = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.k.getCanScrollForward()) {
                kotlinx.coroutines.i.d(this.l, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(this.k, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ck0/y2$c", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 RichInputField.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/RichInputFieldKt\n*L\n1#1,69:1\n69#2,2:70\n*E\n"})
    public static final class c implements k1.m0 {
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
    public static final void f(Modifier modifier, boolean z, final String str, final List<Attachment> list, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i5;
        boolean z3;
        Composer composer2;
        final Modifier modifier2;
        final boolean z4;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        d3 d3VarF;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function6;
        final androidx.compose.foundation.v2 v2VarD;
        Object objO;
        Composer.a aVar;
        final kotlinx.coroutines.p0 p0Var;
        final ViewTreeObserver viewTreeObserver;
        boolean zChanged;
        Object objO2;
        boolean zChanged2;
        Object objO3;
        long jH;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        List<Attachment> list2;
        int i6;
        boolean z5;
        Object objO4;
        int i7;
        int i8;
        int i9;
        int i10;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(list, "attachments");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Intrinsics.checkNotNullParameter(function2, "onIndexRemoved");
        Composer composerD = composer.D(943166100);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerD.changed(str)) {
                    i10 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                } else {
                    i10 = 128;
                }
                i3 |= i10;
            }
            if ((i & 3072) == 0) {
                if (composerD.R(list)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i & 24576) == 0) {
                if (composerD.R(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (composerD.R(function2)) {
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
                    if (composerD.R(function4)) {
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
                if (composerD.g(z3, i3 & 1)) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i12 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
                    }
                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    viewTreeObserver = ((View) composerD.p(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
                    zChanged = composerD.changed(v2VarD) | composerD.R(p0Var) | composerD.R(viewTreeObserver);
                    objO2 = composerD.O();
                    if (zChanged || objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: ck0.t2
                            public final Object invoke(Object obj) {
                                return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    k1.q0.c(viewTreeObserver, (Function1) objO2, composerD, 0);
                    zChanged2 = composerD.changed(v2VarD) | composerD.R(p0Var);
                    objO3 = composerD.O();
                    if (zChanged2 || objO3 == aVar.a()) {
                        objO3 = new b(v2VarD, p0Var, null);
                        composerD.I(objO3);
                    }
                    int i13 = (i3 >> 6) & 14;
                    k1.q0.g(str, (Function2) objO3, composerD, i13);
                    if (z2) {
                        composerD.v(144561917);
                        jH = pk0.k.j(u7.a, composerD, u7.b).getCommon().getInputText();
                        composerD.t();
                    } else {
                        composerD.v(144562591);
                        composerD.t();
                        jH = androidx.compose.ui.graphics.i0.b.h();
                    }
                    long j = jH;
                    Modifier modifierH = g3.h(modifier3, 0.0f, 1, (Object) null);
                    float fA = pk0.a.f.a.a();
                    u7 u7Var = u7.a;
                    int i14 = u7.b;
                    long inputBorder = pk0.k.j(u7Var, composerD, i14).getCommon().getInputBorder();
                    pk0.a.d dVar = pk0.a.d.a;
                    Modifier modifierI = androidx.compose.foundation.k2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(modifierH, fA, inputBorder, n0.h.d(dVar.a())), pk0.k.j(u7Var, composerD, i14).getCommon().getInputBackground(), n0.h.d(dVar.a())), v2VarD, false, (c0.w0) null, false, 14, (Object) null);
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.h(), y1.e.a.k(), composerD, 54);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierI);
                    w2.g.a aVar2 = w2.g.y0;
                    function0A = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    if (list.isEmpty()) {
                        list2 = null;
                    } else {
                        list2 = list;
                    }
                    if (list2 == null) {
                        composerD.v(1007878397);
                    } else {
                        composerD.v(1007878398);
                        s2.o(list, function2, composerD, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                        Unit unit = Unit.INSTANCE;
                    }
                    composerD.t();
                    Modifier modifierC = i2.r.c(g3.h(Modifier.a, 0.0f, 1, (Object) null), composerD, 6);
                    z2 z2VarC = z2.c(u7Var.e(composerD, i14).a(), j, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null);
                    ke keVar = ke.a;
                    androidx.compose.ui.graphics.i0.a aVar3 = androidx.compose.ui.graphics.i0.b;
                    long jH2 = aVar3.h();
                    long jH3 = aVar3.h();
                    long jH4 = aVar3.h();
                    long inputPlaceholder = pk0.k.j(u7Var, composerD, i14).getCommon().getInputPlaceholder();
                    long inputPlaceholder2 = pk0.k.j(u7Var, composerD, i14).getCommon().getInputPlaceholder();
                    long jH5 = aVar3.h();
                    long iconForeground = pk0.k.j(u7Var, composerD, i14).getCommon().getIconForeground();
                    long iconForeground2 = pk0.k.j(u7Var, composerD, i14).getCommon().getIconForeground();
                    long iconForeground3 = pk0.k.j(u7Var, composerD, i14).getCommon().getIconForeground();
                    i6 = i3;
                    final boolean z6 = z2;
                    Modifier modifier4 = modifier3;
                    he heVarH = keVar.h(0L, 0L, 0L, 0L, jH2, jH3, jH4, 0L, 0L, 0L, (a1.o2) null, aVar3.h(), aVar3.h(), aVar3.h(), 0L, 0L, 0L, 0L, 0L, iconForeground, iconForeground2, iconForeground3, 0L, 0L, 0L, 0L, 0L, inputPlaceholder, inputPlaceholder2, jH5, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
                    if ((i6 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = composerD.O();
                    if (z5 || objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: ck0.u2
                            public final Object invoke(Object obj) {
                                return y2.i(function1, (String) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function7 = function6;
                    oe.d(str, (Function1) objO4, modifierC, z6, false, z2VarC, (Function2) null, s1.v.e(-1212536635, true, new Function2() { // from class: ck0.v2
                        public final Object invoke(Object obj, Object obj2) {
                            return y2.j(z6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), (Function2) null, function7, (Function2) null, (Function2) null, (Function2) null, false, (l3.e1) null, (o0.n2) null, (o0.m2) null, false, 6, 1, (e0.m) null, (androidx.compose.ui.graphics.x1) null, heVarH, composer2, i13 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z6;
                    function5 = function7;
                    modifier2 = modifier4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    z4 = z2;
                    function5 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ck0.w2
                        public final Object invoke(Object obj, Object obj2) {
                            return y2.k(modifier2, z4, str, list, function1, function2, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z3, i3 & 1)) {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i12 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
                }
                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                viewTreeObserver = ((View) composerD.p(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
                zChanged = composerD.changed(v2VarD) | composerD.R(p0Var) | composerD.R(viewTreeObserver);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: ck0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: ck0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                k1.q0.c(viewTreeObserver, (Function1) objO2, composerD, 0);
                zChanged2 = composerD.changed(v2VarD) | composerD.R(p0Var);
                objO3 = composerD.O();
                if (zChanged2) {
                    objO3 = new b(v2VarD, p0Var, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new b(v2VarD, p0Var, null);
                    composerD.I(objO3);
                }
                int i15 = (i3 >> 6) & 14;
                k1.q0.g(str, (Function2) objO3, composerD, i15);
                if (z2) {
                    composerD.v(144561917);
                    jH = pk0.k.j(u7.a, composerD, u7.b).getCommon().getInputText();
                    composerD.t();
                } else {
                    composerD.v(144562591);
                    composerD.t();
                    jH = androidx.compose.ui.graphics.i0.b.h();
                }
                long j2 = jH;
                Modifier modifierH2 = g3.h(modifier3, 0.0f, 1, (Object) null);
                float fA2 = pk0.a.f.a.a();
                u7 u7Var2 = u7.a;
                int i16 = u7.b;
                long inputBorder2 = pk0.k.j(u7Var2, composerD, i16).getCommon().getInputBorder();
                pk0.a.d dVar2 = pk0.a.d.a;
                Modifier modifierI2 = androidx.compose.foundation.k2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(modifierH2, fA2, inputBorder2, n0.h.d(dVar2.a())), pk0.k.j(u7Var2, composerD, i16).getCommon().getInputBackground(), n0.h.d(dVar2.a())), v2VarD, false, (c0.w0) null, false, 14, (Object) null);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.h(), y1.e.a.k(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierI2);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar4.e());
                q3.b(composerA, c0VarI2, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar4.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                if (list.isEmpty()) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    composerD.v(1007878397);
                } else {
                    composerD.v(1007878398);
                    s2.o(list, function2, composerD, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                    Unit unit2 = Unit.INSTANCE;
                }
                composerD.t();
                Modifier modifierC2 = i2.r.c(g3.h(Modifier.a, 0.0f, 1, (Object) null), composerD, 6);
                z2 z2VarC2 = z2.c(u7Var2.e(composerD, i16).a(), j2, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null);
                ke keVar2 = ke.a;
                androidx.compose.ui.graphics.i0.a aVar5 = androidx.compose.ui.graphics.i0.b;
                long jH6 = aVar5.h();
                long jH7 = aVar5.h();
                long jH8 = aVar5.h();
                long inputPlaceholder3 = pk0.k.j(u7Var2, composerD, i16).getCommon().getInputPlaceholder();
                long inputPlaceholder4 = pk0.k.j(u7Var2, composerD, i16).getCommon().getInputPlaceholder();
                long jH9 = aVar5.h();
                long iconForeground4 = pk0.k.j(u7Var2, composerD, i16).getCommon().getIconForeground();
                long iconForeground5 = pk0.k.j(u7Var2, composerD, i16).getCommon().getIconForeground();
                long iconForeground6 = pk0.k.j(u7Var2, composerD, i16).getCommon().getIconForeground();
                i6 = i3;
                final boolean z7 = z2;
                Modifier modifier5 = modifier3;
                he heVarH2 = keVar2.h(0L, 0L, 0L, 0L, jH6, jH7, jH8, 0L, 0L, 0L, (a1.o2) null, aVar5.h(), aVar5.h(), aVar5.h(), 0L, 0L, 0L, 0L, 0L, iconForeground4, iconForeground5, iconForeground6, 0L, 0L, 0L, 0L, 0L, inputPlaceholder3, inputPlaceholder4, jH9, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
                if ((i6 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = composerD.O();
                if (z5) {
                    objO4 = new Function1() { // from class: ck0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: ck0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function8 = function6;
                oe.d(str, (Function1) objO4, modifierC2, z7, false, z2VarC2, (Function2) null, s1.v.e(-1212536635, true, new Function2() { // from class: ck0.v2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.j(z7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), (Function2) null, function8, (Function2) null, (Function2) null, (Function2) null, false, (l3.e1) null, (o0.n2) null, (o0.m2) null, false, 6, 1, (e0.m) null, (androidx.compose.ui.graphics.x1) null, heVarH2, composer2, i15 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z7;
                function5 = function8;
                modifier2 = modifier5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                z4 = z2;
                function5 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.w2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.k(modifier2, z4, str, list, function1, function2, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & 384) == 0) {
            if (composerD.changed(str)) {
                i10 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            } else {
                i10 = 128;
            }
            i3 |= i10;
        }
        if ((i & 3072) == 0) {
            if (composerD.R(list)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i & 24576) == 0) {
            if (composerD.R(function1)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((196608 & i) == 0) {
            if (composerD.R(function2)) {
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
                if (composerD.R(function4)) {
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
            if (composerD.g(z3, i3 & 1)) {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i12 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
                }
                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                viewTreeObserver = ((View) composerD.p(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
                zChanged = composerD.changed(v2VarD) | composerD.R(p0Var) | composerD.R(viewTreeObserver);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: ck0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: ck0.t2
                        public final Object invoke(Object obj) {
                            return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                k1.q0.c(viewTreeObserver, (Function1) objO2, composerD, 0);
                zChanged2 = composerD.changed(v2VarD) | composerD.R(p0Var);
                objO3 = composerD.O();
                if (zChanged2) {
                    objO3 = new b(v2VarD, p0Var, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new b(v2VarD, p0Var, null);
                    composerD.I(objO3);
                }
                int i17 = (i3 >> 6) & 14;
                k1.q0.g(str, (Function2) objO3, composerD, i17);
                if (z2) {
                    composerD.v(144561917);
                    jH = pk0.k.j(u7.a, composerD, u7.b).getCommon().getInputText();
                    composerD.t();
                } else {
                    composerD.v(144562591);
                    composerD.t();
                    jH = androidx.compose.ui.graphics.i0.b.h();
                }
                long j3 = jH;
                Modifier modifierH3 = g3.h(modifier3, 0.0f, 1, (Object) null);
                float fA3 = pk0.a.f.a.a();
                u7 u7Var3 = u7.a;
                int i18 = u7.b;
                long inputBorder3 = pk0.k.j(u7Var3, composerD, i18).getCommon().getInputBorder();
                pk0.a.d dVar3 = pk0.a.d.a;
                Modifier modifierI3 = androidx.compose.foundation.k2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(modifierH3, fA3, inputBorder3, n0.h.d(dVar3.a())), pk0.k.j(u7Var3, composerD, i18).getCommon().getInputBackground(), n0.h.d(dVar3.a())), v2VarD, false, (c0.w0) null, false, 14, (Object) null);
                u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.h(), y1.e.a.k(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierI3);
                w2.g.a aVar6 = w2.g.y0;
                function0A = aVar6.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA3, aVar6.e());
                q3.b(composerA, c0VarI3, aVar6.g());
                function2B = aVar6.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar6.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                if (list.isEmpty()) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    composerD.v(1007878397);
                } else {
                    composerD.v(1007878398);
                    s2.o(list, function2, composerD, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                    Unit unit3 = Unit.INSTANCE;
                }
                composerD.t();
                Modifier modifierC3 = i2.r.c(g3.h(Modifier.a, 0.0f, 1, (Object) null), composerD, 6);
                z2 z2VarC3 = z2.c(u7Var3.e(composerD, i18).a(), j3, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null);
                ke keVar3 = ke.a;
                androidx.compose.ui.graphics.i0.a aVar7 = androidx.compose.ui.graphics.i0.b;
                long jH10 = aVar7.h();
                long jH11 = aVar7.h();
                long jH12 = aVar7.h();
                long inputPlaceholder5 = pk0.k.j(u7Var3, composerD, i18).getCommon().getInputPlaceholder();
                long inputPlaceholder6 = pk0.k.j(u7Var3, composerD, i18).getCommon().getInputPlaceholder();
                long jH13 = aVar7.h();
                long iconForeground7 = pk0.k.j(u7Var3, composerD, i18).getCommon().getIconForeground();
                long iconForeground8 = pk0.k.j(u7Var3, composerD, i18).getCommon().getIconForeground();
                long iconForeground9 = pk0.k.j(u7Var3, composerD, i18).getCommon().getIconForeground();
                i6 = i3;
                final boolean z8 = z2;
                Modifier modifier6 = modifier3;
                he heVarH3 = keVar3.h(0L, 0L, 0L, 0L, jH10, jH11, jH12, 0L, 0L, 0L, (a1.o2) null, aVar7.h(), aVar7.h(), aVar7.h(), 0L, 0L, 0L, 0L, 0L, iconForeground7, iconForeground8, iconForeground9, 0L, 0L, 0L, 0L, 0L, inputPlaceholder5, inputPlaceholder6, jH13, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
                if ((i6 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = composerD.O();
                if (z5) {
                    objO4 = new Function1() { // from class: ck0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: ck0.u2
                        public final Object invoke(Object obj) {
                            return y2.i(function1, (String) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function9 = function6;
                oe.d(str, (Function1) objO4, modifierC3, z8, false, z2VarC3, (Function2) null, s1.v.e(-1212536635, true, new Function2() { // from class: ck0.v2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.j(z8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), (Function2) null, function9, (Function2) null, (Function2) null, (Function2) null, false, (l3.e1) null, (o0.n2) null, (o0.m2) null, false, 6, 1, (e0.m) null, (androidx.compose.ui.graphics.x1) null, heVarH3, composer2, i17 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z8;
                function5 = function9;
                modifier2 = modifier6;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                z4 = z2;
                function5 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.w2
                    public final Object invoke(Object obj, Object obj2) {
                        return y2.k(modifier2, z4, str, list, function1, function2, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z3, i3 & 1)) {
            if (i11 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier;
            }
            if (i12 != 0) {
                z2 = true;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(943166100, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField (RichInputField.kt:50)");
            }
            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            p0Var = (kotlinx.coroutines.p0) objO;
            viewTreeObserver = ((View) composerD.p(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
            zChanged = composerD.changed(v2VarD) | composerD.R(p0Var) | composerD.R(viewTreeObserver);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function1() { // from class: ck0.t2
                    public final Object invoke(Object obj) {
                        return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: ck0.t2
                    public final Object invoke(Object obj) {
                        return y2.g(viewTreeObserver, v2VarD, p0Var, (k1.n0) obj);
                    }
                };
                composerD.I(objO2);
            }
            k1.q0.c(viewTreeObserver, (Function1) objO2, composerD, 0);
            zChanged2 = composerD.changed(v2VarD) | composerD.R(p0Var);
            objO3 = composerD.O();
            if (zChanged2) {
                objO3 = new b(v2VarD, p0Var, null);
                composerD.I(objO3);
            } else {
                objO3 = new b(v2VarD, p0Var, null);
                composerD.I(objO3);
            }
            int i19 = (i3 >> 6) & 14;
            k1.q0.g(str, (Function2) objO3, composerD, i19);
            if (z2) {
                composerD.v(144561917);
                jH = pk0.k.j(u7.a, composerD, u7.b).getCommon().getInputText();
                composerD.t();
            } else {
                composerD.v(144562591);
                composerD.t();
                jH = androidx.compose.ui.graphics.i0.b.h();
            }
            long j4 = jH;
            Modifier modifierH4 = g3.h(modifier3, 0.0f, 1, (Object) null);
            float fA4 = pk0.a.f.a.a();
            u7 u7Var4 = u7.a;
            int i110 = u7.b;
            long inputBorder4 = pk0.k.j(u7Var4, composerD, i110).getCommon().getInputBorder();
            pk0.a.d dVar4 = pk0.a.d.a;
            Modifier modifierI4 = androidx.compose.foundation.k2.i(androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(modifierH4, fA4, inputBorder4, n0.h.d(dVar4.a())), pk0.k.j(u7Var4, composerD, i110).getCommon().getInputBackground(), n0.h.d(dVar4.a())), v2VarD, false, (c0.w0) null, false, 14, (Object) null);
            u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.h(), y1.e.a.k(), composerD, 54);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierI4);
            w2.g.a aVar8 = w2.g.y0;
            function0A = aVar8.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA4, aVar8.e());
            q3.b(composerA, c0VarI4, aVar8.g());
            function2B = aVar8.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar8.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            if (list.isEmpty()) {
                list2 = list;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                composerD.v(1007878397);
            } else {
                composerD.v(1007878398);
                s2.o(list, function2, composerD, ((i3 >> 9) & 14) | ((i3 >> 12) & 112));
                Unit unit4 = Unit.INSTANCE;
            }
            composerD.t();
            Modifier modifierC4 = i2.r.c(g3.h(Modifier.a, 0.0f, 1, (Object) null), composerD, 6);
            z2 z2VarC4 = z2.c(u7Var4.e(composerD, i110).a(), j4, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null);
            ke keVar4 = ke.a;
            androidx.compose.ui.graphics.i0.a aVar9 = androidx.compose.ui.graphics.i0.b;
            long jH14 = aVar9.h();
            long jH15 = aVar9.h();
            long jH16 = aVar9.h();
            long inputPlaceholder7 = pk0.k.j(u7Var4, composerD, i110).getCommon().getInputPlaceholder();
            long inputPlaceholder8 = pk0.k.j(u7Var4, composerD, i110).getCommon().getInputPlaceholder();
            long jH17 = aVar9.h();
            long iconForeground10 = pk0.k.j(u7Var4, composerD, i110).getCommon().getIconForeground();
            long iconForeground11 = pk0.k.j(u7Var4, composerD, i110).getCommon().getIconForeground();
            long iconForeground12 = pk0.k.j(u7Var4, composerD, i110).getCommon().getIconForeground();
            i6 = i3;
            final boolean z9 = z2;
            Modifier modifier7 = modifier3;
            he heVarH4 = keVar4.h(0L, 0L, 0L, 0L, jH14, jH15, jH16, 0L, 0L, 0L, (a1.o2) null, aVar9.h(), aVar9.h(), aVar9.h(), 0L, 0L, 0L, 0L, 0L, iconForeground10, iconForeground11, iconForeground12, 0L, 0L, 0L, 0L, 0L, inputPlaceholder7, inputPlaceholder8, jH17, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 1794048, 3504, 805306368, 0, 3072, 1204275087, 4095);
            if ((i6 & 57344) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO4 = composerD.O();
            if (z5) {
                objO4 = new Function1() { // from class: ck0.u2
                    public final Object invoke(Object obj) {
                        return y2.i(function1, (String) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: ck0.u2
                    public final Object invoke(Object obj) {
                        return y2.i(function1, (String) obj);
                    }
                };
                composerD.I(objO4);
            }
            composer2 = composerD;
            Function2<? super Composer, ? super Integer, Unit> function10 = function6;
            oe.d(str, (Function1) objO4, modifierC4, z9, false, z2VarC4, (Function2) null, s1.v.e(-1212536635, true, new Function2() { // from class: ck0.v2
                public final Object invoke(Object obj, Object obj2) {
                    return y2.j(z9, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), (Function2) null, function10, (Function2) null, (Function2) null, (Function2) null, false, (l3.e1) null, (o0.n2) null, (o0.m2) null, false, 6, 1, (e0.m) null, (androidx.compose.ui.graphics.x1) null, heVarH4, composer2, i19 | 12582912 | ((i6 << 6) & 7168) | (1879048192 & (i6 << 9)), 918552576, 0, 3276112);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z4 = z9;
            function5 = function10;
            modifier2 = modifier7;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            z4 = z2;
            function5 = function4;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.w2
                public final Object invoke(Object obj, Object obj2) {
                    return y2.k(modifier2, z4, str, list, function1, function2, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.m0 g(ViewTreeObserver viewTreeObserver, final androidx.compose.foundation.v2 v2Var, final kotlinx.coroutines.p0 p0Var, k1.n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ck0.x2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                y2.h(v2Var, p0Var);
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new c(viewTreeObserver, onGlobalLayoutListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(androidx.compose.foundation.v2 v2Var, kotlinx.coroutines.p0 p0Var) {
        if (v2Var.getCanScrollForward()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(v2Var, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(boolean z, Composer composer, int i) {
        Modifier modifierC;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1212536635, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.RichInputField.<anonymous>.<anonymous> (RichInputField.kt:108)");
            }
            String strA = b3.h.a(kj0.h.N, composer, 0);
            Modifier modifier = Modifier.a;
            if (z) {
                composer.v(-2003410891);
                composer.t();
                modifierC = modifier;
            } else {
                composer.v(-2003715063);
                modifierC = mj0.b.c(modifier, pk0.k.j(u7.a, composer, u7.b).getLoading().getInputTextPlaceholder(), n0.h.d(pk0.a.d.a.a()), null, null, 0, 0.0f, 0, 124, null);
                composer.t();
            }
            af.g(strA, modifier.then(modifierC), 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262140);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Modifier modifier, boolean z, String str, List list, Function1 function1, Function1 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        f(modifier, z, str, list, function1, function2, function3, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
