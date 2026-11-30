package p004i1;

import androidx.compose.ui.graphics.i0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: i1.e2, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000e\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010+\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u0010-\u001a\u00020\u0002\u0012\u0006\u0010.\u001a\u00020\u0002\u0012\u0006\u0010/\u001a\u00020\u0002\u0012\u0006\u00100\u001a\u00020\u0002\u0012\u0006\u00101\u001a\u00020\u0002\u0012\u0006\u00102\u001a\u00020\u0002¢\u0006\u0004\b3\u00104B©\u0002\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b3\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010:\u001a\u0004\bB\u0010<R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010<R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\bH\u0010<R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u0010:\u001a\u0004\bJ\u0010<R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010:\u001a\u0004\bL\u0010<R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bM\u0010:\u001a\u0004\bN\u0010<R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010:\u001a\u0004\bP\u0010<R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010<R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u0010:\u001a\u0004\bT\u0010<R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010:\u001a\u0004\b9\u0010<R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u0010:\u001a\u0004\bW\u0010<R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u0010:\u001a\u0004\bY\u0010<R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010:\u001a\u0004\b:\u0010<R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b[\u0010:\u001a\u0004\b\\\u0010<R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b]\u0010:\u001a\u0004\b^\u0010<R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b_\u0010:\u001a\u0004\b`\u0010<R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\ba\u0010:\u001a\u0004\bb\u0010<R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bc\u0010:\u001a\u0004\bc\u0010<R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010:\u001a\u0004\b_\u0010<R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bb\u0010:\u001a\u0004\bd\u0010<R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u0010:\u001a\u0004\ba\u0010<R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bd\u0010:\u001a\u0004\be\u0010<R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\be\u0010:\u001a\u0004\bf\u0010<R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\bg\u0010<R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\bh\u0010<R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bi\u0010:\u001a\u0004\bj\u0010<R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bk\u0010:\u001a\u0004\bl\u0010<R\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010:\u001a\u0004\bm\u0010<R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010:\u001a\u0004\bn\u0010<R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bo\u0010:\u001a\u0004\bp\u0010<R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bq\u0010:\u001a\u0004\br\u0010<R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010:\u001a\u0004\bs\u0010<R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010:\u001a\u0004\bt\u0010<R\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010:\u001a\u0004\bu\u0010<R\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bT\u0010:\u001a\u0004\bi\u0010<R\u0017\u0010*\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bv\u0010:\u001a\u0004\bk\u0010<R\u0017\u0010+\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bw\u0010:\u001a\u0004\bx\u0010<R\u0017\u0010,\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bf\u0010:\u001a\u0004\by\u0010<R\u0017\u0010-\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bg\u0010:\u001a\u0004\bo\u0010<R\u0017\u0010.\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\bq\u0010<R\u0017\u0010/\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010:\u001a\u0004\bz\u0010<R\u0017\u00100\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bt\u0010:\u001a\u0004\b{\u0010<R\u0017\u00101\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bu\u0010:\u001a\u0004\bv\u0010<R\u0017\u00102\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010:\u001a\u0004\bw\u0010<R&\u0010\u0081\u0001\u001a\u0004\u0018\u00010|8\u0000@\u0000X\u0080\u000e¢\u0006\u0013\n\u0004\bF\u0010}\u001a\u0004\b=\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0083\u0001\u001a\u0004\u0018\u00010|8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bJ\u0010}\u001a\u0004\bE\u0010~\"\u0006\b\u0082\u0001\u0010\u0080\u0001R'\u0010\u0085\u0001\u001a\u0004\u0018\u00010|8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bx\u0010}\u001a\u0004\bO\u0010~\"\u0006\b\u0084\u0001\u0010\u0080\u0001R'\u0010\u0087\u0001\u001a\u0004\u0018\u00010|8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\by\u0010}\u001a\u0004\bX\u0010~\"\u0006\b\u0086\u0001\u0010\u0080\u0001R*\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bY\u0010\u0089\u0001\u001a\u0005\b?\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bj\u0010\u0089\u0001\u001a\u0005\bG\u0010\u008a\u0001\"\u0006\b\u008e\u0001\u0010\u008c\u0001R*\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bm\u0010\u0091\u0001\u001a\u0005\bI\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R2\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u001e\n\u0005\bn\u0010\u0097\u0001\u0012\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\b]\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010£\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bp\u0010\u009f\u0001\u001a\u0005\bA\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R2\u0010ª\u0001\u001a\u0005\u0018\u00010¤\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u001e\n\u0005\br\u0010¥\u0001\u0012\u0006\b©\u0001\u0010\u009c\u0001\u001a\u0005\bC\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010°\u0001\u001a\u0005\u0018\u00010«\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bs\u0010¬\u0001\u001a\u0005\bK\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010¶\u0001\u001a\u0005\u0018\u00010±\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bl\u0010²\u0001\u001a\u0005\bM\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R*\u0010¼\u0001\u001a\u0005\u0018\u00010·\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b`\u0010¸\u0001\u001a\u0005\bS\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010Â\u0001\u001a\u0005\u0018\u00010½\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\\\u0010¾\u0001\u001a\u0005\bU\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R*\u0010È\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bN\u0010Ä\u0001\u001a\u0005\bV\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R*\u0010Î\u0001\u001a\u0005\u0018\u00010É\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bR\u0010Ê\u0001\u001a\u0005\bQ\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R*\u0010Ð\u0001\u001a\u0005\u0018\u00010É\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bz\u0010Ê\u0001\u001a\u0005\bZ\u0010Ë\u0001\"\u0006\bÏ\u0001\u0010Í\u0001R2\u0010×\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u001e\n\u0005\b{\u0010Ò\u0001\u0012\u0006\bÖ\u0001\u0010\u009c\u0001\u001a\u0005\b[\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001¨\u0006Ø\u0001"}, d2 = {"Li1/e2;", "", "Landroidx/compose/ui/graphics/i0;", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "surfaceBright", "surfaceDim", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "a", "J", "R", "()J", "b", "B", "c", "S", "d", "C", "e", "w", "f", "W", "g", "F", "h", "X", "i", "G", "j", "k0", "k", "L", "l", "l0", "m", "M", "n", "o", "y", "p", "a0", "q", "r", "j0", "s", "K", "t", "i0", "u", "x", "v", "z", "A", "P", "Q", "V", "D", "b0", "E", "h0", "c0", "d0", "H", "e0", "I", "f0", "g0", "T", "U", "N", "O", "Y", "Z", "m0", "n0", "Li1/q0;", "Li1/q0;", "()Li1/q0;", "o0", "(Li1/q0;)V", "defaultButtonColorsCached", "s0", "defaultElevatedButtonColorsCached", "x0", "defaultOutlinedButtonColorsCached", "C0", "defaultTextButtonColorsCached", "Li1/b1;", "Li1/b1;", "()Li1/b1;", "p0", "(Li1/b1;)V", "defaultCardColorsCached", "t0", "defaultElevatedCardColorsCached", "Li1/oc;", "Li1/oc;", "()Li1/oc;", "u0", "(Li1/oc;)V", "defaultFilterChipColorsCached", "Li1/yi;", "Li1/yi;", "()Li1/yi;", "F0", "(Li1/yi;)V", "getDefaultTopAppBarColorsCached$material3$annotations", "()V", "defaultTopAppBarColorsCached", "Li1/i1;", "Li1/i1;", "()Li1/i1;", "q0", "(Li1/i1;)V", "defaultCheckboxColorsCached", "Li1/d3;", "Li1/d3;", "()Li1/d3;", "r0", "(Li1/d3;)V", "getDefaultDatePickerColorsCached$material3$annotations", "defaultDatePickerColorsCached", "Li1/h7;", "Li1/h7;", "()Li1/h7;", "v0", "(Li1/h7;)V", "defaultIconButtonColorsCached", "Li1/g8;", "Li1/g8;", "()Li1/g8;", "w0", "(Li1/g8;)V", "defaultMenuItemColorsCached", "Li1/bc;", "Li1/bc;", "()Li1/bc;", "z0", "(Li1/bc;)V", "defaultSegmentedButtonColorsCached", "Li1/nd;", "Li1/nd;", "()Li1/nd;", "A0", "(Li1/nd;)V", "defaultSliderColorsCached", "Li1/hf;", "Li1/hf;", "()Li1/hf;", "B0", "(Li1/hf;)V", "defaultSwitchColorsCached", "Li1/nf;", "Li1/nf;", "()Li1/nf;", "y0", "(Li1/nf;)V", "defaultOutlinedTextFieldColorsCached", "D0", "defaultTextFieldColorsCached", "Li1/lg;", "Li1/lg;", "()Li1/lg;", "E0", "(Li1/lg;)V", "getDefaultTimePickerColorsCached$material3$annotations", "defaultTimePickerColorsCached", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColorScheme {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private final long outline;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private final long outlineVariant;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private final long scrim;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private final long surfaceBright;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    private final long surfaceDim;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    private final long surfaceContainer;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    private final long surfaceContainerHigh;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    private final long surfaceContainerHighest;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    private final long surfaceContainerLow;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    private final long surfaceContainerLowest;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    private final long primaryFixed;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    private final long primaryFixedDim;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final long onPrimaryFixed;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    private final long onPrimaryFixedVariant;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    private final long secondaryFixed;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    private final long secondaryFixedDim;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    private final long onSecondaryFixed;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    private final long onSecondaryFixedVariant;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    private final long tertiaryFixed;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
    private final long tertiaryFixedDim;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata and from toString */
    private final long onTertiaryFixed;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata and from toString */
    private final long onTertiaryFixedVariant;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @Nullable
    private q0 defaultButtonColorsCached;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @Nullable
    private q0 defaultElevatedButtonColorsCached;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @Nullable
    private q0 defaultOutlinedButtonColorsCached;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @Nullable
    private q0 defaultTextButtonColorsCached;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long primary;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b1 defaultCardColorsCached;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onPrimary;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b1 defaultElevatedCardColorsCached;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long primaryContainer;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private oc defaultFilterChipColorsCached;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString and from toString */
    private final long onPrimaryFixed;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private yi defaultTopAppBarColorsCached;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final long inversePrimary;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i1 defaultCheckboxColorsCached;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final long secondary;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private d3 defaultDatePickerColorsCached;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onSecondary;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h7 defaultIconButtonColorsCached;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final long secondaryContainer;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private g8 defaultMenuItemColorsCached;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onSecondaryContainer;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private bc defaultSegmentedButtonColorsCached;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final long tertiary;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private nd defaultSliderColorsCached;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onTertiary;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private hf defaultSwitchColorsCached;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final long tertiaryContainer;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private nf defaultOutlinedTextFieldColorsCached;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onTertiaryContainer;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private nf defaultTextFieldColorsCached;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final long background;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private lg defaultTimePickerColorsCached;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onBackground;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final long surface;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onSurface;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final long surfaceVariant;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onSurfaceVariant;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final long surfaceTint;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final long inverseSurface;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final long inverseOnSurface;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final long error;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onError;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final long errorContainer;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final long onErrorContainer;

    public /* synthetic */ ColorScheme(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final long getOnErrorContainer() {
        return this.onErrorContainer;
    }

    public final void A0(@Nullable nd ndVar) {
        this.defaultSliderColorsCached = ndVar;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final long getOnPrimary() {
        return this.onPrimary;
    }

    public final void B0(@Nullable hf hfVar) {
        this.defaultSwitchColorsCached = hfVar;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final long getOnPrimaryFixed() {
        return this.onPrimaryFixed;
    }

    public final void C0(@Nullable q0 q0Var) {
        this.defaultTextButtonColorsCached = q0Var;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final long getOnPrimaryFixed() {
        return this.onPrimaryFixed;
    }

    public final void D0(@Nullable nf nfVar) {
        this.defaultTextFieldColorsCached = nfVar;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final long getOnPrimaryFixedVariant() {
        return this.onPrimaryFixedVariant;
    }

    public final void E0(@Nullable lg lgVar) {
        this.defaultTimePickerColorsCached = lgVar;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final long getOnSecondary() {
        return this.onSecondary;
    }

    public final void F0(@Nullable yi yiVar) {
        this.defaultTopAppBarColorsCached = yiVar;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final long getOnSecondaryContainer() {
        return this.onSecondaryContainer;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final long getOnSecondaryFixed() {
        return this.onSecondaryFixed;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final long getOnSecondaryFixedVariant() {
        return this.onSecondaryFixedVariant;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final long getOnSurface() {
        return this.onSurface;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final long getOnSurfaceVariant() {
        return this.onSurfaceVariant;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final long getOnTertiary() {
        return this.onTertiary;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final long getOnTertiaryContainer() {
        return this.onTertiaryContainer;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final long getOnTertiaryFixed() {
        return this.onTertiaryFixed;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final long getOnTertiaryFixedVariant() {
        return this.onTertiaryFixedVariant;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final long getOutline() {
        return this.outline;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final long getOutlineVariant() {
        return this.outlineVariant;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final long getPrimaryContainer() {
        return this.primaryContainer;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final long getPrimaryFixed() {
        return this.primaryFixed;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final long getPrimaryFixedDim() {
        return this.primaryFixedDim;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final long getScrim() {
        return this.scrim;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final long getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final long getSecondaryContainer() {
        return this.secondaryContainer;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final long getSecondaryFixed() {
        return this.secondaryFixed;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final long getSecondaryFixedDim() {
        return this.secondaryFixedDim;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final long getSurface() {
        return this.surface;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final q0 getDefaultButtonColorsCached() {
        return this.defaultButtonColorsCached;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final long getSurfaceBright() {
        return this.surfaceBright;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final b1 getDefaultCardColorsCached() {
        return this.defaultCardColorsCached;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final long getSurfaceContainer() {
        return this.surfaceContainer;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final i1 getDefaultCheckboxColorsCached() {
        return this.defaultCheckboxColorsCached;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final long getSurfaceContainerHigh() {
        return this.surfaceContainerHigh;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final d3 getDefaultDatePickerColorsCached() {
        return this.defaultDatePickerColorsCached;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final long getSurfaceContainerHighest() {
        return this.surfaceContainerHighest;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final q0 getDefaultElevatedButtonColorsCached() {
        return this.defaultElevatedButtonColorsCached;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final long getSurfaceContainerLow() {
        return this.surfaceContainerLow;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final b1 getDefaultElevatedCardColorsCached() {
        return this.defaultElevatedCardColorsCached;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final long getSurfaceContainerLowest() {
        return this.surfaceContainerLowest;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final oc getDefaultFilterChipColorsCached() {
        return this.defaultFilterChipColorsCached;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final long getSurfaceDim() {
        return this.surfaceDim;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final h7 getDefaultIconButtonColorsCached() {
        return this.defaultIconButtonColorsCached;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final long getSurfaceTint() {
        return this.surfaceTint;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final g8 getDefaultMenuItemColorsCached() {
        return this.defaultMenuItemColorsCached;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final long getSurfaceVariant() {
        return this.surfaceVariant;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final q0 getDefaultOutlinedButtonColorsCached() {
        return this.defaultOutlinedButtonColorsCached;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final long getTertiary() {
        return this.tertiary;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final nf getDefaultOutlinedTextFieldColorsCached() {
        return this.defaultOutlinedTextFieldColorsCached;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final long getTertiaryContainer() {
        return this.tertiaryContainer;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final bc getDefaultSegmentedButtonColorsCached() {
        return this.defaultSegmentedButtonColorsCached;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final long getTertiaryFixed() {
        return this.tertiaryFixed;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final nd getDefaultSliderColorsCached() {
        return this.defaultSliderColorsCached;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final long getTertiaryFixedDim() {
        return this.tertiaryFixedDim;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final hf getDefaultSwitchColorsCached() {
        return this.defaultSwitchColorsCached;
    }

    public final void o0(@Nullable q0 q0Var) {
        this.defaultButtonColorsCached = q0Var;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final q0 getDefaultTextButtonColorsCached() {
        return this.defaultTextButtonColorsCached;
    }

    public final void p0(@Nullable b1 b1Var) {
        this.defaultCardColorsCached = b1Var;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final nf getDefaultTextFieldColorsCached() {
        return this.defaultTextFieldColorsCached;
    }

    public final void q0(@Nullable i1 i1Var) {
        this.defaultCheckboxColorsCached = i1Var;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final lg getDefaultTimePickerColorsCached() {
        return this.defaultTimePickerColorsCached;
    }

    public final void r0(@Nullable d3 d3Var) {
        this.defaultDatePickerColorsCached = d3Var;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final yi getDefaultTopAppBarColorsCached() {
        return this.defaultTopAppBarColorsCached;
    }

    public final void s0(@Nullable q0 q0Var) {
        this.defaultElevatedButtonColorsCached = q0Var;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getError() {
        return this.error;
    }

    public final void t0(@Nullable b1 b1Var) {
        this.defaultElevatedCardColorsCached = b1Var;
    }

    @NotNull
    public String toString() {
        return "ColorScheme(primary=" + ((Object) i0.z(this.primary)) + "onPrimary=" + ((Object) i0.z(this.onPrimary)) + "primaryContainer=" + ((Object) i0.z(this.primaryContainer)) + "onPrimaryContainer=" + ((Object) i0.z(this.onPrimaryFixed)) + "inversePrimary=" + ((Object) i0.z(this.inversePrimary)) + "secondary=" + ((Object) i0.z(this.secondary)) + "onSecondary=" + ((Object) i0.z(this.onSecondary)) + "secondaryContainer=" + ((Object) i0.z(this.secondaryContainer)) + "onSecondaryContainer=" + ((Object) i0.z(this.onSecondaryContainer)) + "tertiary=" + ((Object) i0.z(this.tertiary)) + "onTertiary=" + ((Object) i0.z(this.onTertiary)) + "tertiaryContainer=" + ((Object) i0.z(this.tertiaryContainer)) + "onTertiaryContainer=" + ((Object) i0.z(this.onTertiaryContainer)) + "background=" + ((Object) i0.z(this.background)) + "onBackground=" + ((Object) i0.z(this.onBackground)) + "surface=" + ((Object) i0.z(this.surface)) + "onSurface=" + ((Object) i0.z(this.onSurface)) + "surfaceVariant=" + ((Object) i0.z(this.surfaceVariant)) + "onSurfaceVariant=" + ((Object) i0.z(this.onSurfaceVariant)) + "surfaceTint=" + ((Object) i0.z(this.surfaceTint)) + "inverseSurface=" + ((Object) i0.z(this.inverseSurface)) + "inverseOnSurface=" + ((Object) i0.z(this.inverseOnSurface)) + "error=" + ((Object) i0.z(this.error)) + "onError=" + ((Object) i0.z(this.onError)) + "errorContainer=" + ((Object) i0.z(this.errorContainer)) + "onErrorContainer=" + ((Object) i0.z(this.onErrorContainer)) + "outline=" + ((Object) i0.z(this.outline)) + "outlineVariant=" + ((Object) i0.z(this.outlineVariant)) + "scrim=" + ((Object) i0.z(this.scrim)) + "surfaceBright=" + ((Object) i0.z(this.surfaceBright)) + "surfaceDim=" + ((Object) i0.z(this.surfaceDim)) + "surfaceContainer=" + ((Object) i0.z(this.surfaceContainer)) + "surfaceContainerHigh=" + ((Object) i0.z(this.surfaceContainerHigh)) + "surfaceContainerHighest=" + ((Object) i0.z(this.surfaceContainerHighest)) + "surfaceContainerLow=" + ((Object) i0.z(this.surfaceContainerLow)) + "surfaceContainerLowest=" + ((Object) i0.z(this.surfaceContainerLowest)) + "primaryFixed=" + ((Object) i0.z(this.primaryFixed)) + "primaryFixedDim=" + ((Object) i0.z(this.primaryFixedDim)) + "onPrimaryFixed=" + ((Object) i0.z(this.onPrimaryFixed)) + "onPrimaryFixedVariant=" + ((Object) i0.z(this.onPrimaryFixedVariant)) + "secondaryFixed=" + ((Object) i0.z(this.secondaryFixed)) + "secondaryFixedDim=" + ((Object) i0.z(this.secondaryFixedDim)) + "onSecondaryFixed=" + ((Object) i0.z(this.onSecondaryFixed)) + "onSecondaryFixedVariant=" + ((Object) i0.z(this.onSecondaryFixedVariant)) + "tertiaryFixed=" + ((Object) i0.z(this.tertiaryFixed)) + "tertiaryFixedDim=" + ((Object) i0.z(this.tertiaryFixedDim)) + "onTertiaryFixed=" + ((Object) i0.z(this.onTertiaryFixed)) + "onTertiaryFixedVariant=" + ((Object) i0.z(this.onTertiaryFixedVariant)) + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getErrorContainer() {
        return this.errorContainer;
    }

    public final void u0(@Nullable oc ocVar) {
        this.defaultFilterChipColorsCached = ocVar;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final long getInverseOnSurface() {
        return this.inverseOnSurface;
    }

    public final void v0(@Nullable h7 h7Var) {
        this.defaultIconButtonColorsCached = h7Var;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final long getInversePrimary() {
        return this.inversePrimary;
    }

    public final void w0(@Nullable g8 g8Var) {
        this.defaultMenuItemColorsCached = g8Var;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final long getInverseSurface() {
        return this.inverseSurface;
    }

    public final void x0(@Nullable q0 q0Var) {
        this.defaultOutlinedButtonColorsCached = q0Var;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final long getOnBackground() {
        return this.onBackground;
    }

    public final void y0(@Nullable nf nfVar) {
        this.defaultOutlinedTextFieldColorsCached = nfVar;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final long getOnError() {
        return this.onError;
    }

    public final void z0(@Nullable bc bcVar) {
        this.defaultSegmentedButtonColorsCached = bcVar;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use constructor with additional 'fixed' container roles.", replaceWith = @ReplaceWith(expression = "ColorScheme(primary,\nonPrimary,\nprimaryContainer,\nonPrimaryContainer,\ninversePrimary,\nsecondary,\nonSecondary,\nsecondaryContainer,\nonSecondaryContainer,\ntertiary,\nonTertiary,\ntertiaryContainer,\nonTertiaryContainer,\nbackground,\nonBackground,\nsurface,\nonSurface,\nsurfaceVariant,\nonSurfaceVariant,\nsurfaceTint,\ninverseSurface,\ninverseOnSurface,\nerror,\nonError,\nerrorContainer,\nonErrorContainer,\noutline,\noutlineVariant,\nscrim,\nsurfaceBright,\nsurfaceDim,\nsurfaceContainer,\nsurfaceContainerHigh,\nsurfaceContainerHighest,\nsurfaceContainerLow,\nsurfaceContainerLowest,)", imports = {}))
    public /* synthetic */ ColorScheme(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41);
    }

    private ColorScheme(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53) {
        this.primary = j6;
        this.onPrimary = j7;
        this.primaryContainer = j8;
        this.onPrimaryFixed = j9;
        this.inversePrimary = j10;
        this.secondary = j11;
        this.onSecondary = j12;
        this.secondaryContainer = j13;
        this.onSecondaryContainer = j14;
        this.tertiary = j15;
        this.onTertiary = j16;
        this.tertiaryContainer = j17;
        this.onTertiaryContainer = j18;
        this.background = j19;
        this.onBackground = j20;
        this.surface = j21;
        this.onSurface = j22;
        this.surfaceVariant = j23;
        this.onSurfaceVariant = j24;
        this.surfaceTint = j25;
        this.inverseSurface = j26;
        this.inverseOnSurface = j27;
        this.error = j28;
        this.onError = j29;
        this.errorContainer = j30;
        this.onErrorContainer = j31;
        this.outline = j32;
        this.outlineVariant = j33;
        this.scrim = j34;
        this.surfaceBright = j35;
        this.surfaceDim = j36;
        this.surfaceContainer = j37;
        this.surfaceContainerHigh = j38;
        this.surfaceContainerHighest = j39;
        this.surfaceContainerLow = j40;
        this.surfaceContainerLowest = j41;
        this.primaryFixed = j42;
        this.primaryFixedDim = j43;
        this.onPrimaryFixed = j44;
        this.onPrimaryFixedVariant = j45;
        this.secondaryFixed = j46;
        this.secondaryFixedDim = j47;
        this.onSecondaryFixed = j48;
        this.onSecondaryFixedVariant = j49;
        this.tertiaryFixed = j50;
        this.tertiaryFixedDim = j51;
        this.onTertiaryFixed = j52;
        this.onTertiaryFixedVariant = j53;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ColorScheme(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41) {
        i0.Companion companion = i0.INSTANCE;
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), null);
    }
}
