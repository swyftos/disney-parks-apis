package z2;

import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJD\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u000bJ\u000f\u0010\"\u001a\u00020\tH\u0000¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\tH\u0000¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b,\u0010-J\u0018\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0096\u0002¢\u0006\u0004\b1\u00102J:\u00103\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017¢\u0006\u0002\b\u0019H\u0014¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020+H\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\t¢\u0006\u0004\b:\u0010\u000bJ\u0017\u0010<\u001a\u0002002\u0006\u0010;\u001a\u000200H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u0002002\u0006\u0010;\u001a\u000200H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010@\u001a\u0002002\u0006\u0010?\u001a\u000200H\u0016¢\u0006\u0004\b@\u0010=J\u0017\u0010A\u001a\u0002002\u0006\u0010?\u001a\u000200H\u0016¢\u0006\u0004\bA\u0010=J\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010\u000bJ\r\u0010C\u001a\u00020+¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u0002000EH\u0016¢\u0006\u0004\bF\u0010GJ#\u0010I\u001a\u00020\t2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0017H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\tH\u0016¢\u0006\u0004\bK\u0010\u000bJ\u000f\u0010L\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010\u000bJ\r\u0010M\u001a\u00020\t¢\u0006\u0004\bM\u0010\u000bJ\u0015\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020+¢\u0006\u0004\bO\u00109J\r\u0010P\u001a\u00020\t¢\u0006\u0004\bP\u0010\u000bJ\r\u0010Q\u001a\u00020\t¢\u0006\u0004\bQ\u0010\u000bJ\u000f\u0010R\u001a\u00020\tH\u0000¢\u0006\u0004\bR\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010]\u001a\u0002002\u0006\u0010X\u001a\u0002008\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010`\u001a\u0002002\u0006\u0010X\u001a\u0002008\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\b_\u0010\\R\u0016\u0010b\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010VR$\u0010e\u001a\u00020+2\u0006\u0010X\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u0010V\u001a\u0004\bd\u0010DR\"\u0010m\u001a\u00020f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010q\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010V\u001a\u0004\bo\u0010D\"\u0004\bp\u00109R$\u0010v\u001a\u00020\u00132\u0006\u0010X\u001a\u00020\u00138\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR)\u0010y\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017¢\u0006\u0002\b\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010\u007f\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010VR.\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010X\u001a\u0005\u0018\u00010\u0082\u00018\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\bU\u0010\u0085\u0001R.\u0010\u008a\u0001\u001a\u00020+2\u0006\u0010X\u001a\u00020+8\u0016@PX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010V\u001a\u0005\b\u0088\u0001\u0010D\"\u0005\b\u0089\u0001\u00109R.\u0010\u008e\u0001\u001a\u00020+2\u0006\u0010X\u001a\u00020+8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010V\u001a\u0005\b\u008c\u0001\u0010D\"\u0005\b\u008d\u0001\u00109R'\u0010\u0090\u0001\u001a\u00020+2\u0006\u0010X\u001a\u00020+8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010V\u001a\u0005\b\u008f\u0001\u0010DR'\u0010\u0093\u0001\u001a\u00020+2\u0006\u0010X\u001a\u00020+8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010V\u001a\u0005\b\u0092\u0001\u0010DR\u0018\u0010\u0095\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010VR\u001f\u0010\u009a\u0001\u001a\u00030\u0096\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0005\b}\u0010\u0099\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R&\u0010¢\u0001\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010V\u001a\u0005\b \u0001\u0010D\"\u0005\b¡\u0001\u00109R'\u0010¥\u0001\u001a\u00020+2\u0006\u0010X\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b£\u0001\u0010V\u001a\u0005\b¤\u0001\u0010DR\u0018\u0010§\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¦\u0001\u0010sR&\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¨\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001d\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¨\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010ª\u0001R&\u0010\u0016\u001a\u00020\u00152\u0006\u0010X\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0004\b~\u0010~\u001a\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010²\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010VR*\u0010³\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017¢\u0006\u0002\b\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010xR\u0019\u0010´\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010{R\u0017\u0010µ\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010sR\u0017\u0010¶\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010~R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010ª\u0001R\u0018\u0010º\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010VR&\u0010¼\u0001\u001a\u00020+8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010V\u001a\u0005\b¼\u0001\u0010D\"\u0005\b½\u0001\u00109R\u001a\u0010Á\u0001\u001a\u0005\u0018\u00010¾\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u0016\u0010Ä\u0001\u001a\u0004\u0018\u00010%8F¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0014\u0010Ç\u0001\u001a\u00020\u000f8F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R+\u0010Í\u0001\u001a\u00030È\u00012\u0007\u0010X\u001a\u00030È\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u0015\u0010Ñ\u0001\u001a\u00030Î\u00018F¢\u0006\b\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0018\u0010Ó\u0001\u001a\u00030Î\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ð\u0001R\u001e\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ô\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0016\u0010Ù\u0001\u001a\u0002008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010\\R\u0016\u0010Û\u0001\u001a\u0002008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010\\R\u0018\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bV\u0010Ü\u0001¨\u0006Þ\u0001"}, d2 = {"Lz2/w0;", "Lx2/c0;", "Landroidx/compose/ui/layout/v;", "Lz2/b;", "Lz2/a1;", "Lz2/o0;", "layoutNodeLayoutDelegate", "<init>", "(Lz2/o0;)V", "", "t1", "()V", "k2", "j2", "w1", "Lz2/j0;", "node", "A2", "(Lz2/j0;)V", "Lx3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Lk2/c;", "layer", "s2", "(JFLkotlin/jvm/functions/Function1;Lk2/c;)V", "r2", "n2", "m2", "e2", "g0", "p2", "Lx3/b;", "constraints", "q2", "(J)V", "u0", "(J)Landroidx/compose/ui/layout/v;", "", "t2", "(J)Z", "Lx2/a;", "alignmentLine", "", "H", "(Lx2/a;)I", "Y0", "(JFLkotlin/jvm/functions/Function1;)V", "V0", "(JFLk2/c;)V", "newMFR", "K", "(Z)V", "u2", "height", "s0", "(I)I", "t0", "width", "m0", "X", "V1", "B2", "()Z", "", "E", "()Ljava/util/Map;", "block", "x0", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "W", "l2", "forceRequest", "U1", "o2", "h2", "i2", "f", "Lz2/o0;", "g", "Z", "relayoutWithoutParentInProgress", "value", "h", "I", "getPreviousPlaceOrder$ui_release", "()I", "previousPlaceOrder", "i", "M1", "placeOrder", "j", "measuredOnce", "k", "P1", "placedOnce", "Lz2/j0$g;", "l", "Lz2/j0$g;", "J1", "()Lz2/j0$g;", "x2", "(Lz2/j0$g;)V", "measuredByParent", "m", "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "duringAlignmentLinesQuery", "n", "J", "getLastPosition-nOcc-ac$ui_release", "()J", "lastPosition", "o", "Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "p", "Lk2/c;", "lastExplicitLayer", "q", "F", "lastZIndex", "r", "parentDataDirty", "", "s", "Ljava/lang/Object;", "()Ljava/lang/Object;", "parentData", "t", "v", "y2", "isPlaced", "u", "b2", "setPlacedByParent$ui_release", "isPlacedByParent", "I1", "measurePending", "w", "C1", "layoutPending", "x", "layoutPendingForAlignment", "Lz2/a;", "y", "Lz2/a;", "()Lz2/a;", "alignmentLines", "Lp1/c;", "z", "Lp1/c;", "_childDelegates", "A", "getChildDelegatesDirty$ui_release", "v2", "childDelegatesDirty", "B", "B1", "layingOutChildren", "C", "performMeasureConstraints", "Lkotlin/Function0;", "D", "Lkotlin/jvm/functions/Function0;", "getPerformMeasureBlock$ui_release", "()Lkotlin/jvm/functions/Function0;", "performMeasureBlock", "layoutChildrenBlock", "R1", "()F", "G", "onNodePlacedCalled", "placeOuterCoordinatorLayerBlock", "placeOuterCoordinatorLayer", "placeOuterCoordinatorPosition", "placeOuterCoordinatorZIndex", "L", "placeOuterCoordinatorBlock", "M", "needsCoordinatesUpdate", "N", "isPlacedUnderMotionFrameOfReference", "z2", "Lz2/u0;", "H1", "()Lz2/u0;", "lookaheadPassDelegate", "y1", "()Lx3/b;", "lastConstraints", "J0", "()Lz2/j0;", "layoutNode", "Lz2/j0$e;", "G1", "()Lz2/j0$e;", "w2", "(Lz2/j0$e;)V", "layoutState", "Lz2/f1;", "L1", "()Lz2/f1;", "outerCoordinator", "n0", "innerCoordinator", "", "x1", "()Ljava/util/List;", "childDelegates", "P0", "measuredWidth", "M0", "measuredHeight", "()Lz2/b;", "parentAlignmentLinesOwner", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasurePassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,911:1\n409#1:948\n410#1:958\n409#1:986\n410#1:996\n1085#2,2:912\n391#3:914\n392#3,6:921\n398#3,2:930\n210#4:915\n207#4:932\n1367#4,7:941\n207#4:949\n1367#4,7:959\n207#4:966\n1357#4,7:975\n207#4:987\n207#4:997\n207#4:1043\n207#4:1052\n207#4:1061\n436#5,5:916\n441#5,3:927\n424#5,8:933\n424#5,8:950\n424#5,8:967\n424#5,8:988\n424#5,8:998\n424#5,8:1044\n424#5,8:1053\n424#5,8:1062\n57#6,4:982\n57#6,4:1006\n103#6,4:1012\n57#6,4:1021\n57#6,4:1028\n103#6,4:1035\n57#6,4:1039\n1573#7,2:1010\n1575#7,3:1018\n1573#7,2:1025\n1575#7,3:1032\n30#8:1016\n80#9:1017\n1#10:1027\n*S KotlinDebug\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate\n*L\n271#1:948\n271#1:958\n395#1:986\n395#1:996\n145#1:912,2\n155#1:914\n155#1:921,6\n155#1:930,2\n155#1:915\n236#1:932\n263#1:941,7\n271#1:949\n291#1:959,7\n296#1:966\n349#1:975,7\n395#1:987\n409#1:997\n806#1:1043\n830#1:1052\n861#1:1061\n155#1:916,5\n155#1:927,3\n236#1:933,8\n271#1:950,8\n296#1:967,8\n395#1:988,8\n409#1:998,8\n806#1:1044,8\n830#1:1053,8\n861#1:1062,8\n375#1:982,4\n417#1:1006,4\n461#1:1012,4\n504#1:1021,4\n622#1:1028,4\n637#1:1035,4\n676#1:1039,4\n460#1:1010,2\n460#1:1018,3\n587#1:1025,2\n587#1:1032,3\n484#1:1016\n484#1:1017\n*E\n"})
public final class w0 extends androidx.compose.ui.layout.v implements x2.c0, z2.b, a1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean childDelegatesDirty;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean layingOutChildren;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private long performMeasureConstraints;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> performMeasureBlock;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> layoutChildrenBlock;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private float zIndex;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean onNodePlacedCalled;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @Nullable
    private Function1<? super androidx.compose.ui.graphics.x0, Unit> placeOuterCoordinatorLayerBlock;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @Nullable
    private k2.c placeOuterCoordinatorLayer;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private long placeOuterCoordinatorPosition;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private float placeOuterCoordinatorZIndex;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> placeOuterCoordinatorBlock;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean needsCoordinatesUpdate;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o0 layoutNodeLayoutDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean relayoutWithoutParentInProgress;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean measuredOnce;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean placedOnce;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean duringAlignmentLinesQuery;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long lastPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super androidx.compose.ui.graphics.x0, Unit> lastLayerBlock;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k2.c lastExplicitLayer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float lastZIndex;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean parentDataDirty;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object parentData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean isPlaced;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean isPlacedByParent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean measurePending;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean layoutPending;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean layoutPendingForAlignment;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.a alignmentLines;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<w0> _childDelegates;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int previousPlaceOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int placeOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j0.g measuredByParent = j0.g.NotUsed;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23582b;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23581a = iArr;
            int[] iArr2 = new int[j0.g.values().length];
            try {
                iArr2[j0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[j0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f23582b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/b;", "it", "", "a", "(Lz2/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<z2.b, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f23584l = new a();

            a() {
                super(1);
            }

            public final void a(z2.b bVar) {
                bVar.getAlignmentLines().t(false);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((z2.b) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.w0$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/b;", "it", "", "a", "(Lz2/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0296b extends Lambda implements Function1<z2.b, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final C0296b f23585l = new C0296b();

            C0296b() {
                super(1);
            }

            public final void a(z2.b bVar) {
                bVar.getAlignmentLines().q(bVar.getAlignmentLines().getUsedDuringParentLayout());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((z2.b) obj);
                return Unit.INSTANCE;
            }
        }

        b() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke() throws KotlinNothingValueException {
            m90invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m90invoke() throws KotlinNothingValueException {
            w0.this.w1();
            w0.this.x0(a.f23584l);
            w0.this.n0().C1().s();
            w0.this.t1();
            w0.this.x0(C0296b.f23585l);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m91invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m91invoke() {
            w0.this.L1().u0(w0.this.performMeasureConstraints);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m92invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m92invoke() {
            androidx.compose.ui.layout.v.a placementScope;
            f1 wrappedBy = w0.this.L1().getWrappedBy();
            if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                placementScope = n0.b(w0.this.J0()).getPlacementScope();
            }
            androidx.compose.ui.layout.v.a aVar = placementScope;
            w0 w0Var = w0.this;
            Function1<? super androidx.compose.ui.graphics.x0, Unit> function1 = w0Var.placeOuterCoordinatorLayerBlock;
            k2.c cVar = w0Var.placeOuterCoordinatorLayer;
            if (cVar != null) {
                aVar.n0(w0Var.L1(), w0Var.placeOuterCoordinatorPosition, cVar, w0Var.placeOuterCoordinatorZIndex);
            } else if (function1 == null) {
                aVar.L(w0Var.L1(), w0Var.placeOuterCoordinatorPosition, w0Var.placeOuterCoordinatorZIndex);
            } else {
                aVar.m0(w0Var.L1(), w0Var.placeOuterCoordinatorPosition, w0Var.placeOuterCoordinatorZIndex, function1);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/b;", "it", "", "a", "(Lz2/b;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<z2.b, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f23588l = new e();

        e() {
            super(1);
        }

        public final void a(z2.b bVar) {
            bVar.getAlignmentLines().u(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((z2.b) obj);
            return Unit.INSTANCE;
        }
    }

    public w0(@NotNull o0 o0Var) {
        this.layoutNodeLayoutDelegate = o0Var;
        x3.n.Companion companion = x3.n.INSTANCE;
        this.lastPosition = companion.b();
        this.parentDataDirty = true;
        this.alignmentLines = new k0(this);
        this._childDelegates = new p1.c<>(new w0[16], 0);
        this.childDelegatesDirty = true;
        this.performMeasureConstraints = x3.c.b(0, 0, 0, 0, 15, null);
        this.performMeasureBlock = new c();
        this.layoutChildrenBlock = new b();
        this.placeOuterCoordinatorPosition = companion.b();
        this.placeOuterCoordinatorBlock = new d();
    }

    private final void A2(j0 node) {
        j0.g gVar;
        j0 j0VarA0 = node.A0();
        if (j0VarA0 == null) {
            this.measuredByParent = j0.g.NotUsed;
            return;
        }
        if (!(this.measuredByParent == j0.g.NotUsed || node.getCanMultiMeasure())) {
            w2.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i6 = a.f23581a[j0VarA0.f0().ordinal()];
        if (i6 == 1) {
            gVar = j0.g.InMeasureBlock;
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j0VarA0.f0());
            }
            gVar = j0.g.InLayoutBlock;
        }
        this.measuredByParent = gVar;
    }

    private final u0 H1() {
        return this.layoutNodeLayoutDelegate.getLookaheadPassDelegate();
    }

    private final void j2() {
        boolean isPlaced = getIsPlaced();
        y2(true);
        j0 j0VarJ0 = J0();
        if (!isPlaced) {
            j0VarJ0.X().p3();
            if (j0VarJ0.m0()) {
                j0.I1(j0VarJ0, true, false, false, 6, null);
            } else if (j0VarJ0.h0()) {
                j0.E1(j0VarJ0, true, false, false, 6, null);
            }
        }
        f1 wrapped = j0VarJ0.X().getWrapped();
        for (f1 f1VarW0 = j0VarJ0.w0(); !Intrinsics.areEqual(f1VarW0, wrapped) && f1VarW0 != null; f1VarW0 = f1VarW0.getWrapped()) {
            if (f1VarW0.getLastLayerDrawingWasSkipped()) {
                f1VarW0.f3();
            }
        }
        p1.c<j0> cVarI0 = j0VarJ0.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.B0() != Integer.MAX_VALUE) {
                j0Var.l0().j2();
                j0VarJ0.J1(j0Var);
            }
        }
    }

    private final void k2() {
        if (getIsPlaced()) {
            y2(false);
            j0 j0VarJ0 = J0();
            f1 wrapped = j0VarJ0.X().getWrapped();
            for (f1 f1VarW0 = j0VarJ0.w0(); !Intrinsics.areEqual(f1VarW0, wrapped) && f1VarW0 != null; f1VarW0 = f1VarW0.getWrapped()) {
                f1VarW0.r3();
                f1VarW0.y3();
            }
            p1.c<j0> cVarI0 = J0().I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                j0VarArr[i6].l0().k2();
            }
        }
    }

    private final void m2() {
        p1.c<j0> cVarI0 = J0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.m0() && j0Var.o0() == j0.g.InMeasureBlock && j0.w1(j0Var, null, 1, null)) {
                j0.I1(J0(), false, false, false, 7, null);
            }
        }
    }

    private final void n2() {
        j0.g intrinsicsUsageByParent;
        j0.I1(J0(), false, false, false, 7, null);
        j0 j0VarA0 = J0().A0();
        if (j0VarA0 == null || J0().getIntrinsicsUsageByParent() != j0.g.NotUsed) {
            return;
        }
        j0 j0VarJ0 = J0();
        int i6 = a.f23581a[j0VarA0.f0().ordinal()];
        if (i6 != 1) {
            intrinsicsUsageByParent = i6 != 2 ? j0VarA0.getIntrinsicsUsageByParent() : j0.g.InLayoutBlock;
        } else {
            intrinsicsUsageByParent = j0.g.InMeasureBlock;
        }
        j0VarJ0.R1(intrinsicsUsageByParent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void r2(long position, float zIndex, Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock, k2.c layer) throws KotlinNothingValueException {
        if (J0().getIsDeactivated()) {
            w2.a.a("place is called on a deactivated node");
        }
        w2(j0.e.LayingOut);
        this.lastPosition = position;
        this.lastZIndex = zIndex;
        this.lastLayerBlock = layerBlock;
        this.lastExplicitLayer = layer;
        this.onNodePlacedCalled = false;
        r1 r1VarB = n0.b(J0());
        if (this.layoutPending || !getIsPlaced()) {
            getAlignmentLines().r(false);
            this.layoutNodeLayoutDelegate.N(false);
            this.placeOuterCoordinatorLayerBlock = layerBlock;
            this.placeOuterCoordinatorPosition = position;
            this.placeOuterCoordinatorZIndex = zIndex;
            this.placeOuterCoordinatorLayer = layer;
            r1VarB.getSnapshotObserver().c(J0(), false, this.placeOuterCoordinatorBlock);
        } else {
            L1().v3(position, zIndex, layerBlock, layer);
            p2();
        }
        w2(j0.e.Idle);
        this.placedOnce = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void s2(long position, float zIndex, Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock, k2.c layer) throws Throwable {
        androidx.compose.ui.layout.v.a placementScope;
        j0 j0VarJ0 = J0();
        boolean z5 = true;
        try {
            this.isPlacedByParent = true;
            if (!x3.n.h(position, this.lastPosition) || this.needsCoordinatesUpdate) {
                if (this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringPlacement() || this.needsCoordinatesUpdate) {
                    this.layoutPending = true;
                    this.needsCoordinatesUpdate = false;
                }
                l2();
            }
            u0 u0VarH1 = H1();
            if (u0VarH1 != null && u0VarH1.J1()) {
                f1 wrappedBy = L1().getWrappedBy();
                if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                    placementScope = n0.b(J0()).getPlacementScope();
                }
                androidx.compose.ui.layout.v.a aVar = placementScope;
                u0 u0VarH2 = H1();
                Intrinsics.checkNotNull(u0VarH2);
                j0 j0VarA0 = J0().A0();
                if (j0VarA0 != null) {
                    j0VarA0.getLayoutDelegate().X(0);
                }
                u0VarH2.w2(Integer.MAX_VALUE);
                androidx.compose.ui.layout.v.a.K(aVar, u0VarH2, x3.n.i(position), x3.n.j(position), 0.0f, 4, null);
            }
            u0 u0VarH3 = H1();
            if (u0VarH3 == null || u0VarH3.getPlacedOnce()) {
                z5 = false;
            }
            if (z5) {
                w2.a.b("Error: Placement happened before lookahead.");
            }
            r2(position, zIndex, layerBlock, layer);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            j0VarJ0.M1(th);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void t1() throws KotlinNothingValueException {
        j0 j0VarJ0 = J0();
        p1.c<j0> cVarI0 = j0VarJ0.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.l0().previousPlaceOrder != j0Var.B0()) {
                j0VarJ0.s1();
                j0VarJ0.O0();
                if (j0Var.B0() == Integer.MAX_VALUE) {
                    if (j0Var.getLayoutDelegate().getDetachedFromParentLookaheadPlacement()) {
                        u0 u0VarI0 = j0Var.i0();
                        Intrinsics.checkNotNull(u0VarI0);
                        u0VarI0.V1(false);
                    }
                    j0Var.l0().k2();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w1() {
        this.layoutNodeLayoutDelegate.Y(0);
        p1.c<j0> cVarI0 = J0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            w0 w0VarL0 = j0VarArr[i6].l0();
            w0VarL0.previousPlaceOrder = w0VarL0.placeOrder;
            w0VarL0.placeOrder = Integer.MAX_VALUE;
            w0VarL0.isPlacedByParent = false;
            if (w0VarL0.measuredByParent == j0.g.InLayoutBlock) {
                w0VarL0.measuredByParent = j0.g.NotUsed;
            }
        }
    }

    /* JADX INFO: renamed from: B1, reason: from getter */
    public final boolean getLayingOutChildren() {
        return this.layingOutChildren;
    }

    public final boolean B2() {
        if ((getParentData() == null && L1().getParentData() == null) || !this.parentDataDirty) {
            return false;
        }
        this.parentDataDirty = false;
        this.parentData = L1().getParentData();
        return true;
    }

    /* JADX INFO: renamed from: C1, reason: from getter */
    public final boolean getLayoutPending() {
        return this.layoutPending;
    }

    @Override // z2.b
    @NotNull
    public Map<x2.a, Integer> E() {
        if (!this.duringAlignmentLinesQuery) {
            if (G1() == j0.e.Measuring) {
                getAlignmentLines().s(true);
                if (getAlignmentLines().getDirty()) {
                    h2();
                }
            } else {
                getAlignmentLines().r(true);
            }
        }
        n0().i2(true);
        g0();
        n0().i2(false);
        return getAlignmentLines().h();
    }

    @NotNull
    public final j0.e G1() {
        return this.layoutNodeLayoutDelegate.getLayoutState();
    }

    @Override // x2.f0
    public int H(@NotNull x2.a alignmentLine) {
        j0 j0VarA0 = J0().A0();
        if ((j0VarA0 != null ? j0VarA0.f0() : null) == j0.e.Measuring) {
            getAlignmentLines().u(true);
        } else {
            j0 j0VarA1 = J0().A0();
            if ((j0VarA1 != null ? j0VarA1.f0() : null) == j0.e.LayingOut) {
                getAlignmentLines().t(true);
            }
        }
        this.duringAlignmentLinesQuery = true;
        int iH = L1().H(alignmentLine);
        this.duringAlignmentLinesQuery = false;
        return iH;
    }

    /* JADX INFO: renamed from: I1, reason: from getter */
    public final boolean getMeasurePending() {
        return this.measurePending;
    }

    @NotNull
    public final j0 J0() {
        return this.layoutNodeLayoutDelegate.getLayoutNode();
    }

    @NotNull
    /* JADX INFO: renamed from: J1, reason: from getter */
    public final j0.g getMeasuredByParent() {
        return this.measuredByParent;
    }

    @Override // z2.a1
    public void K(boolean newMFR) {
        if (newMFR != L1().getIsPlacedUnderMotionFrameOfReference()) {
            L1().h2(newMFR);
            this.needsCoordinatesUpdate = true;
        }
        z2(newMFR);
    }

    @NotNull
    public final f1 L1() {
        return this.layoutNodeLayoutDelegate.z();
    }

    @Override // androidx.compose.ui.layout.v
    public int M0() {
        return L1().M0();
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public final int getPlaceOrder() {
        return this.placeOrder;
    }

    @Override // androidx.compose.ui.layout.v
    public int P0() {
        return L1().P0();
    }

    /* JADX INFO: renamed from: P1, reason: from getter */
    public final boolean getPlacedOnce() {
        return this.placedOnce;
    }

    /* JADX INFO: renamed from: R1, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    public final void U1(boolean forceRequest) {
        j0 j0Var;
        j0 j0VarA0 = J0().A0();
        j0.g intrinsicsUsageByParent = J0().getIntrinsicsUsageByParent();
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
        int i6 = a.f23582b[intrinsicsUsageByParent.ordinal()];
        if (i6 == 1) {
            j0.I1(j0Var, forceRequest, false, false, 6, null);
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            j0Var.F1(forceRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public void V0(long position, float zIndex, @NotNull k2.c layer) throws Throwable {
        s2(position, zIndex, null, layer);
    }

    public final void V1() {
        this.parentDataDirty = true;
    }

    @Override // z2.b
    public void W() {
        j0.I1(J0(), false, false, false, 7, null);
    }

    @Override // x2.n
    public int X(int width) {
        if (!p0.a(J0())) {
            n2();
            return L1().X(width);
        }
        u0 u0VarH1 = H1();
        Intrinsics.checkNotNull(u0VarH1);
        return u0VarH1.X(width);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public void Y0(long position, float zIndex, @Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) throws Throwable {
        s2(position, zIndex, layerBlock, null);
    }

    @Override // z2.b
    @Nullable
    public z2.b Z() {
        o0 layoutDelegate;
        j0 j0VarA0 = J0().A0();
        if (j0VarA0 == null || (layoutDelegate = j0VarA0.getLayoutDelegate()) == null) {
            return null;
        }
        return layoutDelegate.b();
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public final boolean getIsPlacedByParent() {
        return this.isPlacedByParent;
    }

    public final void e2() {
        this.layoutNodeLayoutDelegate.P(true);
    }

    @Override // x2.f0, x2.n
    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public Object getParentData() {
        return this.parentData;
    }

    @Override // z2.b
    public void g0() {
        this.layingOutChildren = true;
        getAlignmentLines().o();
        if (this.layoutPending) {
            m2();
        }
        if (this.layoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !n0().getIsPlacingForAlignment() && this.layoutPending)) {
            this.layoutPending = false;
            j0.e eVarG1 = G1();
            w2(j0.e.LayingOut);
            this.layoutNodeLayoutDelegate.O(false);
            j0 j0VarJ0 = J0();
            n0.b(j0VarJ0).getSnapshotObserver().e(j0VarJ0, false, this.layoutChildrenBlock);
            w2(eVarG1);
            if (n0().getIsPlacingForAlignment() && this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringPlacement()) {
                requestLayout();
            }
            this.layoutPendingForAlignment = false;
        }
        if (getAlignmentLines().getUsedDuringParentLayout()) {
            getAlignmentLines().q(true);
        }
        if (getAlignmentLines().getDirty() && getAlignmentLines().k()) {
            getAlignmentLines().n();
        }
        this.layingOutChildren = false;
    }

    public final void h2() {
        this.layoutPending = true;
        this.layoutPendingForAlignment = true;
    }

    public final void i2() {
        this.measurePending = true;
    }

    public final void l2() {
        if (this.layoutNodeLayoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            p1.c<j0> cVarI0 = J0().I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                j0 j0Var = j0VarArr[i6];
                o0 layoutDelegate = j0Var.getLayoutDelegate();
                if ((layoutDelegate.getCoordinatesAccessedDuringPlacement() || layoutDelegate.getCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.m()) {
                    j0.G1(j0Var, false, 1, null);
                }
                layoutDelegate.getMeasurePassDelegate().l2();
            }
        }
    }

    @Override // x2.n
    public int m0(int width) {
        if (!p0.a(J0())) {
            n2();
            return L1().m0(width);
        }
        u0 u0VarH1 = H1();
        Intrinsics.checkNotNull(u0VarH1);
        return u0VarH1.m0(width);
    }

    @Override // z2.b
    @NotNull
    public f1 n0() {
        return J0().X();
    }

    public final void o2() {
        this.placeOrder = Integer.MAX_VALUE;
        this.previousPlaceOrder = Integer.MAX_VALUE;
        y2(false);
    }

    public final void p2() {
        this.onNodePlacedCalled = true;
        j0 j0VarA0 = J0().A0();
        float zIndex = n0().getZIndex();
        j0 j0VarJ0 = J0();
        f1 f1VarW0 = j0VarJ0.w0();
        f1 f1VarX = j0VarJ0.X();
        while (f1VarW0 != f1VarX) {
            Intrinsics.checkNotNull(f1VarW0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            f0 f0Var = (f0) f1VarW0;
            zIndex += f0Var.getZIndex();
            f1VarW0 = f0Var.getWrapped();
        }
        if (zIndex != this.zIndex) {
            this.zIndex = zIndex;
            if (j0VarA0 != null) {
                j0VarA0.s1();
            }
            if (j0VarA0 != null) {
                j0VarA0.O0();
            }
        }
        if (getIsPlaced()) {
            J0().X().p3();
        } else {
            if (j0VarA0 != null) {
                j0VarA0.O0();
            }
            j2();
            if (this.relayoutWithoutParentInProgress && j0VarA0 != null) {
                j0.G1(j0VarA0, false, 1, null);
            }
        }
        if (j0VarA0 == null) {
            this.placeOrder = 0;
        } else if (!this.relayoutWithoutParentInProgress && j0VarA0.f0() == j0.e.LayingOut) {
            if (!(this.placeOrder == Integer.MAX_VALUE)) {
                w2.a.b("Place was called on a node which was placed already");
            }
            this.placeOrder = j0VarA0.getLayoutDelegate().getNextChildPlaceOrder();
            o0 layoutDelegate = j0VarA0.getLayoutDelegate();
            layoutDelegate.Y(layoutDelegate.getNextChildPlaceOrder() + 1);
        }
        g0();
    }

    @Override // z2.b
    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public z2.a getAlignmentLines() {
        return this.alignmentLines;
    }

    public final void q2(long constraints) {
        j0.e eVarG1 = G1();
        j0.e eVar = j0.e.Idle;
        if (!(eVarG1 == eVar)) {
            w2.a.b("layout state is not idle before measure starts");
        }
        this.performMeasureConstraints = constraints;
        j0.e eVar2 = j0.e.Measuring;
        w2(eVar2);
        this.measurePending = false;
        n0.b(J0()).getSnapshotObserver().g(J0(), false, this.performMeasureBlock);
        if (G1() == eVar2) {
            h2();
            w2(eVar);
        }
    }

    @Override // z2.b
    public void requestLayout() {
        j0.G1(J0(), false, 1, null);
    }

    @Override // x2.n
    public int s0(int height) {
        if (!p0.a(J0())) {
            n2();
            return L1().s0(height);
        }
        u0 u0VarH1 = H1();
        Intrinsics.checkNotNull(u0VarH1);
        return u0VarH1.s0(height);
    }

    @Override // x2.n
    public int t0(int height) {
        if (!p0.a(J0())) {
            n2();
            return L1().t0(height);
        }
        u0 u0VarH1 = H1();
        Intrinsics.checkNotNull(u0VarH1);
        return u0VarH1.t0(height);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final boolean t2(long constraints) throws Throwable {
        j0 j0VarJ0 = J0();
        try {
            if (J0().getIsDeactivated()) {
                w2.a.a("measure is called on a deactivated node");
            }
            r1 r1VarB = n0.b(J0());
            j0 j0VarA0 = J0().A0();
            boolean z5 = true;
            J0().N1(J0().getCanMultiMeasure() || (j0VarA0 != null && j0VarA0.getCanMultiMeasure()));
            if (!J0().m0() && x3.b.f(getMeasurementConstraints(), constraints)) {
                r1.K(r1VarB, J0(), false, 2, null);
                J0().L1();
                return false;
            }
            getAlignmentLines().s(false);
            x0(e.f23588l);
            this.measuredOnce = true;
            long jA = L1().a();
            d1(constraints);
            q2(constraints);
            if (x3.r.e(L1().a(), jA) && L1().getWidth() == getWidth() && L1().getHeight() == getHeight()) {
                z5 = false;
            }
            Z0(x3.r.c((((long) L1().getHeight()) & 4294967295L) | (((long) L1().getWidth()) << 32)));
            return z5;
        } catch (Throwable th) {
            j0VarJ0.M1(th);
            throw new KotlinNothingValueException();
        }
    }

    @Override // x2.c0
    @NotNull
    public androidx.compose.ui.layout.v u0(long constraints) throws Throwable {
        j0.g intrinsicsUsageByParent = J0().getIntrinsicsUsageByParent();
        j0.g gVar = j0.g.NotUsed;
        if (intrinsicsUsageByParent == gVar) {
            J0().E();
        }
        if (p0.a(J0())) {
            u0 u0VarH1 = H1();
            Intrinsics.checkNotNull(u0VarH1);
            u0VarH1.v2(gVar);
            u0VarH1.u0(constraints);
        }
        A2(J0());
        t2(constraints);
        return this;
    }

    public final void u2() {
        w0 w0Var;
        j0 j0VarA0;
        try {
            this.relayoutWithoutParentInProgress = true;
            if (!this.placedOnce) {
                w2.a.b("replace called on unplaced item");
            }
            boolean isPlaced = getIsPlaced();
            w0Var = this;
            try {
                w0Var.r2(this.lastPosition, this.lastZIndex, this.lastLayerBlock, this.lastExplicitLayer);
                if (isPlaced && !w0Var.onNodePlacedCalled && (j0VarA0 = w0Var.J0().A0()) != null) {
                    j0.G1(j0VarA0, false, 1, null);
                }
                w0Var.relayoutWithoutParentInProgress = false;
            } catch (Throwable th) {
                th = th;
                try {
                    w0Var.J0().M1(th);
                    throw new KotlinNothingValueException();
                } catch (Throwable th2) {
                    w0Var.relayoutWithoutParentInProgress = false;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            w0Var = this;
        }
    }

    @Override // z2.b
    /* JADX INFO: renamed from: v, reason: from getter */
    public boolean getIsPlaced() {
        return this.isPlaced;
    }

    public final void v2(boolean z5) {
        this.childDelegatesDirty = z5;
    }

    public final void w2(@NotNull j0.e eVar) {
        this.layoutNodeLayoutDelegate.R(eVar);
    }

    @Override // z2.b
    public void x0(@NotNull Function1<? super z2.b, Unit> block) {
        p1.c<j0> cVarI0 = J0().I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            block.invoke(j0VarArr[i6].getLayoutDelegate().b());
        }
    }

    @NotNull
    public final List<w0> x1() {
        J0().d2();
        if (!this.childDelegatesDirty) {
            return this._childDelegates.i();
        }
        j0 j0VarJ0 = J0();
        p1.c<w0> cVar = this._childDelegates;
        p1.c<j0> cVarI0 = j0VarJ0.I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (cVar.getSize() <= i6) {
                cVar.d(j0Var.getLayoutDelegate().getMeasurePassDelegate());
            } else {
                cVar.y(i6, j0Var.getLayoutDelegate().getMeasurePassDelegate());
            }
        }
        cVar.v(j0VarJ0.Q().size(), cVar.getSize());
        this.childDelegatesDirty = false;
        return this._childDelegates.i();
    }

    public final void x2(@NotNull j0.g gVar) {
        this.measuredByParent = gVar;
    }

    @Nullable
    public final x3.b y1() {
        if (this.measuredOnce) {
            return x3.b.a(getMeasurementConstraints());
        }
        return null;
    }

    public void y2(boolean z5) {
        this.isPlaced = z5;
    }

    public void z2(boolean z5) {
        this.isPlacedUnderMotionFrameOfReference = z5;
    }
}
