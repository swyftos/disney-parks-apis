package p003zj0;

import ab.s;
import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.twobigears.audio360.AudioEngine;
import d3.j;
import e0.l;
import e0.m;
import e2.e;
import g1.u7;
import i2.d;
import i2.q;
import java.util.logging.Level;
import java.util.logging.Logger;
import k1.c2;
import k1.d3;
import k1.k2;
import k1.l1;
import k1.l3;
import k1.o1;
import k1.q0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import pk0.k;
import q2.j0;
import q2.o;
import q2.t0;
import qj0.c;
import rb.f;
import rb.g;
import u2.h;
import u3.r;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aQ\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aÜ\u0001\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122O\b\u0002\u0010\u001c\u001aI\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00142\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u0015H\u0001¢\u0006\u0004\b \u0010!\u001a/\u0010#\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$\u001a'\u0010&\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'\u001aG\u0010-\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.\"\u001c\u00103\u001a\n 0*\u0004\u0018\u00010/0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065²\u0006\u000e\u00104\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "attachment", "Lu2/h;", "contentScale", "Li2/d;", "placeholder", "error", "", "contentDescription", "", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;Lu2/h;Li2/d;Li2/d;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "", "enableZoom", "enableRotate", "enablePan", "Lu3/r;", "containerConstraints", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "scale", "Le2/e;", "offset", "rotation", "onTransformChanged", "Lkotlin/Function0;", "onClick", "maxScale", "r", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;Lu2/h;Li2/d;Li2/d;Ljava/lang/String;ZZZJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;FLandroidx/compose/runtime/Composer;III)V", "zoomChange", "U", "(ZFFF)F", "rotationChange", "T", "(ZFF)F", "offsetChange", "size", "", "widthConst", "heightConst", "S", "(ZJJFJII)J", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "loaded", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentRendering.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentRendering.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AttachmentRenderingKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,223:1\n1282#2,6:224\n1282#2,6:231\n1282#2,6:237\n1282#2,6:243\n1282#2,6:249\n1282#2,6:255\n1282#2,6:261\n1282#2,6:272\n1282#2,6:278\n1282#2,6:284\n1282#2,6:290\n1282#2,6:296\n1282#2,6:302\n1282#2,6:308\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n75#3:230\n75#3:267\n54#4:268\n59#4:270\n54#4:338\n59#4:340\n85#5:269\n90#5:271\n60#5:315\n70#5:318\n85#5:339\n90#5:341\n60#5:343\n70#5:346\n53#5,3:349\n65#6:314\n69#6:317\n65#6:342\n69#6:345\n22#7:316\n22#7:319\n22#7:344\n22#7:347\n30#8:348\n85#9:352\n117#9,2:353\n85#9:355\n117#9,2:356\n85#9:364\n117#9,2:365\n85#9:367\n117#9,2:368\n81#10:358\n114#10,2:359\n81#10:361\n114#10,2:362\n*S KotlinDebug\n*F\n+ 1 AttachmentRendering.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AttachmentRenderingKt\n*L\n45#1:224,6\n68#1:231,6\n64#1:237,6\n71#1:243,6\n93#1:249,6\n96#1:255,6\n97#1:261,6\n113#1:272,6\n114#1:278,6\n115#1:284,6\n116#1:290,6\n118#1:296,6\n134#1:302,6\n131#1:308,6\n151#1:320,6\n163#1:326,6\n176#1:332,6\n47#1:230\n108#1:267\n110#1:268\n111#1:270\n211#1:338\n212#1:340\n110#1:269\n111#1:271\n149#1:315\n150#1:318\n211#1:339\n212#1:341\n217#1:343\n218#1:346\n216#1:349,3\n149#1:314\n150#1:317\n217#1:342\n218#1:345\n149#1:316\n150#1:319\n217#1:344\n218#1:347\n216#1:348\n45#1:352\n45#1:353,2\n97#1:355\n97#1:356,2\n115#1:364\n115#1:365,2\n116#1:367\n116#1:368,2\n113#1:358\n113#1:359,2\n114#1:361\n114#1:362,2\n*E\n"})
public final class v {
    private static final Logger a = Logger.getLogger("AttachmentRendering");

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {
        final /* synthetic */ l1 a;
        final /* synthetic */ boolean b;
        final /* synthetic */ float c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;
        final /* synthetic */ l1 h;
        final /* synthetic */ o1<e> i;
        final /* synthetic */ o1<r> j;

        a(l1 l1Var, boolean z, float f, boolean z2, boolean z3, int i, int i2, l1 l1Var2, o1<e> o1Var, o1<r> o1Var2) {
            this.a = l1Var;
            this.b = z;
            this.c = f;
            this.d = z2;
            this.e = z3;
            this.f = i;
            this.g = i2;
            this.h = l1Var2;
            this.i = o1Var;
            this.j = o1Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(l1 l1Var, o oVar) {
            Intrinsics.checkNotNullParameter(oVar, "event");
            return v.F(l1Var) > 1.0f || oVar.c().size() == 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(boolean z, float f, boolean z2, boolean z3, int i, int i2, l1 l1Var, l1 l1Var2, o1 o1Var, o1 o1Var2, e eVar, e eVar2, float f2, float f3) {
            v.G(l1Var, v.U(z, v.F(l1Var), f2, f));
            v.t(l1Var2, v.T(z2, v.H(l1Var2), f3));
            v.v(o1Var, v.S(z3, v.u(o1Var), eVar2.t(), v.F(l1Var), v.w(o1Var2), i, i2));
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final l1 l1Var = this.a;
            Function1 function1 = new Function1() { // from class: zj0.t
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(v.a.c(l1Var, (o) obj));
                }
            };
            final boolean z = this.b;
            final float f = this.c;
            final boolean z2 = this.d;
            final boolean z3 = this.e;
            final int i = this.f;
            final int i2 = this.g;
            final l1 l1Var2 = this.a;
            final l1 l1Var3 = this.h;
            final o1<e> o1Var = this.i;
            final o1<r> o1Var2 = this.j;
            Object objH = q.h(j0Var, false, function1, true, new Function4() { // from class: zj0.u
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return v.a.d(z, f, z2, z3, i, i2, l1Var2, l1Var3, o1Var, o1Var2, (e) obj, (e) obj2, ((Float) obj3).floatValue(), ((Float) obj4).floatValue());
                }
            }, continuation, 1, null);
            return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRenderingKt$AttachmentRendering$7$1", f = "AttachmentRendering.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function3<Float, e, Float, Unit> k;
        final /* synthetic */ l1 l;
        final /* synthetic */ o1<e> m;
        final /* synthetic */ l1 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super Float, ? super e, ? super Float, Unit> function3, l1 l1Var, o1<e> o1Var, l1 l1Var2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = function3;
            this.l = l1Var;
            this.m = o1Var;
            this.n = l1Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function3<Float, e, Float, Unit> function3 = this.k;
            if (function3 != null) {
                function3.invoke(Boxing.boxFloat(v.F(this.l)), e.d(v.u(this.m)), Boxing.boxFloat(v.H(this.n)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(o1 o1Var, r rVar) {
        x(o1Var, rVar.j());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(o1 o1Var, bb.e.c.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        E(o1Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Modifier modifier, Object obj, h hVar, d dVar, d dVar2, String str, boolean z, boolean z2, boolean z3, long j, Function3 function3, Function0 function0, float f, int i, int i2, int i3, Composer composer, int i4) {
        r(modifier, obj, hVar, dVar, dVar2, str, z, z2, z3, j, function3, function0, f, composer, k2.a(i | 1), k2.a(i2), i3);
        return Unit.INSTANCE;
    }

    private static final boolean D(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void E(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float F(l1 l1Var) {
        return l1Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(l1 l1Var, float f) {
        l1Var.o(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float H(l1 l1Var) {
        return l1Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long S(boolean z, long j, long j2, float f, long j3, int i, int i2) {
        if (!z) {
            return j;
        }
        long jQ = e.q(j, e.r(j2, f));
        int i3 = (int) (j3 >> 32);
        float f2 = f - 1;
        float f3 = ((i3 - ((i - i3) / 2.0f)) * f2) / 2.0f;
        int i4 = (int) (j3 & 4294967295L);
        float f4 = ((i4 - ((i2 - i4) / 2.0f)) * f2) / 2.0f;
        float fCoerceIn = RangesKt.coerceIn(Float.intBitsToFloat((int) (jQ >> 32)), RangesKt.coerceAtMost(-f3, 0.0f), RangesKt.coerceAtLeast(f3, 0.0f));
        return e.e((((long) Float.floatToRawIntBits(RangesKt.coerceIn(Float.intBitsToFloat((int) (jQ & 4294967295L)), RangesKt.coerceAtMost(-f4, 0.0f), RangesKt.coerceAtLeast(f4, 0.0f)))) & 4294967295L) | (Float.floatToRawIntBits(fCoerceIn) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float T(boolean z, float f, float f2) {
        return z ? f + f2 : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float U(boolean z, float f, float f2, float f3) {
        return z ? RangesKt.coerceIn(f * f2, 1.0f, f3) : f;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:103:0x013a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0156  */
    /* JADX WARN: Code duplicated, block: B:107:0x0169  */
    /* JADX WARN: Code duplicated, block: B:110:0x0170  */
    /* JADX WARN: Code duplicated, block: B:112:0x0198  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01be  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01da  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0229  */
    /* JADX WARN: Code duplicated, block: B:133:0x0239  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    public static final void k(Modifier modifier, final Object obj, h hVar, d dVar, d dVar2, String str, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        h hVarD;
        d dVarB;
        final d dVar3;
        int i4;
        String str2;
        int i5;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final h hVar2;
        final d dVar4;
        final d dVar5;
        final String str3;
        d3 d3VarF;
        androidx.compose.ui.graphics.j0 j0VarB;
        Modifier modifier4;
        h hVar3;
        String str4;
        Modifier modifier5;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        Context context;
        f fVarA;
        Object objO2;
        boolean zR;
        Object objO3;
        boolean zR2;
        Object objO4;
        Composer composerD = composer.D(995816655);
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
            i3 |= composerD.R(obj) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                hVarD = hVar;
                i3 |= composerD.changed(hVarD) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    dVarB = dVar;
                    int i8 = composerD.R(dVarB) ? 2048 : 1024;
                    i3 |= i8;
                } else {
                    dVarB = dVar;
                }
                i3 |= i8;
            } else {
                dVarB = dVar;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    dVar3 = dVar2;
                    int i9 = composerD.R(dVar3) ? 16384 : 8192;
                    i3 |= i9;
                } else {
                    dVar3 = dVar2;
                }
                i3 |= i9;
            } else {
                dVar3 = dVar2;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    str2 = str;
                    if (composerD.changed(str2)) {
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
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    j0VarB = null;
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i6 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i7 != 0) {
                            hVarD = h.a.d();
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            dVar3 = dVarB;
                        }
                        hVar3 = hVarD;
                        if (i4 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        modifier5 = modifier4;
                    } else {
                        composerD.r();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        hVar3 = hVarD;
                        dVarB = dVarB;
                        str4 = str2;
                        dVar3 = dVar3;
                        modifier5 = modifier2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
                    }
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    s sVarA = c.a(context);
                    if (obj != null) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = null;
                    }
                    if (l(o1Var)) {
                        composerD.v(1036114606);
                    } else {
                        composerD.v(-797863214);
                        j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composerD, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                    }
                    composerD.t();
                    androidx.compose.ui.graphics.j0 j0Var = j0VarB;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: zj0.p
                            public final Object invoke(Object obj2) {
                                return v.n((bb.e.c.c) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function1 = (Function1) objO2;
                    zR = composerD.R(obj);
                    objO3 = composerD.O();
                    if (zR || objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: zj0.q
                            public final Object invoke(Object obj2) {
                                return v.o(obj, o1Var, (bb.e.c.d) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Function1 function2 = (Function1) objO3;
                    zR2 = composerD.R(dVar3);
                    objO4 = composerD.O();
                    if (zR2 || objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: zj0.r
                            public final Object invoke(Object obj2) {
                                return v.p(dVar3, (bb.e.c.b) obj2);
                            }
                        };
                        composerD.I(objO4);
                    }
                    int i10 = i3 << 3;
                    composer2 = composerD;
                    bb.b.c(fVarA, str4, sVarA, modifier5, dVarB, dVar3, (d) null, function1, function2, (Function1) objO4, (y1.e) null, hVar3, 0.0f, j0Var, 0, false, composer2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i10) | (i10 & 458752), (i3 >> 3) & 112, 54336);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str3 = str4;
                    modifier3 = modifier5;
                    dVar4 = dVarB;
                    dVar5 = dVar3;
                    hVar2 = hVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    hVar2 = hVarD;
                    dVar4 = dVarB;
                    dVar5 = dVar3;
                    str3 = str2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: zj0.s
                        public final Object invoke(Object obj2, Object obj3) {
                            return v.q(modifier3, obj, hVar2, dVar4, dVar5, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            str2 = str;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                j0VarB = null;
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        dVar3 = dVarB;
                    }
                    hVar3 = hVarD;
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i6 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        dVar3 = dVarB;
                    }
                    hVar3 = hVarD;
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                s sVarA2 = c.a(context);
                if (obj != null) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = null;
                }
                if (l(o1Var)) {
                    composerD.v(-797863214);
                    j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composerD, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                } else {
                    composerD.v(1036114606);
                }
                composerD.t();
                androidx.compose.ui.graphics.j0 j0Var2 = j0VarB;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: zj0.p
                        public final Object invoke(Object obj2) {
                            return v.n((bb.e.c.c) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function3 = (Function1) objO2;
                zR = composerD.R(obj);
                objO3 = composerD.O();
                if (zR) {
                    objO3 = new Function1() { // from class: zj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, o1Var, (bb.e.c.d) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: zj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, o1Var, (bb.e.c.d) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                Function1 function4 = (Function1) objO3;
                zR2 = composerD.R(dVar3);
                objO4 = composerD.O();
                if (zR2) {
                    objO4 = new Function1() { // from class: zj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (bb.e.c.b) obj2);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: zj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (bb.e.c.b) obj2);
                        }
                    };
                    composerD.I(objO4);
                }
                int i11 = i3 << 3;
                composer2 = composerD;
                bb.b.c(fVarA, str4, sVarA2, modifier5, dVarB, dVar3, (d) null, function3, function4, (Function1) objO4, (y1.e) null, hVar3, 0.0f, j0Var2, 0, false, composer2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i11) | (i11 & 458752), (i3 >> 3) & 112, 54336);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str3 = str4;
                modifier3 = modifier5;
                dVar4 = dVarB;
                dVar5 = dVar3;
                hVar2 = hVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                hVar2 = hVarD;
                dVar4 = dVarB;
                dVar5 = dVar3;
                str3 = str2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.s
                    public final Object invoke(Object obj2, Object obj3) {
                        return v.q(modifier3, obj, hVar2, dVar4, dVar5, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        hVarD = hVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                dVarB = dVar;
                if (composerD.R(dVarB)) {
                }
                i3 |= i8;
            } else {
                dVarB = dVar;
            }
            i3 |= i8;
        } else {
            dVarB = dVar;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                dVar3 = dVar2;
                if (composerD.R(dVar3)) {
                }
                i3 |= i9;
            } else {
                dVar3 = dVar2;
            }
            i3 |= i9;
        } else {
            dVar3 = dVar2;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                str2 = str;
                if (composerD.changed(str2)) {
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
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                j0VarB = null;
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        dVar3 = dVarB;
                    }
                    hVar3 = hVarD;
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i6 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        dVar3 = dVarB;
                    }
                    hVar3 = hVarD;
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                s sVarA3 = c.a(context);
                if (obj != null) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = null;
                }
                if (l(o1Var)) {
                    composerD.v(-797863214);
                    j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composerD, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                } else {
                    composerD.v(1036114606);
                }
                composerD.t();
                androidx.compose.ui.graphics.j0 j0Var3 = j0VarB;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: zj0.p
                        public final Object invoke(Object obj2) {
                            return v.n((bb.e.c.c) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function5 = (Function1) objO2;
                zR = composerD.R(obj);
                objO3 = composerD.O();
                if (zR) {
                    objO3 = new Function1() { // from class: zj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, o1Var, (bb.e.c.d) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: zj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, o1Var, (bb.e.c.d) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                Function1 function6 = (Function1) objO3;
                zR2 = composerD.R(dVar3);
                objO4 = composerD.O();
                if (zR2) {
                    objO4 = new Function1() { // from class: zj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (bb.e.c.b) obj2);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: zj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (bb.e.c.b) obj2);
                        }
                    };
                    composerD.I(objO4);
                }
                int i12 = i3 << 3;
                composer2 = composerD;
                bb.b.c(fVarA, str4, sVarA3, modifier5, dVarB, dVar3, (d) null, function5, function6, (Function1) objO4, (y1.e) null, hVar3, 0.0f, j0Var3, 0, false, composer2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i12) | (i12 & 458752), (i3 >> 3) & 112, 54336);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str3 = str4;
                modifier3 = modifier5;
                dVar4 = dVarB;
                dVar5 = dVar3;
                hVar2 = hVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                hVar2 = hVarD;
                dVar4 = dVarB;
                dVar5 = dVar3;
                str3 = str2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.s
                    public final Object invoke(Object obj2, Object obj3) {
                        return v.q(modifier3, obj, hVar2, dVar4, dVar5, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        str2 = str;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            j0VarB = null;
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    hVarD = h.a.d();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    dVar3 = dVarB;
                }
                hVar3 = hVarD;
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                modifier5 = modifier4;
            } else {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    hVarD = h.a.d();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    dVar3 = dVarB;
                }
                hVar3 = hVarD;
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                modifier5 = modifier4;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            s sVarA4 = c.a(context);
            if (obj != null) {
                fVarA = g.a(new f.a(context).c(obj), true).a();
            } else {
                fVarA = null;
            }
            if (l(o1Var)) {
                composerD.v(-797863214);
                j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composerD, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
            } else {
                composerD.v(1036114606);
            }
            composerD.t();
            androidx.compose.ui.graphics.j0 j0Var4 = j0VarB;
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: zj0.p
                    public final Object invoke(Object obj2) {
                        return v.n((bb.e.c.c) obj2);
                    }
                };
                composerD.I(objO2);
            }
            Function1 function7 = (Function1) objO2;
            zR = composerD.R(obj);
            objO3 = composerD.O();
            if (zR) {
                objO3 = new Function1() { // from class: zj0.q
                    public final Object invoke(Object obj2) {
                        return v.o(obj, o1Var, (bb.e.c.d) obj2);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: zj0.q
                    public final Object invoke(Object obj2) {
                        return v.o(obj, o1Var, (bb.e.c.d) obj2);
                    }
                };
                composerD.I(objO3);
            }
            Function1 function8 = (Function1) objO3;
            zR2 = composerD.R(dVar3);
            objO4 = composerD.O();
            if (zR2) {
                objO4 = new Function1() { // from class: zj0.r
                    public final Object invoke(Object obj2) {
                        return v.p(dVar3, (bb.e.c.b) obj2);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: zj0.r
                    public final Object invoke(Object obj2) {
                        return v.p(dVar3, (bb.e.c.b) obj2);
                    }
                };
                composerD.I(objO4);
            }
            int i13 = i3 << 3;
            composer2 = composerD;
            bb.b.c(fVarA, str4, sVarA4, modifier5, dVarB, dVar3, (d) null, function7, function8, (Function1) objO4, (y1.e) null, hVar3, 0.0f, j0Var4, 0, false, composer2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i13) | (i13 & 458752), (i3 >> 3) & 112, 54336);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str3 = str4;
            modifier3 = modifier5;
            dVar4 = dVarB;
            dVar5 = dVar3;
            hVar2 = hVar3;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            hVar2 = hVarD;
            dVar4 = dVarB;
            dVar5 = dVar3;
            str3 = str2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.s
                public final Object invoke(Object obj2, Object obj3) {
                    return v.q(modifier3, obj, hVar2, dVar4, dVar5, str3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean l(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void m(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(bb.e.c.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "it");
        a.log(Level.INFO, "loading");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Object obj, o1 o1Var, bb.e.c.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        a.log(Level.INFO, "Success: " + obj);
        m(o1Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(d dVar, bb.e.c.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        a.log(Level.WARNING, dVar + ": " + bVar.d().a().getMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Modifier modifier, Object obj, h hVar, d dVar, d dVar2, String str, int i, int i2, Composer composer, int i3) {
        k(modifier, obj, hVar, dVar, dVar2, str, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:102:0x0139  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0148  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0162  */
    /* JADX WARN: Code duplicated, block: B:118:0x016b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0170  */
    /* JADX WARN: Code duplicated, block: B:122:0x0174  */
    /* JADX WARN: Code duplicated, block: B:124:0x017c  */
    /* JADX WARN: Code duplicated, block: B:128:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:135:0x019e  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:153:0x01db  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:163:0x0201  */
    /* JADX WARN: Code duplicated, block: B:164:0x0204  */
    /* JADX WARN: Code duplicated, block: B:166:0x0208  */
    /* JADX WARN: Code duplicated, block: B:167:0x020b  */
    /* JADX WARN: Code duplicated, block: B:169:0x020f  */
    /* JADX WARN: Code duplicated, block: B:171:0x021b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0226  */
    /* JADX WARN: Code duplicated, block: B:175:0x022a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0238  */
    /* JADX WARN: Code duplicated, block: B:179:0x0249  */
    /* JADX WARN: Code duplicated, block: B:180:0x0254  */
    /* JADX WARN: Code duplicated, block: B:183:0x0262  */
    /* JADX WARN: Code duplicated, block: B:186:0x0277  */
    /* JADX WARN: Code duplicated, block: B:187:0x0286  */
    /* JADX WARN: Code duplicated, block: B:190:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:198:0x0309  */
    /* JADX WARN: Code duplicated, block: B:201:0x031f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0335  */
    /* JADX WARN: Code duplicated, block: B:205:0x0347  */
    /* JADX WARN: Code duplicated, block: B:208:0x037e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0380  */
    /* JADX WARN: Code duplicated, block: B:212:0x0387  */
    /* JADX WARN: Code duplicated, block: B:216:0x0397  */
    /* JADX WARN: Code duplicated, block: B:219:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:220:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:223:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:227:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:230:0x0401  */
    /* JADX WARN: Code duplicated, block: B:231:0x0403  */
    /* JADX WARN: Code duplicated, block: B:234:0x040b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0411  */
    /* JADX WARN: Code duplicated, block: B:239:0x048b  */
    /* JADX WARN: Code duplicated, block: B:240:0x048d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0491  */
    /* JADX WARN: Code duplicated, block: B:243:0x0493  */
    /* JADX WARN: Code duplicated, block: B:246:0x049e  */
    /* JADX WARN: Code duplicated, block: B:247:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:250:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:253:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:255:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:260:0x0508  */
    /* JADX WARN: Code duplicated, block: B:263:0x0518  */
    /* JADX WARN: Code duplicated, block: B:264:0x052b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0533  */
    /* JADX WARN: Code duplicated, block: B:268:0x0558  */
    /* JADX WARN: Code duplicated, block: B:271:0x056d  */
    /* JADX WARN: Code duplicated, block: B:275:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:277:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:280:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0112  */
    /* JADX WARN: Code duplicated, block: B:92:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    public static final void r(Modifier modifier, Object obj, h hVar, d dVar, d dVar2, String str, final boolean z, final boolean z2, final boolean z3, final long j, Function3<? super Float, ? super e, ? super Float, Unit> function3, Function0<Unit> function0, float f, Composer composer, final int i, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        h hVar2;
        d dVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z4;
        final Function3<? super Float, ? super e, ? super Float, Unit> function4;
        final Function0<Unit> function1;
        final float f2;
        final h hVar3;
        final d dVar4;
        Composer composer2;
        final Modifier modifier3;
        final d dVar5;
        final String str2;
        d3 d3VarF;
        Modifier modifier4;
        h hVarE;
        d dVarB;
        d dVar6;
        String str3;
        Function3<? super Float, ? super e, ? super Float, Unit> function5;
        Function0<Unit> function2;
        d dVar7;
        final Function0<Unit> function6;
        String str4;
        Function3<? super Float, ? super e, ? super Float, Unit> function7;
        float f3;
        Object objO;
        Object objO2;
        Composer.a aVar;
        m mVar;
        Object objO3;
        final o1 o1Var;
        Modifier modifier5;
        final float f4;
        d dVar8;
        String str5;
        Context context;
        int i17;
        int i18;
        Object objO4;
        final l1 l1Var;
        Object objO5;
        l1 l1Var2;
        Object objO6;
        int i19;
        o1 o1Var2;
        Object objO7;
        o1 o1Var3;
        boolean z5;
        Object objO8;
        int i20;
        int i21;
        boolean z6;
        Object objO9;
        final l1 l1Var3;
        final o1 o1Var4;
        boolean z7;
        Object objO10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objO11;
        Composer composer3;
        float f5;
        f fVar;
        final o1 o1Var5;
        Object objO12;
        f fVarA;
        f fVar2;
        Object objO13;
        h hVar4;
        d dVar9;
        int i22;
        int i23;
        int i24;
        int i25;
        Composer composerD = composer.D(-781359214);
        int i26 = i3 & 1;
        if (i26 != 0) {
            i4 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i4 = i;
        }
        int i27 = i4;
        if ((i & 48) == 0) {
            i5 = i27 | (composerD.R(obj) ? 32 : 16);
        } else {
            i5 = i27;
        }
        int i28 = i3 & 4;
        if (i28 == 0) {
            if ((i & 384) == 0) {
                hVar2 = hVar;
                i5 |= composerD.changed(hVar2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    dVar3 = dVar;
                    int i29 = composerD.R(dVar3) ? 2048 : 1024;
                    i5 |= i29;
                } else {
                    dVar3 = dVar;
                }
                i5 |= i29;
            } else {
                dVar3 = dVar;
            }
            if ((i & 24576) != 0) {
                i5 |= ((i3 & 16) == 0 || !composerD.R(dVar2)) ? 8192 : 16384;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                i5 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.changed(str)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            i8 = i5;
            if ((i & 1572864) == 0) {
                if (composerD.w(z)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i9 = i8 | i25;
            } else {
                i9 = i8;
            }
            if ((i & 12582912) == 0) {
                if (composerD.w(z2)) {
                    i24 = 8388608;
                } else {
                    i24 = 4194304;
                }
                i9 |= i24;
            }
            if ((i & 100663296) == 0) {
                if (composerD.w(z3)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i9 |= i23;
            }
            if ((i & 805306368) == 0) {
                if (composerD.A(j)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i9 |= i22;
            }
            i10 = i9;
            i11 = i3 & 1024;
            if (i11 != 0) {
                i12 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.R(function3)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i2 | i13;
            } else {
                i12 = i2;
            }
            i14 = i3 & 2048;
            if (i14 != 0) {
                i12 |= 48;
            } else if ((i2 & 48) != 0) {
                i12 |= composerD.R(function0) ? 32 : 16;
            }
            i15 = i12;
            i16 = i3 & 4096;
            if (i16 != 0) {
                if ((i2 & 384) == 0) {
                    i15 |= composerD.x(f) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                }
                if ((i10 & 306783379) == 306783378 || (i15 & 147) != 146) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerD.g(z4, i10 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i26 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            hVarE = h.a.e();
                        } else {
                            hVarE = hVar2;
                        }
                        if ((i3 & 8) != 0) {
                            dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                            i10 &= -7169;
                        } else {
                            dVarB = dVar3;
                        }
                        if ((i3 & 16) != 0) {
                            i10 = (-57345) & i10;
                            dVar6 = dVarB;
                        } else {
                            dVar6 = dVar2;
                        }
                        if (i6 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i11 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i14 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function0() { // from class: zj0.j
                                    public final Object invoke() {
                                        return v.s();
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function0) objO;
                        } else {
                            function2 = function0;
                        }
                        if (i16 != 0) {
                            function6 = function2;
                            f3 = 4.0f;
                            dVar7 = dVar6;
                            str4 = str3;
                            function7 = function5;
                        } else {
                            dVar7 = dVar6;
                            function6 = function2;
                            str4 = str3;
                            function7 = function5;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                        }
                        objO2 = composerD.O();
                        aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = l.a();
                            composerD.I(objO2);
                        }
                        mVar = (m) objO2;
                        objO3 = composerD.O();
                        if (objO3 == aVar.a()) {
                            o1 o1VarI = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                            composerD.I(o1VarI);
                            objO3 = o1VarI;
                        }
                        o1Var = (o1) objO3;
                        if (!z || z2 || z3) {
                            modifier5 = modifier4;
                            h hVar5 = hVarE;
                            d dVar10 = dVarB;
                            f4 = f3;
                            dVar8 = dVar7;
                            str5 = str4;
                            composerD.v(1251455412);
                            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                            i17 = (int) (j >> 32);
                            i18 = (int) (4294967295L & j);
                            objO4 = composerD.O();
                            if (objO4 == aVar.a()) {
                                objO4 = c2.a(1.0f);
                                composerD.I(objO4);
                            }
                            l1Var = (l1) objO4;
                            objO5 = composerD.O();
                            if (objO5 == aVar.a()) {
                                objO5 = c2.a(0.0f);
                                composerD.I(objO5);
                            }
                            l1Var2 = (l1) objO5;
                            objO6 = composerD.O();
                            if (objO6 == aVar.a()) {
                                i19 = 2;
                                objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                                composerD.I(objO6);
                            } else {
                                i19 = 2;
                            }
                            o1Var2 = (o1) objO6;
                            objO7 = composerD.O();
                            if (objO7 == aVar.a()) {
                                o1 o1VarI2 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                                composerD.I(o1VarI2);
                                objO7 = o1VarI2;
                            }
                            o1Var3 = (o1) objO7;
                            Float fValueOf = Float.valueOf(F(l1Var));
                            Float fValueOf2 = Float.valueOf(H(l1Var2));
                            e eVarD = e.d(u(o1Var2));
                            if ((i15 & 14) == 4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objO8 = composerD.O();
                            if (z5 || objO8 == aVar.a()) {
                                objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                                composerD.I(objO8);
                            }
                            i20 = i10;
                            q0.e(fValueOf, fValueOf2, eVarD, (Function2) objO8, composerD, 0);
                            s sVarA = c.a(context);
                            Modifier modifierB = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                            i21 = i15 & 896;
                            if (i21 == 256) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objO9 = composerD.O();
                            if (!z6 || objO9 == aVar.a()) {
                                l1Var3 = l1Var2;
                                o1Var4 = o1Var2;
                                objO9 = new Function0() { // from class: zj0.k
                                    public final Object invoke() {
                                        return v.y(f4, l1Var, l1Var3, o1Var4);
                                    }
                                };
                                composerD.I(objO9);
                            } else {
                                l1Var3 = l1Var2;
                                o1Var4 = o1Var2;
                            }
                            Function0 function8 = (Function0) objO9;
                            if ((i15 & 112) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO10 = composerD.O();
                            if (z7 || objO10 == aVar.a()) {
                                objO10 = new Function0() { // from class: zj0.l
                                    public final Object invoke() {
                                        return v.z(function6);
                                    }
                                };
                                composerD.I(objO10);
                            }
                            Modifier modifierE = w0.e(z.l(modifierB, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function8, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                            Unit unit = Unit.INSTANCE;
                            if ((i20 & 3670016) == 1048576) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (i21 == 256) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean z12 = z9 | z8;
                            if ((i20 & 29360128) == 8388608) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z12 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                            objO11 = composerD.O();
                            if (!z11 || objO11 == aVar.a()) {
                                composer3 = composerD;
                                f5 = f4;
                                fVar = null;
                                o1Var5 = o1Var3;
                                a aVar2 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                                composer3.I(aVar2);
                                objO11 = aVar2;
                            } else {
                                composer3 = composerD;
                                f5 = f4;
                                fVar = null;
                                o1Var5 = o1Var3;
                            }
                            Modifier modifierC = t0.c(modifierE, unit, (PointerInputEventHandler) objO11);
                            objO12 = composer3.O();
                            if (objO12 == aVar.a()) {
                                objO12 = new Function1() { // from class: zj0.m
                                    public final Object invoke(Object obj2) {
                                        return v.A(o1Var5, (r) obj2);
                                    }
                                };
                                composer3.I(objO12);
                            }
                            Modifier modifierA = androidx.compose.ui.layout.s.a(modifierC, (Function1) objO12);
                            if (obj != 0) {
                                fVarA = g.a(new f.a(context).c(obj), true).a();
                            } else {
                                fVarA = fVar;
                            }
                            if (D(o1Var)) {
                                composer3.v(1254537803);
                                composer3.t();
                                fVar2 = fVar;
                            } else {
                                composer3.v(733203349);
                                f fVarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                                composer3.t();
                                fVar2 = fVarB;
                            }
                            objO13 = composer3.O();
                            if (objO13 == aVar.a()) {
                                objO13 = new Function1() { // from class: zj0.n
                                    public final Object invoke(Object obj2) {
                                        return v.B(o1Var, (bb.e.c.d) obj2);
                                    }
                                };
                                composer3.I(objO13);
                            }
                            int i30 = i20 << 3;
                            hVar4 = hVar5;
                            Composer composer4 = composer3;
                            dVar9 = dVar10;
                            bb.b.c(fVarA, str5, sVarA, modifierA, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer4, ((i20 >> 12) & 112) | 100663296 | (57344 & i30) | (i30 & 458752), (i20 >> 3) & 112, 54976);
                            composerD = composer4;
                            composerD.t();
                        } else {
                            composerD.v(1251111064);
                            d dVar11 = dVarB;
                            h hVar6 = hVarE;
                            Modifier modifier6 = modifier4;
                            k(modifier6, obj, hVar6, dVar11, null, str4, composerD, 466942 & i10, 16);
                            modifier5 = modifier6;
                            dVar8 = dVar7;
                            str5 = str4;
                            composerD.t();
                            obj = obj;
                            function6 = function6;
                            f5 = f3;
                            hVar4 = hVar6;
                            dVar9 = dVar11;
                            function7 = function7;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        f2 = f5;
                        composer2 = composerD;
                        str2 = str5;
                        dVar4 = dVar9;
                        hVar3 = hVar4;
                        function1 = function6;
                        modifier3 = modifier5;
                        dVar5 = dVar8;
                        function4 = function7;
                    } else {
                        composerD.r();
                        if ((i3 & 8) != 0) {
                            i10 &= -7169;
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                        }
                        dVar7 = dVar2;
                        function7 = function3;
                        function6 = function0;
                        hVarE = hVar2;
                        dVarB = dVar3;
                        modifier4 = modifier2;
                        str4 = str;
                    }
                    f3 = f;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                    }
                    objO2 = composerD.O();
                    aVar = Composer.a;
                    if (objO2 == aVar.a()) {
                        objO2 = l.a();
                        composerD.I(objO2);
                    }
                    mVar = (m) objO2;
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        o1 o1VarI3 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(o1VarI3);
                        objO3 = o1VarI3;
                    }
                    o1Var = (o1) objO3;
                    if (z) {
                        modifier5 = modifier4;
                        h hVar7 = hVarE;
                        d dVar12 = dVarB;
                        f4 = f3;
                        dVar8 = dVar7;
                        str5 = str4;
                        composerD.v(1251455412);
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        i17 = (int) (j >> 32);
                        i18 = (int) (4294967295L & j);
                        objO4 = composerD.O();
                        if (objO4 == aVar.a()) {
                            objO4 = c2.a(1.0f);
                            composerD.I(objO4);
                        }
                        l1Var = (l1) objO4;
                        objO5 = composerD.O();
                        if (objO5 == aVar.a()) {
                            objO5 = c2.a(0.0f);
                            composerD.I(objO5);
                        }
                        l1Var2 = (l1) objO5;
                        objO6 = composerD.O();
                        if (objO6 == aVar.a()) {
                            i19 = 2;
                            objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                            composerD.I(objO6);
                        } else {
                            i19 = 2;
                        }
                        o1Var2 = (o1) objO6;
                        objO7 = composerD.O();
                        if (objO7 == aVar.a()) {
                            o1 o1VarI4 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                            composerD.I(o1VarI4);
                            objO7 = o1VarI4;
                        }
                        o1Var3 = (o1) objO7;
                        Float fValueOf3 = Float.valueOf(F(l1Var));
                        Float fValueOf4 = Float.valueOf(H(l1Var2));
                        e eVarD2 = e.d(u(o1Var2));
                        if ((i15 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO8 = composerD.O();
                        if (z5) {
                            objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                            composerD.I(objO8);
                        } else {
                            objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                            composerD.I(objO8);
                        }
                        i20 = i10;
                        q0.e(fValueOf3, fValueOf4, eVarD2, (Function2) objO8, composerD, 0);
                        s sVarA2 = c.a(context);
                        Modifier modifierB2 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                        i21 = i15 & 896;
                        if (i21 == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO9 = composerD.O();
                        if (z6) {
                            l1Var3 = l1Var2;
                            o1Var4 = o1Var2;
                            objO9 = new Function0() { // from class: zj0.k
                                public final Object invoke() {
                                    return v.y(f4, l1Var, l1Var3, o1Var4);
                                }
                            };
                            composerD.I(objO9);
                        } else {
                            l1Var3 = l1Var2;
                            o1Var4 = o1Var2;
                            objO9 = new Function0() { // from class: zj0.k
                                public final Object invoke() {
                                    return v.y(f4, l1Var, l1Var3, o1Var4);
                                }
                            };
                            composerD.I(objO9);
                        }
                        Function0 function9 = (Function0) objO9;
                        if ((i15 & 112) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO10 = composerD.O();
                        if (z7) {
                            objO10 = new Function0() { // from class: zj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            composerD.I(objO10);
                        } else {
                            objO10 = new Function0() { // from class: zj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            composerD.I(objO10);
                        }
                        Modifier modifierE2 = w0.e(z.l(modifierB2, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function9, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                        Unit unit2 = Unit.INSTANCE;
                        if ((i20 & 3670016) == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (i21 == 256) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z13 = z9 | z8;
                        if ((i20 & 29360128) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z13 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                        objO11 = composerD.O();
                        if (z11) {
                            composer3 = composerD;
                            f5 = f4;
                            fVar = null;
                            o1Var5 = o1Var3;
                            a aVar3 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                            composer3.I(aVar3);
                            objO11 = aVar3;
                        } else {
                            composer3 = composerD;
                            f5 = f4;
                            fVar = null;
                            o1Var5 = o1Var3;
                            a aVar4 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                            composer3.I(aVar4);
                            objO11 = aVar4;
                        }
                        Modifier modifierC2 = t0.c(modifierE2, unit2, (PointerInputEventHandler) objO11);
                        objO12 = composer3.O();
                        if (objO12 == aVar.a()) {
                            objO12 = new Function1() { // from class: zj0.m
                                public final Object invoke(Object obj2) {
                                    return v.A(o1Var5, (r) obj2);
                                }
                            };
                            composer3.I(objO12);
                        }
                        Modifier modifierA2 = androidx.compose.ui.layout.s.a(modifierC2, (Function1) objO12);
                        if (obj != 0) {
                            fVarA = g.a(new f.a(context).c(obj), true).a();
                        } else {
                            fVarA = fVar;
                        }
                        if (D(o1Var)) {
                            composer3.v(733203349);
                            f fVarB2 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                            composer3.t();
                            fVar2 = fVarB2;
                        } else {
                            composer3.v(1254537803);
                            composer3.t();
                            fVar2 = fVar;
                        }
                        objO13 = composer3.O();
                        if (objO13 == aVar.a()) {
                            objO13 = new Function1() { // from class: zj0.n
                                public final Object invoke(Object obj2) {
                                    return v.B(o1Var, (bb.e.c.d) obj2);
                                }
                            };
                            composer3.I(objO13);
                        }
                        int i31 = i20 << 3;
                        hVar4 = hVar7;
                        Composer composer5 = composer3;
                        dVar9 = dVar12;
                        bb.b.c(fVarA, str5, sVarA2, modifierA2, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer5, ((i20 >> 12) & 112) | 100663296 | (57344 & i31) | (i31 & 458752), (i20 >> 3) & 112, 54976);
                        composerD = composer5;
                        composerD.t();
                    } else {
                        modifier5 = modifier4;
                        h hVar8 = hVarE;
                        d dVar13 = dVarB;
                        f4 = f3;
                        dVar8 = dVar7;
                        str5 = str4;
                        composerD.v(1251455412);
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        i17 = (int) (j >> 32);
                        i18 = (int) (4294967295L & j);
                        objO4 = composerD.O();
                        if (objO4 == aVar.a()) {
                            objO4 = c2.a(1.0f);
                            composerD.I(objO4);
                        }
                        l1Var = (l1) objO4;
                        objO5 = composerD.O();
                        if (objO5 == aVar.a()) {
                            objO5 = c2.a(0.0f);
                            composerD.I(objO5);
                        }
                        l1Var2 = (l1) objO5;
                        objO6 = composerD.O();
                        if (objO6 == aVar.a()) {
                            i19 = 2;
                            objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                            composerD.I(objO6);
                        } else {
                            i19 = 2;
                        }
                        o1Var2 = (o1) objO6;
                        objO7 = composerD.O();
                        if (objO7 == aVar.a()) {
                            o1 o1VarI5 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                            composerD.I(o1VarI5);
                            objO7 = o1VarI5;
                        }
                        o1Var3 = (o1) objO7;
                        Float fValueOf5 = Float.valueOf(F(l1Var));
                        Float fValueOf6 = Float.valueOf(H(l1Var2));
                        e eVarD3 = e.d(u(o1Var2));
                        if ((i15 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO8 = composerD.O();
                        if (z5) {
                            objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                            composerD.I(objO8);
                        } else {
                            objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                            composerD.I(objO8);
                        }
                        i20 = i10;
                        q0.e(fValueOf5, fValueOf6, eVarD3, (Function2) objO8, composerD, 0);
                        s sVarA3 = c.a(context);
                        Modifier modifierB3 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                        i21 = i15 & 896;
                        if (i21 == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO9 = composerD.O();
                        if (z6) {
                            l1Var3 = l1Var2;
                            o1Var4 = o1Var2;
                            objO9 = new Function0() { // from class: zj0.k
                                public final Object invoke() {
                                    return v.y(f4, l1Var, l1Var3, o1Var4);
                                }
                            };
                            composerD.I(objO9);
                        } else {
                            l1Var3 = l1Var2;
                            o1Var4 = o1Var2;
                            objO9 = new Function0() { // from class: zj0.k
                                public final Object invoke() {
                                    return v.y(f4, l1Var, l1Var3, o1Var4);
                                }
                            };
                            composerD.I(objO9);
                        }
                        Function0 function10 = (Function0) objO9;
                        if ((i15 & 112) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO10 = composerD.O();
                        if (z7) {
                            objO10 = new Function0() { // from class: zj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            composerD.I(objO10);
                        } else {
                            objO10 = new Function0() { // from class: zj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            composerD.I(objO10);
                        }
                        Modifier modifierE3 = w0.e(z.l(modifierB3, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function10, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                        Unit unit3 = Unit.INSTANCE;
                        if ((i20 & 3670016) == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (i21 == 256) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z14 = z9 | z8;
                        if ((i20 & 29360128) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z14 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                        objO11 = composerD.O();
                        if (z11) {
                            composer3 = composerD;
                            f5 = f4;
                            fVar = null;
                            o1Var5 = o1Var3;
                            a aVar5 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                            composer3.I(aVar5);
                            objO11 = aVar5;
                        } else {
                            composer3 = composerD;
                            f5 = f4;
                            fVar = null;
                            o1Var5 = o1Var3;
                            a aVar6 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                            composer3.I(aVar6);
                            objO11 = aVar6;
                        }
                        Modifier modifierC3 = t0.c(modifierE3, unit3, (PointerInputEventHandler) objO11);
                        objO12 = composer3.O();
                        if (objO12 == aVar.a()) {
                            objO12 = new Function1() { // from class: zj0.m
                                public final Object invoke(Object obj2) {
                                    return v.A(o1Var5, (r) obj2);
                                }
                            };
                            composer3.I(objO12);
                        }
                        Modifier modifierA3 = androidx.compose.ui.layout.s.a(modifierC3, (Function1) objO12);
                        if (obj != 0) {
                            fVarA = g.a(new f.a(context).c(obj), true).a();
                        } else {
                            fVarA = fVar;
                        }
                        if (D(o1Var)) {
                            composer3.v(733203349);
                            f fVarB3 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                            composer3.t();
                            fVar2 = fVarB3;
                        } else {
                            composer3.v(1254537803);
                            composer3.t();
                            fVar2 = fVar;
                        }
                        objO13 = composer3.O();
                        if (objO13 == aVar.a()) {
                            objO13 = new Function1() { // from class: zj0.n
                                public final Object invoke(Object obj2) {
                                    return v.B(o1Var, (bb.e.c.d) obj2);
                                }
                            };
                            composer3.I(objO13);
                        }
                        int i32 = i20 << 3;
                        hVar4 = hVar8;
                        Composer composer6 = composer3;
                        dVar9 = dVar13;
                        bb.b.c(fVarA, str5, sVarA3, modifierA3, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer6, ((i20 >> 12) & 112) | 100663296 | (57344 & i32) | (i32 & 458752), (i20 >> 3) & 112, 54976);
                        composerD = composer6;
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    f2 = f5;
                    composer2 = composerD;
                    str2 = str5;
                    dVar4 = dVar9;
                    hVar3 = hVar4;
                    function1 = function6;
                    modifier3 = modifier5;
                    dVar5 = dVar8;
                    function4 = function7;
                } else {
                    obj = obj;
                    composerD.r();
                    function4 = function3;
                    function1 = function0;
                    f2 = f;
                    hVar3 = hVar2;
                    dVar4 = dVar3;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    dVar5 = dVar2;
                    str2 = str;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final Object obj2 = obj;
                    d3VarF.a(new Function2() { // from class: zj0.o
                        public final Object invoke(Object obj3, Object obj4) {
                            return v.C(modifier3, obj2, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }
            i15 |= 384;
            if ((i10 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i10 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i26 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                        i10 &= -7169;
                    } else {
                        dVarB = dVar3;
                    }
                    if ((i3 & 16) != 0) {
                        i10 = (-57345) & i10;
                        dVar6 = dVarB;
                    } else {
                        dVar6 = dVar2;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i11 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i14 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: zj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i16 != 0) {
                        function6 = function2;
                        f3 = 4.0f;
                        dVar7 = dVar6;
                        str4 = str3;
                        function7 = function5;
                    } else {
                        dVar7 = dVar6;
                        function6 = function2;
                        str4 = str3;
                        function7 = function5;
                        f3 = f;
                    }
                } else {
                    if (i26 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                        i10 &= -7169;
                    } else {
                        dVarB = dVar3;
                    }
                    if ((i3 & 16) != 0) {
                        i10 = (-57345) & i10;
                        dVar6 = dVarB;
                    } else {
                        dVar6 = dVar2;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i11 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i14 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: zj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i16 != 0) {
                        function6 = function2;
                        f3 = 4.0f;
                        dVar7 = dVar6;
                        str4 = str3;
                        function7 = function5;
                    } else {
                        dVar7 = dVar6;
                        function6 = function2;
                        str4 = str3;
                        function7 = function5;
                        f3 = f;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                mVar = (m) objO2;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    o1 o1VarI6 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(o1VarI6);
                    objO3 = o1VarI6;
                }
                o1Var = (o1) objO3;
                if (z) {
                    modifier5 = modifier4;
                    h hVar9 = hVarE;
                    d dVar14 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    composerD.v(1251455412);
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = c2.a(1.0f);
                        composerD.I(objO4);
                    }
                    l1Var = (l1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == aVar.a()) {
                        objO5 = c2.a(0.0f);
                        composerD.I(objO5);
                    }
                    l1Var2 = (l1) objO5;
                    objO6 = composerD.O();
                    if (objO6 == aVar.a()) {
                        i19 = 2;
                        objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                        composerD.I(objO6);
                    } else {
                        i19 = 2;
                    }
                    o1Var2 = (o1) objO6;
                    objO7 = composerD.O();
                    if (objO7 == aVar.a()) {
                        o1 o1VarI7 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                        composerD.I(o1VarI7);
                        objO7 = o1VarI7;
                    }
                    o1Var3 = (o1) objO7;
                    Float fValueOf7 = Float.valueOf(F(l1Var));
                    Float fValueOf8 = Float.valueOf(H(l1Var2));
                    e eVarD4 = e.d(u(o1Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO8 = composerD.O();
                    if (z5) {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    } else {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    }
                    i20 = i10;
                    q0.e(fValueOf7, fValueOf8, eVarD4, (Function2) objO8, composerD, 0);
                    s sVarA4 = c.a(context);
                    Modifier modifierB4 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO9 = composerD.O();
                    if (z6) {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    Function0 function11 = (Function0) objO9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO10 = composerD.O();
                    if (z7) {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    } else {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    }
                    Modifier modifierE4 = w0.e(z.l(modifierB4, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function11, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                    Unit unit4 = Unit.INSTANCE;
                    if ((i20 & 3670016) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i21 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z15 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z15 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                    objO11 = composerD.O();
                    if (z11) {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar7 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar7);
                        objO11 = aVar7;
                    } else {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar8 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar8);
                        objO11 = aVar8;
                    }
                    Modifier modifierC4 = t0.c(modifierE4, unit4, (PointerInputEventHandler) objO11);
                    objO12 = composer3.O();
                    if (objO12 == aVar.a()) {
                        objO12 = new Function1() { // from class: zj0.m
                            public final Object invoke(Object obj3) {
                                return v.A(o1Var5, (r) obj3);
                            }
                        };
                        composer3.I(objO12);
                    }
                    Modifier modifierA4 = androidx.compose.ui.layout.s.a(modifierC4, (Function1) objO12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(o1Var)) {
                        composer3.v(733203349);
                        f fVarB4 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        composer3.t();
                        fVar2 = fVarB4;
                    } else {
                        composer3.v(1254537803);
                        composer3.t();
                        fVar2 = fVar;
                    }
                    objO13 = composer3.O();
                    if (objO13 == aVar.a()) {
                        objO13 = new Function1() { // from class: zj0.n
                            public final Object invoke(Object obj3) {
                                return v.B(o1Var, (bb.e.c.d) obj3);
                            }
                        };
                        composer3.I(objO13);
                    }
                    int i33 = i20 << 3;
                    hVar4 = hVar9;
                    Composer composer7 = composer3;
                    dVar9 = dVar14;
                    bb.b.c(fVarA, str5, sVarA4, modifierA4, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer7, ((i20 >> 12) & 112) | 100663296 | (57344 & i33) | (i33 & 458752), (i20 >> 3) & 112, 54976);
                    composerD = composer7;
                    composerD.t();
                } else {
                    modifier5 = modifier4;
                    h hVar10 = hVarE;
                    d dVar15 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    composerD.v(1251455412);
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = c2.a(1.0f);
                        composerD.I(objO4);
                    }
                    l1Var = (l1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == aVar.a()) {
                        objO5 = c2.a(0.0f);
                        composerD.I(objO5);
                    }
                    l1Var2 = (l1) objO5;
                    objO6 = composerD.O();
                    if (objO6 == aVar.a()) {
                        i19 = 2;
                        objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                        composerD.I(objO6);
                    } else {
                        i19 = 2;
                    }
                    o1Var2 = (o1) objO6;
                    objO7 = composerD.O();
                    if (objO7 == aVar.a()) {
                        o1 o1VarI8 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                        composerD.I(o1VarI8);
                        objO7 = o1VarI8;
                    }
                    o1Var3 = (o1) objO7;
                    Float fValueOf9 = Float.valueOf(F(l1Var));
                    Float fValueOf10 = Float.valueOf(H(l1Var2));
                    e eVarD5 = e.d(u(o1Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO8 = composerD.O();
                    if (z5) {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    } else {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    }
                    i20 = i10;
                    q0.e(fValueOf9, fValueOf10, eVarD5, (Function2) objO8, composerD, 0);
                    s sVarA5 = c.a(context);
                    Modifier modifierB5 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO9 = composerD.O();
                    if (z6) {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    Function0 function12 = (Function0) objO9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO10 = composerD.O();
                    if (z7) {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    } else {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    }
                    Modifier modifierE5 = w0.e(z.l(modifierB5, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function12, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                    Unit unit5 = Unit.INSTANCE;
                    if ((i20 & 3670016) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i21 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z16 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z16 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                    objO11 = composerD.O();
                    if (z11) {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar9 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar9);
                        objO11 = aVar9;
                    } else {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar10 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar10);
                        objO11 = aVar10;
                    }
                    Modifier modifierC5 = t0.c(modifierE5, unit5, (PointerInputEventHandler) objO11);
                    objO12 = composer3.O();
                    if (objO12 == aVar.a()) {
                        objO12 = new Function1() { // from class: zj0.m
                            public final Object invoke(Object obj3) {
                                return v.A(o1Var5, (r) obj3);
                            }
                        };
                        composer3.I(objO12);
                    }
                    Modifier modifierA5 = androidx.compose.ui.layout.s.a(modifierC5, (Function1) objO12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(o1Var)) {
                        composer3.v(733203349);
                        f fVarB5 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        composer3.t();
                        fVar2 = fVarB5;
                    } else {
                        composer3.v(1254537803);
                        composer3.t();
                        fVar2 = fVar;
                    }
                    objO13 = composer3.O();
                    if (objO13 == aVar.a()) {
                        objO13 = new Function1() { // from class: zj0.n
                            public final Object invoke(Object obj3) {
                                return v.B(o1Var, (bb.e.c.d) obj3);
                            }
                        };
                        composer3.I(objO13);
                    }
                    int i34 = i20 << 3;
                    hVar4 = hVar10;
                    Composer composer8 = composer3;
                    dVar9 = dVar15;
                    bb.b.c(fVarA, str5, sVarA5, modifierA5, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer8, ((i20 >> 12) & 112) | 100663296 | (57344 & i34) | (i34 & 458752), (i20 >> 3) & 112, 54976);
                    composerD = composer8;
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                f2 = f5;
                composer2 = composerD;
                str2 = str5;
                dVar4 = dVar9;
                hVar3 = hVar4;
                function1 = function6;
                modifier3 = modifier5;
                dVar5 = dVar8;
                function4 = function7;
            } else {
                obj = obj;
                composerD.r();
                function4 = function3;
                function1 = function0;
                f2 = f;
                hVar3 = hVar2;
                dVar4 = dVar3;
                composer2 = composerD;
                modifier3 = modifier2;
                dVar5 = dVar2;
                str2 = str;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final Object obj3 = obj;
                d3VarF.a(new Function2() { // from class: zj0.o
                    public final Object invoke(Object obj4, Object obj5) {
                        return v.C(modifier3, obj3, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        hVar2 = hVar;
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0) {
                dVar3 = dVar;
                if (composerD.R(dVar3)) {
                }
                i5 |= i29;
            } else {
                dVar3 = dVar;
            }
            i5 |= i29;
        } else {
            dVar3 = dVar;
        }
        if ((i & 24576) != 0) {
            i5 |= ((i3 & 16) == 0 || !composerD.R(dVar2)) ? 8192 : 16384;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            i5 |= 196608;
        } else if ((i & 196608) == 0) {
            if (composerD.changed(str)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i5 |= i7;
        }
        i8 = i5;
        if ((i & 1572864) == 0) {
            if (composerD.w(z)) {
                i25 = 1048576;
            } else {
                i25 = 524288;
            }
            i9 = i8 | i25;
        } else {
            i9 = i8;
        }
        if ((i & 12582912) == 0) {
            if (composerD.w(z2)) {
                i24 = 8388608;
            } else {
                i24 = 4194304;
            }
            i9 |= i24;
        }
        if ((i & 100663296) == 0) {
            if (composerD.w(z3)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i9 |= i23;
        }
        if ((i & 805306368) == 0) {
            if (composerD.A(j)) {
                i22 = 536870912;
            } else {
                i22 = 268435456;
            }
            i9 |= i22;
        }
        i10 = i9;
        i11 = i3 & 1024;
        if (i11 != 0) {
            i12 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerD.R(function3)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i2 | i13;
        } else {
            i12 = i2;
        }
        i14 = i3 & 2048;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i2 & 48) != 0) {
            i12 |= composerD.R(function0) ? 32 : 16;
        }
        i15 = i12;
        i16 = i3 & 4096;
        if (i16 != 0) {
            if ((i2 & 384) == 0) {
                i15 |= composerD.x(f) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i10 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i10 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i26 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                        i10 &= -7169;
                    } else {
                        dVarB = dVar3;
                    }
                    if ((i3 & 16) != 0) {
                        i10 = (-57345) & i10;
                        dVar6 = dVarB;
                    } else {
                        dVar6 = dVar2;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i11 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i14 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: zj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i16 != 0) {
                        function6 = function2;
                        f3 = 4.0f;
                        dVar7 = dVar6;
                        str4 = str3;
                        function7 = function5;
                    } else {
                        dVar7 = dVar6;
                        function6 = function2;
                        str4 = str3;
                        function7 = function5;
                        f3 = f;
                    }
                } else {
                    if (i26 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                        i10 &= -7169;
                    } else {
                        dVarB = dVar3;
                    }
                    if ((i3 & 16) != 0) {
                        i10 = (-57345) & i10;
                        dVar6 = dVarB;
                    } else {
                        dVar6 = dVar2;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i11 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i14 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: zj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function0) objO;
                    } else {
                        function2 = function0;
                    }
                    if (i16 != 0) {
                        function6 = function2;
                        f3 = 4.0f;
                        dVar7 = dVar6;
                        str4 = str3;
                        function7 = function5;
                    } else {
                        dVar7 = dVar6;
                        function6 = function2;
                        str4 = str3;
                        function7 = function5;
                        f3 = f;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                }
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = l.a();
                    composerD.I(objO2);
                }
                mVar = (m) objO2;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    o1 o1VarI9 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(o1VarI9);
                    objO3 = o1VarI9;
                }
                o1Var = (o1) objO3;
                if (z) {
                    modifier5 = modifier4;
                    h hVar11 = hVarE;
                    d dVar16 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    composerD.v(1251455412);
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = c2.a(1.0f);
                        composerD.I(objO4);
                    }
                    l1Var = (l1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == aVar.a()) {
                        objO5 = c2.a(0.0f);
                        composerD.I(objO5);
                    }
                    l1Var2 = (l1) objO5;
                    objO6 = composerD.O();
                    if (objO6 == aVar.a()) {
                        i19 = 2;
                        objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                        composerD.I(objO6);
                    } else {
                        i19 = 2;
                    }
                    o1Var2 = (o1) objO6;
                    objO7 = composerD.O();
                    if (objO7 == aVar.a()) {
                        o1 o1VarI10 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                        composerD.I(o1VarI10);
                        objO7 = o1VarI10;
                    }
                    o1Var3 = (o1) objO7;
                    Float fValueOf11 = Float.valueOf(F(l1Var));
                    Float fValueOf12 = Float.valueOf(H(l1Var2));
                    e eVarD6 = e.d(u(o1Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO8 = composerD.O();
                    if (z5) {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    } else {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    }
                    i20 = i10;
                    q0.e(fValueOf11, fValueOf12, eVarD6, (Function2) objO8, composerD, 0);
                    s sVarA6 = c.a(context);
                    Modifier modifierB6 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO9 = composerD.O();
                    if (z6) {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    Function0 function13 = (Function0) objO9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO10 = composerD.O();
                    if (z7) {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    } else {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    }
                    Modifier modifierE6 = w0.e(z.l(modifierB6, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function13, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                    Unit unit6 = Unit.INSTANCE;
                    if ((i20 & 3670016) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i21 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z17 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z17 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                    objO11 = composerD.O();
                    if (z11) {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar11 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar11);
                        objO11 = aVar11;
                    } else {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar12 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar12);
                        objO11 = aVar12;
                    }
                    Modifier modifierC6 = t0.c(modifierE6, unit6, (PointerInputEventHandler) objO11);
                    objO12 = composer3.O();
                    if (objO12 == aVar.a()) {
                        objO12 = new Function1() { // from class: zj0.m
                            public final Object invoke(Object obj4) {
                                return v.A(o1Var5, (r) obj4);
                            }
                        };
                        composer3.I(objO12);
                    }
                    Modifier modifierA6 = androidx.compose.ui.layout.s.a(modifierC6, (Function1) objO12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(o1Var)) {
                        composer3.v(733203349);
                        f fVarB6 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        composer3.t();
                        fVar2 = fVarB6;
                    } else {
                        composer3.v(1254537803);
                        composer3.t();
                        fVar2 = fVar;
                    }
                    objO13 = composer3.O();
                    if (objO13 == aVar.a()) {
                        objO13 = new Function1() { // from class: zj0.n
                            public final Object invoke(Object obj4) {
                                return v.B(o1Var, (bb.e.c.d) obj4);
                            }
                        };
                        composer3.I(objO13);
                    }
                    int i35 = i20 << 3;
                    hVar4 = hVar11;
                    Composer composer9 = composer3;
                    dVar9 = dVar16;
                    bb.b.c(fVarA, str5, sVarA6, modifierA6, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer9, ((i20 >> 12) & 112) | 100663296 | (57344 & i35) | (i35 & 458752), (i20 >> 3) & 112, 54976);
                    composerD = composer9;
                    composerD.t();
                } else {
                    modifier5 = modifier4;
                    h hVar12 = hVarE;
                    d dVar17 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    composerD.v(1251455412);
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = c2.a(1.0f);
                        composerD.I(objO4);
                    }
                    l1Var = (l1) objO4;
                    objO5 = composerD.O();
                    if (objO5 == aVar.a()) {
                        objO5 = c2.a(0.0f);
                        composerD.I(objO5);
                    }
                    l1Var2 = (l1) objO5;
                    objO6 = composerD.O();
                    if (objO6 == aVar.a()) {
                        i19 = 2;
                        objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                        composerD.I(objO6);
                    } else {
                        i19 = 2;
                    }
                    o1Var2 = (o1) objO6;
                    objO7 = composerD.O();
                    if (objO7 == aVar.a()) {
                        o1 o1VarI11 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                        composerD.I(o1VarI11);
                        objO7 = o1VarI11;
                    }
                    o1Var3 = (o1) objO7;
                    Float fValueOf13 = Float.valueOf(F(l1Var));
                    Float fValueOf14 = Float.valueOf(H(l1Var2));
                    e eVarD7 = e.d(u(o1Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO8 = composerD.O();
                    if (z5) {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    } else {
                        objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                        composerD.I(objO8);
                    }
                    i20 = i10;
                    q0.e(fValueOf13, fValueOf14, eVarD7, (Function2) objO8, composerD, 0);
                    s sVarA7 = c.a(context);
                    Modifier modifierB7 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO9 = composerD.O();
                    if (z6) {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        l1Var3 = l1Var2;
                        o1Var4 = o1Var2;
                        objO9 = new Function0() { // from class: zj0.k
                            public final Object invoke() {
                                return v.y(f4, l1Var, l1Var3, o1Var4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    Function0 function14 = (Function0) objO9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO10 = composerD.O();
                    if (z7) {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    } else {
                        objO10 = new Function0() { // from class: zj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        composerD.I(objO10);
                    }
                    Modifier modifierE7 = w0.e(z.l(modifierB7, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function14, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                    Unit unit7 = Unit.INSTANCE;
                    if ((i20 & 3670016) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i21 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z18 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z18 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                    objO11 = composerD.O();
                    if (z11) {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar13 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar13);
                        objO11 = aVar13;
                    } else {
                        composer3 = composerD;
                        f5 = f4;
                        fVar = null;
                        o1Var5 = o1Var3;
                        a aVar14 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                        composer3.I(aVar14);
                        objO11 = aVar14;
                    }
                    Modifier modifierC7 = t0.c(modifierE7, unit7, (PointerInputEventHandler) objO11);
                    objO12 = composer3.O();
                    if (objO12 == aVar.a()) {
                        objO12 = new Function1() { // from class: zj0.m
                            public final Object invoke(Object obj4) {
                                return v.A(o1Var5, (r) obj4);
                            }
                        };
                        composer3.I(objO12);
                    }
                    Modifier modifierA7 = androidx.compose.ui.layout.s.a(modifierC7, (Function1) objO12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(o1Var)) {
                        composer3.v(733203349);
                        f fVarB7 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        composer3.t();
                        fVar2 = fVarB7;
                    } else {
                        composer3.v(1254537803);
                        composer3.t();
                        fVar2 = fVar;
                    }
                    objO13 = composer3.O();
                    if (objO13 == aVar.a()) {
                        objO13 = new Function1() { // from class: zj0.n
                            public final Object invoke(Object obj4) {
                                return v.B(o1Var, (bb.e.c.d) obj4);
                            }
                        };
                        composer3.I(objO13);
                    }
                    int i36 = i20 << 3;
                    hVar4 = hVar12;
                    Composer composer10 = composer3;
                    dVar9 = dVar17;
                    bb.b.c(fVarA, str5, sVarA7, modifierA7, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer10, ((i20 >> 12) & 112) | 100663296 | (57344 & i36) | (i36 & 458752), (i20 >> 3) & 112, 54976);
                    composerD = composer10;
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                f2 = f5;
                composer2 = composerD;
                str2 = str5;
                dVar4 = dVar9;
                hVar3 = hVar4;
                function1 = function6;
                modifier3 = modifier5;
                dVar5 = dVar8;
                function4 = function7;
            } else {
                obj = obj;
                composerD.r();
                function4 = function3;
                function1 = function0;
                f2 = f;
                hVar3 = hVar2;
                dVar4 = dVar3;
                composer2 = composerD;
                modifier3 = modifier2;
                dVar5 = dVar2;
                str2 = str;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final Object obj4 = obj;
                d3VarF.a(new Function2() { // from class: zj0.o
                    public final Object invoke(Object obj5, Object obj6) {
                        return v.C(modifier3, obj4, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                });
            }
        }
        i15 |= 384;
        if ((i10 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (composerD.g(z4, i10 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i26 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    hVarE = h.a.e();
                } else {
                    hVarE = hVar2;
                }
                if ((i3 & 8) != 0) {
                    dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                    i10 &= -7169;
                } else {
                    dVarB = dVar3;
                }
                if ((i3 & 16) != 0) {
                    i10 = (-57345) & i10;
                    dVar6 = dVarB;
                } else {
                    dVar6 = dVar2;
                }
                if (i6 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i11 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i14 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: zj0.j
                            public final Object invoke() {
                                return v.s();
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function0) objO;
                } else {
                    function2 = function0;
                }
                if (i16 != 0) {
                    function6 = function2;
                    f3 = 4.0f;
                    dVar7 = dVar6;
                    str4 = str3;
                    function7 = function5;
                } else {
                    dVar7 = dVar6;
                    function6 = function2;
                    str4 = str3;
                    function7 = function5;
                    f3 = f;
                }
            } else {
                if (i26 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    hVarE = h.a.e();
                } else {
                    hVarE = hVar2;
                }
                if ((i3 & 8) != 0) {
                    dVarB = k.k(u7.a, composerD, u7.b).B(composerD, 0);
                    i10 &= -7169;
                } else {
                    dVarB = dVar3;
                }
                if ((i3 & 16) != 0) {
                    i10 = (-57345) & i10;
                    dVar6 = dVarB;
                } else {
                    dVar6 = dVar2;
                }
                if (i6 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i11 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i14 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: zj0.j
                            public final Object invoke() {
                                return v.s();
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function0) objO;
                } else {
                    function2 = function0;
                }
                if (i16 != 0) {
                    function6 = function2;
                    f3 = 4.0f;
                    dVar7 = dVar6;
                    str4 = str3;
                    function7 = function5;
                } else {
                    dVar7 = dVar6;
                    function6 = function2;
                    str4 = str3;
                    function7 = function5;
                    f3 = f;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
            }
            objO2 = composerD.O();
            aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = l.a();
                composerD.I(objO2);
            }
            mVar = (m) objO2;
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                o1 o1VarI12 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(o1VarI12);
                objO3 = o1VarI12;
            }
            o1Var = (o1) objO3;
            if (z) {
                modifier5 = modifier4;
                h hVar13 = hVarE;
                d dVar18 = dVarB;
                f4 = f3;
                dVar8 = dVar7;
                str5 = str4;
                composerD.v(1251455412);
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                i17 = (int) (j >> 32);
                i18 = (int) (4294967295L & j);
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = c2.a(1.0f);
                    composerD.I(objO4);
                }
                l1Var = (l1) objO4;
                objO5 = composerD.O();
                if (objO5 == aVar.a()) {
                    objO5 = c2.a(0.0f);
                    composerD.I(objO5);
                }
                l1Var2 = (l1) objO5;
                objO6 = composerD.O();
                if (objO6 == aVar.a()) {
                    i19 = 2;
                    objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                    composerD.I(objO6);
                } else {
                    i19 = 2;
                }
                o1Var2 = (o1) objO6;
                objO7 = composerD.O();
                if (objO7 == aVar.a()) {
                    o1 o1VarI13 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                    composerD.I(o1VarI13);
                    objO7 = o1VarI13;
                }
                o1Var3 = (o1) objO7;
                Float fValueOf15 = Float.valueOf(F(l1Var));
                Float fValueOf16 = Float.valueOf(H(l1Var2));
                e eVarD8 = e.d(u(o1Var2));
                if ((i15 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO8 = composerD.O();
                if (z5) {
                    objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                    composerD.I(objO8);
                } else {
                    objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                    composerD.I(objO8);
                }
                i20 = i10;
                q0.e(fValueOf15, fValueOf16, eVarD8, (Function2) objO8, composerD, 0);
                s sVarA8 = c.a(context);
                Modifier modifierB8 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                i21 = i15 & 896;
                if (i21 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO9 = composerD.O();
                if (z6) {
                    l1Var3 = l1Var2;
                    o1Var4 = o1Var2;
                    objO9 = new Function0() { // from class: zj0.k
                        public final Object invoke() {
                            return v.y(f4, l1Var, l1Var3, o1Var4);
                        }
                    };
                    composerD.I(objO9);
                } else {
                    l1Var3 = l1Var2;
                    o1Var4 = o1Var2;
                    objO9 = new Function0() { // from class: zj0.k
                        public final Object invoke() {
                            return v.y(f4, l1Var, l1Var3, o1Var4);
                        }
                    };
                    composerD.I(objO9);
                }
                Function0 function15 = (Function0) objO9;
                if ((i15 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO10 = composerD.O();
                if (z7) {
                    objO10 = new Function0() { // from class: zj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    composerD.I(objO10);
                } else {
                    objO10 = new Function0() { // from class: zj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    composerD.I(objO10);
                }
                Modifier modifierE8 = w0.e(z.l(modifierB8, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function15, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                Unit unit8 = Unit.INSTANCE;
                if ((i20 & 3670016) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i21 == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z19 = z9 | z8;
                if ((i20 & 29360128) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z19 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                objO11 = composerD.O();
                if (z11) {
                    composer3 = composerD;
                    f5 = f4;
                    fVar = null;
                    o1Var5 = o1Var3;
                    a aVar15 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                    composer3.I(aVar15);
                    objO11 = aVar15;
                } else {
                    composer3 = composerD;
                    f5 = f4;
                    fVar = null;
                    o1Var5 = o1Var3;
                    a aVar16 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                    composer3.I(aVar16);
                    objO11 = aVar16;
                }
                Modifier modifierC8 = t0.c(modifierE8, unit8, (PointerInputEventHandler) objO11);
                objO12 = composer3.O();
                if (objO12 == aVar.a()) {
                    objO12 = new Function1() { // from class: zj0.m
                        public final Object invoke(Object obj5) {
                            return v.A(o1Var5, (r) obj5);
                        }
                    };
                    composer3.I(objO12);
                }
                Modifier modifierA8 = androidx.compose.ui.layout.s.a(modifierC8, (Function1) objO12);
                if (obj != 0) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = fVar;
                }
                if (D(o1Var)) {
                    composer3.v(733203349);
                    f fVarB8 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                    composer3.t();
                    fVar2 = fVarB8;
                } else {
                    composer3.v(1254537803);
                    composer3.t();
                    fVar2 = fVar;
                }
                objO13 = composer3.O();
                if (objO13 == aVar.a()) {
                    objO13 = new Function1() { // from class: zj0.n
                        public final Object invoke(Object obj5) {
                            return v.B(o1Var, (bb.e.c.d) obj5);
                        }
                    };
                    composer3.I(objO13);
                }
                int i37 = i20 << 3;
                hVar4 = hVar13;
                Composer composer11 = composer3;
                dVar9 = dVar18;
                bb.b.c(fVarA, str5, sVarA8, modifierA8, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer11, ((i20 >> 12) & 112) | 100663296 | (57344 & i37) | (i37 & 458752), (i20 >> 3) & 112, 54976);
                composerD = composer11;
                composerD.t();
            } else {
                modifier5 = modifier4;
                h hVar14 = hVarE;
                d dVar19 = dVarB;
                f4 = f3;
                dVar8 = dVar7;
                str5 = str4;
                composerD.v(1251455412);
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                i17 = (int) (j >> 32);
                i18 = (int) (4294967295L & j);
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = c2.a(1.0f);
                    composerD.I(objO4);
                }
                l1Var = (l1) objO4;
                objO5 = composerD.O();
                if (objO5 == aVar.a()) {
                    objO5 = c2.a(0.0f);
                    composerD.I(objO5);
                }
                l1Var2 = (l1) objO5;
                objO6 = composerD.O();
                if (objO6 == aVar.a()) {
                    i19 = 2;
                    objO6 = d0.i(e.d(e.b.c()), (l3) null, 2, (Object) null);
                    composerD.I(objO6);
                } else {
                    i19 = 2;
                }
                o1Var2 = (o1) objO6;
                objO7 = composerD.O();
                if (objO7 == aVar.a()) {
                    o1 o1VarI14 = d0.i(r.b(r.b.a()), (l3) null, i19, (Object) null);
                    composerD.I(o1VarI14);
                    objO7 = o1VarI14;
                }
                o1Var3 = (o1) objO7;
                Float fValueOf17 = Float.valueOf(F(l1Var));
                Float fValueOf18 = Float.valueOf(H(l1Var2));
                e eVarD9 = e.d(u(o1Var2));
                if ((i15 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO8 = composerD.O();
                if (z5) {
                    objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                    composerD.I(objO8);
                } else {
                    objO8 = new b(function7, l1Var, o1Var2, l1Var2, null);
                    composerD.I(objO8);
                }
                i20 = i10;
                q0.e(fValueOf17, fValueOf18, eVarD9, (Function2) objO8, composerD, 0);
                s sVarA9 = c.a(context);
                Modifier modifierB9 = c2.e.b(g3.f(Modifier.a, 0.0f, 1, (Object) null));
                i21 = i15 & 896;
                if (i21 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO9 = composerD.O();
                if (z6) {
                    l1Var3 = l1Var2;
                    o1Var4 = o1Var2;
                    objO9 = new Function0() { // from class: zj0.k
                        public final Object invoke() {
                            return v.y(f4, l1Var, l1Var3, o1Var4);
                        }
                    };
                    composerD.I(objO9);
                } else {
                    l1Var3 = l1Var2;
                    o1Var4 = o1Var2;
                    objO9 = new Function0() { // from class: zj0.k
                        public final Object invoke() {
                            return v.y(f4, l1Var, l1Var3, o1Var4);
                        }
                    };
                    composerD.I(objO9);
                }
                Function0 function16 = (Function0) objO9;
                if ((i15 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO10 = composerD.O();
                if (z7) {
                    objO10 = new Function0() { // from class: zj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    composerD.I(objO10);
                } else {
                    objO10 = new Function0() { // from class: zj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    composerD.I(objO10);
                }
                Modifier modifierE9 = w0.e(z.l(modifierB9, mVar, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function16, false, (Function0) objO10, 380, (Object) null), F(l1Var), F(l1Var), 0.0f, Float.intBitsToFloat((int) (u(o1Var4) >> 32)), Float.intBitsToFloat((int) (u(o1Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(l1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
                Unit unit9 = Unit.INSTANCE;
                if ((i20 & 3670016) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i21 == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z110 = z9 | z8;
                if ((i20 & 29360128) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z110 | z10 | ((i20 & 234881024) == 67108864) | composerD.z(i17) | composerD.z(i18);
                objO11 = composerD.O();
                if (z11) {
                    composer3 = composerD;
                    f5 = f4;
                    fVar = null;
                    o1Var5 = o1Var3;
                    a aVar17 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                    composer3.I(aVar17);
                    objO11 = aVar17;
                } else {
                    composer3 = composerD;
                    f5 = f4;
                    fVar = null;
                    o1Var5 = o1Var3;
                    a aVar18 = new a(l1Var, z, f5, z2, z3, i17, i18, l1Var3, o1Var4, o1Var5);
                    composer3.I(aVar18);
                    objO11 = aVar18;
                }
                Modifier modifierC9 = t0.c(modifierE9, unit9, (PointerInputEventHandler) objO11);
                objO12 = composer3.O();
                if (objO12 == aVar.a()) {
                    objO12 = new Function1() { // from class: zj0.m
                        public final Object invoke(Object obj5) {
                            return v.A(o1Var5, (r) obj5);
                        }
                    };
                    composer3.I(objO12);
                }
                Modifier modifierA9 = androidx.compose.ui.layout.s.a(modifierC9, (Function1) objO12);
                if (obj != 0) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = fVar;
                }
                if (D(o1Var)) {
                    composer3.v(733203349);
                    f fVarB9 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(u7.a, composer3, u7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                    composer3.t();
                    fVar2 = fVarB9;
                } else {
                    composer3.v(1254537803);
                    composer3.t();
                    fVar2 = fVar;
                }
                objO13 = composer3.O();
                if (objO13 == aVar.a()) {
                    objO13 = new Function1() { // from class: zj0.n
                        public final Object invoke(Object obj5) {
                            return v.B(o1Var, (bb.e.c.d) obj5);
                        }
                    };
                    composer3.I(objO13);
                }
                int i38 = i20 << 3;
                hVar4 = hVar14;
                Composer composer12 = composer3;
                dVar9 = dVar19;
                bb.b.c(fVarA, str5, sVarA9, modifierA9, dVar9, dVar8, (d) null, (Function1) null, (Function1) objO13, (Function1) null, (y1.e) null, hVar4, 0.0f, fVar2, 0, false, composer12, ((i20 >> 12) & 112) | 100663296 | (57344 & i38) | (i38 & 458752), (i20 >> 3) & 112, 54976);
                composerD = composer12;
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            f2 = f5;
            composer2 = composerD;
            str2 = str5;
            dVar4 = dVar9;
            hVar3 = hVar4;
            function1 = function6;
            modifier3 = modifier5;
            dVar5 = dVar8;
            function4 = function7;
        } else {
            obj = obj;
            composerD.r();
            function4 = function3;
            function1 = function0;
            f2 = f;
            hVar3 = hVar2;
            dVar4 = dVar3;
            composer2 = composerD;
            modifier3 = modifier2;
            dVar5 = dVar2;
            str2 = str;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            final Object obj5 = obj;
            d3VarF.a(new Function2() { // from class: zj0.o
                public final Object invoke(Object obj6, Object obj7) {
                    return v.C(modifier3, obj5, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l1 l1Var, float f) {
        l1Var.o(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long u(o1<e> o1Var) {
        return ((e) o1Var.getValue()).t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(o1<e> o1Var, long j) {
        o1Var.setValue(e.d(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(o1<r> o1Var) {
        return ((r) o1Var.getValue()).j();
    }

    private static final void x(o1<r> o1Var, long j) {
        o1Var.setValue(r.b(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(float f, l1 l1Var, l1 l1Var2, o1 o1Var) {
        float F = F(l1Var);
        if (F > 1.0f) {
            t(l1Var2, 0.0f);
            v(o1Var, e.b.c());
            G(l1Var, 1.0f);
        } else {
            G(l1Var, RangesKt.coerceIn(F * 2, 1.0f, f));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
