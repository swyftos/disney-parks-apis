package p003jj0;

import a0.b;
import a0.k;
import a0.r;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import g3.d0;
import g3.g0;
import g3.u;
import i1.gf;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x3.h;
import z.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a{\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a_\u0010&\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*\u001a0\u0010.\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\t0+¢\u0006\u0002\b-H\u0003¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\rH\u0001¢\u0006\u0004\b2\u00103¨\u00066²\u0006\f\u00104\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "isLocal", "", "entryId", "Ljj0/w;", "colors", "Lkotlin/Function0;", "", "leadingContent", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lx3/h;", "contentSpacedBy", "useIntrinsicSize", "Landroidx/compose/ui/graphics/x1;", "shape", "content", "h", "(Landroidx/compose/ui/e;ZLjava/lang/String;Ljj0/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/s2;FZLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "start", "top", "end", "bottom", "x", "(FFFF)Landroidx/compose/foundation/layout/s2;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "containerOutlineHighlightColor", "v", "(JJJLn1/m;II)Ljj0/w;", "disabledContainerColor", "disabledContentColor", "containerOutlineColor", "containerLeadingColor", "containerLeadingOutlineColor", "u", "(JJJJJJJJLn1/m;II)Ljj0/w;", "Lo0/g;", "w", "(Z)Lo0/g;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "r", "(ZLkotlin/jvm/functions/Function3;Ln1/m;I)V", "width", "height", "i", "(ZFFLn1/m;I)V", "highlight", "initialBorderSize", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageBubble.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageBubble.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/MessageBubbleKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,313:1\n75#2:314\n1282#3,6:315\n1282#3,6:321\n1282#3,6:366\n99#4,6:327\n106#4:363\n99#4,6:372\n106#4:450\n80#5,6:333\n87#5,3:348\n90#5,2:357\n94#5:362\n80#5,6:378\n87#5,3:393\n90#5,2:402\n80#5,6:416\n87#5,3:431\n90#5,2:440\n94#5:445\n94#5:449\n391#6,9:339\n400#6,3:359\n391#6,9:384\n400#6:404\n391#6,9:422\n400#6,3:442\n401#6,2:447\n4360#7,6:351\n4360#7,6:396\n4360#7,6:434\n85#8:364\n85#8:365\n1#9:405\n70#10:406\n67#10,9:407\n77#10:446\n*S KotlinDebug\n*F\n+ 1 MessageBubble.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/MessageBubbleKt\n*L\n59#1:314\n63#1:315,6\n102#1:321,6\n79#1:366,6\n185#1:327,6\n185#1:363\n88#1:372,6\n88#1:450\n185#1:333,6\n185#1:348,3\n185#1:357,2\n185#1:362\n88#1:378,6\n88#1:393,3\n88#1:402,2\n95#1:416,6\n95#1:431,3\n95#1:440,2\n95#1:445\n88#1:449\n185#1:339,9\n185#1:359,3\n88#1:384,9\n88#1:404\n95#1:422,9\n95#1:442,3\n88#1:447,2\n185#1:351,6\n88#1:396,6\n95#1:434,6\n60#1:364\n65#1:365\n95#1:406\n95#1:407,9\n95#1:446\n*E\n"})
public final class y0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubbleKt$MessageBubble$2$1", f = "MessageBubble.kt", i = {}, l = {104, 105}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ b<i0, r> p;
        final /* synthetic */ BubbleColors q;
        final /* synthetic */ EntryFocusState r;
        final /* synthetic */ v4<Boolean> s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<i0, r> bVar, BubbleColors bubbleColors, EntryFocusState entryFocusState, v4<Boolean> v4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = bVar;
            this.q = bubbleColors;
            this.r = entryFocusState;
            this.s = v4Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, this.s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (a0.b.g(r4, r5, r6, (java.lang.Object) null, (kotlin.jvm.functions.Function1) null, r9, 12, (java.lang.Object) null) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r13)
                r9 = r12
                goto L58
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L35
            L1f:
                kotlin.ResultKt.throwOnFailure(r13)
                n1.v4<java.lang.Boolean> r13 = r12.s
                boolean r13 = p003jj0.y0.t(r13)
                if (r13 == 0) goto L5d
                r12.o = r3
                r4 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r13 = kotlinx.coroutines.z0.b(r4, r12)
                if (r13 != r0) goto L35
                goto L57
            L35:
                a0.b<androidx.compose.ui.graphics.i0, a0.r> r4 = r12.p
                jj0.w r13 = r12.q
                long r5 = r13.getContainerOutlineColor()
                androidx.compose.ui.graphics.i0 r5 = androidx.compose.ui.graphics.i0.m(r5)
                r13 = 0
                r1 = 6
                r6 = 3000(0xbb8, float:4.204E-42)
                r7 = 0
                a0.v2 r6 = a0.l.l(r6, r13, r7, r1, r7)
                r12.o = r2
                r8 = 0
                r10 = 12
                r11 = 0
                r9 = r12
                java.lang.Object r12 = a0.b.g(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r12 != r0) goto L58
            L57:
                return r0
            L58:
                jj0.f0 r12 = r9.r
                r12.i(r3)
            L5d:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: jj0.y0.a.invokeSuspend(java.lang.Object):java.lang.Object");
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
    public static final void h(@Nullable e eVar, final boolean z, @NotNull final String str, @Nullable BubbleColors bubbleColors, @Nullable Function2<? super m, ? super Integer, Unit> function2, @Nullable s2 s2Var, float f, boolean z2, @Nullable x1 x1Var, @NotNull final Function2<? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        BubbleColors bubbleColors2;
        s2 s2Var2;
        int i4;
        float f2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        boolean z5;
        final Function2<? super m, ? super Integer, Unit> function4;
        final float f3;
        final e eVar3;
        final BubbleColors bubbleColors3;
        final boolean z6;
        final s2 s2Var3;
        final x1 x1Var2;
        w3 w3VarC;
        Function2<? super m, ? super Integer, Unit> function5;
        s2 s2VarY;
        float fA;
        final e eVar4;
        final BubbleColors bubbleColors4;
        final boolean z7;
        Function2<? super m, ? super Integer, Unit> function6;
        float f4;
        x1 x1VarW;
        int i8;
        s2 s2Var4;
        boolean z8;
        BubbleColors bubbleColorsU;
        EntryFocusState entryFocusState;
        v4<Boolean> v4VarE;
        boolean zT;
        Object objN;
        long containerOutlineColor;
        final b bVar;
        float fA2;
        boolean zChanged;
        Object objN2;
        int i9;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(function3, "content");
        m mVarA = mVar.A(773746720);
        int i10 = i2 & 1;
        if (i10 != 0) {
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
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bubbleColors2 = bubbleColors;
                int i11 = mVarA.changed(bubbleColors2) ? NewHope.SENDB_BYTES : 1024;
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
                i3 |= mVarA.P(function2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    s2Var2 = s2Var;
                    int i13 = mVarA.changed(s2Var2) ? 131072 : 65536;
                    i3 |= i13;
                } else {
                    s2Var2 = s2Var;
                }
                i3 |= i13;
            } else {
                s2Var2 = s2Var;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    f2 = f;
                    if (mVarA.u(f2)) {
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
                        if (mVarA.t(z3)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                        i3 |= i7;
                    }
                }
                if ((i & 100663296) != 0) {
                    i3 |= ((i2 & 256) == 0 || !mVarA.changed(x1Var)) ? 33554432 : 67108864;
                }
                if ((i & 805306368) == 0) {
                    if (mVarA.P(function3)) {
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
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i10 != 0) {
                            eVar2 = e.a;
                        }
                        if ((i2 & 8) != 0) {
                            if (z) {
                                mVarA.s(541260119);
                                z8 = true;
                                bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                                mVarA = mVarA;
                            } else {
                                z8 = true;
                                mVarA.s(541261046);
                                bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                                mVarA = mVarA;
                            }
                            mVarA.q();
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
                            s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i3 &= -458753;
                        } else {
                            s2VarY = s2Var;
                        }
                        if (i4 != 0) {
                            fA = zj0.a.a.a();
                        } else {
                            fA = f;
                        }
                        if (i6 != 0) {
                            z3 = z4;
                        }
                        if ((i2 & 256) != 0) {
                            z7 = z3;
                            function6 = function5;
                            x1VarW = w(z);
                            eVar4 = eVar2;
                            i8 = i3 & (-234881025);
                            bubbleColors4 = bubbleColors2;
                            s2Var4 = s2VarY;
                            f4 = fA;
                        } else {
                            eVar4 = eVar2;
                            bubbleColors4 = bubbleColors2;
                            z7 = z3;
                            function6 = function5;
                            f4 = fA;
                            x1VarW = x1Var;
                            i8 = i3;
                            s2Var4 = s2VarY;
                        }
                    } else {
                        mVarA.n();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                        }
                        s2 s2Var5 = s2Var2;
                        i8 = i3;
                        s2Var4 = s2Var5;
                        function6 = function2;
                        eVar4 = eVar2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        f4 = f2;
                        x1VarW = x1Var;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
                    }
                    entryFocusState = (EntryFocusState) mVarA.l(w2.c());
                    v4VarE = entryFocusState.e(str, mVarA, (i8 >> 6) & 14);
                    zT = mVarA.t(l(v4VarE));
                    objN = mVarA.N();
                    if (zT || objN == m.a.a()) {
                        if (l(v4VarE)) {
                            containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                        } else {
                            containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                        }
                        objN = t.a(containerOutlineColor);
                        mVarA.G(objN);
                    }
                    bVar = (b) objN;
                    final Function2<? super m, ? super Integer, Unit> function7 = function6;
                    if (i0.s(((i0) bVar.n()).A(), bubbleColors4.getContainerOutlineHighlightColor())) {
                        fA2 = zj0.a.f.a.b();
                    } else {
                        fA2 = zj0.a.f.a.a();
                    }
                    int i14 = i8;
                    final v4 v4VarD = a0.e.d(fA2, (k) null, "highlightAnimation", (Function1) null, mVarA, KyberEngine.KyberPolyBytes, 10);
                    final float f5 = f4;
                    final x1 x1Var3 = x1VarW;
                    final s2 s2Var6 = s2Var4;
                    r(z, v.e(-1654933808, true, new Function3() { // from class: jj0.u0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return y0.n(eVar4, bubbleColors4, bVar, x1Var3, v4VarD, z7, f5, function7, s2Var6, function3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i14 >> 3) & 14) | 48);
                    Boolean boolValueOf = Boolean.valueOf(l(v4VarE));
                    zChanged = ((((i14 & 7168) ^ 3072) <= 2048 && mVarA.changed(bubbleColors4)) || (i14 & 3072) == 2048) | mVarA.changed(v4VarE) | mVarA.P(bVar) | mVarA.P(entryFocusState);
                    objN2 = mVarA.N();
                    if (zChanged || objN2 == m.a.a()) {
                        objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                        mVarA.G(objN2);
                    }
                    z0.g(boolValueOf, (Function2) objN2, mVarA, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    bubbleColors3 = bubbleColors4;
                    x1Var2 = x1Var3;
                    z6 = z7;
                    f3 = f5;
                    function4 = function7;
                    s2Var3 = s2Var6;
                } else {
                    mVarA.n();
                    function4 = function2;
                    f3 = f;
                    eVar3 = eVar2;
                    bubbleColors3 = bubbleColors2;
                    z6 = z3;
                    s2Var3 = s2Var;
                    x1Var2 = x1Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: jj0.v0
                        public final Object invoke(Object obj, Object obj2) {
                            return y0.q(eVar3, z, str, bubbleColors3, function4, s2Var3, f3, z6, x1Var2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.t(z3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 256) == 0 || !mVarA.changed(x1Var)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (mVarA.P(function3)) {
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
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            mVarA.s(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                            mVarA = mVarA;
                        } else {
                            z8 = true;
                            mVarA.s(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                            mVarA = mVarA;
                        }
                        mVarA.q();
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
                        s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        s2VarY = s2Var;
                    }
                    if (i4 != 0) {
                        fA = zj0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & 256) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        eVar4 = eVar2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        s2Var4 = s2VarY;
                        f4 = fA;
                    } else {
                        eVar4 = eVar2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        s2Var4 = s2VarY;
                    }
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            mVarA.s(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                            mVarA = mVarA;
                        } else {
                            z8 = true;
                            mVarA.s(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                            mVarA = mVarA;
                        }
                        mVarA.q();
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
                        s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        s2VarY = s2Var;
                    }
                    if (i4 != 0) {
                        fA = zj0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & 256) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        eVar4 = eVar2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        s2Var4 = s2VarY;
                        f4 = fA;
                    } else {
                        eVar4 = eVar2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        s2Var4 = s2VarY;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
                }
                entryFocusState = (EntryFocusState) mVarA.l(w2.c());
                v4VarE = entryFocusState.e(str, mVarA, (i8 >> 6) & 14);
                zT = mVarA.t(l(v4VarE));
                objN = mVarA.N();
                if (zT) {
                    if (l(v4VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objN = t.a(containerOutlineColor);
                    mVarA.G(objN);
                } else {
                    if (l(v4VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objN = t.a(containerOutlineColor);
                    mVarA.G(objN);
                }
                bVar = (b) objN;
                final Function2 function8 = function6;
                if (i0.s(((i0) bVar.n()).A(), bubbleColors4.getContainerOutlineHighlightColor())) {
                    fA2 = zj0.a.f.a.b();
                } else {
                    fA2 = zj0.a.f.a.a();
                }
                int i15 = i8;
                final v4 v4VarD2 = a0.e.d(fA2, (k) null, "highlightAnimation", (Function1) null, mVarA, KyberEngine.KyberPolyBytes, 10);
                final float f6 = f4;
                final x1 x1Var4 = x1VarW;
                final s2 s2Var7 = s2Var4;
                r(z, v.e(-1654933808, true, new Function3() { // from class: jj0.u0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return y0.n(eVar4, bubbleColors4, bVar, x1Var4, v4VarD2, z7, f6, function8, s2Var7, function3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i15 >> 3) & 14) | 48);
                Boolean boolValueOf2 = Boolean.valueOf(l(v4VarE));
                zChanged = ((((i15 & 7168) ^ 3072) <= 2048 && mVarA.changed(bubbleColors4)) || (i15 & 3072) == 2048) | mVarA.changed(v4VarE) | mVarA.P(bVar) | mVarA.P(entryFocusState);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                    mVarA.G(objN2);
                }
                z0.g(boolValueOf2, (Function2) objN2, mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                bubbleColors3 = bubbleColors4;
                x1Var2 = x1Var4;
                z6 = z7;
                f3 = f6;
                function4 = function8;
                s2Var3 = s2Var7;
            } else {
                mVarA.n();
                function4 = function2;
                f3 = f;
                eVar3 = eVar2;
                bubbleColors3 = bubbleColors2;
                z6 = z3;
                s2Var3 = s2Var;
                x1Var2 = x1Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.q(eVar3, z, str, bubbleColors3, function4, s2Var3, f3, z6, x1Var2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                s2Var2 = s2Var;
                if (mVarA.changed(s2Var2)) {
                }
                i3 |= i13;
            } else {
                s2Var2 = s2Var;
            }
            i3 |= i13;
        } else {
            s2Var2 = s2Var;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                f2 = f;
                if (mVarA.u(f2)) {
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
                    if (mVarA.t(z3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 256) == 0 || !mVarA.changed(x1Var)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (mVarA.P(function3)) {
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
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            mVarA.s(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                            mVarA = mVarA;
                        } else {
                            z8 = true;
                            mVarA.s(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                            mVarA = mVarA;
                        }
                        mVarA.q();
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
                        s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        s2VarY = s2Var;
                    }
                    if (i4 != 0) {
                        fA = zj0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & 256) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        eVar4 = eVar2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        s2Var4 = s2VarY;
                        f4 = fA;
                    } else {
                        eVar4 = eVar2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        s2Var4 = s2VarY;
                    }
                } else {
                    if (i10 != 0) {
                        eVar2 = e.a;
                    }
                    if ((i2 & 8) != 0) {
                        if (z) {
                            mVarA.s(541260119);
                            z8 = true;
                            bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                            mVarA = mVarA;
                        } else {
                            z8 = true;
                            mVarA.s(541261046);
                            bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                            mVarA = mVarA;
                        }
                        mVarA.q();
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
                        s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i3 &= -458753;
                    } else {
                        s2VarY = s2Var;
                    }
                    if (i4 != 0) {
                        fA = zj0.a.a.a();
                    } else {
                        fA = f;
                    }
                    if (i6 != 0) {
                        z3 = z4;
                    }
                    if ((i2 & 256) != 0) {
                        z7 = z3;
                        function6 = function5;
                        x1VarW = w(z);
                        eVar4 = eVar2;
                        i8 = i3 & (-234881025);
                        bubbleColors4 = bubbleColors2;
                        s2Var4 = s2VarY;
                        f4 = fA;
                    } else {
                        eVar4 = eVar2;
                        bubbleColors4 = bubbleColors2;
                        z7 = z3;
                        function6 = function5;
                        f4 = fA;
                        x1VarW = x1Var;
                        i8 = i3;
                        s2Var4 = s2VarY;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
                }
                entryFocusState = (EntryFocusState) mVarA.l(w2.c());
                v4VarE = entryFocusState.e(str, mVarA, (i8 >> 6) & 14);
                zT = mVarA.t(l(v4VarE));
                objN = mVarA.N();
                if (zT) {
                    if (l(v4VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objN = t.a(containerOutlineColor);
                    mVarA.G(objN);
                } else {
                    if (l(v4VarE)) {
                        containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                    } else {
                        containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                    }
                    objN = t.a(containerOutlineColor);
                    mVarA.G(objN);
                }
                bVar = (b) objN;
                final Function2 function9 = function6;
                if (i0.s(((i0) bVar.n()).A(), bubbleColors4.getContainerOutlineHighlightColor())) {
                    fA2 = zj0.a.f.a.b();
                } else {
                    fA2 = zj0.a.f.a.a();
                }
                int i16 = i8;
                final v4 v4VarD3 = a0.e.d(fA2, (k) null, "highlightAnimation", (Function1) null, mVarA, KyberEngine.KyberPolyBytes, 10);
                final float f7 = f4;
                final x1 x1Var5 = x1VarW;
                final s2 s2Var8 = s2Var4;
                r(z, v.e(-1654933808, true, new Function3() { // from class: jj0.u0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return y0.n(eVar4, bubbleColors4, bVar, x1Var5, v4VarD3, z7, f7, function9, s2Var8, function3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i16 >> 3) & 14) | 48);
                Boolean boolValueOf3 = Boolean.valueOf(l(v4VarE));
                zChanged = ((((i16 & 7168) ^ 3072) <= 2048 && mVarA.changed(bubbleColors4)) || (i16 & 3072) == 2048) | mVarA.changed(v4VarE) | mVarA.P(bVar) | mVarA.P(entryFocusState);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                    mVarA.G(objN2);
                }
                z0.g(boolValueOf3, (Function2) objN2, mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                bubbleColors3 = bubbleColors4;
                x1Var2 = x1Var5;
                z6 = z7;
                f3 = f7;
                function4 = function9;
                s2Var3 = s2Var8;
            } else {
                mVarA.n();
                function4 = function2;
                f3 = f;
                eVar3 = eVar2;
                bubbleColors3 = bubbleColors2;
                z6 = z3;
                s2Var3 = s2Var;
                x1Var2 = x1Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.q(eVar3, z, str, bubbleColors3, function4, s2Var3, f3, z6, x1Var2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.t(z3)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
        }
        if ((i & 100663296) != 0) {
            i3 |= ((i2 & 256) == 0 || !mVarA.changed(x1Var)) ? 33554432 : 67108864;
        }
        if ((i & 805306368) == 0) {
            if (mVarA.P(function3)) {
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
        if (mVarA.e(z5, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    eVar2 = e.a;
                }
                if ((i2 & 8) != 0) {
                    if (z) {
                        mVarA.s(541260119);
                        z8 = true;
                        bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                        mVarA = mVarA;
                    } else {
                        z8 = true;
                        mVarA.s(541261046);
                        bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                        mVarA = mVarA;
                    }
                    mVarA.q();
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
                    s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i3 &= -458753;
                } else {
                    s2VarY = s2Var;
                }
                if (i4 != 0) {
                    fA = zj0.a.a.a();
                } else {
                    fA = f;
                }
                if (i6 != 0) {
                    z3 = z4;
                }
                if ((i2 & 256) != 0) {
                    z7 = z3;
                    function6 = function5;
                    x1VarW = w(z);
                    eVar4 = eVar2;
                    i8 = i3 & (-234881025);
                    bubbleColors4 = bubbleColors2;
                    s2Var4 = s2VarY;
                    f4 = fA;
                } else {
                    eVar4 = eVar2;
                    bubbleColors4 = bubbleColors2;
                    z7 = z3;
                    function6 = function5;
                    f4 = fA;
                    x1VarW = x1Var;
                    i8 = i3;
                    s2Var4 = s2VarY;
                }
            } else {
                if (i10 != 0) {
                    eVar2 = e.a;
                }
                if ((i2 & 8) != 0) {
                    if (z) {
                        mVarA.s(541260119);
                        z8 = true;
                        bubbleColorsU = v(0L, 0L, 0L, mVarA, 0, 7);
                        mVarA = mVarA;
                    } else {
                        z8 = true;
                        mVarA.s(541261046);
                        bubbleColorsU = u(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 255);
                        mVarA = mVarA;
                    }
                    mVarA.q();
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
                    s2VarY = y(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i3 &= -458753;
                } else {
                    s2VarY = s2Var;
                }
                if (i4 != 0) {
                    fA = zj0.a.a.a();
                } else {
                    fA = f;
                }
                if (i6 != 0) {
                    z3 = z4;
                }
                if ((i2 & 256) != 0) {
                    z7 = z3;
                    function6 = function5;
                    x1VarW = w(z);
                    eVar4 = eVar2;
                    i8 = i3 & (-234881025);
                    bubbleColors4 = bubbleColors2;
                    s2Var4 = s2VarY;
                    f4 = fA;
                } else {
                    eVar4 = eVar2;
                    bubbleColors4 = bubbleColors2;
                    z7 = z3;
                    function6 = function5;
                    f4 = fA;
                    x1VarW = x1Var;
                    i8 = i3;
                    s2Var4 = s2VarY;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(773746720, i8, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble (MessageBubble.kt:57)");
            }
            entryFocusState = (EntryFocusState) mVarA.l(w2.c());
            v4VarE = entryFocusState.e(str, mVarA, (i8 >> 6) & 14);
            zT = mVarA.t(l(v4VarE));
            objN = mVarA.N();
            if (zT) {
                if (l(v4VarE)) {
                    containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                } else {
                    containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                }
                objN = t.a(containerOutlineColor);
                mVarA.G(objN);
            } else {
                if (l(v4VarE)) {
                    containerOutlineColor = bubbleColors4.getContainerOutlineHighlightColor();
                } else {
                    containerOutlineColor = bubbleColors4.getContainerOutlineColor();
                }
                objN = t.a(containerOutlineColor);
                mVarA.G(objN);
            }
            bVar = (b) objN;
            final Function2 function10 = function6;
            if (i0.s(((i0) bVar.n()).A(), bubbleColors4.getContainerOutlineHighlightColor())) {
                fA2 = zj0.a.f.a.b();
            } else {
                fA2 = zj0.a.f.a.a();
            }
            int i17 = i8;
            final v4 v4VarD4 = a0.e.d(fA2, (k) null, "highlightAnimation", (Function1) null, mVarA, KyberEngine.KyberPolyBytes, 10);
            final float f8 = f4;
            final x1 x1Var6 = x1VarW;
            final s2 s2Var9 = s2Var4;
            r(z, v.e(-1654933808, true, new Function3() { // from class: jj0.u0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return y0.n(eVar4, bubbleColors4, bVar, x1Var6, v4VarD4, z7, f8, function10, s2Var9, function3, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i17 >> 3) & 14) | 48);
            Boolean boolValueOf4 = Boolean.valueOf(l(v4VarE));
            zChanged = ((((i17 & 7168) ^ 3072) <= 2048 && mVarA.changed(bubbleColors4)) || (i17 & 3072) == 2048) | mVarA.changed(v4VarE) | mVarA.P(bVar) | mVarA.P(entryFocusState);
            objN2 = mVarA.N();
            if (zChanged) {
                objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                mVarA.G(objN2);
            } else {
                objN2 = new a(bVar, bubbleColors4, entryFocusState, v4VarE, null);
                mVarA.G(objN2);
            }
            z0.g(boolValueOf4, (Function2) objN2, mVarA, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            bubbleColors3 = bubbleColors4;
            x1Var2 = x1Var6;
            z6 = z7;
            f3 = f8;
            function4 = function10;
            s2Var3 = s2Var9;
        } else {
            mVarA.n();
            function4 = function2;
            f3 = f;
            eVar3 = eVar2;
            bubbleColors3 = bubbleColors2;
            z6 = z3;
            s2Var3 = s2Var;
            x1Var2 = x1Var;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.v0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.q(eVar3, z, str, bubbleColors3, function4, s2Var3, f3, z6, x1Var2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void i(boolean z, float f, float f2, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final boolean z2;
        final float f3;
        final float f4;
        long receivedBubbleBackground;
        m mVarA = mVar.A(-1343112115);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.u(f) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.u(f2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1343112115, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubblePlaceholder (MessageBubble.kt:197)");
            }
            if (z) {
                mVarA.s(2054419297);
                receivedBubbleBackground = zj0.k.j(z7.a, mVarA, z7.b).getLoading().getSentBubbleBackground();
                mVarA.q();
            } else {
                if (z) {
                    mVarA.s(2054417276);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(2054421637);
                receivedBubbleBackground = zj0.k.j(z7.a, mVarA, z7.b).getLoading().getReceivedBubbleBackground();
                mVarA.q();
            }
            final long j = receivedBubbleBackground;
            z2 = z;
            f3 = f;
            f4 = f2;
            r(z2, v.e(730108829, true, new Function3() { // from class: jj0.r0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return y0.j(f3, f4, j, z2, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i2 & 14) | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            z2 = z;
            f3 = f;
            f4 = f2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.s0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.k(z2, f3, f4, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(float f, float f2, long j, boolean z, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$MessageContainer");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(730108829, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubblePlaceholder.<anonymous> (MessageBubble.kt:204)");
            }
            q.b(wi0.b.c(i3.t(e.a, f, f2), j, w(z), null, null, 0, 0.0f, 0, 124, null), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(boolean z, float f, float f2, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        i(z, f, f2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final float m(v4<h> v4Var) {
        return ((h) v4Var.getValue()).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(e eVar, BubbleColors bubbleColors, b bVar, x1 x1Var, v4 v4Var, final boolean z, final float f, final Function2 function2, final s2 s2Var, final Function2 function3, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$MessageContainer");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1654933808, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble.<anonymous> (MessageBubble.kt:75)");
            }
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: jj0.w0
                    public final Object invoke(Object obj) {
                        return y0.o((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            gf.c(u.f(eVar, false, (Function1) objN, 1, (Object) null), x1Var, bubbleColors.getContainerColor(), bubbleColors.getContentColor(), 0.0f, 0.0f, androidx.compose.foundation.u.a(m(v4Var), ((i0) bVar.n()).A()), v.e(-35942059, true, new Function2() { // from class: jj0.x0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.p(z, f, function2, s2Var, function3, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 12582912, 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.w0(g0Var, "MESSAGE_BUBBLE_SURFACE_TEST_TAG");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(boolean z, float f, Function2 function2, s2 s2Var, Function2 function3, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-35942059, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageBubble.<anonymous>.<anonymous> (MessageBubble.kt:86)");
            }
            e eVarA = z ? u1.a(e.a, w1.Max) : e.a;
            j.f fVarR = j.a.r(f);
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarB = c3.b(fVarR, aVar.i(), mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarA);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA, d0VarB, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            if (function2 == null) {
                mVar.s(403086556);
            } else {
                mVar.s(403086557);
                function2.invoke(mVar, 0);
            }
            mVar.q();
            e eVarL = p2.l(e.a, s2Var);
            x2.d0 d0VarI = q.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            e eVarE2 = c.e(mVar, eVarL);
            Function0 function0A2 = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            function3.invoke(mVar, 0);
            mVar.i();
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
    public static final Unit q(e eVar, boolean z, String str, BubbleColors bubbleColors, Function2 function2, s2 s2Var, float f, boolean z2, x1 x1Var, Function2 function3, int i, int i2, m mVar, int i3) {
        h(eVar, z, str, bubbleColors, function2, s2Var, f, z2, x1Var, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void r(final boolean z, final Function3<? super f3, ? super m, ? super Integer, Unit> function3, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(1817203975);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function3) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1817203975, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.MessageContainer (MessageBubble.kt:183)");
            }
            e eVarH = i3.h(e.a, 0.0f, 1, (Object) null);
            j jVar = j.a;
            int i3 = ((i2 << 6) & 7168) | 390;
            x2.d0 d0VarB = c3.b(z ? jVar.f() : jVar.j(), b2.e.a.a(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarH);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            function3.invoke(g3.a, mVarA, Integer.valueOf(((i3 >> 6) & 112) | 6));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return y0.s(z, function3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(boolean z, Function3 function3, int i, m mVar, int i2) {
        r(z, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final BubbleColors u(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, @Nullable m mVar, int i, int i2) {
        long receivedBubbleBackground = (i2 & 1) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getReceivedBubbleBackground() : j;
        long receivedBubbleText = (i2 & 2) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getReceivedBubbleText() : j2;
        long buttonDisabledBackground = (i2 & 4) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getCommon().getButtonDisabledBackground() : j3;
        long buttonDisabledText = (i2 & 8) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getCommon().getButtonDisabledText() : j4;
        long receivedBubbleBorder = (i2 & 16) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getReceivedBubbleBorder() : j5;
        long j9 = (i2 & 32) != 0 ? receivedBubbleText : j6;
        long j10 = (i2 & 64) != 0 ? receivedBubbleBorder : j7;
        long highlightBorderAgent = (i2 & 128) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getOptions().getMessageSearch().getHighlightBorderAgent() : j8;
        if (w.P()) {
            w.Y(1644509177, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.defaultInboundColors (MessageBubble.kt:160)");
        }
        BubbleColors bubbleColors = new BubbleColors(receivedBubbleBackground, receivedBubbleText, buttonDisabledBackground, buttonDisabledText, receivedBubbleBorder, j9, j10, highlightBorderAgent, null);
        if (w.P()) {
            w.X();
        }
        return bubbleColors;
    }

    @NotNull
    public static final BubbleColors v(long j, long j2, long j3, @Nullable m mVar, int i, int i2) {
        long sentBubbleBackground = (i2 & 1) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getSentBubbleBackground() : j;
        long sentBubbleText = (i2 & 2) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getSentBubbleText() : j2;
        long highlightBorderUser = (i2 & 4) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getOptions().getMessageSearch().getHighlightBorderUser() : j3;
        if (w.P()) {
            w.Y(1229239491, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.defaultOutboundColors (MessageBubble.kt:144)");
        }
        BubbleColors bubbleColors = new BubbleColors(sentBubbleBackground, sentBubbleText, 0L, 0L, 0L, 0L, 0L, highlightBorderUser, 124, null);
        if (w.P()) {
            w.X();
        }
        return bubbleColors;
    }

    private static final o0.g w(boolean z) {
        zj0.a.d dVar = zj0.a.d.a;
        return o0.h.e(dVar.a(), dVar.a(), z ? zj0.a.a.a() : dVar.a(), z ? dVar.a() : zj0.a.a.a());
    }

    @NotNull
    public static final s2 x(float f, float f2, float f3, float f4) {
        return p2.h(f, f2, f3, f4);
    }

    public static /* synthetic */ s2 y(float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = zj0.a.c.a.a();
        }
        if ((i & 2) != 0) {
            f2 = zj0.a.c.a.a();
        }
        if ((i & 4) != 0) {
            f3 = zj0.a.c.a.a();
        }
        if ((i & 8) != 0) {
            f4 = zj0.a.c.a.a();
        }
        return x(f, f2, f3, f4);
    }
}
