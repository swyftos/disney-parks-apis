package p003jj0;

import aj0.c;
import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import f0.l;
import g3.j;
import h2.e;
import hb.s;
import i1.z7;
import java.util.logging.Level;
import java.util.logging.Logger;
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
import l2.d;
import l2.q;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.r2;
import n1.w;
import n1.w3;
import n1.y1;
import n1.z0;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.Nullable;
import t2.j0;
import t2.o;
import t2.t0;
import x2.h;
import x3.r;
import yb.f;
import yb.g;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aQ\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aÜ\u0001\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122O\b\u0002\u0010\u001c\u001aI\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00142\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u0015H\u0001¢\u0006\u0004\b \u0010!\u001a/\u0010#\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$\u001a'\u0010&\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'\u001aG\u0010-\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.\"\u001c\u00103\u001a\n 0*\u0004\u0018\u00010/0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065²\u0006\u000e\u00104\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "attachment", "Lx2/h;", "contentScale", "Ll2/d;", "placeholder", "error", "", "contentDescription", "", "k", "(Landroidx/compose/ui/e;Ljava/lang/Object;Lx2/h;Ll2/d;Ll2/d;Ljava/lang/String;Ln1/m;II)V", "", "enableZoom", "enableRotate", "enablePan", "Lx3/r;", "containerConstraints", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "scale", "Lh2/e;", "offset", "rotation", "onTransformChanged", "Lkotlin/Function0;", "onClick", "maxScale", "r", "(Landroidx/compose/ui/e;Ljava/lang/Object;Lx2/h;Ll2/d;Ll2/d;Ljava/lang/String;ZZZJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;FLn1/m;III)V", "zoomChange", "U", "(ZFFF)F", "rotationChange", "T", "(ZFF)F", "offsetChange", "size", "", "widthConst", "heightConst", "S", "(ZJJFJII)J", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "loaded", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentRendering.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentRendering.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AttachmentRenderingKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,223:1\n1282#2,6:224\n1282#2,6:231\n1282#2,6:237\n1282#2,6:243\n1282#2,6:249\n1282#2,6:255\n1282#2,6:261\n1282#2,6:272\n1282#2,6:278\n1282#2,6:284\n1282#2,6:290\n1282#2,6:296\n1282#2,6:302\n1282#2,6:308\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n75#3:230\n75#3:267\n54#4:268\n59#4:270\n54#4:338\n59#4:340\n85#5:269\n90#5:271\n60#5:315\n70#5:318\n85#5:339\n90#5:341\n60#5:343\n70#5:346\n53#5,3:349\n65#6:314\n69#6:317\n65#6:342\n69#6:345\n22#7:316\n22#7:319\n22#7:344\n22#7:347\n30#8:348\n85#9:352\n117#9,2:353\n85#9:355\n117#9,2:356\n85#9:364\n117#9,2:365\n85#9:367\n117#9,2:368\n81#10:358\n114#10,2:359\n81#10:361\n114#10,2:362\n*S KotlinDebug\n*F\n+ 1 AttachmentRendering.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AttachmentRenderingKt\n*L\n45#1:224,6\n68#1:231,6\n64#1:237,6\n71#1:243,6\n93#1:249,6\n96#1:255,6\n97#1:261,6\n113#1:272,6\n114#1:278,6\n115#1:284,6\n116#1:290,6\n118#1:296,6\n134#1:302,6\n131#1:308,6\n151#1:320,6\n163#1:326,6\n176#1:332,6\n47#1:230\n108#1:267\n110#1:268\n111#1:270\n211#1:338\n212#1:340\n110#1:269\n111#1:271\n149#1:315\n150#1:318\n211#1:339\n212#1:341\n217#1:343\n218#1:346\n216#1:349,3\n149#1:314\n150#1:317\n217#1:342\n218#1:345\n149#1:316\n150#1:319\n217#1:344\n218#1:347\n216#1:348\n45#1:352\n45#1:353,2\n97#1:355\n97#1:356,2\n115#1:364\n115#1:365,2\n116#1:367\n116#1:368,2\n113#1:358\n113#1:359,2\n114#1:361\n114#1:362,2\n*E\n"})
public final class v {
    private static final Logger a = Logger.getLogger("AttachmentRendering");

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {
        final /* synthetic */ y1 a;
        final /* synthetic */ boolean b;
        final /* synthetic */ float c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;
        final /* synthetic */ y1 h;
        final /* synthetic */ b2<e> i;
        final /* synthetic */ b2<r> j;

        a(y1 y1Var, boolean z, float f, boolean z2, boolean z3, int i, int i2, y1 y1Var2, b2<e> b2Var, b2<r> b2Var2) {
            this.a = y1Var;
            this.b = z;
            this.c = f;
            this.d = z2;
            this.e = z3;
            this.f = i;
            this.g = i2;
            this.h = y1Var2;
            this.i = b2Var;
            this.j = b2Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(y1 y1Var, o oVar) {
            Intrinsics.checkNotNullParameter(oVar, "event");
            return v.F(y1Var) > 1.0f || oVar.c().size() == 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(boolean z, float f, boolean z2, boolean z3, int i, int i2, y1 y1Var, y1 y1Var2, b2 b2Var, b2 b2Var2, e eVar, e eVar2, float f2, float f3) {
            v.G(y1Var, v.U(z, v.F(y1Var), f2, f));
            v.t(y1Var2, v.T(z2, v.H(y1Var2), f3));
            v.v(b2Var, v.S(z3, v.u(b2Var), eVar2.t(), v.F(y1Var), v.w(b2Var2), i, i2));
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final y1 y1Var = this.a;
            Function1 function1 = new Function1() { // from class: jj0.t
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(v.a.c(y1Var, (o) obj));
                }
            };
            final boolean z = this.b;
            final float f = this.c;
            final boolean z2 = this.d;
            final boolean z3 = this.e;
            final int i = this.f;
            final int i2 = this.g;
            final y1 y1Var2 = this.a;
            final y1 y1Var3 = this.h;
            final b2<e> b2Var = this.i;
            final b2<r> b2Var2 = this.j;
            Object objH = q.h(j0Var, false, function1, true, new Function4() { // from class: jj0.u
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return v.a.d(z, f, z2, z3, i, i2, y1Var2, y1Var3, b2Var, b2Var2, (e) obj, (e) obj2, ((Float) obj3).floatValue(), ((Float) obj4).floatValue());
                }
            }, continuation, 1, null);
            return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRenderingKt$AttachmentRendering$7$1", f = "AttachmentRendering.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Function3<Float, e, Float, Unit> p;
        final /* synthetic */ y1 q;
        final /* synthetic */ b2<e> r;
        final /* synthetic */ y1 s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super Float, ? super e, ? super Float, Unit> function3, y1 y1Var, b2<e> b2Var, y1 y1Var2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = function3;
            this.q = y1Var;
            this.r = b2Var;
            this.s = y1Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function3<Float, e, Float, Unit> function3 = this.p;
            if (function3 != null) {
                function3.invoke(Boxing.boxFloat(v.F(this.q)), e.d(v.u(this.r)), Boxing.boxFloat(v.H(this.s)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(b2 b2Var, r rVar) {
        x(b2Var, rVar.j());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(b2 b2Var, ib.e.c.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        E(b2Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.e eVar, Object obj, h hVar, d dVar, d dVar2, String str, boolean z, boolean z2, boolean z3, long j, Function3 function3, Function0 function0, float f, int i, int i2, int i3, m mVar, int i4) {
        r(eVar, obj, hVar, dVar, dVar2, str, z, z2, z3, j, function3, function0, f, mVar, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    private static final boolean D(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void E(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float F(y1 y1Var) {
        return y1Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(y1 y1Var, float f) {
        y1Var.n(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float H(y1 y1Var) {
        return y1Var.a();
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
    public static final void k(@Nullable androidx.compose.ui.e eVar, @Nullable final Object obj, @Nullable h hVar, @Nullable d dVar, @Nullable d dVar2, @Nullable String str, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        h hVarD;
        d dVarB;
        final d dVar3;
        int i4;
        String str2;
        int i5;
        boolean z;
        m mVar2;
        final androidx.compose.ui.e eVar3;
        final h hVar2;
        final d dVar4;
        final d dVar5;
        final String str3;
        w3 w3VarC;
        androidx.compose.ui.graphics.j0 j0VarB;
        androidx.compose.ui.e eVar4;
        h hVar3;
        String str4;
        androidx.compose.ui.e eVar5;
        Object objN;
        m.a aVar;
        final b2 b2Var;
        Context context;
        f fVarA;
        Object objN2;
        boolean zP;
        Object objN3;
        boolean zP2;
        Object objN4;
        m mVarA = mVar.A(995816655);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= mVarA.P(obj) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                hVarD = hVar;
                i3 |= mVarA.changed(hVarD) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    dVarB = dVar;
                    int i8 = mVarA.P(dVarB) ? NewHope.SENDB_BYTES : 1024;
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
                    int i9 = mVarA.P(dVar3) ? 16384 : 8192;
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
                    if (mVarA.changed(str2)) {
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
                    j0VarB = null;
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i6 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i7 != 0) {
                            hVarD = h.a.d();
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                        eVar5 = eVar4;
                    } else {
                        mVarA.n();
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
                        eVar5 = eVar2;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
                    }
                    objN = mVarA.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    s sVarA = c.a(context);
                    if (obj != null) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = null;
                    }
                    if (l(b2Var)) {
                        mVarA.s(1036114606);
                    } else {
                        mVarA.s(-797863214);
                        j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVarA, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                    }
                    mVarA.q();
                    androidx.compose.ui.graphics.j0 j0Var = j0VarB;
                    objN2 = mVarA.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: jj0.p
                            public final Object invoke(Object obj2) {
                                return v.n((ib.e.c.c) obj2);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function1 = (Function1) objN2;
                    zP = mVarA.P(obj);
                    objN3 = mVarA.N();
                    if (zP || objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: jj0.q
                            public final Object invoke(Object obj2) {
                                return v.o(obj, b2Var, (ib.e.c.d) obj2);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    Function1 function2 = (Function1) objN3;
                    zP2 = mVarA.P(dVar3);
                    objN4 = mVarA.N();
                    if (zP2 || objN4 == aVar.a()) {
                        objN4 = new Function1() { // from class: jj0.r
                            public final Object invoke(Object obj2) {
                                return v.p(dVar3, (ib.e.c.b) obj2);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    int i10 = i3 << 3;
                    mVar2 = mVarA;
                    ib.b.c(fVarA, str4, sVarA, eVar5, dVarB, dVar3, (d) null, function1, function2, (Function1) objN4, (b2.e) null, hVar3, 0.0f, j0Var, 0, false, mVar2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i10) | (i10 & 458752), (i3 >> 3) & 112, 54336);
                    if (w.P()) {
                        w.X();
                    }
                    str3 = str4;
                    eVar3 = eVar5;
                    dVar4 = dVarB;
                    dVar5 = dVar3;
                    hVar2 = hVar3;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    hVar2 = hVarD;
                    dVar4 = dVarB;
                    dVar5 = dVar3;
                    str3 = str2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: jj0.s
                        public final Object invoke(Object obj2, Object obj3) {
                            return v.q(eVar3, obj, hVar2, dVar4, dVar5, str3, i, i2, (m) obj2, ((Integer) obj3).intValue());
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
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                j0VarB = null;
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                    eVar5 = eVar4;
                } else {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
                }
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                s sVarA2 = c.a(context);
                if (obj != null) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = null;
                }
                if (l(b2Var)) {
                    mVarA.s(-797863214);
                    j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVarA, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                } else {
                    mVarA.s(1036114606);
                }
                mVarA.q();
                androidx.compose.ui.graphics.j0 j0Var2 = j0VarB;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: jj0.p
                        public final Object invoke(Object obj2) {
                            return v.n((ib.e.c.c) obj2);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function3 = (Function1) objN2;
                zP = mVarA.P(obj);
                objN3 = mVarA.N();
                if (zP) {
                    objN3 = new Function1() { // from class: jj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, b2Var, (ib.e.c.d) obj2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: jj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, b2Var, (ib.e.c.d) obj2);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function4 = (Function1) objN3;
                zP2 = mVarA.P(dVar3);
                objN4 = mVarA.N();
                if (zP2) {
                    objN4 = new Function1() { // from class: jj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (ib.e.c.b) obj2);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: jj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (ib.e.c.b) obj2);
                        }
                    };
                    mVarA.G(objN4);
                }
                int i11 = i3 << 3;
                mVar2 = mVarA;
                ib.b.c(fVarA, str4, sVarA2, eVar5, dVarB, dVar3, (d) null, function3, function4, (Function1) objN4, (b2.e) null, hVar3, 0.0f, j0Var2, 0, false, mVar2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i11) | (i11 & 458752), (i3 >> 3) & 112, 54336);
                if (w.P()) {
                    w.X();
                }
                str3 = str4;
                eVar3 = eVar5;
                dVar4 = dVarB;
                dVar5 = dVar3;
                hVar2 = hVar3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                hVar2 = hVarD;
                dVar4 = dVarB;
                dVar5 = dVar3;
                str3 = str2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.s
                    public final Object invoke(Object obj2, Object obj3) {
                        return v.q(eVar3, obj, hVar2, dVar4, dVar5, str3, i, i2, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        hVarD = hVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                dVarB = dVar;
                if (mVarA.P(dVarB)) {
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
                if (mVarA.P(dVar3)) {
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
                if (mVarA.changed(str2)) {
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
                j0VarB = null;
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                    eVar5 = eVar4;
                } else {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i7 != 0) {
                        hVarD = h.a.d();
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
                }
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                s sVarA3 = c.a(context);
                if (obj != null) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = null;
                }
                if (l(b2Var)) {
                    mVarA.s(-797863214);
                    j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVarA, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                } else {
                    mVarA.s(1036114606);
                }
                mVarA.q();
                androidx.compose.ui.graphics.j0 j0Var3 = j0VarB;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: jj0.p
                        public final Object invoke(Object obj2) {
                            return v.n((ib.e.c.c) obj2);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function5 = (Function1) objN2;
                zP = mVarA.P(obj);
                objN3 = mVarA.N();
                if (zP) {
                    objN3 = new Function1() { // from class: jj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, b2Var, (ib.e.c.d) obj2);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: jj0.q
                        public final Object invoke(Object obj2) {
                            return v.o(obj, b2Var, (ib.e.c.d) obj2);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function6 = (Function1) objN3;
                zP2 = mVarA.P(dVar3);
                objN4 = mVarA.N();
                if (zP2) {
                    objN4 = new Function1() { // from class: jj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (ib.e.c.b) obj2);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: jj0.r
                        public final Object invoke(Object obj2) {
                            return v.p(dVar3, (ib.e.c.b) obj2);
                        }
                    };
                    mVarA.G(objN4);
                }
                int i12 = i3 << 3;
                mVar2 = mVarA;
                ib.b.c(fVarA, str4, sVarA3, eVar5, dVarB, dVar3, (d) null, function5, function6, (Function1) objN4, (b2.e) null, hVar3, 0.0f, j0Var3, 0, false, mVar2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i12) | (i12 & 458752), (i3 >> 3) & 112, 54336);
                if (w.P()) {
                    w.X();
                }
                str3 = str4;
                eVar3 = eVar5;
                dVar4 = dVarB;
                dVar5 = dVar3;
                hVar2 = hVar3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                hVar2 = hVarD;
                dVar4 = dVarB;
                dVar5 = dVar3;
                str3 = str2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.s
                    public final Object invoke(Object obj2, Object obj3) {
                        return v.q(eVar3, obj, hVar2, dVar4, dVar5, str3, i, i2, (m) obj2, ((Integer) obj3).intValue());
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
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            j0VarB = null;
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    hVarD = h.a.d();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                eVar5 = eVar4;
            } else {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    hVarD = h.a.d();
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(995816655, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:43)");
            }
            objN = mVarA.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            s sVarA4 = c.a(context);
            if (obj != null) {
                fVarA = g.a(new f.a(context).c(obj), true).a();
            } else {
                fVarA = null;
            }
            if (l(b2Var)) {
                mVarA.s(-797863214);
                j0VarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVarA, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
            } else {
                mVarA.s(1036114606);
            }
            mVarA.q();
            androidx.compose.ui.graphics.j0 j0Var4 = j0VarB;
            objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: jj0.p
                    public final Object invoke(Object obj2) {
                        return v.n((ib.e.c.c) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function7 = (Function1) objN2;
            zP = mVarA.P(obj);
            objN3 = mVarA.N();
            if (zP) {
                objN3 = new Function1() { // from class: jj0.q
                    public final Object invoke(Object obj2) {
                        return v.o(obj, b2Var, (ib.e.c.d) obj2);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: jj0.q
                    public final Object invoke(Object obj2) {
                        return v.o(obj, b2Var, (ib.e.c.d) obj2);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function8 = (Function1) objN3;
            zP2 = mVarA.P(dVar3);
            objN4 = mVarA.N();
            if (zP2) {
                objN4 = new Function1() { // from class: jj0.r
                    public final Object invoke(Object obj2) {
                        return v.p(dVar3, (ib.e.c.b) obj2);
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: jj0.r
                    public final Object invoke(Object obj2) {
                        return v.p(dVar3, (ib.e.c.b) obj2);
                    }
                };
                mVarA.G(objN4);
            }
            int i13 = i3 << 3;
            mVar2 = mVarA;
            ib.b.c(fVarA, str4, sVarA4, eVar5, dVarB, dVar3, (d) null, function7, function8, (Function1) objN4, (b2.e) null, hVar3, 0.0f, j0Var4, 0, false, mVar2, ((i3 >> 12) & 112) | 12582912 | ((i3 << 9) & 7168) | (57344 & i13) | (i13 & 458752), (i3 >> 3) & 112, 54336);
            if (w.P()) {
                w.X();
            }
            str3 = str4;
            eVar3 = eVar5;
            dVar4 = dVarB;
            dVar5 = dVar3;
            hVar2 = hVar3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            hVar2 = hVarD;
            dVar4 = dVarB;
            dVar5 = dVar3;
            str3 = str2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.s
                public final Object invoke(Object obj2, Object obj3) {
                    return v.q(eVar3, obj, hVar2, dVar4, dVar5, str3, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean l(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void m(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(ib.e.c.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "it");
        a.log(Level.INFO, "loading");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Object obj, b2 b2Var, ib.e.c.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        a.log(Level.INFO, "Success: " + obj);
        m(b2Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(d dVar, ib.e.c.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        a.log(Level.WARNING, dVar + ": " + bVar.d().a().getMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.e eVar, Object obj, h hVar, d dVar, d dVar2, String str, int i, int i2, m mVar, int i3) {
        k(eVar, obj, hVar, dVar, dVar2, str, mVar, b3.a(i | 1), i2);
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
    public static final void r(@Nullable androidx.compose.ui.e eVar, @Nullable Object obj, @Nullable h hVar, @Nullable d dVar, @Nullable d dVar2, @Nullable String str, final boolean z, final boolean z2, final boolean z3, final long j, @Nullable Function3<? super Float, ? super e, ? super Float, Unit> function3, @Nullable Function0<Unit> function0, float f, @Nullable m mVar, final int i, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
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
        m mVar2;
        final androidx.compose.ui.e eVar3;
        final d dVar5;
        final String str2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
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
        Object objN;
        Object objN2;
        m.a aVar;
        f0.m mVar3;
        Object objN3;
        final b2 b2Var;
        androidx.compose.ui.e eVar5;
        final float f4;
        d dVar8;
        String str5;
        Context context;
        int i17;
        int i18;
        Object objN4;
        final y1 y1Var;
        Object objN5;
        y1 y1Var2;
        Object objN6;
        int i19;
        b2 b2Var2;
        Object objN7;
        b2 b2Var3;
        boolean z5;
        Object objN8;
        int i20;
        int i21;
        boolean z6;
        Object objN9;
        final y1 y1Var3;
        final b2 b2Var4;
        boolean z7;
        Object objN10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean zW;
        Object objN11;
        m mVar4;
        float f5;
        f fVar;
        final b2 b2Var5;
        Object objN12;
        f fVarA;
        f fVar2;
        Object objN13;
        h hVar4;
        d dVar9;
        int i22;
        int i23;
        int i24;
        int i25;
        m mVarA = mVar.A(-781359214);
        int i26 = i3 & 1;
        if (i26 != 0) {
            i4 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i4 = i;
        }
        int i27 = i4;
        if ((i & 48) == 0) {
            i5 = i27 | (mVarA.P(obj) ? 32 : 16);
        } else {
            i5 = i27;
        }
        int i28 = i3 & 4;
        if (i28 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                hVar2 = hVar;
                i5 |= mVarA.changed(hVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    dVar3 = dVar;
                    int i29 = mVarA.P(dVar3) ? NewHope.SENDB_BYTES : 1024;
                    i5 |= i29;
                } else {
                    dVar3 = dVar;
                }
                i5 |= i29;
            } else {
                dVar3 = dVar;
            }
            if ((i & 24576) != 0) {
                i5 |= ((i3 & 16) == 0 || !mVarA.P(dVar2)) ? 8192 : 16384;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                i5 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA.changed(str)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            i8 = i5;
            if ((i & 1572864) == 0) {
                if (mVarA.t(z)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i9 = i8 | i25;
            } else {
                i9 = i8;
            }
            if ((i & 12582912) == 0) {
                if (mVarA.t(z2)) {
                    i24 = 8388608;
                } else {
                    i24 = 4194304;
                }
                i9 |= i24;
            }
            if ((i & 100663296) == 0) {
                if (mVarA.t(z3)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i9 |= i23;
            }
            if ((i & 805306368) == 0) {
                if (mVarA.x(j)) {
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
                if (mVarA.P(function3)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i2 | i13;
            } else {
                i12 = i2;
            }
            i14 = i3 & NewHope.SENDB_BYTES;
            if (i14 != 0) {
                i12 |= 48;
            } else if ((i2 & 48) != 0) {
                i12 |= mVarA.P(function0) ? 32 : 16;
            }
            i15 = i12;
            i16 = i3 & 4096;
            if (i16 != 0) {
                if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
                    i15 |= mVarA.u(f) ? 256 : 128;
                }
                if ((i10 & 306783379) == 306783378 || (i15 & 147) != 146) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (mVarA.e(z4, i10 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i26 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i28 != 0) {
                            hVarE = h.a.e();
                        } else {
                            hVarE = hVar2;
                        }
                        if ((i3 & 8) != 0) {
                            dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = new Function0() { // from class: jj0.j
                                    public final Object invoke() {
                                        return v.s();
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function0) objN;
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
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                        }
                        objN2 = mVarA.N();
                        aVar = m.a;
                        if (objN2 == aVar.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar3 = (f0.m) objN2;
                        objN3 = mVarA.N();
                        if (objN3 == aVar.a()) {
                            b2 b2VarI = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                            mVarA.G(b2VarI);
                            objN3 = b2VarI;
                        }
                        b2Var = (b2) objN3;
                        if (!z || z2 || z3) {
                            eVar5 = eVar4;
                            h hVar5 = hVarE;
                            d dVar10 = dVarB;
                            f4 = f3;
                            dVar8 = dVar7;
                            str5 = str4;
                            mVarA.s(1251455412);
                            context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                            i17 = (int) (j >> 32);
                            i18 = (int) (4294967295L & j);
                            objN4 = mVarA.N();
                            if (objN4 == aVar.a()) {
                                objN4 = r2.a(1.0f);
                                mVarA.G(objN4);
                            }
                            y1Var = (y1) objN4;
                            objN5 = mVarA.N();
                            if (objN5 == aVar.a()) {
                                objN5 = r2.a(0.0f);
                                mVarA.G(objN5);
                            }
                            y1Var2 = (y1) objN5;
                            objN6 = mVarA.N();
                            if (objN6 == aVar.a()) {
                                i19 = 2;
                                objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                                mVarA.G(objN6);
                            } else {
                                i19 = 2;
                            }
                            b2Var2 = (b2) objN6;
                            objN7 = mVarA.N();
                            if (objN7 == aVar.a()) {
                                b2 b2VarI2 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                                mVarA.G(b2VarI2);
                                objN7 = b2VarI2;
                            }
                            b2Var3 = (b2) objN7;
                            Float fValueOf = Float.valueOf(F(y1Var));
                            Float fValueOf2 = Float.valueOf(H(y1Var2));
                            e eVarD = e.d(u(b2Var2));
                            if ((i15 & 14) == 4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objN8 = mVarA.N();
                            if (z5 || objN8 == aVar.a()) {
                                objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                                mVarA.G(objN8);
                            }
                            i20 = i10;
                            z0.e(fValueOf, fValueOf2, eVarD, (Function2) objN8, mVarA, 0);
                            s sVarA = c.a(context);
                            androidx.compose.ui.e eVarB = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                            i21 = i15 & 896;
                            if (i21 == 256) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN9 = mVarA.N();
                            if (!z6 || objN9 == aVar.a()) {
                                y1Var3 = y1Var2;
                                b2Var4 = b2Var2;
                                objN9 = new Function0() { // from class: jj0.k
                                    public final Object invoke() {
                                        return v.y(f4, y1Var, y1Var3, b2Var4);
                                    }
                                };
                                mVarA.G(objN9);
                            } else {
                                y1Var3 = y1Var2;
                                b2Var4 = b2Var2;
                            }
                            Function0 function8 = (Function0) objN9;
                            if ((i15 & 112) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objN10 = mVarA.N();
                            if (z7 || objN10 == aVar.a()) {
                                objN10 = new Function0() { // from class: jj0.l
                                    public final Object invoke() {
                                        return v.z(function6);
                                    }
                                };
                                mVarA.G(objN10);
                            }
                            androidx.compose.ui.e eVarE = w0.e(z.l(eVarB, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function8, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                            boolean z11 = z9 | z8;
                            if ((i20 & 29360128) == 8388608) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            zW = z11 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                            objN11 = mVarA.N();
                            if (!zW || objN11 == aVar.a()) {
                                mVar4 = mVarA;
                                f5 = f4;
                                fVar = null;
                                b2Var5 = b2Var3;
                                a aVar2 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                                mVar4.G(aVar2);
                                objN11 = aVar2;
                            } else {
                                mVar4 = mVarA;
                                f5 = f4;
                                fVar = null;
                                b2Var5 = b2Var3;
                            }
                            androidx.compose.ui.e eVarC = t0.c(eVarE, unit, (PointerInputEventHandler) objN11);
                            objN12 = mVar4.N();
                            if (objN12 == aVar.a()) {
                                objN12 = new Function1() { // from class: jj0.m
                                    public final Object invoke(Object obj2) {
                                        return v.A(b2Var5, (r) obj2);
                                    }
                                };
                                mVar4.G(objN12);
                            }
                            androidx.compose.ui.e eVarA = androidx.compose.ui.layout.s.a(eVarC, (Function1) objN12);
                            if (obj != 0) {
                                fVarA = g.a(new f.a(context).c(obj), true).a();
                            } else {
                                fVarA = fVar;
                            }
                            if (D(b2Var)) {
                                mVar4.s(1254537803);
                                mVar4.q();
                                fVar2 = fVar;
                            } else {
                                mVar4.s(733203349);
                                f fVarB = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                                mVar4.q();
                                fVar2 = fVarB;
                            }
                            objN13 = mVar4.N();
                            if (objN13 == aVar.a()) {
                                objN13 = new Function1() { // from class: jj0.n
                                    public final Object invoke(Object obj2) {
                                        return v.B(b2Var, (ib.e.c.d) obj2);
                                    }
                                };
                                mVar4.G(objN13);
                            }
                            int i30 = i20 << 3;
                            hVar4 = hVar5;
                            m mVar5 = mVar4;
                            dVar9 = dVar10;
                            ib.b.c(fVarA, str5, sVarA, eVarA, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar5, ((i20 >> 12) & 112) | 100663296 | (57344 & i30) | (i30 & 458752), (i20 >> 3) & 112, 54976);
                            mVarA = mVar5;
                            mVarA.q();
                        } else {
                            mVarA.s(1251111064);
                            d dVar11 = dVarB;
                            h hVar6 = hVarE;
                            androidx.compose.ui.e eVar6 = eVar4;
                            k(eVar6, obj, hVar6, dVar11, null, str4, mVarA, 466942 & i10, 16);
                            eVar5 = eVar6;
                            dVar8 = dVar7;
                            str5 = str4;
                            mVarA.q();
                            obj = obj;
                            function6 = function6;
                            f5 = f3;
                            hVar4 = hVar6;
                            dVar9 = dVar11;
                            function7 = function7;
                        }
                        if (w.P()) {
                            w.X();
                        }
                        f2 = f5;
                        mVar2 = mVarA;
                        str2 = str5;
                        dVar4 = dVar9;
                        hVar3 = hVar4;
                        function1 = function6;
                        eVar3 = eVar5;
                        dVar5 = dVar8;
                        function4 = function7;
                    } else {
                        mVarA.n();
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
                        eVar4 = eVar2;
                        str4 = str;
                    }
                    f3 = f;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                    }
                    objN2 = mVarA.N();
                    aVar = m.a;
                    if (objN2 == aVar.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    mVar3 = (f0.m) objN2;
                    objN3 = mVarA.N();
                    if (objN3 == aVar.a()) {
                        b2 b2VarI3 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                        mVarA.G(b2VarI3);
                        objN3 = b2VarI3;
                    }
                    b2Var = (b2) objN3;
                    if (z) {
                        eVar5 = eVar4;
                        h hVar7 = hVarE;
                        d dVar12 = dVarB;
                        f4 = f3;
                        dVar8 = dVar7;
                        str5 = str4;
                        mVarA.s(1251455412);
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                        i17 = (int) (j >> 32);
                        i18 = (int) (4294967295L & j);
                        objN4 = mVarA.N();
                        if (objN4 == aVar.a()) {
                            objN4 = r2.a(1.0f);
                            mVarA.G(objN4);
                        }
                        y1Var = (y1) objN4;
                        objN5 = mVarA.N();
                        if (objN5 == aVar.a()) {
                            objN5 = r2.a(0.0f);
                            mVarA.G(objN5);
                        }
                        y1Var2 = (y1) objN5;
                        objN6 = mVarA.N();
                        if (objN6 == aVar.a()) {
                            i19 = 2;
                            objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                            mVarA.G(objN6);
                        } else {
                            i19 = 2;
                        }
                        b2Var2 = (b2) objN6;
                        objN7 = mVarA.N();
                        if (objN7 == aVar.a()) {
                            b2 b2VarI4 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                            mVarA.G(b2VarI4);
                            objN7 = b2VarI4;
                        }
                        b2Var3 = (b2) objN7;
                        Float fValueOf3 = Float.valueOf(F(y1Var));
                        Float fValueOf4 = Float.valueOf(H(y1Var2));
                        e eVarD2 = e.d(u(b2Var2));
                        if ((i15 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN8 = mVarA.N();
                        if (z5) {
                            objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                            mVarA.G(objN8);
                        } else {
                            objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                            mVarA.G(objN8);
                        }
                        i20 = i10;
                        z0.e(fValueOf3, fValueOf4, eVarD2, (Function2) objN8, mVarA, 0);
                        s sVarA2 = c.a(context);
                        androidx.compose.ui.e eVarB2 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                        i21 = i15 & 896;
                        if (i21 == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN9 = mVarA.N();
                        if (z6) {
                            y1Var3 = y1Var2;
                            b2Var4 = b2Var2;
                            objN9 = new Function0() { // from class: jj0.k
                                public final Object invoke() {
                                    return v.y(f4, y1Var, y1Var3, b2Var4);
                                }
                            };
                            mVarA.G(objN9);
                        } else {
                            y1Var3 = y1Var2;
                            b2Var4 = b2Var2;
                            objN9 = new Function0() { // from class: jj0.k
                                public final Object invoke() {
                                    return v.y(f4, y1Var, y1Var3, b2Var4);
                                }
                            };
                            mVarA.G(objN9);
                        }
                        Function0 function9 = (Function0) objN9;
                        if ((i15 & 112) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN10 = mVarA.N();
                        if (z7) {
                            objN10 = new Function0() { // from class: jj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            mVarA.G(objN10);
                        } else {
                            objN10 = new Function0() { // from class: jj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            mVarA.G(objN10);
                        }
                        androidx.compose.ui.e eVarE2 = w0.e(z.l(eVarB2, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function9, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                        boolean z12 = z9 | z8;
                        if ((i20 & 29360128) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zW = z12 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                        objN11 = mVarA.N();
                        if (zW) {
                            mVar4 = mVarA;
                            f5 = f4;
                            fVar = null;
                            b2Var5 = b2Var3;
                            a aVar3 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                            mVar4.G(aVar3);
                            objN11 = aVar3;
                        } else {
                            mVar4 = mVarA;
                            f5 = f4;
                            fVar = null;
                            b2Var5 = b2Var3;
                            a aVar4 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                            mVar4.G(aVar4);
                            objN11 = aVar4;
                        }
                        androidx.compose.ui.e eVarC2 = t0.c(eVarE2, unit2, (PointerInputEventHandler) objN11);
                        objN12 = mVar4.N();
                        if (objN12 == aVar.a()) {
                            objN12 = new Function1() { // from class: jj0.m
                                public final Object invoke(Object obj2) {
                                    return v.A(b2Var5, (r) obj2);
                                }
                            };
                            mVar4.G(objN12);
                        }
                        androidx.compose.ui.e eVarA2 = androidx.compose.ui.layout.s.a(eVarC2, (Function1) objN12);
                        if (obj != 0) {
                            fVarA = g.a(new f.a(context).c(obj), true).a();
                        } else {
                            fVarA = fVar;
                        }
                        if (D(b2Var)) {
                            mVar4.s(733203349);
                            f fVarB2 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                            mVar4.q();
                            fVar2 = fVarB2;
                        } else {
                            mVar4.s(1254537803);
                            mVar4.q();
                            fVar2 = fVar;
                        }
                        objN13 = mVar4.N();
                        if (objN13 == aVar.a()) {
                            objN13 = new Function1() { // from class: jj0.n
                                public final Object invoke(Object obj2) {
                                    return v.B(b2Var, (ib.e.c.d) obj2);
                                }
                            };
                            mVar4.G(objN13);
                        }
                        int i31 = i20 << 3;
                        hVar4 = hVar7;
                        m mVar6 = mVar4;
                        dVar9 = dVar12;
                        ib.b.c(fVarA, str5, sVarA2, eVarA2, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar6, ((i20 >> 12) & 112) | 100663296 | (57344 & i31) | (i31 & 458752), (i20 >> 3) & 112, 54976);
                        mVarA = mVar6;
                        mVarA.q();
                    } else {
                        eVar5 = eVar4;
                        h hVar8 = hVarE;
                        d dVar13 = dVarB;
                        f4 = f3;
                        dVar8 = dVar7;
                        str5 = str4;
                        mVarA.s(1251455412);
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                        i17 = (int) (j >> 32);
                        i18 = (int) (4294967295L & j);
                        objN4 = mVarA.N();
                        if (objN4 == aVar.a()) {
                            objN4 = r2.a(1.0f);
                            mVarA.G(objN4);
                        }
                        y1Var = (y1) objN4;
                        objN5 = mVarA.N();
                        if (objN5 == aVar.a()) {
                            objN5 = r2.a(0.0f);
                            mVarA.G(objN5);
                        }
                        y1Var2 = (y1) objN5;
                        objN6 = mVarA.N();
                        if (objN6 == aVar.a()) {
                            i19 = 2;
                            objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                            mVarA.G(objN6);
                        } else {
                            i19 = 2;
                        }
                        b2Var2 = (b2) objN6;
                        objN7 = mVarA.N();
                        if (objN7 == aVar.a()) {
                            b2 b2VarI5 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                            mVarA.G(b2VarI5);
                            objN7 = b2VarI5;
                        }
                        b2Var3 = (b2) objN7;
                        Float fValueOf5 = Float.valueOf(F(y1Var));
                        Float fValueOf6 = Float.valueOf(H(y1Var2));
                        e eVarD3 = e.d(u(b2Var2));
                        if ((i15 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN8 = mVarA.N();
                        if (z5) {
                            objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                            mVarA.G(objN8);
                        } else {
                            objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                            mVarA.G(objN8);
                        }
                        i20 = i10;
                        z0.e(fValueOf5, fValueOf6, eVarD3, (Function2) objN8, mVarA, 0);
                        s sVarA3 = c.a(context);
                        androidx.compose.ui.e eVarB3 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                        i21 = i15 & 896;
                        if (i21 == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN9 = mVarA.N();
                        if (z6) {
                            y1Var3 = y1Var2;
                            b2Var4 = b2Var2;
                            objN9 = new Function0() { // from class: jj0.k
                                public final Object invoke() {
                                    return v.y(f4, y1Var, y1Var3, b2Var4);
                                }
                            };
                            mVarA.G(objN9);
                        } else {
                            y1Var3 = y1Var2;
                            b2Var4 = b2Var2;
                            objN9 = new Function0() { // from class: jj0.k
                                public final Object invoke() {
                                    return v.y(f4, y1Var, y1Var3, b2Var4);
                                }
                            };
                            mVarA.G(objN9);
                        }
                        Function0 function10 = (Function0) objN9;
                        if ((i15 & 112) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN10 = mVarA.N();
                        if (z7) {
                            objN10 = new Function0() { // from class: jj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            mVarA.G(objN10);
                        } else {
                            objN10 = new Function0() { // from class: jj0.l
                                public final Object invoke() {
                                    return v.z(function6);
                                }
                            };
                            mVarA.G(objN10);
                        }
                        androidx.compose.ui.e eVarE3 = w0.e(z.l(eVarB3, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function10, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                        boolean z13 = z9 | z8;
                        if ((i20 & 29360128) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zW = z13 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                        objN11 = mVarA.N();
                        if (zW) {
                            mVar4 = mVarA;
                            f5 = f4;
                            fVar = null;
                            b2Var5 = b2Var3;
                            a aVar5 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                            mVar4.G(aVar5);
                            objN11 = aVar5;
                        } else {
                            mVar4 = mVarA;
                            f5 = f4;
                            fVar = null;
                            b2Var5 = b2Var3;
                            a aVar6 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                            mVar4.G(aVar6);
                            objN11 = aVar6;
                        }
                        androidx.compose.ui.e eVarC3 = t0.c(eVarE3, unit3, (PointerInputEventHandler) objN11);
                        objN12 = mVar4.N();
                        if (objN12 == aVar.a()) {
                            objN12 = new Function1() { // from class: jj0.m
                                public final Object invoke(Object obj2) {
                                    return v.A(b2Var5, (r) obj2);
                                }
                            };
                            mVar4.G(objN12);
                        }
                        androidx.compose.ui.e eVarA3 = androidx.compose.ui.layout.s.a(eVarC3, (Function1) objN12);
                        if (obj != 0) {
                            fVarA = g.a(new f.a(context).c(obj), true).a();
                        } else {
                            fVarA = fVar;
                        }
                        if (D(b2Var)) {
                            mVar4.s(733203349);
                            f fVarB3 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                            mVar4.q();
                            fVar2 = fVarB3;
                        } else {
                            mVar4.s(1254537803);
                            mVar4.q();
                            fVar2 = fVar;
                        }
                        objN13 = mVar4.N();
                        if (objN13 == aVar.a()) {
                            objN13 = new Function1() { // from class: jj0.n
                                public final Object invoke(Object obj2) {
                                    return v.B(b2Var, (ib.e.c.d) obj2);
                                }
                            };
                            mVar4.G(objN13);
                        }
                        int i32 = i20 << 3;
                        hVar4 = hVar8;
                        m mVar7 = mVar4;
                        dVar9 = dVar13;
                        ib.b.c(fVarA, str5, sVarA3, eVarA3, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar7, ((i20 >> 12) & 112) | 100663296 | (57344 & i32) | (i32 & 458752), (i20 >> 3) & 112, 54976);
                        mVarA = mVar7;
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    f2 = f5;
                    mVar2 = mVarA;
                    str2 = str5;
                    dVar4 = dVar9;
                    hVar3 = hVar4;
                    function1 = function6;
                    eVar3 = eVar5;
                    dVar5 = dVar8;
                    function4 = function7;
                } else {
                    obj = obj;
                    mVarA.n();
                    function4 = function3;
                    function1 = function0;
                    f2 = f;
                    hVar3 = hVar2;
                    dVar4 = dVar3;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    dVar5 = dVar2;
                    str2 = str;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    final Object obj2 = obj;
                    w3VarC.a(new Function2() { // from class: jj0.o
                        public final Object invoke(Object obj3, Object obj4) {
                            return v.C(eVar3, obj2, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (m) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }
            i15 |= KyberEngine.KyberPolyBytes;
            if ((i10 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (mVarA.e(z4, i10 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: jj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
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
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: jj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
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
                mVarA.H();
                if (w.P()) {
                    w.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                }
                objN2 = mVarA.N();
                aVar = m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                mVar3 = (f0.m) objN2;
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    b2 b2VarI6 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(b2VarI6);
                    objN3 = b2VarI6;
                }
                b2Var = (b2) objN3;
                if (z) {
                    eVar5 = eVar4;
                    h hVar9 = hVarE;
                    d dVar14 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    mVarA.s(1251455412);
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objN4 = mVarA.N();
                    if (objN4 == aVar.a()) {
                        objN4 = r2.a(1.0f);
                        mVarA.G(objN4);
                    }
                    y1Var = (y1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == aVar.a()) {
                        objN5 = r2.a(0.0f);
                        mVarA.G(objN5);
                    }
                    y1Var2 = (y1) objN5;
                    objN6 = mVarA.N();
                    if (objN6 == aVar.a()) {
                        i19 = 2;
                        objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                        mVarA.G(objN6);
                    } else {
                        i19 = 2;
                    }
                    b2Var2 = (b2) objN6;
                    objN7 = mVarA.N();
                    if (objN7 == aVar.a()) {
                        b2 b2VarI7 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                        mVarA.G(b2VarI7);
                        objN7 = b2VarI7;
                    }
                    b2Var3 = (b2) objN7;
                    Float fValueOf7 = Float.valueOf(F(y1Var));
                    Float fValueOf8 = Float.valueOf(H(y1Var2));
                    e eVarD4 = e.d(u(b2Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN8 = mVarA.N();
                    if (z5) {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    } else {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    }
                    i20 = i10;
                    z0.e(fValueOf7, fValueOf8, eVarD4, (Function2) objN8, mVarA, 0);
                    s sVarA4 = c.a(context);
                    androidx.compose.ui.e eVarB4 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN9 = mVarA.N();
                    if (z6) {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    } else {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    }
                    Function0 function11 = (Function0) objN9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN10 = mVarA.N();
                    if (z7) {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    } else {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    }
                    androidx.compose.ui.e eVarE4 = w0.e(z.l(eVarB4, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function11, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                    boolean z14 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zW = z14 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                    objN11 = mVarA.N();
                    if (zW) {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar7 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar7);
                        objN11 = aVar7;
                    } else {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar8 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar8);
                        objN11 = aVar8;
                    }
                    androidx.compose.ui.e eVarC4 = t0.c(eVarE4, unit4, (PointerInputEventHandler) objN11);
                    objN12 = mVar4.N();
                    if (objN12 == aVar.a()) {
                        objN12 = new Function1() { // from class: jj0.m
                            public final Object invoke(Object obj3) {
                                return v.A(b2Var5, (r) obj3);
                            }
                        };
                        mVar4.G(objN12);
                    }
                    androidx.compose.ui.e eVarA4 = androidx.compose.ui.layout.s.a(eVarC4, (Function1) objN12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(b2Var)) {
                        mVar4.s(733203349);
                        f fVarB4 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        mVar4.q();
                        fVar2 = fVarB4;
                    } else {
                        mVar4.s(1254537803);
                        mVar4.q();
                        fVar2 = fVar;
                    }
                    objN13 = mVar4.N();
                    if (objN13 == aVar.a()) {
                        objN13 = new Function1() { // from class: jj0.n
                            public final Object invoke(Object obj3) {
                                return v.B(b2Var, (ib.e.c.d) obj3);
                            }
                        };
                        mVar4.G(objN13);
                    }
                    int i33 = i20 << 3;
                    hVar4 = hVar9;
                    m mVar8 = mVar4;
                    dVar9 = dVar14;
                    ib.b.c(fVarA, str5, sVarA4, eVarA4, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar8, ((i20 >> 12) & 112) | 100663296 | (57344 & i33) | (i33 & 458752), (i20 >> 3) & 112, 54976);
                    mVarA = mVar8;
                    mVarA.q();
                } else {
                    eVar5 = eVar4;
                    h hVar10 = hVarE;
                    d dVar15 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    mVarA.s(1251455412);
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objN4 = mVarA.N();
                    if (objN4 == aVar.a()) {
                        objN4 = r2.a(1.0f);
                        mVarA.G(objN4);
                    }
                    y1Var = (y1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == aVar.a()) {
                        objN5 = r2.a(0.0f);
                        mVarA.G(objN5);
                    }
                    y1Var2 = (y1) objN5;
                    objN6 = mVarA.N();
                    if (objN6 == aVar.a()) {
                        i19 = 2;
                        objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                        mVarA.G(objN6);
                    } else {
                        i19 = 2;
                    }
                    b2Var2 = (b2) objN6;
                    objN7 = mVarA.N();
                    if (objN7 == aVar.a()) {
                        b2 b2VarI8 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                        mVarA.G(b2VarI8);
                        objN7 = b2VarI8;
                    }
                    b2Var3 = (b2) objN7;
                    Float fValueOf9 = Float.valueOf(F(y1Var));
                    Float fValueOf10 = Float.valueOf(H(y1Var2));
                    e eVarD5 = e.d(u(b2Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN8 = mVarA.N();
                    if (z5) {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    } else {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    }
                    i20 = i10;
                    z0.e(fValueOf9, fValueOf10, eVarD5, (Function2) objN8, mVarA, 0);
                    s sVarA5 = c.a(context);
                    androidx.compose.ui.e eVarB5 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN9 = mVarA.N();
                    if (z6) {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    } else {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    }
                    Function0 function12 = (Function0) objN9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN10 = mVarA.N();
                    if (z7) {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    } else {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    }
                    androidx.compose.ui.e eVarE5 = w0.e(z.l(eVarB5, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function12, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                    boolean z15 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zW = z15 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                    objN11 = mVarA.N();
                    if (zW) {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar9 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar9);
                        objN11 = aVar9;
                    } else {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar10 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar10);
                        objN11 = aVar10;
                    }
                    androidx.compose.ui.e eVarC5 = t0.c(eVarE5, unit5, (PointerInputEventHandler) objN11);
                    objN12 = mVar4.N();
                    if (objN12 == aVar.a()) {
                        objN12 = new Function1() { // from class: jj0.m
                            public final Object invoke(Object obj3) {
                                return v.A(b2Var5, (r) obj3);
                            }
                        };
                        mVar4.G(objN12);
                    }
                    androidx.compose.ui.e eVarA5 = androidx.compose.ui.layout.s.a(eVarC5, (Function1) objN12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(b2Var)) {
                        mVar4.s(733203349);
                        f fVarB5 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        mVar4.q();
                        fVar2 = fVarB5;
                    } else {
                        mVar4.s(1254537803);
                        mVar4.q();
                        fVar2 = fVar;
                    }
                    objN13 = mVar4.N();
                    if (objN13 == aVar.a()) {
                        objN13 = new Function1() { // from class: jj0.n
                            public final Object invoke(Object obj3) {
                                return v.B(b2Var, (ib.e.c.d) obj3);
                            }
                        };
                        mVar4.G(objN13);
                    }
                    int i34 = i20 << 3;
                    hVar4 = hVar10;
                    m mVar9 = mVar4;
                    dVar9 = dVar15;
                    ib.b.c(fVarA, str5, sVarA5, eVarA5, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar9, ((i20 >> 12) & 112) | 100663296 | (57344 & i34) | (i34 & 458752), (i20 >> 3) & 112, 54976);
                    mVarA = mVar9;
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                f2 = f5;
                mVar2 = mVarA;
                str2 = str5;
                dVar4 = dVar9;
                hVar3 = hVar4;
                function1 = function6;
                eVar3 = eVar5;
                dVar5 = dVar8;
                function4 = function7;
            } else {
                obj = obj;
                mVarA.n();
                function4 = function3;
                function1 = function0;
                f2 = f;
                hVar3 = hVar2;
                dVar4 = dVar3;
                mVar2 = mVarA;
                eVar3 = eVar2;
                dVar5 = dVar2;
                str2 = str;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                final Object obj3 = obj;
                w3VarC.a(new Function2() { // from class: jj0.o
                    public final Object invoke(Object obj4, Object obj5) {
                        return v.C(eVar3, obj3, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (m) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i5 |= KyberEngine.KyberPolyBytes;
        hVar2 = hVar;
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0) {
                dVar3 = dVar;
                if (mVarA.P(dVar3)) {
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
            i5 |= ((i3 & 16) == 0 || !mVarA.P(dVar2)) ? 8192 : 16384;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            i5 |= 196608;
        } else if ((i & 196608) == 0) {
            if (mVarA.changed(str)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i5 |= i7;
        }
        i8 = i5;
        if ((i & 1572864) == 0) {
            if (mVarA.t(z)) {
                i25 = 1048576;
            } else {
                i25 = 524288;
            }
            i9 = i8 | i25;
        } else {
            i9 = i8;
        }
        if ((i & 12582912) == 0) {
            if (mVarA.t(z2)) {
                i24 = 8388608;
            } else {
                i24 = 4194304;
            }
            i9 |= i24;
        }
        if ((i & 100663296) == 0) {
            if (mVarA.t(z3)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i9 |= i23;
        }
        if ((i & 805306368) == 0) {
            if (mVarA.x(j)) {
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
            if (mVarA.P(function3)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i2 | i13;
        } else {
            i12 = i2;
        }
        i14 = i3 & NewHope.SENDB_BYTES;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i2 & 48) != 0) {
            i12 |= mVarA.P(function0) ? 32 : 16;
        }
        i15 = i12;
        i16 = i3 & 4096;
        if (i16 != 0) {
            if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
                i15 |= mVarA.u(f) ? 256 : 128;
            }
            if ((i10 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (mVarA.e(z4, i10 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: jj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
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
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i28 != 0) {
                        hVarE = h.a.e();
                    } else {
                        hVarE = hVar2;
                    }
                    if ((i3 & 8) != 0) {
                        dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: jj0.j
                                public final Object invoke() {
                                    return v.s();
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function0) objN;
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
                mVarA.H();
                if (w.P()) {
                    w.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
                }
                objN2 = mVarA.N();
                aVar = m.a;
                if (objN2 == aVar.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                mVar3 = (f0.m) objN2;
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    b2 b2VarI9 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(b2VarI9);
                    objN3 = b2VarI9;
                }
                b2Var = (b2) objN3;
                if (z) {
                    eVar5 = eVar4;
                    h hVar11 = hVarE;
                    d dVar16 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    mVarA.s(1251455412);
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objN4 = mVarA.N();
                    if (objN4 == aVar.a()) {
                        objN4 = r2.a(1.0f);
                        mVarA.G(objN4);
                    }
                    y1Var = (y1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == aVar.a()) {
                        objN5 = r2.a(0.0f);
                        mVarA.G(objN5);
                    }
                    y1Var2 = (y1) objN5;
                    objN6 = mVarA.N();
                    if (objN6 == aVar.a()) {
                        i19 = 2;
                        objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                        mVarA.G(objN6);
                    } else {
                        i19 = 2;
                    }
                    b2Var2 = (b2) objN6;
                    objN7 = mVarA.N();
                    if (objN7 == aVar.a()) {
                        b2 b2VarI10 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                        mVarA.G(b2VarI10);
                        objN7 = b2VarI10;
                    }
                    b2Var3 = (b2) objN7;
                    Float fValueOf11 = Float.valueOf(F(y1Var));
                    Float fValueOf12 = Float.valueOf(H(y1Var2));
                    e eVarD6 = e.d(u(b2Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN8 = mVarA.N();
                    if (z5) {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    } else {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    }
                    i20 = i10;
                    z0.e(fValueOf11, fValueOf12, eVarD6, (Function2) objN8, mVarA, 0);
                    s sVarA6 = c.a(context);
                    androidx.compose.ui.e eVarB6 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN9 = mVarA.N();
                    if (z6) {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    } else {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    }
                    Function0 function13 = (Function0) objN9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN10 = mVarA.N();
                    if (z7) {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    } else {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    }
                    androidx.compose.ui.e eVarE6 = w0.e(z.l(eVarB6, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function13, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                    boolean z16 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zW = z16 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                    objN11 = mVarA.N();
                    if (zW) {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar11 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar11);
                        objN11 = aVar11;
                    } else {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar12 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar12);
                        objN11 = aVar12;
                    }
                    androidx.compose.ui.e eVarC6 = t0.c(eVarE6, unit6, (PointerInputEventHandler) objN11);
                    objN12 = mVar4.N();
                    if (objN12 == aVar.a()) {
                        objN12 = new Function1() { // from class: jj0.m
                            public final Object invoke(Object obj4) {
                                return v.A(b2Var5, (r) obj4);
                            }
                        };
                        mVar4.G(objN12);
                    }
                    androidx.compose.ui.e eVarA6 = androidx.compose.ui.layout.s.a(eVarC6, (Function1) objN12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(b2Var)) {
                        mVar4.s(733203349);
                        f fVarB6 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        mVar4.q();
                        fVar2 = fVarB6;
                    } else {
                        mVar4.s(1254537803);
                        mVar4.q();
                        fVar2 = fVar;
                    }
                    objN13 = mVar4.N();
                    if (objN13 == aVar.a()) {
                        objN13 = new Function1() { // from class: jj0.n
                            public final Object invoke(Object obj4) {
                                return v.B(b2Var, (ib.e.c.d) obj4);
                            }
                        };
                        mVar4.G(objN13);
                    }
                    int i35 = i20 << 3;
                    hVar4 = hVar11;
                    m mVar10 = mVar4;
                    dVar9 = dVar16;
                    ib.b.c(fVarA, str5, sVarA6, eVarA6, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar10, ((i20 >> 12) & 112) | 100663296 | (57344 & i35) | (i35 & 458752), (i20 >> 3) & 112, 54976);
                    mVarA = mVar10;
                    mVarA.q();
                } else {
                    eVar5 = eVar4;
                    h hVar12 = hVarE;
                    d dVar17 = dVarB;
                    f4 = f3;
                    dVar8 = dVar7;
                    str5 = str4;
                    mVarA.s(1251455412);
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    i17 = (int) (j >> 32);
                    i18 = (int) (4294967295L & j);
                    objN4 = mVarA.N();
                    if (objN4 == aVar.a()) {
                        objN4 = r2.a(1.0f);
                        mVarA.G(objN4);
                    }
                    y1Var = (y1) objN4;
                    objN5 = mVarA.N();
                    if (objN5 == aVar.a()) {
                        objN5 = r2.a(0.0f);
                        mVarA.G(objN5);
                    }
                    y1Var2 = (y1) objN5;
                    objN6 = mVarA.N();
                    if (objN6 == aVar.a()) {
                        i19 = 2;
                        objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                        mVarA.G(objN6);
                    } else {
                        i19 = 2;
                    }
                    b2Var2 = (b2) objN6;
                    objN7 = mVarA.N();
                    if (objN7 == aVar.a()) {
                        b2 b2VarI11 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                        mVarA.G(b2VarI11);
                        objN7 = b2VarI11;
                    }
                    b2Var3 = (b2) objN7;
                    Float fValueOf13 = Float.valueOf(F(y1Var));
                    Float fValueOf14 = Float.valueOf(H(y1Var2));
                    e eVarD7 = e.d(u(b2Var2));
                    if ((i15 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN8 = mVarA.N();
                    if (z5) {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    } else {
                        objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                        mVarA.G(objN8);
                    }
                    i20 = i10;
                    z0.e(fValueOf13, fValueOf14, eVarD7, (Function2) objN8, mVarA, 0);
                    s sVarA7 = c.a(context);
                    androidx.compose.ui.e eVarB7 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                    i21 = i15 & 896;
                    if (i21 == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN9 = mVarA.N();
                    if (z6) {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    } else {
                        y1Var3 = y1Var2;
                        b2Var4 = b2Var2;
                        objN9 = new Function0() { // from class: jj0.k
                            public final Object invoke() {
                                return v.y(f4, y1Var, y1Var3, b2Var4);
                            }
                        };
                        mVarA.G(objN9);
                    }
                    Function0 function14 = (Function0) objN9;
                    if ((i15 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN10 = mVarA.N();
                    if (z7) {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    } else {
                        objN10 = new Function0() { // from class: jj0.l
                            public final Object invoke() {
                                return v.z(function6);
                            }
                        };
                        mVarA.G(objN10);
                    }
                    androidx.compose.ui.e eVarE7 = w0.e(z.l(eVarB7, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function14, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                    boolean z17 = z9 | z8;
                    if ((i20 & 29360128) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zW = z17 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                    objN11 = mVarA.N();
                    if (zW) {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar13 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar13);
                        objN11 = aVar13;
                    } else {
                        mVar4 = mVarA;
                        f5 = f4;
                        fVar = null;
                        b2Var5 = b2Var3;
                        a aVar14 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                        mVar4.G(aVar14);
                        objN11 = aVar14;
                    }
                    androidx.compose.ui.e eVarC7 = t0.c(eVarE7, unit7, (PointerInputEventHandler) objN11);
                    objN12 = mVar4.N();
                    if (objN12 == aVar.a()) {
                        objN12 = new Function1() { // from class: jj0.m
                            public final Object invoke(Object obj4) {
                                return v.A(b2Var5, (r) obj4);
                            }
                        };
                        mVar4.G(objN12);
                    }
                    androidx.compose.ui.e eVarA7 = androidx.compose.ui.layout.s.a(eVarC7, (Function1) objN12);
                    if (obj != 0) {
                        fVarA = g.a(new f.a(context).c(obj), true).a();
                    } else {
                        fVarA = fVar;
                    }
                    if (D(b2Var)) {
                        mVar4.s(733203349);
                        f fVarB7 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                        mVar4.q();
                        fVar2 = fVarB7;
                    } else {
                        mVar4.s(1254537803);
                        mVar4.q();
                        fVar2 = fVar;
                    }
                    objN13 = mVar4.N();
                    if (objN13 == aVar.a()) {
                        objN13 = new Function1() { // from class: jj0.n
                            public final Object invoke(Object obj4) {
                                return v.B(b2Var, (ib.e.c.d) obj4);
                            }
                        };
                        mVar4.G(objN13);
                    }
                    int i36 = i20 << 3;
                    hVar4 = hVar12;
                    m mVar11 = mVar4;
                    dVar9 = dVar17;
                    ib.b.c(fVarA, str5, sVarA7, eVarA7, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar11, ((i20 >> 12) & 112) | 100663296 | (57344 & i36) | (i36 & 458752), (i20 >> 3) & 112, 54976);
                    mVarA = mVar11;
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                f2 = f5;
                mVar2 = mVarA;
                str2 = str5;
                dVar4 = dVar9;
                hVar3 = hVar4;
                function1 = function6;
                eVar3 = eVar5;
                dVar5 = dVar8;
                function4 = function7;
            } else {
                obj = obj;
                mVarA.n();
                function4 = function3;
                function1 = function0;
                f2 = f;
                hVar3 = hVar2;
                dVar4 = dVar3;
                mVar2 = mVarA;
                eVar3 = eVar2;
                dVar5 = dVar2;
                str2 = str;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                final Object obj4 = obj;
                w3VarC.a(new Function2() { // from class: jj0.o
                    public final Object invoke(Object obj5, Object obj6) {
                        return v.C(eVar3, obj4, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (m) obj5, ((Integer) obj6).intValue());
                    }
                });
            }
        }
        i15 |= KyberEngine.KyberPolyBytes;
        if ((i10 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (mVarA.e(z4, i10 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i26 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i28 != 0) {
                    hVarE = h.a.e();
                } else {
                    hVarE = hVar2;
                }
                if ((i3 & 8) != 0) {
                    dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: jj0.j
                            public final Object invoke() {
                                return v.s();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function0) objN;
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
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i28 != 0) {
                    hVarE = h.a.e();
                } else {
                    hVarE = hVar2;
                }
                if ((i3 & 8) != 0) {
                    dVarB = k.k(z7.a, mVarA, z7.b).B(mVarA, 0);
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
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: jj0.j
                            public final Object invoke() {
                                return v.s();
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function0) objN;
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
            mVarA.H();
            if (w.P()) {
                w.Y(-781359214, i10, i15, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AttachmentRendering (AttachmentRendering.kt:94)");
            }
            objN2 = mVarA.N();
            aVar = m.a;
            if (objN2 == aVar.a()) {
                objN2 = l.a();
                mVarA.G(objN2);
            }
            mVar3 = (f0.m) objN2;
            objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                b2 b2VarI12 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(b2VarI12);
                objN3 = b2VarI12;
            }
            b2Var = (b2) objN3;
            if (z) {
                eVar5 = eVar4;
                h hVar13 = hVarE;
                d dVar18 = dVarB;
                f4 = f3;
                dVar8 = dVar7;
                str5 = str4;
                mVarA.s(1251455412);
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                i17 = (int) (j >> 32);
                i18 = (int) (4294967295L & j);
                objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    objN4 = r2.a(1.0f);
                    mVarA.G(objN4);
                }
                y1Var = (y1) objN4;
                objN5 = mVarA.N();
                if (objN5 == aVar.a()) {
                    objN5 = r2.a(0.0f);
                    mVarA.G(objN5);
                }
                y1Var2 = (y1) objN5;
                objN6 = mVarA.N();
                if (objN6 == aVar.a()) {
                    i19 = 2;
                    objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                    mVarA.G(objN6);
                } else {
                    i19 = 2;
                }
                b2Var2 = (b2) objN6;
                objN7 = mVarA.N();
                if (objN7 == aVar.a()) {
                    b2 b2VarI13 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                    mVarA.G(b2VarI13);
                    objN7 = b2VarI13;
                }
                b2Var3 = (b2) objN7;
                Float fValueOf15 = Float.valueOf(F(y1Var));
                Float fValueOf16 = Float.valueOf(H(y1Var2));
                e eVarD8 = e.d(u(b2Var2));
                if ((i15 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN8 = mVarA.N();
                if (z5) {
                    objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                    mVarA.G(objN8);
                } else {
                    objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                    mVarA.G(objN8);
                }
                i20 = i10;
                z0.e(fValueOf15, fValueOf16, eVarD8, (Function2) objN8, mVarA, 0);
                s sVarA8 = c.a(context);
                androidx.compose.ui.e eVarB8 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                i21 = i15 & 896;
                if (i21 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN9 = mVarA.N();
                if (z6) {
                    y1Var3 = y1Var2;
                    b2Var4 = b2Var2;
                    objN9 = new Function0() { // from class: jj0.k
                        public final Object invoke() {
                            return v.y(f4, y1Var, y1Var3, b2Var4);
                        }
                    };
                    mVarA.G(objN9);
                } else {
                    y1Var3 = y1Var2;
                    b2Var4 = b2Var2;
                    objN9 = new Function0() { // from class: jj0.k
                        public final Object invoke() {
                            return v.y(f4, y1Var, y1Var3, b2Var4);
                        }
                    };
                    mVarA.G(objN9);
                }
                Function0 function15 = (Function0) objN9;
                if ((i15 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN10 = mVarA.N();
                if (z7) {
                    objN10 = new Function0() { // from class: jj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    mVarA.G(objN10);
                } else {
                    objN10 = new Function0() { // from class: jj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    mVarA.G(objN10);
                }
                androidx.compose.ui.e eVarE8 = w0.e(z.l(eVarB8, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function15, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                boolean z18 = z9 | z8;
                if ((i20 & 29360128) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zW = z18 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                objN11 = mVarA.N();
                if (zW) {
                    mVar4 = mVarA;
                    f5 = f4;
                    fVar = null;
                    b2Var5 = b2Var3;
                    a aVar15 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                    mVar4.G(aVar15);
                    objN11 = aVar15;
                } else {
                    mVar4 = mVarA;
                    f5 = f4;
                    fVar = null;
                    b2Var5 = b2Var3;
                    a aVar16 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                    mVar4.G(aVar16);
                    objN11 = aVar16;
                }
                androidx.compose.ui.e eVarC8 = t0.c(eVarE8, unit8, (PointerInputEventHandler) objN11);
                objN12 = mVar4.N();
                if (objN12 == aVar.a()) {
                    objN12 = new Function1() { // from class: jj0.m
                        public final Object invoke(Object obj5) {
                            return v.A(b2Var5, (r) obj5);
                        }
                    };
                    mVar4.G(objN12);
                }
                androidx.compose.ui.e eVarA8 = androidx.compose.ui.layout.s.a(eVarC8, (Function1) objN12);
                if (obj != 0) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = fVar;
                }
                if (D(b2Var)) {
                    mVar4.s(733203349);
                    f fVarB8 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                    mVar4.q();
                    fVar2 = fVarB8;
                } else {
                    mVar4.s(1254537803);
                    mVar4.q();
                    fVar2 = fVar;
                }
                objN13 = mVar4.N();
                if (objN13 == aVar.a()) {
                    objN13 = new Function1() { // from class: jj0.n
                        public final Object invoke(Object obj5) {
                            return v.B(b2Var, (ib.e.c.d) obj5);
                        }
                    };
                    mVar4.G(objN13);
                }
                int i37 = i20 << 3;
                hVar4 = hVar13;
                m mVar12 = mVar4;
                dVar9 = dVar18;
                ib.b.c(fVarA, str5, sVarA8, eVarA8, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar12, ((i20 >> 12) & 112) | 100663296 | (57344 & i37) | (i37 & 458752), (i20 >> 3) & 112, 54976);
                mVarA = mVar12;
                mVarA.q();
            } else {
                eVar5 = eVar4;
                h hVar14 = hVarE;
                d dVar19 = dVarB;
                f4 = f3;
                dVar8 = dVar7;
                str5 = str4;
                mVarA.s(1251455412);
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                i17 = (int) (j >> 32);
                i18 = (int) (4294967295L & j);
                objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    objN4 = r2.a(1.0f);
                    mVarA.G(objN4);
                }
                y1Var = (y1) objN4;
                objN5 = mVarA.N();
                if (objN5 == aVar.a()) {
                    objN5 = r2.a(0.0f);
                    mVarA.G(objN5);
                }
                y1Var2 = (y1) objN5;
                objN6 = mVarA.N();
                if (objN6 == aVar.a()) {
                    i19 = 2;
                    objN6 = j4.i(e.d(e.b.c()), (i4) null, 2, (Object) null);
                    mVarA.G(objN6);
                } else {
                    i19 = 2;
                }
                b2Var2 = (b2) objN6;
                objN7 = mVarA.N();
                if (objN7 == aVar.a()) {
                    b2 b2VarI14 = j4.i(r.b(r.b.a()), (i4) null, i19, (Object) null);
                    mVarA.G(b2VarI14);
                    objN7 = b2VarI14;
                }
                b2Var3 = (b2) objN7;
                Float fValueOf17 = Float.valueOf(F(y1Var));
                Float fValueOf18 = Float.valueOf(H(y1Var2));
                e eVarD9 = e.d(u(b2Var2));
                if ((i15 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN8 = mVarA.N();
                if (z5) {
                    objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                    mVarA.G(objN8);
                } else {
                    objN8 = new b(function7, y1Var, b2Var2, y1Var2, null);
                    mVarA.G(objN8);
                }
                i20 = i10;
                z0.e(fValueOf17, fValueOf18, eVarD9, (Function2) objN8, mVarA, 0);
                s sVarA9 = c.a(context);
                androidx.compose.ui.e eVarB9 = f2.e.b(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null));
                i21 = i15 & 896;
                if (i21 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN9 = mVarA.N();
                if (z6) {
                    y1Var3 = y1Var2;
                    b2Var4 = b2Var2;
                    objN9 = new Function0() { // from class: jj0.k
                        public final Object invoke() {
                            return v.y(f4, y1Var, y1Var3, b2Var4);
                        }
                    };
                    mVarA.G(objN9);
                } else {
                    y1Var3 = y1Var2;
                    b2Var4 = b2Var2;
                    objN9 = new Function0() { // from class: jj0.k
                        public final Object invoke() {
                            return v.y(f4, y1Var, y1Var3, b2Var4);
                        }
                    };
                    mVarA.G(objN9);
                }
                Function0 function16 = (Function0) objN9;
                if ((i15 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN10 = mVarA.N();
                if (z7) {
                    objN10 = new Function0() { // from class: jj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    mVarA.G(objN10);
                } else {
                    objN10 = new Function0() { // from class: jj0.l
                        public final Object invoke() {
                            return v.z(function6);
                        }
                    };
                    mVarA.G(objN10);
                }
                androidx.compose.ui.e eVarE9 = w0.e(z.l(eVarB9, mVar3, (e1) null, false, (String) null, (j) null, (String) null, (Function0) null, function16, false, (Function0) objN10, 380, (Object) null), F(y1Var), F(y1Var), 0.0f, Float.intBitsToFloat((int) (u(b2Var4) >> 32)), Float.intBitsToFloat((int) (u(b2Var4) & 4294967295L)), 0.0f, 0.0f, 0.0f, H(y1Var3), 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524004, (Object) null);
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
                boolean z19 = z9 | z8;
                if ((i20 & 29360128) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zW = z19 | z10 | ((i20 & 234881024) == 67108864) | mVarA.w(i17) | mVarA.w(i18);
                objN11 = mVarA.N();
                if (zW) {
                    mVar4 = mVarA;
                    f5 = f4;
                    fVar = null;
                    b2Var5 = b2Var3;
                    a aVar17 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                    mVar4.G(aVar17);
                    objN11 = aVar17;
                } else {
                    mVar4 = mVarA;
                    f5 = f4;
                    fVar = null;
                    b2Var5 = b2Var3;
                    a aVar18 = new a(y1Var, z, f5, z2, z3, i17, i18, y1Var3, b2Var4, b2Var5);
                    mVar4.G(aVar18);
                    objN11 = aVar18;
                }
                androidx.compose.ui.e eVarC9 = t0.c(eVarE9, unit9, (PointerInputEventHandler) objN11);
                objN12 = mVar4.N();
                if (objN12 == aVar.a()) {
                    objN12 = new Function1() { // from class: jj0.m
                        public final Object invoke(Object obj5) {
                            return v.A(b2Var5, (r) obj5);
                        }
                    };
                    mVar4.G(objN12);
                }
                androidx.compose.ui.e eVarA9 = androidx.compose.ui.layout.s.a(eVarC9, (Function1) objN12);
                if (obj != 0) {
                    fVarA = g.a(new f.a(context).c(obj), true).a();
                } else {
                    fVarA = fVar;
                }
                if (D(b2Var)) {
                    mVar4.s(733203349);
                    f fVarB9 = androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k.j(z7.a, mVar4, z7.b).getChatFeed().getPlaceholderBackground(), 0, 2, (Object) null);
                    mVar4.q();
                    fVar2 = fVarB9;
                } else {
                    mVar4.s(1254537803);
                    mVar4.q();
                    fVar2 = fVar;
                }
                objN13 = mVar4.N();
                if (objN13 == aVar.a()) {
                    objN13 = new Function1() { // from class: jj0.n
                        public final Object invoke(Object obj5) {
                            return v.B(b2Var, (ib.e.c.d) obj5);
                        }
                    };
                    mVar4.G(objN13);
                }
                int i38 = i20 << 3;
                hVar4 = hVar14;
                m mVar13 = mVar4;
                dVar9 = dVar19;
                ib.b.c(fVarA, str5, sVarA9, eVarA9, dVar9, dVar8, (d) null, (Function1) null, (Function1) objN13, (Function1) null, (b2.e) null, hVar4, 0.0f, fVar2, 0, false, mVar13, ((i20 >> 12) & 112) | 100663296 | (57344 & i38) | (i38 & 458752), (i20 >> 3) & 112, 54976);
                mVarA = mVar13;
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
            f2 = f5;
            mVar2 = mVarA;
            str2 = str5;
            dVar4 = dVar9;
            hVar3 = hVar4;
            function1 = function6;
            eVar3 = eVar5;
            dVar5 = dVar8;
            function4 = function7;
        } else {
            obj = obj;
            mVarA.n();
            function4 = function3;
            function1 = function0;
            f2 = f;
            hVar3 = hVar2;
            dVar4 = dVar3;
            mVar2 = mVarA;
            eVar3 = eVar2;
            dVar5 = dVar2;
            str2 = str;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            final Object obj5 = obj;
            w3VarC.a(new Function2() { // from class: jj0.o
                public final Object invoke(Object obj6, Object obj7) {
                    return v.C(eVar3, obj5, hVar3, dVar4, dVar5, str2, z, z2, z3, j, function4, function1, f2, i, i2, i3, (m) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(y1 y1Var, float f) {
        y1Var.n(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long u(b2<e> b2Var) {
        return ((e) b2Var.getValue()).t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(b2<e> b2Var, long j) {
        b2Var.setValue(e.d(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(b2<r> b2Var) {
        return ((r) b2Var.getValue()).j();
    }

    private static final void x(b2<r> b2Var, long j) {
        b2Var.setValue(r.b(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(float f, y1 y1Var, y1 y1Var2, b2 b2Var) {
        float F = F(y1Var);
        if (F > 1.0f) {
            t(y1Var2, 0.0f);
            v(b2Var, e.b.c());
            G(y1Var, 1.0f);
        } else {
            G(y1Var, RangesKt.coerceIn(F * 2, 1.0f, f));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
