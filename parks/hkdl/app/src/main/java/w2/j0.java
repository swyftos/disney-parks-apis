package w2;

import android.view.View;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.Comparator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.ModifierInfo;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 Ò\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0007\u0092\u0001¡\u0001S\u008d\u0001B\u001b\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010\u0011J\u000f\u0010+\u001a\u00020\u000fH\u0000¢\u0006\u0004\b+\u0010\u0011J\u0017\u0010.\u001a\n\u0018\u00010,j\u0004\u0018\u0001`-H\u0017¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0000¢\u0006\u0004\b3\u0010\u0011J\u001f\u00105\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000bH\u0000¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000fH\u0000¢\u0006\u0004\b7\u0010\u0011J'\u0010:\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000bH\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000fH\u0000¢\u0006\u0004\b>\u0010\u0011J\u000f\u0010?\u001a\u00020\u000fH\u0000¢\u0006\u0004\b?\u0010\u0011J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0000¢\u0006\u0004\bD\u0010\u0011J\u000f\u0010E\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b¢\u0006\u0004\bK\u0010IJ\u0015\u0010L\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b¢\u0006\u0004\bL\u0010IJ\u0015\u0010M\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b¢\u0006\u0004\bM\u0010IJ\u0015\u0010N\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b¢\u0006\u0004\bN\u0010IJ\u0015\u0010O\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b¢\u0006\u0004\bO\u0010IJ\u0015\u0010P\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b¢\u0006\u0004\bP\u0010IJ\u0015\u0010Q\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b¢\u0006\u0004\bQ\u0010IJ\u0015\u0010U\u001a\u00020T2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u000fH\u0000¢\u0006\u0004\bW\u0010\u0011J\u000f\u0010X\u001a\u00020\u000fH\u0000¢\u0006\u0004\bX\u0010\u0011J\u001f\u0010[\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\u000bH\u0000¢\u0006\u0004\b[\u00106J\u000f\u0010\\\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\\\u0010\u0011J\u000f\u0010]\u001a\u00020\u000fH\u0000¢\u0006\u0004\b]\u0010\u0011J!\u0010d\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020^2\b\u0010a\u001a\u0004\u0018\u00010`H\u0000¢\u0006\u0004\bb\u0010cJ3\u0010l\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020g2\b\b\u0002\u0010j\u001a\u00020i2\b\b\u0002\u0010k\u001a\u00020\tH\u0000¢\u0006\u0004\bl\u0010mJ3\u0010o\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020e2\u0006\u0010n\u001a\u00020g2\b\b\u0002\u0010j\u001a\u00020i2\b\b\u0002\u0010k\u001a\u00020\tH\u0000¢\u0006\u0004\bo\u0010mJ\u0017\u0010q\u001a\u00020\u000f2\u0006\u0010p\u001a\u00020\u0000H\u0000¢\u0006\u0004\bq\u0010\u0019J-\u0010u\u001a\u00020\u000f2\b\b\u0002\u0010r\u001a\u00020\t2\b\b\u0002\u0010s\u001a\u00020\t2\b\b\u0002\u0010t\u001a\u00020\tH\u0000¢\u0006\u0004\bu\u0010vJ-\u0010w\u001a\u00020\u000f2\b\b\u0002\u0010r\u001a\u00020\t2\b\b\u0002\u0010s\u001a\u00020\t2\b\b\u0002\u0010t\u001a\u00020\tH\u0000¢\u0006\u0004\bw\u0010vJ\u000f\u0010x\u001a\u00020\u000fH\u0000¢\u0006\u0004\bx\u0010\u0011J\u000f\u0010y\u001a\u00020\u000fH\u0000¢\u0006\u0004\by\u0010\u0011J\u000f\u0010z\u001a\u00020\u000fH\u0000¢\u0006\u0004\bz\u0010\u0011J\u0019\u0010{\u001a\u00020\u000f2\b\b\u0002\u0010r\u001a\u00020\tH\u0000¢\u0006\u0004\b{\u0010|J\u0019\u0010}\u001a\u00020\u000f2\b\b\u0002\u0010r\u001a\u00020\tH\u0000¢\u0006\u0004\b}\u0010|J\u000f\u0010~\u001a\u00020\u000fH\u0000¢\u0006\u0004\b~\u0010\u0011J\u0019\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007fH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0083\u0001\u0010\u0011J \u0010\u0086\u0001\u001a\u00020\t2\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J \u0010\u0088\u0001\u001a\u00020\t2\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0089\u0001\u0010\u0011J\u0011\u0010\u008a\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008a\u0001\u0010\u0011J\u0011\u0010\u008b\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008b\u0001\u0010\u0011J\u0011\u0010\u008c\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008c\u0001\u0010\u0011J\u0011\u0010\u008d\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0011J\u0011\u0010\u008e\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0011J\u0011\u0010\u008f\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008f\u0001\u0010\u0011J\u0011\u0010\u0090\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0090\u0001\u0010\u0011J\u0011\u0010\u0091\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0011J\u0011\u0010\u0092\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0011J\u0011\u0010\u0093\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u0011R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010.R'\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u0094\u0001\u0010D\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R)\u0010\u009f\u0001\u001a\u00030\u0099\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u009a\u0001\u0010~\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R)\u0010¤\u0001\u001a\u00030 \u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b¡\u0001\u0010~\u001a\u0006\b¢\u0001\u0010\u009c\u0001\"\u0006\b£\u0001\u0010\u009e\u0001R(\u0010§\u0001\u001a\u00030\u0099\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bS\u0010~\u001a\u0006\b¥\u0001\u0010\u009c\u0001\"\u0006\b¦\u0001\u0010\u009e\u0001R&\u0010ª\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010.\u001a\u0005\b¨\u0001\u0010=\"\u0005\b©\u0001\u0010|R'\u0010¬\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u008d\u0001\u0010D\u001a\u0006\b«\u0001\u0010\u0096\u0001\"\u0005\bS\u0010\u0098\u0001R&\u0010°\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010.\u001a\u0005\b®\u0001\u0010=\"\u0005\b¯\u0001\u0010|R5\u0010·\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010±\u0001\u001a\u0004\u0018\u00010\u00008\u0000@BX\u0080\u000e¢\u0006\u0017\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0005\b¶\u0001\u0010\u0019R\u0017\u0010¸\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010DR\u001e\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\"\u0010À\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Â\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÁ\u0001\u0010.R\u001b\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010³\u0001R-\u0010A\u001a\u0004\u0018\u00010@2\t\u0010Ä\u0001\u001a\u0004\u0018\u00010@8\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001R3\u0010Ð\u0001\u001a\f\u0018\u00010È\u0001j\u0005\u0018\u0001`É\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R'\u0010\u001d\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bÑ\u0001\u0010D\u001a\u0006\bÒ\u0001\u0010\u0096\u0001\"\u0006\bÓ\u0001\u0010\u0098\u0001R\u0018\u0010Õ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÔ\u0001\u0010.R&\u0010Ù\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÖ\u0001\u0010.\u001a\u0005\b×\u0001\u0010=\"\u0005\bØ\u0001\u0010|R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0018\u0010Þ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÝ\u0001\u0010.R\u001e\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010¿\u0001R\u0018\u0010à\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010.R3\u0010æ\u0001\u001a\u00030á\u00012\b\u0010Ä\u0001\u001a\u00030á\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\bY\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bº\u0001\u0010å\u0001R\u001a\u0010è\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010ç\u0001R4\u0010ï\u0001\u001a\u00030é\u00012\b\u0010Ä\u0001\u001a\u00030é\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\b¡\u0001\u0010î\u0001R4\u0010ö\u0001\u001a\u00030ð\u00012\b\u0010Ä\u0001\u001a\u00030ð\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\b\u009a\u0001\u0010õ\u0001R3\u0010ü\u0001\u001a\u00030÷\u00012\b\u0010Ä\u0001\u001a\u00030÷\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b&\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bÁ\u0001\u0010û\u0001R3\u0010\u0082\u0002\u001a\u00030ý\u00012\b\u0010Ä\u0001\u001a\u00030ý\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\bB\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0006\bÑ\u0001\u0010\u0081\u0002R)\u0010\u0089\u0002\u001a\u00030\u0083\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R\u001a\u0010\u008a\u0002\u001a\u00030\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0084\u0002R,\u0010\u008e\u0002\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u001b\n\u0004\b*\u0010.\u0012\u0005\b\u008d\u0002\u0010\u0011\u001a\u0005\b\u008b\u0002\u0010=\"\u0005\b\u008c\u0002\u0010|R\u001f\u0010\u0093\u0002\u001a\u00030\u008f\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u001e\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R \u0010\u0099\u0002\u001a\u00030\u0094\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R+\u0010 \u0002\u001a\u0005\u0018\u00010\u009a\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bD\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001b\u0010£\u0002\u001a\u0005\u0018\u00010¡\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010¢\u0002R%\u0010¦\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010.\u001a\u0005\b¤\u0002\u0010=\"\u0005\b¥\u0002\u0010|R\u0019\u0010©\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u001b\u0010«\u0002\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010¨\u0002R8\u0010²\u0002\u001a\u0011\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000f\u0018\u00010¬\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008b\u0002\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002\"\u0006\b°\u0002\u0010±\u0002R8\u0010¶\u0002\u001a\u0011\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000f\u0018\u00010¬\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b³\u0002\u0010\u00ad\u0002\u001a\u0006\b´\u0002\u0010¯\u0002\"\u0006\bµ\u0002\u0010±\u0002R&\u0010º\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b·\u0002\u0010.\u001a\u0005\b¸\u0002\u0010=\"\u0005\b¹\u0002\u0010|R1\u0010¾\u0002\u001a\u00020\u000b2\u0007\u0010Ä\u0001\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b»\u0002\u0010D\u001a\u0006\b¼\u0002\u0010\u0096\u0001\"\u0006\b½\u0002\u0010\u0098\u0001R'\u0010¿\u0002\u001a\u00020\t2\u0007\u0010Ä\u0001\u001a\u00020\t8\u0016@RX\u0096\u000e¢\u0006\r\n\u0005\bÿ\u0001\u0010.\u001a\u0004\bY\u0010=R\u001a\u0010Ã\u0002\u001a\u0005\u0018\u00010À\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010Â\u0002R\u0018\u0010Ç\u0002\u001a\u00030Ä\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÅ\u0002\u0010Æ\u0002R\u0016\u0010Ê\u0002\u001a\u0004\u0018\u00010\t8F¢\u0006\b\u001a\u0006\bÈ\u0002\u0010É\u0002R\u001d\u0010Ì\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\bË\u0002\u0010\u0082\u0001R\u001e\u0010Î\u0002\u001a\t\u0012\u0005\u0012\u00030Í\u00020\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b·\u0002\u0010\u0082\u0001R\u001e\u0010Ï\u0002\u001a\t\u0012\u0005\u0012\u00030Í\u00020\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b³\u0002\u0010\u0082\u0001R\u001e\u0010Ò\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000½\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÐ\u0002\u0010Ñ\u0002R\u001d\u0010Ó\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010\u0082\u0001R\u0019\u0010Õ\u0002\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\bÔ\u0002\u0010µ\u0001R\u0016\u0010Ö\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010=R\u0018\u0010Ú\u0002\u001a\u00030×\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bØ\u0002\u0010Ù\u0002R\u001a\u0010Þ\u0002\u001a\u0005\u0018\u00010Û\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÜ\u0002\u0010Ý\u0002R\u0018\u0010â\u0002\u001a\u00030ß\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bà\u0002\u0010á\u0002R\u0018\u0010ã\u0002\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u001cR%\u0010æ\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000½\u00018@X\u0081\u0004¢\u0006\u000f\u0012\u0005\bå\u0002\u0010\u0011\u001a\u0006\bä\u0002\u0010Ñ\u0002R\u0016\u0010è\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bç\u0002\u0010=R\u0016\u0010ê\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bé\u0002\u0010=R\u0016\u0010J\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bë\u0002\u0010\u0096\u0001R\u0016\u0010G\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bì\u0002\u0010\u0096\u0001R\u0016\u0010í\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b§\u0002\u0010=R\u0018\u0010ñ\u0002\u001a\u00030î\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bï\u0002\u0010ð\u0002R\u0016\u0010ò\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010=R\u0013\u0010ô\u0002\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\bó\u0002\u0010=R\u0017\u0010ö\u0002\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bõ\u0002\u0010\u0096\u0001R\u0018\u0010ø\u0002\u001a\u00030\u0083\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b÷\u0002\u0010\u0086\u0002R\u0018\u0010ú\u0002\u001a\u00030\u0083\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bù\u0002\u0010\u0086\u0002R\u0018\u0010ý\u0002\u001a\u00030¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010ü\u0002R\u0018\u0010ÿ\u0002\u001a\u00030¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bþ\u0002\u0010ü\u0002R\u001a\u0010\u0081\u0003\u001a\u0005\u0018\u00010¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010ü\u0002R\u0016\u0010\u0082\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bª\u0002\u0010=R(\u0010%\u001a\u00020$2\u0007\u0010Ä\u0001\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b\u0083\u0003\u0010\u0084\u0003\"\u0005\b\u00ad\u0001\u0010'R\u0018\u0010\u0087\u0003\u001a\u00030\u0085\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010\u0086\u0003R\u0016\u0010\u0089\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0003\u0010=R\u0016\u0010\u008b\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0003\u0010=R\u0016\u0010\u008d\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0003\u0010=R\u0016\u0010\u008f\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0003\u0010=R\u0019\u0010\u0091\u0003\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010\u0090\u0003R\u001d\u0010\u0092\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u007f8VX\u0096\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010\u0082\u0001¨\u0006\u0093\u0003"}, d2 = {"Lw2/j0;", "Lk1/h;", "Lu2/r0;", "Lw2/s1;", "Lu2/v;", "Ld3/q;", "Lw2/g;", "", "Lw2/r1$b;", "", "isVirtual", "", "semanticsId", "<init>", "(ZI)V", "", "u1", "()V", "V0", "instance", "", "K", "(Lw2/j0;)Ljava/lang/String;", "child", "p1", "(Lw2/j0;)V", "Ld3/o;", "D", "()Ld3/o;", "depth", "G", "(I)Ljava/lang/String;", "Lw2/a0;", "v0", "()Lw2/a0;", "r1", "Landroidx/compose/ui/Modifier;", "modifier", "B", "(Landroidx/compose/ui/Modifier;)V", "K1", "R0", "F", "d2", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "Z", "()Landroid/view/View;", "index", "N0", "(ILw2/j0;)V", "s1", "count", "y1", "(II)V", "x1", "from", "to", "o1", "(III)V", "j", "()Z", "A1", "U0", "Lw2/r1;", "owner", "C", "(Lw2/r1;)V", "I", "toString", "()Ljava/lang/String;", "height", "n1", "(I)I", "width", "m1", "j1", "i1", "l1", "k1", "h1", "g1", "", "e", "", "M1", "(Ljava/lang/Throwable;)Ljava/lang/Void;", "O0", "T0", "x", "y", "t1", "z1", "b1", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lh2/c;", "graphicsLayer", "draw$ui_release", "(Landroidx/compose/ui/graphics/c0;Lh2/c;)V", "draw", "Le2/e;", "pointerPosition", "Lw2/w;", "hitTestResult", "Lq2/o0;", "pointerType", "isInLayer", "J0", "(JLw2/w;IZ)V", "hitSemanticsEntities", "L0", "it", "J1", "forceRequest", "scheduleMeasureAndLayout", "invalidateIntrinsics", "H1", "(ZZZ)V", "D1", "Q0", "S0", "q1", "F1", "(Z)V", "B1", "J", "", "Lu2/h0;", "w", "()Ljava/util/List;", "P0", "Lu3/b;", "constraints", "Z0", "(Lu3/b;)Z", "v1", "c1", "f1", "d1", "e1", "g", "o", "E", "L1", "n", "f", "a", "b", "v", "()I", "a2", "(I)V", "Lu3/n;", "c", "u0", "()J", "V1", "(J)V", "offsetFromRoot", "Lu3/r;", "d", "c0", "S1", "lastSize", "x0", "Y1", "outerToInnerOffset", "y0", "Z1", "outerToInnerOffsetDirty", "getCompositeKeyHash", "compositeKeyHash", "h", "Y0", "setVirtualLookaheadRoot$ui_release", "isVirtualLookaheadRoot", "newRoot", "i", "Lw2/j0;", "j0", "()Lw2/j0;", "T1", "lookaheadRoot", "virtualChildrenCount", "Lw2/b1;", "k", "Lw2/b1;", "_foldedChildren", "Lm1/c;", "l", "Lm1/c;", "_unfoldedChildren", "m", "unfoldedVirtualChildrenListDirty", "_foldedParent", "value", "Lw2/r1;", "z0", "()Lw2/r1;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", "p", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "a0", "()Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Q1", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "interopViewFactoryHolder", "q", "S", "setDepth$ui_release", "r", "ignoreRemeasureRequests", "s", "isSemanticsInvalidated$ui_release", "b2", "isSemanticsInvalidated", "t", "Ld3/o;", "_semanticsConfiguration", "u", "isCurrentlyCalculatingSemanticsConfiguration", "_zSortedChildren", "zSortedChildrenInvalidated", "Lu2/d0;", "Lu2/d0;", "n0", "()Lu2/d0;", "(Lu2/d0;)V", "measurePolicy", "Lw2/a0;", "intrinsicsPolicy", "Lu3/d;", "z", "Lu3/d;", "getDensity", "()Lu3/d;", "(Lu3/d;)V", "density", "Lu3/t;", "A", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "(Lu3/t;)V", "layoutDirection", "Landroidx/compose/ui/platform/h3;", "Landroidx/compose/ui/platform/h3;", "E0", "()Landroidx/compose/ui/platform/h3;", "(Landroidx/compose/ui/platform/h3;)V", "viewConfiguration", "Lk1/c0;", "Lk1/c0;", "R", "()Lk1/c0;", "(Lk1/c0;)V", "compositionLocalMap", "Lw2/j0$g;", "Lw2/j0$g;", "b0", "()Lw2/j0$g;", "R1", "(Lw2/j0$g;)V", "intrinsicsUsageByParent", "previousIntrinsicsUsageByParent", "N", "N1", "getCanMultiMeasure$ui_release$annotations", "canMultiMeasure", "Lw2/d1;", "Lw2/d1;", "t0", "()Lw2/d1;", "nodes", "Lw2/o0;", "H", "Lw2/o0;", "d0", "()Lw2/o0;", "layoutDelegate", "Landroidx/compose/ui/layout/k;", "Landroidx/compose/ui/layout/k;", "C0", "()Landroidx/compose/ui/layout/k;", "c2", "(Landroidx/compose/ui/layout/k;)V", "subcompositionsState", "Lw2/f1;", "Lw2/f1;", "_innerLayerCoordinator", "getInnerLayerCoordinatorIsDirty$ui_release", "P1", "innerLayerCoordinatorIsDirty", "L", "Landroidx/compose/ui/Modifier;", "_modifier", "M", "pendingModifier", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnAttach$ui_release", "()Lkotlin/jvm/functions/Function1;", "W1", "(Lkotlin/jvm/functions/Function1;)V", "onAttach", "O", "getOnDetach$ui_release", "X1", "onDetach", "P", "s0", "U1", "needsOnGloballyPositionedDispatch", "Q", "U", "O1", "globallyPositionedObservers", "isDeactivated", "Lx1/f;", "D0", "()Lx1/f;", "traceContext", "", "G0", "()F", "zIndex", "X0", "()Ljava/lang/Boolean;", "isPlacedInLookahead", "T", "foldedChildren", "Lu2/c0;", "childMeasurables", "childLookaheadMeasurables", "I0", "()Lm1/c;", "_children", "children", "A0", "parent", "isAttached", "Lw2/j0$e;", "f0", "()Lw2/j0$e;", "layoutState", "Lw2/u0;", "i0", "()Lw2/u0;", "lookaheadPassDelegate", "Lw2/w0;", "l0", "()Lw2/w0;", "measurePassDelegate", "semanticsConfiguration", "H0", "getZSortedChildren$annotations", "zSortedChildren", "q0", "isValidOwnerScope", "V", "hasFixedInnerContentConstraints", "F0", "W", "alignmentLinesRequired", "Lw2/l0;", "k0", "()Lw2/l0;", "mDrawScope", "isPlaced", "W0", "isPlacedByParent", "B0", "placeOrder", "o0", "measuredByParent", "p0", "measuredByParentInLookahead", "X", "()Lw2/f1;", "innerCoordinator", "w0", "outerCoordinator", "Y", "innerLayerCoordinator", "applyingModifierOnAttach", "r0", "()Landroidx/compose/ui/Modifier;", "Lu2/r;", "()Lu2/r;", "coordinates", "m0", "measurePending", "e0", "layoutPending", "h0", "lookaheadMeasurePending", "g0", "lookaheadLayoutPending", "()Ld3/q;", "parentInfo", "childrenInfo", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 8 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 9 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 10 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 11 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 12 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 13 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,1593:1\n1367#1,7:1600\n1367#1,7:1686\n1220#1,2:1694\n1222#1,2:1705\n207#1:1709\n207#1:1881\n207#1:1890\n1357#1,7:1962\n207#1:2097\n207#1:2106\n207#1:2115\n1367#1,7:2129\n1107#2:1594\n1085#2,2:1595\n1107#2:1597\n1085#2,2:1598\n1107#2:1608\n1085#2,2:1609\n1107#2:1762\n1085#2,2:1763\n1107#2:1824\n1085#2,2:1825\n1107#2:1932\n1085#2,2:1933\n1107#2:2001\n1085#2,2:2002\n1107#2:2066\n1085#2,2:2067\n48#3:1607\n46#3:1612\n50#3:1646\n30#3:1648\n50#3:1649\n46#3:1651\n46#3:1671\n46#3:1696\n1#4:1611\n424#5,5:1613\n144#5:1618\n429#5,3:1619\n424#5,8:1622\n436#5,8:1630\n472#5:1647\n472#5:1650\n424#5,8:1652\n424#5,8:1672\n424#5,8:1697\n144#5:1708\n424#5,8:1710\n424#5,8:1882\n424#5,8:1891\n424#5,8:2031\n424#5,8:2098\n424#5,8:2107\n424#5,8:2116\n57#6,4:1638\n103#6,4:1642\n57#6,4:1661\n57#6,4:1665\n78#6,5:1681\n78#6,5:1854\n103#6,4:1859\n103#6,4:1863\n57#6,4:1877\n103#6,4:2124\n90#7:1660\n90#7:1669\n114#7:1670\n90#7:1680\n90#7:1693\n90#7:1707\n94#7:1730\n138#7:1792\n94#7:1867\n118#7:1868\n94#7:1869\n118#7:1870\n114#7:1871\n110#7:1899\n110#7:1916\n82#7:1969\n106#7:2039\n90#7:2128\n654#8,6:1718\n654#8,6:1724\n633#8,6:1731\n654#8,3:1737\n639#8,2:1740\n642#8,2:1785\n657#8,3:1787\n644#8:1790\n634#8:1791\n633#8,6:1793\n654#8,3:1799\n639#8,2:1802\n642#8,2:1847\n657#8,3:1849\n644#8:1852\n634#8:1853\n633#8,6:1900\n654#8,3:1906\n639#8,2:1909\n642#8,2:1955\n657#8,3:1957\n644#8:1960\n634#8:1961\n633#8,6:1970\n654#8,3:1976\n639#8,2:1979\n642#8,2:2024\n657#8,3:2026\n644#8:2029\n634#8:2030\n450#9,6:1742\n460#9,2:1749\n462#9,8:1754\n470#9,9:1765\n479#9,8:1777\n450#9,6:1804\n460#9,2:1811\n462#9,8:1816\n470#9,9:1827\n479#9,8:1839\n450#9,5:1911\n455#9:1917\n460#9,2:1919\n462#9,8:1924\n470#9,9:1935\n479#9,8:1947\n450#9,6:1981\n460#9,2:1988\n462#9,8:1993\n470#9,9:2004\n479#9,8:2016\n450#9,6:2046\n460#9,2:2053\n462#9,8:2058\n470#9,9:2069\n479#9,8:2081\n247#10:1748\n247#10:1810\n247#10:1918\n247#10:1987\n247#10:2052\n240#11,3:1751\n243#11,3:1774\n240#11,3:1813\n243#11,3:1836\n240#11,3:1921\n243#11,3:1944\n240#11,3:1990\n243#11,3:2013\n240#11,3:2055\n243#11,3:2078\n1573#12,5:1872\n117#13:2040\n106#13,5:2041\n111#13,8:2089\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n120#1:1600,7\n592#1:1686,7\n600#1:1694,2\n600#1:1705,2\n679#1:1709\n1211#1:1881\n1216#1:1890\n1259#1:1962,7\n1389#1:2097\n1410#1:2106\n1422#1:2115\n1487#1:2129,7\n139#1:1594\n139#1:1595,2\n628#1:1597\n628#1:1598,2\n153#1:1608\n153#1:1609,2\n781#1:1762\n781#1:1763,2\n791#1:1824\n791#1:1825,2\n1246#1:1932\n1246#1:1933,2\n1328#1:2001\n1328#1:2002,2\n1352#1:2066\n1352#1:2067,2\n143#1:1607\n155#1:1612\n342#1:1646\n352#1:1648\n353#1:1649\n378#1:1651\n552#1:1671\n600#1:1696\n155#1:1613,5\n157#1:1618\n155#1:1619,3\n207#1:1622,8\n210#1:1630,8\n342#1:1647\n353#1:1650\n378#1:1652,8\n552#1:1672,8\n600#1:1697,8\n643#1:1708\n679#1:1710,8\n1211#1:1882,8\n1216#1:1891,8\n1330#1:2031,8\n1389#1:2098,8\n1410#1:2107,8\n1422#1:2116,8\n291#1:1638,4\n338#1:1642,4\n503#1:1661,4\n506#1:1665,4\n580#1:1681,5\n920#1:1854,5\n949#1:1859,4\n952#1:1863,4\n1151#1:1877,4\n1440#1:2124,4\n464#1:1660\n531#1:1669\n544#1:1670\n565#1:1680\n596#1:1693\n616#1:1707\n781#1:1730\n791#1:1792\n964#1:1867\n965#1:1868\n968#1:1869\n969#1:1870\n971#1:1871\n1246#1:1899\n1247#1:1916\n1328#1:1969\n1352#1:2039\n1460#1:2128\n761#1:1718,6\n772#1:1724,6\n781#1:1731,6\n781#1:1737,3\n781#1:1740,2\n781#1:1785,2\n781#1:1787,3\n781#1:1790\n781#1:1791\n791#1:1793,6\n791#1:1799,3\n791#1:1802,2\n791#1:1847,2\n791#1:1849,3\n791#1:1852\n791#1:1853\n1246#1:1900,6\n1246#1:1906,3\n1246#1:1909,2\n1246#1:1955,2\n1246#1:1957,3\n1246#1:1960\n1246#1:1961\n1328#1:1970,6\n1328#1:1976,3\n1328#1:1979,2\n1328#1:2024,2\n1328#1:2026,3\n1328#1:2029\n1328#1:2030\n781#1:1742,6\n781#1:1749,2\n781#1:1754,8\n781#1:1765,9\n781#1:1777,8\n791#1:1804,6\n791#1:1811,2\n791#1:1816,8\n791#1:1827,9\n791#1:1839,8\n1246#1:1911,5\n1246#1:1917\n1246#1:1919,2\n1246#1:1924,8\n1246#1:1935,9\n1246#1:1947,8\n1328#1:1981,6\n1328#1:1988,2\n1328#1:1993,8\n1328#1:2004,9\n1328#1:2016,8\n1352#1:2046,6\n1352#1:2053,2\n1352#1:2058,8\n1352#1:2069,9\n1352#1:2081,8\n781#1:1748\n791#1:1810\n1246#1:1918\n1328#1:1987\n1352#1:2052\n781#1:1751,3\n781#1:1774,3\n791#1:1813,3\n791#1:1836,3\n1246#1:1921,3\n1246#1:1944,3\n1328#1:1990,3\n1328#1:2013,3\n1352#1:2055,3\n1352#1:2078,3\n1054#1:1872,5\n1352#1:2040\n1352#1:2041,5\n1352#1:2089,8\n*E\n"})
public final class j0 implements p008k1.h, u2.r0, s1, u2.v, p004d3.q, w2.g, r1.b {

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int T = 8;
    private static final f U = new c();
    private static final Function0<j0> V = a.f22532a;
    private static final h3 W = new b();
    private static final Comparator<j0> X = new Comparator() { // from class: w2.i0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j0.s((j0) obj, (j0) obj2);
        }
    };

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private u3.t layoutDirection;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private h3 viewConfiguration;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private p008k1.c0 compositionLocalMap;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private g intrinsicsUsageByParent;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private g previousIntrinsicsUsageByParent;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private boolean canMultiMeasure;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final d1 nodes;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final o0 layoutDelegate;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private androidx.compose.ui.layout.k subcompositionsState;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private f1 _innerLayerCoordinator;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private boolean innerLayerCoordinatorIsDirty;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private Modifier _modifier;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private Modifier pendingModifier;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private Function1<? super r1, Unit> onAttach;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private Function1<? super r1, Unit> onDetach;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private boolean needsOnGloballyPositionedDispatch;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private int globallyPositionedObservers;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private boolean isDeactivated;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isVirtual;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int semanticsId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long offsetFromRoot;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long lastSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long outerToInnerOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean outerToInnerOffsetDirty;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int compositeKeyHash;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isVirtualLookaheadRoot;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private j0 lookaheadRoot;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int virtualChildrenCount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b1<j0> _foldedChildren;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private m1.c<j0> _unfoldedChildren;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean unfoldedVirtualChildrenListDirty;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private j0 _foldedParent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private r1 owner;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private AndroidViewHolder interopViewFactoryHolder;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int depth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean ignoreRemeasureRequests;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isSemanticsInvalidated;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private p004d3.o _semanticsConfiguration;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean isCurrentlyCalculatingSemanticsConfiguration;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final m1.c<j0> _zSortedChildren;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean zSortedChildrenInvalidated;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private u2.d0 measurePolicy;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private a0 intrinsicsPolicy;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private u3.d density;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw2/j0;", "a", "()Lw2/j0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22532a = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 invoke() {
            return new j0(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0011"}, d2 = {"w2/j0$b", "Landroidx/compose/ui/platform/h3;", "", "f", "()J", "longPressTimeoutMillis", "e", "doubleTapTimeoutMillis", "a", "doubleTapMinTimeMillis", "", "c", "()F", "touchSlop", "Lu3/k;", "g", "minimumTouchTargetSize", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements h3 {
        b() {
        }

        @Override // androidx.compose.ui.platform.h3
        public long a() {
            return 40L;
        }

        @Override // androidx.compose.ui.platform.h3
        public float c() {
            return 16.0f;
        }

        @Override // androidx.compose.ui.platform.h3
        public long e() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.h3
        public long f() {
            return 400L;
        }

        @Override // androidx.compose.ui.platform.h3
        public long g() {
            return u3.k.INSTANCE.b();
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"w2/j0$c", "Lw2/j0$f;", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "", "i", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Ljava/lang/Void;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends f {
        c() {
            super("Undefined intrinsics block and it is required");
        }

        @Override // u2.d0
        public /* bridge */ /* synthetic */ u2.e0 e(androidx.compose.ui.layout.m mVar, List list, long j6) {
            return (u2.e0) i(mVar, list, j6);
        }

        public Void i(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    }

    /* JADX INFO: renamed from: w2.j0$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\nj\b\u0012\u0004\u0012\u00020\u0005`\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lw2/j0$d;", "", "<init>", "()V", "Lkotlin/Function0;", "Lw2/j0;", "Constructor", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "ZComparator", "Ljava/util/Comparator;", "b", "()Ljava/util/Comparator;", "Lw2/j0$f;", "ErrorMeasurePolicy", "Lw2/j0$f;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function0<j0> a() {
            return j0.V;
        }

        public final Comparator<j0> b() {
            return j0.X;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lw2/j0$e;", "", "<init>", "(Ljava/lang/String;I)V", "Measuring", "LookaheadMeasuring", "LayingOut", "LookaheadLayingOut", "Idle", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum e {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0011\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ)\u0010\u0012\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lw2/j0$f;", "Lu2/d0;", "", "error", "<init>", "(Ljava/lang/String;)V", "Lu2/o;", "", "Lu2/n;", "measurables", "", "height", "", "h", "(Lu2/o;Ljava/util/List;I)Ljava/lang/Void;", "width", "g", "d", "a", "Ljava/lang/String;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class f implements u2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String error;

        public f(String str) {
            this.error = str;
        }

        public Void a(u2.o oVar, List<? extends u2.n> list, int i6) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // u2.d0
        public /* bridge */ /* synthetic */ int b(u2.o oVar, List list, int i6) {
            return ((Number) a(oVar, list, i6)).intValue();
        }

        @Override // u2.d0
        public /* bridge */ /* synthetic */ int c(u2.o oVar, List list, int i6) {
            return ((Number) h(oVar, list, i6)).intValue();
        }

        public Void d(u2.o oVar, List<? extends u2.n> list, int i6) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // u2.d0
        public /* bridge */ /* synthetic */ int f(u2.o oVar, List list, int i6) {
            return ((Number) d(oVar, list, i6)).intValue();
        }

        public Void g(u2.o oVar, List<? extends u2.n> list, int i6) {
            throw new IllegalStateException(this.error.toString());
        }

        public Void h(u2.o oVar, List<? extends u2.n> list, int i6) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // u2.d0
        public /* bridge */ /* synthetic */ int j(u2.o oVar, List list, int i6) {
            return ((Number) g(oVar, list, i6)).intValue();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lw2/j0$g;", "", "<init>", "(Ljava/lang/String;I)V", "InMeasureBlock", "InLayoutBlock", "NotUsed", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum g {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<g> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22534a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f22534a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i extends Lambda implements Function0<Unit> {
        i() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m75invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m75invoke() {
            j0.this.getLayoutDelegate().C();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode$calculateSemanticsConfiguration$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1593:1\n90#2:1594\n670#3,16:1595\n686#3,3:1655\n450#4,5:1611\n455#4:1617\n460#4,2:1619\n462#4,8:1624\n470#4,9:1635\n479#4,8:1647\n1#5:1616\n247#6:1618\n240#7,3:1621\n243#7,3:1644\n1107#8:1632\n1085#8,2:1633\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode$calculateSemanticsConfiguration$1\n*L\n481#1:1594\n481#1:1595,16\n481#1:1655,3\n481#1:1611,5\n481#1:1617\n481#1:1619,2\n481#1:1624,8\n481#1:1635,9\n481#1:1647,8\n481#1:1618\n481#1:1621,3\n481#1:1644,3\n481#1:1632\n481#1:1633,2\n*E\n"})
    static final class j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<p004d3.o> f22537b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Ref.ObjectRef<p004d3.o> objectRef) {
            super(0);
            this.f22537b = objectRef;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m76invoke();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v6 */
        /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
            	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
            	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
            */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m76invoke() {
            /*
                r10 = this;
                w2.j0 r0 = w2.j0.this
                w2.d1 r0 = r0.getNodes()
                r1 = 8
                int r1 = w2.h1.a(r1)
                kotlin.jvm.internal.Ref$ObjectRef<d3.o> r10 = r10.f22537b
                int r2 = w2.d1.c(r0)
                r2 = r2 & r1
                if (r2 == 0) goto L9d
                androidx.compose.ui.Modifier$c r0 = r0.getTail()
            L19:
                if (r0 == 0) goto L9d
                int r2 = r0.getKindSet()
                r2 = r2 & r1
                if (r2 == 0) goto L97
                r2 = 0
                r3 = r0
                r4 = r2
            L25:
                if (r3 == 0) goto L97
                boolean r5 = r3 instanceof w2.c2
                r6 = 1
                if (r5 == 0) goto L53
                w2.c2 r3 = (w2.c2) r3
                boolean r5 = r3.getIsClearingSemantics()
                if (r5 == 0) goto L3e
                d3.o r5 = new d3.o
                r5.<init>()
                r10.element = r5
                r5.t(r6)
            L3e:
                boolean r5 = r3.getMergeDescendants()
                if (r5 == 0) goto L4b
                java.lang.Object r5 = r10.element
                d3.o r5 = (p004d3.o) r5
                r5.u(r6)
            L4b:
                java.lang.Object r5 = r10.element
                d3.f0 r5 = (p004d3.f0) r5
                r3.D0(r5)
                goto L92
            L53:
                int r5 = r3.getKindSet()
                r5 = r5 & r1
                if (r5 == 0) goto L92
                boolean r5 = r3 instanceof w2.m
                if (r5 == 0) goto L92
                r5 = r3
                w2.m r5 = (w2.m) r5
                androidx.compose.ui.Modifier$c r5 = r5.getDelegate()
                r7 = 0
                r8 = r7
            L67:
                if (r5 == 0) goto L8f
                int r9 = r5.getKindSet()
                r9 = r9 & r1
                if (r9 == 0) goto L8a
                int r8 = r8 + 1
                if (r8 != r6) goto L76
                r3 = r5
                goto L8a
            L76:
                if (r4 != 0) goto L81
                m1.c r4 = new m1.c
                r9 = 16
                androidx.compose.ui.Modifier$c[] r9 = new androidx.compose.ui.Modifier.c[r9]
                r4.<init>(r9, r7)
            L81:
                if (r3 == 0) goto L87
                r4.c(r3)
                r3 = r2
            L87:
                r4.c(r5)
            L8a:
                androidx.compose.ui.Modifier$c r5 = r5.getChild()
                goto L67
            L8f:
                if (r8 != r6) goto L92
                goto L25
            L92:
                androidx.compose.ui.Modifier$c r3 = w2.k.b(r4)
                goto L25
            L97:
                androidx.compose.ui.Modifier$c r0 = r0.getParent()
                goto L19
            L9d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: w2.j0.j.m76invoke():void");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j0() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void B(Modifier modifier) throws KotlinNothingValueException {
        boolean zQ = this.nodes.q(h1.a(16));
        boolean zQ2 = this.nodes.q(h1.a(1024));
        this._modifier = modifier;
        this.nodes.F(modifier);
        boolean zQ3 = this.nodes.q(h1.a(16));
        boolean zQ4 = this.nodes.q(h1.a(1024));
        this.layoutDelegate.Z();
        if (this.lookaheadRoot == null && this.nodes.q(h1.a(512))) {
            T1(this);
        }
        if (zQ == zQ3 && zQ2 == zQ4) {
            return;
        }
        n0.b(this).getRectManager().r(this, zQ4, zQ3);
    }

    public static /* synthetic */ void C1(j0 j0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        j0Var.B1(z6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final p004d3.o D() throws KotlinNothingValueException {
        this.isCurrentlyCalculatingSemanticsConfiguration = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new p004d3.o();
        n0.b(this).getSnapshotObserver().j(this, new j(objectRef));
        this.isCurrentlyCalculatingSemanticsConfiguration = false;
        return (p004d3.o) objectRef.element;
    }

    private final x1.f D0() {
        return (x1.f) getCompositionLocalMap().b(x1.j.c());
    }

    public static /* synthetic */ void E1(j0 j0Var, boolean z6, boolean z7, boolean z8, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        if ((i6 & 2) != 0) {
            z7 = true;
        }
        if ((i6 & 4) != 0) {
            z8 = true;
        }
        j0Var.D1(z6, z7, z8);
    }

    private final void F() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = g.NotUsed;
        m1.c<j0> cVarI0 = I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.intrinsicsUsageByParent == g.InLayoutBlock) {
                j0Var.F();
            }
        }
    }

    private final String G(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < depth; i6++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        m1.c<j0> cVarI0 = I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i7 = 0; i7 < size; i7++) {
            sb.append(j0VarArr[i7].G(depth + 1));
        }
        String string = sb.toString();
        if (depth != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final float G0() {
        return l0().Q1();
    }

    public static /* synthetic */ void G1(j0 j0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        j0Var.F1(z6);
    }

    static /* synthetic */ String H(j0 j0Var, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 0;
        }
        return j0Var.G(i6);
    }

    public static /* synthetic */ void I1(j0 j0Var, boolean z6, boolean z7, boolean z8, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        if ((i6 & 2) != 0) {
            z7 = true;
        }
        if ((i6 & 4) != 0) {
            z8 = true;
        }
        j0Var.H1(z6, z7, z8);
    }

    private final String K(j0 instance) {
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot insert ");
        sb.append(instance);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(H(this, 0, 1, null));
        sb.append(" Other tree: ");
        j0 j0Var = instance._foldedParent;
        sb.append(j0Var != null ? H(j0Var, 0, 1, null) : null);
        return sb.toString();
    }

    public static /* synthetic */ void K0(j0 j0Var, long j6, w wVar, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            i6 = q2.o0.INSTANCE.e();
        }
        int i8 = i6;
        if ((i7 & 8) != 0) {
            z6 = true;
        }
        j0Var.J0(j6, wVar, i8, z6);
    }

    private final void K1() {
        this.nodes.y();
    }

    public static /* synthetic */ void M0(j0 j0Var, long j6, w wVar, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            i6 = q2.o0.INSTANCE.d();
        }
        int i8 = i6;
        if ((i7 & 8) != 0) {
            z6 = true;
        }
        j0Var.L0(j6, wVar, i8, z6);
    }

    private final void R0() {
        long j6 = this.offsetFromRoot;
        u3.n.Companion companion = u3.n.INSTANCE;
        if (u3.n.h(j6, companion.a())) {
            return;
        }
        this.offsetFromRoot = companion.a();
        m1.c<j0> cVarI0 = I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0VarArr[i6].R0();
        }
    }

    private final void T1(j0 j0Var) {
        if (Intrinsics.areEqual(j0Var, this.lookaheadRoot)) {
            return;
        }
        this.lookaheadRoot = j0Var;
        if (j0Var != null) {
            this.layoutDelegate.a();
            f1 wrapped = X().getWrapped();
            for (f1 f1VarW0 = w0(); !Intrinsics.areEqual(f1VarW0, wrapped) && f1VarW0 != null; f1VarW0 = f1VarW0.getWrapped()) {
                f1VarW0.F2();
            }
        } else {
            this.layoutDelegate.I();
        }
        Q0();
    }

    private final void V0() {
        j0 j0Var;
        if (this.virtualChildrenCount > 0) {
            this.unfoldedVirtualChildrenListDirty = true;
        }
        if (!this.isVirtual || (j0Var = this._foldedParent) == null) {
            return;
        }
        j0Var.V0();
    }

    public static /* synthetic */ boolean a1(j0 j0Var, u3.b bVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = j0Var.layoutDelegate.k();
        }
        return j0Var.Z0(bVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void p1(j0 child) throws KotlinNothingValueException {
        if (child.layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            o0 o0Var = this.layoutDelegate;
            o0Var.L(o0Var.getChildrenAccessingCoordinatesDuringPlacement() - 1);
        }
        if (this.owner != null) {
            child.I();
        }
        child._foldedParent = null;
        if (child.globallyPositionedObservers > 0) {
            O1(this.globallyPositionedObservers - 1);
        }
        child.w0().E3(null);
        if (child.isVirtual) {
            this.virtualChildrenCount--;
            m1.c<j0> cVarC = child._foldedChildren.c();
            j0[] j0VarArr = cVarC.content;
            int size = cVarC.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                j0VarArr[i6].w0().E3(null);
            }
        }
        V0();
        s1();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void r1() throws KotlinNothingValueException {
        Q0();
        j0 j0VarA0 = A0();
        if (j0VarA0 != null) {
            j0VarA0.O0();
        }
        P0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(j0 j0Var, j0 j0Var2) {
        return j0Var.G0() == j0Var2.G0() ? Intrinsics.compare(j0Var.B0(), j0Var2.B0()) : Float.compare(j0Var.G0(), j0Var2.G0());
    }

    private final void u1() {
        if (this.unfoldedVirtualChildrenListDirty) {
            this.unfoldedVirtualChildrenListDirty = false;
            m1.c<j0> cVar = this._unfoldedChildren;
            if (cVar == null) {
                cVar = new m1.c<>(new j0[16], 0);
                this._unfoldedChildren = cVar;
            }
            cVar.i();
            m1.c<j0> cVarC = this._foldedChildren.c();
            j0[] j0VarArr = cVarC.content;
            int size = cVarC.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                j0 j0Var = j0VarArr[i6];
                if (j0Var.isVirtual) {
                    cVar.f(cVar.getSize(), j0Var.I0());
                } else {
                    cVar.c(j0Var);
                }
            }
            this.layoutDelegate.C();
        }
    }

    private final a0 v0() {
        a0 a0Var = this.intrinsicsPolicy;
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(this, getMeasurePolicy());
        this.intrinsicsPolicy = a0Var2;
        return a0Var2;
    }

    public static /* synthetic */ boolean w1(j0 j0Var, u3.b bVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = j0Var.layoutDelegate.j();
        }
        return j0Var.v1(bVar);
    }

    public final j0 A0() {
        j0 j0Var = this._foldedParent;
        while (j0Var != null && j0Var.isVirtual) {
            j0Var = j0Var._foldedParent;
        }
        return j0Var;
    }

    public final void A1() {
        if (this.isCurrentlyCalculatingSemanticsConfiguration) {
            return;
        }
        n0.b(this).d(this);
    }

    public final int B0() {
        return l0().M1();
    }

    public final void B1(boolean forceRequest) {
        r1 r1Var;
        if (this.isVirtual || (r1Var = this.owner) == null) {
            return;
        }
        r1Var.E(this, true, forceRequest);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public final void C(r1 owner) throws KotlinNothingValueException {
        boolean z6;
        j0 j0Var;
        if (!(this.owner == null)) {
            t2.a.b("Cannot attach " + this + " as it already is attached.  Tree: " + H(this, 0, 1, null));
        }
        j0 j0Var2 = this._foldedParent;
        if (j0Var2 == null) {
            z6 = true;
        } else if (Intrinsics.areEqual(j0Var2 != null ? j0Var2.owner : null, owner)) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            StringBuilder sb = new StringBuilder();
            sb.append("Attaching to a different owner(");
            sb.append(owner);
            sb.append(") than the parent's owner(");
            j0 j0VarA0 = A0();
            sb.append(j0VarA0 != null ? j0VarA0.owner : null);
            sb.append("). This tree: ");
            sb.append(H(this, 0, 1, null));
            sb.append(" Parent tree: ");
            j0 j0Var3 = this._foldedParent;
            sb.append(j0Var3 != null ? H(j0Var3, 0, 1, null) : null);
            t2.a.b(sb.toString());
        }
        j0 j0VarA1 = A0();
        if (j0VarA1 == null) {
            l0().y2(true);
            u0 u0VarI0 = i0();
            if (u0VarI0 != null) {
                u0VarI0.h2();
            }
        }
        w0().E3(j0VarA1 != null ? j0VarA1.X() : null);
        this.owner = owner;
        this.depth = (j0VarA1 != null ? j0VarA1.depth : -1) + 1;
        Modifier modifier = this.pendingModifier;
        if (modifier != null) {
            B(modifier);
        }
        this.pendingModifier = null;
        if (!y1.h.isSemanticAutofillEnabled && this.nodes.q(h1.a(8))) {
            U0();
        }
        owner.w(this);
        if (this.isVirtualLookaheadRoot) {
            T1(this);
        } else {
            j0 j0Var4 = this._foldedParent;
            if (j0Var4 == null || (j0Var = j0Var4.lookaheadRoot) == null) {
                j0Var = this.lookaheadRoot;
            }
            T1(j0Var);
            if (this.lookaheadRoot == null && this.nodes.q(h1.a(512))) {
                T1(this);
            }
        }
        if (!getIsDeactivated()) {
            this.nodes.t();
        }
        m1.c<j0> cVarC = this._foldedChildren.c();
        j0[] j0VarArr = cVarC.content;
        int size = cVarC.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0VarArr[i6].C(owner);
        }
        if (!getIsDeactivated()) {
            this.nodes.z();
        }
        Q0();
        if (j0VarA1 != null) {
            j0VarA1.Q0();
        }
        Function1<? super r1, Unit> function1 = this.onAttach;
        if (function1 != null) {
            function1.invoke(owner);
        }
        this.layoutDelegate.Z();
        if (y1.h.isSemanticAutofillEnabled && !getIsDeactivated() && this.nodes.q(h1.a(8))) {
            U0();
        }
        owner.t(this);
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public final androidx.compose.ui.layout.k getSubcompositionsState() {
        return this.subcompositionsState;
    }

    public final void D1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        if (!(this.lookaheadRoot != null)) {
            t2.a.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        r1 r1Var = this.owner;
        if (r1Var == null || this.ignoreRemeasureRequests || this.isVirtual) {
            return;
        }
        r1Var.i(this, true, forceRequest, scheduleMeasureAndLayout);
        if (invalidateIntrinsics) {
            u0 u0VarI0 = i0();
            Intrinsics.checkNotNull(u0VarI0);
            u0VarI0.N1(forceRequest);
        }
    }

    public final void E() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = g.NotUsed;
        m1.c<j0> cVarI0 = I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            if (j0Var.intrinsicsUsageByParent != g.NotUsed) {
                j0Var.E();
            }
        }
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public h3 getViewConfiguration() {
        return this.viewConfiguration;
    }

    public int F0() {
        return this.layoutDelegate.A();
    }

    public final void F1(boolean forceRequest) {
        r1 r1Var;
        if (this.isVirtual || (r1Var = this.owner) == null) {
            return;
        }
        r1.h(r1Var, this, false, forceRequest, 2, null);
    }

    public final m1.c<j0> H0() {
        if (this.zSortedChildrenInvalidated) {
            this._zSortedChildren.i();
            m1.c<j0> cVar = this._zSortedChildren;
            cVar.f(cVar.getSize(), I0());
            this._zSortedChildren.A(X);
            this.zSortedChildrenInvalidated = false;
        }
        return this._zSortedChildren;
    }

    public final void H1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        r1 r1Var;
        if (this.ignoreRemeasureRequests || this.isVirtual || (r1Var = this.owner) == null) {
            return;
        }
        r1.f(r1Var, this, false, forceRequest, scheduleMeasureAndLayout, 2, null);
        if (invalidateIntrinsics) {
            l0().U1(forceRequest);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void I() throws KotlinNothingValueException {
        r1 r1Var = this.owner;
        if (r1Var == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot detach node that is already detached!  Tree: ");
            j0 j0VarA0 = A0();
            sb.append(j0VarA0 != null ? H(j0VarA0, 0, 1, null) : null);
            t2.a.c(sb.toString());
            throw new KotlinNothingValueException();
        }
        j0 j0VarA1 = A0();
        if (j0VarA1 != null) {
            j0VarA1.O0();
            j0VarA1.Q0();
            w0 w0VarL0 = l0();
            g gVar = g.NotUsed;
            w0VarL0.x2(gVar);
            u0 u0VarI0 = i0();
            if (u0VarI0 != null) {
                u0VarI0.v2(gVar);
            }
        }
        this.layoutDelegate.K();
        f1 wrapped = X().getWrapped();
        for (f1 f1VarW0 = w0(); !Intrinsics.areEqual(f1VarW0, wrapped) && f1VarW0 != null; f1VarW0 = f1VarW0.getWrapped()) {
            f1VarW0.m3();
        }
        Function1<? super r1, Unit> function1 = this.onDetach;
        if (function1 != null) {
            function1.invoke(r1Var);
        }
        if (!y1.h.isSemanticAutofillEnabled && this.nodes.q(h1.a(8))) {
            U0();
        }
        this.nodes.A();
        this.ignoreRemeasureRequests = true;
        m1.c<j0> cVarC = this._foldedChildren.c();
        j0[] j0VarArr = cVarC.content;
        int size = cVarC.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0VarArr[i6].I();
        }
        Unit unit = Unit.INSTANCE;
        this.ignoreRemeasureRequests = false;
        this.nodes.u();
        r1Var.n(this);
        this.owner = null;
        this.offsetFromRoot = u3.n.INSTANCE.a();
        T1(null);
        this.depth = 0;
        l0().o2();
        u0 u0VarI1 = i0();
        if (u0VarI1 != null) {
            u0VarI1.k2();
        }
        if (y1.h.isSemanticAutofillEnabled && this.nodes.q(h1.a(8))) {
            p004d3.o oVar = this._semanticsConfiguration;
            this._semanticsConfiguration = null;
            this.isSemanticsInvalidated = false;
            r1Var.getSemanticsOwner().e(this, oVar);
            r1Var.J();
        }
    }

    public final m1.c<j0> I0() {
        d2();
        if (this.virtualChildrenCount == 0) {
            return this._foldedChildren.c();
        }
        m1.c<j0> cVar = this._unfoldedChildren;
        Intrinsics.checkNotNull(cVar);
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void J() {
        if (f0() != e.Idle || e0() || m0() || getIsDeactivated() || !u()) {
            return;
        }
        d1 d1Var = this.nodes;
        int iA = h1.a(256);
        if ((d1Var.i() & iA) != 0) {
            for (Modifier.c head = d1Var.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) != 0) {
                    Modifier.c cVarI = head;
                    m1.c cVar = null;
                    while (cVarI != 0) {
                        if (cVarI instanceof v) {
                            v vVar = (v) cVarI;
                            vVar.x(k.k(vVar, h1.a(256)));
                        } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                            Modifier.c cVarN2 = ((m) cVarI).getDelegate();
                            int i6 = 0;
                            cVarI = cVarI;
                            while (cVarN2 != null) {
                                if ((cVarN2.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        cVarI = cVarN2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new m1.c(new Modifier.c[16], 0);
                                        }
                                        if (cVarI != 0) {
                                            cVar.c(cVarI);
                                            cVarI = 0;
                                        }
                                        cVar.c(cVarN2);
                                    }
                                }
                                cVarN2 = cVarN2.getChild();
                                cVarI = cVarI;
                            }
                            if (i6 == 1) {
                            }
                        }
                        cVarI = k.i(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final void J0(long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
        w0().d3(f1.INSTANCE.a(), f1.I2(w0(), pointerPosition, false, 2, null), hitTestResult, pointerType, isInLayer);
    }

    public final void J1(j0 it) {
        if (h.f22534a[it.f0().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + it.f0());
        }
        if (it.h0()) {
            E1(it, true, false, false, 6, null);
            return;
        }
        if (it.g0()) {
            it.B1(true);
        }
        if (it.m0()) {
            I1(it, true, false, false, 6, null);
        } else if (it.e0()) {
            it.F1(true);
        }
    }

    public final boolean L() {
        w2.b bVarO;
        w2.a aVarQ;
        o0 o0Var = this.layoutDelegate;
        return o0Var.b().q().k() || !((bVarO = o0Var.o()) == null || (aVarQ = bVarO.q()) == null || !aVarQ.k());
    }

    public final void L0(long pointerPosition, w hitSemanticsEntities, int pointerType, boolean isInLayer) {
        w0().d3(f1.INSTANCE.b(), f1.I2(w0(), pointerPosition, false, 2, null), hitSemanticsEntities, q2.o0.INSTANCE.d(), isInLayer);
    }

    public final void L1() {
        m1.c<j0> cVarI0 = I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var = j0VarArr[i6];
            g gVar = j0Var.previousIntrinsicsUsageByParent;
            j0Var.intrinsicsUsageByParent = gVar;
            if (gVar != g.NotUsed) {
                j0Var.L1();
            }
        }
    }

    public final boolean M() {
        return this.pendingModifier != null;
    }

    public final Void M1(Throwable e7) throws Throwable {
        x1.f fVarD0 = D0();
        if (fVarD0 == null) {
            throw e7;
        }
        fVarD0.c(e7, this);
        throw e7;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getCanMultiMeasure() {
        return this.canMultiMeasure;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void N0(int index, j0 instance) throws KotlinNothingValueException {
        if (!(instance._foldedParent == null || instance.owner == null)) {
            t2.a.b(K(instance));
        }
        instance._foldedParent = this;
        this._foldedChildren.a(index, instance);
        s1();
        if (instance.isVirtual) {
            this.virtualChildrenCount++;
        }
        V0();
        r1 r1Var = this.owner;
        if (r1Var != null) {
            instance.C(r1Var);
        }
        if (instance.layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            o0 o0Var = this.layoutDelegate;
            o0Var.L(o0Var.getChildrenAccessingCoordinatesDuringPlacement() + 1);
        }
        if (instance.globallyPositionedObservers > 0) {
            O1(this.globallyPositionedObservers + 1);
        }
    }

    public final void N1(boolean z6) {
        this.canMultiMeasure = z6;
    }

    public final List<u2.c0> O() {
        u0 u0VarI0 = i0();
        Intrinsics.checkNotNull(u0VarI0);
        return u0VarI0.s1();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void O0() throws KotlinNothingValueException {
        f1 f1VarY = Y();
        if (f1VarY != null) {
            f1VarY.f3();
            return;
        }
        j0 j0VarA0 = A0();
        if (j0VarA0 != null) {
            j0VarA0.O0();
        }
    }

    public final void O1(int i6) {
        j0 j0VarA0;
        j0 j0VarA1;
        int i7 = this.globallyPositionedObservers;
        if (i7 != i6) {
            if (i6 > 0 && i7 == 0 && (j0VarA1 = A0()) != null) {
                j0VarA1.O1(j0VarA1.globallyPositionedObservers + 1);
            }
            if (i6 == 0 && this.globallyPositionedObservers > 0 && (j0VarA0 = A0()) != null) {
                j0VarA0.O1(j0VarA0.globallyPositionedObservers - 1);
            }
            this.globallyPositionedObservers = i6;
        }
    }

    public final List<u2.c0> P() {
        return l0().x1();
    }

    public final void P0() {
        f1 f1VarW0 = w0();
        f1 f1VarX = X();
        while (f1VarW0 != f1VarX) {
            Intrinsics.checkNotNull(f1VarW0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            f0 f0Var = (f0) f1VarW0;
            q1 layer = f0Var.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
            f1VarW0 = f0Var.getWrapped();
        }
        q1 layer2 = X().getLayer();
        if (layer2 != null) {
            layer2.invalidate();
        }
    }

    public final void P1(boolean z6) {
        this.innerLayerCoordinatorIsDirty = z6;
    }

    public final List<j0> Q() {
        return I0().h();
    }

    public final void Q0() {
        if (this.isVirtual) {
            j0 j0VarA0 = A0();
            if (j0VarA0 != null) {
                j0VarA0.Q0();
                return;
            }
            return;
        }
        if (this.lookaheadRoot != null) {
            E1(this, false, false, false, 7, null);
        } else {
            I1(this, false, false, false, 7, null);
        }
    }

    public final void Q1(AndroidViewHolder androidViewHolder) {
        this.interopViewFactoryHolder = androidViewHolder;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public p008k1.c0 getCompositionLocalMap() {
        return this.compositionLocalMap;
    }

    public final void R1(g gVar) {
        this.intrinsicsUsageByParent = gVar;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    public final void S0() {
        if (this.globallyPositionedObservers == 0 || e0() || m0() || this.needsOnGloballyPositionedDispatch) {
            return;
        }
        n0.b(this).k(this);
    }

    public final void S1(long j6) {
        this.lastSize = j6;
    }

    public final List<j0> T() {
        return this._foldedChildren.c().h();
    }

    public final void T0() {
        this.layoutDelegate.B();
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final int getGloballyPositionedObservers() {
        return this.globallyPositionedObservers;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void U0() throws KotlinNothingValueException {
        if (this.isCurrentlyCalculatingSemanticsConfiguration) {
            return;
        }
        if (!y1.h.isSemanticAutofillEnabled) {
            this._semanticsConfiguration = null;
            n0.b(this).J();
        } else {
            if (this.nodes.s() || M()) {
                this.isSemanticsInvalidated = true;
                return;
            }
            p004d3.o oVar = this._semanticsConfiguration;
            this._semanticsConfiguration = D();
            this.isSemanticsInvalidated = false;
            r1 r1VarB = n0.b(this);
            r1VarB.getSemanticsOwner().e(this, oVar);
            r1VarB.J();
        }
    }

    public final void U1(boolean z6) {
        this.needsOnGloballyPositionedDispatch = z6;
    }

    public final boolean V() {
        long jO2 = X().O2();
        return u3.b.j(jO2) && u3.b.i(jO2);
    }

    public final void V1(long j6) {
        this.offsetFromRoot = j6;
    }

    public int W() {
        return this.layoutDelegate.i();
    }

    public final boolean W0() {
        return l0().d2();
    }

    public final void W1(Function1<? super r1, Unit> function1) {
        this.onAttach = function1;
    }

    public final f1 X() {
        return this.nodes.getInnerCoordinator();
    }

    public final Boolean X0() {
        u0 u0VarI0 = i0();
        if (u0VarI0 != null) {
            return Boolean.valueOf(u0VarI0.u());
        }
        return null;
    }

    public final void X1(Function1<? super r1, Unit> function1) {
        this.onDetach = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final f1 Y() throws KotlinNothingValueException {
        if (this.innerLayerCoordinatorIsDirty) {
            f1 f1VarX = X();
            f1 wrappedBy = w0().getWrappedBy();
            this._innerLayerCoordinator = null;
            while (!Intrinsics.areEqual(f1VarX, wrappedBy)) {
                if ((f1VarX != null ? f1VarX.getLayer() : null) != null) {
                    this._innerLayerCoordinator = f1VarX;
                    break;
                }
                f1VarX = f1VarX != null ? f1VarX.getWrappedBy() : null;
            }
        }
        f1 f1Var = this._innerLayerCoordinator;
        if (f1Var == null || f1Var.getLayer() != null) {
            return f1Var;
        }
        t2.a.c("layer was not set");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final boolean getIsVirtualLookaheadRoot() {
        return this.isVirtualLookaheadRoot;
    }

    public final void Y1(long j6) {
        this.outerToInnerOffset = j6;
    }

    public View Z() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            return androidViewHolder.getInteropView();
        }
        return null;
    }

    public final boolean Z0(u3.b constraints) {
        if (constraints == null || this.lookaheadRoot == null) {
            return false;
        }
        u0 u0VarI0 = i0();
        Intrinsics.checkNotNull(u0VarI0);
        return u0VarI0.o2(constraints.getValue());
    }

    public final void Z1(boolean z6) {
        this.outerToInnerOffsetDirty = z6;
    }

    @Override // p008k1.h
    public void a() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.a();
        }
        androidx.compose.ui.layout.k kVar = this.subcompositionsState;
        if (kVar != null) {
            kVar.a();
        }
        f1 wrapped = X().getWrapped();
        for (f1 f1VarW0 = w0(); !Intrinsics.areEqual(f1VarW0, wrapped) && f1VarW0 != null; f1VarW0 = f1VarW0.getWrapped()) {
            f1VarW0.q3();
        }
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final AndroidViewHolder getInteropViewFactoryHolder() {
        return this.interopViewFactoryHolder;
    }

    public void a2(int i6) {
        this.semanticsId = i6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // p004d3.q
    public p004d3.o b() throws KotlinNothingValueException {
        if (!t() || getIsDeactivated() || !this.nodes.q(h1.a(8))) {
            return null;
        }
        if (!y1.h.isSemanticAutofillEnabled && this._semanticsConfiguration == null) {
            this._semanticsConfiguration = D();
        }
        return this._semanticsConfiguration;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final g getIntrinsicsUsageByParent() {
        return this.intrinsicsUsageByParent;
    }

    public final void b1() {
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            F();
        }
        u0 u0VarI0 = i0();
        Intrinsics.checkNotNull(u0VarI0);
        u0VarI0.p2();
    }

    public final void b2(boolean z6) {
        this.isSemanticsInvalidated = z6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.g
    public void c(u3.t tVar) throws KotlinNothingValueException {
        if (this.layoutDirection != tVar) {
            this.layoutDirection = tVar;
            r1();
            for (Modifier.c head = this.nodes.getHead(); head != null; head = head.getChild()) {
                head.f1();
            }
        }
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final long getLastSize() {
        return this.lastSize;
    }

    public final void c1() {
        this.layoutDelegate.D();
    }

    public final void c2(androidx.compose.ui.layout.k kVar) {
        this.subcompositionsState = kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.g
    public void d(u3.d dVar) throws KotlinNothingValueException {
        if (Intrinsics.areEqual(this.density, dVar)) {
            return;
        }
        this.density = dVar;
        r1();
        for (Modifier.c head = this.nodes.getHead(); head != null; head = head.getChild()) {
            head.F();
        }
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final o0 getLayoutDelegate() {
        return this.layoutDelegate;
    }

    public final void d1() {
        this.layoutDelegate.E();
    }

    public final void d2() {
        if (this.virtualChildrenCount > 0) {
            u1();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void draw$ui_release(androidx.compose.ui.graphics.c0 canvas, h2.c graphicsLayer) throws Throwable {
        try {
            w0().C2(canvas, graphicsLayer);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            M1(th);
            throw new KotlinNothingValueException();
        }
    }

    @Override // w2.g
    public void e(int i6) {
        this.compositeKeyHash = i6;
    }

    public final boolean e0() {
        return this.layoutDelegate.m();
    }

    public final void e1() {
        this.layoutDelegate.F();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // p008k1.h
    public void f() throws KotlinNothingValueException {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.f();
        }
        androidx.compose.ui.layout.k kVar = this.subcompositionsState;
        if (kVar != null) {
            kVar.f();
        }
        this.isDeactivated = true;
        K1();
        if (t()) {
            if (y1.h.isSemanticAutofillEnabled) {
                this._semanticsConfiguration = null;
                this.isSemanticsInvalidated = false;
            } else {
                U0();
            }
        }
        r1 r1Var = this.owner;
        if (r1Var != null) {
            r1Var.r(this);
        }
    }

    public final e f0() {
        return this.layoutDelegate.getLayoutState();
    }

    public final void f1() {
        this.layoutDelegate.G();
    }

    @Override // u2.r0
    public void g() {
        j0 j0Var;
        if (this.lookaheadRoot != null) {
            j0Var = this;
            E1(j0Var, false, false, false, 5, null);
        } else {
            j0Var = this;
            I1(j0Var, false, false, false, 5, null);
        }
        u3.b bVarJ = j0Var.layoutDelegate.j();
        if (bVarJ != null) {
            r1 r1Var = j0Var.owner;
            if (r1Var != null) {
                r1Var.o(j0Var, bVarJ.getValue());
                return;
            }
            return;
        }
        r1 r1Var2 = j0Var.owner;
        if (r1Var2 != null) {
            r1.q(r1Var2, false, 1, null);
        }
    }

    public final boolean g0() {
        return this.layoutDelegate.getLookaheadLayoutPending();
    }

    public final int g1(int width) {
        return v0().b(width);
    }

    @Override // u2.v
    public u3.d getDensity() {
        return this.density;
    }

    @Override // u2.v
    public u3.t getLayoutDirection() {
        return this.layoutDirection;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.g
    public void h(Modifier modifier) throws KotlinNothingValueException {
        if (!(!this.isVirtual || get_modifier() == Modifier.INSTANCE)) {
            t2.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (getIsDeactivated()) {
            t2.a.a("modifier is updated when deactivated");
        }
        if (!t()) {
            this.pendingModifier = modifier;
            return;
        }
        B(modifier);
        if (this.isSemanticsInvalidated) {
            U0();
        }
    }

    public final boolean h0() {
        return this.layoutDelegate.getLookaheadMeasurePending();
    }

    public final int h1(int height) {
        return v0().c(height);
    }

    @Override // p004d3.q
    public List<p004d3.q> i() {
        return Q();
    }

    public final u0 i0() {
        return this.layoutDelegate.getLookaheadPassDelegate();
    }

    public final int i1(int width) {
        return v0().d(width);
    }

    @Override // p004d3.q
    public boolean j() {
        return w0().i3();
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final j0 getLookaheadRoot() {
        return this.lookaheadRoot;
    }

    public final int j1(int height) {
        return v0().e(height);
    }

    @Override // w2.g
    public void k(u2.d0 d0Var) {
        if (Intrinsics.areEqual(this.measurePolicy, d0Var)) {
            return;
        }
        this.measurePolicy = d0Var;
        a0 a0Var = this.intrinsicsPolicy;
        if (a0Var != null) {
            a0Var.k(getMeasurePolicy());
        }
        Q0();
    }

    public final l0 k0() {
        return n0.b(this).getSharedDrawScope();
    }

    public final int k1(int width) {
        return v0().f(width);
    }

    @Override // p004d3.q
    public p004d3.q l() {
        return A0();
    }

    public final w0 l0() {
        return this.layoutDelegate.getMeasurePassDelegate();
    }

    public final int l1(int height) {
        return v0().g(height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // w2.g
    public void m(h3 h3Var) {
        if (Intrinsics.areEqual(this.viewConfiguration, h3Var)) {
            return;
        }
        this.viewConfiguration = h3Var;
        d1 d1Var = this.nodes;
        int iA = h1.a(16);
        if ((d1Var.i() & iA) != 0) {
            for (Modifier.c head = d1Var.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) != 0) {
                    Modifier.c cVarI = head;
                    m1.c cVar = null;
                    while (cVarI != 0) {
                        if (cVarI instanceof x1) {
                            ((x1) cVarI).e2();
                        } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                            Modifier.c cVarN2 = ((m) cVarI).getDelegate();
                            int i6 = 0;
                            cVarI = cVarI;
                            while (cVarN2 != null) {
                                if ((cVarN2.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        cVarI = cVarN2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new m1.c(new Modifier.c[16], 0);
                                        }
                                        if (cVarI != 0) {
                                            cVar.c(cVarI);
                                            cVarI = 0;
                                        }
                                        cVar.c(cVarN2);
                                    }
                                }
                                cVarN2 = cVarN2.getChild();
                                cVarI = cVarI;
                            }
                            if (i6 == 1) {
                            }
                        }
                        cVarI = k.i(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final boolean m0() {
        return this.layoutDelegate.w();
    }

    public final int m1(int width) {
        return v0().h(width);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // p008k1.h
    public void n() throws KotlinNothingValueException {
        if (!t()) {
            t2.a.a("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.n();
        }
        androidx.compose.ui.layout.k kVar = this.subcompositionsState;
        if (kVar != null) {
            kVar.n();
        }
        this.isCurrentlyCalculatingSemanticsConfiguration = false;
        if (getIsDeactivated()) {
            this.isDeactivated = false;
            if (!y1.h.isSemanticAutofillEnabled) {
                U0();
            }
        } else {
            K1();
        }
        int semanticsId = getSemanticsId();
        a2(p004d3.u.d());
        r1 r1Var = this.owner;
        if (r1Var != null) {
            r1Var.B(this, semanticsId);
        }
        this.nodes.t();
        this.nodes.z();
        if (y1.h.isSemanticAutofillEnabled && this.nodes.q(h1.a(8))) {
            U0();
        }
        J1(this);
        r1 r1Var2 = this.owner;
        if (r1Var2 != null) {
            r1Var2.m(this, semanticsId);
        }
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public u2.d0 getMeasurePolicy() {
        return this.measurePolicy;
    }

    public final int n1(int height) {
        return v0().i(height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // w2.r1.b
    public void o() {
        f1 f1VarX = X();
        int iA = h1.a(128);
        boolean zI = i1.i(iA);
        Modifier.c cVarU2 = f1VarX.U2();
        if (!zI && (cVarU2 = cVarU2.getParent()) == null) {
            return;
        }
        for (Modifier.c cVarA3 = f1VarX.a3(zI); cVarA3 != null && (cVarA3.getAggregateChildKindSet() & iA) != 0; cVarA3 = cVarA3.getChild()) {
            if ((cVarA3.getKindSet() & iA) != 0) {
                Modifier.c cVarI = cVarA3;
                m1.c cVar = null;
                while (cVarI != 0) {
                    if (cVarI instanceof d0) {
                        ((d0) cVarI).C(X());
                    } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                        Modifier.c cVarN2 = ((m) cVarI).getDelegate();
                        int i6 = 0;
                        cVarI = cVarI;
                        while (cVarN2 != null) {
                            if ((cVarN2.getKindSet() & iA) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    cVarI = cVarN2;
                                } else {
                                    if (cVar == null) {
                                        cVar = new m1.c(new Modifier.c[16], 0);
                                    }
                                    if (cVarI != 0) {
                                        cVar.c(cVarI);
                                        cVarI = 0;
                                    }
                                    cVar.c(cVarN2);
                                }
                            }
                            cVarN2 = cVarN2.getChild();
                            cVarI = cVarI;
                        }
                        if (i6 == 1) {
                        }
                    }
                    cVarI = k.i(cVar);
                }
            }
            if (cVarA3 == cVarU2) {
                return;
            }
        }
    }

    public final g o0() {
        return l0().I1();
    }

    public final void o1(int from, int to, int count) {
        if (from == to) {
            return;
        }
        for (int i6 = 0; i6 < count; i6++) {
            this._foldedChildren.a(from > to ? to + i6 : (to + count) - 2, this._foldedChildren.d(from > to ? from + i6 : from));
        }
        s1();
        V0();
        Q0();
    }

    @Override // u2.v
    public u2.r p() {
        return X();
    }

    public final g p0() {
        g gVarH1;
        u0 u0VarI0 = i0();
        return (u0VarI0 == null || (gVarH1 = u0VarI0.H1()) == null) ? g.NotUsed : gVarH1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    @Override // w2.g
    public void q(p008k1.c0 r9) throws kotlin.KotlinNothingValueException {
        /*
            r8 = this;
            r8.compositionLocalMap = r9
            k1.g2 r0 = androidx.compose.ui.platform.g1.f()
            java.lang.Object r0 = r9.b(r0)
            u3.d r0 = (u3.d) r0
            r8.d(r0)
            k1.g2 r0 = androidx.compose.ui.platform.g1.l()
            java.lang.Object r0 = r9.b(r0)
            u3.t r0 = (u3.t) r0
            r8.c(r0)
            k1.g2 r0 = androidx.compose.ui.platform.g1.s()
            java.lang.Object r9 = r9.b(r0)
            androidx.compose.ui.platform.h3 r9 = (androidx.compose.ui.platform.h3) r9
            r8.m(r9)
            w2.d1 r8 = r8.nodes
            r9 = 32768(0x8000, float:4.5918E-41)
            int r9 = w2.h1.a(r9)
            int r0 = w2.d1.c(r8)
            r0 = r0 & r9
            if (r0 == 0) goto Lb4
            androidx.compose.ui.Modifier$c r8 = r8.getHead()
        L3d:
            if (r8 == 0) goto Lb4
            int r0 = r8.getKindSet()
            r0 = r0 & r9
            if (r0 == 0) goto La8
            r0 = 0
            r1 = r8
            r2 = r0
        L49:
            if (r1 == 0) goto La8
            boolean r3 = r1 instanceof w2.h
            r4 = 1
            if (r3 == 0) goto L64
            w2.h r1 = (w2.h) r1
            androidx.compose.ui.Modifier$c r1 = r1.getNode()
            boolean r3 = r1.getIsAttached()
            if (r3 == 0) goto L60
            w2.i1.e(r1)
            goto La3
        L60:
            r1.J2(r4)
            goto La3
        L64:
            int r3 = r1.getKindSet()
            r3 = r3 & r9
            if (r3 == 0) goto La3
            boolean r3 = r1 instanceof w2.m
            if (r3 == 0) goto La3
            r3 = r1
            w2.m r3 = (w2.m) r3
            androidx.compose.ui.Modifier$c r3 = r3.getDelegate()
            r5 = 0
            r6 = r5
        L78:
            if (r3 == 0) goto La0
            int r7 = r3.getKindSet()
            r7 = r7 & r9
            if (r7 == 0) goto L9b
            int r6 = r6 + 1
            if (r6 != r4) goto L87
            r1 = r3
            goto L9b
        L87:
            if (r2 != 0) goto L92
            m1.c r2 = new m1.c
            r7 = 16
            androidx.compose.ui.Modifier$c[] r7 = new androidx.compose.ui.Modifier.c[r7]
            r2.<init>(r7, r5)
        L92:
            if (r1 == 0) goto L98
            r2.c(r1)
            r1 = r0
        L98:
            r2.c(r3)
        L9b:
            androidx.compose.ui.Modifier$c r3 = r3.getChild()
            goto L78
        La0:
            if (r6 != r4) goto La3
            goto L49
        La3:
            androidx.compose.ui.Modifier$c r1 = w2.k.b(r2)
            goto L49
        La8:
            int r0 = r8.getAggregateChildKindSet()
            r0 = r0 & r9
            if (r0 == 0) goto Lb4
            androidx.compose.ui.Modifier$c r8 = r8.getChild()
            goto L3d
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.j0.q(k1.c0):void");
    }

    @Override // w2.s1
    public boolean q0() {
        return t();
    }

    public final void q1() {
        this.outerToInnerOffsetDirty = true;
        m1.c<j0> cVarI0 = I0();
        j0[] j0VarArr = cVarI0.content;
        int size = cVarI0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0VarArr[i6].R0();
        }
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public Modifier get_modifier() {
        return this._modifier;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final boolean getNeedsOnGloballyPositionedDispatch() {
        return this.needsOnGloballyPositionedDispatch;
    }

    public final void s1() {
        if (!this.isVirtual) {
            this.zSortedChildrenInvalidated = true;
            return;
        }
        j0 j0VarA0 = A0();
        if (j0VarA0 != null) {
            j0VarA0.s1();
        }
    }

    @Override // u2.v
    public boolean t() {
        return this.owner != null;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final d1 getNodes() {
        return this.nodes;
    }

    public final void t1(int x6, int y6) {
        androidx.compose.ui.layout.v.a placementScope;
        f1 f1VarX;
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            F();
        }
        j0 j0VarA0 = A0();
        if (j0VarA0 == null || (f1VarX = j0VarA0.X()) == null || (placementScope = f1VarX.getPlacementScope()) == null) {
            placementScope = n0.b(this).getPlacementScope();
        }
        androidx.compose.ui.layout.v.a.R(placementScope, l0(), x6, y6, 0.0f, 4, null);
    }

    public String toString() {
        return androidx.compose.ui.platform.b2.a(this, null) + " children: " + Q().size() + " measurePolicy: " + getMeasurePolicy() + " deactivated: " + getIsDeactivated();
    }

    @Override // u2.v
    public boolean u() {
        return l0().u();
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public final long getOffsetFromRoot() {
        return this.offsetFromRoot;
    }

    @Override // u2.v
    /* JADX INFO: renamed from: v, reason: from getter */
    public int getSemanticsId() {
        return this.semanticsId;
    }

    public final boolean v1(u3.b constraints) {
        if (constraints == null) {
            return false;
        }
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            E();
        }
        return l0().t2(constraints.getValue());
    }

    @Override // u2.v
    public List<ModifierInfo> w() {
        return this.nodes.n();
    }

    public final f1 w0() {
        return this.nodes.getOuterCoordinator();
    }

    @Override // u2.v
    /* JADX INFO: renamed from: x, reason: from getter */
    public boolean getIsDeactivated() {
        return this.isDeactivated;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final long getOuterToInnerOffset() {
        return this.outerToInnerOffset;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void x1() throws KotlinNothingValueException {
        int size = this._foldedChildren.c().getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                this._foldedChildren.b();
                return;
            }
            p1(this._foldedChildren.c().content[size]);
        }
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    public final boolean getOuterToInnerOffsetDirty() {
        return this.outerToInnerOffsetDirty;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void y1(int index, int count) throws KotlinNothingValueException {
        if (!(count >= 0)) {
            t2.a.a("count (" + count + ") must be greater than 0");
        }
        int i6 = (count + index) - 1;
        if (index > i6) {
            return;
        }
        while (true) {
            p1(this._foldedChildren.c().content[i6]);
            this._foldedChildren.d(i6);
            if (i6 == index) {
                return;
            } else {
                i6--;
            }
        }
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public final r1 getOwner() {
        return this.owner;
    }

    public final void z1() {
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            F();
        }
        l0().u2();
    }

    public j0(boolean z6, int i6) {
        this.isVirtual = z6;
        this.semanticsId = i6;
        u3.n.Companion companion = u3.n.INSTANCE;
        this.offsetFromRoot = companion.a();
        this.lastSize = u3.r.INSTANCE.a();
        this.outerToInnerOffset = companion.a();
        this.outerToInnerOffsetDirty = true;
        this._foldedChildren = new b1<>(new m1.c(new j0[16], 0), new i());
        this._zSortedChildren = new m1.c<>(new j0[16], 0);
        this.zSortedChildrenInvalidated = true;
        this.measurePolicy = U;
        this.density = n0.f22555a;
        this.layoutDirection = u3.t.Ltr;
        this.viewConfiguration = W;
        this.compositionLocalMap = p008k1.c0.INSTANCE.a();
        g gVar = g.NotUsed;
        this.intrinsicsUsageByParent = gVar;
        this.previousIntrinsicsUsageByParent = gVar;
        this.nodes = new d1(this);
        this.layoutDelegate = new o0(this);
        this.innerLayerCoordinatorIsDirty = true;
        this._modifier = Modifier.INSTANCE;
    }

    public /* synthetic */ j0(boolean z6, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z6, (i7 & 2) != 0 ? p004d3.u.d() : i6);
    }
}
