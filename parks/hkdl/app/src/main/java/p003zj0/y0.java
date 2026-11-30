package p003zj0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.twobigears.audio360.AudioEngine;
import com.venuenext.vncoredata.data.Device;
import d3.d0;
import d3.f0;
import d3.u;
import g1.pd;
import g1.u7;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.n3;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import s1.v;
import u3.h;
import y.t;
import z.b;
import z.e;
import z.e0;
import z.k;
import z.l;
import z.r;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a{\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a_\u0010&\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*\u001a0\u0010.\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\t0+¢\u0006\u0002\b-H\u0003¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\rH\u0001¢\u0006\u0004\b2\u00103¨\u00066²\u0006\f\u00104\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isLocal", "", "entryId", "Lzj0/w;", "colors", "Lkotlin/Function0;", "", "leadingContent", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Lu3/h;", "contentSpacedBy", "useIntrinsicSize", "Landroidx/compose/ui/graphics/x1;", "shape", "content", "h", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lzj0/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/r2;FZLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "start", "top", "end", "bottom", "x", "(FFFF)Landroidx/compose/foundation/layout/r2;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "containerOutlineHighlightColor", "v", "(JJJLandroidx/compose/runtime/Composer;II)Lzj0/w;", "disabledContainerColor", "disabledContentColor", "containerOutlineColor", "containerLeadingColor", "containerLeadingOutlineColor", "u", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Lzj0/w;", "Ln0/g;", "w", "(Z)Ln0/g;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "Lkotlin/ExtensionFunctionType;", "r", "(ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "width", "height", "i", "(ZFFLandroidx/compose/runtime/Composer;I)V", "highlight", "initialBorderSize", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageBubble.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageBubble.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/MessageBubbleKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,313:1\n75#2:314\n1282#3,6:315\n1282#3,6:321\n1282#3,6:366\n99#4,6:327\n106#4:363\n99#4,6:372\n106#4:450\n80#5,6:333\n87#5,3:348\n90#5,2:357\n94#5:362\n80#5,6:378\n87#5,3:393\n90#5,2:402\n80#5,6:416\n87#5,3:431\n90#5,2:440\n94#5:445\n94#5:449\n391#6,9:339\n400#6,3:359\n391#6,9:384\n400#6:404\n391#6,9:422\n400#6,3:442\n401#6,2:447\n4360#7,6:351\n4360#7,6:396\n4360#7,6:434\n85#8:364\n85#8:365\n1#9:405\n70#10:406\n67#10,9:407\n77#10:446\n*S KotlinDebug\n*F\n+ 1 MessageBubble.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/MessageBubbleKt\n*L\n59#1:314\n63#1:315,6\n102#1:321,6\n79#1:366,6\n185#1:327,6\n185#1:363\n88#1:372,6\n88#1:450\n185#1:333,6\n185#1:348,3\n185#1:357,2\n185#1:362\n88#1:378,6\n88#1:393,3\n88#1:402,2\n95#1:416,6\n95#1:431,3\n95#1:440,2\n95#1:445\n88#1:449\n185#1:339,9\n185#1:359,3\n88#1:384,9\n88#1:404\n95#1:422,9\n95#1:442,3\n88#1:447,2\n185#1:351,6\n88#1:396,6\n95#1:434,6\n60#1:364\n65#1:365\n95#1:406\n95#1:407,9\n95#1:446\n*E\n"})
public final class y0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubbleKt$MessageBubble$2$1", f = "MessageBubble.kt", i = {}, l = {104, 105}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ b<i0, r> k;
        final /* synthetic */ BubbleColors l;
        final /* synthetic */ EntryFocusState m;
        final /* synthetic */ n3<Boolean> n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<i0, r> bVar, BubbleColors bubbleColors, EntryFocusState entryFocusState, n3<Boolean> n3Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = bVar;
            this.l = bubbleColors;
            this.m = entryFocusState;
            this.n = n3Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, this.n, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (z.b.f(r4, r5, r6, (java.lang.Object) null, (kotlin.jvm.functions.Function1) null, r9, 12, (java.lang.Object) null) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (y0.l(this.n)) {
                    this.j = 1;
                    if (z0.b(2000L, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                aVar = this;
            }
            aVar.m.i(true);
            return Unit.INSTANCE;
            b<i0, r> bVar = this.k;
            i0 i0VarL = i0.l(this.l.getContainerOutlineColor());
            u2 u2VarL = l.l(3000, 0, (e0) null, 6, (Object) null);
            this.j = 2;
            aVar = this;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0165  */
    /* JADX WARN: Code duplicated, block: B:124:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x016e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0194  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:145:0x0203  */
    /* JADX WARN: Code duplicated, block: B:148:0x0215  */
    /* JADX WARN: Code duplicated, block: B:151:0x023e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0246  */
    /* JADX WARN: Code duplicated, block: B:155:0x024c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0251  */
    /* JADX WARN: Code duplicated, block: B:160:0x0276  */
    /* JADX WARN: Code duplicated, block: B:161:0x027d  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:166:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:177:0x031c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0327  */
    /* JADX WARN: Code duplicated, block: B:182:0x033b  */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public static final void h(Modifier modifier, final boolean z, final String str, BubbleColors bubbleColors, Function2<? super Composer, ? super Integer, Unit> function2, r2 r2Var, float f, boolean z2, x1 x1Var, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        BubbleColors bubbleColors2;
        r2 r2Var2;
        int i4;
        float f2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        boolean z5;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        final float f3;
        final Modifier modifier3;
        final BubbleColors bubbleColors3;
        final boolean z6;
        final r2 r2Var3;
        final x1 x1Var2;
        d3 d3VarF;
        Function2<? super Composer, ? super Integer, Unit> function5;
        r2 r2VarY;
        float fA;
        final Modifier modifier4;
        final BubbleColors bubbleColors4;
        final boolean z7;
        Function2<? super Composer, ? super Integer, Unit> function6;
        float f4;
        x1 x1VarW;
        int i8;
        r2 r2Var4;
        boolean z8;
        BubbleColors bubbleColorsU;
        EntryFocusState entryFocusState;
        n3<Boolean> n3VarE;
        boolean zW;
        Object objO;
        long containerOutlineColor;
        final b bVar;
        float fA2;
        boolean zChanged;
        Object objO2;
        int i9;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerD = composer.D(773746720);
        int i10 = i2 & 1;
        if (i10 != 0) {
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
            i3 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bubbleColors2 = bubbleColors;
                int i11 = composerD.changed(bubbleColors2) ? 2048 : 1024;
                i3 |= i11;
            } else {
                bubbleColors2 = bubbleColors;
            }
            i3 |= i11;
        } else {
            bubbleColors2 = bubbleColors;
        }
        int i12 = i2 & 16;
        if (i12 == 0) {
            if ((i & 24576) == 0) {
                i3 |= composerD.R(function2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    r2Var2 = r2Var;
                    int i13 = composerD.changed(r2Var2) ? 131072 : 65536;
                    i3 |= i13;
                } else {
                    r2Var2 = r2Var;
                }
                i3 |= i13;
            } else {
                r2Var2 = r2Var;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    f2 = f;
                    if (composerD.x(f2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    i3 |= 12582912;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i & 12582912) == 0) {
                        if (composerD.w(z3)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                        i3 |= i7;
                    }
                }
                if ((i & 100663296) != 0) {
                    i3 |= ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(x1Var)) ? 33554432 : 67108864;
                }
                if ((i & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                z4 = true;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerD.g(z5, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i10 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if ((i2 & 8) != 0) {
                            if (z) {
                                composerD.v(541260119);
                                z8 = true;
                                bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                                composerD = composerD;
                            } else {
                                z8 = true;
                                composerD.v(541261046);
                                bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                                composerD = composerD;
                            }
                            composerD.t();
                            i3 &= -7169;
                            BubbleColors bubbleColors5 = bubbleColorsU;
                            z4 = z8;
                            bubbleColors2 = bubbleColors5;
                        } else {
                            i6 = i6;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if ((i2 & 32) != 0) {
                            r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i3 &= -458753;
                        } else {
                            r2VarY = r2Var;
                        }
                        if (i4 != 0) {
                            fA = pk0.a.a.a();
                        } else {
                            fA = f;
                        }
                        if (i6 != 0) {
                            z3 = z4;
                        }
                        if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            z7 = z3;
                            function6 = function5;
                            x1VarW = w(z);
                            modifier4 = modifier2;
                            i8 = i3 & (-234881025);
                            bubbleColors4 = bubbleColors2;
                            r2Var4 = r2VarY;
                            f4 = fA;
                        } else {
                            modifier4 = modifier2;
                            bubbleColors4 = bubbleColors2;
                            z7 = z3;
                            function6 = function5;
                            f4 = fA;
                            x1VarW = x1Var;
                            i8 = i3;
                            r2Var4 = r2VarY;
                        }
                    } else {
                        composerD.r();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            i3 &= -234881025;
                        }
                        r2 r2Var5 = r2Var2;
                        i8 = i3;
                        r2Var4 = r2Var5;
                        function6 = function2;
                        modifier4 = modifier2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        f4 = f2;
                        x1VarW = x1Var;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
                    }
                    entryFocusState = (EntryFocusState) composerD.p(g2.c());
                    n3VarE = entryFocusState.e(str, composerD, (i8 >> 6) & 14);
                    zW = composerD.w(l(n3VarE));
                    objO = composerD.O();
                    if (zW || objO == Composer.a.a()) {
                        if (l(n3VarE)) {
                            containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                        } else {
                            containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                        }
                        objO = t.a(containerOutlineColor);
                        composerD.I(objO);
                    }
                    bVar = (b) objO;
                    final Function2<? super Composer, ? super Integer, Unit> function7 = function6;
                    if (i0.r(((i0) bVar.m()).z(), bubbleColors4.getContainerOutlineHighlightColor())) {
                        fA2 = pk0.a.f.a.b();
                    } else {
                        fA2 = pk0.a.f.a.a();
                    }
                    int i14 = i8;
                    final n3 n3VarD = e.d(fA2, (k) null, "highlightAnimation", (Function1) null, composerD, 384, 10);
                    final float f5 = f4;
                    final x1 x1Var3 = x1VarW;
                    final r2 r2Var6 = r2Var4;
                    r(z, v.e(-1654933808, true, new Function3() { // from class: zj0.u0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return y0.n(modifier4, bubbleColors4, bVar, x1Var3, n3VarD, z7, f5, function7, r2Var6, function3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i14 >> 3) & 14) | 48);
                    Boolean boolValueOf = Boolean.valueOf(l(n3VarE));
                    zChanged = ((((i14 & 7168) ^ 3072) <= 2048 && composerD.changed(bubbleColors4)) || (i14 & 3072) == 2048) | composerD.changed(n3VarE) | composerD.R(bVar) | composerD.R(entryFocusState);
                    objO2 = composerD.O();
                    if (zChanged || objO2 == Composer.a.a()) {
                        objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                        composerD.I(objO2);
                    }
                    q0.g(boolValueOf, (Function2) objO2, composerD, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    bubbleColors3 = bubbleColors4;
                    x1Var2 = x1Var3;
                    z6 = z7;
                    f3 = f5;
                    function4 = function7;
                    r2Var3 = r2Var6;
                } else {
                    composerD.r();
                    function4 = function2;
                    f3 = f;
                    modifier3 = modifier2;
                    bubbleColors3 = bubbleColors2;
                    z6 = z3;
                    r2Var3 = r2Var;
                    x1Var2 = x1Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: zj0.v0
                        public final Object invoke(Object obj, Object obj2) {
                            return y0.q(modifier3, z, str, bubbleColors3, function4, r2Var3, f3, z6, x1Var2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            f2 = f;
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i & 12582912) == 0) {
                    if (composerD.w(z3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(x1Var)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            z4 = true;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            composerD.v(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                            composerD = composerD;
                        } else {
                            z8 = true;
                            composerD.v(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                            composerD = composerD;
                        }
                        composerD.t();
                        i3 &= -7169;
                        BubbleColors bubbleColors6 = bubbleColorsU;
                        z4 = z8;
                        bubbleColors2 = bubbleColors6;
                    } else {
                        i6 = i6;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if ((i2 & 32) != 0) {
                        r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        r2VarY = r2Var;
                    }
                    if (i4 != 0) {
                        fA = pk0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        modifier4 = modifier2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        r2Var4 = r2VarY;
                        f4 = fA;
                    } else {
                        modifier4 = modifier2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        r2Var4 = r2VarY;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            composerD.v(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                            composerD = composerD;
                        } else {
                            z8 = true;
                            composerD.v(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                            composerD = composerD;
                        }
                        composerD.t();
                        i3 &= -7169;
                        BubbleColors bubbleColors7 = bubbleColorsU;
                        z4 = z8;
                        bubbleColors2 = bubbleColors7;
                    } else {
                        i6 = i6;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if ((i2 & 32) != 0) {
                        r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        r2VarY = r2Var;
                    }
                    if (i4 != 0) {
                        fA = pk0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        modifier4 = modifier2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        r2Var4 = r2VarY;
                        f4 = fA;
                    } else {
                        modifier4 = modifier2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        r2Var4 = r2VarY;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
                }
                entryFocusState = (EntryFocusState) composerD.p(g2.c());
                n3VarE = entryFocusState.e(str, composerD, (i8 >> 6) & 14);
                zW = composerD.w(l(n3VarE));
                objO = composerD.O();
                if (zW) {
                    if (l(n3VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objO = t.a(containerOutlineColor);
                    composerD.I(objO);
                } else {
                    if (l(n3VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objO = t.a(containerOutlineColor);
                    composerD.I(objO);
                }
                bVar = (b) objO;
                final Function2 function8 = function6;
                if (i0.r(((i0) bVar.m()).z(), bubbleColors4.getContainerOutlineHighlightColor())) {
                    fA2 = pk0.a.f.a.b();
                } else {
                    fA2 = pk0.a.f.a.a();
                }
                int i15 = i8;
                final n3 n3VarD2 = e.d(fA2, (k) null, "highlightAnimation", (Function1) null, composerD, 384, 10);
                final float f6 = f4;
                final x1 x1Var4 = x1VarW;
                final r2 r2Var7 = r2Var4;
                r(z, v.e(-1654933808, true, new Function3() { // from class: zj0.u0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return y0.n(modifier4, bubbleColors4, bVar, x1Var4, n3VarD2, z7, f6, function8, r2Var7, function3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i15 >> 3) & 14) | 48);
                Boolean boolValueOf2 = Boolean.valueOf(l(n3VarE));
                zChanged = ((((i15 & 7168) ^ 3072) <= 2048 && composerD.changed(bubbleColors4)) || (i15 & 3072) == 2048) | composerD.changed(n3VarE) | composerD.R(bVar) | composerD.R(entryFocusState);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                    composerD.I(objO2);
                } else {
                    objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                    composerD.I(objO2);
                }
                q0.g(boolValueOf2, (Function2) objO2, composerD, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                bubbleColors3 = bubbleColors4;
                x1Var2 = x1Var4;
                z6 = z7;
                f3 = f6;
                function4 = function8;
                r2Var3 = r2Var7;
            } else {
                composerD.r();
                function4 = function2;
                f3 = f;
                modifier3 = modifier2;
                bubbleColors3 = bubbleColors2;
                z6 = z3;
                r2Var3 = r2Var;
                x1Var2 = x1Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.q(modifier3, z, str, bubbleColors3, function4, r2Var3, f3, z6, x1Var2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                r2Var2 = r2Var;
                if (composerD.changed(r2Var2)) {
                }
                i3 |= i13;
            } else {
                r2Var2 = r2Var;
            }
            i3 |= i13;
        } else {
            r2Var2 = r2Var;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                f2 = f;
                if (composerD.x(f2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i & 12582912) == 0) {
                    if (composerD.w(z3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(x1Var)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            z4 = true;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            composerD.v(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                            composerD = composerD;
                        } else {
                            z8 = true;
                            composerD.v(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                            composerD = composerD;
                        }
                        composerD.t();
                        i3 &= -7169;
                        BubbleColors bubbleColors8 = bubbleColorsU;
                        z4 = z8;
                        bubbleColors2 = bubbleColors8;
                    } else {
                        i6 = i6;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if ((i2 & 32) != 0) {
                        r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        r2VarY = r2Var;
                    }
                    if (i4 != 0) {
                        fA = pk0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        modifier4 = modifier2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        r2Var4 = r2VarY;
                        f4 = fA;
                    } else {
                        modifier4 = modifier2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        r2Var4 = r2VarY;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            composerD.v(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                            composerD = composerD;
                        } else {
                            z8 = true;
                            composerD.v(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                            composerD = composerD;
                        }
                        composerD.t();
                        i3 &= -7169;
                        BubbleColors bubbleColors9 = bubbleColorsU;
                        z4 = z8;
                        bubbleColors2 = bubbleColors9;
                    } else {
                        i6 = i6;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if ((i2 & 32) != 0) {
                        r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        r2VarY = r2Var;
                    }
                    if (i4 != 0) {
                        fA = pk0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        modifier4 = modifier2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        r2Var4 = r2VarY;
                        f4 = fA;
                    } else {
                        modifier4 = modifier2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        r2Var4 = r2VarY;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
                }
                entryFocusState = (EntryFocusState) composerD.p(g2.c());
                n3VarE = entryFocusState.e(str, composerD, (i8 >> 6) & 14);
                zW = composerD.w(l(n3VarE));
                objO = composerD.O();
                if (zW) {
                    if (l(n3VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objO = t.a(containerOutlineColor);
                    composerD.I(objO);
                } else {
                    if (l(n3VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objO = t.a(containerOutlineColor);
                    composerD.I(objO);
                }
                bVar = (b) objO;
                final Function2 function9 = function6;
                if (i0.r(((i0) bVar.m()).z(), bubbleColors4.getContainerOutlineHighlightColor())) {
                    fA2 = pk0.a.f.a.b();
                } else {
                    fA2 = pk0.a.f.a.a();
                }
                int i16 = i8;
                final n3 n3VarD3 = e.d(fA2, (k) null, "highlightAnimation", (Function1) null, composerD, 384, 10);
                final float f7 = f4;
                final x1 x1Var5 = x1VarW;
                final r2 r2Var8 = r2Var4;
                r(z, v.e(-1654933808, true, new Function3() { // from class: zj0.u0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return y0.n(modifier4, bubbleColors4, bVar, x1Var5, n3VarD3, z7, f7, function9, r2Var8, function3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i16 >> 3) & 14) | 48);
                Boolean boolValueOf3 = Boolean.valueOf(l(n3VarE));
                zChanged = ((((i16 & 7168) ^ 3072) <= 2048 && composerD.changed(bubbleColors4)) || (i16 & 3072) == 2048) | composerD.changed(n3VarE) | composerD.R(bVar) | composerD.R(entryFocusState);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                    composerD.I(objO2);
                } else {
                    objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                    composerD.I(objO2);
                }
                q0.g(boolValueOf3, (Function2) objO2, composerD, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                bubbleColors3 = bubbleColors4;
                x1Var2 = x1Var5;
                z6 = z7;
                f3 = f7;
                function4 = function9;
                r2Var3 = r2Var8;
            } else {
                composerD.r();
                function4 = function2;
                f3 = f;
                modifier3 = modifier2;
                bubbleColors3 = bubbleColors2;
                z6 = z3;
                r2Var3 = r2Var;
                x1Var2 = x1Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.q(modifier3, z, str, bubbleColors3, function4, r2Var3, f3, z6, x1Var2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        f2 = f;
        i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i & 12582912) == 0) {
                if (composerD.w(z3)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
        }
        if ((i & 100663296) != 0) {
            i3 |= ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(x1Var)) ? 33554432 : 67108864;
        }
        if ((i & 805306368) == 0) {
            if (composerD.R(function3)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i3 |= i9;
        }
        z4 = true;
        if ((i3 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerD.g(z5, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i2 & 8) != 0) {
                    if (z) {
                        composerD.v(541260119);
                        z8 = true;
                        bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                        composerD = composerD;
                    } else {
                        z8 = true;
                        composerD.v(541261046);
                        bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                        composerD = composerD;
                    }
                    composerD.t();
                    i3 &= -7169;
                    BubbleColors bubbleColors10 = bubbleColorsU;
                    z4 = z8;
                    bubbleColors2 = bubbleColors10;
                } else {
                    i6 = i6;
                }
                if (i12 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if ((i2 & 32) != 0) {
                    r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i3 &= -458753;
                } else {
                    r2VarY = r2Var;
                }
                if (i4 != 0) {
                    fA = pk0.a.a.a();
                } else {
                    fA = f;
                }
                if (i6 != 0) {
                    z3 = z4;
                }
                if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    z7 = z3;
                    function6 = function5;
                    x1VarW = w(z);
                    modifier4 = modifier2;
                    i8 = i3 & (-234881025);
                    bubbleColors4 = bubbleColors2;
                    r2Var4 = r2VarY;
                    f4 = fA;
                } else {
                    modifier4 = modifier2;
                    bubbleColors4 = bubbleColors2;
                    z7 = z3;
                    function6 = function5;
                    f4 = fA;
                    x1VarW = x1Var;
                    i8 = i3;
                    r2Var4 = r2VarY;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i2 & 8) != 0) {
                    if (z) {
                        composerD.v(541260119);
                        z8 = true;
                        bubbleColorsU = v(0L, 0L, 0L, composerD, 0, 7);
                        composerD = composerD;
                    } else {
                        z8 = true;
                        composerD.v(541261046);
                        bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, Device.SystemSettings.BRIGHTNESS_MAX_VALUE);
                        composerD = composerD;
                    }
                    composerD.t();
                    i3 &= -7169;
                    BubbleColors bubbleColors11 = bubbleColorsU;
                    z4 = z8;
                    bubbleColors2 = bubbleColors11;
                } else {
                    i6 = i6;
                }
                if (i12 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if ((i2 & 32) != 0) {
                    r2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i3 &= -458753;
                } else {
                    r2VarY = r2Var;
                }
                if (i4 != 0) {
                    fA = pk0.a.a.a();
                } else {
                    fA = f;
                }
                if (i6 != 0) {
                    z3 = z4;
                }
                if ((i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    z7 = z3;
                    function6 = function5;
                    x1VarW = w(z);
                    modifier4 = modifier2;
                    i8 = i3 & (-234881025);
                    bubbleColors4 = bubbleColors2;
                    r2Var4 = r2VarY;
                    f4 = fA;
                } else {
                    modifier4 = modifier2;
                    bubbleColors4 = bubbleColors2;
                    z7 = z3;
                    function6 = function5;
                    f4 = fA;
                    x1VarW = x1Var;
                    i8 = i3;
                    r2Var4 = r2VarY;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
            }
            entryFocusState = (EntryFocusState) composerD.p(g2.c());
            n3VarE = entryFocusState.e(str, composerD, (i8 >> 6) & 14);
            zW = composerD.w(l(n3VarE));
            objO = composerD.O();
            if (zW) {
                if (l(n3VarE)) {
                    containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                } else {
                    containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                }
                objO = t.a(containerOutlineColor);
                composerD.I(objO);
            } else {
                if (l(n3VarE)) {
                    containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                } else {
                    containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                }
                objO = t.a(containerOutlineColor);
                composerD.I(objO);
            }
            bVar = (b) objO;
            final Function2 function10 = function6;
            if (i0.r(((i0) bVar.m()).z(), bubbleColors4.getContainerOutlineHighlightColor())) {
                fA2 = pk0.a.f.a.b();
            } else {
                fA2 = pk0.a.f.a.a();
            }
            int i17 = i8;
            final n3 n3VarD4 = e.d(fA2, (k) null, "highlightAnimation", (Function1) null, composerD, 384, 10);
            final float f8 = f4;
            final x1 x1Var6 = x1VarW;
            final r2 r2Var9 = r2Var4;
            r(z, v.e(-1654933808, true, new Function3() { // from class: zj0.u0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return y0.n(modifier4, bubbleColors4, bVar, x1Var6, n3VarD4, z7, f8, function10, r2Var9, function3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i17 >> 3) & 14) | 48);
            Boolean boolValueOf4 = Boolean.valueOf(l(n3VarE));
            zChanged = ((((i17 & 7168) ^ 3072) <= 2048 && composerD.changed(bubbleColors4)) || (i17 & 3072) == 2048) | composerD.changed(n3VarE) | composerD.R(bVar) | composerD.R(entryFocusState);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                composerD.I(objO2);
            } else {
                objO2 = new a(bVar, bubbleColors4, entryFocusState, n3VarE, null);
                composerD.I(objO2);
            }
            q0.g(boolValueOf4, (Function2) objO2, composerD, 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
            bubbleColors3 = bubbleColors4;
            x1Var2 = x1Var6;
            z6 = z7;
            f3 = f8;
            function4 = function10;
            r2Var3 = r2Var9;
        } else {
            composerD.r();
            function4 = function2;
            f3 = f;
            modifier3 = modifier2;
            bubbleColors3 = bubbleColors2;
            z6 = z3;
            r2Var3 = r2Var;
            x1Var2 = x1Var;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.v0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.q(modifier3, z, str, bubbleColors3, function4, r2Var3, f3, z6, x1Var2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void i(boolean z, float f, float f2, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final boolean z2;
        final float f3;
        final float f4;
        long receivedBubbleBackground;
        Composer composerD = composer.D(-1343112115);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.x(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.x(f2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(-1343112115, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubblePlaceholder (MessageBubble.kt:197)");
            }
            if (z) {
                composerD.v(2054419297);
                receivedBubbleBackground = pk0.k.j(u7.a, composerD, u7.b).getLoading().getSentBubbleBackground();
                composerD.t();
            } else {
                if (z) {
                    composerD.v(2054417276);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(2054421637);
                receivedBubbleBackground = pk0.k.j(u7.a, composerD, u7.b).getLoading().getReceivedBubbleBackground();
                composerD.t();
            }
            final long j = receivedBubbleBackground;
            z2 = z;
            f3 = f;
            f4 = f2;
            r(z2, v.e(730108829, true, new Function3() { // from class: zj0.r0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return y0.j(f3, f4, j, z2, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, (i2 & 14) | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            z2 = z;
            f3 = f;
            f4 = f2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.s0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.k(z2, f3, f4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(float f, float f2, long j, boolean z, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$MessageContainer");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(730108829, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubblePlaceholder.<anonymous> (MessageBubble.kt:204)");
            }
            p.b(mj0.b.c(g3.t(Modifier.a, f, f2), j, w(z), null, null, 0, 0.0f, 0, 124, null), composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(boolean z, float f, float f2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        i(z, f, f2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final float m(n3<h> n3Var) {
        return ((h) n3Var.getValue()).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Modifier modifier, BubbleColors bubbleColors, b bVar, x1 x1Var, n3 n3Var, final boolean z, final float f, final Function2 function2, final r2 r2Var, final Function2 function3, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$MessageContainer");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-1654933808, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble.<anonymous> (MessageBubble.kt:75)");
            }
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: zj0.w0
                    public final Object invoke(Object obj) {
                        return y0.o((f0) obj);
                    }
                };
                composer.I(objO);
            }
            pd.c(u.f(modifier, false, (Function1) objO, 1, (Object) null), x1Var, bubbleColors.getContainerColor(), bubbleColors.getContentColor(), 0.0f, 0.0f, androidx.compose.foundation.u.a(m(n3Var), ((i0) bVar.m()).z()), v.e(-35942059, true, new Function2() { // from class: zj0.x0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.p(z, f, function2, r2Var, function3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582912, 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d0.s0(f0Var, "MESSAGE_BUBBLE_SURFACE_TEST_TAG");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(boolean z, float f, Function2 function2, r2 r2Var, Function2 function3, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-35942059, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble.<anonymous>.<anonymous> (MessageBubble.kt:86)");
            }
            Modifier modifierA = z ? t1.a(Modifier.a, v1.Max) : Modifier.a;
            i.f fVarR = i.a.r(f);
            y1.e.a aVar = y1.e.a;
            u2.d0 d0VarB = b3.b(fVarR, aVar.i(), composer, 48);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierA);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            if (function2 == null) {
                composer.v(403086556);
            } else {
                composer.v(403086557);
                function2.invoke(composer, 0);
            }
            composer.t();
            Modifier modifierL = o2.l(Modifier.a, r2Var);
            u2.d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(g.b(composer, 0));
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = c.e(composer, modifierL);
            Function0 function0A2 = aVar2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarI, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            function3.invoke(composer, 0);
            composer.l();
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Modifier modifier, boolean z, String str, BubbleColors bubbleColors, Function2 function2, r2 r2Var, float f, boolean z2, x1 x1Var, Function2 function3, int i, int i2, Composer composer, int i3) {
        h(modifier, z, str, bubbleColors, function2, r2Var, f, z2, x1Var, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void r(final boolean z, final Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(1817203975);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function3) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(1817203975, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageContainer (MessageBubble.kt:183)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            i iVar = i.a;
            int i3 = ((i2 << 6) & 7168) | 390;
            u2.d0 d0VarB = b3.b(z ? iVar.f() : iVar.j(), y1.e.a.a(), composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierH);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            function3.invoke(f3.a, composerD, Integer.valueOf(((i3 >> 6) & 112) | 6));
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.s(z, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(boolean z, Function3 function3, int i, Composer composer, int i2) {
        r(z, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final BubbleColors u(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, Composer composer, int i, int i2) {
        long receivedBubbleBackground = (i2 & 1) != 0 ? pk0.k.j(u7.a, composer, u7.b).getChatFeed().getReceivedBubbleBackground() : j;
        long receivedBubbleText = (i2 & 2) != 0 ? pk0.k.j(u7.a, composer, u7.b).getChatFeed().getReceivedBubbleText() : j2;
        long buttonDisabledBackground = (i2 & 4) != 0 ? pk0.k.j(u7.a, composer, u7.b).getCommon().getButtonDisabledBackground() : j3;
        long buttonDisabledText = (i2 & 8) != 0 ? pk0.k.j(u7.a, composer, u7.b).getCommon().getButtonDisabledText() : j4;
        long receivedBubbleBorder = (i2 & 16) != 0 ? pk0.k.j(u7.a, composer, u7.b).getChatFeed().getReceivedBubbleBorder() : j5;
        long j9 = (i2 & 32) != 0 ? receivedBubbleText : j6;
        long j10 = (i2 & 64) != 0 ? receivedBubbleBorder : j7;
        long highlightBorderAgent = (i2 & 128) != 0 ? pk0.k.j(u7.a, composer, u7.b).getOptions().getMessageSearch().getHighlightBorderAgent() : j8;
        if (d.P()) {
            d.Y(1644509177, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.defaultInboundColors (MessageBubble.kt:160)");
        }
        BubbleColors bubbleColors = new BubbleColors(receivedBubbleBackground, receivedBubbleText, buttonDisabledBackground, buttonDisabledText, receivedBubbleBorder, j9, j10, highlightBorderAgent, null);
        if (d.P()) {
            d.X();
        }
        return bubbleColors;
    }

    public static final BubbleColors v(long j, long j2, long j3, Composer composer, int i, int i2) {
        long sentBubbleBackground = (i2 & 1) != 0 ? pk0.k.j(u7.a, composer, u7.b).getChatFeed().getSentBubbleBackground() : j;
        long sentBubbleText = (i2 & 2) != 0 ? pk0.k.j(u7.a, composer, u7.b).getChatFeed().getSentBubbleText() : j2;
        long highlightBorderUser = (i2 & 4) != 0 ? pk0.k.j(u7.a, composer, u7.b).getOptions().getMessageSearch().getHighlightBorderUser() : j3;
        if (d.P()) {
            d.Y(1229239491, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.defaultOutboundColors (MessageBubble.kt:144)");
        }
        BubbleColors bubbleColors = new BubbleColors(sentBubbleBackground, sentBubbleText, 0L, 0L, 0L, 0L, 0L, highlightBorderUser, 124, null);
        if (d.P()) {
            d.X();
        }
        return bubbleColors;
    }

    private static final n0.g w(boolean z) {
        pk0.a.d dVar = pk0.a.d.a;
        return n0.h.e(dVar.a(), dVar.a(), z ? pk0.a.a.a() : dVar.a(), z ? dVar.a() : pk0.a.a.a());
    }

    public static final r2 x(float f, float f2, float f3, float f4) {
        return o2.h(f, f2, f3, f4);
    }

    public static /* synthetic */ r2 y(float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = pk0.a.c.a.a();
        }
        if ((i & 2) != 0) {
            f2 = pk0.a.c.a.a();
        }
        if ((i & 4) != 0) {
            f3 = pk0.a.c.a.a();
        }
        if ((i & 8) != 0) {
            f4 = pk0.a.c.a.a();
        }
        return x(f, f2, f3, f4);
    }
}
