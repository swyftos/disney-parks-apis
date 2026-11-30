package p007l0;

import a0.l;
import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.r1;
import androidx.compose.runtime.snapshots.g;
import f0.m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p001d0.n1;
import p001d0.q1;
import p001d0.z1;
import p005k0.k;
import p005k0.m1;
import p005k0.v0;
import p008n1.b2;
import p008n1.e4;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;
import x2.r0;
import x2.s0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\"\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u000e*\u00020(2\u0006\u0010)\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0018H\u0000¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u000e2\b\b\u0001\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\nJ2\u00103\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u00042\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000401H\u0086@¢\u0006\u0004\b3\u00104JA\u0010<\u001a\u00020\u000e2\u0006\u00106\u001a\u0002052'\u0010;\u001a#\b\u0001\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e08\u0012\u0006\u0012\u0004\u0018\u00010907¢\u0006\u0002\b:H\u0096@¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\rJ)\u0010A\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u00182\b\b\u0002\u0010@\u001a\u00020\u0018H\u0000¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0018H\u0000¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\bE\u0010FJ!\u0010I\u001a\u00020\u00022\u0006\u0010H\u001a\u00020G2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\bI\u0010JR$\u0010O\u001a\u00020\u00182\u0006\u0010K\u001a\u00020\u00188\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010DR(\u0010T\u001a\u0004\u0018\u00010\u00112\b\u0010K\u001a\u0004\u0018\u00010\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR+\u0010]\u001a\u00020U2\u0006\u0010V\u001a\u00020U8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R$\u0010f\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR$\u0010i\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bg\u0010c\u001a\u0004\bh\u0010eR\"\u0010o\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010Z\"\u0004\bn\u0010\\R\"\u0010s\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bp\u0010l\u001a\u0004\bq\u0010Z\"\u0004\br\u0010\\R\u0016\u0010u\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010tR\u0016\u0010w\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0014\u0010y\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010xR$\u0010|\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bz\u0010c\u001a\u0004\b{\u0010eR\u0016\u0010}\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010cR$\u0010\u0081\u0001\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0013\n\u0004\b\"\u0010M\u001a\u0004\b~\u0010D\"\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0082\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010cR\u001b\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010MR\u001f\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010XR*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R1\u0010\u009d\u0001\u001a\u00020\u00022\u0006\u0010V\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u0099\u0001\u001a\u0005\b\u009a\u0001\u0010e\"\u0006\b\u009b\u0001\u0010\u009c\u0001R0\u0010 \u0001\u001a\u00020\u00022\u0006\u0010V\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\bd\u0010\u0099\u0001\u001a\u0005\b\u009e\u0001\u0010e\"\u0006\b\u009f\u0001\u0010\u009c\u0001R\u001e\u0010£\u0001\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bh\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010eR\u001e\u0010)\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010¡\u0001\u001a\u0005\b¤\u0001\u0010eR \u0010ª\u0001\u001a\u00030¥\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u001f\u0010®\u0001\u001a\u00030«\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bm\u0010¬\u0001\u001a\u0006\b\u0089\u0001\u0010\u00ad\u0001R \u0010³\u0001\u001a\u00030¯\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b\u0086\u0001\u0010²\u0001R6\u0010¹\u0001\u001a\u0005\u0018\u00010´\u00012\t\u0010V\u001a\u0005\u0018\u00010´\u00018@@BX\u0080\u008e\u0002¢\u0006\u0016\n\u0004\bq\u0010X\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R \u0010¿\u0001\u001a\u00030º\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R&\u0010Ã\u0001\u001a\u00030À\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bE\u0010l\u001a\u0005\bÁ\u0001\u0010Z\"\u0005\bÂ\u0001\u0010\\R\u001f\u0010È\u0001\u001a\u00030Ä\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0005\bc\u0010Ç\u0001R\u001d\u0010Ë\u0001\u001a\u00030É\u00018\u0000X\u0080\u0004¢\u0006\r\n\u0004\bt\u0010X\u001a\u0005\bl\u0010Ê\u0001R\u001f\u0010Í\u0001\u001a\u00030É\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bÌ\u0001\u0010X\u001a\u0006\b°\u0001\u0010Ê\u0001R0\u0010Ñ\u0001\u001a\u00020\u00182\u0006\u0010V\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\bÎ\u0001\u0010X\u001a\u0005\bÏ\u0001\u0010D\"\u0006\bÐ\u0001\u0010\u0080\u0001R/\u0010Ô\u0001\u001a\u00020\u00182\u0006\u0010V\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\bc\u0010X\u001a\u0005\bÒ\u0001\u0010D\"\u0006\bÓ\u0001\u0010\u0080\u0001R\u001c\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010XR\u001d\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÖ\u0001\u0010XR\u0016\u0010Ø\u0001\u001a\u00020\u00028&X¦\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010eR\u0014\u0010Ú\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b¦\u0001\u0010Ù\u0001R\u0016\u0010Û\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010eR\u0015\u0010Ü\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010eR\u0016\u0010Ý\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u0010eR\u0017\u0010ß\u0001\u001a\u00020\u00048@X\u0080\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010Þ\u0001R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010eR\u0013\u0010\u0005\u001a\u00020\u00048F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010Þ\u0001R!\u0010ä\u0001\u001a\u00030à\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b»\u0001\u0010á\u0001*\u0006\bâ\u0001\u0010ã\u0001R\u0016\u0010å\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0001\u0010DR\u0016\u0010ç\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010DR\u0016\u0010é\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bè\u0001\u0010D¨\u0006ê\u0001"}, d2 = {"Ll0/d1;", "Ld0/z1;", "", "currentPage", "", "currentPageOffsetFraction", "Lk0/r1;", "prefetchScheduler", "<init>", "(IFLk0/r1;)V", "(IF)V", "delta", "V", "(F)F", "", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll0/q0;", "result", "o0", "(Ll0/q0;)V", "p", "(I)I", "scrollDelta", "", "R", "(F)Z", "Ll0/d0;", "info", "U", "(FLl0/d0;)V", "o", "(Ll0/d0;)V", "forward", "n", "(ZLl0/d0;)I", "page", "pageOffsetFraction", "a0", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld0/q1;", "targetPage", "p0", "(Ld0/q1;I)V", "offsetFraction", "forceRemeasure", "m0", "(IFZ)V", "X", "La0/k;", "animationSpec", "i", "(IFLa0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "isLookingAhead", "visibleItemsStayedTheSame", "k", "(Ll0/q0;ZZ)V", "S", "()Z", "D", "(I)F", "Ll0/h0;", "itemProvider", "T", "(Ll0/h0;I)I", "value", "a", "Z", "getHasLookaheadOccurred$foundation_release", "hasLookaheadOccurred", "b", "Ll0/q0;", "getApproachLayoutInfo$foundation_release", "()Ll0/q0;", "approachLayoutInfo", "Lh2/e;", "<set-?>", "c", "Ln1/b2;", "Q", "()J", "k0", "(J)V", "upDownDifference", "Ll0/t0;", "d", "Ll0/t0;", "scrollPosition", "e", "I", "v", "()I", "firstVisiblePage", "f", "w", "firstVisiblePageOffset", "", "g", "J", "z", "setMaxScrollOffset$foundation_release", "maxScrollOffset", "h", "B", "setMinScrollOffset$foundation_release", "minScrollOffset", "F", "accumulator", "j", "previousPassDelta", "Ld0/z1;", "scrollableState", "l", "getLayoutWithMeasurement$foundation_release", "layoutWithMeasurement", "layoutWithoutMeasurement", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/j$b;", "Landroidx/compose/foundation/lazy/layout/j$b;", "currentPrefetchHandle", "q", "wasPrefetchingForward", "Ln1/b2;", "r", "pagerLayoutInfoState", "Lx3/d;", "s", "Lx3/d;", "u", "()Lx3/d;", "f0", "(Lx3/d;)V", "density", "Lf0/m;", "t", "Lf0/m;", "x", "()Lf0/m;", "internalInteractionSource", "Ln1/z1;", "M", "h0", "(I)V", "programmaticScrollTargetPage", "P", "j0", "settledPageState", "Ln1/v4;", "getSettledPage", "settledPage", "getTargetPage", "Landroidx/compose/foundation/lazy/layout/j;", "y", "Landroidx/compose/foundation/lazy/layout/j;", "L", "()Landroidx/compose/foundation/lazy/layout/j;", "prefetchState", "Lk0/k;", "Lk0/k;", "()Lk0/k;", "beyondBoundsInfo", "Lk0/d;", "A", "Lk0/d;", "()Lk0/d;", "awaitLayoutModifier", "Lx2/r0;", "N", "()Lx2/r0;", "i0", "(Lx2/r0;)V", "remeasurement", "Lx2/s0;", "C", "Lx2/s0;", "O", "()Lx2/s0;", "remeasurementModifier", "Lx3/b;", "getPremeasureConstraints-msEJaDk$foundation_release", "g0", "premeasureConstraints", "Lk0/s0;", "E", "Lk0/s0;", "()Lk0/s0;", "pinnedPages", "Lk0/n1;", "()Ln1/b2;", "placementScopeInvalidator", "G", "measurementScopeInvalidator", "H", "getCanScrollForward", "e0", "canScrollForward", "getCanScrollBackward", "d0", "canScrollBackward", "isLastScrollForwardState", "K", "isLastScrollBackwardState", "pageCount", "()Ll0/d0;", "layoutInfo", "pageSpacing", "pageSize", "pageSizeWithSpacing", "()F", "positionThresholdFraction", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Ll0/d1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,999:1\n97#2,4:1000\n97#2,4:1031\n97#2,4:1072\n85#3:1004\n117#3,2:1005\n85#3:1025\n85#3:1026\n85#3:1027\n117#3,2:1028\n85#3:1030\n85#3:1035\n117#3,2:1036\n85#3:1038\n117#3,2:1039\n902#4,4:1007\n902#4,4:1011\n902#4,4:1015\n902#4,4:1041\n902#4,4:1045\n902#4,4:1050\n78#5:1019\n111#5,2:1020\n78#5:1022\n111#5,2:1023\n1#6:1049\n604#7,7:1054\n604#7,7:1076\n604#7,7:1083\n69#8:1061\n65#8:1064\n65#8:1067\n69#8:1070\n70#9:1062\n60#9:1065\n60#9:1068\n70#9:1071\n22#10:1063\n22#10:1066\n22#10:1069\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n*L\n180#1:1000,4\n613#1:1031,4\n834#1:1072,4\n187#1:1004\n187#1:1005,2\n400#1:1025\n418#1:1026\n473#1:1027\n473#1:1028,2\n490#1:1030\n654#1:1035\n654#1:1036,2\n657#1:1038\n657#1:1039,2\n221#1:1007,4\n278#1:1011,4\n288#1:1015,4\n682#1:1041,4\n686#1:1045,4\n704#1:1050,4\n386#1:1019\n386#1:1020,2\n388#1:1022\n388#1:1023,2\n711#1:1054,7\n847#1:1076,7\n458#1:1083,7\n731#1:1061\n733#1:1064\n737#1:1067\n737#1:1070\n731#1:1062\n733#1:1065\n737#1:1068\n737#1:1071\n731#1:1063\n733#1:1066\n737#1:1069\n*E\n"})
public abstract class d1 implements z1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final p005k0.d awaitLayoutModifier;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final b2 remeasurement;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final s0 remeasurementModifier;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private long premeasureConstraints;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private final p005k0.s0 pinnedPages;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private final b2<Unit> placementScopeInvalidator;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private final b2<Unit> measurementScopeInvalidator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private final b2 canScrollForward;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private final b2 canScrollBackward;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private final b2<Boolean> isLastScrollForwardState;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private final b2<Boolean> isLastScrollBackwardState;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private q0 approachLayoutInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 upDownDifference;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0 scrollPosition;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int firstVisiblePage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int firstVisiblePageOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long maxScrollOffset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long minScrollOffset;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 scrollableState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int layoutWithMeasurement;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int layoutWithoutMeasurement;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int indexToPrefetch;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j.b currentPrefetchHandle;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean wasPrefetchingForward;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b2<q0> pagerLayoutInfoState;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.d density;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m internalInteractionSource;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.z1 programmaticScrollTargetPage;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.z1 settledPageState;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 settledPage;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 targetPage;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j prefetchState;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k beyondBoundsInfo;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0}, l = {612, 619}, m = "animateScrollToPage", n = {"animationSpec", "page", "pageOffsetFraction"}, s = {"L$0", "I$0", "F$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17056o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f17057p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f17058q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f17059r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17061t;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17059r = obj;
            this.f17061t |= androidx.customview.widget.a.INVALID_ID;
            return d1.this.i(0, 0.0f, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", i = {}, l = {621}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17062o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f17063p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f17065r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ float f17066s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ a0.k<Float> f17067t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i6, float f6, a0.k<Float> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17065r = i6;
            this.f17066s = f6;
            this.f17067t = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(d1 d1Var, q1 q1Var, int i6) {
            d1Var.p0(q1Var, i6);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = d1.this.new b(this.f17065r, this.f17066s, this.f17067t, continuation);
            bVar.f17063p = obj;
            return bVar;
        }

        public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f17062o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                v0 v0VarA = v0.a(d1.this, (q1) this.f17063p);
                int i7 = this.f17065r;
                float f6 = this.f17066s;
                a0.k<Float> kVar = this.f17067t;
                final d1 d1Var = d1.this;
                Function2 function2 = new Function2() { // from class: l0.e1
                    public final Object invoke(Object obj2, Object obj3) {
                        return d1.b.b(d1Var, (q1) obj2, ((Integer) obj3).intValue());
                    }
                };
                this.f17062o = 1;
                if (h1.f(v0VarA, i7, f6, kVar, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"l0/d1$c", "Lx2/s0;", "Lx2/r0;", "remeasurement", "", "h", "(Lx2/r0;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements s0 {
        c() {
        }

        @Override // x2.s0
        public void h(r0 remeasurement) {
            d1.this.i0(remeasurement);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", f = "PagerState.kt", i = {}, l = {583}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17069o;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d1.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f17069o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d1 d1Var = d1.this;
                this.f17069o = 1;
                if (n1.d(d1Var, null, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 1}, l = {638, 643}, m = "scroll$suspendImpl", n = {"$this", "scrollPriority", "block", "$this"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f17071o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f17072p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f17073q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f17074r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17076t;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17074r = obj;
            this.f17076t |= androidx.customview.widget.a.INVALID_ID;
            return d1.Z(d1.this, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", i = {}, l = {509}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n+ 2 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,999:1\n902#2,4:1000\n97#3,4:1004\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n*L\n508#1:1000,4\n510#1:1004,4\n*E\n"})
    static final class f extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17077o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f17079q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f17080r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f6, int i6, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f17079q = f6;
            this.f17080r = i6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d1.this.new f(this.f17079q, this.f17080r, continuation);
        }

        public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f17077o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d1 d1Var = d1.this;
                this.f17077o = 1;
                if (d1Var.m(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            float f6 = this.f17079q;
            double d6 = f6;
            boolean z5 = false;
            if (-0.5d <= d6 && d6 <= 0.5d) {
                z5 = true;
            }
            if (!z5) {
                g0.e.a("pageOffsetFraction " + f6 + " is not within the range -0.5 to 0.5");
            }
            d1.this.m0(d1.this.p(this.f17080r), this.f17079q, true);
            return Unit.INSTANCE;
        }
    }

    public d1() {
        this(0, 0.0f, null, 7, null);
    }

    private final int M() {
        return this.programmaticScrollTargetPage.c();
    }

    private final int P() {
        return this.settledPageState.c();
    }

    private final boolean R(float scrollDelta) {
        if (y().getOrientation() == j1.Vertical) {
            if (Math.signum(scrollDelta) == Math.signum(-Float.intBitsToFloat((int) (Q() & 4294967295L)))) {
                return true;
            }
        } else if (Math.signum(scrollDelta) == Math.signum(-Float.intBitsToFloat((int) (Q() >> 32)))) {
            return true;
        }
        return S();
    }

    private final void U(float delta, d0 info) {
        j.b bVar;
        j.b bVar2;
        j.b bVar3;
        if (this.prefetchingEnabled && !info.i().isEmpty()) {
            boolean z5 = delta > 0.0f;
            int iN = n(z5, info);
            if (iN < 0 || iN >= E()) {
                return;
            }
            if (iN != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z5 && (bVar3 = this.currentPrefetchHandle) != null) {
                    bVar3.cancel();
                }
                this.wasPrefetchingForward = z5;
                this.indexToPrefetch = iN;
                this.currentPrefetchHandle = j.h(this.prefetchState, iN, this.premeasureConstraints, null, 4, null);
            }
            if (z5) {
                if ((((n) CollectionsKt.last(info.i())).getOffset() + (info.getPageSize() + info.getPageSpacing())) - info.getViewportEndOffset() >= delta || (bVar2 = this.currentPrefetchHandle) == null) {
                    return;
                }
                bVar2.d();
                return;
            }
            if (info.getViewportStartOffset() - ((n) CollectionsKt.first(info.i())).getOffset() >= (-delta) || (bVar = this.currentPrefetchHandle) == null) {
                return;
            }
            bVar.d();
        }
    }

    private final float V(float delta) {
        q0 q0Var;
        long jA = u0.a(this);
        float f6 = this.accumulator + delta;
        long jRoundToLong = MathKt.roundToLong(f6);
        this.accumulator = f6 - jRoundToLong;
        if (Math.abs(delta) < 1.0E-4f) {
            return delta;
        }
        long j6 = jA + jRoundToLong;
        long jCoerceIn = RangesKt.coerceIn(j6, this.minScrollOffset, this.maxScrollOffset);
        boolean z5 = j6 != jCoerceIn;
        long j7 = jCoerceIn - jA;
        float f7 = j7;
        this.previousPassDelta = f7;
        if (Math.abs(j7) != 0) {
            this.isLastScrollForwardState.setValue(Boolean.valueOf(f7 > 0.0f));
            this.isLastScrollBackwardState.setValue(Boolean.valueOf(f7 < 0.0f));
        }
        int i6 = (int) j7;
        int i7 = -i6;
        q0 q0VarL = this.pagerLayoutInfoState.getValue().l(i7);
        if (q0VarL != null && (q0Var = this.approachLayoutInfo) != null) {
            q0 q0VarL2 = q0Var != null ? q0Var.l(i7) : null;
            if (q0VarL2 != null) {
                this.approachLayoutInfo = q0VarL2;
            } else {
                q0VarL = null;
            }
        }
        if (q0VarL != null) {
            k(q0VarL, this.hasLookaheadOccurred, true);
            p005k0.n1.d(this.placementScopeInvalidator);
            this.layoutWithoutMeasurement++;
        } else {
            this.scrollPosition.a(i6);
            r0 r0VarN = N();
            if (r0VarN != null) {
                r0VarN.h();
            }
            this.layoutWithMeasurement++;
        }
        return (z5 ? Long.valueOf(j7) : Float.valueOf(delta)).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(d1 d1Var, m1 m1Var) {
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            m1Var.a(d1Var.firstVisiblePage);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
    }

    public static /* synthetic */ void Y(d1 d1Var, int i6, float f6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if ((i7 & 2) != 0) {
            f6 = 0.0f;
        }
        d1Var.X(i6, f6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r8.scroll(r6, r7, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object Z(p007l0.d1 r5, androidx.compose.foundation.r1 r6, kotlin.jvm.functions.Function2<? super p001d0.q1, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof l0.d1.e
            if (r0 == 0) goto L13
            r0 = r8
            l0.d1$e r0 = (l0.d1.e) r0
            int r1 = r0.f17076t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17076t = r1
            goto L18
        L13:
            l0.d1$e r0 = new l0.d1$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f17074r
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f17076t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f17071o
            l0.d1 r5 = (p007l0.d1) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.f17073q
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.f17072p
            r6 = r5
            androidx.compose.foundation.r1 r6 = (androidx.compose.foundation.r1) r6
            java.lang.Object r5 = r0.f17071o
            l0.d1 r5 = (p007l0.d1) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L4a:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f17071o = r5
            r0.f17072p = r6
            r0.f17073q = r7
            r0.f17076t = r4
            java.lang.Object r8 = r5.m(r0)
            if (r8 != r1) goto L5c
            goto L7a
        L5c:
            boolean r8 = r5.isScrollInProgress()
            if (r8 != 0) goto L69
            int r8 = r5.s()
            r5.j0(r8)
        L69:
            d0.z1 r8 = r5.scrollableState
            r0.f17071o = r5
            r2 = 0
            r0.f17072p = r2
            r0.f17073q = r2
            r0.f17076t = r3
            java.lang.Object r6 = r8.scroll(r6, r7, r0)
            if (r6 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r6 = -1
            r5.h0(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p007l0.d1.Z(l0.d1, androidx.compose.foundation.r1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object b0(d1 d1Var, int i6, float f6, Continuation continuation, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i7 & 2) != 0) {
            f6 = 0.0f;
        }
        return d1Var.a0(i6, f6, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c0(d1 d1Var, float f6) {
        return d1Var.V(f6);
    }

    private final void d0(boolean z5) {
        this.canScrollBackward.setValue(Boolean.valueOf(z5));
    }

    private final void e0(boolean z5) {
        this.canScrollForward.setValue(Boolean.valueOf(z5));
    }

    private final void h0(int i6) {
        this.programmaticScrollTargetPage.f(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(r0 r0Var) {
        this.remeasurement.setValue(r0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object j(d1 d1Var, int i6, float f6, a0.k kVar, Continuation continuation, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i7 & 2) != 0) {
            f6 = 0.0f;
        }
        if ((i7 & 4) != 0) {
            kVar = l.j(0.0f, 0.0f, null, 7, null);
        }
        return d1Var.i(i6, f6, kVar, continuation);
    }

    private final void j0(int i6) {
        this.settledPageState.f(i6);
    }

    public static /* synthetic */ void l(d1 d1Var, q0 q0Var, boolean z5, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        d1Var.k(q0Var, z5, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l0(d1 d1Var) {
        return d1Var.isScrollInProgress() ? d1Var.P() : d1Var.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m(Continuation<? super Unit> continuation) throws Throwable {
        Object objC = this.awaitLayoutModifier.c(continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    private final int n(boolean forward, d0 info) {
        if (!forward) {
            return (((n) CollectionsKt.first(info.i())).getIndex() - info.getBeyondViewportPageCount()) - 1;
        }
        int beyondViewportPageCount = info.getBeyondViewportPageCount() + 1;
        if (beyondViewportPageCount < 0) {
            return Integer.MAX_VALUE;
        }
        return ((n) CollectionsKt.last(info.i())).getIndex() + beyondViewportPageCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n0(d1 d1Var) {
        int iS;
        if (!d1Var.isScrollInProgress()) {
            iS = d1Var.s();
        } else if (d1Var.M() != -1) {
            iS = d1Var.M();
        } else if (Math.abs(d1Var.t()) >= Math.abs(d1Var.K())) {
            iS = d1Var.getLastScrolledForward() ? d1Var.firstVisiblePage + 1 : d1Var.firstVisiblePage;
        } else {
            iS = d1Var.s();
        }
        return d1Var.p(iS);
    }

    private final void o(d0 info) {
        if (this.indexToPrefetch == -1 || info.i().isEmpty()) {
            return;
        }
        if (this.indexToPrefetch != n(this.wasPrefetchingForward, info)) {
            this.indexToPrefetch = -1;
            j.b bVar = this.currentPrefetchHandle;
            if (bVar != null) {
                bVar.cancel();
            }
            this.currentPrefetchHandle = null;
        }
    }

    private final void o0(q0 result) {
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            if (this.prefetchingEnabled) {
                if (result.getBeyondViewportPageCount() >= E()) {
                    return;
                }
                if (Math.abs(this.previousPassDelta) <= 0.5f) {
                    return;
                }
                if (R(this.previousPassDelta)) {
                    U(this.previousPassDelta, result);
                    Unit unit = Unit.INSTANCE;
                }
            }
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int p(int i6) {
        if (E() > 0) {
            return RangesKt.coerceIn(i6, 0, E() - 1);
        }
        return 0;
    }

    @NotNull
    public final b2<Unit> A() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final long getMinScrollOffset() {
        return this.minScrollOffset;
    }

    @NotNull
    public final IntRange C() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    public final float D(int page) {
        boolean z5 = false;
        if (page >= 0 && page <= E()) {
            z5 = true;
        }
        if (!z5) {
            g0.e.a("page " + page + " is not within the range 0 to " + E());
        }
        return (page - s()) - t();
    }

    public abstract int E();

    public final int F() {
        return this.pagerLayoutInfoState.getValue().getPageSize();
    }

    public final int G() {
        return F() + H();
    }

    public final int H() {
        return this.pagerLayoutInfoState.getValue().getPageSpacing();
    }

    @NotNull
    /* JADX INFO: renamed from: I, reason: from getter */
    public final p005k0.s0 getPinnedPages() {
        return this.pinnedPages;
    }

    @NotNull
    public final b2<Unit> J() {
        return this.placementScopeInvalidator;
    }

    public final float K() {
        return Math.min(this.density.T1(h1.l()), F() / 2.0f) / F();
    }

    @NotNull
    /* JADX INFO: renamed from: L, reason: from getter */
    public final j getPrefetchState() {
        return this.prefetchState;
    }

    @Nullable
    public final r0 N() {
        return (r0) this.remeasurement.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: O, reason: from getter */
    public final s0 getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long Q() {
        return ((h2.e) this.upDownDifference.getValue()).getPackedValue();
    }

    public final boolean S() {
        return ((int) Float.intBitsToFloat((int) (Q() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (Q() & 4294967295L))) == 0;
    }

    public final int T(@NotNull h0 itemProvider, int currentPage) {
        return this.scrollPosition.e(itemProvider, currentPage);
    }

    public final void X(int page, float pageOffsetFraction) {
        if (isScrollInProgress()) {
            i.d(this.pagerLayoutInfoState.getValue().getCoroutineScope(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(null), 3, (Object) null);
        }
        m0(page, pageOffsetFraction, false);
    }

    @Nullable
    public final Object a0(int i6, float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objA = z1.a(this, null, new f(f6, i6, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // p001d0.z1
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    public final void f0(@NotNull x3.d dVar) {
        this.density = dVar;
    }

    public final void g0(long j6) {
        this.premeasureConstraints = j6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p001d0.z1
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p001d0.z1
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // p001d0.z1
    public boolean getLastScrolledBackward() {
        return this.isLastScrollBackwardState.getValue().booleanValue();
    }

    @Override // p001d0.z1
    public boolean getLastScrolledForward() {
        return this.isLastScrollForwardState.getValue().booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (p001d0.z1.a(r11, null, r3, r4, 1, null) == r0) goto L40;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(int r12, float r13, @org.jetbrains.annotations.NotNull a0.k<java.lang.Float> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof l0.d1.a
            if (r0 == 0) goto L14
            r0 = r15
            l0.d1$a r0 = (l0.d1.a) r0
            int r1 = r0.f17061t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f17061t = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            l0.d1$a r0 = new l0.d1$a
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r4.f17059r
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.f17061t
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L44
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lbc
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            float r13 = r4.f17057p
            int r12 = r4.f17056o
            java.lang.Object r14 = r4.f17058q
            a0.k r14 = (a0.k) r14
            kotlin.ResultKt.throwOnFailure(r15)
        L42:
            r9 = r14
            goto L6e
        L44:
            kotlin.ResultKt.throwOnFailure(r15)
            int r15 = r11.s()
            if (r12 != r15) goto L56
            float r15 = r11.t()
            int r15 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r15 != 0) goto L56
            goto L5c
        L56:
            int r15 = r11.E()
            if (r15 != 0) goto L5f
        L5c:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L5f:
            r4.f17058q = r14
            r4.f17056o = r12
            r4.f17057p = r13
            r4.f17061t = r3
            java.lang.Object r15 = r11.m(r4)
            if (r15 != r0) goto L42
            goto Lbb
        L6e:
            double r14 = (double) r13
            r5 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r1 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            r5 = 0
            if (r1 > 0) goto L7d
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 > 0) goto L7d
            goto L7e
        L7d:
            r3 = r5
        L7e:
            if (r3 != 0) goto L99
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "pageOffsetFraction "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r15 = " is not within the range -0.5 to 0.5"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            g0.e.a(r14)
        L99:
            int r7 = r11.p(r12)
            int r12 = r11.G()
            float r12 = (float) r12
            float r8 = r13 * r12
            l0.d1$b r3 = new l0.d1$b
            r10 = 0
            r6 = r11
            r5 = r3
            r5.<init>(r7, r8, r9, r10)
            r1 = r6
            r11 = 0
            r4.f17058q = r11
            r4.f17061t = r2
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = p001d0.z1.a(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto Lbc
        Lbb:
            return r0
        Lbc:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p007l0.d1.i(int, float, a0.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p001d0.z1
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final void k(@NotNull q0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        this.prefetchState.j(result.i().size());
        if (!isLookingAhead && this.hasLookaheadOccurred) {
            this.approachLayoutInfo = result;
            return;
        }
        if (isLookingAhead) {
            this.hasLookaheadOccurred = true;
        }
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.j(result.getCurrentPageOffsetFraction());
        } else {
            this.scrollPosition.k(result);
            o(result);
        }
        this.pagerLayoutInfoState.setValue(result);
        e0(result.getCanScrollForward());
        d0(result.m());
        m firstVisiblePage = result.getFirstVisiblePage();
        if (firstVisiblePage != null) {
            this.firstVisiblePage = firstVisiblePage.getIndex();
        }
        this.firstVisiblePageOffset = result.getFirstVisiblePageScrollOffset();
        o0(result);
        this.maxScrollOffset = h1.j(result, E());
        this.minScrollOffset = h1.k(result, E());
    }

    public final void k0(long j6) {
        this.upDownDifference.setValue(h2.e.d(j6));
    }

    public final void m0(int page, float offsetFraction, boolean forceRemeasure) {
        this.scrollPosition.f(page, offsetFraction);
        if (!forceRemeasure) {
            p005k0.n1.d(this.measurementScopeInvalidator);
            return;
        }
        r0 r0VarN = N();
        if (r0VarN != null) {
            r0VarN.h();
        }
    }

    public final void p0(@NotNull q1 q1Var, int i6) {
        h0(p(i6));
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final p005k0.d getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final k getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    public final int s() {
        return this.scrollPosition.b();
    }

    @Override // p001d0.z1
    @Nullable
    public Object scroll(@NotNull r1 r1Var, @NotNull Function2<? super q1, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return Z(this, r1Var, function2, continuation);
    }

    public final float t() {
        return this.scrollPosition.c();
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final x3.d getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final int getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getFirstVisiblePageOffset() {
        return this.firstVisiblePageOffset;
    }

    @NotNull
    /* JADX INFO: renamed from: x, reason: from getter */
    public final m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    @NotNull
    public final d0 y() {
        return this.pagerLayoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final long getMaxScrollOffset() {
        return this.maxScrollOffset;
    }

    public d1(int i6, float f6, @Nullable p005k0.r1 r1Var) {
        double d6 = f6;
        boolean z5 = false;
        if (-0.5d <= d6 && d6 <= 0.5d) {
            z5 = true;
        }
        if (!z5) {
            g0.e.a("currentPageOffsetFraction " + f6 + " is not within the range -0.5 to 0.5");
        }
        this.upDownDifference = q4.d(h2.e.d(h2.e.INSTANCE.c()), null, 2, null);
        t0 t0Var = new t0(i6, f6, this);
        this.scrollPosition = t0Var;
        this.firstVisiblePage = i6;
        this.maxScrollOffset = Long.MAX_VALUE;
        this.scrollableState = p001d0.Function1.b(new Function1() { // from class: l0.z0
            public final Object invoke(Object obj) {
                return Float.valueOf(d1.c0(this.f17294a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = j4.h(h1.m(), j4.j());
        this.density = h1.f17125c;
        this.internalInteractionSource = f0.l.a();
        this.programmaticScrollTargetPage = e4.a(-1);
        this.settledPageState = e4.a(i6);
        this.settledPage = j4.e(j4.q(), new Function0() { // from class: l0.a1
            public final Object invoke() {
                return Integer.valueOf(d1.l0(this.f17020a));
            }
        });
        this.targetPage = j4.e(j4.q(), new Function0() { // from class: l0.b1
            public final Object invoke() {
                return Integer.valueOf(d1.n0(this.f17023a));
            }
        });
        this.prefetchState = new j(r1Var, new Function1() { // from class: l0.c1
            public final Object invoke(Object obj) {
                return d1.W(this.f17028a, (m1) obj);
            }
        });
        this.beyondBoundsInfo = new k();
        this.awaitLayoutModifier = new p005k0.d();
        this.remeasurement = q4.d(null, null, 2, null);
        this.remeasurementModifier = new c();
        this.premeasureConstraints = x3.c.b(0, 0, 0, 0, 15, null);
        this.pinnedPages = new p005k0.s0();
        t0Var.getNearestRangeState();
        this.placementScopeInvalidator = p005k0.n1.c(null, 1, null);
        this.measurementScopeInvalidator = p005k0.n1.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = q4.d(bool, null, 2, null);
        this.canScrollBackward = q4.d(bool, null, 2, null);
        this.isLastScrollForwardState = q4.d(bool, null, 2, null);
        this.isLastScrollBackwardState = q4.d(bool, null, 2, null);
    }

    public /* synthetic */ d1(int i6, float f6, p005k0.r1 r1Var, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i6, (i7 & 2) != 0 ? 0.0f : f6, (i7 & 4) != 0 ? null : r1Var);
    }

    public d1(int i6, float f6) {
        this(i6, f6, null);
    }
}
