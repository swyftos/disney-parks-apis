package a1;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.x2;
import androidx.compose.ui.platform.z2;
import com.baidu.location.LocationConst;
import g3.TextLayoutResult;
import g3.y2;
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
import l3.TextFieldValue;
import p009o0.b6;
import p009o0.k3;
import p009o0.m3;
import p009o0.p3;
import p009o0.s2;
import p009o0.x5;
import p009o0.y4;
import p009o0.z4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010 \u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0000¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\b2\b\b\u0002\u0010/\u001a\u00020\rH\u0000¢\u0006\u0004\b0\u0010\u0010J\u000f\u00101\u001a\u00020\bH\u0000¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u00020\b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0006H\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0006H\u0000¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\bH\u0000¢\u0006\u0004\b:\u00102J\u000f\u0010;\u001a\u00020\rH\u0000¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\bH\u0080@¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010<J\u000f\u0010?\u001a\u00020\rH\u0000¢\u0006\u0004\b?\u0010<J\u000f\u0010@\u001a\u00020\rH\u0000¢\u0006\u0004\b@\u0010<J\u000f\u0010A\u001a\u00020\rH\u0000¢\u0006\u0004\bA\u0010<J\u001b\u0010C\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010B\u001a\u00020\rH\u0000¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\bE\u0010\u0013J\u0011\u0010F\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\bF\u0010\u0013J\u000f\u0010G\u001a\u00020\bH\u0000¢\u0006\u0004\bG\u00102J\u000f\u0010H\u001a\u00020\bH\u0000¢\u0006\u0004\bH\u00102J\u0017\u0010I\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020K2\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00192\u0006\u0010O\u001a\u00020NH\u0000¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\bH\u0000¢\u0006\u0004\bR\u00102J\u000f\u0010S\u001a\u00020\bH\u0000¢\u0006\u0004\bS\u00102J\u000f\u0010T\u001a\u00020\rH\u0000¢\u0006\u0004\bT\u0010<R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\"\u0010`\u001a\u00020Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R.\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00170q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R/\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010}8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R,\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R,\u0010¤\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R,\u0010´\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R0\u0010¹\u0001\u001a\u00020\r2\u0007\u0010µ\u0001\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¶\u0001\u0010s\u001a\u0005\b·\u0001\u0010<\"\u0005\b¸\u0001\u0010\u0010R0\u0010½\u0001\u001a\u00020\r2\u0007\u0010µ\u0001\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bº\u0001\u0010s\u001a\u0005\b»\u0001\u0010<\"\u0005\b¼\u0001\u0010\u0010R\u0018\u0010¿\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u00101R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÃ\u0001\u00101R8\u0010Ë\u0001\u001a\u0005\u0018\u00010Å\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010Å\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÆ\u0001\u0010s\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R4\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\bH\u0010s\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0005\bÎ\u0001\u00105R\u0019\u0010Ò\u0001\u001a\u00030Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bA\u0010Ñ\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010Ó\u0001R\u001b\u0010×\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010Ö\u0001R)\u0010Û\u0001\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b>\u0010Á\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0005\bÚ\u0001\u0010\nR7\u0010á\u0001\u001a\u0005\u0018\u00010Ü\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010Ü\u00018B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0004\b@\u0010s\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R0\u0010é\u0001\u001a\u00030â\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0005\b:\u0010ã\u0001\u0012\u0005\bè\u0001\u00102\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R\u001d\u0010ì\u0001\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bC\u0010ê\u0001\u001a\u0005\bë\u0001\u0010.R \u0010ò\u0001\u001a\u00030í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R&\u0010õ\u0001\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b(\u0010Ø\u0001\u001a\u0005\bó\u0001\u0010<\"\u0005\bô\u0001\u0010\u0010R\u0016\u0010÷\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bö\u0001\u0010<R\u0016\u0010ù\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bø\u0001\u0010<R(\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R\u0019\u0010\u0080\u0002\u001a\u0004\u0018\u00010&8@X\u0080\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0015\u0010\u0084\u0002\u001a\u00030\u0081\u00028F¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001d\u0010\u0087\u0002\u001a\u00020\r8@X\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u0086\u0002\u00102\u001a\u0005\b\u0085\u0002\u0010<¨\u0006\u0088\u0002"}, d2 = {"La1/n1;", "", "Lo0/x5;", "undoManager", "<init>", "(Lo0/x5;)V", "Lg3/x2;", "selection", "", "p0", "(Lg3/x2;)V", "q0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "show", "T0", "(Z)V", "Lkotlinx/coroutines/f2;", "R0", "()Lkotlinx/coroutines/f2;", "Le2/g;", "M", "()Le2/g;", "Ll3/t0;", "value", "Le2/e;", "currentPosition", "isStartOfSelection", "isStartHandle", "La1/g0;", "adjustment", "isTouchBasedSelection", "U0", "(Ll3/t0;JZZLa1/g0;Z)J", "Lo0/z1;", "handleState", "D0", "(Lo0/z1;)V", "Lg3/e;", "annotatedString", "C", "(Lg3/e;J)Ll3/t0;", "Lo0/m3;", "l0", "(Z)Lo0/m3;", "D", "()Lo0/m3;", "showFloatingToolbar", "H", "J", "()V", "position", "F", "(Le2/e;)V", "range", "K0", "(J)V", "y0", "z", "v", "()Z", "S0", "x", "w", "y", "u", "cancelSelection", "A", "(Z)Lkotlinx/coroutines/f2;", "s0", "E", "t0", "t", "W", "(Z)J", "", "V", "(Z)F", "Lu3/d;", "density", "Q", "(Lu3/d;)J", "Q0", "m0", "o0", "a", "Lo0/x5;", "j0", "()Lo0/x5;", "Ll3/i0;", "b", "Ll3/i0;", "b0", "()Ll3/i0;", "G0", "(Ll3/i0;)V", "offsetMapping", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "c0", "()Lkotlin/jvm/functions/Function1;", "H0", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "Lo0/s2;", "d", "Lo0/s2;", "e0", "()Lo0/s2;", "L0", "(Lo0/s2;)V", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lk1/o1;", "e", "Lk1/o1;", "valueState", "Ll3/e1;", "f", "Ll3/e1;", "getVisualTransformation$foundation_release", "()Ll3/e1;", "P0", "(Ll3/e1;)V", "visualTransformation", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "getRequestAutofillAction$foundation_release", "()Lkotlin/jvm/functions/Function0;", "J0", "(Lkotlin/jvm/functions/Function0;)V", "requestAutofillAction", "Landroidx/compose/ui/platform/d1;", "h", "Landroidx/compose/ui/platform/d1;", "L", "()Landroidx/compose/ui/platform/d1;", "v0", "(Landroidx/compose/ui/platform/d1;)V", "clipboard", "Lkotlinx/coroutines/p0;", "i", "Lkotlinx/coroutines/p0;", "O", "()Lkotlinx/coroutines/p0;", "w0", "(Lkotlinx/coroutines/p0;)V", "coroutineScope", "La1/s;", "j", "La1/s;", "d0", "()La1/s;", "I0", "(La1/s;)V", "platformSelectionBehaviors", "Landroidx/compose/ui/platform/x2;", "k", "Landroidx/compose/ui/platform/x2;", "f0", "()Landroidx/compose/ui/platform/x2;", "M0", "(Landroidx/compose/ui/platform/x2;)V", "textToolbar", "Ll2/a;", "l", "Ll2/a;", "X", "()Ll2/a;", "E0", "(Ll2/a;)V", "hapticFeedBack", "Landroidx/compose/ui/focus/k;", "m", "Landroidx/compose/ui/focus/k;", "U", "()Landroidx/compose/ui/focus/k;", "C0", "(Landroidx/compose/ui/focus/k;)V", "focusRequester", "<set-?>", "n", "S", "A0", "editable", "o", "T", "B0", "enabled", "p", "dragBeginPosition", "q", "Lg3/x2;", "dragBeginSelection", "r", "dragTotalDistance", "Lo0/y1;", "s", "R", "()Lo0/y1;", "z0", "(Lo0/y1;)V", "draggingHandle", "P", "()Le2/e;", "x0", "currentDragPosition", "", "I", "previousRawDragOffset", "Ll3/t0;", "oldValue", "La1/s0;", "La1/s0;", "previousSelectionLayout", "Z", "()Lg3/x2;", "F0", "latestSelection", "Landroidx/compose/ui/platform/c1;", "K", "()Landroidx/compose/ui/platform/c1;", "u0", "(Landroidx/compose/ui/platform/c1;)V", "clipEntry", "Lu0/i;", "Lu0/i;", "getToolbarRequester$foundation_release", "()Lu0/i;", "setToolbarRequester$foundation_release", "(Lu0/i;)V", "getToolbarRequester$foundation_release$annotations", "toolbarRequester", "Lo0/m3;", "h0", "touchSelectionObserver", "La1/p;", "B", "La1/p;", "a0", "()La1/p;", "mouseSelectionObserver", "getTextToolbarShownViaProvider$foundation_release", "N0", "textToolbarShownViaProvider", "n0", "isPassword", "Y", "hasSelection", "k0", "()Ll3/t0;", "O0", "(Ll3/t0;)V", "i0", "()Lg3/e;", "transformedText", "Landroidx/compose/ui/Modifier;", "N", "()Landroidx/compose/ui/Modifier;", "contextMenuAreaModifier", "g0", "getTextToolbarShown$foundation_release$annotations", "textToolbarShown", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1348:1\n85#2:1349\n117#2,2:1350\n85#2:1352\n117#2,2:1353\n85#2:1355\n117#2,2:1356\n85#2:1358\n117#2,2:1359\n85#2:1361\n117#2,2:1362\n1#3:1364\n30#4:1365\n30#4:1376\n30#4:1383\n53#5,3:1366\n53#5,3:1377\n70#5:1381\n53#5,3:1384\n70#5:1388\n60#5:1391\n60#5:1394\n70#5:1397\n604#6,7:1369\n69#7:1380\n69#7:1387\n65#7:1390\n65#7:1393\n69#7:1396\n22#8:1382\n22#8:1389\n22#8:1392\n22#8:1395\n22#8:1398\n113#9:1399\n85#10,5:1400\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n*L\n141#1:1349\n141#1:1350,2\n144#1:1352\n144#1:1353,2\n172#1:1355\n172#1:1356,2\n176#1:1358\n176#1:1359,2\n208#1:1361\n208#1:1362,2\n936#1:1365\n1088#1:1376\n1098#1:1383\n936#1:1366,3\n1088#1:1377,3\n1093#1:1381\n1098#1:1384,3\n1103#1:1388\n1105#1:1391\n1106#1:1394\n1109#1:1397\n956#1:1369,7\n1093#1:1380\n1103#1:1387\n1105#1:1390\n1106#1:1393\n1109#1:1396\n1093#1:1382\n1103#1:1389\n1105#1:1392\n1106#1:1395\n1109#1:1398\n1109#1:1399\n233#1:1400,5\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final m3 touchSelectionObserver;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final p mouseSelectionObserver;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean textToolbarShownViaProvider;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x5 undoManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l3.i0 offsetMapping;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function1<? super TextFieldValue, Unit> onValueChange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private s2 state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1<TextFieldValue> valueState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l3.e1 visualTransformation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> requestAutofillAction;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.platform.d1 clipboard;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private kotlinx.coroutines.p0 coroutineScope;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private s platformSelectionBehaviors;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private x2 textToolbar;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private l2.a hapticFeedBack;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.focus.k focusRequester;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 editable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 enabled;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long dragBeginPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private g3.x2 dragBeginSelection;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long dragTotalDistance;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 draggingHandle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 currentDragPosition;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int previousRawDragOffset;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue oldValue;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private s0 previousSelectionLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private g3.x2 latestSelection;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 clipEntry;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private u0.i toolbarRequester;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", f = "TextFieldSelectionManager.kt", i = {}, l = {218, 219}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f188j;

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
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f188j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                n1 n1Var = n1.this;
                this.f188j = 1;
                if (n1Var.S0(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            n1 n1Var2 = n1.this;
            this.f188j = 2;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", f = "TextFieldSelectionManager.kt", i = {}, l = {225, 226}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f190j;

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
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f190j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                n1 n1Var = n1.this;
                this.f190j = 1;
                if (n1Var.S0(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            n1.this.N0(true);
            return Unit.INSTANCE;
            n1 n1Var2 = n1.this;
            this.f190j = 2;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$3", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f192j;

        c(Continuation<? super c> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return n1.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f192j != 0) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f194j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f196l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z6, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f196l = z6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n1.this.new d(this.f196l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f194j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (g3.x2.h(n1.this.k0().getSelection())) {
                    return Unit.INSTANCE;
                }
                androidx.compose.ui.platform.d1 clipboard = n1.this.getClipboard();
                if (clipboard != null) {
                    androidx.compose.ui.platform.c1 c1VarE = f0.b.e(l3.u0.a(n1.this.k0()));
                    this.f194j = 1;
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
            if (!this.f196l) {
                return Unit.INSTANCE;
            }
            int iK = g3.x2.k(n1.this.k0().getSelection());
            n1 n1Var = n1.this;
            TextFieldValue textFieldValueC = n1Var.C(n1Var.k0().getText(), y2.b(iK, iK));
            n1.this.c0().invoke(textFieldValueC);
            n1.this.F0(g3.x2.b(textFieldValueC.getSelection()));
            n1.this.D0(p009o0.z1.None);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"a1/n1$e", "Lo0/m3;", "Le2/e;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "c", "delta", "b", "onStop", "onCancel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e implements m3 {
        e() {
        }

        @Override // p009o0.m3
        public void a(long point) {
        }

        @Override // p009o0.m3
        public void b(long delta) {
            z4 z4VarN;
            l2.a hapticFeedBack;
            n1 n1Var = n1.this;
            n1Var.dragTotalDistance = e2.e.q(n1Var.dragTotalDistance, delta);
            s2 state = n1.this.getState();
            if (state == null || (z4VarN = state.n()) == null) {
                return;
            }
            n1 n1Var2 = n1.this;
            n1Var2.x0(e2.e.d(e2.e.q(n1Var2.dragBeginPosition, n1Var2.dragTotalDistance)));
            l3.i0 offsetMapping = n1Var2.getOffsetMapping();
            e2.e eVarP = n1Var2.P();
            Intrinsics.checkNotNull(eVarP);
            int iA = offsetMapping.a(z4.e(z4VarN, eVarP.getPackedValue(), false, 2, null));
            long jB = y2.b(iA, iA);
            if (g3.x2.g(jB, n1Var2.k0().getSelection())) {
                return;
            }
            s2 state2 = n1Var2.getState();
            if ((state2 == null || state2.C()) && (hapticFeedBack = n1Var2.getHapticFeedBack()) != null) {
                hapticFeedBack.a(l2.b.INSTANCE.j());
            }
            n1Var2.c0().invoke(n1Var2.C(n1Var2.k0().getText(), jB));
            n1Var2.F0(g3.x2.b(jB));
        }

        @Override // p009o0.m3
        public void c(long startPoint) {
            z4 z4VarN;
            long jA = q0.a(n1.this.W(true));
            s2 state = n1.this.getState();
            if (state == null || (z4VarN = state.n()) == null) {
                return;
            }
            long jK = z4VarN.k(jA);
            n1.this.dragBeginPosition = jK;
            n1.this.x0(e2.e.d(jK));
            n1.this.dragTotalDistance = e2.e.INSTANCE.c();
            n1.this.z0(p009o0.y1.Cursor);
            n1.this.T0(false);
        }

        @Override // p009o0.m3
        public void d() {
            n1.this.z0(null);
            n1.this.x0(null);
        }

        @Override // p009o0.m3
        public void onCancel() {
        }

        @Override // p009o0.m3
        public void onStop() {
            n1.this.z0(null);
            n1.this.x0(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", i = {}, l = {872}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f198j;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n1.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f198j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (g3.x2.h(n1.this.k0().getSelection())) {
                    return Unit.INSTANCE;
                }
                androidx.compose.ui.platform.d1 clipboard = n1.this.getClipboard();
                if (clipboard != null) {
                    androidx.compose.ui.platform.c1 c1VarE = f0.b.e(l3.u0.a(n1.this.k0()));
                    this.f198j = 1;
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
            g3.e eVarS = l3.u0.c(n1.this.k0(), n1.this.k0().m().length()).s(l3.u0.b(n1.this.k0(), n1.this.k0().m().length()));
            int iL = g3.x2.l(n1.this.k0().getSelection());
            TextFieldValue textFieldValueC = n1.this.C(eVarS, y2.b(iL, iL));
            n1.this.c0().invoke(textFieldValueC);
            n1.this.F0(g3.x2.b(textFieldValueC.getSelection()));
            n1.this.D0(p009o0.z1.None);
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"a1/n1$g", "Lo0/m3;", "Le2/e;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "c", "delta", "b", "onStop", "onCancel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g implements m3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f201b;

        g(boolean z6) {
            this.f201b = z6;
        }

        @Override // p009o0.m3
        public void a(long point) {
            z4 z4VarN;
            n1.this.z0(this.f201b ? p009o0.y1.SelectionStart : p009o0.y1.SelectionEnd);
            long jA = q0.a(n1.this.W(this.f201b));
            s2 state = n1.this.getState();
            if (state == null || (z4VarN = state.n()) == null) {
                return;
            }
            long jK = z4VarN.k(jA);
            n1.this.dragBeginPosition = jK;
            n1.this.x0(e2.e.d(jK));
            n1.this.dragTotalDistance = e2.e.INSTANCE.c();
            n1.this.previousRawDragOffset = -1;
            s2 state2 = n1.this.getState();
            if (state2 != null) {
                state2.M(true);
            }
            n1.this.T0(false);
        }

        @Override // p009o0.m3
        public void b(long delta) {
            n1 n1Var = n1.this;
            n1Var.dragTotalDistance = e2.e.q(n1Var.dragTotalDistance, delta);
            n1 n1Var2 = n1.this;
            n1Var2.x0(e2.e.d(e2.e.q(n1Var2.dragBeginPosition, n1.this.dragTotalDistance)));
            n1 n1Var3 = n1.this;
            TextFieldValue textFieldValueK0 = n1Var3.k0();
            e2.e eVarP = n1.this.P();
            Intrinsics.checkNotNull(eVarP);
            n1Var3.U0(textFieldValueK0, eVarP.getPackedValue(), false, this.f201b, g0.INSTANCE.k(), true);
            n1.this.T0(false);
        }

        @Override // p009o0.m3
        public void c(long startPoint) {
        }

        @Override // p009o0.m3
        public void d() {
            n1.this.z0(null);
            n1.this.x0(null);
            n1.this.T0(true);
        }

        @Override // p009o0.m3
        public void onCancel() {
        }

        @Override // p009o0.m3
        public void onStop() {
            n1.this.z0(null);
            n1.this.x0(null);
            n1.this.T0(true);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", i = {}, l = {539}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f202j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ s f203k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f204l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f205m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ g3.x2 f206n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ n1 f207o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l3.i0 f208p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(s sVar, String str, long j6, g3.x2 x2Var, n1 n1Var, l3.i0 i0Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f203k = sVar;
            this.f204l = str;
            this.f205m = j6;
            this.f206n = x2Var;
            this.f207o = n1Var;
            this.f208p = i0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f203k, this.f204l, this.f205m, this.f206n, this.f207o, this.f208p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f202j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = this.f203k;
                String str = this.f204l;
                long j6 = this.f205m;
                this.f202j = 1;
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
            g3.x2 x2Var = (g3.x2) obj;
            if (x2Var == null) {
                return Unit.INSTANCE;
            }
            l3.i0 i0Var = this.f208p;
            long packedValue = x2Var.getPackedValue();
            long jB = y2.b(i0Var.a(g3.x2.n(packedValue)), i0Var.a(g3.x2.i(packedValue)));
            if (!g3.x2.f(jB, this.f206n) && Intrinsics.areEqual(this.f207o.k0().m(), this.f204l) && this.f208p == this.f207o.getOffsetMapping()) {
                Function1<TextFieldValue, Unit> function1C0 = this.f207o.c0();
                n1 n1Var = this.f207o;
                function1C0.invoke(n1Var.C(n1Var.k0().getText(), jB));
                this.f207o.F0(g3.x2.b(jB));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"a1/n1$i", "La1/p;", "Le2/e;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "La1/g0;", "adjustment", "", "clickCount", "a", "(JLa1/g0;I)Z", "b", "(JLa1/g0;)Z", "Ll3/t0;", "value", "currentPosition", "isStartOfSelection", "Lg3/x2;", "f", "(Ll3/t0;JZLa1/g0;)J", "", "c", "()V", "Z", "isDoubleOrTripleClickSelectionOnly", "()Z", "setDoubleOrTripleClickSelectionOnly", "(Z)V", "Lg3/x2;", "getInitialSelection", "()Lg3/x2;", "setInitialSelection", "(Lg3/x2;)V", "initialSelection", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class i implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isDoubleOrTripleClickSelectionOnly = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private g3.x2 initialSelection;

        i() {
        }

        @Override // a1.p
        public boolean a(long downPosition, g0 adjustment, int clickCount) {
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
                this.initialSelection = g3.x2.b(jF);
            }
            return true;
        }

        @Override // a1.p
        public boolean b(long dragPosition, g0 adjustment) {
            s2 state;
            if (!n1.this.T() || n1.this.k0().m().length() == 0 || (state = n1.this.getState()) == null || state.n() == null) {
                return false;
            }
            f(n1.this.k0(), dragPosition, false, adjustment);
            return true;
        }

        @Override // a1.p
        public void c() {
            if (this.isDoubleOrTripleClickSelectionOnly) {
                n1.this.p0(this.initialSelection);
            }
        }

        @Override // a1.p
        public boolean d(long dragPosition) {
            s2 state;
            if (!n1.this.T() || n1.this.k0().m().length() == 0 || (state = n1.this.getState()) == null || state.n() == null) {
                return false;
            }
            f(n1.this.k0(), dragPosition, false, g0.INSTANCE.l());
            return true;
        }

        @Override // a1.p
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
            if (!g3.x2.f(jU0, this.initialSelection)) {
                this.isDoubleOrTripleClickSelectionOnly = false;
            }
            n1.this.D0(g3.x2.h(jU0) ? p009o0.z1.Cursor : p009o0.z1.Selection);
            return jU0;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", i = {}, l = {783}, m = "notifyPlatformSelectionBehaviorsOnShowContextMenu", n = {}, s = {})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f212j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f214l;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f212j = obj;
            this.f214l |= Integer.MIN_VALUE;
            return n1.this.q0(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", f = "TextFieldSelectionManager.kt", i = {}, l = {841, 841}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f215j;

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
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f215j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.platform.d1 clipboard = n1.this.getClipboard();
                if (clipboard != null) {
                    this.f215j = 1;
                    obj = clipboard.a(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            g3.e eVar = (g3.e) obj;
            if (eVar != null) {
                g3.e eVarS = l3.u0.c(n1.this.k0(), n1.this.k0().m().length()).s(eVar).s(l3.u0.b(n1.this.k0(), n1.this.k0().m().length()));
                int iL = g3.x2.l(n1.this.k0().getSelection()) + eVar.length();
                TextFieldValue textFieldValueC = n1.this.C(eVarS, y2.b(iL, iL));
                n1.this.c0().invoke(textFieldValueC);
                n1.this.F0(g3.x2.b(textFieldValueC.getSelection()));
                n1.this.D0(p009o0.z1.None);
                x5 undoManager = n1.this.getUndoManager();
                if (undoManager != null) {
                    undoManager.a();
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
            androidx.compose.ui.platform.c1 c1Var = (androidx.compose.ui.platform.c1) obj;
            if (c1Var != null) {
                this.f215j = 2;
                obj = f0.b.d(c1Var, this);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1", f = "TextFieldSelectionManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {992}, m = "invokeSuspend", n = {"this_$iv", "previousSnapshot$iv", "observer$iv", "newSnapshot$iv", "copy", "cut"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6"})
    @SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1348:1\n604#2,7:1349\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n*L\n975#1:1349,7\n*E\n"})
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f217j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f218k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f219l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f220m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f221n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f222o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f223p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f224q;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$copy$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f226j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ n1 f227k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n1 n1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f227k = n1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f227k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f226j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                n1.B(this.f227k, false, 1, null);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$cut$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f228j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ n1 f229k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(n1 n1Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f229k = n1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f229k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f228j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f229k.E();
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$paste$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f230j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ n1 f231k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(n1 n1Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f231k = n1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f231k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f230j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f231k.s0();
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
            x2 textToolbar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f224q;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.runtime.snapshots.g.Companion companion2 = androidx.compose.runtime.snapshots.g.INSTANCE;
                final n1 n1Var2 = n1.this;
                gVarD = companion2.d();
                function1G = gVarD != null ? gVarD.g() : null;
                androidx.compose.runtime.snapshots.g gVarE = companion2.e(gVarD);
                try {
                    Function0<Unit> function6 = n1Var2.v() ? new Function0() { // from class: a1.o1
                        public final Object invoke() {
                            return n1.l.k(n1Var2);
                        }
                    } : null;
                    function0 = n1Var2.w() ? new Function0() { // from class: a1.p1
                        public final Object invoke() {
                            return n1.l.l(n1Var2);
                        }
                    } : null;
                    this.f217j = companion2;
                    this.f218k = n1Var2;
                    this.f219l = gVarD;
                    this.f220m = function1G;
                    this.f221n = gVarE;
                    this.f222o = function6;
                    this.f223p = function0;
                    this.f224q = 1;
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
                        function3 = new Function0() { // from class: a1.q1
                            public final Object invoke() {
                                return n1.l.m(n1Var);
                            }
                        };
                    } else {
                        function3 = null;
                    }
                    if (n1Var.y()) {
                        function4 = new Function0() { // from class: a1.r1
                            public final Object invoke() {
                                return n1.l.n(n1Var);
                            }
                        };
                    } else {
                        function4 = null;
                    }
                    function5 = n1Var.u() ? new Function0() { // from class: a1.s1
                        public final Object invoke() {
                            return n1.l.o(n1Var);
                        }
                    } : null;
                    textToolbar = n1Var.getTextToolbar();
                    if (textToolbar != null) {
                        textToolbar.b(n1Var.M(), function1, function3, function0, function4, function5);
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
                Function0<Unit> function7 = (Function0) this.f223p;
                Function0<Unit> function8 = (Function0) this.f222o;
                gVar = (androidx.compose.runtime.snapshots.g) this.f221n;
                function1G = (Function1) this.f220m;
                gVarD = (androidx.compose.runtime.snapshots.g) this.f219l;
                n1 n1Var3 = (n1) this.f218k;
                companion = (androidx.compose.runtime.snapshots.g.Companion) this.f217j;
                try {
                    ResultKt.throwOnFailure(obj);
                    function0 = function7;
                    n1Var = n1Var3;
                    function1 = function8;
                    function2 = function1G;
                    gVar2 = gVarD;
                    try {
                        if (n1Var.x()) {
                            function3 = new Function0() { // from class: a1.q1
                                public final Object invoke() {
                                    return n1.l.m(n1Var);
                                }
                            };
                        } else {
                            function3 = null;
                        }
                        if (n1Var.y()) {
                            function4 = new Function0() { // from class: a1.r1
                                public final Object invoke() {
                                    return n1.l.n(n1Var);
                                }
                            };
                        } else {
                            function4 = null;
                        }
                        function5 = n1Var.u() ? new Function0() { // from class: a1.s1
                            public final Object invoke() {
                                return n1.l.o(n1Var);
                            }
                        } : null;
                        textToolbar = n1Var.getTextToolbar();
                        if (textToolbar != null) {
                            textToolbar.b(n1Var.M(), function1, function3, function0, function4, function5);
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

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"a1/n1$m", "Lo0/m3;", "", "e", "()V", "Le2/e;", "point", "a", "(J)V", "d", "startPoint", "c", "delta", "b", "onStop", "onCancel", "", "Z", "isLongPressSelectionOnly", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class m implements m3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isLongPressSelectionOnly = true;

        m() {
        }

        private final void e() {
            n1.this.z0(null);
            n1.this.x0(null);
            n1.this.T0(true);
            boolean zH = g3.x2.h(n1.this.k0().getSelection());
            n1.this.D0(zH ? p009o0.z1.Cursor : p009o0.z1.Selection);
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

        @Override // p009o0.m3
        public void a(long point) {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c4  */
        @Override // p009o0.m3
        public void b(long delta) {
            z4 z4VarN;
            n1 n1Var;
            g3.x2 x2Var;
            int iD;
            long jU0;
            if (!n1.this.T() || n1.this.k0().m().length() == 0) {
                return;
            }
            n1 n1Var2 = n1.this;
            n1Var2.dragTotalDistance = e2.e.q(n1Var2.dragTotalDistance, delta);
            s2 state = n1.this.getState();
            if (state != null && (z4VarN = state.n()) != null) {
                n1 n1Var3 = n1.this;
                n1Var3.x0(e2.e.d(e2.e.q(n1Var3.dragBeginPosition, n1Var3.dragTotalDistance)));
                if (n1Var3.dragBeginSelection == null) {
                    e2.e eVarP = n1Var3.P();
                    Intrinsics.checkNotNull(eVarP);
                    if (z4VarN.g(eVarP.getPackedValue())) {
                        n1Var = n1Var3;
                        x2Var = n1Var.dragBeginSelection;
                        if (x2Var != null) {
                            iD = g3.x2.n(x2Var.getPackedValue());
                        } else {
                            iD = z4VarN.d(n1Var.dragBeginPosition, false);
                        }
                        e2.e eVarP2 = n1Var.P();
                        Intrinsics.checkNotNull(eVarP2);
                        int iD2 = z4VarN.d(eVarP2.getPackedValue(), false);
                        if (n1Var.dragBeginSelection != null && iD == iD2) {
                            return;
                        }
                        TextFieldValue textFieldValueK0 = n1Var.k0();
                        e2.e eVarP3 = n1Var.P();
                        Intrinsics.checkNotNull(eVarP3);
                        jU0 = n1Var.U0(textFieldValueK0, eVarP3.getPackedValue(), false, false, g0.INSTANCE.n(), true);
                    } else {
                        int iA = n1Var3.getOffsetMapping().a(z4.e(z4VarN, n1Var3.dragBeginPosition, false, 2, null));
                        l3.i0 offsetMapping = n1Var3.getOffsetMapping();
                        e2.e eVarP4 = n1Var3.P();
                        Intrinsics.checkNotNull(eVarP4);
                        g0 g0VarL = iA == offsetMapping.a(z4.e(z4VarN, eVarP4.getPackedValue(), false, 2, null)) ? g0.INSTANCE.l() : g0.INSTANCE.n();
                        TextFieldValue textFieldValueK1 = n1Var3.k0();
                        e2.e eVarP5 = n1Var3.P();
                        Intrinsics.checkNotNull(eVarP5);
                        n1Var = n1Var3;
                        jU0 = n1Var.U0(textFieldValueK1, eVarP5.getPackedValue(), false, false, g0VarL, true);
                    }
                } else {
                    n1Var = n1Var3;
                    x2Var = n1Var.dragBeginSelection;
                    if (x2Var != null) {
                        iD = g3.x2.n(x2Var.getPackedValue());
                    } else {
                        iD = z4VarN.d(n1Var.dragBeginPosition, false);
                    }
                    e2.e eVarP6 = n1Var.P();
                    Intrinsics.checkNotNull(eVarP6);
                    int iD3 = z4VarN.d(eVarP6.getPackedValue(), false);
                    if (n1Var.dragBeginSelection != null) {
                    }
                    TextFieldValue textFieldValueK2 = n1Var.k0();
                    e2.e eVarP7 = n1Var.P();
                    Intrinsics.checkNotNull(eVarP7);
                    jU0 = n1Var.U0(textFieldValueK2, eVarP7.getPackedValue(), false, false, g0.INSTANCE.n(), true);
                }
                if (!g3.x2.f(jU0, n1Var.dragBeginSelection)) {
                    this.isLongPressSelectionOnly = false;
                }
            }
            n1.this.T0(false);
        }

        @Override // p009o0.m3
        public void c(long startPoint) {
            long j6;
            z4 z4VarN;
            z4 z4VarN2;
            if (n1.this.T() && n1.this.R() == null) {
                n1.this.z0(p009o0.y1.SelectionEnd);
                n1.this.previousRawDragOffset = -1;
                this.isLongPressSelectionOnly = true;
                n1.this.m0();
                s2 state = n1.this.getState();
                if (state == null || (z4VarN2 = state.n()) == null || !z4VarN2.g(startPoint)) {
                    j6 = startPoint;
                    s2 state2 = n1.this.getState();
                    if (state2 != null && (z4VarN = state2.n()) != null) {
                        n1 n1Var = n1.this;
                        int iA = n1Var.getOffsetMapping().a(z4.e(z4VarN, j6, false, 2, null));
                        TextFieldValue textFieldValueC = n1Var.C(n1Var.k0().getText(), y2.b(iA, iA));
                        n1Var.H(false);
                        l2.a hapticFeedBack = n1Var.getHapticFeedBack();
                        if (hapticFeedBack != null) {
                            hapticFeedBack.a(l2.b.INSTANCE.j());
                        }
                        n1Var.c0().invoke(textFieldValueC);
                        n1Var.F0(g3.x2.b(textFieldValueC.getSelection()));
                    }
                    this.isLongPressSelectionOnly = false;
                } else {
                    if (n1.this.k0().m().length() == 0) {
                        return;
                    }
                    n1.this.H(false);
                    n1 n1Var2 = n1.this;
                    j6 = startPoint;
                    n1.this.dragBeginSelection = g3.x2.b(n1Var2.U0(TextFieldValue.h(n1Var2.k0(), null, g3.x2.INSTANCE.a(), null, 5, null), startPoint, true, false, g0.INSTANCE.n(), true));
                }
                n1.this.D0(p009o0.z1.None);
                n1.this.dragBeginPosition = j6;
                n1 n1Var3 = n1.this;
                n1Var3.x0(e2.e.d(n1Var3.dragBeginPosition));
                n1.this.dragTotalDistance = e2.e.INSTANCE.c();
            }
        }

        @Override // p009o0.m3
        public void d() {
        }

        @Override // p009o0.m3
        public void onCancel() {
            e();
        }

        @Override // p009o0.m3
        public void onStop() {
            e();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", i = {}, l = {777}, m = "updateClipboardEntry$foundation_release", n = {}, s = {})
    static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f234j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f235k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f237m;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f235k = obj;
            this.f237m |= Integer.MIN_VALUE;
            return n1.this.S0(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n1() {
        x5 x5Var = null;
        this(x5Var, 1, x5Var);
    }

    public static /* synthetic */ kotlinx.coroutines.f2 B(n1 n1Var, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        return n1Var.A(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextFieldValue C(g3.e annotatedString, long selection) {
        return new TextFieldValue(annotatedString, selection, (g3.x2) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(p009o0.z1 handleState) {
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

    public static /* synthetic */ void G(n1 n1Var, e2.e eVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            eVar = null;
        }
        n1Var.F(eVar);
    }

    public static /* synthetic */ void I(n1 n1Var, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        n1Var.H(z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final androidx.compose.ui.platform.c1 K() {
        return (androidx.compose.ui.platform.c1) this.clipEntry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e2.g M() {
        char c7;
        long j6;
        float fIntBitsToFloat;
        u2.r rVarM;
        TextLayoutResult value;
        e2.g gVarE;
        u2.r rVarM2;
        TextLayoutResult value2;
        e2.g gVarE2;
        u2.r rVarM3;
        u2.r rVarM4;
        s2 s2Var = this.state;
        if (s2Var != null) {
            if (s2Var.getIsLayoutResultStale()) {
                s2Var = null;
            }
            if (s2Var != null) {
                int iB = this.offsetMapping.b(g3.x2.n(k0().getSelection()));
                int iB2 = this.offsetMapping.b(g3.x2.i(k0().getSelection()));
                s2 s2Var2 = this.state;
                long jC = (s2Var2 == null || (rVarM4 = s2Var2.m()) == null) ? e2.e.INSTANCE.c() : rVarM4.O(W(true));
                s2 s2Var3 = this.state;
                long jC2 = (s2Var3 == null || (rVarM3 = s2Var3.m()) == null) ? e2.e.INSTANCE.c() : rVarM3.O(W(false));
                s2 s2Var4 = this.state;
                float fIntBitsToFloat2 = 0.0f;
                if (s2Var4 == null || (rVarM2 = s2Var4.m()) == null) {
                    c7 = ' ';
                    j6 = 4294967295L;
                    fIntBitsToFloat = 0.0f;
                } else {
                    z4 z4VarN = s2Var.n();
                    c7 = ' ';
                    j6 = 4294967295L;
                    fIntBitsToFloat = Float.intBitsToFloat((int) (rVarM2.O(e2.e.e((((long) Float.floatToRawIntBits((z4VarN == null || (value2 = z4VarN.getValue()) == null || (gVarE2 = value2.e(iB)) == null) ? 0.0f : gVarE2.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32))) & 4294967295L));
                }
                s2 s2Var5 = this.state;
                if (s2Var5 != null && (rVarM = s2Var5.m()) != null) {
                    z4 z4VarN2 = s2Var.n();
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (rVarM.O(e2.e.e((((long) Float.floatToRawIntBits(0.0f)) << c7) | (((long) Float.floatToRawIntBits((z4VarN2 == null || (value = z4VarN2.getValue()) == null || (gVarE = value.e(iB2)) == null) ? 0.0f : gVarE.getTop())) & j6))) & j6));
                }
                int i6 = (int) (jC >> c7);
                int i7 = (int) (jC2 >> c7);
                return new e2.g(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat((int) (jC & j6)), Float.intBitsToFloat((int) (jC2 & j6))) + (u3.h.h(25) * s2Var.getTextDelegate().getDensity().getDensity()));
            }
        }
        return e2.g.INSTANCE.a();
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
        l2.a aVar;
        s2 s2Var = this.state;
        if (s2Var == null || (z4VarN = s2Var.n()) == null) {
            return g3.x2.INSTANCE.a();
        }
        long jB = y2.b(this.offsetMapping.b(g3.x2.n(value.getSelection())), this.offsetMapping.b(g3.x2.i(value.getSelection())));
        boolean z6 = false;
        int iD = z4VarN.d(currentPosition, false);
        int iN = (isStartHandle || isStartOfSelection) ? iD : g3.x2.n(jB);
        int i7 = (!isStartHandle || isStartOfSelection) ? iD : g3.x2.i(jB);
        s0 s0Var = this.previousSelectionLayout;
        if (isStartOfSelection || s0Var == null || (i6 = this.previousRawDragOffset) == -1) {
            i6 = -1;
        }
        s0 s0VarB = u0.b(z4VarN.getValue(), iN, i7, i6, jB, isStartOfSelection, isStartHandle);
        if (!s0VarB.k(s0Var)) {
            return value.getSelection();
        }
        this.previousSelectionLayout = s0VarB;
        this.previousRawDragOffset = iD;
        Selection selectionA = adjustment.a(s0VarB);
        long jB2 = y2.b(this.offsetMapping.a(selectionA.getStart().getOffset()), this.offsetMapping.a(selectionA.getEnd().getOffset()));
        if (g3.x2.g(jB2, value.getSelection())) {
            return value.getSelection();
        }
        boolean z7 = g3.x2.m(jB2) != g3.x2.m(value.getSelection()) && g3.x2.g(y2.b(g3.x2.i(jB2), g3.x2.n(jB2)), value.getSelection());
        boolean z8 = g3.x2.h(jB2) && g3.x2.h(value.getSelection());
        if (isTouchBasedSelection && value.m().length() > 0 && !z7 && !z8 && (aVar = this.hapticFeedBack) != null) {
            aVar.a(l2.b.INSTANCE.j());
        }
        this.onValueChange.invoke(C(value.getText(), jB2));
        this.latestSelection = g3.x2.b(jB2);
        if (!isTouchBasedSelection) {
            T0(!g3.x2.h(jB2));
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.M(isTouchBasedSelection);
        }
        s2 s2Var3 = this.state;
        if (s2Var3 != null) {
            s2Var3.W(!g3.x2.h(jB2) && u1.e(this, true));
        }
        s2 s2Var4 = this.state;
        if (s2Var4 != null) {
            s2Var4.V(!g3.x2.h(jB2) && u1.e(this, false));
        }
        s2 s2Var5 = this.state;
        if (s2Var5 != null) {
            if (g3.x2.h(jB2) && u1.e(this, true)) {
                z6 = true;
            }
            s2Var5.T(z6);
        }
        return jB2;
    }

    private final boolean Y() {
        return !g3.x2.h(k0().getSelection());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final e2.g c(n1 n1Var, u2.r rVar) throws KotlinNothingValueException {
        e2.g gVarM = n1Var.M();
        s2 s2Var = n1Var.state;
        u2.r rVarM = s2Var != null ? s2Var.m() : null;
        if (rVarM != null) {
            return androidx.compose.foundation.text.contextmenu.modifier.f.b(gVarM, rVarM, rVar);
        }
        f0.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private final boolean n0() {
        return this.visualTransformation instanceof l3.k0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(g3.x2 selection) {
        s sVar;
        g3.e eVarI0;
        String text;
        kotlinx.coroutines.p0 p0Var;
        if (selection == null || (sVar = this.platformSelectionBehaviors) == null || (eVarI0 = i0()) == null || (text = eVarI0.getText()) == null) {
            return;
        }
        l3.i0 i0Var = this.offsetMapping;
        long jB = y2.b(i0Var.b(g3.x2.n(selection.getPackedValue())), i0Var.b(g3.x2.i(selection.getPackedValue())));
        if (text.length() <= 0 || g3.x2.h(jB) || (p0Var = this.coroutineScope) == null) {
            return;
        }
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(sVar, text, jB, selection, this, i0Var, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q0(Continuation<? super Unit> continuation) {
        j jVar;
        String text;
        g3.x2 x2Var;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i6 = jVar.f214l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                jVar.f214l = i6 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object obj = jVar.f212j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = jVar.f214l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            g3.e eVarI0 = i0();
            if (eVarI0 != null && (text = eVarI0.getText()) != null && (x2Var = this.latestSelection) != null) {
                long packedValue = x2Var.getPackedValue();
                s sVar = this.platformSelectionBehaviors;
                if (sVar != null) {
                    long jB = y2.b(this.offsetMapping.b(g3.x2.n(packedValue)), this.offsetMapping.b(g3.x2.i(packedValue)));
                    jVar.f214l = 1;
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
    public final void x0(e2.e eVar) {
        this.currentDragPosition.setValue(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(p009o0.y1 y1Var) {
        this.draggingHandle.setValue(y1Var);
    }

    public final kotlinx.coroutines.f2 A(boolean cancelSelection) {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new d(cancelSelection, null), 1, (Object) null);
        }
        return null;
    }

    public final void A0(boolean z6) {
        this.editable.setValue(Boolean.valueOf(z6));
    }

    public final void B0(boolean z6) {
        this.enabled.setValue(Boolean.valueOf(z6));
    }

    public final void C0(androidx.compose.ui.focus.k kVar) {
        this.focusRequester = kVar;
    }

    public final m3 D() {
        return new e();
    }

    public final kotlinx.coroutines.f2 E() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new f(null), 1, (Object) null);
        }
        return null;
    }

    public final void E0(l2.a aVar) {
        this.hapticFeedBack = aVar;
    }

    public final void F(e2.e position) {
        if (!g3.x2.h(k0().getSelection())) {
            s2 s2Var = this.state;
            z4 z4VarN = s2Var != null ? s2Var.n() : null;
            TextFieldValue textFieldValueH = TextFieldValue.h(k0(), null, y2.a((position == null || z4VarN == null) ? g3.x2.k(k0().getSelection()) : this.offsetMapping.a(z4.e(z4VarN, position.getPackedValue(), false, 2, null))), null, 5, null);
            this.onValueChange.invoke(textFieldValueH);
            this.latestSelection = g3.x2.b(textFieldValueH.getSelection());
        }
        D0((position == null || k0().m().length() <= 0) ? p009o0.z1.None : p009o0.z1.Cursor);
        T0(false);
    }

    public final void F0(g3.x2 x2Var) {
        this.latestSelection = x2Var;
    }

    public final void G0(l3.i0 i0Var) {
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
        D0(p009o0.z1.Selection);
    }

    public final void H0(Function1<? super TextFieldValue, Unit> function1) {
        this.onValueChange = function1;
    }

    public final void I0(s sVar) {
        this.platformSelectionBehaviors = sVar;
    }

    public final void J() {
        T0(false);
        D0(p009o0.z1.None);
    }

    public final void J0(Function0<Unit> function0) {
        this.requestAutofillAction = function0;
    }

    public final void K0(long range) {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.S(range);
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.J(g3.x2.INSTANCE.a());
        }
        if (g3.x2.h(range)) {
            return;
        }
        J();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final androidx.compose.ui.platform.d1 getClipboard() {
        return this.clipboard;
    }

    public final void L0(s2 s2Var) {
        this.state = s2Var;
    }

    public final void M0(x2 x2Var) {
        this.textToolbar = x2Var;
    }

    public final Modifier N() {
        return !T() ? Modifier.INSTANCE : androidx.compose.foundation.text.contextmenu.modifier.f.a(androidx.compose.foundation.text.contextmenu.modifier.d.a(Modifier.INSTANCE, new a(null)), this.toolbarRequester, new b(null), new c(null), new Function1() { // from class: a1.m1
            public final Object invoke(Object obj) {
                return n1.c(this.f131a, (u2.r) obj);
            }
        });
    }

    public final void N0(boolean z6) {
        this.textToolbarShownViaProvider = z6;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final kotlinx.coroutines.p0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public final void O0(TextFieldValue textFieldValue) {
        this.valueState.setValue(textFieldValue);
        this.latestSelection = g3.x2.b(textFieldValue.getSelection());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e2.e P() {
        return (e2.e) this.currentDragPosition.getValue();
    }

    public final void P0(l3.e1 e1Var) {
        this.visualTransformation = e1Var;
    }

    public final long Q(u3.d density) {
        int iB = this.offsetMapping.b(g3.x2.n(k0().getSelection()));
        s2 s2Var = this.state;
        z4 z4VarN = s2Var != null ? s2Var.n() : null;
        Intrinsics.checkNotNull(z4VarN);
        TextLayoutResult value = z4VarN.getValue();
        e2.g gVarE = value.e(RangesKt.coerceIn(iB, 0, value.getLayoutInput().getText().length()));
        return e2.e.e((((long) Float.floatToRawIntBits(gVarE.getBottom())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarE.getLeft() + (density.V1(p3.a()) / 2))) << 32));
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
    public final p009o0.y1 R() {
        return (p009o0.y1) this.draggingHandle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean S() {
        return ((Boolean) this.editable.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S0(Continuation<? super Unit> continuation) {
        n nVar;
        androidx.compose.ui.platform.c1 c1Var;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i6 = nVar.f237m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                nVar.f237m = i6 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        } else {
            nVar = new n(continuation);
        }
        Object objA = nVar.f235k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = nVar.f237m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objA);
            androidx.compose.ui.platform.d1 d1Var = this.clipboard;
            if (d1Var != null) {
                nVar.f234j = this;
                nVar.f237m = 1;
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
        this = (n1) nVar.f234j;
        ResultKt.throwOnFailure(objA);
        c1Var = (androidx.compose.ui.platform.c1) objA;
        this.u0(c1Var);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean T() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final androidx.compose.ui.focus.k getFocusRequester() {
        return this.focusRequester;
    }

    public final float V(boolean isStartHandle) {
        z4 z4VarN;
        TextLayoutResult value;
        int iN = isStartHandle ? g3.x2.n(k0().getSelection()) : g3.x2.i(k0().getSelection());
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
            return e2.e.INSTANCE.b();
        }
        g3.e eVarI0 = i0();
        if (eVarI0 == null) {
            return e2.e.INSTANCE.b();
        }
        if (!Intrinsics.areEqual(eVarI0.getText(), value.getLayoutInput().getText().getText())) {
            return e2.e.INSTANCE.b();
        }
        long selection = k0().getSelection();
        return r2.b(value, this.offsetMapping.b(isStartHandle ? g3.x2.n(selection) : g3.x2.i(selection)), isStartHandle, g3.x2.m(k0().getSelection()));
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final l2.a getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final g3.x2 getLatestSelection() {
        return this.latestSelection;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final p getMouseSelectionObserver() {
        return this.mouseSelectionObserver;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final l3.i0 getOffsetMapping() {
        return this.offsetMapping;
    }

    public final Function1<TextFieldValue, Unit> c0() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final s getPlatformSelectionBehaviors() {
        return this.platformSelectionBehaviors;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final s2 getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final x2 getTextToolbar() {
        return this.textToolbar;
    }

    public final boolean g0() {
        if (androidx.compose.foundation.j0.isNewContextMenuEnabled) {
            return this.textToolbarShownViaProvider;
        }
        x2 x2Var = this.textToolbar;
        return (x2Var != null ? x2Var.getStatus() : null) == z2.Shown;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final m3 getTouchSelectionObserver() {
        return this.touchSelectionObserver;
    }

    public final g3.e i0() {
        k3 k3VarZ;
        s2 s2Var = this.state;
        if (s2Var == null || (k3VarZ = s2Var.getTextDelegate()) == null) {
            return null;
        }
        return k3VarZ.getText();
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final x5 getUndoManager() {
        return this.undoManager;
    }

    public final TextFieldValue k0() {
        return this.valueState.getValue();
    }

    public final m3 l0(boolean isStartHandle) {
        return new g(isStartHandle);
    }

    public final void m0() {
        x2 x2Var;
        if (androidx.compose.foundation.j0.isNewContextMenuEnabled) {
            this.toolbarRequester.b();
            return;
        }
        x2 x2Var2 = this.textToolbar;
        if ((x2Var2 != null ? x2Var2.getStatus() : null) != z2.Shown || (x2Var = this.textToolbar) == null) {
            return;
        }
        x2Var.hide();
    }

    public final boolean o0() {
        return !Intrinsics.areEqual(this.oldValue.m(), k0().m());
    }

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
        TextFieldValue textFieldValueC = C(k0().getText(), y2.b(0, k0().m().length()));
        this.onValueChange.invoke(textFieldValueC);
        this.latestSelection = g3.x2.b(textFieldValueC.getSelection());
        this.oldValue = TextFieldValue.h(this.oldValue, null, textFieldValueC.getSelection(), null, 5, null);
        H(true);
    }

    public final boolean u() {
        return S() && g3.x2.h(k0().getSelection());
    }

    public final boolean v() {
        return Y() && !n0();
    }

    public final void v0(androidx.compose.ui.platform.d1 d1Var) {
        this.clipboard = d1Var;
    }

    public final boolean w() {
        return Y() && S() && !n0();
    }

    public final void w0(kotlinx.coroutines.p0 p0Var) {
        this.coroutineScope = p0Var;
    }

    public final boolean x() {
        androidx.compose.ui.platform.c1 c1VarK;
        return S() && (c1VarK = K()) != null && f0.b.c(c1VarK);
    }

    public final boolean y() {
        return g3.x2.j(k0().getSelection()) != k0().m().length();
    }

    public final void y0(long range) {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.J(range);
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.S(g3.x2.INSTANCE.a());
        }
        if (g3.x2.h(range)) {
            return;
        }
        J();
    }

    public final void z() {
        s2 s2Var = this.state;
        if (s2Var != null) {
            s2Var.J(g3.x2.INSTANCE.a());
        }
        s2 s2Var2 = this.state;
        if (s2Var2 != null) {
            s2Var2.S(g3.x2.INSTANCE.a());
        }
    }

    public n1(x5 x5Var) {
        this.undoManager = x5Var;
        this.offsetMapping = b6.d();
        this.onValueChange = new Function1() { // from class: a1.l1
            public final Object invoke(Object obj) {
                return n1.r0((TextFieldValue) obj);
            }
        };
        this.valueState = androidx.compose.runtime.k0.d(new TextFieldValue((String) null, 0L, (g3.x2) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        this.visualTransformation = l3.e1.INSTANCE.c();
        Boolean bool = Boolean.TRUE;
        this.editable = androidx.compose.runtime.k0.d(bool, null, 2, null);
        this.enabled = androidx.compose.runtime.k0.d(bool, null, 2, null);
        e2.e.Companion companion = e2.e.INSTANCE;
        this.dragBeginPosition = companion.c();
        this.dragTotalDistance = companion.c();
        this.draggingHandle = androidx.compose.runtime.k0.d(null, null, 2, null);
        this.currentDragPosition = androidx.compose.runtime.k0.d(null, null, 2, null);
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue((String) null, 0L, (g3.x2) null, 7, (DefaultConstructorMarker) null);
        this.clipEntry = androidx.compose.runtime.k0.d(null, null, 2, null);
        this.toolbarRequester = new u0.j();
        this.touchSelectionObserver = new m();
        this.mouseSelectionObserver = new i();
    }

    public /* synthetic */ n1(x5 x5Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : x5Var);
    }
}
