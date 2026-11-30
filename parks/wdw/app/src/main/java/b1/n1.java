package b1;

import androidx.compose.ui.platform.b3;
import androidx.compose.ui.platform.z2;
import j3.TextLayoutResult;
import j3.e3;
import j3.f3;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import o3.TextFieldValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q4;
import p009p0.b6;
import p009p0.k3;
import p009p0.m3;
import p009p0.p3;
import p009p0.s2;
import p009p0.x5;
import p009p0.y4;
import p009p0.z4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010 \u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0000¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\b2\b\b\u0002\u0010/\u001a\u00020\rH\u0000¢\u0006\u0004\b0\u0010\u0010J\u000f\u00101\u001a\u00020\bH\u0000¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u00020\b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0006H\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0006H\u0000¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\bH\u0000¢\u0006\u0004\b:\u00102J\u000f\u0010;\u001a\u00020\rH\u0000¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\bH\u0080@¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010<J\u000f\u0010?\u001a\u00020\rH\u0000¢\u0006\u0004\b?\u0010<J\u000f\u0010@\u001a\u00020\rH\u0000¢\u0006\u0004\b@\u0010<J\u000f\u0010A\u001a\u00020\rH\u0000¢\u0006\u0004\bA\u0010<J\u001b\u0010C\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010B\u001a\u00020\rH\u0000¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\bE\u0010\u0013J\u0011\u0010F\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\bF\u0010\u0013J\u000f\u0010G\u001a\u00020\bH\u0000¢\u0006\u0004\bG\u00102J\u000f\u0010H\u001a\u00020\bH\u0000¢\u0006\u0004\bH\u00102J\u0017\u0010I\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00192\u0006\u0010O\u001a\u00020NH\u0000¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\bH\u0000¢\u0006\u0004\bR\u00102J\u000f\u0010S\u001a\u00020\bH\u0000¢\u0006\u0004\bS\u00102J\u000f\u0010T\u001a\u00020\rH\u0000¢\u0006\u0004\bT\u0010<R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\"\u0010`\u001a\u00020Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R.\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00170q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R/\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010}8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R,\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R,\u0010¤\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R,\u0010´\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R0\u0010¹\u0001\u001a\u00020\r2\u0007\u0010µ\u0001\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¶\u0001\u0010s\u001a\u0005\b·\u0001\u0010<\"\u0005\b¸\u0001\u0010\u0010R0\u0010½\u0001\u001a\u00020\r2\u0007\u0010µ\u0001\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bº\u0001\u0010s\u001a\u0005\b»\u0001\u0010<\"\u0005\b¼\u0001\u0010\u0010R\u0018\u0010¿\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u00101R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÃ\u0001\u00101R8\u0010Ë\u0001\u001a\u0005\u0018\u00010Å\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010Å\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÆ\u0001\u0010s\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R4\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\bH\u0010s\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0005\bÎ\u0001\u00105R\u0019\u0010Ò\u0001\u001a\u00030Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bA\u0010Ñ\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010Ó\u0001R\u001b\u0010×\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010Ö\u0001R)\u0010Û\u0001\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b>\u0010Á\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0005\bÚ\u0001\u0010\nR7\u0010á\u0001\u001a\u0005\u0018\u00010Ü\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010Ü\u00018B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0004\b@\u0010s\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R0\u0010é\u0001\u001a\u00030â\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0005\b:\u0010ã\u0001\u0012\u0005\bè\u0001\u00102\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R\u001d\u0010ì\u0001\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bC\u0010ê\u0001\u001a\u0005\bë\u0001\u0010.R \u0010ò\u0001\u001a\u00030í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R&\u0010õ\u0001\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b(\u0010Ø\u0001\u001a\u0005\bó\u0001\u0010<\"\u0005\bô\u0001\u0010\u0010R\u0016\u0010÷\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bö\u0001\u0010<R\u0016\u0010ù\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bø\u0001\u0010<R(\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R\u0019\u0010\u0080\u0002\u001a\u0004\u0018\u00010&8@X\u0080\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0015\u0010\u0084\u0002\u001a\u00030\u0081\u00028F¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001d\u0010\u0087\u0002\u001a\u00020\r8@X\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u0086\u0002\u00102\u001a\u0005\b\u0085\u0002\u0010<¨\u0006\u0088\u0002"}, d2 = {"Lb1/n1;", "", "Lp0/x5;", "undoManager", "<init>", "(Lp0/x5;)V", "Lj3/e3;", "selection", "", "p0", "(Lj3/e3;)V", "q0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "show", "T0", "(Z)V", "Lkotlinx/coroutines/f2;", "R0", "()Lkotlinx/coroutines/f2;", "Lh2/g;", "M", "()Lh2/g;", "Lo3/t0;", "value", "Lh2/e;", "currentPosition", "isStartOfSelection", "isStartHandle", "Lb1/g0;", "adjustment", "isTouchBasedSelection", "U0", "(Lo3/t0;JZZLb1/g0;Z)J", "Lp0/z1;", "handleState", "D0", "(Lp0/z1;)V", "Lj3/e;", "annotatedString", "C", "(Lj3/e;J)Lo3/t0;", "Lp0/m3;", "l0", "(Z)Lp0/m3;", "D", "()Lp0/m3;", "showFloatingToolbar", "H", "J", "()V", "position", "F", "(Lh2/e;)V", "range", "K0", "(J)V", "y0", "z", "v", "()Z", "S0", "x", "w", "y", "u", "cancelSelection", "A", "(Z)Lkotlinx/coroutines/f2;", "s0", "E", "t0", "t", "W", "(Z)J", "", "V", "(Z)F", "Lx3/d;", "density", "Q", "(Lx3/d;)J", "Q0", "m0", "o0", "a", "Lp0/x5;", "j0", "()Lp0/x5;", "Lo3/i0;", "b", "Lo3/i0;", "b0", "()Lo3/i0;", "G0", "(Lo3/i0;)V", "offsetMapping", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "c0", "()Lkotlin/jvm/functions/Function1;", "H0", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "Lp0/s2;", "d", "Lp0/s2;", "e0", "()Lp0/s2;", "L0", "(Lp0/s2;)V", "state", "Ln1/b2;", "e", "Ln1/b2;", "valueState", "Lo3/e1;", "f", "Lo3/e1;", "getVisualTransformation$foundation_release", "()Lo3/e1;", "P0", "(Lo3/e1;)V", "visualTransformation", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "getRequestAutofillAction$foundation_release", "()Lkotlin/jvm/functions/Function0;", "J0", "(Lkotlin/jvm/functions/Function0;)V", "requestAutofillAction", "Landroidx/compose/ui/platform/d1;", "h", "Landroidx/compose/ui/platform/d1;", "L", "()Landroidx/compose/ui/platform/d1;", "v0", "(Landroidx/compose/ui/platform/d1;)V", "clipboard", "Lkotlinx/coroutines/p0;", "i", "Lkotlinx/coroutines/p0;", "O", "()Lkotlinx/coroutines/p0;", "w0", "(Lkotlinx/coroutines/p0;)V", "coroutineScope", "Lb1/s;", "j", "Lb1/s;", "d0", "()Lb1/s;", "I0", "(Lb1/s;)V", "platformSelectionBehaviors", "Landroidx/compose/ui/platform/z2;", "k", "Landroidx/compose/ui/platform/z2;", "f0", "()Landroidx/compose/ui/platform/z2;", "M0", "(Landroidx/compose/ui/platform/z2;)V", "textToolbar", "Lo2/a;", "l", "Lo2/a;", "X", "()Lo2/a;", "E0", "(Lo2/a;)V", "hapticFeedBack", "Landroidx/compose/ui/focus/k;", "m", "Landroidx/compose/ui/focus/k;", "U", "()Landroidx/compose/ui/focus/k;", "C0", "(Landroidx/compose/ui/focus/k;)V", "focusRequester", "<set-?>", "n", "S", "A0", "editable", "o", "T", "B0", "enabled", "p", "dragBeginPosition", "q", "Lj3/e3;", "dragBeginSelection", "r", "dragTotalDistance", "Lp0/y1;", "s", "R", "()Lp0/y1;", "z0", "(Lp0/y1;)V", "draggingHandle", "P", "()Lh2/e;", "x0", "currentDragPosition", "", "I", "previousRawDragOffset", "Lo3/t0;", "oldValue", "Lb1/s0;", "Lb1/s0;", "previousSelectionLayout", "Z", "()Lj3/e3;", "F0", "latestSelection", "Landroidx/compose/ui/platform/c1;", "K", "()Landroidx/compose/ui/platform/c1;", "u0", "(Landroidx/compose/ui/platform/c1;)V", "clipEntry", "Lv0/i;", "Lv0/i;", "getToolbarRequester$foundation_release", "()Lv0/i;", "setToolbarRequester$foundation_release", "(Lv0/i;)V", "getToolbarRequester$foundation_release$annotations", "toolbarRequester", "Lp0/m3;", "h0", "touchSelectionObserver", "Lb1/p;", "B", "Lb1/p;", "a0", "()Lb1/p;", "mouseSelectionObserver", "getTextToolbarShownViaProvider$foundation_release", "N0", "textToolbarShownViaProvider", "n0", "isPassword", "Y", "hasSelection", "k0", "()Lo3/t0;", "O0", "(Lo3/t0;)V", "i0", "()Lj3/e;", "transformedText", "Landroidx/compose/ui/e;", "N", "()Landroidx/compose/ui/e;", "contextMenuAreaModifier", "g0", "getTextToolbarShown$foundation_release$annotations", "textToolbarShown", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1348:1\n85#2:1349\n117#2,2:1350\n85#2:1352\n117#2,2:1353\n85#2:1355\n117#2,2:1356\n85#2:1358\n117#2,2:1359\n85#2:1361\n117#2,2:1362\n1#3:1364\n30#4:1365\n30#4:1376\n30#4:1383\n53#5,3:1366\n53#5,3:1377\n70#5:1381\n53#5,3:1384\n70#5:1388\n60#5:1391\n60#5:1394\n70#5:1397\n604#6,7:1369\n69#7:1380\n69#7:1387\n65#7:1390\n65#7:1393\n69#7:1396\n22#8:1382\n22#8:1389\n22#8:1392\n22#8:1395\n22#8:1398\n113#9:1399\n85#10,5:1400\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n*L\n141#1:1349\n141#1:1350,2\n144#1:1352\n144#1:1353,2\n172#1:1355\n172#1:1356,2\n176#1:1358\n176#1:1359,2\n208#1:1361\n208#1:1362,2\n936#1:1365\n1088#1:1376\n1098#1:1383\n936#1:1366,3\n1088#1:1377,3\n1093#1:1381\n1098#1:1384,3\n1103#1:1388\n1105#1:1391\n1106#1:1394\n1109#1:1397\n956#1:1369,7\n1093#1:1380\n1103#1:1387\n1105#1:1390\n1106#1:1393\n1109#1:1396\n1093#1:1382\n1103#1:1389\n1105#1:1392\n1106#1:1395\n1109#1:1398\n1109#1:1399\n233#1:1400,5\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final m3 touchSelectionObserver;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final p mouseSelectionObserver;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean textToolbarShownViaProvider;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final x5 undoManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o3.i0 offsetMapping;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super TextFieldValue, Unit> onValueChange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private s2 state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2<TextFieldValue> valueState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o3.e1 visualTransformation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function0<Unit> requestAutofillAction;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.platform.d1 clipboard;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private kotlinx.coroutines.p0 coroutineScope;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private s platformSelectionBehaviors;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private z2 textToolbar;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private o2.a hapticFeedBack;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.focus.k focusRequester;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 editable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 enabled;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long dragBeginPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private e3 dragBeginSelection;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long dragTotalDistance;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 draggingHandle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 currentDragPosition;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int previousRawDragOffset;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private TextFieldValue oldValue;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private s0 previousSelectionLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private e3 latestSelection;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 clipEntry;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private v0.i toolbarRequester;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", f = "TextFieldSelectionManager.kt", i = {}, l = {218, 219}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8001o;

        a(Continuation<? super a> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return n1.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r5.q0(r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f8001o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L37
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                b1.n1 r5 = b1.n1.this
                r4.f8001o = r3
                java.lang.Object r5 = r5.S0(r4)
                if (r5 != r0) goto L2c
                goto L36
            L2c:
                b1.n1 r5 = b1.n1.this
                r4.f8001o = r2
                java.lang.Object r4 = b1.n1.j(r5, r4)
                if (r4 != r0) goto L37
            L36:
                return r0
            L37:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: b1.n1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", f = "TextFieldSelectionManager.kt", i = {}, l = {225, 226}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8003o;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return n1.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r5.q0(r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f8003o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L37
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                b1.n1 r5 = b1.n1.this
                r4.f8003o = r3
                java.lang.Object r5 = r5.S0(r4)
                if (r5 != r0) goto L2c
                goto L36
            L2c:
                b1.n1 r5 = b1.n1.this
                r4.f8003o = r2
                java.lang.Object r5 = b1.n1.j(r5, r4)
                if (r5 != r0) goto L37
            L36:
                return r0
            L37:
                b1.n1 r4 = b1.n1.this
                r4.N0(r3)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: b1.n1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$3", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8005o;

        c(Continuation<? super c> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return n1.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f8005o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            n1.this.N0(false);
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", f = "TextFieldSelectionManager.kt", i = {}, l = {816}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8007o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f8009q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z5, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8009q = z5;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n1.this.new d(this.f8009q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8007o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (e3.h(n1.this.k0().getSelection())) {
                    return Unit.INSTANCE;
                }
                androidx.compose.ui.platform.d1 clipboard = n1.this.getClipboard();
                if (clipboard != null) {
                    androidx.compose.ui.platform.c1 c1VarE = g0.b.e(o3.u0.a(n1.this.k0()));
                    this.f8007o = 1;
                    if (clipboard.b(c1VarE, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.f8009q) {
                return Unit.INSTANCE;
            }
            int iK = e3.k(n1.this.k0().getSelection());
            n1 n1Var = n1.this;
            TextFieldValue textFieldValueC = n1Var.C(n1Var.k0().getText(), f3.b(iK, iK));
            n1.this.c0().invoke(textFieldValueC);
            n1.this.F0(e3.b(textFieldValueC.getSelection()));
            n1.this.D0(p009p0.z1.None);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"b1/n1$e", "Lp0/m3;", "Lh2/e;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "c", "delta", "b", "onStop", "onCancel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e implements m3 {
        e() {
        }

        @Override // p009p0.m3
        public void a(long point) {
        }

        @Override // p009p0.m3
        public void b(long delta) {
            z4 z4VarN;
            o2.a hapticFeedBack;
            n1 n1Var = n1.this;
            n1Var.dragTotalDistance = h2.e.q(n1Var.dragTotalDistance, delta);
            s2 state = n1.this.getState();
            if (state == null || (z4VarN = state.n()) == null) {
                return;
            }
            n1 n1Var2 = n1.this;
            n1Var2.x0(h2.e.d(h2.e.q(n1Var2.dragBeginPosition, n1Var2.dragTotalDistance)));
            o3.i0 offsetMapping = n1Var2.getOffsetMapping();
            h2.e eVarP = n1Var2.P();
            Intrinsics.checkNotNull(eVarP);
            int iTransformedToOriginal = offsetMapping.transformedToOriginal(z4.e(z4VarN, eVarP.getPackedValue(), false, 2, null));
            long jB = f3.b(iTransformedToOriginal, iTransformedToOriginal);
            if (e3.g(jB, n1Var2.k0().getSelection())) {
                return;
            }
            s2 state2 = n1Var2.getState();
            if ((state2 == null || state2.C()) && (hapticFeedBack = n1Var2.getHapticFeedBack()) != null) {
                hapticFeedBack.a(o2.b.INSTANCE.j());
            }
            n1Var2.c0().invoke(n1Var2.C(n1Var2.k0().getText(), jB));
            n1Var2.F0(e3.b(jB));
        }

        @Override // p009p0.m3
        public void c(long startPoint) {
            z4 z4VarN;
            long jA = q0.a(n1.this.W(true));
            s2 state = n1.this.getState();
            if (state == null || (z4VarN = state.n()) == null) {
                return;
            }
            long jK = z4VarN.k(jA);
            n1.this.dragBeginPosition = jK;
            n1.this.x0(h2.e.d(jK));
            n1.this.dragTotalDistance = h2.e.INSTANCE.c();
            n1.this.z0(p009p0.y1.Cursor);
            n1.this.T0(false);
        }

        @Override // p009p0.m3
        public void d() {
            n1.this.z0(null);
            n1.this.x0(null);
        }

        @Override // p009p0.m3
        public void onCancel() {
        }

        @Override // p009p0.m3
        public void onStop() {
            n1.this.z0(null);
            n1.this.x0(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", i = {}, l = {872}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8011o;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n1.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8011o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (e3.h(n1.this.k0().getSelection())) {
                    return Unit.INSTANCE;
                }
                androidx.compose.ui.platform.d1 clipboard = n1.this.getClipboard();
                if (clipboard != null) {
                    androidx.compose.ui.platform.c1 c1VarE = g0.b.e(o3.u0.a(n1.this.k0()));
                    this.f8011o = 1;
                    if (clipboard.b(c1VarE, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            j3.e eVarS = o3.u0.c(n1.this.k0(), n1.this.k0().m().length()).s(o3.u0.b(n1.this.k0(), n1.this.k0().m().length()));
            int iL = e3.l(n1.this.k0().getSelection());
            TextFieldValue textFieldValueC = n1.this.C(eVarS, f3.b(iL, iL));
            n1.this.c0().invoke(textFieldValueC);
            n1.this.F0(e3.b(textFieldValueC.getSelection()));
            n1.this.D0(p009p0.z1.None);
            x5 undoManager = n1.this.getUndoManager();
            if (undoManager != null) {
                undoManager.a();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"b1/n1$g", "Lp0/m3;", "Lh2/e;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "c", "delta", "b", "onStop", "onCancel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g implements m3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8014b;

        g(boolean z5) {
            this.f8014b = z5;
        }

        @Override // p009p0.m3
        public void a(long point) {
            z4 z4VarN;
            n1.this.z0(this.f8014b ? p009p0.y1.SelectionStart : p009p0.y1.SelectionEnd);
            long jA = q0.a(n1.this.W(this.f8014b));
            s2 state = n1.this.getState();
            if (state == null || (z4VarN = state.n()) == null) {
                return;
            }
            long jK = z4VarN.k(jA);
            n1.this.dragBeginPosition = jK;
            n1.this.x0(h2.e.d(jK));
            n1.this.dragTotalDistance = h2.e.INSTANCE.c();
            n1.this.previousRawDragOffset = -1;
            s2 state2 = n1.this.getState();
            if (state2 != null) {
                state2.M(true);
            }
            n1.this.T0(false);
        }

        @Override // p009p0.m3
        public void b(long delta) {
            n1 n1Var = n1.this;
            n1Var.dragTotalDistance = h2.e.q(n1Var.dragTotalDistance, delta);
            n1 n1Var2 = n1.this;
            n1Var2.x0(h2.e.d(h2.e.q(n1Var2.dragBeginPosition, n1.this.dragTotalDistance)));
            n1 n1Var3 = n1.this;
            TextFieldValue textFieldValueK0 = n1Var3.k0();
            h2.e eVarP = n1.this.P();
            Intrinsics.checkNotNull(eVarP);
            n1Var3.U0(textFieldValueK0, eVarP.getPackedValue(), false, this.f8014b, g0.INSTANCE.k(), true);
            n1.this.T0(false);
        }

        @Override // p009p0.m3
        public void c(long startPoint) {
        }

        @Override // p009p0.m3
        public void d() {
            n1.this.z0(null);
            n1.this.x0(null);
            n1.this.T0(true);
        }

        @Override // p009p0.m3
        public void onCancel() {
        }

        @Override // p009p0.m3
        public void onStop() {
            n1.this.z0(null);
            n1.this.x0(null);
            n1.this.T0(true);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", i = {}, l = {539}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8015o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ s f8016p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f8017q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f8018r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ e3 f8019s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ n1 f8020t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ o3.i0 f8021u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(s sVar, String str, long j6, e3 e3Var, n1 n1Var, o3.i0 i0Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f8016p = sVar;
            this.f8017q = str;
            this.f8018r = j6;
            this.f8019s = e3Var;
            this.f8020t = n1Var;
            this.f8021u = i0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f8016p, this.f8017q, this.f8018r, this.f8019s, this.f8020t, this.f8021u, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8015o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = this.f8016p;
                String str = this.f8017q;
                long j6 = this.f8018r;
                this.f8015o = 1;
                obj = sVar.b(str, j6, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            e3 e3Var = (e3) obj;
            if (e3Var == null) {
                return Unit.INSTANCE;
            }
            o3.i0 i0Var = this.f8021u;
            long packedValue = e3Var.getPackedValue();
            long jB = f3.b(i0Var.transformedToOriginal(e3.n(packedValue)), i0Var.transformedToOriginal(e3.i(packedValue)));
            if (!e3.f(jB, this.f8019s) && Intrinsics.areEqual(this.f8020t.k0().m(), this.f8017q) && this.f8021u == this.f8020t.getOffsetMapping()) {
                Function1<TextFieldValue, Unit> function1C0 = this.f8020t.c0();
                n1 n1Var = this.f8020t;
                function1C0.invoke(n1Var.C(n1Var.k0().getText(), jB));
                this.f8020t.F0(e3.b(jB));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"b1/n1$i", "Lb1/p;", "Lh2/e;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "Lb1/g0;", "adjustment", "", "clickCount", "c", "(JLb1/g0;I)Z", "a", "(JLb1/g0;)Z", "Lo3/t0;", "value", "currentPosition", "isStartOfSelection", "Lj3/e3;", "f", "(Lo3/t0;JZLb1/g0;)J", "", "b", "()V", "Z", "isDoubleOrTripleClickSelectionOnly", "()Z", "setDoubleOrTripleClickSelectionOnly", "(Z)V", "Lj3/e3;", "getInitialSelection", "()Lj3/e3;", "setInitialSelection", "(Lj3/e3;)V", "initialSelection", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class i implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isDoubleOrTripleClickSelectionOnly = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private e3 initialSelection;

        i() {
        }

        @Override // b1.p
        public boolean a(long dragPosition, g0 adjustment) {
            s2 state;
            if (!n1.this.T() || n1.this.k0().m().length() == 0 || (state = n1.this.getState()) == null || state.n() == null) {
                return false;
            }
            f(n1.this.k0(), dragPosition, false, adjustment);
            return true;
        }

        @Override // b1.p
        public void b() {
            if (this.isDoubleOrTripleClickSelectionOnly) {
                n1.this.p0(this.initialSelection);
            }
        }

        @Override // b1.p
        public boolean c(long downPosition, g0 adjustment, int clickCount) {
            s2 state;
            if (!n1.this.T() || n1.this.k0().m().length() == 0 || (state = n1.this.getState()) == null || state.n() == null) {
                return false;
            }
            androidx.compose.ui.focus.k focusRequester = n1.this.getFocusRequester();
            if (focusRequester != null) {
                androidx.compose.ui.focus.k.g(focusRequester, 0, 1, null);
            }
            n1.this.dragBeginPosition = downPosition;
            n1.this.previousRawDragOffset = -1;
            n1.I(n1.this, false, 1, null);
            long jF = f(n1.this.k0(), n1.this.dragBeginPosition, true, adjustment);
            if (clickCount >= 2) {
                this.isDoubleOrTripleClickSelectionOnly = true;
                this.initialSelection = e3.b(jF);
            }
            return true;
        }

        @Override // b1.p
        public boolean d(long dragPosition) {
            s2 state;
            if (!n1.this.T() || n1.this.k0().m().length() == 0 || (state = n1.this.getState()) == null || state.n() == null) {
                return false;
            }
            f(n1.this.k0(), dragPosition, false, g0.INSTANCE.l());
            return true;
        }

        @Override // b1.p
        public boolean e(long downPosition) {
            s2 state = n1.this.getState();
            if (state == null || state.n() == null || !n1.this.T()) {
                return false;
            }
            n1.this.previousRawDragOffset = -1;
            f(n1.this.k0(), downPosition, false, g0.INSTANCE.l());
            return true;
        }

        public final long f(TextFieldValue value, long currentPosition, boolean isStartOfSelection, g0 adjustment) {
            long jU0 = n1.this.U0(value, currentPosition, isStartOfSelection, false, adjustment, false);
            if (!e3.f(jU0, this.initialSelection)) {
                this.isDoubleOrTripleClickSelectionOnly = false;
            }
            n1.this.D0(e3.h(jU0) ? p009p0.z1.Cursor : p009p0.z1.Selection);
            return jU0;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", i = {}, l = {783}, m = "notifyPlatformSelectionBehaviorsOnShowContextMenu", n = {}, s = {})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f8025o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f8027q;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8025o = obj;
            this.f8027q |= androidx.customview.widget.a.INVALID_ID;
            return n1.this.q0(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", f = "TextFieldSelectionManager.kt", i = {}, l = {841, 841}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8028o;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n1.this.new k(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            if (r5 == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f8028o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3f
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L32
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                b1.n1 r5 = b1.n1.this
                androidx.compose.ui.platform.d1 r5 = r5.getClipboard()
                if (r5 == 0) goto Lc5
                r4.f8028o = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L32
                goto L3e
            L32:
                androidx.compose.ui.platform.c1 r5 = (androidx.compose.ui.platform.c1) r5
                if (r5 == 0) goto Lc5
                r4.f8028o = r2
                java.lang.Object r5 = g0.b.d(r5, r4)
                if (r5 != r0) goto L3f
            L3e:
                return r0
            L3f:
                j3.e r5 = (j3.e) r5
                if (r5 != 0) goto L45
                goto Lc5
            L45:
                b1.n1 r0 = b1.n1.this
                o3.t0 r0 = r0.k0()
                b1.n1 r1 = b1.n1.this
                o3.t0 r1 = r1.k0()
                java.lang.String r1 = r1.m()
                int r1 = r1.length()
                j3.e r0 = o3.u0.c(r0, r1)
                j3.e r0 = r0.s(r5)
                b1.n1 r1 = b1.n1.this
                o3.t0 r1 = r1.k0()
                b1.n1 r2 = b1.n1.this
                o3.t0 r2 = r2.k0()
                java.lang.String r2 = r2.m()
                int r2 = r2.length()
                j3.e r1 = o3.u0.b(r1, r2)
                j3.e r0 = r0.s(r1)
                b1.n1 r1 = b1.n1.this
                o3.t0 r1 = r1.k0()
                long r1 = r1.getSelection()
                int r1 = j3.e3.l(r1)
                int r5 = r5.length()
                int r1 = r1 + r5
                b1.n1 r5 = b1.n1.this
                long r1 = j3.f3.b(r1, r1)
                o3.t0 r5 = b1.n1.d(r5, r0, r1)
                b1.n1 r0 = b1.n1.this
                kotlin.jvm.functions.Function1 r0 = r0.c0()
                r0.invoke(r5)
                b1.n1 r0 = b1.n1.this
                long r1 = r5.getSelection()
                j3.e3 r5 = j3.e3.b(r1)
                r0.F0(r5)
                b1.n1 r5 = b1.n1.this
                p0.z1 r0 = p009p0.z1.None
                b1.n1.p(r5, r0)
                b1.n1 r4 = b1.n1.this
                p0.x5 r4 = r4.getUndoManager()
                if (r4 == 0) goto Lc2
                r4.a()
            Lc2:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            Lc5:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: b1.n1.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1", f = "TextFieldSelectionManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {992}, m = "invokeSuspend", n = {"this_$iv", "previousSnapshot$iv", "observer$iv", "newSnapshot$iv", "copy", "cut"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6"})
    @SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1348:1\n604#2,7:1349\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n*L\n975#1:1349,7\n*E\n"})
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f8030o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f8031p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f8032q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f8033r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f8034s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f8035t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f8036u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f8037v;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$copy$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8039o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ n1 f8040p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n1 n1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8040p = n1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f8040p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8039o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                n1.B(this.f8040p, false, 1, null);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$cut$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8041o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ n1 f8042p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(n1 n1Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f8042p = n1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f8042p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8041o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f8042p.E();
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$paste$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8043o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ n1 f8044p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(n1 n1Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f8044p = n1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f8044p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8043o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f8044p.s0();
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit k(n1 n1Var) {
            kotlinx.coroutines.p0 coroutineScope = n1Var.getCoroutineScope();
            if (coroutineScope != null) {
                kotlinx.coroutines.i.d(coroutineScope, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new a(n1Var, null), 1, (Object) null);
            }
            n1Var.m0();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(n1 n1Var) {
            kotlinx.coroutines.p0 coroutineScope = n1Var.getCoroutineScope();
            if (coroutineScope != null) {
                kotlinx.coroutines.i.d(coroutineScope, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new b(n1Var, null), 1, (Object) null);
            }
            n1Var.m0();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit m(n1 n1Var) {
            kotlinx.coroutines.p0 coroutineScope = n1Var.getCoroutineScope();
            if (coroutineScope != null) {
                kotlinx.coroutines.i.d(coroutineScope, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new c(n1Var, null), 1, (Object) null);
            }
            n1Var.m0();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(n1 n1Var) {
            n1Var.t0();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(n1 n1Var) {
            n1Var.t();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n1.this.new l(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:32:0x0094, B:34:0x009a, B:38:0x00a7, B:40:0x00ad, B:42:0x00b5, B:44:0x00bb, B:45:0x00c0, B:47:0x00c7, B:48:0x00ce), top: B:53:0x0094 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:40:0x00ad A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:32:0x0094, B:34:0x009a, B:38:0x00a7, B:40:0x00ad, B:42:0x00b5, B:44:0x00bb, B:45:0x00c0, B:47:0x00c7, B:48:0x00ce), top: B:53:0x0094 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00bb A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:32:0x0094, B:34:0x009a, B:38:0x00a7, B:40:0x00ad, B:42:0x00b5, B:44:0x00bb, B:45:0x00c0, B:47:0x00c7, B:48:0x00ce), top: B:53:0x0094 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x00c7 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:32:0x0094, B:34:0x009a, B:38:0x00a7, B:40:0x00ad, B:42:0x00b5, B:44:0x00bb, B:45:0x00c0, B:47:0x00c7, B:48:0x00ce), top: B:53:0x0094 }] */
        public final Object invokeSuspend(Object obj) throws Throwable {
            androidx.compose.runtime.snapshots.g gVarD;
            Function1<Object, Unit> function1G;
            Throwable th;
            androidx.compose.runtime.snapshots.g.Companion companion;
            androidx.compose.runtime.snapshots.g gVar;
            Function0<Unit> function0;
            final n1 n1Var;
            Function0<Unit> function1;
            Function1<Object, Unit> function2;
            androidx.compose.runtime.snapshots.g gVar2;
            Function0<Unit> function3;
            Function0<Unit> function4;
            Function0<Unit> function5;
            z2 textToolbar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8037v;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.runtime.snapshots.g.Companion companion2 = androidx.compose.runtime.snapshots.g.INSTANCE;
                final n1 n1Var2 = n1.this;
                gVarD = companion2.d();
                function1G = gVarD != null ? gVarD.g() : null;
                androidx.compose.runtime.snapshots.g gVarE = companion2.e(gVarD);
                try {
                    Function0<Unit> function6 = n1Var2.v() ? new Function0() { // from class: b1.o1
                        public final Object invoke() {
                            return n1.l.k(n1Var2);
                        }
                    } : null;
                    function0 = n1Var2.w() ? new Function0() { // from class: b1.p1
                        public final Object invoke() {
                            return n1.l.l(n1Var2);
                        }
                    } : null;
                    this.f8030o = companion2;
                    this.f8031p = n1Var2;
                    this.f8032q = gVarD;
                    this.f8033r = function1G;
                    this.f8034s = gVarE;
                    this.f8035t = function6;
                    this.f8036u = function0;
                    this.f8037v = 1;
                    if (n1Var2.S0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    companion = companion2;
                    gVar = gVarE;
                    n1Var = n1Var2;
                    function1 = function6;
                    function2 = function1G;
                    gVar2 = gVarD;
                    if (n1Var.x()) {
                        function3 = new Function0() { // from class: b1.q1
                            public final Object invoke() {
                                return n1.l.m(n1Var);
                            }
                        };
                    } else {
                        function3 = null;
                    }
                    if (n1Var.y()) {
                        function4 = new Function0() { // from class: b1.r1
                            public final Object invoke() {
                                return n1.l.n(n1Var);
                            }
                        };
                    } else {
                        function4 = null;
                    }
                    function5 = n1Var.u() ? new Function0() { // from class: b1.s1
                        public final Object invoke() {
                            return n1.l.o(n1Var);
                        }
                    } : null;
                    textToolbar = n1Var.getTextToolbar();
                    if (textToolbar != null) {
                        textToolbar.a(n1Var.M(), function1, function3, function0, function4, function5);
                    }
                    Unit unit = Unit.INSTANCE;
                    companion.l(gVar2, gVar, function2);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    companion = companion2;
                    gVar = gVarE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Function0<Unit> function7 = (Function0) this.f8036u;
                Function0<Unit> function8 = (Function0) this.f8035t;
                gVar = (androidx.compose.runtime.snapshots.g) this.f8034s;
                function1G = (Function1) this.f8033r;
                gVarD = (androidx.compose.runtime.snapshots.g) this.f8032q;
                n1 n1Var3 = (n1) this.f8031p;
                companion = (androidx.compose.runtime.snapshots.g.Companion) this.f8030o;
                try {
                    ResultKt.throwOnFailure(obj);
                    function0 = function7;
                    n1Var = n1Var3;
                    function1 = function8;
                    function2 = function1G;
                    gVar2 = gVarD;
                    try {
                        if (n1Var.x()) {
                            function3 = new Function0() { // from class: b1.q1
                                public final Object invoke() {
                                    return n1.l.m(n1Var);
                                }
                            };
                        } else {
                            function3 = null;
                        }
                        if (n1Var.y()) {
                            function4 = new Function0() { // from class: b1.r1
                                public final Object invoke() {
                                    return n1.l.n(n1Var);
                                }
                            };
                        } else {
                            function4 = null;
                        }
                        function5 = n1Var.u() ? new Function0() { // from class: b1.s1
                            public final Object invoke() {
                                return n1.l.o(n1Var);
                            }
                        } : null;
                        textToolbar = n1Var.getTextToolbar();
                        if (textToolbar != null) {
                            textToolbar.a(n1Var.M(), function1, function3, function0, function4, function5);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        companion.l(gVar2, gVar, function2);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        function1G = function2;
                        th = th3;
                        gVarD = gVar2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            companion.l(gVarD, gVar, function1G);
            throw th;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"b1/n1$m", "Lp0/m3;", "", "e", "()V", "Lh2/e;", "point", "a", "(J)V", "d", "startPoint", "c", "delta", "b", "onStop", "onCancel", "", "Z", "isLongPressSelectionOnly", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class m implements m3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isLongPressSelectionOnly = true;

        m() {
        }

        private final void e() {
            n1.this.z0(null);
            n1.this.x0(null);
            n1.this.T0(true);
            boolean zH = e3.h(n1.this.k0().getSelection());
            n1.this.D0(zH ? p009p0.z1.Cursor : p009p0.z1.Selection);
            s2 state = n1.this.getState();
            if (state != null) {
                state.W(!zH && u1.e(n1.this, true));
            }
            s2 state2 = n1.this.getState();
            if (state2 != null) {
                state2.V(!zH && u1.e(n1.this, false));
            }
            s2 state3 = n1.this.getState();
            if (state3 != null) {
                state3.T(zH && u1.e(n1.this, true));
            }
            if (this.isLongPressSelectionOnly) {
                n1 n1Var = n1.this;
                n1Var.p0(n1Var.dragBeginSelection);
            }
            n1.this.dragBeginSelection = null;
        }

        @Override // p009p0.m3
        public void a(long point) {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c4  */
        @Override // p009p0.m3
        public void b(long delta) {
            z4 z4VarN;
            n1 n1Var;
            e3 e3Var;
            int iD;
            long jU0;
            if (!n1.this.T() || n1.this.k0().m().length() == 0) {
                return;
            }
            n1 n1Var2 = n1.this;
            n1Var2.dragTotalDistance = h2.e.q(n1Var2.dragTotalDistance, delta);
            s2 state = n1.this.getState();
            if (state != null && (z4VarN = state.n()) != null) {
                n1 n1Var3 = n1.this;
                n1Var3.x0(h2.e.d(h2.e.q(n1Var3.dragBeginPosition, n1Var3.dragTotalDistance)));
                if (n1Var3.dragBeginSelection == null) {
                    h2.e eVarP = n1Var3.P();
                    Intrinsics.checkNotNull(eVarP);
                    if (z4VarN.g(eVarP.getPackedValue())) {
                        n1Var = n1Var3;
                        e3Var = n1Var.dragBeginSelection;
                        if (e3Var != null) {
                            iD = e3.n(e3Var.getPackedValue());
                        } else {
                            iD = z4VarN.d(n1Var.dragBeginPosition, false);
                        }
                        h2.e eVarP2 = n1Var.P();
                        Intrinsics.checkNotNull(eVarP2);
                        int iD2 = z4VarN.d(eVarP2.getPackedValue(), false);
                        if (n1Var.dragBeginSelection != null && iD == iD2) {
                            return;
                        }
                        TextFieldValue textFieldValueK0 = n1Var.k0();
                        h2.e eVarP3 = n1Var.P();
                        Intrinsics.checkNotNull(eVarP3);
                        jU0 = n1Var.U0(textFieldValueK0, eVarP3.getPackedValue(), false, false, g0.INSTANCE.n(), true);
                    } else {
                        int iTransformedToOriginal = n1Var3.getOffsetMapping().transformedToOriginal(z4.e(z4VarN, n1Var3.dragBeginPosition, false, 2, null));
                        o3.i0 offsetMapping = n1Var3.getOffsetMapping();
                        h2.e eVarP4 = n1Var3.P();
                        Intrinsics.checkNotNull(eVarP4);
                        g0 g0VarL = iTransformedToOriginal == offsetMapping.transformedToOriginal(z4.e(z4VarN, eVarP4.getPackedValue(), false, 2, null)) ? g0.INSTANCE.l() : g0.INSTANCE.n();
                        TextFieldValue textFieldValueK1 = n1Var3.k0();
                        h2.e eVarP5 = n1Var3.P();
                        Intrinsics.checkNotNull(eVarP5);
                        n1Var = n1Var3;
                        jU0 = n1Var.U0(textFieldValueK1, eVarP5.getPackedValue(), false, false, g0VarL, true);
                    }
                } else {
                    n1Var = n1Var3;
                    e3Var = n1Var.dragBeginSelection;
                    if (e3Var != null) {
                        iD = e3.n(e3Var.getPackedValue());
                    } else {
                        iD = z4VarN.d(n1Var.dragBeginPosition, false);
                    }
                    h2.e eVarP6 = n1Var.P();
                    Intrinsics.checkNotNull(eVarP6);
                    int iD3 = z4VarN.d(eVarP6.getPackedValue(), false);
                    if (n1Var.dragBeginSelection != null) {
                    }
                    TextFieldValue textFieldValueK2 = n1Var.k0();
                    h2.e eVarP7 = n1Var.P();
                    Intrinsics.checkNotNull(eVarP7);
                    jU0 = n1Var.U0(textFieldValueK2, eVarP7.getPackedValue(), false, false, g0.INSTANCE.n(), true);
                }
                if (!e3.f(jU0, n1Var.dragBeginSelection)) {
                    this.isLongPressSelectionOnly = false;
                }
            }
            n1.this.T0(false);
        }

        @Override // p009p0.m3
        public void c(long startPoint) {
            long j6;
            z4 z4VarN;
            z4 z4VarN2;
            if (n1.this.T() && n1.this.R() == null) {
                n1.this.z0(p009p0.y1.SelectionEnd);
                n1.this.previousRawDragOffset = -1;
                this.isLongPressSelectionOnly = true;
                n1.this.m0();
                s2 state = n1.this.getState();
                if (state == null || (z4VarN2 = state.n()) == null || !z4VarN2.g(startPoint)) {
                    j6 = startPoint;
                    s2 state2 = n1.this.getState();
                    if (state2 != null && (z4VarN = state2.n()) != null) {
                        n1 n1Var = n1.this;
                        int iTransformedToOriginal = n1Var.getOffsetMapping().transformedToOriginal(z4.e(z4VarN, j6, false, 2, null));
                        TextFieldValue textFieldValueC = n1Var.C(n1Var.k0().getText(), f3.b(iTransformedToOriginal, iTransformedToOriginal));
                        n1Var.H(false);
                        o2.a hapticFeedBack = n1Var.getHapticFeedBack();
                        if (hapticFeedBack != null) {
                            hapticFeedBack.a(o2.b.INSTANCE.j());
                        }
                        n1Var.c0().invoke(textFieldValueC);
                        n1Var.F0(e3.b(textFieldValueC.getSelection()));
                    }
                    this.isLongPressSelectionOnly = false;
                } else {
                    if (n1.this.k0().m().length() == 0) {
                        return;
                    }
                    n1.this.H(false);
                    n1 n1Var2 = n1.this;
                    j6 = startPoint;
                    n1.this.dragBeginSelection = e3.b(n1Var2.U0(TextFieldValue.h(n1Var2.k0(), null, e3.INSTANCE.a(), null, 5, null), startPoint, true, false, g0.INSTANCE.n(), true));
                }
                n1.this.D0(p009p0.z1.None);
                n1.this.dragBeginPosition = j6;
                n1 n1Var3 = n1.this;
                n1Var3.x0(h2.e.d(n1Var3.dragBeginPosition));
                n1.this.dragTotalDistance = h2.e.INSTANCE.c();
            }
        }

        @Override // p009p0.m3
        public void d() {
        }

        @Override // p009p0.m3
        public void onCancel() {
            e();
        }

        @Override // p009p0.m3
        public void onStop() {
            e();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", i = {}, l = {777}, m = "updateClipboardEntry$foundation_release", n = {}, s = {})
    static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f8047o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f8048p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f8050r;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8048p = obj;
            this.f8050r |= androidx.customview.widget.a.INVALID_ID;
            return n1.this.S0(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n1() {
        x5 x5Var = null;
        this(x5Var, 1, x5Var);
    }

    public static /* synthetic */ kotlinx.coroutines.f2 B(n1 n1Var, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        return n1Var.A(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextFieldValue C(j3.e annotatedString, long selection) {
        return new TextFieldValue(annotatedString, selection, (e3) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(p009p0.z1 handleState) {
        s2 s2Var = this.state;
        if (s2Var != null) {
            if (s2Var.g() == handleState) {
                s2Var = null;
            }
            if (s2Var != null) {
                s2Var.K(handleState);
            }
        }
    }

    public static /* synthetic */ void G(n1 n1Var, h2.e eVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            eVar = null;
        }
        n1Var.F(eVar);
    }

    public static /* synthetic */ void I(n1 n1Var, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        n1Var.H(z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final androidx.compose.ui.platform.c1 K() {
        return (androidx.compose.ui.platform.c1) this.clipEntry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h2.g M() {
        char c6;
        long j6;
        float fIntBitsToFloat;
        x2.r rVarM;
        TextLayoutResult value;
        h2.g gVarE;
        x2.r rVarM2;
        TextLayoutResult value2;
        h2.g gVarE2;
        x2.r rVarM3;
        x2.r rVarM4;
        s2 s2Var = this.state;
        if (s2Var != null) {
            if (s2Var.getIsLayoutResultStale()) {
                s2Var = null;
            }
            if (s2Var != null) {
                int iOriginalToTransformed = this.offsetMapping.originalToTransformed(e3.n(k0().getSelection()));
                int iOriginalToTransformed2 = this.offsetMapping.originalToTransformed(e3.i(k0().getSelection()));
                s2 s2Var2 = this.state;
                long jC = (s2Var2 == null || (rVarM4 = s2Var2.m()) == null) ? h2.e.INSTANCE.c() : rVarM4.R(W(true));
                s2 s2Var3 = this.state;
                long jC2 = (s2Var3 == null || (rVarM3 = s2Var3.m()) == null) ? h2.e.INSTANCE.c() : rVarM3.R(W(false));
                s2 s2Var4 = this.state;
                float fIntBitsToFloat2 = 0.0f;
                if (s2Var4 == null || (rVarM2 = s2Var4.m()) == null) {
                    c6 = ' ';
                    j6 = 4294967295L;
                    fIntBitsToFloat = 0.0f;
                } else {
                    z4 z4VarN = s2Var.n();
                    c6 = ' ';
                    j6 = 4294967295L;
                    fIntBitsToFloat = Float.intBitsToFloat((int) (rVarM2.R(h2.e.e((((long) Float.floatToRawIntBits((z4VarN == null || (value2 = z4VarN.getValue()) == null || (gVarE2 = value2.e(iOriginalToTransformed)) == null) ? 0.0f : gVarE2.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32))) & 4294967295L));
                }
                s2 s2Var5 = this.state;
                if (s2Var5 != null && (rVarM = s2Var5.m()) != null) {
                    z4 z4VarN2 = s2Var.n();
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (rVarM.R(h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << c6) | (((long) Float.floatToRawIntBits((z4VarN2 == null || (value = z4VarN2.getValue()) == null || (gVarE = value.e(iOriginalToTransformed2)) == null) ? 0.0f : gVarE.getTop())) & j6))) & j6));
                }
                int i6 = (int) (jC >> c6);
                int i7 = (int) (jC2 >> c6);
                return new h2.g(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat((int) (jC & j6)), Float.intBitsToFloat((int) (jC2 & j6))) + (x3.h.h(25) * s2Var.getTextDelegate().getDensity().getDensity()));
            }
        }
        return h2.g.INSTANCE.a();
    }

    private final kotlinx.coroutines.f2 R0() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new l(null), 1, (Object) null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(boolean show) {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.U(show);
        }
        if (show) {
            Q0();
        } else {
            m0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long U0(TextFieldValue value, long currentPosition, boolean isStartOfSelection, boolean isStartHandle, g0 adjustment, boolean isTouchBasedSelection) {
        z4 z4VarN;
        int i6;
        o2.a aVar;
        s2 s2Var = this.state;
        if (s2Var == null || (z4VarN = s2Var.n()) == null) {
            return e3.INSTANCE.a();
        }
        long jB = f3.b(this.offsetMapping.originalToTransformed(e3.n(value.getSelection())), this.offsetMapping.originalToTransformed(e3.i(value.getSelection())));
        boolean z5 = false;
        int iD = z4VarN.d(currentPosition, false);
        int iN = (isStartHandle || isStartOfSelection) ? iD : e3.n(jB);
        int i7 = (!isStartHandle || isStartOfSelection) ? iD : e3.i(jB);
        s0 s0Var = this.previousSelectionLayout;
        if (isStartOfSelection || s0Var == null || (i6 = this.previousRawDragOffset) == -1) {
            i6 = -1;
        }
        s0 s0VarB = u0.b(z4VarN.getValue(), iN, i7, i6, jB, isStartOfSelection, isStartHandle);
        if (!s0VarB.j(s0Var)) {
            return value.getSelection();
        }
        this.previousSelectionLayout = s0VarB;
        this.previousRawDragOffset = iD;
        Selection selectionA = adjustment.a(s0VarB);
        long jB2 = f3.b(this.offsetMapping.transformedToOriginal(selectionA.getStart().getOffset()), this.offsetMapping.transformedToOriginal(selectionA.getEnd().getOffset()));
        if (e3.g(jB2, value.getSelection())) {
            return value.getSelection();
        }
        boolean z6 = e3.m(jB2) != e3.m(value.getSelection()) && e3.g(f3.b(e3.i(jB2), e3.n(jB2)), value.getSelection());
        boolean z7 = e3.h(jB2) && e3.h(value.getSelection());
        if (isTouchBasedSelection && value.m().length() > 0 && !z6 && !z7 && (aVar = this.hapticFeedBack) != null) {
            aVar.a(o2.b.INSTANCE.j());
        }
        this.onValueChange.invoke(C(value.getText(), jB2));
        this.latestSelection = e3.b(jB2);
        if (!isTouchBasedSelection) {
            T0(!e3.h(jB2));
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.M(isTouchBasedSelection);
        }
        s2 s2Var3 = this.state;
        if (s2Var3 != null) {
            s2Var3.W(!e3.h(jB2) && u1.e(this, true));
        }
        s2 s2Var4 = this.state;
        if (s2Var4 != null) {
            s2Var4.V(!e3.h(jB2) && u1.e(this, false));
        }
        s2 s2Var5 = this.state;
        if (s2Var5 != null) {
            if (e3.h(jB2) && u1.e(this, true)) {
                z5 = true;
            }
            s2Var5.T(z5);
        }
        return jB2;
    }

    private final boolean Y() {
        return !e3.h(k0().getSelection());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final h2.g c(n1 n1Var, x2.r rVar) throws KotlinNothingValueException {
        h2.g gVarM = n1Var.M();
        s2 s2Var = n1Var.state;
        x2.r rVarM = s2Var != null ? s2Var.m() : null;
        if (rVarM != null) {
            return androidx.compose.foundation.text.contextmenu.modifier.f.b(gVarM, rVarM, rVar);
        }
        g0.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private final boolean n0() {
        return this.visualTransformation instanceof o3.k0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(e3 selection) {
        s sVar;
        j3.e eVarI0;
        String text;
        kotlinx.coroutines.p0 p0Var;
        if (selection == null || (sVar = this.platformSelectionBehaviors) == null || (eVarI0 = i0()) == null || (text = eVarI0.getText()) == null) {
            return;
        }
        o3.i0 i0Var = this.offsetMapping;
        long jB = f3.b(i0Var.originalToTransformed(e3.n(selection.getPackedValue())), i0Var.originalToTransformed(e3.i(selection.getPackedValue())));
        if (text.length() <= 0 || e3.h(jB) || (p0Var = this.coroutineScope) == null) {
            return;
        }
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(sVar, text, jB, selection, this, i0Var, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q0(Continuation<? super Unit> continuation) {
        j jVar;
        String text;
        e3 e3Var;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i6 = jVar.f8027q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                jVar.f8027q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object obj = jVar.f8025o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = jVar.f8027q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            j3.e eVarI0 = i0();
            if (eVarI0 != null && (text = eVarI0.getText()) != null && (e3Var = this.latestSelection) != null) {
                long packedValue = e3Var.getPackedValue();
                s sVar = this.platformSelectionBehaviors;
                if (sVar != null) {
                    long jB = f3.b(this.offsetMapping.originalToTransformed(e3.n(packedValue)), this.offsetMapping.originalToTransformed(e3.i(packedValue)));
                    jVar.f8027q = 1;
                    if (sVar.a(text, jB, jVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(TextFieldValue textFieldValue) {
        return Unit.INSTANCE;
    }

    private final void u0(androidx.compose.ui.platform.c1 c1Var) {
        this.clipEntry.setValue(c1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(h2.e eVar) {
        this.currentDragPosition.setValue(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(p009p0.y1 y1Var) {
        this.draggingHandle.setValue(y1Var);
    }

    @Nullable
    public final kotlinx.coroutines.f2 A(boolean cancelSelection) {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new d(cancelSelection, null), 1, (Object) null);
        }
        return null;
    }

    public final void A0(boolean z5) {
        this.editable.setValue(Boolean.valueOf(z5));
    }

    public final void B0(boolean z5) {
        this.enabled.setValue(Boolean.valueOf(z5));
    }

    public final void C0(@Nullable androidx.compose.ui.focus.k kVar) {
        this.focusRequester = kVar;
    }

    @NotNull
    public final m3 D() {
        return new e();
    }

    @Nullable
    public final kotlinx.coroutines.f2 E() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new f(null), 1, (Object) null);
        }
        return null;
    }

    public final void E0(@Nullable o2.a aVar) {
        this.hapticFeedBack = aVar;
    }

    public final void F(@Nullable h2.e position) {
        if (!e3.h(k0().getSelection())) {
            s2 s2Var = this.state;
            z4 z4VarN = s2Var != null ? s2Var.n() : null;
            TextFieldValue textFieldValueH = TextFieldValue.h(k0(), null, f3.a((position == null || z4VarN == null) ? e3.k(k0().getSelection()) : this.offsetMapping.transformedToOriginal(z4.e(z4VarN, position.getPackedValue(), false, 2, null))), null, 5, null);
            this.onValueChange.invoke(textFieldValueH);
            this.latestSelection = e3.b(textFieldValueH.getSelection());
        }
        D0((position == null || k0().m().length() <= 0) ? p009p0.z1.None : p009p0.z1.Cursor);
        T0(false);
    }

    public final void F0(@Nullable e3 e3Var) {
        this.latestSelection = e3Var;
    }

    public final void G0(@NotNull o3.i0 i0Var) {
        this.offsetMapping = i0Var;
    }

    public final void H(boolean showFloatingToolbar) {
        androidx.compose.ui.focus.k kVar;
        s2 s2Var = this.state;
        if (s2Var != null && !s2Var.h() && (kVar = this.focusRequester) != null) {
            androidx.compose.ui.focus.k.g(kVar, 0, 1, null);
        }
        this.oldValue = k0();
        T0(showFloatingToolbar);
        D0(p009p0.z1.Selection);
    }

    public final void H0(@NotNull Function1<? super TextFieldValue, Unit> function1) {
        this.onValueChange = function1;
    }

    public final void I0(@Nullable s sVar) {
        this.platformSelectionBehaviors = sVar;
    }

    public final void J() {
        T0(false);
        D0(p009p0.z1.None);
    }

    public final void J0(@Nullable Function0<Unit> function0) {
        this.requestAutofillAction = function0;
    }

    public final void K0(long range) {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.S(range);
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.J(e3.INSTANCE.a());
        }
        if (e3.h(range)) {
            return;
        }
        J();
    }

    @Nullable
    /* JADX INFO: renamed from: L, reason: from getter */
    public final androidx.compose.ui.platform.d1 getClipboard() {
        return this.clipboard;
    }

    public final void L0(@Nullable s2 s2Var) {
        this.state = s2Var;
    }

    public final void M0(@Nullable z2 z2Var) {
        this.textToolbar = z2Var;
    }

    @NotNull
    public final androidx.compose.ui.e N() {
        return !T() ? androidx.compose.ui.e.INSTANCE : androidx.compose.foundation.text.contextmenu.modifier.f.a(androidx.compose.foundation.text.contextmenu.modifier.d.a(androidx.compose.ui.e.INSTANCE, new a(null)), this.toolbarRequester, new b(null), new c(null), new Function1() { // from class: b1.m1
            public final Object invoke(Object obj) {
                return n1.c(this.f7944a, (x2.r) obj);
            }
        });
    }

    public final void N0(boolean z5) {
        this.textToolbarShownViaProvider = z5;
    }

    @Nullable
    /* JADX INFO: renamed from: O, reason: from getter */
    public final kotlinx.coroutines.p0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public final void O0(@NotNull TextFieldValue textFieldValue) {
        this.valueState.setValue(textFieldValue);
        this.latestSelection = e3.b(textFieldValue.getSelection());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final h2.e P() {
        return (h2.e) this.currentDragPosition.getValue();
    }

    public final void P0(@NotNull o3.e1 e1Var) {
        this.visualTransformation = e1Var;
    }

    public final long Q(@NotNull x3.d density) {
        int iOriginalToTransformed = this.offsetMapping.originalToTransformed(e3.n(k0().getSelection()));
        s2 s2Var = this.state;
        z4 z4VarN = s2Var != null ? s2Var.n() : null;
        Intrinsics.checkNotNull(z4VarN);
        TextLayoutResult value = z4VarN.getValue();
        h2.g gVarE = value.e(RangesKt.coerceIn(iOriginalToTransformed, 0, value.getLayoutInput().getText().length()));
        return h2.e.e((((long) Float.floatToRawIntBits(gVarE.getBottom())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarE.getLeft() + (density.T1(p3.a()) / 2))) << 32));
    }

    public final void Q0() {
        s2 s2Var;
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (T() && ((s2Var = this.state) == null || s2Var.C())) {
                Unit unit = Unit.INSTANCE;
                companion.l(gVarD, gVarE, function1G);
                if (androidx.compose.foundation.j0.isNewContextMenuEnabled) {
                    this.toolbarRequester.e();
                    return;
                } else {
                    R0();
                    return;
                }
            }
            companion.l(gVarD, gVarE, function1G);
        } catch (Throwable th) {
            companion.l(gVarD, gVarE, function1G);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final p009p0.y1 R() {
        return (p009p0.y1) this.draggingHandle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean S() {
        return ((Boolean) this.editable.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object S0(@NotNull Continuation<? super Unit> continuation) {
        n nVar;
        androidx.compose.ui.platform.c1 c1Var;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i6 = nVar.f8050r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                nVar.f8050r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                nVar = new n(continuation);
            }
        } else {
            nVar = new n(continuation);
        }
        Object objA = nVar.f8048p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = nVar.f8050r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objA);
            androidx.compose.ui.platform.d1 d1Var = this.clipboard;
            if (d1Var != null) {
                nVar.f8047o = this;
                nVar.f8050r = 1;
                objA = d1Var.a(nVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                c1Var = null;
            }
            this.u0(c1Var);
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (n1) nVar.f8047o;
        ResultKt.throwOnFailure(objA);
        c1Var = (androidx.compose.ui.platform.c1) objA;
        this.u0(c1Var);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean T() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    @Nullable
    /* JADX INFO: renamed from: U, reason: from getter */
    public final androidx.compose.ui.focus.k getFocusRequester() {
        return this.focusRequester;
    }

    public final float V(boolean isStartHandle) {
        z4 z4VarN;
        TextLayoutResult value;
        int iN = isStartHandle ? e3.n(k0().getSelection()) : e3.i(k0().getSelection());
        s2 s2Var = this.state;
        if (s2Var == null || (z4VarN = s2Var.n()) == null || (value = z4VarN.getValue()) == null) {
            return 0.0f;
        }
        return y4.b(value, iN);
    }

    public final long W(boolean isStartHandle) {
        z4 z4VarN;
        TextLayoutResult value;
        s2 s2Var = this.state;
        if (s2Var == null || (z4VarN = s2Var.n()) == null || (value = z4VarN.getValue()) == null) {
            return h2.e.INSTANCE.b();
        }
        j3.e eVarI0 = i0();
        if (eVarI0 == null) {
            return h2.e.INSTANCE.b();
        }
        if (!Intrinsics.areEqual(eVarI0.getText(), value.getLayoutInput().getText().getText())) {
            return h2.e.INSTANCE.b();
        }
        long selection = k0().getSelection();
        return r2.b(value, this.offsetMapping.originalToTransformed(isStartHandle ? e3.n(selection) : e3.i(selection)), isStartHandle, e3.m(k0().getSelection()));
    }

    @Nullable
    /* JADX INFO: renamed from: X, reason: from getter */
    public final o2.a getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    @Nullable
    /* JADX INFO: renamed from: Z, reason: from getter */
    public final e3 getLatestSelection() {
        return this.latestSelection;
    }

    @NotNull
    /* JADX INFO: renamed from: a0, reason: from getter */
    public final p getMouseSelectionObserver() {
        return this.mouseSelectionObserver;
    }

    @NotNull
    /* JADX INFO: renamed from: b0, reason: from getter */
    public final o3.i0 getOffsetMapping() {
        return this.offsetMapping;
    }

    @NotNull
    public final Function1<TextFieldValue, Unit> c0() {
        return this.onValueChange;
    }

    @Nullable
    /* JADX INFO: renamed from: d0, reason: from getter */
    public final s getPlatformSelectionBehaviors() {
        return this.platformSelectionBehaviors;
    }

    @Nullable
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final s2 getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: f0, reason: from getter */
    public final z2 getTextToolbar() {
        return this.textToolbar;
    }

    public final boolean g0() {
        if (androidx.compose.foundation.j0.isNewContextMenuEnabled) {
            return this.textToolbarShownViaProvider;
        }
        z2 z2Var = this.textToolbar;
        return (z2Var != null ? z2Var.getStatus() : null) == b3.Shown;
    }

    @NotNull
    /* JADX INFO: renamed from: h0, reason: from getter */
    public final m3 getTouchSelectionObserver() {
        return this.touchSelectionObserver;
    }

    @Nullable
    public final j3.e i0() {
        k3 k3VarZ;
        s2 s2Var = this.state;
        if (s2Var == null || (k3VarZ = s2Var.getTextDelegate()) == null) {
            return null;
        }
        return k3VarZ.getText();
    }

    @Nullable
    /* JADX INFO: renamed from: j0, reason: from getter */
    public final x5 getUndoManager() {
        return this.undoManager;
    }

    @NotNull
    public final TextFieldValue k0() {
        return this.valueState.getValue();
    }

    @NotNull
    public final m3 l0(boolean isStartHandle) {
        return new g(isStartHandle);
    }

    public final void m0() {
        z2 z2Var;
        if (androidx.compose.foundation.j0.isNewContextMenuEnabled) {
            this.toolbarRequester.b();
            return;
        }
        z2 z2Var2 = this.textToolbar;
        if ((z2Var2 != null ? z2Var2.getStatus() : null) != b3.Shown || (z2Var = this.textToolbar) == null) {
            return;
        }
        z2Var.hide();
    }

    public final boolean o0() {
        return !Intrinsics.areEqual(this.oldValue.m(), k0().m());
    }

    @Nullable
    public final kotlinx.coroutines.f2 s0() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new k(null), 1, (Object) null);
        }
        return null;
    }

    public final void t() {
        Function0<Unit> function0 = this.requestAutofillAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void t0() {
        TextFieldValue textFieldValueC = C(k0().getText(), f3.b(0, k0().m().length()));
        this.onValueChange.invoke(textFieldValueC);
        this.latestSelection = e3.b(textFieldValueC.getSelection());
        this.oldValue = TextFieldValue.h(this.oldValue, null, textFieldValueC.getSelection(), null, 5, null);
        H(true);
    }

    public final boolean u() {
        return S() && e3.h(k0().getSelection());
    }

    public final boolean v() {
        return Y() && !n0();
    }

    public final void v0(@Nullable androidx.compose.ui.platform.d1 d1Var) {
        this.clipboard = d1Var;
    }

    public final boolean w() {
        return Y() && S() && !n0();
    }

    public final void w0(@Nullable kotlinx.coroutines.p0 p0Var) {
        this.coroutineScope = p0Var;
    }

    public final boolean x() {
        androidx.compose.ui.platform.c1 c1VarK;
        return S() && (c1VarK = K()) != null && g0.b.c(c1VarK);
    }

    public final boolean y() {
        return e3.j(k0().getSelection()) != k0().m().length();
    }

    public final void y0(long range) {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.J(range);
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.S(e3.INSTANCE.a());
        }
        if (e3.h(range)) {
            return;
        }
        J();
    }

    public final void z() {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.J(e3.INSTANCE.a());
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.S(e3.INSTANCE.a());
        }
    }

    public n1(@Nullable x5 x5Var) {
        this.undoManager = x5Var;
        this.offsetMapping = b6.d();
        this.onValueChange = new Function1() { // from class: b1.l1
            public final Object invoke(Object obj) {
                return n1.r0((TextFieldValue) obj);
            }
        };
        this.valueState = q4.d(new TextFieldValue((String) null, 0L, (e3) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        this.visualTransformation = o3.e1.INSTANCE.c();
        Boolean bool = Boolean.TRUE;
        this.editable = q4.d(bool, null, 2, null);
        this.enabled = q4.d(bool, null, 2, null);
        h2.e.Companion companion = h2.e.INSTANCE;
        this.dragBeginPosition = companion.c();
        this.dragTotalDistance = companion.c();
        this.draggingHandle = q4.d(null, null, 2, null);
        this.currentDragPosition = q4.d(null, null, 2, null);
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue((String) null, 0L, (e3) null, 7, (DefaultConstructorMarker) null);
        this.clipEntry = q4.d(null, null, 2, null);
        this.toolbarRequester = new v0.j();
        this.touchSelectionObserver = new m();
        this.mouseSelectionObserver = new i();
    }

    public /* synthetic */ n1(x5 x5Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : x5Var);
    }
}
