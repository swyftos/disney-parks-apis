package p007k0;

import androidx.compose.foundation.lazy.layout.j;
import androidx.compose.foundation.r1;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.runtime.snapshots.g;
import e0.m;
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
import p002c0.j1;
import p002c0.n1;
import p002c0.p1;
import p002c0.y1;
import p006j0.k;
import p006j0.v0;
import p008k1.h3;
import p008k1.m1;
import p008k1.n3;
import p008k1.o1;
import u2.r0;
import u2.s0;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\"\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u000e*\u00020(2\u0006\u0010)\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0018H\u0000¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u000e2\b\b\u0001\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\nJ2\u00103\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u00042\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000401H\u0086@¢\u0006\u0004\b3\u00104JA\u0010<\u001a\u00020\u000e2\u0006\u00106\u001a\u0002052'\u0010;\u001a#\b\u0001\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e08\u0012\u0006\u0012\u0004\u0018\u00010907¢\u0006\u0002\b:H\u0096@¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\rJ)\u0010A\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u00182\b\b\u0002\u0010@\u001a\u00020\u0018H\u0000¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0018H\u0000¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020\u00022\u0006\u0010F\u001a\u00020E2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\bG\u0010HR$\u0010L\u001a\u00020\u00182\u0006\u0010I\u001a\u00020\u00188\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bJ\u0010&\u001a\u0004\bK\u0010DR(\u0010Q\u001a\u0004\u0018\u00010\u00112\b\u0010I\u001a\u0004\u0018\u00010\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR+\u0010Z\u001a\u00020R2\u0006\u0010S\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010c\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR$\u0010f\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bd\u0010`\u001a\u0004\be\u0010bR\"\u0010l\u001a\u00020g8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010W\"\u0004\bk\u0010YR\"\u0010p\u001a\u00020g8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010i\u001a\u0004\bn\u0010W\"\u0004\bo\u0010YR\u0016\u0010r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010qR\u0016\u0010t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0014\u0010v\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010uR$\u0010y\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bw\u0010`\u001a\u0004\bx\u0010bR\u0016\u0010z\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010`R\"\u0010~\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b{\u0010D\"\u0004\b|\u0010}R\u0016\u0010\u007f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010`R\u001b\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010\u0081\u0001R\u0018\u0010\u0084\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010&R\u001f\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010UR*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R1\u0010\u009a\u0001\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010b\"\u0006\b\u0098\u0001\u0010\u0099\u0001R0\u0010\u009d\u0001\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\ba\u0010\u0096\u0001\u001a\u0005\b\u009b\u0001\u0010b\"\u0006\b\u009c\u0001\u0010\u0099\u0001R\u001e\u0010 \u0001\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\be\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010bR\u001e\u0010)\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u009e\u0001\u001a\u0005\b¡\u0001\u0010bR \u0010§\u0001\u001a\u00030¢\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001f\u0010«\u0001\u001a\u00030¨\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bj\u0010©\u0001\u001a\u0006\b\u0086\u0001\u0010ª\u0001R \u0010°\u0001\u001a\u00030¬\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b\u0083\u0001\u0010¯\u0001R6\u0010¶\u0001\u001a\u0005\u0018\u00010±\u00012\t\u0010S\u001a\u0005\u0018\u00010±\u00018@@BX\u0080\u008e\u0002¢\u0006\u0016\n\u0004\bn\u0010U\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R \u0010¼\u0001\u001a\u00030·\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R'\u0010Á\u0001\u001a\u00030½\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010i\u001a\u0005\b¿\u0001\u0010W\"\u0005\bÀ\u0001\u0010YR \u0010Ç\u0001\u001a\u00030Â\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u001d\u0010Ê\u0001\u001a\u00030È\u00018\u0000X\u0080\u0004¢\u0006\r\n\u0004\bq\u0010U\u001a\u0005\b`\u0010É\u0001R\u001f\u0010Ì\u0001\u001a\u00030È\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bË\u0001\u0010U\u001a\u0006\b\u00ad\u0001\u0010É\u0001R/\u0010Ï\u0001\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÅ\u0001\u0010U\u001a\u0005\bÍ\u0001\u0010D\"\u0005\bÎ\u0001\u0010}R.\u0010Ò\u0001\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0014\n\u0004\b`\u0010U\u001a\u0005\bÐ\u0001\u0010D\"\u0005\bÑ\u0001\u0010}R\u001c\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010UR\u001d\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010UR\u0016\u0010Õ\u0001\u001a\u00020\u00028&X¦\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010bR\u0014\u0010×\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b£\u0001\u0010Ö\u0001R\u0016\u0010Ø\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010bR\u0016\u0010Ù\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010bR\u0015\u0010Ú\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010bR\u0016\u0010Ü\u0001\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bi\u0010Û\u0001R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010bR\u0013\u0010\u0005\u001a\u00020\u00048F¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010Û\u0001R!\u0010á\u0001\u001a\u00030Ý\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010Þ\u0001*\u0006\bß\u0001\u0010à\u0001R\u0016\u0010â\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010DR\u0016\u0010ä\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bã\u0001\u0010DR\u0016\u0010æ\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0001\u0010D¨\u0006ç\u0001"}, d2 = {"Lk0/d1;", "Lc0/y1;", "", "currentPage", "", "currentPageOffsetFraction", "Lj0/r1;", "prefetchScheduler", "<init>", "(IFLj0/r1;)V", "(IF)V", "delta", "U", "(F)F", "", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk0/q0;", "result", "n0", "(Lk0/q0;)V", "p", "(I)I", "scrollDelta", "", "Q", "(F)Z", "Lk0/d0;", "info", "T", "(FLk0/d0;)V", "o", "(Lk0/d0;)V", "forward", "n", "(ZLk0/d0;)I", "page", "pageOffsetFraction", "Z", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc0/p1;", "targetPage", "o0", "(Lc0/p1;I)V", "offsetFraction", "forceRemeasure", "l0", "(IFZ)V", "W", "Lz/k;", "animationSpec", "i", "(IFLz/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "isLookingAhead", "visibleItemsStayedTheSame", "k", "(Lk0/q0;ZZ)V", "R", "()Z", "Lk0/h0;", "itemProvider", "S", "(Lk0/h0;I)I", "value", "a", "getHasLookaheadOccurred$foundation_release", "hasLookaheadOccurred", "b", "Lk0/q0;", "getApproachLayoutInfo$foundation_release", "()Lk0/q0;", "approachLayoutInfo", "Le2/e;", "<set-?>", "c", "Lk1/o1;", "P", "()J", "j0", "(J)V", "upDownDifference", "Lk0/t0;", "d", "Lk0/t0;", "scrollPosition", "e", "I", "v", "()I", "firstVisiblePage", "f", "w", "firstVisiblePageOffset", "", "g", "J", "z", "setMaxScrollOffset$foundation_release", "maxScrollOffset", "h", "B", "setMinScrollOffset$foundation_release", "minScrollOffset", "F", "accumulator", "j", "previousPassDelta", "Lc0/y1;", "scrollableState", "l", "getLayoutWithMeasurement$foundation_release", "layoutWithMeasurement", "layoutWithoutMeasurement", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/j$b;", "Landroidx/compose/foundation/lazy/layout/j$b;", "currentPrefetchHandle", "q", "wasPrefetchingForward", "Lk1/o1;", "r", "pagerLayoutInfoState", "Lu3/d;", "s", "Lu3/d;", "u", "()Lu3/d;", "e0", "(Lu3/d;)V", "density", "Le0/m;", "t", "Le0/m;", "x", "()Le0/m;", "internalInteractionSource", "Lk1/m1;", "L", "g0", "(I)V", "programmaticScrollTargetPage", "O", "i0", "settledPageState", "Lk1/n3;", "getSettledPage", "settledPage", "getTargetPage", "Landroidx/compose/foundation/lazy/layout/j;", "y", "Landroidx/compose/foundation/lazy/layout/j;", "K", "()Landroidx/compose/foundation/lazy/layout/j;", "prefetchState", "Lj0/k;", "Lj0/k;", "()Lj0/k;", "beyondBoundsInfo", "Lj0/d;", "A", "Lj0/d;", "()Lj0/d;", "awaitLayoutModifier", "Lu2/r0;", "M", "()Lu2/r0;", "h0", "(Lu2/r0;)V", "remeasurement", "Lu2/s0;", "C", "Lu2/s0;", "N", "()Lu2/s0;", "remeasurementModifier", "Lu3/b;", "D", "getPremeasureConstraints-msEJaDk$foundation_release", "f0", "premeasureConstraints", "Lj0/s0;", "E", "Lj0/s0;", "H", "()Lj0/s0;", "pinnedPages", "Lj0/n1;", "()Lk1/o1;", "placementScopeInvalidator", "G", "measurementScopeInvalidator", "getCanScrollForward", "d0", "canScrollForward", "getCanScrollBackward", "c0", "canScrollBackward", "isLastScrollForwardState", "isLastScrollBackwardState", "pageCount", "()Lk0/d0;", "layoutInfo", "pageSpacing", "pageSize", "pageSizeWithSpacing", "()F", "positionThresholdFraction", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Lk0/d1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,999:1\n97#2,4:1000\n97#2,4:1031\n97#2,4:1072\n85#3:1004\n117#3,2:1005\n85#3:1025\n85#3:1026\n85#3:1027\n117#3,2:1028\n85#3:1030\n85#3:1035\n117#3,2:1036\n85#3:1038\n117#3,2:1039\n902#4,4:1007\n902#4,4:1011\n902#4,4:1015\n902#4,4:1041\n902#4,4:1045\n902#4,4:1050\n78#5:1019\n111#5,2:1020\n78#5:1022\n111#5,2:1023\n1#6:1049\n604#7,7:1054\n604#7,7:1076\n604#7,7:1083\n69#8:1061\n65#8:1064\n65#8:1067\n69#8:1070\n70#9:1062\n60#9:1065\n60#9:1068\n70#9:1071\n22#10:1063\n22#10:1066\n22#10:1069\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n*L\n180#1:1000,4\n613#1:1031,4\n834#1:1072,4\n187#1:1004\n187#1:1005,2\n400#1:1025\n418#1:1026\n473#1:1027\n473#1:1028,2\n490#1:1030\n654#1:1035\n654#1:1036,2\n657#1:1038\n657#1:1039,2\n221#1:1007,4\n278#1:1011,4\n288#1:1015,4\n682#1:1041,4\n686#1:1045,4\n704#1:1050,4\n386#1:1019\n386#1:1020,2\n388#1:1022\n388#1:1023,2\n711#1:1054,7\n847#1:1076,7\n458#1:1083,7\n731#1:1061\n733#1:1064\n737#1:1067\n737#1:1070\n731#1:1062\n733#1:1065\n737#1:1068\n737#1:1071\n731#1:1063\n733#1:1066\n737#1:1069\n*E\n"})
public abstract class d1 implements y1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final p006j0.d awaitLayoutModifier;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final o1 remeasurement;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final s0 remeasurementModifier;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private long premeasureConstraints;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final p006j0.s0 pinnedPages;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final o1<Unit> placementScopeInvalidator;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final o1<Unit> measurementScopeInvalidator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final o1 canScrollForward;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final o1 canScrollBackward;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final o1<Boolean> isLastScrollForwardState;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final o1<Boolean> isLastScrollBackwardState;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private q0 approachLayoutInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o1 upDownDifference;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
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
    private final y1 scrollableState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int layoutWithMeasurement;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int layoutWithoutMeasurement;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int indexToPrefetch;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private j.b currentPrefetchHandle;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean wasPrefetchingForward;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private o1<q0> pagerLayoutInfoState;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private u3.d density;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final m internalInteractionSource;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final m1 programmaticScrollTargetPage;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final m1 settledPageState;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final n3 settledPage;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final n3 targetPage;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final j prefetchState;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final k beyondBoundsInfo;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0}, l = {612, 619}, m = "animateScrollToPage", n = {"animationSpec", "page", "pageOffsetFraction"}, s = {"L$0", "I$0", "F$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f18775j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f18776k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f18777l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f18778m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f18780o;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18778m = obj;
            this.f18780o |= Integer.MIN_VALUE;
            return d1.this.i(0, 0.0f, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", i = {}, l = {621}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f18781j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f18782k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f18784m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f18785n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z.k<Float> f18786o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i6, float f6, z.k<Float> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f18784m = i6;
            this.f18785n = f6;
            this.f18786o = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(d1 d1Var, p1 p1Var, int i6) {
            d1Var.o0(p1Var, i6);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = d1.this.new b(this.f18784m, this.f18785n, this.f18786o, continuation);
            bVar.f18782k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f18781j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                v0 v0VarA = v0.a(d1.this, (p1) this.f18782k);
                int i7 = this.f18784m;
                float f6 = this.f18785n;
                z.k<Float> kVar = this.f18786o;
                final d1 d1Var = d1.this;
                Function2 function2 = new Function2() { // from class: k0.e1
                    public final Object invoke(Object obj2, Object obj3) {
                        return d1.b.d(d1Var, (p1) obj2, ((Integer) obj3).intValue());
                    }
                };
                this.f18781j = 1;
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"k0/d1$c", "Lu2/s0;", "Lu2/r0;", "remeasurement", "", "f", "(Lu2/r0;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements s0 {
        c() {
        }

        @Override // u2.s0
        public void f(r0 remeasurement) {
            d1.this.h0(remeasurement);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", f = "PagerState.kt", i = {}, l = {583}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f18788j;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d1.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f18788j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d1 d1Var = d1.this;
                this.f18788j = 1;
                if (n1.c(d1Var, null, this, 1, null) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f18790j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f18791k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f18792l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f18793m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f18795o;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18793m = obj;
            this.f18795o |= Integer.MIN_VALUE;
            return d1.Y(d1.this, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", i = {}, l = {509}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n+ 2 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,999:1\n902#2,4:1000\n97#3,4:1004\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n*L\n508#1:1000,4\n510#1:1004,4\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f18796j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f18798l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f18799m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f6, int i6, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f18798l = f6;
            this.f18799m = i6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d1.this.new f(this.f18798l, this.f18799m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f18796j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d1 d1Var = d1.this;
                this.f18796j = 1;
                if (d1Var.m(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            float f6 = this.f18798l;
            double d7 = f6;
            boolean z6 = false;
            if (-0.5d <= d7 && d7 <= 0.5d) {
                z6 = true;
            }
            if (!z6) {
                f0.e.a("pageOffsetFraction " + f6 + " is not within the range -0.5 to 0.5");
            }
            d1.this.l0(d1.this.p(this.f18799m), this.f18798l, true);
            return Unit.INSTANCE;
        }
    }

    public d1() {
        this(0, 0.0f, null, 7, null);
    }

    private final int L() {
        return this.programmaticScrollTargetPage.c();
    }

    private final int O() {
        return this.settledPageState.c();
    }

    private final boolean Q(float scrollDelta) {
        if (y().getOrientation() == j1.Vertical) {
            if (Math.signum(scrollDelta) == Math.signum(-Float.intBitsToFloat((int) (P() & 4294967295L)))) {
                return true;
            }
        } else if (Math.signum(scrollDelta) == Math.signum(-Float.intBitsToFloat((int) (P() >> 32)))) {
            return true;
        }
        return R();
    }

    private final void T(float delta, d0 info) {
        j.b bVar;
        j.b bVar2;
        j.b bVar3;
        if (this.prefetchingEnabled && !info.i().isEmpty()) {
            boolean z6 = delta > 0.0f;
            int iN = n(z6, info);
            if (iN < 0 || iN >= D()) {
                return;
            }
            if (iN != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z6 && (bVar3 = this.currentPrefetchHandle) != null) {
                    bVar3.cancel();
                }
                this.wasPrefetchingForward = z6;
                this.indexToPrefetch = iN;
                this.currentPrefetchHandle = j.h(this.prefetchState, iN, this.premeasureConstraints, null, 4, null);
            }
            if (z6) {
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

    private final float U(float delta) {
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
        boolean z6 = j6 != jCoerceIn;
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
            p006j0.n1.d(this.placementScopeInvalidator);
            this.layoutWithoutMeasurement++;
        } else {
            this.scrollPosition.a(i6);
            r0 r0VarM = M();
            if (r0VarM != null) {
                r0VarM.g();
            }
            this.layoutWithMeasurement++;
        }
        return (z6 ? Long.valueOf(j7) : Float.valueOf(delta)).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(d1 d1Var, p006j0.m1 m1Var) {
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

    public static /* synthetic */ void X(d1 d1Var, int i6, float f6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if ((i7 & 2) != 0) {
            f6 = 0.0f;
        }
        d1Var.W(i6, f6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r8.scroll(r6, r7, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object Y(d1 d1Var, r1 r1Var, Function2<? super p1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i6 = eVar.f18795o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                eVar.f18795o = i6 - Integer.MIN_VALUE;
            } else {
                eVar = d1Var.new e(continuation);
            }
        } else {
            eVar = d1Var.new e(continuation);
        }
        Object obj = eVar.f18793m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f18795o;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            eVar.f18790j = d1Var;
            eVar.f18791k = r1Var;
            eVar.f18792l = function2;
            eVar.f18795o = 1;
            if (d1Var.m(eVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            function2 = (Function2) eVar.f18792l;
            r1Var = (r1) eVar.f18791k;
            d1Var = (d1) eVar.f18790j;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d1Var = (d1) eVar.f18790j;
            ResultKt.throwOnFailure(obj);
        }
        d1Var.g0(-1);
        return Unit.INSTANCE;
        if (!d1Var.isScrollInProgress()) {
            d1Var.i0(d1Var.s());
        }
        y1 y1Var = d1Var.scrollableState;
        eVar.f18790j = d1Var;
        eVar.f18791k = null;
        eVar.f18792l = null;
        eVar.f18795o = 2;
    }

    public static /* synthetic */ Object a0(d1 d1Var, int i6, float f6, Continuation continuation, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i7 & 2) != 0) {
            f6 = 0.0f;
        }
        return d1Var.Z(i6, f6, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b0(d1 d1Var, float f6) {
        return d1Var.U(f6);
    }

    private final void c0(boolean z6) {
        this.canScrollBackward.setValue(Boolean.valueOf(z6));
    }

    private final void d0(boolean z6) {
        this.canScrollForward.setValue(Boolean.valueOf(z6));
    }

    private final void g0(int i6) {
        this.programmaticScrollTargetPage.g(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(r0 r0Var) {
        this.remeasurement.setValue(r0Var);
    }

    private final void i0(int i6) {
        this.settledPageState.g(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object j(d1 d1Var, int i6, float f6, z.k kVar, Continuation continuation, int i7, Object obj) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k0(d1 d1Var) {
        return d1Var.isScrollInProgress() ? d1Var.O() : d1Var.s();
    }

    public static /* synthetic */ void l(d1 d1Var, q0 q0Var, boolean z6, boolean z7, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i6 & 4) != 0) {
            z7 = false;
        }
        d1Var.k(q0Var, z6, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m(Continuation<? super Unit> continuation) throws Throwable {
        Object objG = this.awaitLayoutModifier.g(continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m0(d1 d1Var) {
        int iS;
        if (!d1Var.isScrollInProgress()) {
            iS = d1Var.s();
        } else if (d1Var.L() != -1) {
            iS = d1Var.L();
        } else if (Math.abs(d1Var.t()) >= Math.abs(d1Var.J())) {
            iS = d1Var.getLastScrolledForward() ? d1Var.firstVisiblePage + 1 : d1Var.firstVisiblePage;
        } else {
            iS = d1Var.s();
        }
        return d1Var.p(iS);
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

    private final void n0(q0 result) {
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            if (this.prefetchingEnabled) {
                if (result.getBeyondViewportPageCount() >= D()) {
                    return;
                }
                if (Math.abs(this.previousPassDelta) <= 0.5f) {
                    return;
                }
                if (Q(this.previousPassDelta)) {
                    T(this.previousPassDelta, result);
                    Unit unit = Unit.INSTANCE;
                }
            }
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    public final int p(int i6) {
        if (D() > 0) {
            return RangesKt.coerceIn(i6, 0, D() - 1);
        }
        return 0;
    }

    public final o1<Unit> A() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final long getMinScrollOffset() {
        return this.minScrollOffset;
    }

    public final IntRange C() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    public abstract int D();

    public final int E() {
        return this.pagerLayoutInfoState.getValue().getPageSize();
    }

    public final int F() {
        return E() + G();
    }

    public final int G() {
        return this.pagerLayoutInfoState.getValue().getPageSpacing();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final p006j0.s0 getPinnedPages() {
        return this.pinnedPages;
    }

    public final o1<Unit> I() {
        return this.placementScopeInvalidator;
    }

    public final float J() {
        return Math.min(this.density.V1(h1.l()), E() / 2.0f) / E();
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final j getPrefetchState() {
        return this.prefetchState;
    }

    public final r0 M() {
        return (r0) this.remeasurement.getValue();
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final s0 getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long P() {
        return ((e2.e) this.upDownDifference.getValue()).getPackedValue();
    }

    public final boolean R() {
        return ((int) Float.intBitsToFloat((int) (P() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (P() & 4294967295L))) == 0;
    }

    public final int S(h0 itemProvider, int currentPage) {
        return this.scrollPosition.e(itemProvider, currentPage);
    }

    public final void W(int page, float pageOffsetFraction) {
        if (isScrollInProgress()) {
            i.d(this.pagerLayoutInfoState.getValue().getCoroutineScope(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(null), 3, (Object) null);
        }
        l0(page, pageOffsetFraction, false);
    }

    public final Object Z(int i6, float f6, Continuation<? super Unit> continuation) {
        Object objA = y1.a(this, null, new f(f6, i6, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // p002c0.y1
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    public final void e0(u3.d dVar) {
        this.density = dVar;
    }

    public final void f0(long j6) {
        this.premeasureConstraints = j6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p002c0.y1
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p002c0.y1
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // p002c0.y1
    public boolean getLastScrolledBackward() {
        return this.isLastScrollBackwardState.getValue().booleanValue();
    }

    @Override // p002c0.y1
    public boolean getLastScrolledForward() {
        return this.isLastScrollForwardState.getValue().booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (p002c0.y1.a(r11, null, r3, r4, 1, null) == r0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i6, float f6, z.k<Float> kVar, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i7 = aVar.f18780o;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                aVar.f18780o = i7 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f18778m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = aVar2.f18780o;
        if (i8 != 0) {
            if (i8 == 1) {
                f6 = aVar2.f18776k;
                i6 = aVar2.f18775j;
                kVar = (z.k) aVar2.f18777l;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if ((i6 == s() && t() == f6) || D() == 0) {
            return Unit.INSTANCE;
        }
        aVar2.f18777l = kVar;
        aVar2.f18775j = i6;
        aVar2.f18776k = f6;
        aVar2.f18780o = 1;
        if (m(aVar2) != coroutine_suspended) {
        }
        return coroutine_suspended;
        z.k<Float> kVar2 = kVar;
        double d7 = f6;
        if (!(-0.5d <= d7 && d7 <= 0.5d)) {
            f0.e.a("pageOffsetFraction " + f6 + " is not within the range -0.5 to 0.5");
        }
        b bVar = new b(p(i6), f6 * F(), kVar2, null);
        aVar2.f18777l = null;
        aVar2.f18780o = 2;
    }

    @Override // p002c0.y1
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final void j0(long j6) {
        this.upDownDifference.setValue(e2.e.d(j6));
    }

    public final void k(q0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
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
        d0(result.getCanScrollForward());
        c0(result.m());
        m firstVisiblePage = result.getFirstVisiblePage();
        if (firstVisiblePage != null) {
            this.firstVisiblePage = firstVisiblePage.getIndex();
        }
        this.firstVisiblePageOffset = result.getFirstVisiblePageScrollOffset();
        n0(result);
        this.maxScrollOffset = h1.j(result, D());
        this.minScrollOffset = h1.k(result, D());
    }

    public final void l0(int page, float offsetFraction, boolean forceRemeasure) {
        this.scrollPosition.f(page, offsetFraction);
        if (!forceRemeasure) {
            p006j0.n1.d(this.measurementScopeInvalidator);
            return;
        }
        r0 r0VarM = M();
        if (r0VarM != null) {
            r0VarM.g();
        }
    }

    public final void o0(p1 p1Var, int i6) {
        g0(p(i6));
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final p006j0.d getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final k getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    public final int s() {
        return this.scrollPosition.b();
    }

    @Override // p002c0.y1
    public Object scroll(r1 r1Var, Function2<? super p1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        return Y(this, r1Var, function2, continuation);
    }

    public final float t() {
        return this.scrollPosition.c();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final u3.d getDensity() {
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

    /* JADX INFO: renamed from: x, reason: from getter */
    public final m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final d0 y() {
        return this.pagerLayoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final long getMaxScrollOffset() {
        return this.maxScrollOffset;
    }

    public d1(int i6, float f6, p006j0.r1 r1Var) {
        double d7 = f6;
        boolean z6 = false;
        if (-0.5d <= d7 && d7 <= 0.5d) {
            z6 = true;
        }
        if (!z6) {
            f0.e.a("currentPageOffsetFraction " + f6 + " is not within the range -0.5 to 0.5");
        }
        this.upDownDifference = k0.d(e2.e.d(e2.e.INSTANCE.c()), null, 2, null);
        t0 t0Var = new t0(i6, f6, this);
        this.scrollPosition = t0Var;
        this.firstVisiblePage = i6;
        this.maxScrollOffset = Long.MAX_VALUE;
        this.scrollableState = p002c0.Function1.b(new Function1() { // from class: k0.z0
            public final Object invoke(Object obj) {
                return Float.valueOf(d1.b0(this.f19013a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = d0.h(h1.m(), d0.j());
        this.density = h1.f18844c;
        this.internalInteractionSource = e0.l.a();
        this.programmaticScrollTargetPage = h3.a(-1);
        this.settledPageState = h3.a(i6);
        this.settledPage = d0.d(d0.q(), new Function0() { // from class: k0.a1
            public final Object invoke() {
                return Integer.valueOf(d1.k0(this.f18739a));
            }
        });
        this.targetPage = d0.d(d0.q(), new Function0() { // from class: k0.b1
            public final Object invoke() {
                return Integer.valueOf(d1.m0(this.f18742a));
            }
        });
        this.prefetchState = new j(r1Var, new Function1() { // from class: k0.c1
            public final Object invoke(Object obj) {
                return d1.V(this.f18747a, (p006j0.m1) obj);
            }
        });
        this.beyondBoundsInfo = new k();
        this.awaitLayoutModifier = new p006j0.d();
        this.remeasurement = k0.d(null, null, 2, null);
        this.remeasurementModifier = new c();
        this.premeasureConstraints = u3.c.b(0, 0, 0, 0, 15, null);
        this.pinnedPages = new p006j0.s0();
        t0Var.getNearestRangeState();
        this.placementScopeInvalidator = p006j0.n1.c(null, 1, null);
        this.measurementScopeInvalidator = p006j0.n1.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = k0.d(bool, null, 2, null);
        this.canScrollBackward = k0.d(bool, null, 2, null);
        this.isLastScrollForwardState = k0.d(bool, null, 2, null);
        this.isLastScrollBackwardState = k0.d(bool, null, 2, null);
    }

    public /* synthetic */ d1(int i6, float f6, p006j0.r1 r1Var, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i6, (i7 & 2) != 0 ? 0.0f : f6, (i7 & 4) != 0 ? null : r1Var);
    }

    public d1(int i6, float f6) {
        this(i6, f6, null);
    }
}
