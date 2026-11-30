package z2;

import h2.MutableRect;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b!\u0018\u0000 º\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004»\u0002¼\u0002B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J=\u00100\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u00101JM\u00104\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105JE\u00106\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107JE\u00108\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u00107J%\u00109\u001a\u00020\t*\u0004\u0018\u00010\u000b2\u0006\u0010*\u001a\u00020)2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010;\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010AJ'\u0010E\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010C\u001a\u00020)2\u0006\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010L\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bO\u0010PJ\u001b\u0010Q\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\t¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0018H\u0010¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0018H&¢\u0006\u0004\bW\u0010VJ\u001f\u0010[\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020XH\u0014¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0018H\u0000¢\u0006\u0004\b]\u0010VJ\r\u0010^\u001a\u00020\u0018¢\u0006\u0004\b^\u0010VJ\r\u0010_\u001a\u00020\u0018¢\u0006\u0004\b_\u0010VJ:\u0010`\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u0019H\u0014¢\u0006\u0004\b`\u0010aJ'\u0010c\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\u001bH\u0014¢\u0006\u0004\bc\u0010dJ\r\u0010e\u001a\u00020\u0018¢\u0006\u0004\be\u0010VJB\u0010f\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010b\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bf\u0010\u001eJ\u001f\u0010g\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bg\u0010#J!\u0010h\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bh\u0010#J\r\u0010i\u001a\u00020\u0018¢\u0006\u0004\bi\u0010VJ2\u0010k\u001a\u00020\u00182\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\b\u0002\u0010j\u001a\u00020\t¢\u0006\u0004\bk\u0010lJ5\u0010m\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t¢\u0006\u0004\bm\u0010nJ7\u0010o\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\bo\u0010nJ\r\u0010q\u001a\u00020p¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020)2\u0006\u0010s\u001a\u00020)H\u0016¢\u0006\u0004\bt\u0010PJ\u0017\u0010v\u001a\u00020)2\u0006\u0010u\u001a\u00020)H\u0016¢\u0006\u0004\bv\u0010PJ\u0017\u0010x\u001a\u00020)2\u0006\u0010w\u001a\u00020)H\u0016¢\u0006\u0004\bx\u0010PJ\u0017\u0010y\u001a\u00020)2\u0006\u0010u\u001a\u00020)H\u0016¢\u0006\u0004\by\u0010PJ\u001f\u0010|\u001a\u00020)2\u0006\u0010z\u001a\u00020\u00032\u0006\u0010{\u001a\u00020)H\u0016¢\u0006\u0004\b|\u0010}J'\u0010~\u001a\u00020)2\u0006\u0010z\u001a\u00020\u00032\u0006\u0010{\u001a\u00020)2\u0006\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\b~\u0010\u007fJ\"\u0010\u0080\u0001\u001a\u00020\u00182\u0006\u0010z\u001a\u00020\u00032\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00182\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\"\u0010\u0084\u0001\u001a\u00020p2\u0006\u0010z\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u00020)2\u0006\u0010u\u001a\u00020)H\u0016¢\u0006\u0005\b\u0086\u0001\u0010PJ$\u0010\u0087\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010D\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J$\u0010\u0089\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010D\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J$\u0010\u008c\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0004¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u000f\u0010\u008e\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008e\u0001\u0010VJ\u000f\u0010\u008f\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008f\u0001\u0010VJ-\u0010\u0091\u0001\u001a\u00020\u00182\u0006\u0010L\u001a\u00020G2\u0006\u0010I\u001a\u00020\t2\t\b\u0002\u0010\u0090\u0001\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0095\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0006\b\u0095\u0001\u0010\u0094\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u0096\u0001\u0010VJ\u0011\u0010\u0097\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u0097\u0001\u0010VJ\u001b\u0010\u0099\u0001\u001a\u00020\u00002\u0007\u0010\u0098\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u000f\u0010\u009b\u0001\u001a\u00020\t¢\u0006\u0005\b\u009b\u0001\u0010TJ\u001c\u0010\u009e\u0001\u001a\u00030\u009c\u00012\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0004¢\u0006\u0005\b\u009e\u0001\u0010PJ$\u0010\u009f\u0001\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0004¢\u0006\u0006\b\u009f\u0001\u0010 \u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R(\u0010ª\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u0010T\"\u0006\b¨\u0001\u0010©\u0001R(\u0010®\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b«\u0001\u0010¦\u0001\u001a\u0005\b¬\u0001\u0010T\"\u0006\b\u00ad\u0001\u0010©\u0001R+\u0010µ\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R+\u0010¹\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010°\u0001\u001a\u0006\b·\u0001\u0010²\u0001\"\u0006\b¸\u0001\u0010´\u0001R\u0019\u0010»\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¦\u0001R\u0019\u0010½\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¦\u0001RN\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\u001a\u0010¾\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00198\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0005\bv\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Å\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001a\u0010É\u0001\u001a\u00030Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001c\u0010Ð\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R#\u0010Õ\u0001\u001a\f\u0012\u0005\u0012\u00030Ò\u0001\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R1\u0010\u0013\u001a\u00020\u00122\u0007\u0010¾\u0001\u001a\u00020\u00128\u0016@TX\u0096\u000e¢\u0006\u0018\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R1\u0010\u0015\u001a\u00020\u00142\u0007\u0010¾\u0001\u001a\u00020\u00148\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ë\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010á\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001b\u0010é\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R0\u0010ï\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u0018\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010î\u0001R\u001e\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R)\u0010ö\u0001\u001a\u00020\t2\u0007\u0010¾\u0001\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\bô\u0001\u0010¦\u0001\u001a\u0005\bõ\u0001\u0010TR/\u0010b\u001a\u0005\u0018\u00010÷\u00012\n\u0010¾\u0001\u001a\u0005\u0018\u00010÷\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\by\u0010è\u0001R\u0018\u0010þ\u0001\u001a\u00030û\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bü\u0001\u0010ý\u0001R,\u0010\u0081\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00180í\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R\u0017\u0010\u0084\u0002\u001a\u00020\u000b8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0018\u0010\u0087\u0002\u001a\u00030Æ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0017\u0010\u0089\u0002\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0002\u0010Þ\u0001R\u0017\u0010\u008b\u0002\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010Þ\u0001R\u0019\u0010\u008e\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0017\u0010\u0091\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002R\u0015\u0010\u0094\u0002\u001a\u00030\u0092\u00028F¢\u0006\b\u001a\u0006\b\u0093\u0002\u0010Ù\u0001R\u0018\u0010\u0098\u0002\u001a\u00030\u0095\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0019\u0010\u009a\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0099\u0002\u0010\u008d\u0002R\u0016\u0010\u009c\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0002\u0010TR\u0016\u0010\u009d\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010TR,\u0010¢\u0002\u001a\u00030Í\u00012\b\u0010¾\u0001\u001a\u00030Í\u00018P@PX\u0090\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002\"\u0006\b \u0002\u0010¡\u0002R0\u0010¨\u0002\u001a\u0005\u0018\u00010£\u00022\n\u0010¾\u0001\u001a\u0005\u0018\u00010£\u00028&@dX¦\u000e¢\u0006\u0010\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R\u001a\u0010¬\u0002\u001a\u0005\u0018\u00010©\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0002\u0010«\u0002R\u0016\u0010®\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\b\u00ad\u0002\u0010\u0090\u0002R\u0016\u0010°\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\b¯\u0002\u0010\u0090\u0002R\u0017\u0010³\u0002\u001a\u00020G8DX\u0084\u0004¢\u0006\b\u001a\u0006\b±\u0002\u0010²\u0002R\u0018\u0010¶\u0002\u001a\u00030´\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bµ\u0002\u0010Ù\u0001R\u0016\u0010¸\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b·\u0002\u0010TR\u0015\u0010\u009d\u0001\u001a\u00030\u009c\u00018F¢\u0006\b\u001a\u0006\b¹\u0002\u0010Ù\u0001¨\u0006½\u0002"}, d2 = {"Lz2/f1;", "Lz2/s0;", "Lx2/c0;", "Lx2/r;", "Lz2/s1;", "Lz2/j0;", "layoutNode", "<init>", "(Lz2/j0;)V", "", "includeTail", "Landroidx/compose/ui/e$c;", "a3", "(Z)Landroidx/compose/ui/e$c;", "Lz2/h1;", "type", "Y2", "(I)Z", "Lx3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Lk2/c;", "explicitLayer", "u3", "(JFLkotlin/jvm/functions/Function1;Lk2/c;)V", "Landroidx/compose/ui/graphics/c0;", "canvas", "graphicsLayer", "E2", "(Landroidx/compose/ui/graphics/c0;Lk2/c;)V", "invokeOnLayoutChange", "P3", "(Z)Z", "Lz2/f1$f;", "hitTestSource", "Lh2/e;", "pointerPosition", "Lz2/w;", "hitTestResult", "Lt2/o0;", "pointerType", "isInLayer", "b3", "(Landroidx/compose/ui/e$c;Lz2/f1$f;JLz2/w;IZ)V", "distanceFromEdge", "isHitInMinimumTouchTargetBetter", "s3", "(Landroidx/compose/ui/e$c;Lz2/f1$f;JLz2/w;IZFZ)V", "c3", "(Landroidx/compose/ui/e$c;Lz2/f1$f;JLz2/w;IZF)V", "G3", "g3", "(Landroidx/compose/ui/e$c;JI)Z", "H3", "(Lx2/r;)Lz2/f1;", "ancestor", "Landroidx/compose/ui/graphics/e1;", "matrix", "M3", "(Lz2/f1;[F)V", "L3", "offset", "includeMotionFrameOfReference", "z2", "(Lz2/f1;JZ)J", "Lh2/c;", "rect", "clipBounds", "y2", "(Lz2/f1;Lh2/c;Z)V", "bounds", "J2", "(Lh2/c;Z)V", "j3", "(J)J", "Z2", "(I)Landroidx/compose/ui/e$c;", "i3", "()Z", "e2", "()V", "F2", "", "width", "height", "n3", "(II)V", "k3", "o3", "r3", "Y0", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "V0", "(JFLk2/c;)V", "y3", "v3", "C2", "t3", "p3", "forceUpdateLayerParameters", "N3", "(Lkotlin/jvm/functions/Function1;Z)V", "d3", "(Lz2/f1$f;JLz2/w;IZ)V", "e3", "Lh2/g;", "K3", "()Lh2/g;", "relativeToScreen", "j", "relativeToLocal", "x", "relativeToWindow", "d0", "N", "sourceCoordinates", "relativeToSource", "b0", "(Lx2/r;J)J", "l0", "(Lx2/r;JZ)J", "a0", "(Lx2/r;[F)V", "o0", "([F)V", "M", "(Lx2/r;Z)Lh2/g;", "R", "I3", "(JZ)J", "H2", "Landroidx/compose/ui/graphics/i1;", "paint", "D2", "(Landroidx/compose/ui/graphics/c0;Landroidx/compose/ui/graphics/i1;)V", "m3", "q3", "clipToMinimumTouchTargetSize", "w3", "(Lh2/c;ZZ)V", "R3", "(J)Z", "h3", "f3", "l3", "other", "G2", "(Lz2/f1;)Lz2/f1;", "F3", "Lh2/k;", "minimumTouchTargetSize", "A2", "B2", "(JJ)F", "q", "Lz2/j0;", "J0", "()Lz2/j0;", "r", "Z", "getForcePlaceWithLookaheadOffset$ui_release", "A3", "(Z)V", "forcePlaceWithLookaheadOffset", "s", "M2", "z3", "forceMeasureWithLookaheadConstraints", "t", "Lz2/f1;", "V2", "()Lz2/f1;", "D3", "(Lz2/f1;)V", "wrapped", "u", "W2", "E3", "wrappedBy", "v", "released", "w", "isClipping", "value", "Lkotlin/jvm/functions/Function1;", "getLayerBlock", "()Lkotlin/jvm/functions/Function1;", "Lx3/d;", "y", "Lx3/d;", "layerDensity", "Lx3/t;", "z", "Lx3/t;", "layerLayoutDirection", "A", "F", "lastLayerAlpha", "Lx2/e0;", "B", "Lx2/e0;", "_measureResult", "Landroidx/collection/p0;", "Lx2/a;", "C", "Landroidx/collection/p0;", "oldAlignmentLines", "D", "J", "I1", "()J", "C3", "(J)V", "E", "X2", "()F", "setZIndex", "(F)V", "Lh2/c;", "_rectCache", "Lz2/c0;", "G", "Lz2/c0;", "layerPositionalProperties", "H", "Lk2/c;", "drawBlockParentLayer", "I", "Landroidx/compose/ui/graphics/c0;", "drawBlockCanvas", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "_drawBlock", "Lkotlin/Function0;", "K", "Lkotlin/jvm/functions/Function0;", "invalidateParentLayer", "L", "N2", "lastLayerDrawingWasSkipped", "Lz2/q1;", "Lz2/q1;", "P2", "()Lz2/q1;", "Lz2/t1;", "T2", "()Lz2/t1;", "snapshotObserver", "L2", "()Lkotlin/jvm/functions/Function2;", "drawBlock", "U2", "()Landroidx/compose/ui/e$c;", "tail", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "getDensity", "density", "Q1", "fontScale", "G1", "()Lz2/s0;", "parent", "p", "()Lx2/r;", "coordinates", "Lx3/r;", "a", "size", "Lz2/b;", "K2", "()Lz2/b;", "alignmentLinesOwner", "y1", "child", "B1", "hasMeasureResult", "isAttached", "C1", "()Lx2/e0;", "B3", "(Lx2/e0;)V", "measureResult", "Lz2/t0;", "Q2", "()Lz2/t0;", "setLookaheadDelegate", "(Lz2/t0;)V", "lookaheadDelegate", "", "g", "()Ljava/lang/Object;", "parentData", "Q", "parentLayoutCoordinates", "Y", "parentCoordinates", "S2", "()Lh2/c;", "rectCache", "Lx3/b;", "O2", "lastMeasurementConstraints", "p0", "isValidOwnerScope", "R2", "O", "f", "e", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 2 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 10 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 14 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 15 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 16 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 17 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 18 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 20 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 21 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1618:1\n106#1,5:1619\n111#1,4:1667\n106#1,9:1671\n117#1:1687\n106#1,5:1688\n111#1,8:1736\n117#1:1813\n106#1,5:1814\n111#1,8:1862\n117#1:1873\n106#1,5:1874\n111#1,8:1922\n117#1:1936\n106#1,5:1937\n111#1,8:1985\n450#2,6:1624\n460#2,2:1631\n462#2,8:1636\n470#2,9:1647\n479#2,8:1659\n450#2,6:1693\n460#2,2:1700\n462#2,8:1705\n470#2,9:1716\n479#2,8:1728\n450#2,5:1751\n455#2:1757\n460#2,2:1759\n462#2,8:1764\n470#2,9:1775\n479#2,8:1787\n450#2,6:1819\n460#2,2:1826\n462#2,8:1831\n470#2,9:1842\n479#2,8:1854\n450#2,6:1879\n460#2,2:1886\n462#2,8:1891\n470#2,9:1902\n479#2,8:1914\n450#2,6:1942\n460#2,2:1949\n462#2,8:1954\n470#2,9:1965\n479#2,8:1977\n450#2,5:2042\n455#2:2059\n460#2,2:2061\n462#2,8:2066\n470#2,9:2077\n479#2,8:2089\n223#2:2176\n224#2,8:2181\n236#2:2191\n210#2:2192\n211#2,6:2197\n450#2,6:2203\n460#2,2:2210\n462#2,8:2215\n470#2,9:2226\n479#2,8:2238\n218#2,3:2246\n247#3:1630\n247#3:1699\n247#3:1749\n247#3:1758\n247#3:1825\n247#3:1885\n247#3:1948\n247#3:2060\n247#3:2209\n240#4,3:1633\n243#4,3:1656\n240#4,3:1702\n243#4,3:1725\n240#4,3:1761\n243#4,3:1784\n240#4,3:1828\n243#4,3:1851\n240#4,3:1888\n243#4,3:1911\n240#4,3:1951\n243#4,3:1974\n240#4,3:2063\n243#4,3:2086\n240#4,3:2212\n243#4,3:2235\n1107#5:1644\n1085#5,2:1645\n1107#5:1713\n1085#5,2:1714\n1107#5:1772\n1085#5,2:1773\n1107#5:1839\n1085#5,2:1840\n1107#5:1899\n1085#5,2:1900\n1107#5:1962\n1085#5,2:1963\n1107#5:2074\n1085#5,2:2075\n1107#5:2223\n1085#5,2:2224\n216#6,2:1680\n30#7:1682\n30#7:1684\n80#8:1683\n80#8:1685\n60#8:2048\n60#8:2051\n70#8:2054\n70#8:2057\n60#8:2098\n70#8:2101\n60#8:2104\n70#8:2107\n60#8:2125\n70#8:2128\n85#8:2138\n90#8:2140\n85#8:2146\n90#8:2148\n60#8:2150\n70#8:2153\n85#8:2156\n90#8:2158\n85#8:2160\n90#8:2162\n85#8:2164\n90#8:2166\n60#8:2170\n70#8:2173\n60#8:2250\n70#8:2253\n53#8,3:2256\n60#8:2260\n70#8:2263\n53#8,3:2266\n60#8:2270\n70#8:2273\n60#8:2277\n70#8:2281\n60#8:2283\n70#8:2286\n86#9:1686\n102#9:1744\n102#9:1748\n102#9:1750\n106#9:1806\n106#9:1812\n154#9:1871\n154#9:1872\n86#9:1934\n106#9:1935\n82#9:2025\n82#9:2037\n82#9:2040\n94#9:2041\n82#9:2175\n94#9:2189\n94#9:2190\n683#10,3:1745\n686#10,3:1795\n1#11:1756\n57#12,4:1798\n57#12,4:1802\n103#12,4:1930\n103#12,4:1993\n78#12,5:1997\n57#12,4:2002\n57#12,4:2109\n57#12,4:2113\n57#12,4:2117\n57#12,4:2129\n57#12,4:2133\n57#12,4:2141\n57#12,4:2177\n57#12,4:2193\n604#13,5:1807\n610#13:1870\n139#14:2006\n139#14:2007\n92#15,9:2008\n113#15,8:2017\n121#15,2:2026\n100#15:2028\n113#15,8:2029\n121#15,2:2038\n65#16:2047\n65#16:2050\n69#16:2053\n69#16:2056\n150#16:2121\n150#16:2122\n65#16:2124\n69#16:2127\n65#16:2169\n69#16:2172\n65#16:2249\n69#16:2252\n65#16:2282\n69#16:2285\n22#17:2049\n22#17:2052\n22#17:2055\n22#17:2058\n22#17:2099\n22#17:2102\n22#17:2105\n22#17:2108\n22#17:2126\n22#17:2151\n22#17:2154\n22#17:2171\n22#17:2174\n22#17:2251\n22#17:2254\n22#17:2261\n22#17:2264\n22#17:2271\n22#17:2274\n22#17:2278\n22#17:2284\n57#18:2097\n61#18:2100\n57#18:2103\n61#18:2106\n57#18:2149\n61#18:2152\n57#18:2259\n61#18:2262\n57#18:2269\n61#18:2272\n63#18:2275\n57#18:2276\n65#18:2279\n61#18:2280\n273#19:2123\n266#19,2:2167\n30#19:2255\n54#20:2137\n59#20:2139\n54#20:2145\n59#20:2147\n54#20:2155\n59#20:2157\n54#20:2159\n59#20:2161\n54#20:2163\n59#20:2165\n33#21:2265\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n117#1:1619,5\n117#1:1667,4\n125#1:1671,9\n244#1:1687\n244#1:1688,5\n244#1:1736,8\n319#1:1813\n319#1:1814,5\n319#1:1862,8\n326#1:1873\n326#1:1874,5\n326#1:1922,8\n469#1:1936\n469#1:1937,5\n469#1:1985,8\n117#1:1624,6\n117#1:1631,2\n117#1:1636,8\n117#1:1647,9\n117#1:1659,8\n244#1:1693,6\n244#1:1700,2\n244#1:1705,8\n244#1:1716,9\n244#1:1728,8\n266#1:1751,5\n266#1:1757\n266#1:1759,2\n266#1:1764,8\n266#1:1775,9\n266#1:1787,8\n319#1:1819,6\n319#1:1826,2\n319#1:1831,8\n319#1:1842,9\n319#1:1854,8\n326#1:1879,6\n326#1:1886,2\n326#1:1891,8\n326#1:1902,9\n326#1:1914,8\n469#1:1942,6\n469#1:1949,2\n469#1:1954,8\n469#1:1965,9\n469#1:1977,8\n869#1:2042,5\n869#1:2059\n869#1:2061,2\n869#1:2066,8\n869#1:2077,9\n869#1:2089,8\n1314#1:2176\n1314#1:2181,8\n1350#1:2191\n1350#1:2192\n1350#1:2197,6\n1350#1:2203,6\n1350#1:2210,2\n1350#1:2215,8\n1350#1:2226,9\n1350#1:2238,8\n1350#1:2246,3\n117#1:1630\n244#1:1699\n265#1:1749\n266#1:1758\n319#1:1825\n326#1:1885\n469#1:1948\n869#1:2060\n1350#1:2209\n117#1:1633,3\n117#1:1656,3\n244#1:1702,3\n244#1:1725,3\n266#1:1761,3\n266#1:1784,3\n319#1:1828,3\n319#1:1851,3\n326#1:1888,3\n326#1:1911,3\n469#1:1951,3\n469#1:1974,3\n869#1:2063,3\n869#1:2086,3\n1350#1:2212,3\n1350#1:2235,3\n117#1:1644\n117#1:1645,2\n244#1:1713\n244#1:1714,2\n266#1:1772\n266#1:1773,2\n319#1:1839\n319#1:1840,2\n326#1:1899\n326#1:1900,2\n469#1:1962\n469#1:1963,2\n869#1:2074\n869#1:2075,2\n1350#1:2223\n1350#1:2224,2\n197#1:1680,2\n233#1:1682\n240#1:1684\n233#1:1683\n240#1:1685\n872#1:2048\n873#1:2051\n874#1:2054\n875#1:2057\n907#1:2098\n908#1:2101\n909#1:2104\n910#1:2107\n1023#1:2125\n1023#1:2128\n1069#1:2138\n1070#1:2140\n1171#1:2146\n1172#1:2148\n1220#1:2150\n1221#1:2153\n1225#1:2156\n1226#1:2158\n1229#1:2160\n1229#1:2162\n1264#1:2164\n1264#1:2166\n1285#1:2170\n1286#1:2173\n1359#1:2250\n1361#1:2253\n1364#1:2256,3\n1373#1:2260\n1374#1:2263\n1375#1:2266,3\n1388#1:2270\n1389#1:2273\n1395#1:2277\n1395#1:2281\n1399#1:2283\n1399#1:2286\n244#1:1686\n258#1:1744\n265#1:1748\n266#1:1750\n317#1:1806\n319#1:1812\n325#1:1871\n326#1:1872\n455#1:1934\n469#1:1935\n709#1:2025\n796#1:2037\n840#1:2040\n869#1:2041\n1314#1:2175\n1344#1:2189\n1350#1:2190\n264#1:1745,3\n264#1:1795,3\n283#1:1798,4\n290#1:1802,4\n359#1:1930,4\n512#1:1993,4\n572#1:1997,5\n601#1:2002,4\n929#1:2109,4\n937#1:2113,4\n944#1:2117,4\n1058#1:2129,4\n1059#1:2133,4\n1113#1:2141,4\n1314#1:2177,4\n1350#1:2193,4\n318#1:1807,5\n318#1:1870\n655#1:2006\n680#1:2007\n708#1:2008,9\n708#1:2017,8\n708#1:2026,2\n795#1:2028\n795#1:2029,8\n795#1:2038,2\n872#1:2047\n873#1:2050\n874#1:2053\n875#1:2056\n980#1:2121\n978#1:2122\n1023#1:2124\n1023#1:2127\n1285#1:2169\n1286#1:2172\n1359#1:2249\n1361#1:2252\n1399#1:2282\n1399#1:2285\n872#1:2049\n873#1:2052\n874#1:2055\n875#1:2058\n907#1:2099\n908#1:2102\n909#1:2105\n910#1:2108\n1023#1:2126\n1220#1:2151\n1221#1:2154\n1285#1:2171\n1286#1:2174\n1359#1:2251\n1361#1:2254\n1373#1:2261\n1374#1:2264\n1388#1:2271\n1389#1:2274\n1395#1:2278\n1399#1:2284\n907#1:2097\n908#1:2100\n909#1:2103\n910#1:2106\n1220#1:2149\n1221#1:2152\n1373#1:2259\n1374#1:2262\n1388#1:2269\n1389#1:2272\n1395#1:2275\n1395#1:2276\n1395#1:2279\n1395#1:2280\n1022#1:2123\n1273#1:2167,2\n1364#1:2255\n1069#1:2137\n1070#1:2139\n1171#1:2145\n1172#1:2147\n1225#1:2155\n1226#1:2157\n1229#1:2159\n1229#1:2161\n1264#1:2163\n1264#1:2165\n1375#1:2265\n*E\n"})
public abstract class f1 extends s0 implements x2.c0, x2.r, s1 {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Function1<f1, Unit> Q = d.f23319l;

    @NotNull
    private static final Function1<f1, Unit> R = c.f23318l;

    @NotNull
    private static final androidx.compose.ui.graphics.s1 S = new androidx.compose.ui.graphics.s1();

    @NotNull
    private static final c0 T = new c0();

    @NotNull
    private static final float[] V = androidx.compose.ui.graphics.e1.c(null, 1, null);

    @NotNull
    private static final f W = new a();

    @NotNull
    private static final f X = new b();

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private x2.e0 _measureResult;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    private androidx.collection.p0<x2.a> oldAlignmentLines;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private float zIndex;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    private MutableRect _rectCache;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @Nullable
    private c0 layerPositionalProperties;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @Nullable
    private k2.c drawBlockParentLayer;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @Nullable
    private androidx.compose.ui.graphics.c0 drawBlockCanvas;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @Nullable
    private Function2<? super androidx.compose.ui.graphics.c0, ? super k2.c, Unit> _drawBlock;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean lastLayerDrawingWasSkipped;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @Nullable
    private q1 layer;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @Nullable
    private k2.c explicitLayer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layoutNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean forcePlaceWithLookaheadOffset;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean forceMeasureWithLookaheadConstraints;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f1 wrapped;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f1 wrappedBy;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean released;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isClipping;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.d layerDensity = getLayoutNode().getDensity();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.t layerLayoutDirection = getLayoutNode().getLayoutDirection();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float lastLayerAlpha = 0.8f;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private long position = x3.n.INSTANCE.b();

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> invalidateParentLayer = new i();

    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"z2/f1$a", "Lz2/f1$f;", "Lz2/h1;", "Lz2/x1;", "a", "()I", "Landroidx/compose/ui/e$c;", "node", "", "c", "(Landroidx/compose/ui/e$c;)Z", "Lz2/j0;", "parentLayoutNode", "d", "(Lz2/j0;)Z", "layoutNode", "Lh2/e;", "pointerPosition", "Lz2/w;", "hitTestResult", "Lt2/o0;", "pointerType", "isInLayer", "", "b", "(Lz2/j0;JLz2/w;IZ)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1618:1\n94#2:1619\n94#2:1620\n450#3,6:1621\n460#3,2:1628\n462#3,8:1633\n470#3,9:1644\n479#3,8:1656\n247#4:1627\n240#5,3:1630\n243#5,3:1653\n1107#6:1641\n1085#6,2:1642\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n*L\n1492#1:1619\n1495#1:1620\n1495#1:1621,6\n1495#1:1628,2\n1495#1:1633,8\n1495#1:1644,9\n1495#1:1656,8\n1495#1:1627\n1495#1:1630,3\n1495#1:1653,3\n1495#1:1641\n1495#1:1642,2\n*E\n"})
    public static final class a implements f {
        a() {
        }

        @Override // z2.f1.f
        public int a() {
            return h1.a(16);
        }

        @Override // z2.f1.f
        public void b(j0 layoutNode, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
            layoutNode.J0(pointerPosition, hitTestResult, pointerType, isInLayer);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v7 */
        /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
            	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
            	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
            */
        @Override // z2.f1.f
        public boolean c(androidx.compose.ui.e.c r9) {
            /*
                r8 = this;
                r8 = 16
                int r0 = z2.h1.a(r8)
                r1 = 0
                r2 = r1
            L8:
                r3 = 0
                if (r9 == 0) goto L5a
                boolean r4 = r9 instanceof z2.x1
                r5 = 1
                if (r4 == 0) goto L19
                z2.x1 r9 = (z2.x1) r9
                boolean r9 = r9.W()
                if (r9 == 0) goto L55
                return r5
            L19:
                int r4 = r9.getKindSet()
                r4 = r4 & r0
                if (r4 == 0) goto L55
                boolean r4 = r9 instanceof z2.m
                if (r4 == 0) goto L55
                r4 = r9
                z2.m r4 = (z2.m) r4
                androidx.compose.ui.e$c r4 = r4.getDelegate()
                r6 = r3
            L2c:
                if (r4 == 0) goto L52
                int r7 = r4.getKindSet()
                r7 = r7 & r0
                if (r7 == 0) goto L4d
                int r6 = r6 + 1
                if (r6 != r5) goto L3b
                r9 = r4
                goto L4d
            L3b:
                if (r2 != 0) goto L44
                p1.c r2 = new p1.c
                androidx.compose.ui.e$c[] r7 = new androidx.compose.ui.e.c[r8]
                r2.<init>(r7, r3)
            L44:
                if (r9 == 0) goto L4a
                r2.d(r9)
                r9 = r1
            L4a:
                r2.d(r4)
            L4d:
                androidx.compose.ui.e$c r4 = r4.getChild()
                goto L2c
            L52:
                if (r6 != r5) goto L55
                goto L8
            L55:
                androidx.compose.ui.e$c r9 = z2.k.b(r2)
                goto L8
            L5a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: z2.f1.a.c(androidx.compose.ui.e$c):boolean");
        }

        @Override // z2.f1.f
        public boolean d(j0 parentLayoutNode) {
            return true;
        }
    }

    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"z2/f1$b", "Lz2/f1$f;", "Lz2/h1;", "Lz2/c2;", "a", "()I", "Landroidx/compose/ui/e$c;", "node", "", "c", "(Landroidx/compose/ui/e$c;)Z", "Lz2/j0;", "parentLayoutNode", "d", "(Lz2/j0;)Z", "layoutNode", "Lh2/e;", "pointerPosition", "Lz2/w;", "hitTestResult", "Lt2/o0;", "pointerType", "isInLayer", "", "b", "(Lz2/j0;JLz2/w;IZ)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1618:1\n90#2:1619\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n*L\n1515#1:1619\n*E\n"})
    public static final class b implements f {
        b() {
        }

        @Override // z2.f1.f
        public int a() {
            return h1.a(8);
        }

        @Override // z2.f1.f
        public void b(j0 layoutNode, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
            layoutNode.L0(pointerPosition, hitTestResult, pointerType, isInLayer);
        }

        @Override // z2.f1.f
        public boolean c(androidx.compose.ui.e.c node) {
            return false;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // z2.f1.f
        public boolean d(j0 parentLayoutNode) throws KotlinNothingValueException {
            p002g3.o oVarD = parentLayoutNode.d();
            boolean z5 = false;
            if (oVarD != null && oVarD.getIsClearingSemantics()) {
                z5 = true;
            }
            return !z5;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/f1;", "coordinator", "", "a", "(Lz2/f1;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<f1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f23318l = new c();

        c() {
            super(1);
        }

        public final void a(f1 f1Var) {
            q1 layer = f1Var.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((f1) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/f1;", "coordinator", "", "a", "(Lz2/f1;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<f1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f23319l = new d();

        d() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(f1 f1Var) throws KotlinNothingValueException {
            if (f1Var.p0() && f1.Q3(f1Var, false, 1, null)) {
                j0 layoutNode = f1Var.getLayoutNode();
                o0 layoutDelegate = layoutNode.getLayoutDelegate();
                if (layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
                    if (layoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || layoutDelegate.getCoordinatesAccessedDuringPlacement()) {
                        j0.G1(layoutNode, false, 1, null);
                    }
                    layoutDelegate.getMeasurePassDelegate().l2();
                }
                layoutNode.q1();
                r1 r1VarB = n0.b(layoutNode);
                h3.b rectManager = r1VarB.getRectManager();
                if (f1Var == layoutNode.w0()) {
                    rectManager.m(layoutNode, false);
                    rectManager.k(layoutNode);
                } else {
                    rectManager.l(layoutNode);
                }
                if (layoutNode.getGloballyPositionedObservers() > 0) {
                    r1VarB.y(layoutNode);
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((f1) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: z2.f1$e, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lz2/f1$e;", "", "<init>", "()V", "Lz2/f1$f;", "PointerInputSource", "Lz2/f1$f;", "a", "()Lz2/f1$f;", "SemanticsSource", "b", "", "ExpectAttachedLayoutCoordinates", "Ljava/lang/String;", "UnmeasuredError", "Lkotlin/Function1;", "Lz2/f1;", "", "onCommitAffectingLayerParams", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLayer", "Landroidx/compose/ui/graphics/s1;", "graphicsLayerScope", "Landroidx/compose/ui/graphics/s1;", "Lz2/c0;", "tmpLayerPositionalProperties", "Lz2/c0;", "Landroidx/compose/ui/graphics/e1;", "tmpMatrix", "[F", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a() {
            return f1.W;
        }

        @NotNull
        public final f b() {
            return f1.X;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lz2/f1$f;", "", "Lz2/h1;", "a", "()I", "Landroidx/compose/ui/e$c;", "node", "", "c", "(Landroidx/compose/ui/e$c;)Z", "Lz2/j0;", "parentLayoutNode", "d", "(Lz2/j0;)Z", "layoutNode", "Lh2/e;", "pointerPosition", "Lz2/w;", "hitTestResult", "Lt2/o0;", "pointerType", "isInLayer", "", "b", "(Lz2/j0;JLz2/w;IZ)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface f {
        int a();

        void b(@NotNull j0 layoutNode, long pointerPosition, @NotNull w hitTestResult, int pointerType, boolean isInLayer);

        boolean c(@NotNull androidx.compose.ui.e.c node);

        boolean d(@NotNull j0 parentLayoutNode);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/c0;", "canvas", "Lk2/c;", "parentLayer", "", "a", "(Landroidx/compose/ui/graphics/c0;Lk2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function2<androidx.compose.ui.graphics.c0, k2.c, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f23321p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Function0<Unit> function0) {
            super(2);
            this.f23321p = function0;
        }

        public final void a(androidx.compose.ui.graphics.c0 c0Var, k2.c cVar) {
            if (!f1.this.getLayoutNode().v()) {
                f1.this.lastLayerDrawingWasSkipped = true;
                return;
            }
            f1.this.drawBlockCanvas = c0Var;
            f1.this.drawBlockParentLayer = cVar;
            f1.this.T2().i(f1.this, f1.R, this.f23321p);
            f1.this.lastLayerDrawingWasSkipped = false;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((androidx.compose.ui.graphics.c0) obj, (k2.c) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends Lambda implements Function0<Unit> {
        h() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m79invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m79invoke() {
            f1 f1Var = f1.this;
            androidx.compose.ui.graphics.c0 c0Var = f1Var.drawBlockCanvas;
            Intrinsics.checkNotNull(c0Var);
            f1Var.E2(c0Var, f1.this.drawBlockParentLayer);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i extends Lambda implements Function0<Unit> {
        i() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m80invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m80invoke() {
            f1 wrappedBy = f1.this.getWrappedBy();
            if (wrappedBy != null) {
                wrappedBy.f3();
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1618:1\n82#2:1619\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n*L\n747#1:1619\n*E\n"})
    static final class j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e.c f23325p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f23326q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f23327r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ w f23328s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f23329t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f23330u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ float f23331v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f23332w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(androidx.compose.ui.e.c cVar, f fVar, long j6, w wVar, int i6, boolean z5, float f6, boolean z6) {
            super(0);
            this.f23325p = cVar;
            this.f23326q = fVar;
            this.f23327r = j6;
            this.f23328s = wVar;
            this.f23329t = i6;
            this.f23330u = z5;
            this.f23331v = f6;
            this.f23332w = z6;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m81invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m81invoke() {
            f1.this.s3(g1.d(this.f23325p, this.f23326q.a(), h1.a(2)), this.f23326q, this.f23327r, this.f23328s, this.f23329t, this.f23330u, this.f23331v, this.f23332w);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$speculativeHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1618:1\n82#2:1619\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$speculativeHit$1\n*L\n828#1:1619\n*E\n"})
    static final class k extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e.c f23334p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f23335q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f23336r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ w f23337s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f23338t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f23339u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ float f23340v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(androidx.compose.ui.e.c cVar, f fVar, long j6, w wVar, int i6, boolean z5, float f6) {
            super(0);
            this.f23334p = cVar;
            this.f23335q = fVar;
            this.f23336r = j6;
            this.f23337s = wVar;
            this.f23338t = i6;
            this.f23339u = z5;
            this.f23340v = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m82invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m82invoke() {
            f1.this.s3(g1.d(this.f23334p, this.f23335q.a(), h1.a(2)), this.f23335q, this.f23336r, this.f23337s, this.f23338t, this.f23339u, this.f23340v, false);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.graphics.x0, Unit> f23341l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super androidx.compose.ui.graphics.x0, Unit> function1) {
            super(0);
            this.f23341l = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m83invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m83invoke() {
            this.f23341l.invoke(f1.S);
            f1.S.a0();
        }
    }

    public f1(@NotNull j0 j0Var) {
        this.layoutNode = j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E2(androidx.compose.ui.graphics.c0 canvas, k2.c graphicsLayer) {
        androidx.compose.ui.e.c cVarZ2 = Z2(h1.a(4));
        if (cVarZ2 == null) {
            t3(canvas, graphicsLayer);
        } else {
            getLayoutNode().k0().g(canvas, x3.s.d(a()), this, cVarZ2, graphicsLayer);
        }
    }

    private final void G3(androidx.compose.ui.e.c cVar, f fVar, long j6, w wVar, int i6, boolean z5, float f6) {
        if (cVar == null) {
            e3(fVar, j6, wVar, i6, z5);
        } else if (fVar.c(cVar)) {
            wVar.x(cVar, f6, z5, new k(cVar, fVar, j6, wVar, i6, z5, f6));
        } else {
            s3(g1.d(cVar, fVar.a(), h1.a(2)), fVar, j6, wVar, i6, z5, f6, false);
        }
    }

    private final f1 H3(x2.r rVar) {
        f1 f1VarB;
        x2.a0 a0Var = rVar instanceof x2.a0 ? (x2.a0) rVar : null;
        if (a0Var != null && (f1VarB = a0Var.b()) != null) {
            return f1VarB;
        }
        Intrinsics.checkNotNull(rVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (f1) rVar;
    }

    public static /* synthetic */ long I2(f1 f1Var, long j6, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        return f1Var.H2(j6, z5);
    }

    private final void J2(MutableRect bounds, boolean clipBounds) {
        float fI = x3.n.i(getPosition());
        bounds.i(bounds.getLeft() - fI);
        bounds.j(bounds.getRight() - fI);
        float fJ = x3.n.j(getPosition());
        bounds.k(bounds.getTop() - fJ);
        bounds.h(bounds.getBottom() - fJ);
        q1 q1Var = this.layer;
        if (q1Var != null) {
            q1Var.d(bounds, true);
            if (this.isClipping && clipBounds) {
                bounds.e(0.0f, 0.0f, (int) (a() >> 32), (int) (a() & 4294967295L));
                bounds.f();
            }
        }
    }

    public static /* synthetic */ long J3(f1 f1Var, long j6, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        return f1Var.I3(j6, z5);
    }

    private final Function2<androidx.compose.ui.graphics.c0, k2.c, Unit> L2() {
        Function2 function2 = this._drawBlock;
        if (function2 != null) {
            return function2;
        }
        g gVar = new g(new h());
        this._drawBlock = gVar;
        return gVar;
    }

    private final void L3(f1 ancestor, float[] matrix) {
        if (Intrinsics.areEqual(ancestor, this)) {
            return;
        }
        f1 f1Var = this.wrappedBy;
        Intrinsics.checkNotNull(f1Var);
        f1Var.L3(ancestor, matrix);
        if (!x3.n.h(getPosition(), x3.n.INSTANCE.b())) {
            float[] fArr = V;
            androidx.compose.ui.graphics.e1.i(fArr);
            androidx.compose.ui.graphics.e1.q(fArr, -x3.n.i(getPosition()), -x3.n.j(getPosition()), 0.0f, 4, null);
            androidx.compose.ui.graphics.e1.n(matrix, fArr);
        }
        q1 q1Var = this.layer;
        if (q1Var != null) {
            q1Var.i(matrix);
        }
    }

    private final void M3(f1 ancestor, float[] matrix) {
        while (!Intrinsics.areEqual(this, ancestor)) {
            q1 q1Var = this.layer;
            if (q1Var != null) {
                q1Var.a(matrix);
            }
            long position = this.getPosition();
            if (!x3.n.h(position, x3.n.INSTANCE.b())) {
                float[] fArr = V;
                androidx.compose.ui.graphics.e1.i(fArr);
                androidx.compose.ui.graphics.e1.q(fArr, x3.n.i(position), x3.n.j(position), 0.0f, 4, null);
                androidx.compose.ui.graphics.e1.n(matrix, fArr);
            }
            this = this.wrappedBy;
            Intrinsics.checkNotNull(this);
        }
    }

    public static /* synthetic */ void O3(f1 f1Var, Function1 function1, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        f1Var.N3(function1, z5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final boolean P3(boolean invokeOnLayoutChange) throws KotlinNothingValueException {
        r1 owner;
        if (this.explicitLayer != null) {
            return false;
        }
        q1 q1Var = this.layer;
        if (q1Var == null) {
            if (!(this.layerBlock == null)) {
                w2.a.b("null layer with a non-null layerBlock");
            }
            return false;
        }
        Function1<? super androidx.compose.ui.graphics.x0, Unit> function1 = this.layerBlock;
        if (function1 == null) {
            w2.a.c("updateLayerParameters requires a non-null layerBlock");
            throw new KotlinNothingValueException();
        }
        androidx.compose.ui.graphics.s1 s1Var = S;
        s1Var.W();
        s1Var.X(getLayoutNode().getDensity());
        s1Var.Y(getLayoutNode().getLayoutDirection());
        s1Var.Z(x3.s.d(a()));
        T2().i(this, Q, new l(function1));
        c0 c0Var = this.layerPositionalProperties;
        if (c0Var == null) {
            c0Var = new c0();
            this.layerPositionalProperties = c0Var;
        }
        c0 c0Var2 = T;
        c0Var2.b(c0Var);
        c0Var.a(s1Var);
        q1Var.h(s1Var);
        boolean z5 = this.isClipping;
        this.isClipping = s1Var.getClip();
        this.lastLayerAlpha = s1Var.getAlpha();
        boolean zC = c0Var2.c(c0Var);
        boolean z6 = !zC;
        if (invokeOnLayoutChange && ((!zC || z5 != this.isClipping) && (owner = getLayoutNode().getOwner()) != null)) {
            owner.e(getLayoutNode());
        }
        return z6;
    }

    static /* synthetic */ boolean Q3(f1 f1Var, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        return f1Var.P3(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t1 T2() {
        return n0.b(getLayoutNode()).getSnapshotObserver();
    }

    private final boolean Y2(int type) {
        androidx.compose.ui.e.c cVarA3 = a3(i1.i(type));
        return cVarA3 != null && z2.k.g(cVarA3, type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.e.c a3(boolean includeTail) {
        androidx.compose.ui.e.c cVarU2;
        if (getLayoutNode().w0() == this) {
            return getLayoutNode().getNodes().getHead();
        }
        if (!includeTail) {
            f1 f1Var = this.wrappedBy;
            if (f1Var != null) {
                return f1Var.U2();
            }
            return null;
        }
        f1 f1Var2 = this.wrappedBy;
        if (f1Var2 == null || (cVarU2 = f1Var2.U2()) == null) {
            return null;
        }
        return cVarU2.getChild();
    }

    private final void b3(androidx.compose.ui.e.c cVar, f fVar, long j6, w wVar, int i6, boolean z5) {
        if (cVar == null) {
            e3(fVar, j6, wVar, i6, z5);
            return;
        }
        int i7 = wVar.hitDepth;
        wVar.v(wVar.hitDepth + 1, wVar.size());
        wVar.hitDepth++;
        wVar.values.n(cVar);
        wVar.distanceFromEdgeAndFlags.d(x.a(-1.0f, z5, false));
        b3(g1.d(cVar, fVar.a(), h1.a(2)), fVar, j6, wVar, i6, z5);
        wVar.hitDepth = i7;
    }

    private final void c3(androidx.compose.ui.e.c cVar, f fVar, long j6, w wVar, int i6, boolean z5, float f6) {
        if (cVar == null) {
            e3(fVar, j6, wVar, i6, z5);
            return;
        }
        int i7 = wVar.hitDepth;
        wVar.v(wVar.hitDepth + 1, wVar.size());
        wVar.hitDepth++;
        wVar.values.n(cVar);
        wVar.distanceFromEdgeAndFlags.d(x.a(f6, z5, false));
        s3(g1.d(cVar, fVar.a(), h1.a(2)), fVar, j6, wVar, i6, z5, f6, true);
        wVar.hitDepth = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    private final boolean g3(androidx.compose.ui.e.c r9, long r10, int r12) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.f1.g3(androidx.compose.ui.e$c, long, int):boolean");
    }

    private final long j3(long pointerPosition) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (pointerPosition >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat < 0.0f ? -fIntBitsToFloat : fIntBitsToFloat - P0());
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (pointerPosition & 4294967295L));
        return h2.e.e((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 < 0.0f ? -fIntBitsToFloat2 : fIntBitsToFloat2 - M0()))) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s3(androidx.compose.ui.e.c cVar, f fVar, long j6, w wVar, int i6, boolean z5, float f6, boolean z6) {
        if (cVar == null) {
            e3(fVar, j6, wVar, i6, z5);
            return;
        }
        if (g3(cVar, j6, i6)) {
            wVar.q(cVar, z5, new j(cVar, fVar, j6, wVar, i6, z5, f6, z6));
        } else if (z6) {
            c3(cVar, fVar, j6, wVar, i6, z5, f6);
        } else {
            G3(cVar, fVar, j6, wVar, i6, z5, f6);
        }
    }

    private final void u3(long position, float zIndex, Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock, k2.c explicitLayer) {
        if (explicitLayer != null) {
            if (!(layerBlock == null)) {
                w2.a.a("both ways to create layers shouldn't be used together");
            }
            if (this.explicitLayer != explicitLayer) {
                this.explicitLayer = null;
                O3(this, null, false, 2, null);
                this.explicitLayer = explicitLayer;
            }
            if (this.layer == null) {
                q1 q1VarH = n0.b(getLayoutNode()).h(L2(), this.invalidateParentLayer, explicitLayer);
                q1VarH.f(getMeasuredSize());
                q1VarH.j(position);
                this.layer = q1VarH;
                getLayoutNode().P1(true);
                this.invalidateParentLayer.invoke();
            }
        } else {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                O3(this, null, false, 2, null);
            }
            O3(this, layerBlock, false, 2, null);
        }
        if (!x3.n.h(getPosition(), position)) {
            n0.b(getLayoutNode()).E(b2.i.INSTANCE.a());
            C3(position);
            getLayoutNode().getLayoutDelegate().getMeasurePassDelegate().l2();
            q1 q1Var = this.layer;
            if (q1Var != null) {
                q1Var.j(position);
            } else {
                f1 f1Var = this.wrappedBy;
                if (f1Var != null) {
                    f1Var.f3();
                }
            }
            getLayoutNode().q1();
            L1(this);
            r1 owner = getLayoutNode().getOwner();
            if (owner != null) {
                owner.e(getLayoutNode());
            }
        }
        this.zIndex = zIndex;
        if (!getIsPlacingForAlignment()) {
            t1(C1());
        }
        if (this == getLayoutNode().w0()) {
            n0.b(getLayoutNode()).getRectManager().m(getLayoutNode(), !getLayoutNode().l0().getPlacedOnce());
        }
    }

    public static /* synthetic */ void x3(f1 f1Var, MutableRect mutableRect, boolean z5, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        f1Var.w3(mutableRect, z5, z6);
    }

    private final void y2(f1 ancestor, MutableRect rect, boolean clipBounds) {
        if (ancestor == this) {
            return;
        }
        f1 f1Var = this.wrappedBy;
        if (f1Var != null) {
            f1Var.y2(ancestor, rect, clipBounds);
        }
        J2(rect, clipBounds);
    }

    private final long z2(f1 ancestor, long offset, boolean includeMotionFrameOfReference) {
        if (ancestor == this) {
            return offset;
        }
        f1 f1Var = this.wrappedBy;
        return (f1Var == null || Intrinsics.areEqual(ancestor, f1Var)) ? H2(offset, includeMotionFrameOfReference) : H2(f1Var.z2(ancestor, offset, includeMotionFrameOfReference), includeMotionFrameOfReference);
    }

    protected final long A2(long minimumTouchTargetSize) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (minimumTouchTargetSize >> 32)) - P0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (minimumTouchTargetSize & 4294967295L)) - M0();
        return h2.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L));
    }

    public final void A3(boolean z5) {
        this.forcePlaceWithLookaheadOffset = z5;
    }

    @Override // z2.s0
    public boolean B1() {
        return this._measureResult != null;
    }

    protected final float B2(long pointerPosition, long minimumTouchTargetSize) {
        if (P0() >= Float.intBitsToFloat((int) (minimumTouchTargetSize >> 32)) && M0() >= Float.intBitsToFloat((int) (minimumTouchTargetSize & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jA2 = A2(minimumTouchTargetSize);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jA2 & 4294967295L));
        long jJ3 = j3(pointerPosition);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jJ3 >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jJ3 & 4294967295L)) <= fIntBitsToFloat2) {
            return h2.e.l(jJ3);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public void B3(@NotNull x2.e0 e0Var) throws KotlinNothingValueException {
        x2.e0 e0Var2 = this._measureResult;
        if (e0Var != e0Var2) {
            this._measureResult = e0Var;
            if (e0Var2 == null || e0Var.getF5440a() != e0Var2.getF5440a() || e0Var.getF5441b() != e0Var2.getF5441b()) {
                n3(e0Var.getF5440a(), e0Var.getF5441b());
            }
            androidx.collection.p0<x2.a> p0Var = this.oldAlignmentLines;
            if (p0Var != null) {
                Intrinsics.checkNotNull(p0Var);
                if (!p0Var.h()) {
                    if (e0Var.q().isEmpty()) {
                        return;
                    }
                }
            } else if (e0Var.q().isEmpty()) {
                return;
            }
            if (g1.c(this.oldAlignmentLines, e0Var.q())) {
                return;
            }
            K2().getAlignmentLines().m();
            androidx.collection.p0<x2.a> p0VarB = this.oldAlignmentLines;
            if (p0VarB == null) {
                p0VarB = androidx.collection.z0.b();
                this.oldAlignmentLines = p0VarB;
            }
            p0VarB.j();
            for (Map.Entry<x2.a, Integer> entry : e0Var.q().entrySet()) {
                p0VarB.u(entry.getKey(), entry.getValue().intValue());
            }
        }
    }

    @Override // z2.s0
    @NotNull
    public x2.e0 C1() {
        x2.e0 e0Var = this._measureResult;
        if (e0Var != null) {
            return e0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    public final void C2(@NotNull androidx.compose.ui.graphics.c0 canvas, @Nullable k2.c graphicsLayer) {
        q1 q1Var = this.layer;
        if (q1Var != null) {
            q1Var.b(canvas, graphicsLayer);
            return;
        }
        float fI = x3.n.i(getPosition());
        float fJ = x3.n.j(getPosition());
        canvas.d(fI, fJ);
        E2(canvas, graphicsLayer);
        canvas.d(-fI, -fJ);
    }

    protected void C3(long j6) {
        this.position = j6;
    }

    protected final void D2(@NotNull androidx.compose.ui.graphics.c0 canvas, @NotNull androidx.compose.ui.graphics.i1 paint) {
        canvas.m(0.5f, 0.5f, ((int) (getMeasuredSize() >> 32)) - 0.5f, ((int) (getMeasuredSize() & 4294967295L)) - 0.5f, paint);
    }

    public final void D3(@Nullable f1 f1Var) {
        this.wrapped = f1Var;
    }

    public final void E3(@Nullable f1 f1Var) {
        this.wrappedBy = f1Var;
    }

    public abstract void F2();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    public final boolean F3() {
        /*
            r10 = this;
            r0 = 16
            int r1 = z2.h1.a(r0)
            boolean r1 = z2.i1.i(r1)
            androidx.compose.ui.e$c r10 = r10.a3(r1)
            r1 = 0
            if (r10 != 0) goto L12
            return r1
        L12:
            boolean r2 = r10.getIsAttached()
            if (r2 == 0) goto L99
            int r2 = z2.h1.a(r0)
            androidx.compose.ui.e$c r3 = r10.getNode()
            boolean r3 = r3.getIsAttached()
            if (r3 != 0) goto L2c
            java.lang.String r3 = "visitLocalDescendants called on an unattached node"
            w2.a.b(r3)
        L2c:
            androidx.compose.ui.e$c r10 = r10.getNode()
            int r3 = r10.getAggregateChildKindSet()
            r3 = r3 & r2
            if (r3 == 0) goto L99
        L37:
            if (r10 == 0) goto L99
            int r3 = r10.getKindSet()
            r3 = r3 & r2
            if (r3 == 0) goto L94
            r3 = 0
            r4 = r10
            r5 = r3
        L43:
            if (r4 == 0) goto L94
            boolean r6 = r4 instanceof z2.x1
            r7 = 1
            if (r6 == 0) goto L53
            z2.x1 r4 = (z2.x1) r4
            boolean r4 = r4.b2()
            if (r4 == 0) goto L8f
            return r7
        L53:
            int r6 = r4.getKindSet()
            r6 = r6 & r2
            if (r6 == 0) goto L8f
            boolean r6 = r4 instanceof z2.m
            if (r6 == 0) goto L8f
            r6 = r4
            z2.m r6 = (z2.m) r6
            androidx.compose.ui.e$c r6 = r6.getDelegate()
            r8 = r1
        L66:
            if (r6 == 0) goto L8c
            int r9 = r6.getKindSet()
            r9 = r9 & r2
            if (r9 == 0) goto L87
            int r8 = r8 + 1
            if (r8 != r7) goto L75
            r4 = r6
            goto L87
        L75:
            if (r5 != 0) goto L7e
            p1.c r5 = new p1.c
            androidx.compose.ui.e$c[] r9 = new androidx.compose.ui.e.c[r0]
            r5.<init>(r9, r1)
        L7e:
            if (r4 == 0) goto L84
            r5.d(r4)
            r4 = r3
        L84:
            r5.d(r6)
        L87:
            androidx.compose.ui.e$c r6 = r6.getChild()
            goto L66
        L8c:
            if (r8 != r7) goto L8f
            goto L43
        L8f:
            androidx.compose.ui.e$c r4 = z2.k.b(r5)
            goto L43
        L94:
            androidx.compose.ui.e$c r10 = r10.getChild()
            goto L37
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.f1.F3():boolean");
    }

    @Override // z2.s0
    @Nullable
    public s0 G1() {
        return this.wrappedBy;
    }

    @NotNull
    public final f1 G2(@NotNull f1 other) {
        j0 layoutNode = other.getLayoutNode();
        j0 layoutNode2 = getLayoutNode();
        if (layoutNode == layoutNode2) {
            androidx.compose.ui.e.c cVarU2 = other.U2();
            androidx.compose.ui.e.c cVarU3 = U2();
            int iA = h1.a(2);
            if (!cVarU3.getNode().getIsAttached()) {
                w2.a.b("visitLocalAncestors called on an unattached node");
            }
            for (androidx.compose.ui.e.c parent = cVarU3.getNode().getParent(); parent != null; parent = parent.getParent()) {
                if ((parent.getKindSet() & iA) != 0 && parent == cVarU2) {
                    return other;
                }
            }
            return this;
        }
        while (layoutNode.getDepth() > layoutNode2.getDepth()) {
            layoutNode = layoutNode.A0();
            Intrinsics.checkNotNull(layoutNode);
        }
        while (layoutNode2.getDepth() > layoutNode.getDepth()) {
            layoutNode2 = layoutNode2.A0();
            Intrinsics.checkNotNull(layoutNode2);
        }
        while (layoutNode != layoutNode2) {
            layoutNode = layoutNode.A0();
            layoutNode2 = layoutNode2.A0();
            if (layoutNode == null || layoutNode2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode2 != getLayoutNode()) {
            if (layoutNode != other.getLayoutNode()) {
                return layoutNode.X();
            }
            return other;
        }
        return this;
    }

    public long H2(long position, boolean includeMotionFrameOfReference) {
        if (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) {
            position = x3.o.b(position, getPosition());
        }
        q1 q1Var = this.layer;
        return q1Var != null ? q1Var.e(position, true) : position;
    }

    @Override // z2.s0
    /* JADX INFO: renamed from: I1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    public long I3(long position, boolean includeMotionFrameOfReference) {
        q1 q1Var = this.layer;
        if (q1Var != null) {
            position = q1Var.e(position, false);
        }
        return (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) ? x3.o.c(position, getPosition()) : position;
    }

    @Override // z2.s0, z2.x0
    @NotNull
    /* JADX INFO: renamed from: J0, reason: from getter */
    public j0 getLayoutNode() {
        return this.layoutNode;
    }

    @NotNull
    public z2.b K2() {
        return getLayoutNode().getLayoutDelegate().b();
    }

    @NotNull
    public final h2.g K3() {
        if (!t()) {
            return h2.g.INSTANCE.a();
        }
        x2.r rVarD = x2.s.d(this);
        MutableRect mutableRectS2 = S2();
        long jA2 = A2(R2());
        int i6 = (int) (jA2 >> 32);
        mutableRectS2.i(-Float.intBitsToFloat(i6));
        int i7 = (int) (jA2 & 4294967295L);
        mutableRectS2.k(-Float.intBitsToFloat(i7));
        mutableRectS2.j(P0() + Float.intBitsToFloat(i6));
        mutableRectS2.h(M0() + Float.intBitsToFloat(i7));
        while (this != rVarD) {
            this.w3(mutableRectS2, false, true);
            if (mutableRectS2.f()) {
                return h2.g.INSTANCE.a();
            }
            this = this.wrappedBy;
            Intrinsics.checkNotNull(this);
        }
        return h2.d.a(mutableRectS2);
    }

    @Override // x2.r
    @NotNull
    public h2.g M(@NotNull x2.r sourceCoordinates, boolean clipBounds) {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!sourceCoordinates.t()) {
            w2.a.b("LayoutCoordinates " + sourceCoordinates + " is not attached!");
        }
        f1 f1VarH3 = H3(sourceCoordinates);
        f1VarH3.k3();
        f1 f1VarG2 = G2(f1VarH3);
        MutableRect mutableRectS2 = S2();
        mutableRectS2.i(0.0f);
        mutableRectS2.k(0.0f);
        mutableRectS2.j((int) (sourceCoordinates.a() >> 32));
        mutableRectS2.h((int) (sourceCoordinates.a() & 4294967295L));
        f1 f1Var = f1VarH3;
        while (f1Var != f1VarG2) {
            boolean z5 = clipBounds;
            x3(f1Var, mutableRectS2, z5, false, 4, null);
            if (mutableRectS2.f()) {
                return h2.g.INSTANCE.a();
            }
            f1Var = f1Var.wrappedBy;
            Intrinsics.checkNotNull(f1Var);
            clipBounds = z5;
        }
        y2(f1VarG2, mutableRectS2, clipBounds);
        return h2.d.a(mutableRectS2);
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final boolean getForceMeasureWithLookaheadConstraints() {
        return this.forceMeasureWithLookaheadConstraints;
    }

    @Override // x2.r
    public long N(long relativeToLocal) {
        return n0.b(getLayoutNode()).v(R(relativeToLocal));
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final boolean getLastLayerDrawingWasSkipped() {
        return this.lastLayerDrawingWasSkipped;
    }

    public final void N3(@Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock, boolean forceUpdateLayerParameters) {
        r1 owner;
        if (!(layerBlock == null || this.explicitLayer == null)) {
            w2.a.a("layerBlock can't be provided when explicitLayer is provided");
        }
        j0 layoutNode = getLayoutNode();
        boolean z5 = (!forceUpdateLayerParameters && this.layerBlock == layerBlock && Intrinsics.areEqual(this.layerDensity, layoutNode.getDensity()) && this.layerLayoutDirection == layoutNode.getLayoutDirection()) ? false : true;
        this.layerDensity = layoutNode.getDensity();
        this.layerLayoutDirection = layoutNode.getLayoutDirection();
        if (!layoutNode.t() || layerBlock == null) {
            this.layerBlock = null;
            q1 q1Var = this.layer;
            if (q1Var != null) {
                if (!androidx.compose.ui.graphics.f1.a(q1Var.mo26getUnderlyingMatrixsQKQjiQ())) {
                    layoutNode.q1();
                }
                q1Var.destroy();
                layoutNode.P1(true);
                this.invalidateParentLayer.invoke();
                if (t() && layoutNode.v() && (owner = layoutNode.getOwner()) != null) {
                    owner.e(layoutNode);
                }
            }
            this.layer = null;
            this.lastLayerDrawingWasSkipped = false;
            return;
        }
        this.layerBlock = layerBlock;
        if (this.layer != null) {
            if (z5 && Q3(this, false, 1, null)) {
                layoutNode.q1();
                n0.b(layoutNode).getRectManager().l(layoutNode);
                return;
            }
            return;
        }
        q1 q1VarL = r1.l(n0.b(layoutNode), L2(), this.invalidateParentLayer, null, 4, null);
        q1VarL.f(getMeasuredSize());
        q1VarL.j(getPosition());
        this.layer = q1VarL;
        Q3(this, false, 1, null);
        layoutNode.P1(true);
        this.invalidateParentLayer.invoke();
    }

    public final long O2() {
        return getMeasurementConstraints();
    }

    @Nullable
    /* JADX INFO: renamed from: P2, reason: from getter */
    public final q1 getLayer() {
        return this.layer;
    }

    @Override // x2.r
    @Nullable
    public final x2.r Q() {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        k3();
        return getLayoutNode().w0().wrappedBy;
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return getLayoutNode().getDensity().getFontScale();
    }

    @Nullable
    /* JADX INFO: renamed from: Q2 */
    public abstract t0 getLookaheadDelegate();

    @Override // x2.r
    public long R(long relativeToLocal) {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        k3();
        long jJ3 = relativeToLocal;
        for (f1 f1Var = this; f1Var != null; f1Var = f1Var.wrappedBy) {
            jJ3 = J3(f1Var, jJ3, false, 2, null);
        }
        return jJ3;
    }

    public final long R2() {
        return this.layerDensity.K0(getLayoutNode().getViewConfiguration().h());
    }

    protected final boolean R3(long pointerPosition) {
        if ((((9187343241974906880L ^ (pointerPosition & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        q1 q1Var = this.layer;
        return q1Var == null || !this.isClipping || q1Var.g(pointerPosition);
    }

    @NotNull
    protected final MutableRect S2() {
        MutableRect mutableRect = this._rectCache;
        if (mutableRect != null) {
            return mutableRect;
        }
        MutableRect mutableRect2 = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
        this._rectCache = mutableRect2;
        return mutableRect2;
    }

    @NotNull
    public abstract androidx.compose.ui.e.c U2();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public void V0(long position, float zIndex, @NotNull k2.c layer) {
        if (!this.forcePlaceWithLookaheadOffset) {
            u3(position, zIndex, null, layer);
            return;
        }
        t0 t0VarQ2 = getLookaheadDelegate();
        Intrinsics.checkNotNull(t0VarQ2);
        u3(t0VarQ2.getPosition(), zIndex, null, layer);
    }

    @Nullable
    /* JADX INFO: renamed from: V2, reason: from getter */
    public final f1 getWrapped() {
        return this.wrapped;
    }

    @Nullable
    /* JADX INFO: renamed from: W2, reason: from getter */
    public final f1 getWrappedBy() {
        return this.wrappedBy;
    }

    /* JADX INFO: renamed from: X2, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @Override // x2.r
    @Nullable
    public final x2.r Y() {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        k3();
        return this.wrappedBy;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v
    public void Y0(long position, float zIndex, @Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) {
        if (!this.forcePlaceWithLookaheadOffset) {
            u3(position, zIndex, layerBlock, null);
            return;
        }
        t0 t0VarQ2 = getLookaheadDelegate();
        Intrinsics.checkNotNull(t0VarQ2);
        u3(t0VarQ2.getPosition(), zIndex, layerBlock, null);
    }

    @Nullable
    public final androidx.compose.ui.e.c Z2(int type) {
        boolean zI = i1.i(type);
        androidx.compose.ui.e.c cVarU2 = U2();
        if (!zI && (cVarU2 = cVarU2.getParent()) == null) {
            return null;
        }
        for (androidx.compose.ui.e.c cVarA3 = a3(zI); cVarA3 != null && (cVarA3.getAggregateChildKindSet() & type) != 0; cVarA3 = cVarA3.getChild()) {
            if ((cVarA3.getKindSet() & type) != 0) {
                return cVarA3;
            }
            if (cVarA3 == cVarU2) {
                return null;
            }
        }
        return null;
    }

    @Override // x2.r
    public final long a() {
        return getMeasuredSize();
    }

    @Override // x2.r
    public void a0(@NotNull x2.r sourceCoordinates, @NotNull float[] matrix) {
        f1 f1VarH3 = H3(sourceCoordinates);
        f1VarH3.k3();
        f1 f1VarG2 = G2(f1VarH3);
        androidx.compose.ui.graphics.e1.i(matrix);
        f1VarH3.M3(f1VarG2, matrix);
        L3(f1VarG2, matrix);
    }

    @Override // x2.r
    public long b0(@NotNull x2.r sourceCoordinates, long relativeToSource) {
        return l0(sourceCoordinates, relativeToSource, true);
    }

    @Override // x2.r
    public long d0(long relativeToWindow) {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        x2.r rVarD = x2.s.d(this);
        return b0(rVarD, h2.e.p(n0.b(getLayoutNode()).o(relativeToWindow), x2.s.e(rVarD)));
    }

    public final void d3(@NotNull f hitTestSource, long pointerPosition, @NotNull w hitTestResult, int pointerType, boolean isInLayer) {
        boolean z5;
        androidx.compose.ui.e.c cVarZ2 = Z2(hitTestSource.a());
        boolean z6 = false;
        if (!R3(pointerPosition)) {
            if (t2.o0.g(pointerType, t2.o0.INSTANCE.d())) {
                float fB2 = B2(pointerPosition, R2());
                if ((Float.floatToRawIntBits(fB2) & Integer.MAX_VALUE) >= 2139095040 || !hitTestResult.s(fB2, false)) {
                    return;
                }
                c3(cVarZ2, hitTestSource, pointerPosition, hitTestResult, pointerType, false, fB2);
                return;
            }
            return;
        }
        if (cVarZ2 == null) {
            e3(hitTestSource, pointerPosition, hitTestResult, pointerType, isInLayer);
            return;
        }
        if (h3(pointerPosition)) {
            b3(cVarZ2, hitTestSource, pointerPosition, hitTestResult, pointerType, isInLayer);
            return;
        }
        float fB3 = !t2.o0.g(pointerType, t2.o0.INSTANCE.d()) ? Float.POSITIVE_INFINITY : B2(pointerPosition, R2());
        if ((Float.floatToRawIntBits(fB3) & Integer.MAX_VALUE) < 2139095040) {
            z5 = isInLayer;
            if (hitTestResult.s(fB3, z5)) {
                z6 = true;
            }
        } else {
            z5 = isInLayer;
        }
        s3(cVarZ2, hitTestSource, pointerPosition, hitTestResult, pointerType, z5, fB3, z6);
    }

    @Override // z2.s0
    public void e2() {
        k2.c cVar = this.explicitLayer;
        if (cVar != null) {
            V0(getPosition(), this.zIndex, cVar);
        } else {
            Y0(getPosition(), this.zIndex, this.layerBlock);
        }
    }

    public void e3(@NotNull f hitTestSource, long pointerPosition, @NotNull w hitTestResult, int pointerType, boolean isInLayer) {
        f1 f1Var = this.wrapped;
        if (f1Var != null) {
            f1Var.d3(hitTestSource, I2(f1Var, pointerPosition, false, 2, null), hitTestResult, pointerType, isInLayer);
        }
    }

    public void f3() {
        q1 q1Var = this.layer;
        if (q1Var != null) {
            q1Var.invalidate();
            return;
        }
        f1 f1Var = this.wrappedBy;
        if (f1Var != null) {
            f1Var.f3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // x2.f0, x2.n
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object getParentData() {
        if (!getLayoutNode().getNodes().q(h1.a(64))) {
            return null;
        }
        U2();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (androidx.compose.ui.e.c tail = getLayoutNode().getNodes().getTail(); tail != null; tail = tail.getParent()) {
            if ((h1.a(64) & tail.getKindSet()) != 0) {
                int iA = h1.a(64);
                p1.c cVar = null;
                androidx.compose.ui.e.c cVarI = tail;
                while (cVarI != 0) {
                    if (cVarI instanceof u1) {
                        objectRef.element = ((u1) cVarI).v(getLayoutNode().getDensity(), objectRef.element);
                    } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                        androidx.compose.ui.e.c cVarN2 = ((m) cVarI).getDelegate();
                        int i6 = 0;
                        cVarI = cVarI;
                        while (cVarN2 != null) {
                            if ((cVarN2.getKindSet() & iA) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    cVarI = cVarN2;
                                } else {
                                    if (cVar == null) {
                                        cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                    }
                                    if (cVarI != 0) {
                                        cVar.d(cVarI);
                                        cVarI = 0;
                                    }
                                    cVar.d(cVarN2);
                                }
                            }
                            cVarN2 = cVarN2.getChild();
                            cVarI = cVarI;
                        }
                        if (i6 == 1) {
                        }
                    }
                    cVarI = z2.k.i(cVar);
                }
            }
        }
        return objectRef.element;
    }

    @Override // x3.d
    public float getDensity() {
        return getLayoutNode().getDensity().getDensity();
    }

    @Override // x2.o
    @NotNull
    public x3.t getLayoutDirection() {
        return getLayoutNode().getLayoutDirection();
    }

    protected final boolean h3(long pointerPosition) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (pointerPosition >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (pointerPosition & 4294967295L));
        return fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ((float) P0()) && fIntBitsToFloat2 < ((float) M0());
    }

    public final boolean i3() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        f1 f1Var = this.wrappedBy;
        if (f1Var != null) {
            return f1Var.i3();
        }
        return false;
    }

    @Override // x2.r
    public long j(long relativeToScreen) {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return b0(x2.s.d(this), n0.b(getLayoutNode()).j(relativeToScreen));
    }

    public final void k3() {
        getLayoutNode().getLayoutDelegate().H();
    }

    @Override // x2.r
    public long l0(@NotNull x2.r sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (sourceCoordinates instanceof x2.a0) {
            x2.a0 a0Var = (x2.a0) sourceCoordinates;
            a0Var.b().k3();
            return h2.e.e(a0Var.l0(this, h2.e.e(relativeToSource ^ (-9223372034707292160L)), includeMotionFrameOfReference) ^ (-9223372034707292160L));
        }
        f1 f1VarH3 = H3(sourceCoordinates);
        f1VarH3.k3();
        f1 f1VarG2 = G2(f1VarH3);
        while (f1VarH3 != f1VarG2) {
            relativeToSource = f1VarH3.I3(relativeToSource, includeMotionFrameOfReference);
            f1VarH3 = f1VarH3.wrappedBy;
            Intrinsics.checkNotNull(f1VarH3);
        }
        return z2(f1VarG2, relativeToSource, includeMotionFrameOfReference);
    }

    public void l3() {
        q1 q1Var = this.layer;
        if (q1Var != null) {
            q1Var.invalidate();
        }
    }

    public final void m3() {
        y3();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8 */
    protected void n3(int width, int height) throws KotlinNothingValueException {
        f1 f1Var;
        q1 q1Var = this.layer;
        if (q1Var != null) {
            q1Var.f(x3.r.c((((long) width) << 32) | (((long) height) & 4294967295L)));
        } else if (getLayoutNode().v() && (f1Var = this.wrappedBy) != null) {
            f1Var.f3();
        }
        Z0(x3.r.c((((long) height) & 4294967295L) | (((long) width) << 32)));
        if (this.layerBlock != null) {
            P3(false);
        }
        int iA = h1.a(4);
        boolean zI = i1.i(iA);
        androidx.compose.ui.e.c cVarU2 = U2();
        if (zI || (cVarU2 = cVarU2.getParent()) != null) {
            for (androidx.compose.ui.e.c cVarA3 = a3(zI); cVarA3 != null && (cVarA3.getAggregateChildKindSet() & iA) != 0; cVarA3 = cVarA3.getChild()) {
                if ((cVarA3.getKindSet() & iA) != 0) {
                    androidx.compose.ui.e.c cVarI = cVarA3;
                    p1.c cVar = null;
                    while (cVarI != 0) {
                        if (cVarI instanceof t) {
                            ((t) cVarI).u0();
                        } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                            androidx.compose.ui.e.c cVarN2 = ((m) cVarI).getDelegate();
                            int i6 = 0;
                            cVarI = cVarI;
                            while (cVarN2 != null) {
                                if ((cVarN2.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        cVarI = cVarN2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                        }
                                        if (cVarI != 0) {
                                            cVar.d(cVarI);
                                            cVarI = 0;
                                        }
                                        cVar.d(cVarN2);
                                    }
                                }
                                cVarN2 = cVarN2.getChild();
                                cVarI = cVarI;
                            }
                            if (i6 == 1) {
                            }
                        }
                        cVarI = z2.k.i(cVar);
                    }
                }
                if (cVarA3 == cVarU2) {
                    break;
                }
            }
        }
        r1 owner = getLayoutNode().getOwner();
        if (owner != null) {
            owner.e(getLayoutNode());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.r
    public void o0(@NotNull float[] matrix) throws KotlinNothingValueException {
        r1 r1VarB = n0.b(getLayoutNode());
        f1 f1VarH3 = H3(x2.s.d(this));
        M3(f1VarH3, matrix);
        if (r1VarB instanceof t2.i) {
            ((t2.i) r1VarB).g(matrix);
            return;
        }
        long jG = x2.s.g(f1VarH3);
        if ((9223372034707292159L & jG) != 9205357640488583168L) {
            androidx.compose.ui.graphics.e1.p(matrix, Float.intBitsToFloat((int) (jG >> 32)), Float.intBitsToFloat((int) (jG & 4294967295L)), 0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    public final void o3() {
        androidx.compose.ui.e.c parent;
        if (Y2(h1.a(128))) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iA = h1.a(128);
                boolean zI = i1.i(iA);
                if (!zI) {
                    parent = U2().getParent();
                    if (parent == null) {
                    }
                    Unit unit = Unit.INSTANCE;
                }
                parent = U2();
                for (androidx.compose.ui.e.c cVarA3 = a3(zI); cVarA3 != null && (cVarA3.getAggregateChildKindSet() & iA) != 0; cVarA3 = cVarA3.getChild()) {
                    if ((cVarA3.getKindSet() & iA) != 0) {
                        p1.c cVar = null;
                        androidx.compose.ui.e.c cVarI = cVarA3;
                        while (cVarI != 0) {
                            if (cVarI instanceof d0) {
                                ((d0) cVarI).t(getMeasuredSize());
                            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                                androidx.compose.ui.e.c cVarN2 = ((m) cVarI).getDelegate();
                                int i6 = 0;
                                cVarI = cVarI;
                                while (cVarN2 != null) {
                                    if ((cVarN2.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = cVarN2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarI != 0) {
                                                cVar.d(cVarI);
                                                cVarI = 0;
                                            }
                                            cVar.d(cVarN2);
                                        }
                                    }
                                    cVarN2 = cVarN2.getChild();
                                    cVarI = cVarI;
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = z2.k.i(cVar);
                        }
                    }
                    if (cVarA3 == parent) {
                        break;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            } finally {
                companion.l(gVarD, gVarE, function1G);
            }
        }
    }

    @Override // z2.s0
    @NotNull
    public x2.r p() {
        return this;
    }

    @Override // z2.s1
    public boolean p0() {
        return (this.layer == null || this.released || !getLayoutNode().t()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void p3() {
        int iA = h1.a(128);
        boolean zI = i1.i(iA);
        androidx.compose.ui.e.c cVarU2 = U2();
        if (!zI && (cVarU2 = cVarU2.getParent()) == null) {
            return;
        }
        for (androidx.compose.ui.e.c cVarA3 = a3(zI); cVarA3 != null && (cVarA3.getAggregateChildKindSet() & iA) != 0; cVarA3 = cVarA3.getChild()) {
            if ((cVarA3.getKindSet() & iA) != 0) {
                androidx.compose.ui.e.c cVarI = cVarA3;
                p1.c cVar = null;
                while (cVarI != 0) {
                    if (cVarI instanceof d0) {
                        ((d0) cVarI).g(this);
                    } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                        androidx.compose.ui.e.c cVarN2 = ((m) cVarI).getDelegate();
                        int i6 = 0;
                        cVarI = cVarI;
                        while (cVarN2 != null) {
                            if ((cVarN2.getKindSet() & iA) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    cVarI = cVarN2;
                                } else {
                                    if (cVar == null) {
                                        cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                    }
                                    if (cVarI != 0) {
                                        cVar.d(cVarI);
                                        cVarI = 0;
                                    }
                                    cVar.d(cVarN2);
                                }
                            }
                            cVarN2 = cVarN2.getChild();
                            cVarI = cVarI;
                        }
                        if (i6 == 1) {
                        }
                    }
                    cVarI = z2.k.i(cVar);
                }
            }
            if (cVarA3 == cVarU2) {
                return;
            }
        }
    }

    public final void q3() {
        this.released = true;
        this.invalidateParentLayer.invoke();
        y3();
        if (x3.n.h(getPosition(), x3.n.INSTANCE.b())) {
            return;
        }
        getLayoutNode().q1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void r3() {
        if (Y2(h1.a(1048576))) {
            int iA = h1.a(1048576);
            boolean zI = i1.i(iA);
            androidx.compose.ui.e.c cVarU2 = U2();
            if (!zI && (cVarU2 = cVarU2.getParent()) == null) {
                return;
            }
            for (androidx.compose.ui.e.c cVarA3 = a3(zI); cVarA3 != null && (cVarA3.getAggregateChildKindSet() & iA) != 0; cVarA3 = cVarA3.getChild()) {
                if ((cVarA3.getKindSet() & iA) != 0) {
                    androidx.compose.ui.e.c cVarI = cVarA3;
                    p1.c cVar = null;
                    while (cVarI != 0) {
                        if (cVarI instanceof o1) {
                            ((o1) cVarI).h2();
                        } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                            androidx.compose.ui.e.c cVarN2 = ((m) cVarI).getDelegate();
                            int i6 = 0;
                            cVarI = cVarI;
                            while (cVarN2 != null) {
                                if ((cVarN2.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        cVarI = cVarN2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                        }
                                        if (cVarI != 0) {
                                            cVar.d(cVarI);
                                            cVarI = 0;
                                        }
                                        cVar.d(cVarN2);
                                    }
                                }
                                cVarN2 = cVarN2.getChild();
                                cVarI = cVarI;
                            }
                            if (i6 == 1) {
                            }
                        }
                        cVarI = z2.k.i(cVar);
                    }
                }
                if (cVarA3 == cVarU2) {
                    return;
                }
            }
        }
    }

    @Override // x2.r
    public boolean t() {
        return U2().getIsAttached();
    }

    public void t3(@NotNull androidx.compose.ui.graphics.c0 canvas, @Nullable k2.c graphicsLayer) {
        f1 f1Var = this.wrapped;
        if (f1Var != null) {
            f1Var.C2(canvas, graphicsLayer);
        }
    }

    public final void v3(long position, float zIndex, @Nullable Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock, @Nullable k2.c layer) {
        u3(x3.n.m(position, getApparentToRealOffset()), zIndex, layerBlock, layer);
    }

    public final void w3(@NotNull MutableRect bounds, boolean clipBounds, boolean clipToMinimumTouchTargetSize) {
        q1 q1Var = this.layer;
        if (q1Var != null) {
            if (this.isClipping) {
                if (clipToMinimumTouchTargetSize) {
                    long jR2 = R2();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jR2 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jR2 & 4294967295L)) / 2.0f;
                    bounds.e(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (a() >> 32)) + fIntBitsToFloat, ((int) (4294967295L & a())) + fIntBitsToFloat2);
                } else if (clipBounds) {
                    bounds.e(0.0f, 0.0f, (int) (a() >> 32), (int) (4294967295L & a()));
                }
                if (bounds.f()) {
                    return;
                }
            }
            q1Var.d(bounds, false);
        }
        float fI = x3.n.i(getPosition());
        bounds.i(bounds.getLeft() + fI);
        bounds.j(bounds.getRight() + fI);
        float fJ = x3.n.j(getPosition());
        bounds.k(bounds.getTop() + fJ);
        bounds.h(bounds.getBottom() + fJ);
    }

    @Override // x2.r
    public long x(long relativeToLocal) {
        if (!t()) {
            w2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return n0.b(getLayoutNode()).x(R(relativeToLocal));
    }

    @Override // z2.s0
    @Nullable
    public s0 y1() {
        return this.wrapped;
    }

    public final void y3() {
        if (this.layer != null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
            }
            O3(this, null, false, 2, null);
            j0.G1(getLayoutNode(), false, 1, null);
        }
    }

    public final void z3(boolean z5) {
        this.forceMeasureWithLookaheadConstraints = z5;
    }
}
