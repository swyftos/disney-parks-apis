package w2;

import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Î\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJD\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014¢\u0006\u0002\b\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u000bJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u000bJ\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&H\u0016¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0014H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u000bJ\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u000bJ\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u000bJ\u0017\u00103\u001a\u00020\u00012\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\"2\u0006\u00102\u001a\u000201¢\u0006\u0004\b7\u00108J:\u00109\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014¢\u0006\u0002\b\u0016H\u0014¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010%J\u0018\u0010@\u001a\u00020(2\u0006\u0010?\u001a\u00020'H\u0096\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020(2\u0006\u0010B\u001a\u00020(H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020(2\u0006\u0010B\u001a\u00020(H\u0016¢\u0006\u0004\bE\u0010DJ\u0017\u0010G\u001a\u00020(2\u0006\u0010F\u001a\u00020(H\u0016¢\u0006\u0004\bG\u0010DJ\u0017\u0010H\u001a\u00020(2\u0006\u0010F\u001a\u00020(H\u0016¢\u0006\u0004\bH\u0010DJ\u0015\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020\"¢\u0006\u0004\bJ\u0010%J\r\u0010K\u001a\u00020\t¢\u0006\u0004\bK\u0010\u000bJ\r\u0010L\u001a\u00020\"¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\tH\u0000¢\u0006\u0004\bN\u0010\u000bJ\r\u0010O\u001a\u00020\t¢\u0006\u0004\bO\u0010\u000bJ\r\u0010P\u001a\u00020\t¢\u0006\u0004\bP\u0010\u000bJ\r\u0010Q\u001a\u00020\t¢\u0006\u0004\bQ\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010!R\u0016\u0010X\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010^\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010W\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010!R\"\u0010l\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010!\u001a\u0004\bj\u0010M\"\u0004\bk\u0010%R\u0016\u0010n\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010!R\u0018\u0010q\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010>R\u0016\u0010v\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR)\u0010y\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014¢\u0006\u0002\b\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001f\u0010\u0085\u0001\u001a\u00030\u0081\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\bw\u0010\u0084\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008d\u0001\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010!\u001a\u0005\b\u008b\u0001\u0010M\"\u0005\b\u008c\u0001\u0010%R(\u0010\u0091\u0001\u001a\u00020\"2\u0007\u0010\u008e\u0001\u001a\u00020\"8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010!\u001a\u0005\b\u0090\u0001\u0010MR\u0018\u0010\u0093\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010!R0\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0094\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R&\u0010\u009b\u0001\u001a\u00020\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010!\u001a\u0005\b\u009b\u0001\u0010M\"\u0005\b\u009c\u0001\u0010%R\u0018\u0010\u009e\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010!R(\u0010¡\u0001\u001a\u00020\"2\u0007\u0010\u008e\u0001\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b\u009f\u0001\u0010M\"\u0005\b \u0001\u0010%R(\u0010¤\u0001\u001a\u00020\"2\u0007\u0010\u008e\u0001\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b¢\u0001\u0010M\"\u0005\b£\u0001\u0010%R(\u0010§\u0001\u001a\u00020\"2\u0007\u0010\u008e\u0001\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b¥\u0001\u0010M\"\u0005\b¦\u0001\u0010%R\u0017\u0010ª\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010®\u0001\u001a\u00030«\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R,\u0010´\u0001\u001a\u00030¯\u00012\b\u0010\u008e\u0001\u001a\u00030¯\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R\u0016\u0010¶\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010MR\u0018\u0010º\u0001\u001a\u00030·\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0016\u0010½\u0001\u001a\u0004\u0018\u0001018F¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0016\u0010¾\u0001\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010MR\u0018\u0010À\u0001\u001a\u00030«\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u00ad\u0001R\u0013\u0010Â\u0001\u001a\u00020\"8F¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010MR\u001e\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ã\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010É\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0016\u0010Ë\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010[R\u0016\u0010Í\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u0010[¨\u0006Ï\u0001"}, d2 = {"Lw2/u0;", "Landroidx/compose/ui/layout/v;", "Lu2/c0;", "Lw2/b;", "Lw2/a1;", "Lw2/o0;", "layoutNodeLayoutDelegate", "<init>", "(Lw2/o0;)V", "", "j1", "()V", "Lw2/j0;", "node", "y2", "(Lw2/j0;)V", "Lu3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Lh2/c;", "layer", "n2", "(JFLkotlin/jvm/functions/Function1;Lh2/c;)V", "j2", "m1", "d2", "i2", "U1", "Z", "", "inLookahead", "W1", "(Z)V", "", "Lu2/a;", "", "C", "()Ljava/util/Map;", "block", "p0", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "R", "e2", "Lu3/b;", "constraints", "n0", "(J)Landroidx/compose/ui/layout/v;", "m2", "(J)V", "o2", "(J)Z", "T0", "(JFLkotlin/jvm/functions/Function1;)V", "S0", "(JFLh2/c;)V", "newMFR", "J", "alignmentLine", "o0", "(Lu2/a;)I", "height", "k0", "(I)I", "m0", "width", "a0", "S", "forceRequest", "N1", "Q1", "z2", "()Z", "l2", "p2", "k2", "h2", "f", "Lw2/o0;", "g", "relayoutWithoutParentInProgress", "h", "I", "previousPlaceOrder", "i", "getPlaceOrder$ui_release", "()I", "w2", "(I)V", "placeOrder", "Lw2/j0$g;", "j", "Lw2/j0$g;", "H1", "()Lw2/j0$g;", "v2", "(Lw2/j0$g;)V", "measuredByParent", "k", "duringAlignmentLinesQuery", "l", "M1", "setPlacedOnce$ui_release", "placedOnce", "m", "measuredOnce", "n", "Lu3/b;", "lookaheadConstraints", "o", "lastPosition", "p", "F", "lastZIndex", "q", "Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "r", "Lh2/c;", "lastExplicitLayer", "Lw2/u0$a;", "s", "Lw2/u0$a;", "_placedState", "Lw2/a;", "t", "Lw2/a;", "()Lw2/a;", "alignmentLines", "Lm1/c;", "u", "Lm1/c;", "_childDelegates", "v", "getChildDelegatesDirty$ui_release", "q2", "childDelegatesDirty", "value", "w", "y1", "layingOutChildren", "x", "parentDataDirty", "", "y", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "parentData", "z", "isPlacedUnderMotionFrameOfReference", "x2", "A", "onNodePlacedCalled", "getMeasurePending", "u2", "measurePending", "z1", "r2", "layoutPending", "B1", "s2", "layoutPendingForAlignment", "I0", "()Lw2/j0;", "layoutNode", "Lw2/f1;", "K1", "()Lw2/f1;", "outerCoordinator", "Lw2/j0$e;", "C1", "()Lw2/j0$e;", "t2", "(Lw2/j0$e;)V", "layoutState", "v1", "detachedFromParentLookaheadPlacement", "Lw2/w0;", "G1", "()Lw2/w0;", "measurePassDelegate", "x1", "()Lu3/b;", "lastConstraints", "isPlaced", "g0", "innerCoordinator", "I1", "needsToBePlacedInApproach", "", "s1", "()Ljava/util/List;", "childDelegates", "V", "()Lw2/b;", "parentAlignmentLinesOwner", "K0", "measuredWidth", "D0", "measuredHeight", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,858:1\n211#1:888\n211#1:898\n211#1:964\n1085#2,2:859\n391#3:861\n392#3,6:868\n398#3,2:877\n210#4:862\n207#4:879\n207#4:889\n207#4:899\n207#4:908\n207#4:917\n207#4:965\n207#4:974\n207#4:983\n436#5,5:863\n441#5,3:874\n424#5,8:880\n424#5,8:890\n424#5,8:900\n424#5,8:909\n424#5,8:918\n424#5,8:966\n424#5,8:975\n424#5,8:984\n57#6,4:926\n103#6,4:932\n57#6,4:938\n103#6,4:953\n57#6,4:960\n57#6,4:992\n1573#7,2:930\n1575#7,3:948\n1573#7,2:951\n1575#7,3:957\n30#8:936\n30#8:942\n80#9:937\n80#9:943\n85#9:945\n90#9:947\n54#10:944\n59#10:946\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n*L\n277#1:888\n316#1:898\n744#1:964\n160#1:859,2\n200#1:861\n200#1:868,6\n200#1:877,2\n200#1:862\n211#1:879\n277#1:889\n316#1:899\n343#1:908\n367#1:917\n744#1:965\n777#1:974\n812#1:983\n200#1:863,5\n200#1:874,3\n211#1:880,8\n277#1:890,8\n316#1:900,8\n343#1:909,8\n367#1:918,8\n744#1:966,8\n777#1:975,8\n812#1:984,8\n407#1:926,4\n456#1:932,4\n477#1:938,4\n535#1:953,4\n725#1:960,4\n831#1:992,4\n455#1:930,2\n455#1:948,3\n530#1:951,2\n530#1:957,3\n474#1:936\n482#1:942\n474#1:937\n482#1:943\n484#1:945\n485#1:947\n484#1:944\n485#1:946\n*E\n"})
public final class u0 extends androidx.compose.ui.layout.v implements u2.c0, w2.b, a1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean onNodePlacedCalled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o0 layoutNodeLayoutDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean relayoutWithoutParentInProgress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean duringAlignmentLinesQuery;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean placedOnce;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean measuredOnce;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private u3.b lookaheadConstraints;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float lastZIndex;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Function1<? super androidx.compose.ui.graphics.x0, Unit> lastLayerBlock;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private h2.c lastExplicitLayer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean layingOutChildren;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int previousPlaceOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int placeOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private j0.g measuredByParent = j0.g.NotUsed;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long lastPosition = u3.n.INSTANCE.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private a _placedState = a.IsNotPlaced;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final w2.a alignmentLines = new r0(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final m1.c<u0> _childDelegates = new m1.c<>(new u0[16], 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean childDelegatesDirty = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean parentDataDirty = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Object parentData = G1().getParentData();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lw2/u0$a;", "", "<init>", "(Ljava/lang/String;I)V", "IsPlacedInLookahead", "IsPlacedInApproach", "IsNotPlaced", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum a {
        IsPlacedInLookahead,
        IsPlacedInApproach,
        IsNotPlaced;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f22666b;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j0.e.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22665a = iArr;
            int[] iArr2 = new int[j0.g.values().length];
            try {
                iArr2[j0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[j0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f22666b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildren$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,858:1\n35#2,5:859\n35#2,5:864\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildren$1\n*L\n240#1:859,5\n246#1:864,5\n*E\n"})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t0 f22668b;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/b;", "child", "", "a", "(Lw2/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<w2.b, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f22669a = new a();

            a() {
                super(1);
            }

            public final void a(w2.b bVar) {
                bVar.getAlignmentLines().t(false);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((w2.b) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/b;", "child", "", "a", "(Lw2/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function1<w2.b, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f22670a = new b();

            b() {
                super(1);
            }

            public final void a(w2.b bVar) {
                bVar.getAlignmentLines().q(bVar.getAlignmentLines().getUsedDuringParentLayout());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((w2.b) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(t0 t0Var) {
            super(0);
            this.f22668b = t0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m78invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m78invoke() {
            u0.this.m1();
            u0.this.p0(a.f22669a);
            t0 lookaheadDelegate = u0.this.g0().getLookaheadDelegate();
            if (lookaheadDelegate != null) {
                boolean isPlacingForAlignment = lookaheadDelegate.getIsPlacingForAlignment();
                List<j0> listQ = u0.this.I0().Q();
                int size = listQ.size();
                for (int i6 = 0; i6 < size; i6++) {
                    t0 lookaheadDelegate2 = listQ.get(i6).w0().getLookaheadDelegate();
                    if (lookaheadDelegate2 != null) {
                        lookaheadDelegate2.i2(isPlacingForAlignment);
                    }
                }
            }
            this.f22668b.B1().s();
            t0 lookaheadDelegate3 = u0.this.g0().getLookaheadDelegate();
            if (lookaheadDelegate3 != null) {
                lookaheadDelegate3.getIsPlacingForAlignment();
                List<j0> listQ2 = u0.this.I0().Q();
                int size2 = listQ2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    t0 lookaheadDelegate4 = listQ2.get(i7).w0().getLookaheadDelegate();
                    if (lookaheadDelegate4 != null) {
                        lookaheadDelegate4.i2(false);
                    }
                }
            }
            u0.this.j1();
            u0.this.p0(b.f22670a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f22672b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j6) {
            super(0);
            this.f22672b = j6;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m79invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m79invoke() {
            t0 lookaheadDelegate = u0.this.K1().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            lookaheadDelegate.n0(this.f22672b);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$placeSelf$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,858:1\n1#2:859\n*E\n"})
    static final class e extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r1 f22674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f22675c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(r1 r1Var, long j6) {
            super(0);
            this.f22674b = r1Var;
            this.f22675c = j6;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m80invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m80invoke() {
            t0 lookaheadDelegate;
            androidx.compose.ui.layout.v.a placementScope = null;
            if (p0.a(u0.this.I0()) || u0.this.layoutNodeLayoutDelegate.getDetachedFromParentLookaheadPlacement()) {
                f1 wrappedBy = u0.this.K1().getWrappedBy();
                if (wrappedBy != null) {
                    placementScope = wrappedBy.getPlacementScope();
                }
            } else {
                f1 wrappedBy2 = u0.this.K1().getWrappedBy();
                if (wrappedBy2 != null && (lookaheadDelegate = wrappedBy2.getLookaheadDelegate()) != null) {
                    placementScope = lookaheadDelegate.getPlacementScope();
                }
            }
            if (placementScope == null) {
                placementScope = this.f22674b.getPlacementScope();
            }
            u0 u0Var = u0.this;
            long j6 = this.f22675c;
            t0 lookaheadDelegate2 = u0Var.K1().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate2);
            androidx.compose.ui.layout.v.a.N(placementScope, lookaheadDelegate2, j6, 0.0f, 2, null);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/b;", "it", "", "a", "(Lw2/b;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<w2.b, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f22676a = new f();

        f() {
            super(1);
        }

        public final void a(w2.b bVar) {
            bVar.getAlignmentLines().u(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((w2.b) obj);
            return Unit.INSTANCE;
        }
    }

    public u0(o0 o0Var) {
        this.layoutNodeLayoutDelegate = o0Var;
    }

    private final boolean B1() {
        return this.layoutNodeLayoutDelegate.getLookaheadLayoutPendingForAlignment();
    }

    private final j0.e C1() {
        return this.layoutNodeLayoutDelegate.getLayoutState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j0 I0() {
        return this.layoutNodeLayoutDelegate.getLayoutNode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f1 K1() {
        return this.layoutNodeLayoutDelegate.z();
    }

    private final void d2() {
        a aVar = this._placedState;
        if (v1()) {
            this._placedState = a.IsPlacedInApproach;
        } else {
            this._placedState = a.IsPlacedInLookahead;
        }
        if (aVar != a.IsPlacedInLookahead && this.layoutNodeLayoutDelegate.getLookaheadMeasurePending()) {
            j0.E1(I0(), true, false, false, 6, null);
        }
        m1.c<j0> cVarI0 = I0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            u0 u0VarI0 = j0Var.i0();
            if (u0VarI0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (u0VarI0.placeOrder != Integer.MAX_VALUE) {
                u0VarI0.d2();
                j0Var.J1(j0Var);
            }
        }
    }

    private final void i2() {
        m1.c<j0> cVarI0 = I0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.h0() && j0Var.p0() == j0.g.InMeasureBlock) {
                u0 lookaheadPassDelegate = j0Var.getLayoutDelegate().getLookaheadPassDelegate();
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                u3.b bVarK = j0Var.getLayoutDelegate().k();
                Intrinsics.checkNotNull(bVarK);
                if (lookaheadPassDelegate.o2(bVarK.getValue())) {
                    j0.E1(I0(), false, false, false, 7, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1() {
        m1.c<j0> cVarI0 = I0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            u0 lookaheadPassDelegate = j0VarArr[i6].getLayoutDelegate().getLookaheadPassDelegate();
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            int i7 = lookaheadPassDelegate.previousPlaceOrder;
            int i8 = lookaheadPassDelegate.placeOrder;
            if (i7 != i8 && i8 == Integer.MAX_VALUE) {
                lookaheadPassDelegate.W1(true);
            }
        }
    }

    private final void j2() {
        j0.g intrinsicsUsageByParent;
        j0.E1(I0(), false, false, false, 7, null);
        j0 j0VarA0 = I0().A0();
        if (j0VarA0 == null || I0().getIntrinsicsUsageByParent() != j0.g.NotUsed) {
            return;
        }
        j0 j0VarI0 = I0();
        int i6 = b.f22665a[j0VarA0.f0().ordinal()];
        if (i6 != 2) {
            intrinsicsUsageByParent = i6 != 3 ? j0VarA0.getIntrinsicsUsageByParent() : j0.g.InLayoutBlock;
        } else {
            intrinsicsUsageByParent = j0.g.InMeasureBlock;
        }
        j0VarI0.R1(intrinsicsUsageByParent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m1() {
        this.layoutNodeLayoutDelegate.X(0);
        m1.c<j0> cVarI0 = I0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            u0 lookaheadPassDelegate = j0VarArr[i6].getLayoutDelegate().getLookaheadPassDelegate();
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            lookaheadPassDelegate.previousPlaceOrder = lookaheadPassDelegate.placeOrder;
            lookaheadPassDelegate.placeOrder = Integer.MAX_VALUE;
            if (lookaheadPassDelegate.measuredByParent == j0.g.InLayoutBlock) {
                lookaheadPassDelegate.measuredByParent = j0.g.NotUsed;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void n2(long position, float zIndex, Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock, h2.c layer) throws Throwable {
        j0 j0VarI0 = I0();
        try {
            j0 j0VarA0 = I0().A0();
            j0.e eVarF0 = j0VarA0 != null ? j0VarA0.f0() : null;
            j0.e eVar = j0.e.LookaheadLayingOut;
            if (eVarF0 == eVar) {
                this.layoutNodeLayoutDelegate.Q(false);
            }
            if (I0().getIsDeactivated()) {
                t2.a.a("place is called on a deactivated node");
            }
            t2(eVar);
            this.placedOnce = true;
            this.onNodePlacedCalled = false;
            if (!u3.n.h(position, this.lastPosition)) {
                if (this.layoutNodeLayoutDelegate.getLookaheadCoordinatesAccessedDuringModifierPlacement() || this.layoutNodeLayoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement()) {
                    r2(true);
                }
                e2();
            }
            r1 r1VarB = n0.b(I0());
            if (z1() || !getIsPlaced()) {
                this.layoutNodeLayoutDelegate.S(false);
                getAlignmentLines().r(false);
                t1.d(r1VarB.getSnapshotObserver(), I0(), false, new e(r1VarB, position), 2, null);
            } else {
                t0 lookaheadDelegate = K1().getLookaheadDelegate();
                Intrinsics.checkNotNull(lookaheadDelegate);
                lookaheadDelegate.v2(position);
                l2();
            }
            this.lastPosition = position;
            this.lastZIndex = zIndex;
            this.lastLayerBlock = layerBlock;
            this.lastExplicitLayer = layer;
            t2(j0.e.Idle);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            j0VarI0.M1(th);
            throw new KotlinNothingValueException();
        }
    }

    private final void r2(boolean z6) {
        this.layoutNodeLayoutDelegate.U(z6);
    }

    private final void s2(boolean z6) {
        this.layoutNodeLayoutDelegate.V(z6);
    }

    private final void t2(j0.e eVar) {
        this.layoutNodeLayoutDelegate.R(eVar);
    }

    private final void u2(boolean z6) {
        this.layoutNodeLayoutDelegate.W(z6);
    }

    private final boolean v1() {
        return this.layoutNodeLayoutDelegate.getDetachedFromParentLookaheadPlacement();
    }

    private final void y2(j0 node) {
        j0.g gVar;
        j0 j0VarA0 = node.A0();
        if (j0VarA0 == null) {
            this.measuredByParent = j0.g.NotUsed;
            return;
        }
        if (!(this.measuredByParent == j0.g.NotUsed || node.getCanMultiMeasure())) {
            t2.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i6 = b.f22665a[j0VarA0.f0().ordinal()];
        if (i6 == 1 || i6 == 2) {
            gVar = j0.g.InMeasureBlock;
        } else {
            if (i6 != 3 && i6 != 4) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j0VarA0.f0());
            }
            gVar = j0.g.InLayoutBlock;
        }
        this.measuredByParent = gVar;
    }

    private final boolean z1() {
        return this.layoutNodeLayoutDelegate.getLookaheadLayoutPending();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.b
    public Map<u2.a, Integer> C() throws KotlinNothingValueException {
        if (!this.duringAlignmentLinesQuery) {
            if (C1() == j0.e.LookaheadMeasuring) {
                getAlignmentLines().s(true);
                if (getAlignmentLines().getDirty()) {
                    this.layoutNodeLayoutDelegate.E();
                }
            } else {
                getAlignmentLines().r(true);
            }
        }
        t0 lookaheadDelegate = g0().getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            lookaheadDelegate.i2(true);
        }
        Z();
        t0 lookaheadDelegate2 = g0().getLookaheadDelegate();
        if (lookaheadDelegate2 != null) {
            lookaheadDelegate2.i2(false);
        }
        return getAlignmentLines().h();
    }

    @Override // androidx.compose.ui.layout.v
    public int D0() {
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.D0();
    }

    public final w0 G1() {
        return this.layoutNodeLayoutDelegate.getMeasurePassDelegate();
    }

    /* JADX INFO: renamed from: H1, reason: from getter */
    public final j0.g getMeasuredByParent() {
        return this.measuredByParent;
    }

    public final boolean I1() {
        if (p0.a(I0())) {
            return true;
        }
        if (this._placedState == a.IsNotPlaced && !this.layoutNodeLayoutDelegate.getDetachedFromParentLookaheadPass()) {
            this.layoutNodeLayoutDelegate.Q(true);
        }
        return v1();
    }

    @Override // w2.a1
    public void J(boolean newMFR) {
        t0 lookaheadDelegate;
        t0 lookaheadDelegate2 = K1().getLookaheadDelegate();
        if (!Intrinsics.areEqual(Boolean.valueOf(newMFR), lookaheadDelegate2 != null ? Boolean.valueOf(lookaheadDelegate2.getIsPlacedUnderMotionFrameOfReference()) : null) && (lookaheadDelegate = K1().getLookaheadDelegate()) != null) {
            lookaheadDelegate.h2(newMFR);
        }
        x2(newMFR);
    }

    @Override // androidx.compose.ui.layout.v
    public int K0() {
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.K0();
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public final boolean getPlacedOnce() {
        return this.placedOnce;
    }

    public final void N1(boolean forceRequest) {
        j0 j0Var;
        j0 j0VarA0 = I0().A0();
        j0.g intrinsicsUsageByParent = I0().getIntrinsicsUsageByParent();
        if (j0VarA0 == null || intrinsicsUsageByParent == j0.g.NotUsed) {
            return;
        }
        do {
            j0Var = j0VarA0;
            if (j0Var.getIntrinsicsUsageByParent() != intrinsicsUsageByParent) {
                break;
            } else {
                j0VarA0 = j0Var.A0();
            }
        } while (j0VarA0 != null);
        int i6 = b.f22666b[intrinsicsUsageByParent.ordinal()];
        if (i6 == 1) {
            if (j0Var.getLookaheadRoot() != null) {
                j0.E1(j0Var, forceRequest, false, false, 6, null);
                return;
            } else {
                j0.I1(j0Var, forceRequest, false, false, 6, null);
                return;
            }
        }
        if (i6 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (j0Var.getLookaheadRoot() != null) {
            j0Var.B1(forceRequest);
        } else {
            j0Var.F1(forceRequest);
        }
    }

    public final void Q1() {
        this.parentDataDirty = true;
    }

    @Override // w2.b
    public void R() {
        j0.E1(I0(), false, false, false, 7, null);
    }

    @Override // u2.n
    public int S(int width) {
        j2();
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.S(width);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public void S0(long position, float zIndex, h2.c layer) throws Throwable {
        n2(position, zIndex, null, layer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public void T0(long position, float zIndex, Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) throws Throwable {
        n2(position, zIndex, layerBlock, null);
    }

    public final void U1() {
        r2(true);
        s2(true);
    }

    @Override // w2.b
    public w2.b V() {
        o0 layoutDelegate;
        j0 j0VarA0 = I0().A0();
        if (j0VarA0 == null || (layoutDelegate = j0VarA0.getLayoutDelegate()) == null) {
            return null;
        }
        return layoutDelegate.o();
    }

    public final void W1(boolean inLookahead) {
        if (inLookahead && v1()) {
            return;
        }
        if (inLookahead || v1()) {
            this._placedState = a.IsNotPlaced;
            m1.c<j0> cVarI0 = I0().I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                u0 lookaheadPassDelegate = j0VarArr[i6].getLayoutDelegate().getLookaheadPassDelegate();
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                lookaheadPassDelegate.W1(true);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.b
    public void Z() throws KotlinNothingValueException {
        this.layingOutChildren = true;
        getAlignmentLines().o();
        if (z1()) {
            i2();
        }
        t0 lookaheadDelegate = g0().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        if (B1() || (!this.duringAlignmentLinesQuery && !lookaheadDelegate.getIsPlacingForAlignment() && z1())) {
            r2(false);
            j0.e eVarC1 = C1();
            t2(j0.e.LookaheadLayingOut);
            r1 r1VarB = n0.b(I0());
            this.layoutNodeLayoutDelegate.T(false);
            t1.f(r1VarB.getSnapshotObserver(), I0(), false, new c(lookaheadDelegate), 2, null);
            t2(eVarC1);
            if (this.layoutNodeLayoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement() && lookaheadDelegate.getIsPlacingForAlignment()) {
                requestLayout();
            }
            s2(false);
        }
        if (getAlignmentLines().getUsedDuringParentLayout()) {
            getAlignmentLines().q(true);
        }
        if (getAlignmentLines().getDirty() && getAlignmentLines().k()) {
            getAlignmentLines().n();
        }
        this.layingOutChildren = false;
    }

    @Override // u2.n
    public int a0(int width) {
        j2();
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.a0(width);
    }

    @Override // u2.f0, u2.n
    /* JADX INFO: renamed from: e, reason: from getter */
    public Object getParentData() {
        return this.parentData;
    }

    public final void e2() {
        if (this.layoutNodeLayoutDelegate.getChildrenAccessingLookaheadCoordinatesDuringPlacement() > 0) {
            m1.c<j0> cVarI0 = I0().I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                j0 j0Var = j0VarArr[i6];
                o0 layoutDelegate = j0Var.getLayoutDelegate();
                if ((layoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement() || layoutDelegate.getLookaheadCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.getLookaheadLayoutPending()) {
                    j0.C1(j0Var, false, 1, null);
                }
                u0 lookaheadPassDelegate = layoutDelegate.getLookaheadPassDelegate();
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.e2();
                }
            }
        }
    }

    @Override // w2.b
    public f1 g0() {
        return I0().X();
    }

    public final void h2() {
        this._placedState = a.IsPlacedInLookahead;
    }

    @Override // u2.n
    public int k0(int height) {
        j2();
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.k0(height);
    }

    public final void k2() {
        this.placeOrder = Integer.MAX_VALUE;
        this.previousPlaceOrder = Integer.MAX_VALUE;
        this._placedState = a.IsNotPlaced;
    }

    public final void l2() {
        this.onNodePlacedCalled = true;
        j0 j0VarA0 = I0().A0();
        if ((this._placedState != a.IsPlacedInLookahead && !v1()) || (this._placedState != a.IsPlacedInApproach && v1())) {
            d2();
            if (this.relayoutWithoutParentInProgress && j0VarA0 != null) {
                j0.C1(j0VarA0, false, 1, null);
            }
        }
        if (j0VarA0 == null) {
            this.placeOrder = 0;
        } else if (!this.relayoutWithoutParentInProgress && (j0VarA0.f0() == j0.e.LayingOut || j0VarA0.f0() == j0.e.LookaheadLayingOut)) {
            if (!(this.placeOrder == Integer.MAX_VALUE)) {
                t2.a.b("Place was called on a node which was placed already");
            }
            this.placeOrder = j0VarA0.getLayoutDelegate().getNextChildLookaheadPlaceOrder();
            o0 layoutDelegate = j0VarA0.getLayoutDelegate();
            layoutDelegate.X(layoutDelegate.getNextChildLookaheadPlaceOrder() + 1);
        }
        Z();
    }

    @Override // u2.n
    public int m0(int height) {
        j2();
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.m0(height);
    }

    public final void m2(long constraints) {
        t2(j0.e.LookaheadMeasuring);
        u2(false);
        t1.h(n0.b(I0()).getSnapshotObserver(), I0(), false, new d(constraints), 2, null);
        U1();
        if (p0.a(I0())) {
            G1().h2();
        } else {
            G1().i2();
        }
        t2(j0.e.Idle);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // u2.c0
    public androidx.compose.ui.layout.v n0(long constraints) throws Throwable {
        j0 j0VarA0 = I0().A0();
        if ((j0VarA0 != null ? j0VarA0.f0() : null) == j0.e.LookaheadMeasuring) {
            this.layoutNodeLayoutDelegate.P(false);
        } else {
            j0 j0VarA1 = I0().A0();
            if ((j0VarA1 != null ? j0VarA1.f0() : null) == j0.e.LookaheadLayingOut) {
                this.layoutNodeLayoutDelegate.P(false);
            }
        }
        y2(I0());
        if (I0().getIntrinsicsUsageByParent() == j0.g.NotUsed) {
            I0().E();
        }
        o2(constraints);
        return this;
    }

    @Override // u2.f0
    public int o0(u2.a alignmentLine) {
        j0 j0VarA0 = I0().A0();
        if ((j0VarA0 != null ? j0VarA0.f0() : null) == j0.e.LookaheadMeasuring) {
            getAlignmentLines().u(true);
        } else {
            j0 j0VarA1 = I0().A0();
            if ((j0VarA1 != null ? j0VarA1.f0() : null) == j0.e.LookaheadLayingOut) {
                getAlignmentLines().t(true);
            }
        }
        this.duringAlignmentLinesQuery = true;
        t0 lookaheadDelegate = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        int iO0 = lookaheadDelegate.o0(alignmentLine);
        this.duringAlignmentLinesQuery = false;
        return iO0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final boolean o2(long constraints) throws Throwable {
        long jC;
        j0 j0VarI0 = I0();
        try {
            if (I0().getIsDeactivated()) {
                t2.a.a("measure is called on a deactivated node");
            }
            j0 j0VarA0 = I0().A0();
            I0().N1(I0().getCanMultiMeasure() || (j0VarA0 != null && j0VarA0.getCanMultiMeasure()));
            if (!I0().h0()) {
                u3.b bVar = this.lookaheadConstraints;
                if (bVar == null ? false : u3.b.f(bVar.getValue(), constraints)) {
                    r1 owner = I0().getOwner();
                    if (owner != null) {
                        owner.y(I0(), true);
                    }
                    I0().L1();
                    return false;
                }
            }
            this.lookaheadConstraints = u3.b.a(constraints);
            Y0(constraints);
            getAlignmentLines().s(false);
            p0(f.f22676a);
            if (this.measuredOnce) {
                jC = getMeasuredSize();
            } else {
                long j6 = Integer.MIN_VALUE;
                jC = u3.r.c((j6 & 4294967295L) | (j6 << 32));
            }
            this.measuredOnce = true;
            t0 lookaheadDelegate = K1().getLookaheadDelegate();
            if (!(lookaheadDelegate != null)) {
                t2.a.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            this.layoutNodeLayoutDelegate.J(constraints);
            W0(u3.r.c((((long) lookaheadDelegate.getHeight()) & 4294967295L) | (((long) lookaheadDelegate.getWidth()) << 32)));
            return (((int) (jC >> 32)) == lookaheadDelegate.getWidth() && ((int) (jC & 4294967295L)) == lookaheadDelegate.getHeight()) ? false : true;
        } catch (Throwable th) {
            j0VarI0.M1(th);
            throw new KotlinNothingValueException();
        }
    }

    @Override // w2.b
    public void p0(Function1<? super w2.b, Unit> block) {
        m1.c<j0> cVarI0 = I0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            w2.b bVarO = j0VarArr[i6].getLayoutDelegate().o();
            Intrinsics.checkNotNull(bVarO);
            block.invoke(bVarO);
        }
    }

    public final void p2() {
        u0 u0Var;
        j0 j0VarA0;
        try {
            this.relayoutWithoutParentInProgress = true;
            if (!this.placedOnce) {
                t2.a.b("replace() called on item that was not placed");
            }
            this.onNodePlacedCalled = false;
            boolean zU = getIsPlaced();
            u0Var = this;
            try {
                u0Var.n2(this.lastPosition, 0.0f, this.lastLayerBlock, this.lastExplicitLayer);
                if (zU && !u0Var.onNodePlacedCalled && (j0VarA0 = u0Var.I0().A0()) != null) {
                    j0.C1(j0VarA0, false, 1, null);
                }
                u0Var.relayoutWithoutParentInProgress = false;
            } catch (Throwable th) {
                th = th;
                u0Var.relayoutWithoutParentInProgress = false;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = this;
        }
    }

    @Override // w2.b
    /* JADX INFO: renamed from: q, reason: from getter */
    public w2.a getAlignmentLines() {
        return this.alignmentLines;
    }

    public final void q2(boolean z6) {
        this.childDelegatesDirty = z6;
    }

    @Override // w2.b
    public void requestLayout() {
        j0.C1(I0(), false, 1, null);
    }

    public final List<u0> s1() {
        I0().Q();
        if (!this.childDelegatesDirty) {
            return this._childDelegates.h();
        }
        j0 j0VarI0 = I0();
        m1.c<u0> cVar = this._childDelegates;
        m1.c<j0> cVarI0 = j0VarI0.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (cVar.getSize() <= i6) {
                u0 lookaheadPassDelegate = j0Var.getLayoutDelegate().getLookaheadPassDelegate();
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                cVar.c(lookaheadPassDelegate);
            } else {
                u0 lookaheadPassDelegate2 = j0Var.getLayoutDelegate().getLookaheadPassDelegate();
                Intrinsics.checkNotNull(lookaheadPassDelegate2);
                cVar.y(i6, lookaheadPassDelegate2);
            }
        }
        cVar.v(j0VarI0.Q().size(), cVar.getSize());
        this.childDelegatesDirty = false;
        return this._childDelegates.h();
    }

    @Override // w2.b
    /* JADX INFO: renamed from: u */
    public boolean getIsPlaced() {
        return this._placedState != a.IsNotPlaced;
    }

    public final void v2(j0.g gVar) {
        this.measuredByParent = gVar;
    }

    public final void w2(int i6) {
        this.placeOrder = i6;
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public final u3.b getLookaheadConstraints() {
        return this.lookaheadConstraints;
    }

    public void x2(boolean z6) {
        this.isPlacedUnderMotionFrameOfReference = z6;
    }

    /* JADX INFO: renamed from: y1, reason: from getter */
    public final boolean getLayingOutChildren() {
        return this.layingOutChildren;
    }

    public final boolean z2() {
        if (getParentData() == null) {
            t0 lookaheadDelegate = K1().getLookaheadDelegate();
            Intrinsics.checkNotNull(lookaheadDelegate);
            if (lookaheadDelegate.getParentData() == null) {
                return false;
            }
        }
        if (!this.parentDataDirty) {
            return false;
        }
        this.parentDataDirty = false;
        t0 lookaheadDelegate2 = K1().getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate2);
        this.parentData = lookaheadDelegate2.getParentData();
        return true;
    }
}
